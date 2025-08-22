package com.facetec.sdk;

public class it {

    /* renamed from: b  reason: collision with root package name */
    public static int f11890b;

    /* renamed from: d  reason: collision with root package name */
    public static int f11891d;

    public static int c() {
        int i6 = f11890b;
        int i9 = i6 % 5652630;
        f11890b = i6 + 1;
        if (i9 != 0) {
            return f11891d;
        }
        int activeCount = Thread.activeCount();
        f11891d = activeCount;
        return activeCount;
    }
}
