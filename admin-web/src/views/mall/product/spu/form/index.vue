<template>
  <ContentWrap v-loading="formLoading">
    <el-tabs v-model="activeName">
      <el-tab-pane label="基础信息" name="info">
        <InfoForm
          ref="infoRef"
          v-model:active-name="activeName"
          v-model:merchant-id="merchantId"
          :is-detail="isDetail"
          :prop-form-data="formData"
        />
      </el-tab-pane>
      <el-tab-pane label="规格库存" name="sku">
        <SkuForm ref="skuRef" v-model:active-name="activeName" :is-detail="isDetail" :prop-form-data="formData" />
      </el-tab-pane>
      <el-tab-pane label="配送设置" name="delivery">
        <DeliveryForm ref="deliveryRef" v-model:active-name="activeName" :is-detail="isDetail" :prop-form-data="formData" />
      </el-tab-pane>
      <el-tab-pane label="图文详情" name="description">
        <DescriptionForm ref="descriptionRef" v-model:active-name="activeName" :is-detail="isDetail" :prop-form-data="formData" />
      </el-tab-pane>
    </el-tabs>
    <div class="product-form-actions">
      <el-button @click="close">取消</el-button>
      <el-button v-if="!isDetail" :loading="formLoading" type="primary" @click="submitForm">
        保存商品
      </el-button>
    </div>
  </ContentWrap>
</template>

<script lang="ts" setup>
import { cloneDeep } from 'lodash-es'
import { useTagsViewStore } from '@/store/modules/tagsView'
import * as ProductSpuApi from '@/api/mall/product/spu'
import * as ProductRelationApi from '@/api/marketplace/productRelation'
import InfoForm from './InfoForm.vue'
import DescriptionForm from './DescriptionForm.vue'
import SkuForm from './SkuForm.vue'
import DeliveryForm from './DeliveryForm.vue'
import { convertToInteger, floatToFixed2, formatToFraction } from '@/utils'
import { DeliveryTypeEnum } from '@/utils/constants'
import { isEmpty } from '@/utils/is'

defineOptions({ name: 'ProductSpuAdd' })

const { t } = useI18n()
const message = useMessage()
const { push, currentRoute } = useRouter()
const { params, name } = useRoute()
const { delView } = useTagsViewStore()

const formLoading = ref(false)
const activeName = ref('info')
const isDetail = ref(false)
const merchantId = ref<number | undefined>()
const infoRef = ref()
const skuRef = ref()
const deliveryRef = ref()
const descriptionRef = ref()
const formData = ref<ProductSpuApi.Spu>({
  name: '',
  categoryId: undefined,
  keyword: '',
  picUrl: '',
  sliderPicUrls: [],
  introduction: '',
  deliveryTypes: [DeliveryTypeEnum.EXPRESS.type],
  deliveryTemplateId: undefined,
  brandId: undefined,
  specType: false,
  subCommissionType: false,
  skus: [{ name: '', price: 0, marketPrice: 0, costPrice: 0, barCode: '', picUrl: '', stock: 0, weight: 0, volume: 0, firstBrokeragePrice: 0, secondBrokeragePrice: 0 }],
  description: '',
  sort: 0,
  giveIntegral: 0,
  virtualSalesCount: 0
})

const getDetail = async () => {
  if (name === 'ProductSpuDetail') {
    isDetail.value = true
  }
  const id = Number(params.id)
  if (!id) return

  formLoading.value = true
  try {
    const [spu, relation] = await Promise.all([
      ProductSpuApi.getSpu(id) as Promise<ProductSpuApi.Spu>,
      ProductRelationApi.getProductRelationBySpu(id)
    ])
    spu.skus?.forEach((item) => {
      if (isDetail.value) {
        item.price = floatToFixed2(item.price)
        item.marketPrice = floatToFixed2(item.marketPrice)
        item.costPrice = floatToFixed2(item.costPrice)
        item.firstBrokeragePrice = floatToFixed2(item.firstBrokeragePrice)
        item.secondBrokeragePrice = floatToFixed2(item.secondBrokeragePrice)
      } else {
        item.price = formatToFraction(item.price)
        item.marketPrice = formatToFraction(item.marketPrice)
        item.costPrice = formatToFraction(item.costPrice)
        item.firstBrokeragePrice = formatToFraction(item.firstBrokeragePrice)
        item.secondBrokeragePrice = formatToFraction(item.secondBrokeragePrice)
      }
    })
    formData.value = spu
    merchantId.value = relation?.merchantId
  } finally {
    formLoading.value = false
  }
}

const saveProductRelation = async (spuId: number) => {
  if (!merchantId.value) {
    throw new Error('请选择所属商户')
  }
  await ProductRelationApi.saveProductRelation({ spuId, merchantId: merchantId.value })
}

const submitForm = async () => {
  formLoading.value = true
  try {
    await unref(infoRef)?.validate()
    await unref(skuRef)?.validate()
    await unref(deliveryRef)?.validate()
    await unref(descriptionRef)?.validate()
    const data = cloneDeep(unref(formData)) as ProductSpuApi.Spu
    if (isEmpty(data.name)) {
      message.error('商品名称不能为空')
      return
    }
    data.skus?.forEach((item) => {
      item.name = data.name
      // SKU image is optional in the form. Reuse the SPU cover only when this SKU has no image.
      if (!item.picUrl && data.picUrl) {
        item.picUrl = data.picUrl
      }
      item.price = convertToInteger(item.price)
      item.marketPrice = convertToInteger(item.marketPrice)
      item.costPrice = convertToInteger(item.costPrice)
      item.firstBrokeragePrice = convertToInteger(item.firstBrokeragePrice)
      item.secondBrokeragePrice = convertToInteger(item.secondBrokeragePrice)
    })
    data.sliderPicUrls = (data.sliderPicUrls || []).map((item: any) => typeof item === 'object' ? item.url : item)
    if (data.sliderPicUrls.length === 0 && data.picUrl) {
      data.sliderPicUrls = [data.picUrl]
    }

    const id = Number(params.id)
    if (!id) {
      const spuId = Number(await ProductSpuApi.createSpu(data))
      try {
        await saveProductRelation(spuId)
      } catch (error) {
        message.error('商品创建成功，但商户归属保存失败')
        throw error
      }
      message.success(t('common.createSuccess'))
    } else {
      await ProductSpuApi.updateSpu(data)
      try {
        await saveProductRelation(id)
      } catch (error) {
        message.error('商品已修改，但商户归属保存失败')
        throw error
      }
      message.success(t('common.updateSuccess'))
    }
    close()
  } finally {
    formLoading.value = false
  }
}

const close = () => {
  delView(unref(currentRoute))
  push({ name: 'ProductSpu' })
}

onMounted(getDetail)
</script>

<style scoped>
.product-form-actions {
  position: sticky;
  bottom: 0;
  z-index: 2;
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 16px 0 4px;
  background: var(--el-bg-color);
  border-top: 1px solid var(--el-border-color-lighter);
}
</style>
