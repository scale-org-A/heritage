<template>
  <div class="space-y-16px">
    <el-card shadow="never">
      <div class="flex items-center gap-12px">
        <Icon icon="ep:office-building" :size="30" class="text-[var(--el-color-primary)]" />
        <div>
          <h1 class="m-0 text-22px font-600">非遗平台管理后台</h1>
          <p class="mb-0 mt-8px text-14px text-gray-500">欢迎使用非遗平台管理系统</p>
        </div>
      </div>
    </el-card>

    <el-card shadow="never">
      <template #header>
        <span class="font-600">快捷入口</span>
      </template>
      <el-row :gutter="16">
        <el-col v-for="entry in entries" :key="entry.path" :xs="24" :sm="12" :lg="6" class="mb-12px">
          <el-card class="h-full cursor-pointer" shadow="hover" @click="router.push(entry.path)">
            <div class="flex items-center gap-12px">
              <Icon :icon="entry.icon" :size="26" :class="entry.iconClass" />
              <div>
                <div class="text-16px font-600">{{ entry.title }}</div>
                <div class="mt-6px text-13px text-gray-500">{{ entry.description }}</div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { useRouter } from 'vue-router'

defineOptions({ name: 'Index' })

const router = useRouter()
const entries = [
  {
    title: '商户管理',
    description: '维护平台经营主体',
    path: '/marketplace/merchant',
    icon: 'ep:shop',
    iconClass: 'text-[var(--el-color-primary)]'
  },
  {
    title: '商品管理',
    description: '维护商品、规格与库存',
    path: '/marketplace/product-list',
    icon: 'ep:goods',
    iconClass: 'text-[var(--el-color-success)]'
  },
  {
    title: '商品分类',
    description: '维护商城商品分类',
    path: '/marketplace/category',
    icon: 'ep:collection-tag',
    iconClass: 'text-[var(--el-color-warning)]'
  },
  {
    title: '订单管理',
    description: '查看平台交易订单',
    path: '/marketplace/order',
    icon: 'ep:document',
    iconClass: 'text-[var(--el-color-danger)]'
  }
]
</script>
