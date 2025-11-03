package com.att.ms_demo_consumer.dto;

import lombok.Data;

@Data
public class ContextDto {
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
}
