import request from '@/config/axios'

export interface ProductSystemVO { id: number; code: string; name: string; description?: string; iconUrl?: string; coverUrl?: string; sort?: number; status?: number }
export const getProductSystemPage = () => request.get<ProductSystemVO[]>({ url: '/heritage/product-system/page' })
