package com.flower.service;

import com.flower.common.PageResult;
import com.flower.entity.LogisticsWaybill;
import com.flower.mapper.LogisticsAdminMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

/**
 * 物流商管理员服务
 * 职责：处理物流商查看自己所有物流单
 * 独立业务，不与商家、业务员混合
 */
@Service
public class LogisticsAdminService {

    // 注入物流管理员专属Mapper
    @Resource
    private LogisticsAdminMapper logisticsAdminMapper;

    /**
     * 物流管理员查询自己物流商下的所有物流单
     * @param logisticsId 物流商ID（必须）
     * @param status 状态筛选
     * @param courierId 业务员筛选
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页数据
     */
    public PageResult<LogisticsWaybill> getLogisticsAdminList(
            Long logisticsId, Integer status, Long courierId,
            String startTime, String endTime,
            Integer pageNum, Integer pageSize
    ) {
        int offset = (pageNum - 1) * pageSize;

        // 查询列表
        List<LogisticsWaybill> list = logisticsAdminMapper.selectLogisticsAdminList(
                logisticsId, status, courierId, startTime, endTime, offset, pageSize
        );

        // 查询总数
        long total = logisticsAdminMapper.countLogisticsAdmin(
                logisticsId, status, courierId, startTime, endTime
        );

        return new PageResult<>(total, list, pageNum, pageSize);
    }
}