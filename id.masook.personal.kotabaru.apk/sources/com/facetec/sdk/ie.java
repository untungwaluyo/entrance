package com.facetec.sdk;

public class ie {

    /* renamed from: d  reason: collision with root package name */
    public static int f11860d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11861e;

    public static int d() {
        int i6 = f11860d;
        int i9 = i6 % 5906213;
        f11860d = i6 + 1;
        if (i9 != 0) {
            return f11861e;
        }
        int id2 = (int) Thread.currentThread().getId();
        f11861e = id2;
        return id2;
    }
}
