package com.facetec.sdk;

public class hs {

    /* renamed from: c  reason: collision with root package name */
    public static int f11829c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11830d;

    public static int b() {
        int i6 = f11830d;
        int i9 = i6 % 7325334;
        f11830d = i6 + 1;
        if (i9 != 0) {
            return f11829c;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f11829c = i10;
        return i10;
    }
}
