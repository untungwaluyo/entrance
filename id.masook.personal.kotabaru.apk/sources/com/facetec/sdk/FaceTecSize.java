package com.facetec.sdk;

import android.support.v4.media.session.h;

public final class FaceTecSize {

    /* renamed from: a  reason: collision with root package name */
    public static int f9426a;

    /* renamed from: d  reason: collision with root package name */
    public static int f9427d;
    public final int height;
    public final int width;

    public FaceTecSize(int i6, int i9) {
        this.width = i6;
        this.height = i9;
    }

    public static int e() {
        int i6 = f9426a;
        int i9 = i6 % 5996724;
        f9426a = i6 + 1;
        if (i9 != 0) {
            return f9427d;
        }
        int i10 = h.i(1190287226);
        f9427d = i10;
        return i10;
    }
}
