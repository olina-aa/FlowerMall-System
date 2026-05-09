package com.flower.logistics.service;

import com.flower.logistics.entity.LogisticsWaybill;
import com.flower.logistics.mapper.LogisticsWaybillMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogisticsWaybillServiceImpl implements LogisticsWaybillService{
    @Autowired
    private LogisticsWaybillMapper logisticsWaybillMapper;

    @Override
    public int createWaybill(LogisticsWaybill waybill) {
        // 生成物流单号
        waybill.setWaybillNo("YW" + System.currentTimeMillis());
        // 默认待揽件
        if(waybill.getLogisticsStatus() == null){
            waybill.setLogisticsStatus(0);
        }
        return logisticsWaybillMapper.insertWaybill(waybill);
    }

    @Override
    public LogisticsWaybill getById(Long waybillId) {
        return logisticsWaybillMapper.selectById(waybillId);
    }

    @Override
    public List<LogisticsWaybill> listAll() {
        return logisticsWaybillMapper.selectAll();
    }

    @Override
    public List<LogisticsWaybill> listByLogisticsId(Long logisticsId) {
        return logisticsWaybillMapper.selectByLogisticsId(logisticsId);
    }

    @Override
    public List<LogisticsWaybill> listByMerchantId(Long merchantId) {
        return logisticsWaybillMapper.selectByMerchantId(merchantId);
    }

    @Override
    public int updateWaybill(LogisticsWaybill waybill) {
        return logisticsWaybillMapper.updateWaybill(waybill);
    }

    @Override
    public int deleteWaybill(Long waybillId) {
        return logisticsWaybillMapper.deleteById(waybillId);
    }
}
