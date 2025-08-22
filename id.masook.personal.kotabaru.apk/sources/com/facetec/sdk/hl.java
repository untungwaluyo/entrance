package com.facetec.sdk;

import android.os.SystemClock;

public class hl {

    /* renamed from: b  reason: collision with root package name */
    public static int f11815b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11816e;

    public static int d() {
        int i6 = f11816e;
        int i9 = i6 % 5889734;
        f11816e = i6 + 1;
        if (i9 != 0) {
            return f11815b;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f11815b = uptimeMillis;
        return uptimeMillis;
    }
}
