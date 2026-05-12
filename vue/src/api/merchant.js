import request from '@/utils/request'

export function getMerchantLogisticsList(params) {
    return request.get('/merchant/logistics/list', { params })
}