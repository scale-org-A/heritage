import request from '@/config/axios'

export interface MerchantVO {
  id?: number
  merchantNo: string
  name: string
  shortName?: string
  type: number
  status: number
  contactName?: string
  contactMobile?: string
  logo?: string
  description?: string
  auditStatus?: number
  createTime?: Date
  updateTime?: Date
}

export const getMerchantPage = (params: PageParam) =>
  request.get({ url: '/marketplace/merchant/page', params })
export const getMerchant = (id: number) =>
  request.get<MerchantVO>({ url: '/marketplace/merchant/get', params: { id } })
export const createMerchant = (data: MerchantVO) =>
  request.post({ url: '/marketplace/merchant/create', data })
export const updateMerchant = (data: MerchantVO) =>
  request.put({ url: '/marketplace/merchant/update', data })
export const updateMerchantStatus = (id: number, status: number) =>
  request.put({ url: '/marketplace/merchant/update-status', data: { id, status } })
