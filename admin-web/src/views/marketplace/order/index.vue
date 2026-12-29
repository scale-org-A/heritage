<template>
  <ContentWrap>
    <el-form :inline="true" class="-mb-15px">
      <el-form-item label="订单号">
        <el-input v-model="queryParams.orderNo" clearable class="!w-180px" placeholder="请输入订单号" @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item label="所属商户">
        <el-select v-model="queryParams.merchantId" clearable class="!w-180px" placeholder="请选择商户">
          <el-option v-for="merchant in merchants" :key="merchant.id" :label="merchant.merchantName" :value="merchant.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="订单状态">
        <el-select v-model="queryParams.status" clearable class="!w-180px" placeholder="全部">
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间">
        <el-date-picker v-model="queryParams.createTime" type="datetimerange" value-format="YYYY-MM-DD HH:mm:ss" class="!w-360px" />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon class="mr-5px" icon="ep:search" />查询</el-button>
        <el-button @click="resetQuery"><Icon class="mr-5px" icon="ep:refresh" />重置</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="订单号" min-width="220" prop="orderNo" />
      <el-table-column label="商户" min-width="160">
        <template #default="scope">{{ merchantName(scope.row) }}</template>
      </el-table-column>
      <el-table-column label="状态" width="110">
        <template #default="scope"><el-tag>{{ statusText(scope.row.status) }}</el-tag></template>
      </el-table-column>
      <el-table-column label="实付金额" width="130">
        <template #default="scope">¥{{ formatPrice(scope.row.payAmount) }}</template>
      </el-table-column>
      <el-table-column :formatter="dateFormatter" align="center" label="创建时间" prop="createTime" width="180" />
      <el-table-column align="center" fixed="right" label="操作" width="170">
        <template #default="scope">
          <el-button v-hasPermi="['marketplace:order:query']" link type="primary" @click="openDetail(scope.row.id)">详情</el-button>
          <el-button
            v-if="scope.row.status === 'WAIT_PAY'"
            v-hasPermi="['marketplace:order:update']"
            link
            type="primary"
            @click="handleDevPay(scope.row)"
          >
            模拟支付
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <Pagination v-model:limit="queryParams.pageSize" v-model:page="queryParams.pageNo" :total="total" @pagination="getList" />
  </ContentWrap>

  <el-dialog v-model="detailVisible" title="Marketplace 订单详情" width="760px">
    <template v-if="detail">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="订单号">{{ detail.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ statusText(detail.status) }}</el-descriptions-item>
        <el-descriptions-item label="收货人">{{ detail.receiverName }}</el-descriptions-item>
        <el-descriptions-item label="收货地址">{{ detail.receiverDetailAddress }}</el-descriptions-item>
        <el-descriptions-item label="实付金额">¥{{ formatPrice(detail.payAmount) }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ detail.createTime }}</el-descriptions-item>
      </el-descriptions>
      <el-divider content-position="left">商户订单与商品明细</el-divider>
      <div v-for="merchantOrder in detail.merchantOrders || []" :key="merchantOrder.id" class="group">
        <div class="group-header">
          <b>{{ merchantOrder.merchantName || merchantOrder.shopName }}</b>
          <span class="status">{{ statusText(merchantOrder.status) }}</span>
          <el-button
            v-if="merchantOrder.status === 'WAIT_SHIP'"
            v-hasPermi="['marketplace:order:update']"
            link
            type="primary"
            @click="openShip(merchantOrder)"
          >
            发货
          </el-button>
        </div>
        <div v-if="merchantOrder.logisticsCompanyName" class="logistics">
          {{ merchantOrder.logisticsCompanyName }} · {{ merchantOrder.trackingNo }}
        </div>
        <div v-for="item in merchantOrder.items || []" :key="item.id" class="item">
          {{ item.productName }} {{ item.skuProperties }} × {{ item.count }} · ¥{{ formatPrice(item.price) }}
        </div>
      </div>
    </template>
  </el-dialog>

  <el-dialog v-model="shipVisible" title="订单发货" width="500px">
    <el-form ref="shipFormRef" :model="shipForm" :rules="shipRules" label-width="100px">
      <el-form-item label="物流公司" prop="logisticsCompanyName">
        <el-input v-model="shipForm.logisticsCompanyName" placeholder="例如：DEV Express" />
      </el-form-item>
      <el-form-item label="物流单号" prop="trackingNo">
        <el-input v-model="shipForm.trackingNo" placeholder="请输入物流单号" />
      </el-form-item>
      <el-form-item label="发货备注" prop="deliveryRemark">
        <el-input v-model="shipForm.deliveryRemark" maxlength="255" show-word-limit type="textarea" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="shipVisible = false">取消</el-button>
      <el-button :loading="shipSubmitting" type="primary" @click="handleShip">确认发货</el-button>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import type { FormInstance, FormRules } from 'element-plus'
import { dateFormatter } from '@/utils/formatTime'
import * as MarketplaceOrderApi from '@/api/marketplace/order'
import * as MarketplaceMerchantApi from '@/api/marketplace/merchant'

defineOptions({ name: 'MarketplaceOrder' })

const loading = ref(false)
const total = ref(0)
const list = ref<MarketplaceOrderApi.MarketplaceOrderVO[]>([])
const merchants = ref<MarketplaceMerchantApi.MerchantVO[]>([])
const detail = ref<MarketplaceOrderApi.MarketplaceOrderVO>()
const detailVisible = ref(false)
const queryParams = reactive({ pageNo: 1, pageSize: 10, orderNo: undefined as string | undefined, merchantId: undefined as number | undefined, status: undefined as string | undefined, createTime: undefined as string[] | undefined })
const shipVisible = ref(false)
const shipSubmitting = ref(false)
const shipFormRef = ref<FormInstance>()
const shipForm = reactive<MarketplaceOrderApi.MarketplaceMerchantOrderShipReqVO>({
  merchantOrderId: 0,
  shippingType: 'EXPRESS',
  logisticsCompanyCode: 'DEV',
  logisticsCompanyName: 'DEV Express',
  trackingNo: '',
  deliveryRemark: ''
})
const shipRules: FormRules = {
  logisticsCompanyName: [{ required: true, message: '请输入物流公司', trigger: 'blur' }],
  trackingNo: [{ required: true, message: '请输入物流单号', trigger: 'blur' }]
}

const statusOptions = [
  { label: '待付款', value: 'WAIT_PAY' },
  { label: '待发货', value: 'WAIT_SHIP' },
  { label: '待收货', value: 'WAIT_RECEIVE' },
  { label: '已完成', value: 'COMPLETED' },
  { label: '已取消', value: 'CANCELLED' }
]
const statusText = (value?: string) =>
  statusOptions.find((item) => item.value === value)?.label ||
  ({ PAID: '待发货', SHIPPED: '待收货' }[value || ''] ?? value ?? '--')
const formatPrice = (amount?: number) => ((Number(amount) || 0) / 100).toFixed(2)
const merchantName = (order: MarketplaceOrderApi.MarketplaceOrderVO) =>
  order.merchantOrders?.map((item) => item.merchantName || item.shopName).filter(Boolean).join('、') || '--'

const getList = async () => {
  loading.value = true
  try {
    const data = await MarketplaceOrderApi.getMarketplaceOrderPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}
const resetQuery = () => {
  queryParams.orderNo = undefined
  queryParams.merchantId = undefined
  queryParams.status = undefined
  queryParams.createTime = undefined
  handleQuery()
}
const openDetail = async (id?: number) => {
  if (!id) return
  detail.value = await MarketplaceOrderApi.getMarketplaceOrder(id)
  detailVisible.value = true
}
const refreshDetail = async () => {
  if (detail.value?.id) await openDetail(detail.value.id)
  await getList()
}
const handleDevPay = async (order: MarketplaceOrderApi.MarketplaceOrderVO) => {
  if (!order.id) return
  await ElMessageBox.confirm('仅用于本地开发验收，确认将该待付款订单标记为已支付？', '模拟支付确认', { type: 'warning' })
  await MarketplaceOrderApi.devPayMarketplaceOrder(order.id)
  ElMessage.success('模拟支付成功')
  await refreshDetail()
}
const openShip = (merchantOrder: MarketplaceOrderApi.MarketplaceMerchantOrderVO) => {
  if (!merchantOrder.id) return
  shipForm.merchantOrderId = merchantOrder.id
  shipForm.logisticsCompanyCode = 'DEV'
  shipForm.logisticsCompanyName = 'DEV Express'
  shipForm.trackingNo = ''
  shipForm.deliveryRemark = ''
  shipVisible.value = true
}
const handleShip = async () => {
  const valid = await shipFormRef.value?.validate().catch(() => false)
  if (!valid) return
  shipSubmitting.value = true
  try {
    await MarketplaceOrderApi.shipMarketplaceMerchantOrder({ ...shipForm })
    ElMessage.success('发货成功')
    shipVisible.value = false
    await refreshDetail()
  } finally {
    shipSubmitting.value = false
  }
}

onMounted(async () => {
  const result = await MarketplaceMerchantApi.getMerchantPage({ pageNo: 1, pageSize: 100, status: 0 })
  merchants.value = result.list
  await getList()
})
</script>

<style lang="scss" scoped>
.group { margin-bottom: 16px; }
.group-header { display: flex; align-items: center; gap: 12px; }
.status, .logistics, .item { color: var(--el-text-color-regular); }
.logistics, .item { margin-top: 8px; }
</style>
