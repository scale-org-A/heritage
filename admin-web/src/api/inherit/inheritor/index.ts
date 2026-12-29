import request from '@/config/axios'

export interface InheritorVO {
  id?: number
  name: string
  avatar?: string
  cover?: string
  gender?: number
  phone?: string
  level?: string
  introduction?: string
  specialty?: string
  experience?: string
  displayStatus?: number
  isRecommend?: number
  recommendSort?: number
  sort?: number
  status?: number
  auditStatus?: number
  createTime?: Date
}

export const getInheritorPage = (params: PageParam) => request.get({ url: '/inherit/inheritor/page', params })
export const getInheritor = (id: number) => request.get<InheritorVO>({ url: '/inherit/inheritor/get', params: { id } })
export const createInheritor = (data: InheritorVO) => request.post({ url: '/inherit/inheritor/create', data })
export const updateInheritor = (data: InheritorVO) => request.put({ url: '/inherit/inheritor/update', data })
export const updateInheritorAudit = (data: { id: number; auditStatus: number; auditRemark?: string }) =>
  request.put({ url: '/inherit/inheritor/update-audit', data })
