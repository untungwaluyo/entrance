package com.facetec.sdk;

public class ja {

    /* renamed from: b  reason: collision with root package name */
    public static int f11910b;

    /* renamed from: d  reason: collision with root package name */
    public static int f11911d;

    public static int a() {
        int i6 = f11911d;
        int i9 = i6 % 8797117;
        f11911d = i6 + 1;
        if (i9 != 0) {
            return f11910b;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11910b = maxMemory;
        return maxMemory;
    }
}
