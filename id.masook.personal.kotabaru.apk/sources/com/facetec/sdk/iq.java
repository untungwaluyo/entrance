package com.facetec.sdk;

public class iq {

    /* renamed from: b  reason: collision with root package name */
    public static int f11884b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11885e;

    public static int e() {
        int i6 = f11884b;
        int i9 = i6 % 7140933;
        f11884b = i6 + 1;
        if (i9 != 0) {
            return f11885e;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11885e = i10;
        return i10;
    }
}
