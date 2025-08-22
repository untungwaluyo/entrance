package com.facetec.sdk;

/* renamed from: com.facetec.sdk.if  reason: invalid class name */
public class Cif {

    /* renamed from: a  reason: collision with root package name */
    public static int f11862a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11863b;

    public static int c() {
        int i6 = f11862a;
        int i9 = i6 % 7674171;
        f11862a = i6 + 1;
        if (i9 != 0) {
            return f11863b;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f11863b = freeMemory;
        return freeMemory;
    }
}
