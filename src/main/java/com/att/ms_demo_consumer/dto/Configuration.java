package com.att.ms_demo_consumer.dto;

import lombok.Data;

public class Configuration {
    private String currentMSISDN;
    private String currentIMEI;
    private String currentIMSI;
    private String crmOrderId;
    private String baseOfferId;
    private String brandInd;
    private String subscriptionType;
    private String deviceId;
    private String iccId;
    private String featureBits;
    private String newFeatureBits;

    public String getCurrentMSISDN() {
        return currentMSISDN;
    }

    public void setCurrentMSISDN(String currentMSISDN) {
        this.currentMSISDN = currentMSISDN;
    }

    public String getCurrentIMEI() {
        return currentIMEI;
    }

    public void setCurrentIMEI(String currentIMEI) {
        this.currentIMEI = currentIMEI;
    }

    public String getCurrentIMSI() {
        return currentIMSI;
    }

    public void setCurrentIMSI(String currentIMSI) {
        this.currentIMSI = currentIMSI;
    }

    public String getCrmOrderId() {
        return crmOrderId;
    }

    public void setCrmOrderId(String crmOrderId) {
        this.crmOrderId = crmOrderId;
    }

    public String getBaseOfferId() {
        return baseOfferId;
    }

    public void setBaseOfferId(String baseOfferId) {
        this.baseOfferId = baseOfferId;
    }

    public String getBrandInd() {
        return brandInd;
    }

    public void setBrandInd(String brandInd) {
        this.brandInd = brandInd;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }

    public void setSubscriptionType(String subscriptionType) {
        this.subscriptionType = subscriptionType;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getIccId() {
        return iccId;
    }

    public void setIccId(String iccId) {
        this.iccId = iccId;
    }

    public String getFeatureBits() {
        return featureBits;
    }

    public void setFeatureBits(String featureBits) {
        this.featureBits = featureBits;
    }

    public String getNewFeatureBits() {
        return newFeatureBits;
    }

    public void setNewFeatureBits(String newFeatureBits) {
        this.newFeatureBits = newFeatureBits;
    }
}
