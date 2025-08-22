package com.facetec.sdk;

/* renamed from: com.facetec.sdk.t  reason: case insensitive filesystem */
final class C0503t {

    /* renamed from: c  reason: collision with root package name */
    public static int f13060c;

    /* renamed from: d  reason: collision with root package name */
    public static int f13061d;

    public static int c() {
        int i6 = f13060c;
        int i9 = i6 % 7500249;
        f13060c = i6 + 1;
        if (i9 != 0) {
            return f13061d;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f13061d = maxMemory;
        return maxMemory;
    }
}
