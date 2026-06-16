import request from './request'

export function getOrderPage(params) {
  return request.get('/orders/page', { params })
}
