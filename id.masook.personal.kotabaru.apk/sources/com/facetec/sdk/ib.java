package com.facetec.sdk;

import android.os.SystemClock;

public class ib {

    /* renamed from: a  reason: collision with root package name */
    public static int f11854a;

    /* renamed from: d  reason: collision with root package name */
    public static int f11855d;

    public static int d() {
        int i6 = f11855d;
        int i9 = i6 % 5391316;
        f11855d = i6 + 1;
        if (i9 != 0) {
            return f11854a;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f11854a = elapsedRealtime;
        return elapsedRealtime;
    }
}
