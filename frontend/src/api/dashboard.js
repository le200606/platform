import request from './request'

export function getDashboardOverview() {
  return request.get('/dashboard/overview')
}
