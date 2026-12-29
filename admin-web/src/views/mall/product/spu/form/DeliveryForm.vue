<!-- 商品发布 - 配送设置 -->
<template>
  <el-form ref="formRef" :model="formData" :rules="rules" label-width="120px" :disabled="isDetail">
    <el-form-item label="配送方式" prop="deliveryTypes">
      <el-tag type="success">{{ DeliveryTypeEnum.EXPRESS.name }}</el-tag>
      <el-text class="ml-2" size="small" type="info">一期仅开放普通快递配送。</el-text>
    </el-form-item>
    <el-form-item label="运费规则" prop="deliveryTemplateId">
      <el-select v-model="formData.deliveryTemplateId" class="w-80" placeholder="请选择运费模板">
        <el-option
          v-for="item in deliveryTemplateList"
          :key="item.id"
          :label="item.name"
          :value="item.id!"
        />
      </el-select>
      <el-text v-if="deliveryTemplateList.length === 0" class="ml-2" size="small" type="warning">
        暂无可用运费模板，请先配置“全国包邮”模板。
      </el-text>
    </el-form-item>
  </el-form>
</template>
<script lang="ts" setup>
import { PropType } from 'vue'
import { copyValueToTarget } from '@/utils'
import { propTypes } from '@/utils/propTypes'
import type { Spu } from '@/api/mall/product/spu'
import * as ExpressTemplateApi from '@/api/mall/trade/delivery/expressTemplate'
import { DeliveryTypeEnum } from '@/utils/constants'

defineOptions({ name: 'ProductDeliveryForm' })

const message = useMessage() // 消息弹窗

const props = defineProps({
  propFormData: {
    type: Object as PropType<Spu>,
    default: () => {}
  },
  isDetail: propTypes.bool.def(false) // 是否作为详情组件
})
const formRef = ref() // 表单 Ref
const formData = reactive<Spu>({
  deliveryTypes: [DeliveryTypeEnum.EXPRESS.type], // 配送方式
  deliveryTemplateId: undefined // 运费模版
})
const rules = reactive({
  deliveryTypes: [required],
  deliveryTemplateId: [required]
})

/** 将传进来的值赋值给 formData */
watch(
  () => props.propFormData,
  (data) => {
    if (!data) {
      return
    }
    copyValueToTarget(formData, data)
  },
  {
    immediate: true
  }
)

/** 表单校验 */
const emit = defineEmits(['update:activeName'])
const validate = async () => {
  if (!formRef) return
  try {
    await unref(formRef)?.validate()
    // 校验通过更新数据
    Object.assign(props.propFormData, formData)
  } catch (e) {
    message.error('【配送设置】不完善，请填写相关信息')
    emit('update:activeName', 'delivery')
    throw e // 目的截断之后的校验
  }
}
defineExpose({ validate })

/** 初始化 */
const deliveryTemplateList = ref<ExpressTemplateApi.DeliveryExpressTemplateVO[]>([]) // 运费模版
const loadDeliveryTemplates = async () => {
  try {
    deliveryTemplateList.value = await ExpressTemplateApi.getSimpleTemplateList()
    if (!formData.deliveryTemplateId && deliveryTemplateList.value.length > 0) {
      formData.deliveryTemplateId = deliveryTemplateList.value[0]!.id
    }
  } catch {
    deliveryTemplateList.value = []
  }
}

onMounted(loadDeliveryTemplates)
</script>
