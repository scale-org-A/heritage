<template>
  <el-form ref="formRef" :disabled="isDetail" :model="formData" :rules="rules" label-width="120px">
    <el-form-item label="商品名称" prop="name">
      <el-input
        v-model="formData.name"
        :autosize="{ minRows: 2, maxRows: 2 }"
        :clearable="true"
        :show-word-limit="true"
        class="w-80!"
        maxlength="64"
        placeholder="请输入商品名称"
        type="textarea"
      />
    </el-form-item>
    <el-form-item label="所属商户 *">
      <el-select
        v-model="merchantId"
        class="w-80!"
        clearable
        filterable
        placeholder="请选择启用商户"
        @change="emitMerchantId"
      >
        <el-option
          v-for="item in merchantList"
          :key="item.id"
          :label="item.name"
          :value="item.id as number"
        />
      </el-select>
      <el-button :icon="RefreshRight" class="ml-1" size="small" @click="refreshMerchantList" />
    </el-form-item>
    <el-form-item label="商品分类" prop="categoryId">
      <el-cascader
        v-model="formData.categoryId"
        :options="categoryList"
        :props="categoryProps"
        :show-all-levels="true"
        class="w-80!"
        clearable
        filterable
        placeholder="请选择商品分类"
      />
      <el-button :icon="RefreshRight" class="ml-1" size="small" @click="refreshCategoryList" />
    </el-form-item>
    <el-form-item label="商品品牌（可选）" prop="brandId">
      <el-select v-model="formData.brandId" class="w-80!" clearable placeholder="未选择时不关联商业品牌">
        <el-option
          v-for="item in brandList"
          :key="item.id"
          :label="item.name"
          :value="item.id as number"
        />
      </el-select>
      <el-button :icon="RefreshRight" class="ml-1" size="small" @click="refreshBrandList" />
    </el-form-item>
    <el-form-item label="商品关键字" prop="keyword">
      <el-input v-model="formData.keyword" class="w-80!" placeholder="请输入商品关键字" />
    </el-form-item>
    <el-form-item label="商品简介" prop="introduction">
      <el-input
        v-model="formData.introduction"
        :autosize="{ minRows: 2, maxRows: 2 }"
        :clearable="true"
        :show-word-limit="true"
        class="w-80!"
        maxlength="128"
        placeholder="请输入商品简介"
        type="textarea"
      />
      <el-text class="ml-2" size="small" type="info">用于商品卡片、分享摘要等简短展示，建议 20-100 字。</el-text>
    </el-form-item>
    <el-form-item label="商品主图（列表封面）" prop="picUrl">
      <UploadImg v-model="formData.picUrl" :disabled="isDetail" height="80px" />
      <el-text class="ml-2" size="small" type="info">用于商城列表、搜索结果和购物车。</el-text>
    </el-form-item>
    <el-form-item label="商品轮播图（详情页）" prop="sliderPicUrls">
      <UploadImgs v-model="sliderPicUrls" :disabled="isDetail" />
      <el-text class="ml-2" size="small" type="info">用于详情页顶部展示，可上传多张；未上传时保存将使用主图。</el-text>
    </el-form-item>
  </el-form>
</template>

<script lang="ts" setup>
import { PropType } from 'vue'
import { copyValueToTarget } from '@/utils'
import { propTypes } from '@/utils/propTypes'
import { defaultProps, handleTree } from '@/utils/tree'
import type { Spu } from '@/api/mall/product/spu'
import * as ProductCategoryApi from '@/api/mall/product/category'
import type { CategoryVO } from '@/api/mall/product/category'
import * as ProductBrandApi from '@/api/mall/product/brand'
import type { BrandVO } from '@/api/mall/product/brand'
import * as MerchantApi from '@/api/marketplace/merchant'
import { RefreshRight } from '@element-plus/icons-vue'

defineOptions({ name: 'ProductSpuInfoForm' })

const props = defineProps({
  propFormData: {
    type: Object as PropType<Spu>,
    default: () => ({})
  },
  merchantId: {
    type: Number as PropType<number | undefined>,
    default: undefined
  },
  isDetail: propTypes.bool.def(false)
})

const emit = defineEmits(['update:activeName', 'update:merchantId'])
const message = useMessage()
const formRef = ref()
const merchantId = ref<number | undefined>(props.merchantId)
const merchantList = ref<MerchantApi.MerchantVO[]>([])
const formData = reactive<Spu>({
  name: '',
  categoryId: undefined,
  keyword: '',
  picUrl: '',
  sliderPicUrls: [],
  introduction: '',
  brandId: undefined
})
const sliderPicUrls = computed({
  get: () => formData.sliderPicUrls || [],
  set: (value: string[]) => {
    formData.sliderPicUrls = value
  }
})
const rules = reactive({
  name: [required],
  categoryId: [required],
  keyword: [required],
  introduction: [required],
  picUrl: [required],
  sliderPicUrls: []
})

const categoryProps = {
  ...defaultProps,
  disabled: (data: CategoryVO) => data.parentId === 0 || (data.children?.length || 0) > 0
}

const emitMerchantId = () => emit('update:merchantId', merchantId.value)

watch(
  () => props.propFormData,
  (data) => {
    if (data) {
      copyValueToTarget(formData, data)
    }
  },
  { immediate: true }
)

watch(
  () => props.merchantId,
  (value) => {
    merchantId.value = value
  },
  { immediate: true }
)

const validate = async () => {
  try {
    await unref(formRef)?.validate()
    if (!merchantId.value) {
      throw new Error('请选择所属商户')
    }
    Object.assign(props.propFormData, formData)
  } catch (error) {
    message.error('【基础信息】不完善，请填写相关信息')
    emit('update:activeName', 'info')
    throw error
  }
}
defineExpose({ validate })

const brandList = ref<BrandVO[]>([])
const categoryList = ref<CategoryVO[]>([])
async function refreshCategoryList() {
  const data = await ProductCategoryApi.getCategoryList({})
  categoryList.value = handleTree(data, 'id')
}

async function refreshBrandList() {
  brandList.value = await ProductBrandApi.getSimpleBrandList()
}

async function refreshMerchantList() {
  const data = await MerchantApi.getMerchantPage({ pageNo: 1, pageSize: 100, status: 0 } as PageParam)
  merchantList.value = data.list || []
}

onMounted(async () => {
  await Promise.all([refreshCategoryList(), refreshBrandList(), refreshMerchantList()])
})
</script>
