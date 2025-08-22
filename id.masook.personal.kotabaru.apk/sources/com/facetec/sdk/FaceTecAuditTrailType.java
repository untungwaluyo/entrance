package com.facetec.sdk;

public enum FaceTecAuditTrailType {
    DISABLED("Audit trail images will not be returned"),
    FULL_RESOLUTION("The full resolution image will be returned for the audit trail"),
    HEIGHT_640("An image of height 640 will be returned for the audit trail");
    

    /* renamed from: a  reason: collision with root package name */
    private final String f9344a;

    private FaceTecAuditTrailType(String str) {
        this.f9344a = str;
    }

    public final String toString() {
        return this.f9344a;
    }
}
