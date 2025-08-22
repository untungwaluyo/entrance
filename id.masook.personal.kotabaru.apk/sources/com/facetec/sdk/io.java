package com.facetec.sdk;

import android.os.SystemClock;

public class io {

    /* renamed from: b  reason: collision with root package name */
    public static int f11880b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11881e;

    public static int a() {
        int i6 = f11881e;
        int i9 = i6 % 8745530;
        f11881e = i6 + 1;
        if (i9 != 0) {
            return f11880b;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f11880b = elapsedRealtime;
        return elapsedRealtime;
    }
}
