import request from '@/utils/request'

export function getLogisticsAdminList(params) {
    return request.get('/logistics/admin/list', { params })
}