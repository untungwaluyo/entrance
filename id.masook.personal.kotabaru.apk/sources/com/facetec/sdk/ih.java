package com.facetec.sdk;

public class ih {

    /* renamed from: d  reason: collision with root package name */
    public static int f11866d;

    /* renamed from: e  reason: collision with root package name */
    public static int f11867e;

    public static int c() {
        int i6 = f11867e;
        int i9 = i6 % 8140369;
        f11867e = i6 + 1;
        if (i9 != 0) {
            return f11866d;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11866d = i10;
        return i10;
    }
}
