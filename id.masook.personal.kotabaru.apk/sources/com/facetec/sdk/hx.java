package com.facetec.sdk;

public class hx {

    /* renamed from: c  reason: collision with root package name */
    public static int f11839c;

    /* renamed from: e  reason: collision with root package name */
    public static int f11840e;

    public static int c() {
        int i6 = f11840e;
        int i9 = i6 % 5940155;
        f11840e = i6 + 1;
        if (i9 != 0) {
            return f11839c;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11839c = i10;
        return i10;
    }
}
