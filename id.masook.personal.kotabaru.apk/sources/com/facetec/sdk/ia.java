package com.facetec.sdk;

public class ia {

    /* renamed from: c  reason: collision with root package name */
    public static int f11852c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11853d;

    public static int b() {
        int i6 = f11853d;
        int i9 = i6 % 5616318;
        f11853d = i6 + 1;
        if (i9 != 0) {
            return f11852c;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11852c = i10;
        return i10;
    }
}
