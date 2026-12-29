import request from '@/config/axios'

export interface MarketplaceOrderItemVO {
  id?: number
  productName?: string
  skuProperties?: string
  picUrl?: string
  price?: number
  count?: number
  totalAmount?: number
}

export interface MarketplaceMerchantOrderVO {
  id?: number
  merchantId?: number
  shopId?: number
  merchantName?: string
  shopName?: string
  status?: string
  shippingType?: string
  logisticsCompanyCode?: string
  logisticsCompanyName?: string
  trackingNo?: string
  shipTime?: string
  items?: MarketplaceOrderItemVO[]
}

export interface MarketplaceOrderVO {
  id?: number
  orderNo?: string
  status?: string
  goodsAmount?: number
  deliveryAmount?: number
  discountAmount?: number
  payAmount?: number
  receiverName?: string
  receiverMobile?: string
  receiverDetailAddress?: string
  createTime?: string
  merchantOrders?: MarketplaceMerchantOrderVO[]
}

export interface MarketplaceMerchantOrderShipReqVO {
  merchantOrderId: number
  shippingType: 'EXPRESS'
  logisticsCompanyCode: string
  logisticsCompanyName: string
  trackingNo: string
  deliveryRemark?: string
}

export const getMarketplaceOrderPage = (params: PageParam) =>
  request.get({ url: '/marketplace/order/page', params })

export const getMarketplaceOrder = (id: number) =>
  request.get<MarketplaceOrderVO>({ url: '/marketplace/order/get', params: { id } })

export const devPayMarketplaceOrder = (orderId: number) =>
  request.put({ url: '/marketplace/order/dev-pay', params: { orderId } })

export const shipMarketplaceMerchantOrder = (data: MarketplaceMerchantOrderShipReqVO) =>
  request.put({ url: '/marketplace/order/merchant/ship', data })
