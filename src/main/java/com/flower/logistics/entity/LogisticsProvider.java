package com.flower.logistics.entity;

import java.util.Date;

public class LogisticsProvider {
    private Long providerId;
    private String providerName;
    private String contactPhone;
    private Integer supportCold; // 1支持冷链
    private Integer deliveryType; // 1当日达 2次日达
    private String chargeRules;
    private String serviceRegions;
    private Integer status;
    private Date createTime;
}
