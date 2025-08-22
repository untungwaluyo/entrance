package com.facetec.sdk;

public final class ep extends en {

    /* renamed from: c  reason: collision with root package name */
    public static int f11153c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11154d;

    public ep(String str) {
        super(str);
    }

    public static int b() {
        int i6 = f11153c;
        int i9 = i6 % 9060158;
        f11153c = i6 + 1;
        if (i9 != 0) {
            return f11154d;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11154d = maxMemory;
        return maxMemory;
    }

    public ep(String str, Throwable th) {
        super(str, th);
    }

    public ep(Throwable th) {
        super(th);
    }
}
