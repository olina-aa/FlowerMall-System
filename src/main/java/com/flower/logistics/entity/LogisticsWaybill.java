package com.flower.logistics.entity;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class LogisticsWaybill {
    private Long waybillId;
    private Long orderId;
    private String waybillNo;
    private Long logisticsId;    // 物流商ID
    private Long courierId;      // 业务员ID
    private String receiverName;
    private String receiverPhone;
    private String receiverAddress;
    private String senderName;
    private String senderPhone;
    private String senderAddress;
    private Integer orderType;    // 1普通 2冷链
    private Integer logisticsStatus;
    private Date createTime;

    public Long getWaybillId() {return waybillId;}
    public void setWaybillId(Long waybillId) {this.waybillId = waybillId;}

    public String getWaybillNo() {return waybillNo;}
    public void setWaybillNo(String waybillNo) {this.waybillNo = waybillNo;}

    public Long getCourierId() {return courierId;}
    public void setCourierId(Long courierId) {this.courierId = courierId;}

    public Integer getLogisticsStatus() {return logisticsStatus;}

    public void setLogisticsStatus(Integer logisticsStatus) {this.logisticsStatus = logisticsStatus;}
}
