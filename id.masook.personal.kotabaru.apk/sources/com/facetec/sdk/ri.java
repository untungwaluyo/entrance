package com.facetec.sdk;

import android.support.v4.media.session.h;

final class ri {

    /* renamed from: a  reason: collision with root package name */
    public static int f13012a;

    /* renamed from: b  reason: collision with root package name */
    private static long f13013b;

    /* renamed from: c  reason: collision with root package name */
    public static int f13014c;

    /* renamed from: e  reason: collision with root package name */
    private static rj f13015e;

    private ri() {
    }

    public static void c(rj rjVar) {
        if (rjVar.j != null || rjVar.f13024g != null) {
            throw new IllegalArgumentException();
        } else if (!rjVar.f13019a) {
            synchronized (ri.class) {
                try {
                    long j = f13013b;
                    if (j + 8192 <= 65536) {
                        f13013b = j + 8192;
                        rjVar.j = f13015e;
                        rjVar.f13022d = 0;
                        rjVar.f13021c = 0;
                        f13015e = rjVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static rj d() {
        synchronized (ri.class) {
            rj rjVar = f13015e;
            if (rjVar == null) {
                return new rj();
            }
            f13015e = rjVar.j;
            rjVar.j = null;
            f13013b -= 8192;
            return rjVar;
        }
    }

    public static int c() {
        int i6 = f13014c;
        int i9 = i6 % 6155041;
        f13014c = i6 + 1;
        if (i9 != 0) {
            return f13012a;
        }
        int i10 = h.i(1982221808);
        f13012a = i10;
        return i10;
    }
}
