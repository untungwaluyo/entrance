package com.microsoft.clarity.models;

public enum MemoryIncident {
    LowDeviceMemory("LowDeviceMemory", "Clarity_LowDeviceMemory_"),
    PictureSizeExceededMemory("PictureSizeExceededMemory", "Clarity_PictureSizeExceededMemory_");
    
    private final String errorType;
    private final String metricPrefix;

    private MemoryIncident(String str, String str2) {
        this.errorType = str;
        this.metricPrefix = str2;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getMetricPrefix() {
        return this.metricPrefix;
    }
}
