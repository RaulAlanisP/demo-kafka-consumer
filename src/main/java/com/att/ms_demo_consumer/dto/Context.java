package com.att.ms_demo_consumer.dto;

import lombok.Data;

public class Context {
    private String orderId;
    private String activityId;
    private String status;
    private String statusDate;
    private String sourceChannel;
    private String apiName;
    private String systemId;
    private String reasonCode;
    private String attuid;
    private String prerequisite_order_id;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getActivityId() {
        return activityId;
    }

    public void setActivityId(String activityId) {
        this.activityId = activityId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusDate() {
        return statusDate;
    }

    public void setStatusDate(String statusDate) {
        this.statusDate = statusDate;
    }

    public String getSourceChannel() {
        return sourceChannel;
    }

    public void setSourceChannel(String sourceChannel) {
        this.sourceChannel = sourceChannel;
    }

    public String getApiName() {
        return apiName;
    }

    public void setApiName(String apiName) {
        this.apiName = apiName;
    }

    public String getSystemId() {
        return systemId;
    }

    public void setSystemId(String systemId) {
        this.systemId = systemId;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getAttuid() {
        return attuid;
    }

    public void setAttuid(String attuid) {
        this.attuid = attuid;
    }

    public String getPrerequisite_order_id() {
        return prerequisite_order_id;
    }

    public void setPrerequisite_order_id(String prerequisite_order_id) {
        this.prerequisite_order_id = prerequisite_order_id;
    }
}
