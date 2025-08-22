package com.facetec.sdk;

public enum pv {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);
    

    /* renamed from: h  reason: collision with root package name */
    public final int f12596h;

    private pv(int i6) {
        this.f12596h = i6;
    }

    public static pv b(int i6) {
        for (pv pvVar : values()) {
            if (pvVar.f12596h == i6) {
                return pvVar;
            }
        }
        return null;
    }
}
