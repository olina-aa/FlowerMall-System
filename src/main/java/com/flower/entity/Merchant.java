package com.flower.entity;

public class Merchant {//商家
    private Long merchantId;
    private String merchantName;
    private String contactName;
    private String contactPhone;
    private String address;
    private Integer status;
    private Long roleId;

    public Merchant() {}

    public Long getMerchantId() { return merchantId; }
    public String getMerchantName() { return merchantName; }
    public String getContactName() { return contactName; }
    public String getContactPhone() { return contactPhone; }
    public String getAddress() { return address; }
    public Integer getStatus() { return status; }
    public Long getRoleId() { return roleId; }

    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }
    public void setContactName(String contactName) { this.contactName = contactName; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public void setAddress(String address) { this.address = address; }
    public void setStatus(Integer status) { this.status = status; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }
}
