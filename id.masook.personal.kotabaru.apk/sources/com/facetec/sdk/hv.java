package com.facetec.sdk;

public class hv {

    /* renamed from: a  reason: collision with root package name */
    public static int f11835a;

    /* renamed from: e  reason: collision with root package name */
    public static int f11836e;

    public static int d() {
        int i6 = f11835a;
        int i9 = i6 % 5193082;
        f11835a = i6 + 1;
        if (i9 != 0) {
            return f11836e;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11836e = maxMemory;
        return maxMemory;
    }
}
