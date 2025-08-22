package com.facetec.sdk;

public abstract class fe {

    /* renamed from: b  reason: collision with root package name */
    public static int f11273b;

    /* renamed from: c  reason: collision with root package name */
    public static fe f11274c;

    /* renamed from: e  reason: collision with root package name */
    public static int f11275e;

    public static int b() {
        int i6 = f11273b;
        int i9 = i6 % 6923852;
        f11273b = i6 + 1;
        if (i9 != 0) {
            return f11275e;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f11275e = maxMemory;
        return maxMemory;
    }

    public abstract void d(gm gmVar);
}
