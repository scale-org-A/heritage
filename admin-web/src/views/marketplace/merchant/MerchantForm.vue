<template>
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="760px">
    <el-form
      ref="formRef"
      v-loading="formLoading"
      :model="formData"
      :rules="formRules"
      label-width="100px"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="商户名称" prop="name">
            <el-input v-model="formData.name" maxlength="128" placeholder="请输入商户名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="商户编码" prop="merchantNo">
            <el-input v-model="formData.merchantNo" maxlength="64" placeholder="请输入唯一商户编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="商户类型" prop="type">
            <el-select v-model="formData.type" class="!w-full" placeholder="请选择商户类型">
              <el-option label="个人" :value="1" />
              <el-option label="企业" :value="2" />
              <el-option label="其他机构" :value="3" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-radio-group v-model="formData.status">
              <el-radio :value="0">启用</el-radio>
              <el-radio :value="1">停用</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="联系人" prop="contactName">
            <el-input v-model="formData.contactName" maxlength="64" placeholder="请输入联系人" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="联系电话" prop="contactMobile">
            <el-input v-model="formData.contactMobile" maxlength="32" placeholder="请输入联系电话" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="Logo 地址" prop="logo">
            <el-input v-model="formData.logo" maxlength="512" placeholder="请输入 Logo 图片地址（可选）" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="备注" prop="description">
            <el-input
              v-model="formData.description"
              type="textarea"
              :rows="3"
              maxlength="1024"
              show-word-limit
              placeholder="请输入备注（可选）"
            />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button :disabled="formLoading" type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>

<script lang="ts" setup>
import { CommonStatusEnum } from '@/utils/constants'
import * as MerchantApi from '@/api/marketplace/merchant'

defineOptions({ name: 'MarketplaceMerchantForm' })

const message = useMessage()
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const formType = ref<'create' | 'update'>('create')
const formRef = ref()
const defaultFormData = (): MerchantApi.MerchantVO => ({
  merchantNo: '',
  name: '',
  shortName: '',
  type: 2,
  status: CommonStatusEnum.ENABLE,
  contactName: '',
  contactMobile: '',
  logo: '',
  description: ''
})
const formData = ref<MerchantApi.MerchantVO>(defaultFormData())
const formRules = reactive({
  merchantNo: [{ required: true, message: '商户编码不能为空', trigger: 'blur' }],
  name: [{ required: true, message: '商户名称不能为空', trigger: 'blur' }],
  type: [{ required: true, message: '请选择商户类型', trigger: 'change' }],
  status: [{ required: true, message: '请选择商户状态', trigger: 'change' }]
})

const resetForm = () => {
  formData.value = defaultFormData()
  formRef.value?.resetFields()
}

const open = async (type: 'create' | 'update', id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增商户' : '编辑商户'
  formType.value = type
  resetForm()
  if (type === 'update' && id) {
    formLoading.value = true
    try {
      formData.value = await MerchantApi.getMerchant(id)
    } finally {
      formLoading.value = false
    }
  }
}

defineExpose({ open })
const emit = defineEmits(['success'])

const submitForm = async () => {
  const valid = await formRef.value?.validate()
  if (!valid) return
  formLoading.value = true
  try {
    if (formType.value === 'create') {
      await MerchantApi.createMerchant(formData.value)
      message.success('新增成功')
    } else {
      await MerchantApi.updateMerchant(formData.value)
      message.success('修改成功')
    }
    dialogVisible.value = false
    emit('success')
  } finally {
    formLoading.value = false
  }
}
</script>
