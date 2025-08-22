package com.facetec.sdk;

/* renamed from: com.facetec.sdk.w  reason: case insensitive filesystem */
enum C0509w {
    NOT_RAN(0),
    NOT_DETECTED(1),
    DETECTED(2);
    

    /* renamed from: c  reason: collision with root package name */
    final int f13104c;

    private C0509w(int i6) {
        this.f13104c = i6;
    }

    public static C0509w d(int i6) {
        for (C0509w wVar : values()) {
            if (wVar.f13104c == i6) {
                return wVar;
            }
        }
        throw new IllegalArgumentException();
    }
}
