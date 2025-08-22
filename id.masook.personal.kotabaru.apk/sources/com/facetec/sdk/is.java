package com.facetec.sdk;

import android.os.SystemClock;

public class is {

    /* renamed from: c  reason: collision with root package name */
    public static int f11888c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11889d;

    public static int b() {
        int i6 = f11888c;
        int i9 = i6 % 7789431;
        f11888c = i6 + 1;
        if (i9 != 0) {
            return f11889d;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f11889d = uptimeMillis;
        return uptimeMillis;
    }
}
