package com.flower.service;

import com.flower.entity.LogisticsWaybill;

import java.util.List;

public interface LogisticsWaybillService {
    // 创建工单
    int createWaybill(LogisticsWaybill waybill);

    // 根据id查
    LogisticsWaybill getById(Long waybillId);

    // 全部列表
    List<LogisticsWaybill> listAll();

    // 物流商查看自己工单
    List<LogisticsWaybill> listByLogisticsId(Long logisticsId);

    // 商家查看自己工单
    List<LogisticsWaybill> listByMerchantId(Long merchantId);

    // 修改
    int updateWaybill(LogisticsWaybill waybill);

    // 删除
    int deleteWaybill(Long waybillId);
}
