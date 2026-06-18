import request from './request'

export function getShopProductPage(shopId, params) {
  return request.get(`/shops/${shopId}/products/page`, { params })
}

export function getShopProductDetail(shopId, productId) {
  return request.get(`/shops/${shopId}/products/${productId}`)
}

export function createShopProduct(shopId, data) {
  return request.post(`/shops/${shopId}/products`, data)
}

export function updateShopProduct(shopId, productId, data) {
  return request.put(`/shops/${shopId}/products/${productId}`, data)
}

export function updateShopProductStatus(shopId, productId, status) {
  return request.patch(`/shops/${shopId}/products/${productId}/status`, { status })
}

export function deleteShopProduct(shopId, productId) {
  return request.delete(`/shops/${shopId}/products/${productId}`)
}

export function getShopCategoryOptions(shopId) {
  return request.get(`/shops/${shopId}/categories`)
}
