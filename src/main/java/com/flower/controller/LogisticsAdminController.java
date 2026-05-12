package com.flower.controller;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.entity.LogisticsWaybill;
import com.flower.service.LogisticsAdminService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

/**
 * 物流商管理员接口
 * 接口地址：/logistics/admin/list
 * 功能：查看自己物流商下的全部物流工单
 */
@RestController
@RequestMapping("/logistics/admin")
public class LogisticsAdminController {

    @Resource
    private LogisticsAdminService logisticsAdminService;

    /**
     * 物流管理员查询自己物流商的所有物流单
     * @param logisticsId 物流商ID（必传）
     * @param logisticsStatus 状态筛选
     * @param courierId 业务员ID筛选
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页物流列表
     */
    @GetMapping("/list")
    public Result<PageResult<LogisticsWaybill>> list(
            @RequestParam Long logisticsId,
            @RequestParam(required = false) Integer logisticsStatus,
            @RequestParam(required = false) Long courierId,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        PageResult<LogisticsWaybill> result = logisticsAdminService.getLogisticsAdminList(
                logisticsId, logisticsStatus, courierId, startTime, endTime, pageNum, pageSize
        );
        return Result.success(result);
    }
}