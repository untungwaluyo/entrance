package com.facetec.sdk;

import android.support.v4.media.session.h;
import java.util.List;

public final class pa {

    /* renamed from: d  reason: collision with root package name */
    public static int f12429d;

    /* renamed from: i  reason: collision with root package name */
    public static int f12430i;

    /* renamed from: a  reason: collision with root package name */
    final List<ns> f12431a;

    /* renamed from: b  reason: collision with root package name */
    int f12432b = 0;

    /* renamed from: c  reason: collision with root package name */
    boolean f12433c;

    /* renamed from: e  reason: collision with root package name */
    boolean f12434e;

    public pa(List<ns> list) {
        this.f12431a = list;
    }

    public static int e() {
        int i6 = f12429d;
        int i9 = i6 % 8679209;
        f12429d = i6 + 1;
        if (i9 != 0) {
            return f12430i;
        }
        int h5 = h.h();
        f12430i = h5;
        return h5;
    }
}
