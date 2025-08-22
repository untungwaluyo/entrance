package com.facetec.sdk;

import android.os.SystemClock;

final class aw {

    /* renamed from: b  reason: collision with root package name */
    public static int f9869b;

    /* renamed from: c  reason: collision with root package name */
    public static int f9870c;

    public static int a() {
        int i6 = f9869b;
        int i9 = i6 % 7686980;
        f9869b = i6 + 1;
        if (i9 != 0) {
            return f9870c;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f9870c = elapsedRealtime;
        return elapsedRealtime;
    }

    public static void c(String str) {
    }

    public static void d(String str) {
    }
}
