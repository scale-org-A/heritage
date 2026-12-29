<template>
  <ContentWrap>
    <el-form :inline="true" :model="queryParams" class="-mb-15px">
      <el-form-item label="姓名">
        <el-input v-model="queryParams.name" clearable placeholder="请输入姓名" @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <ContentWrap>
    <el-button v-hasPermi="['inherit:inheritor:create']" type="primary" plain @click="openForm('create')">新增传承人</el-button>
    <el-table v-loading="loading" :data="list" class="mt-16px">
      <el-table-column label="姓名" prop="name" min-width="120" />
      <el-table-column label="级别" prop="level" min-width="140" />
      <el-table-column label="擅长技艺" prop="specialty" min-width="180" show-overflow-tooltip />
      <el-table-column label="审核状态" width="110"><template #default="scope">{{ auditStatusText(scope.row.auditStatus) }}</template></el-table-column>
      <el-table-column label="状态" prop="status" width="90"><template #default="scope"><dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.status" /></template></el-table-column>
      <el-table-column label="创建时间" prop="createTime" :formatter="dateFormatter" width="180" />
      <el-table-column label="操作" width="150" fixed="right">
        <template #default="scope">
          <el-button v-hasPermi="['inherit:inheritor:query']" link type="primary" @click="detailRef?.open(scope.row.id)">详情</el-button>
          <el-button v-hasPermi="['inherit:inheritor:update']" link type="primary" @click="openForm('update', scope.row)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
    <Pagination v-model:limit="queryParams.pageSize" v-model:page="queryParams.pageNo" :total="total" @pagination="getList" />
  </ContentWrap>

  <Dialog v-model="dialogVisible" :title="dialogTitle" width="640px">
    <el-form ref="formRef" :model="formData" :rules="rules" label-width="90px">
      <el-form-item label="姓名" prop="name"><el-input v-model="formData.name" /></el-form-item>
      <el-form-item label="级别"><el-input v-model="formData.level" /></el-form-item>
      <el-form-item label="擅长技艺"><el-input v-model="formData.specialty" /></el-form-item>
      <el-form-item label="简介"><el-input v-model="formData.introduction" type="textarea" :rows="3" /></el-form-item>
      <el-form-item label="排序"><el-input-number v-model="formData.sort" :min="0" /></el-form-item>
    </el-form>
    <template #footer><el-button type="primary" :loading="formLoading" @click="submitForm">确定</el-button><el-button @click="dialogVisible = false">取消</el-button></template>
  </Dialog>

  <InheritorDetail ref="detailRef" @success="getList" />
</template>

<script setup lang="ts">
import { DICT_TYPE } from '@/utils/dict'
import { dateFormatter } from '@/utils/formatTime'
import * as InheritorApi from '@/api/inherit/inheritor'
import InheritorDetail from './components/InheritorDetail.vue'

defineOptions({ name: 'InheritInheritor' })
const message = useMessage()
const loading = ref(false)
const total = ref(0)
const list = ref<InheritorApi.InheritorVO[]>([])
const detailRef = ref<InstanceType<typeof InheritorDetail>>()
const queryParams = reactive({ pageNo: 1, pageSize: 10, name: '' })
const getList = async () => {
  loading.value = true
  try {
    const data = await InheritorApi.getInheritorPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally { loading.value = false }
}
const handleQuery = () => { queryParams.pageNo = 1; getList() }
const resetQuery = () => { queryParams.name = ''; handleQuery() }
const auditStatusText = (status?: number) => ({ 0: '待审核', 1: '审核通过', 2: '审核驳回' })[status ?? 0]

const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const formRef = ref()
const formType = ref<'create' | 'update'>('create')
const defaultForm = (): InheritorApi.InheritorVO => ({ name: '', level: '', specialty: '', introduction: '', sort: 0, status: 0, displayStatus: 0, isRecommend: 0, recommendSort: 0 })
const formData = ref<InheritorApi.InheritorVO>(defaultForm())
const rules = reactive({ name: [{ required: true, message: '姓名不能为空', trigger: 'blur' }] })
const openForm = async (type: 'create' | 'update', row?: InheritorApi.InheritorVO) => {
  formType.value = type
  dialogTitle.value = type === 'create' ? '新增传承人' : '编辑传承人'
  formData.value = type === 'update' && row?.id ? await InheritorApi.getInheritor(row.id) : defaultForm()
  dialogVisible.value = true
}
const submitForm = async () => {
  const valid = await formRef.value?.validate()
  if (!valid) return
  formLoading.value = true
  try {
    if (formType.value === 'create') await InheritorApi.createInheritor(formData.value)
    else await InheritorApi.updateInheritor(formData.value)
    message.success('保存成功')
    dialogVisible.value = false
    getList()
  } finally { formLoading.value = false }
}
onMounted(getList)
</script>
