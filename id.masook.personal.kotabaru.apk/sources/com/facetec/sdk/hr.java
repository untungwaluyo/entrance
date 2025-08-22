package com.facetec.sdk;

public class hr {

    /* renamed from: b  reason: collision with root package name */
    public static int f11827b;

    /* renamed from: c  reason: collision with root package name */
    public static int f11828c;

    public static int e() {
        int i6 = f11828c;
        int i9 = i6 % 9757114;
        f11828c = i6 + 1;
        if (i9 != 0) {
            return f11827b;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f11827b = freeMemory;
        return freeMemory;
    }
}
