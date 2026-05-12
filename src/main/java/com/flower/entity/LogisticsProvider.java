package com.flower.entity;

import java.util.Date;

public class LogisticsProvider {//物流商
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
