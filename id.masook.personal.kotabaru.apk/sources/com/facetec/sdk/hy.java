package com.facetec.sdk;

public class hy {

    /* renamed from: b  reason: collision with root package name */
    public static int f11841b;

    /* renamed from: c  reason: collision with root package name */
    public static int f11842c;

    public static int e() {
        int i6 = f11842c;
        int i9 = i6 % 6688909;
        f11842c = i6 + 1;
        if (i9 != 0) {
            return f11841b;
        }
        int activeCount = Thread.activeCount();
        f11841b = activeCount;
        return activeCount;
    }
}
