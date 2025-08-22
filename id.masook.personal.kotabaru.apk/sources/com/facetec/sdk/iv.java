package com.facetec.sdk;

public class iv {

    /* renamed from: c  reason: collision with root package name */
    public static int f11894c;

    /* renamed from: e  reason: collision with root package name */
    public static int f11895e;

    public static int b() {
        int i6 = f11894c;
        int i9 = i6 % 7176663;
        f11894c = i6 + 1;
        if (i9 != 0) {
            return f11895e;
        }
        int id2 = (int) Thread.currentThread().getId();
        f11895e = id2;
        return id2;
    }
}
