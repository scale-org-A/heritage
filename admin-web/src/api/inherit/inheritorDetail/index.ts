import request from '@/config/axios'

export interface QualificationVO {
  id?: number
  inheritorId: number
  type: string
  name: string
  level?: string
  issuer?: string
  issueDate?: string
  certificateNo?: string
  description?: string
  imageUrl?: string
  sort?: number
  status?: number
}

export interface WorkVO {
  id?: number
  inheritorId: number
  name: string
  cover?: string
  images?: string[]
  description?: string
  year?: string
  material?: string
  technique?: string
  sort?: number
  status?: number
}

export interface ProjectRelationVO {
  id?: number
  inheritorId: number
  projectId: number
  isPrimary?: boolean
  sort?: number
}

export interface ServiceRelationVO {
  id?: number
  inheritorId: number
  serviceId: number
  isRepresentative?: boolean
  sort?: number
  status?: number
}

export interface ProductRelationVO {
  id?: number
  inheritorId: number
  spuId: number
  isRepresentative?: boolean
  sort?: number
  status?: number
}

export const getQualificationPage = (params: PageParam) =>
  request.get({ url: '/inherit/inheritor-qualification/page', params })
export const createQualification = (data: QualificationVO) =>
  request.post({ url: '/inherit/inheritor-qualification/create', data })
export const updateQualification = (data: QualificationVO) =>
  request.put({ url: '/inherit/inheritor-qualification/update', data })

export const getWorkPage = (params: PageParam) =>
  request.get({ url: '/inherit/inheritor-work/page', params })
export const createWork = (data: WorkVO) => request.post({ url: '/inherit/inheritor-work/create', data })
export const updateWork = (data: WorkVO) => request.put({ url: '/inherit/inheritor-work/update', data })

export const getProjectRelationPage = (params: PageParam) =>
  request.get({ url: '/inherit/inheritor-project-relation/page', params })
export const createProjectRelation = (data: ProjectRelationVO) =>
  request.post({ url: '/inherit/inheritor-project-relation/create', data })
export const updateProjectRelation = (data: ProjectRelationVO) =>
  request.put({ url: '/inherit/inheritor-project-relation/update', data })

export const getProductRelationPage = (params: PageParam) =>
  request.get({ url: '/inherit/inheritor-product-relation/page', params })
export const createProductRelation = (data: ProductRelationVO) =>
  request.post({ url: '/inherit/inheritor-product-relation/create', data })
export const updateProductRelation = (data: ProductRelationVO) =>
  request.put({ url: '/inherit/inheritor-product-relation/update', data })

export const getServiceRelationPage = (params: PageParam) =>
  request.get({ url: '/inherit/inheritor-service-relation/page', params })
