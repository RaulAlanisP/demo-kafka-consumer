package com.att.ms_demo_consumer.dto;

import lombok.Data;

@Data
public class ConfigurationDto {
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
}
