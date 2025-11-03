package com.att.ms_demo_consumer.dto;

import lombok.Data;

@Data
public class ChangeStatusRequestEBMDto {
    private ContextDto context;
    private ConfigurationDto configuration;
}
