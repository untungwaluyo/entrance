package com.facetec.sdk;

public class jg {

    /* renamed from: b  reason: collision with root package name */
    public static int f11935b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11936e;

    public static int a() {
        int i6 = f11935b;
        int i9 = i6 % 7059603;
        f11935b = i6 + 1;
        if (i9 != 0) {
            return f11936e;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11936e = maxMemory;
        return maxMemory;
    }
}
