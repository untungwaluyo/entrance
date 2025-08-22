package com.facetec.sdk;

import android.os.SystemClock;

public class im {

    /* renamed from: b  reason: collision with root package name */
    public static int f11876b;

    /* renamed from: d  reason: collision with root package name */
    public static int f11877d;

    public static int e() {
        int i6 = f11877d;
        int i9 = i6 % 6296453;
        f11877d = i6 + 1;
        if (i9 != 0) {
            return f11876b;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f11876b = elapsedRealtime;
        return elapsedRealtime;
    }
}
