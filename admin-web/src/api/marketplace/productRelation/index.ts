import request from '@/config/axios'

export interface ProductRelationVO {
  spuId: number
  merchantId: number
  merchantName?: string
}

export const getProductRelationBySpu = (spuId: number) =>
  request.get<ProductRelationVO | null>({
    url: '/marketplace/product-relation/get-by-spu',
    params: { spuId }
  })

export const saveProductRelation = (data: ProductRelationVO) =>
  request.put({ url: '/marketplace/product-relation/save', data })

export const getProductRelationsBySpuIds = (spuIds: number[]) =>
  request.get<ProductRelationVO[]>({
    url: '/marketplace/product-relation/list-by-spu-ids',
    params: { spuIds: spuIds.join(',') }
  })
