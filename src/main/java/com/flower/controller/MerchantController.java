package com.flower.controller;

import com.flower.common.PageResult;
import com.flower.common.Result;
import com.flower.entity.LogisticsWaybill;
import com.flower.service.MerchantLogisticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

/**
 * 商家端物流接口
 * 接口地址：/merchant/logistics/list
 * 功能：商家只能查看自己店铺订单的物流信息
 */
@RestController
@RequestMapping("/merchant/logistics")
public class MerchantController {

    @Resource
    private MerchantLogisticsService merchantLogisticsService;

    /**
     * 商家查询自己的物流列表
     * @param merchantId 商家ID
     * @param logisticsStatus 状态筛选
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 物流列表
     */
    @GetMapping("/list")
    public Result<PageResult<LogisticsWaybill>> list(
            @RequestParam Long merchantId,
            @RequestParam(required = false) Integer logisticsStatus,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        PageResult<LogisticsWaybill> result = merchantLogisticsService.getMerchantLogistics(
                merchantId, logisticsStatus, startTime, endTime, pageNum, pageSize
        );
        return Result.success(result);
    }
}
