<template>
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="编码" prop="code" min-width="150" />
      <el-table-column label="名称" prop="name" min-width="160" />
      <el-table-column label="简介" prop="description" min-width="260" show-overflow-tooltip />
      <el-table-column label="排序" prop="sort" width="90" />
      <el-table-column label="状态" prop="status" width="100"><template #default="scope"><dict-tag :type="DICT_TYPE.COMMON_STATUS" :value="scope.row.status" /></template></el-table-column>
    </el-table>
  </ContentWrap>
</template>
<script setup lang="ts">
import { DICT_TYPE } from '@/utils/dict'
import * as ProductSystemApi from '@/api/heritage/productSystem'
defineOptions({ name: 'HeritageProductSystem' })
const loading = ref(false)
const list = ref<ProductSystemApi.ProductSystemVO[]>([])
const getList = async () => { loading.value = true; try { list.value = await ProductSystemApi.getProductSystemPage() } finally { loading.value = false } }
onMounted(getList)
</script>
