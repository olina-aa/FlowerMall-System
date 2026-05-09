package com.flower.logistics.controller;

import com.flower.logistics.entity.LogisticsWaybill;
import com.flower.logistics.service.LogisticsWaybillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/logistics/waybill")
public class LogisticsWaybillController {

    @Autowired
    private LogisticsWaybillService logisticsWaybillService;

    // 新增创建工单
    @PostMapping("/add")
    public String add(@RequestBody LogisticsWaybill waybill){
        int rows = logisticsWaybillService.createWaybill(waybill);
        return rows > 0 ? "创建成功" : "创建失败";
    }

    // 根据id查询
    @GetMapping("/get/{id}")
    public LogisticsWaybill get(@PathVariable Long id){
        return logisticsWaybillService.getById(id);
    }

    // 全部列表
    @GetMapping("/list")
    public List<LogisticsWaybill> list(){
        return logisticsWaybillService.listAll();
    }

    // 物流商自己工单
    @GetMapping("/list/logistics/{logisticsId}")
    public List<LogisticsWaybill> listLogistics(@PathVariable Long logisticsId){
        return logisticsWaybillService.listByLogisticsId(logisticsId);
    }

    // 商家自己工单
    @GetMapping("/list/merchant/{merchantId}")
    public List<LogisticsWaybill> listMerchant(@PathVariable Long merchantId){
        return logisticsWaybillService.listByMerchantId(merchantId);
    }

    // 修改
    @PostMapping("/update")
    public String update(@RequestBody LogisticsWaybill waybill){
        int rows = logisticsWaybillService.updateWaybill(waybill);
        return rows > 0 ? "修改成功" : "修改失败";
    }

    // 删除
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        int rows = logisticsWaybillService.deleteWaybill(id);
        return rows > 0 ? "删除成功" : "删除失败";
    }
}
