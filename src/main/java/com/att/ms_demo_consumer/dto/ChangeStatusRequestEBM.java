package com.att.ms_demo_consumer.dto;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.Data;

public class ChangeStatusRequestEBM {
    private Context context;
    private Configuration configuration;

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public Configuration getConfiguration() {
        return configuration;
    }

    public void setConfiguration(Configuration configuration) {
        this.configuration = configuration;
    }
}
