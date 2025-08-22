package com.facetec.sdk;

public class jc {

    /* renamed from: c  reason: collision with root package name */
    public static int f11914c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11915d;

    public static int d() {
        int i6 = f11915d;
        int i9 = i6 % 7083884;
        f11915d = i6 + 1;
        if (i9 != 0) {
            return f11914c;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11914c = i10;
        return i10;
    }
}
