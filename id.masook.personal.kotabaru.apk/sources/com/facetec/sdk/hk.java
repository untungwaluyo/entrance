package com.facetec.sdk;

public class hk {

    /* renamed from: b  reason: collision with root package name */
    public static int f11813b;

    /* renamed from: c  reason: collision with root package name */
    public static int f11814c;

    public static int d() {
        int i6 = f11813b;
        int i9 = i6 % 7282414;
        f11813b = i6 + 1;
        if (i9 != 0) {
            return f11814c;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11814c = i10;
        return i10;
    }
}
