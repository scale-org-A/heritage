<template>
  <Dialog v-model="visible" :title="title" width="1040px" max-height="78vh">
    <el-tabs v-if="detail" v-model="activeTab" @tab-change="loadCurrentTab">
      <el-tab-pane label="基本信息" name="basic">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="姓名">{{ detail.name }}</el-descriptions-item>
          <el-descriptions-item label="级别">{{ detail.level || '-' }}</el-descriptions-item>
          <el-descriptions-item label="擅长技艺">{{ detail.specialty || '-' }}</el-descriptions-item>
          <el-descriptions-item label="审核状态">{{ auditStatusText(detail.auditStatus) }}</el-descriptions-item>
          <el-descriptions-item label="简介" :span="2">{{ detail.introduction || '-' }}</el-descriptions-item>
          <el-descriptions-item label="审核备注" :span="2">{{ detail.auditRemark || '-' }}</el-descriptions-item>
        </el-descriptions>
        <div class="audit-actions" v-if="detail.auditStatus !== 1">
          <el-button v-hasPermi="['inherit:inheritor:audit']" type="success" @click="audit(1)">审核通过</el-button>
          <el-button v-hasPermi="['inherit:inheritor:audit']" type="danger" plain @click="audit(2)">审核驳回</el-button>
        </div>
      </el-tab-pane>

      <el-tab-pane label="资质信息" name="qualification">
        <div class="tab-toolbar">
          <el-button v-hasPermi="['inherit:inheritor-qualification:create']" type="primary" plain @click="openQualification()">新增资质</el-button>
        </div>
        <el-table v-loading="qualificationLoading" :data="qualifications">
          <el-table-column label="资质名称" prop="name" min-width="180" />
          <el-table-column label="类型" prop="type" min-width="120" />
          <el-table-column label="级别" prop="level" min-width="100" />
          <el-table-column label="颁发机构" prop="issuer" min-width="140" />
          <el-table-column label="获得时间" prop="issueDate" width="120" />
          <el-table-column label="操作" width="90" fixed="right">
            <template #default="scope"><el-button v-hasPermi="['inherit:inheritor-qualification:update']" link type="primary" @click="openQualification(scope.row)">编辑</el-button></template>
          </el-table-column>
        </el-table>
        <el-empty v-if="!qualificationLoading && qualifications.length === 0" description="暂无资质信息" />
      </el-tab-pane>

      <el-tab-pane label="代表作品" name="work">
        <div class="tab-toolbar">
          <el-button v-hasPermi="['inherit:inheritor-work:create']" type="primary" plain @click="openWork()">新增作品</el-button>
        </div>
        <el-table v-loading="workLoading" :data="works">
          <el-table-column label="封面" width="88"><template #default="scope"><el-image v-if="scope.row.cover" :src="scope.row.cover" fit="cover" class="cover" /><span v-else>-</span></template></el-table-column>
          <el-table-column label="作品名称" prop="name" min-width="180" />
          <el-table-column label="年份" prop="year" width="100" />
          <el-table-column label="材质" prop="material" min-width="120" />
          <el-table-column label="工艺" prop="technique" min-width="120" />
          <el-table-column label="操作" width="90" fixed="right"><template #default="scope"><el-button v-hasPermi="['inherit:inheritor-work:update']" link type="primary" @click="openWork(scope.row)">编辑</el-button></template></el-table-column>
        </el-table>
        <el-empty v-if="!workLoading && works.length === 0" description="暂无代表作品" />
      </el-tab-pane>

      <el-tab-pane label="非遗关联" name="project">
        <div class="tab-toolbar"><el-button v-hasPermi="['inherit:inheritor-project-relation:create']" type="primary" plain @click="openProjectRelation()">新增关联</el-button></div>
        <el-table v-loading="projectLoading" :data="projectRelations">
          <el-table-column label="非遗项目 ID" prop="projectId" min-width="160" />
          <el-table-column label="主关联" width="100"><template #default="scope"><el-tag :type="scope.row.isPrimary ? 'success' : 'info'">{{ scope.row.isPrimary ? '是' : '否' }}</el-tag></template></el-table-column>
          <el-table-column label="排序" prop="sort" width="100" />
          <el-table-column label="操作" width="90" fixed="right"><template #default="scope"><el-button v-hasPermi="['inherit:inheritor-project-relation:update']" link type="primary" @click="openProjectRelation(scope.row)">编辑</el-button></template></el-table-column>
        </el-table>
        <el-empty v-if="!projectLoading && projectRelations.length === 0" description="暂无非遗项目关联" />
      </el-tab-pane>

      <el-tab-pane label="商品关联" name="product">
        <div class="tab-toolbar"><el-button v-hasPermi="['inherit:inheritor-product-relation:create']" type="primary" plain @click="openProductRelation()">新增关联</el-button></div>
        <el-table v-loading="productLoading" :data="productRelations">
          <el-table-column label="商品 SPU ID" prop="spuId" min-width="160" />
          <el-table-column label="代表商品" width="110"><template #default="scope"><el-tag :type="scope.row.isRepresentative ? 'success' : 'info'">{{ scope.row.isRepresentative ? '是' : '否' }}</el-tag></template></el-table-column>
          <el-table-column label="状态" width="90"><template #default="scope">{{ scope.row.status === 0 ? '启用' : '停用' }}</template></el-table-column>
          <el-table-column label="排序" prop="sort" width="100" />
          <el-table-column label="操作" width="90" fixed="right"><template #default="scope"><el-button v-hasPermi="['inherit:inheritor-product-relation:update']" link type="primary" @click="openProductRelation(scope.row)">编辑</el-button></template></el-table-column>
        </el-table>
        <el-empty v-if="!productLoading && productRelations.length === 0" description="暂无商品关联" />
      </el-tab-pane>

      <el-tab-pane label="服务关联" name="service">
        <el-table v-loading="serviceLoading" :data="serviceRelations">
          <el-table-column label="服务 ID" prop="serviceId" min-width="160" />
          <el-table-column label="代表服务" width="110"><template #default="scope"><el-tag :type="scope.row.isRepresentative ? 'success' : 'info'">{{ scope.row.isRepresentative ? '是' : '否' }}</el-tag></template></el-table-column>
          <el-table-column label="排序" prop="sort" width="100" />
        </el-table>
        <el-empty v-if="!serviceLoading && serviceRelations.length === 0" description="暂无可关联服务" />
      </el-tab-pane>
    </el-tabs>
  </Dialog>

  <Dialog v-model="qualificationVisible" :title="qualificationForm.id ? '编辑资质' : '新增资质'" width="600px">
    <el-form ref="qualificationFormRef" :model="qualificationForm" :rules="qualificationRules" label-width="90px">
      <el-form-item label="资质名称" prop="name"><el-input v-model="qualificationForm.name" /></el-form-item>
      <el-form-item label="类型" prop="type"><el-input v-model="qualificationForm.type" /></el-form-item>
      <el-form-item label="级别"><el-input v-model="qualificationForm.level" /></el-form-item>
      <el-form-item label="颁发机构"><el-input v-model="qualificationForm.issuer" /></el-form-item>
      <el-form-item label="获得时间"><el-date-picker v-model="qualificationForm.issueDate" type="date" value-format="YYYY-MM-DD" /></el-form-item>
      <el-form-item label="说明"><el-input v-model="qualificationForm.description" type="textarea" /></el-form-item>
    </el-form>
    <template #footer><el-button type="primary" :loading="saving" @click="saveQualification">保存</el-button><el-button @click="qualificationVisible = false">取消</el-button></template>
  </Dialog>

  <Dialog v-model="workVisible" :title="workForm.id ? '编辑作品' : '新增作品'" width="600px">
    <el-form ref="workFormRef" :model="workForm" :rules="workRules" label-width="90px">
      <el-form-item label="作品名称" prop="name"><el-input v-model="workForm.name" /></el-form-item>
      <el-form-item label="封面地址"><el-input v-model="workForm.cover" /></el-form-item>
      <el-form-item label="年份"><el-input v-model="workForm.year" /></el-form-item>
      <el-form-item label="材质"><el-input v-model="workForm.material" /></el-form-item>
      <el-form-item label="工艺"><el-input v-model="workForm.technique" /></el-form-item>
      <el-form-item label="简介"><el-input v-model="workForm.description" type="textarea" /></el-form-item>
    </el-form>
    <template #footer><el-button type="primary" :loading="saving" @click="saveWork">保存</el-button><el-button @click="workVisible = false">取消</el-button></template>
  </Dialog>

  <Dialog v-model="projectVisible" :title="projectForm.id ? '编辑非遗关联' : '新增非遗关联'" width="520px">
    <el-form ref="projectFormRef" :model="projectForm" :rules="projectRules" label-width="100px">
      <el-form-item label="非遗项目 ID" prop="projectId"><el-input-number v-model="projectForm.projectId" :min="1" /></el-form-item>
      <el-form-item label="主关联"><el-switch v-model="projectForm.isPrimary" /></el-form-item>
      <el-form-item label="排序"><el-input-number v-model="projectForm.sort" :min="0" /></el-form-item>
    </el-form>
    <template #footer><el-button type="primary" :loading="saving" @click="saveProjectRelation">保存</el-button><el-button @click="projectVisible = false">取消</el-button></template>
  </Dialog>

  <Dialog v-model="productVisible" :title="productForm.id ? '编辑商品关联' : '新增商品关联'" width="520px">
    <el-form ref="productFormRef" :model="productForm" :rules="productRules" label-width="100px">
      <el-form-item label="商品 SPU ID" prop="spuId"><el-input-number v-model="productForm.spuId" :min="1" /></el-form-item>
      <el-form-item label="代表商品"><el-switch v-model="productForm.isRepresentative" /></el-form-item>
      <el-form-item label="状态"><el-radio-group v-model="productForm.status"><el-radio :value="0">启用</el-radio><el-radio :value="1">停用</el-radio></el-radio-group></el-form-item>
      <el-form-item label="排序"><el-input-number v-model="productForm.sort" :min="0" /></el-form-item>
    </el-form>
    <template #footer><el-button type="primary" :loading="saving" @click="saveProductRelation">保存</el-button><el-button @click="productVisible = false">取消</el-button></template>
  </Dialog>
</template>

<script setup lang="ts">
import * as InheritorApi from '@/api/inherit/inheritor'
import * as DetailApi from '@/api/inherit/inheritorDetail'

const emit = defineEmits<{ (e: 'success'): void }>()
const message = useMessage()
const visible = ref(false)
const title = ref('传承人详情')
const activeTab = ref('basic')
const inheritorId = ref<number>()
const detail = ref<InheritorApi.InheritorVO & { auditRemark?: string }>()
const saving = ref(false)

const qualifications = ref<DetailApi.QualificationVO[]>([])
const works = ref<DetailApi.WorkVO[]>([])
const projectRelations = ref<DetailApi.ProjectRelationVO[]>([])
const productRelations = ref<DetailApi.ProductRelationVO[]>([])
const serviceRelations = ref<DetailApi.ServiceRelationVO[]>([])
const qualificationLoading = ref(false)
const workLoading = ref(false)
const projectLoading = ref(false)
const productLoading = ref(false)
const serviceLoading = ref(false)

const qualificationVisible = ref(false)
const workVisible = ref(false)
const projectVisible = ref(false)
const productVisible = ref(false)
const qualificationFormRef = ref()
const workFormRef = ref()
const projectFormRef = ref()
const productFormRef = ref()
const qualificationForm = reactive<DetailApi.QualificationVO>({ inheritorId: 0, name: '', type: '', sort: 0, status: 0 })
const workForm = reactive<DetailApi.WorkVO>({ inheritorId: 0, name: '', images: [], sort: 0, status: 0 })
const projectForm = reactive<DetailApi.ProjectRelationVO>({ inheritorId: 0, projectId: 0, isPrimary: false, sort: 0 })
const productForm = reactive<DetailApi.ProductRelationVO>({ inheritorId: 0, spuId: 0, isRepresentative: false, sort: 0, status: 0 })
const qualificationRules = { name: [{ required: true, message: '请输入资质名称', trigger: 'blur' }], type: [{ required: true, message: '请输入资质类型', trigger: 'blur' }] }
const workRules = { name: [{ required: true, message: '请输入作品名称', trigger: 'blur' }] }
const projectRules = { projectId: [{ required: true, message: '请选择非遗项目', trigger: 'change' }] }
const productRules = { spuId: [{ required: true, message: '请选择商品', trigger: 'change' }] }

const auditStatusText = (status?: number) => ({ 0: '待审核', 1: '审核通过', 2: '审核驳回' })[status ?? 0]
const resetObject = <T extends object>(target: T, source: T) => Object.assign(target, source)

const loadQualifications = async () => {
  if (!inheritorId.value) return
  qualificationLoading.value = true
  try { qualifications.value = (await DetailApi.getQualificationPage({ pageNo: 1, pageSize: 100, inheritorId: inheritorId.value })).list || [] } finally { qualificationLoading.value = false }
}
const loadWorks = async () => {
  if (!inheritorId.value) return
  workLoading.value = true
  try { works.value = (await DetailApi.getWorkPage({ pageNo: 1, pageSize: 100, inheritorId: inheritorId.value })).list || [] } finally { workLoading.value = false }
}
const loadProjectRelations = async () => {
  if (!inheritorId.value) return
  projectLoading.value = true
  try { projectRelations.value = (await DetailApi.getProjectRelationPage({ pageNo: 1, pageSize: 100, inheritorId: inheritorId.value })).list || [] } finally { projectLoading.value = false }
}
const loadProductRelations = async () => {
  if (!inheritorId.value) return
  productLoading.value = true
  try { productRelations.value = (await DetailApi.getProductRelationPage({ pageNo: 1, pageSize: 100, inheritorId: inheritorId.value })).list || [] } finally { productLoading.value = false }
}
const loadServiceRelations = async () => {
  if (!inheritorId.value) return
  serviceLoading.value = true
  try { serviceRelations.value = (await DetailApi.getServiceRelationPage({ pageNo: 1, pageSize: 100, inheritorId: inheritorId.value })).list || [] } finally { serviceLoading.value = false }
}
const loadCurrentTab = () => {
  if (activeTab.value === 'qualification') loadQualifications()
  if (activeTab.value === 'work') loadWorks()
  if (activeTab.value === 'project') loadProjectRelations()
  if (activeTab.value === 'product') loadProductRelations()
  if (activeTab.value === 'service') loadServiceRelations()
}
const open = async (id: number) => {
  inheritorId.value = id
  activeTab.value = 'basic'
  detail.value = await InheritorApi.getInheritor(id) as InheritorApi.InheritorVO & { auditRemark?: string }
  visible.value = true
}
const audit = async (auditStatus: number) => {
  if (!detail.value?.id) return
  await InheritorApi.updateInheritorAudit({ id: detail.value.id, auditStatus })
  detail.value = await InheritorApi.getInheritor(detail.value.id) as InheritorApi.InheritorVO & { auditRemark?: string }
  message.success('审核状态已更新')
  emit('success')
}

const openQualification = (row?: DetailApi.QualificationVO) => {
  resetObject(qualificationForm, row ? { ...row } : { inheritorId: inheritorId.value!, name: '', type: '', sort: 0, status: 0 })
  qualificationVisible.value = true
}
const saveQualification = async () => {
  if (!(await qualificationFormRef.value?.validate())) return
  saving.value = true
  try { qualificationForm.id ? await DetailApi.updateQualification(qualificationForm) : await DetailApi.createQualification(qualificationForm); message.success('保存成功'); qualificationVisible.value = false; loadQualifications(); emit('success') } finally { saving.value = false }
}
const openWork = (row?: DetailApi.WorkVO) => {
  resetObject(workForm, row ? { ...row, images: row.images || [] } : { inheritorId: inheritorId.value!, name: '', images: [], sort: 0, status: 0 })
  workVisible.value = true
}
const saveWork = async () => {
  if (!(await workFormRef.value?.validate())) return
  saving.value = true
  try { workForm.id ? await DetailApi.updateWork(workForm) : await DetailApi.createWork(workForm); message.success('保存成功'); workVisible.value = false; loadWorks(); emit('success') } finally { saving.value = false }
}
const openProjectRelation = (row?: DetailApi.ProjectRelationVO) => {
  resetObject(projectForm, row ? { ...row } : { inheritorId: inheritorId.value!, projectId: 0, isPrimary: false, sort: 0 })
  projectVisible.value = true
}
const saveProjectRelation = async () => {
  if (!(await projectFormRef.value?.validate())) return
  saving.value = true
  try { projectForm.id ? await DetailApi.updateProjectRelation(projectForm) : await DetailApi.createProjectRelation(projectForm); message.success('保存成功'); projectVisible.value = false; loadProjectRelations(); emit('success') } finally { saving.value = false }
}
const openProductRelation = (row?: DetailApi.ProductRelationVO) => {
  resetObject(productForm, row ? { ...row } : { inheritorId: inheritorId.value!, spuId: 0, isRepresentative: false, sort: 0, status: 0 })
  productVisible.value = true
}
const saveProductRelation = async () => {
  if (!(await productFormRef.value?.validate())) return
  saving.value = true
  try { productForm.id ? await DetailApi.updateProductRelation(productForm) : await DetailApi.createProductRelation(productForm); message.success('保存成功'); productVisible.value = false; loadProductRelations(); emit('success') } finally { saving.value = false }
}

defineExpose({ open })
</script>

<style scoped>
.tab-toolbar { margin-bottom: 12px; }
.audit-actions { margin-top: 16px; }
.cover { width: 56px; height: 56px; border-radius: 4px; }
</style>
