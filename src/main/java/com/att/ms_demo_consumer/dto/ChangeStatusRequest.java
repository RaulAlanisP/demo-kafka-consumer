package com.att.ms_demo_consumer.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

public class ChangeStatusRequest {
    @JsonProperty("ChangeStatusRequestEBM")
    private ChangeStatusRequestEBM changeStatusRequestEBM;

    public ChangeStatusRequestEBM getChangeStatusRequestEBM() {
        return changeStatusRequestEBM;
    }

    public void setChangeStatusRequestEBM(ChangeStatusRequestEBM changeStatusRequestEBM) {
        this.changeStatusRequestEBM = changeStatusRequestEBM;
    }
}
