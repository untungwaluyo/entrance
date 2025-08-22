package com.facetec.sdk;

import android.os.SystemClock;

public class hz {

    /* renamed from: a  reason: collision with root package name */
    public static int f11843a;

    /* renamed from: d  reason: collision with root package name */
    public static int f11844d;

    public static int b() {
        int i6 = f11843a;
        int i9 = i6 % 9655652;
        f11843a = i6 + 1;
        if (i9 != 0) {
            return f11844d;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f11844d = uptimeMillis;
        return uptimeMillis;
    }
}
