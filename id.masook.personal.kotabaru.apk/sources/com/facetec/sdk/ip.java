package com.facetec.sdk;

import android.support.v4.media.session.h;

public class ip {

    /* renamed from: c  reason: collision with root package name */
    public static int f11882c;

    /* renamed from: d  reason: collision with root package name */
    public static int f11883d;

    public static int d() {
        int i6 = f11883d;
        int i9 = i6 % 9812358;
        f11883d = i6 + 1;
        if (i9 != 0) {
            return f11882c;
        }
        int i10 = h.i(1838312364);
        f11882c = i10;
        return i10;
    }
}
