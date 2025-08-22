package com.facetec.sdk;

public class iy {

    /* renamed from: a  reason: collision with root package name */
    public static int f11900a;

    /* renamed from: d  reason: collision with root package name */
    public static int f11901d;

    public static int e() {
        int i6 = f11900a;
        int i9 = i6 % 5426514;
        f11900a = i6 + 1;
        if (i9 != 0) {
            return f11901d;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f11901d = freeMemory;
        return freeMemory;
    }
}
