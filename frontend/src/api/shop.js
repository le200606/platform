import request from './request'

export function getShopPage(params) {
  return request.get('/shops/page', { params })
}

export function getShopDetail(id) {
  return request.get(`/shops/${id}`)
}
