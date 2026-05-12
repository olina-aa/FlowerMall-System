package com.flower.service;

import com.flower.common.PageResult;
import com.flower.entity.LogisticsWaybill;
import com.flower.mapper.MerchantLogisticsMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

/**
 * 商家端物流服务
 * 处理商家查看自身物流的业务逻辑
 * 与管理员业务完全分离，后续扩展不冲突
 */
@Service
public class MerchantLogisticsService {

    // 注入商家专属Mapper
    @Resource
    private MerchantLogisticsMapper merchantLogisticsMapper;

    /**
     * 商家查询自己的物流列表
     * @param merchantId 商家ID（必须）
     * @param status 物流状态筛选（可选）
     * @param startTime 开始时间（可选）
     * @param endTime 结束时间（可选）
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    public PageResult<LogisticsWaybill> getMerchantLogistics(
            Long merchantId, Integer status,
            String startTime, String endTime,
            Integer pageNum, Integer pageSize
    ) {
        // 计算分页起始位置
        int offset = (pageNum - 1) * pageSize;

        // 查询当前页数据
        List<LogisticsWaybill> list = merchantLogisticsMapper.selectMerchantLogisticsList(
                merchantId, status, startTime, endTime, offset, pageSize
        );

        // 查询总条数
        long total = merchantLogisticsMapper.countMerchantLogistics(
                merchantId, status, startTime, endTime
        );

        // 封装分页结果返回
        return new PageResult<>(total, list, pageNum, pageSize);
    }
}
