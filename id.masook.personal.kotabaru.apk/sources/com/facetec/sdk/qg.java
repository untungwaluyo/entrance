package com.facetec.sdk;

import java.io.IOException;

public final class qg extends IOException {

    /* renamed from: a  reason: collision with root package name */
    public static int f12839a;

    /* renamed from: b  reason: collision with root package name */
    public static int f12840b;

    /* renamed from: d  reason: collision with root package name */
    public final pv f12841d;

    public qg(pv pvVar) {
        super("stream was reset: ".concat(String.valueOf(pvVar)));
        this.f12841d = pvVar;
    }

    public static int d() {
        int i6 = f12840b;
        int i9 = i6 % 6341755;
        f12840b = i6 + 1;
        if (i9 != 0) {
            return f12839a;
        }
        int id2 = (int) Thread.currentThread().getId();
        f12839a = id2;
        return id2;
    }
}
