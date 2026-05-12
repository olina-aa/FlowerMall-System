package com.flower.entity;

import java.time.LocalDateTime;

/**
 * 物流工单实体
 * 对应数据库表：logistics_waybill
 * 核心：存储每一个订单的物流配送全信息
 */
public class LogisticsWaybill {
    private Long waybillId;          // 物流工单ID
    private Long orderId;            // 关联订单ID
    private String waybillNo;        // 物流单号
    private Long logisticsId;        // 物流商ID
    private Long courierId;          // 配送业务员ID
    private String receiverName;     // 收货人姓名
    private String receiverPhone;    // 收货人电话
    private String receiverAddress;  // 收货地址
    private String senderName;       // 发货人姓名
    private String senderPhone;      // 发货人电话
    private String senderAddress;    // 发货地址
    private Integer orderType;       // 订单类型 1普通 2冷链
    private Integer logisticsStatus; // 物流状态 0待揽件...4已签收
    private LocalDateTime createTime;// 创建时间
    private LocalDateTime updateTime;// 更新时间

    public LogisticsWaybill() {}

    // 以下是所有字段的 getter/setter
    public Long getWaybillId() { return waybillId; }
    public void setWaybillId(Long waybillId) { this.waybillId = waybillId; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public String getWaybillNo() { return waybillNo; }
    public void setWaybillNo(String waybillNo) { this.waybillNo = waybillNo; }
    public Long getLogisticsId() { return logisticsId; }
    public void setLogisticsId(Long logisticsId) { this.logisticsId = logisticsId; }
    public Long getCourierId() { return courierId; }
    public void setCourierId(Long courierId) { this.courierId = courierId; }
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    public String getReceiverPhone() { return receiverPhone; }
    public void setReceiverPhone(String receiverPhone) { this.receiverPhone = receiverPhone; }
    public String getReceiverAddress() { return receiverAddress; }
    public void setReceiverAddress(String receiverAddress) { this.receiverAddress = receiverAddress; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getSenderPhone() { return senderPhone; }
    public void setSenderPhone(String senderPhone) { this.senderPhone = senderPhone; }
    public String getSenderAddress() { return senderAddress; }
    public void setSenderAddress(String senderAddress) { this.senderAddress = senderAddress; }
    public Integer getOrderType() { return orderType; }
    public void setOrderType(Integer orderType) { this.orderType = orderType; }
    public Integer getLogisticsStatus() { return logisticsStatus; }
    public void setLogisticsStatus(Integer logisticsStatus) { this.logisticsStatus = logisticsStatus; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
