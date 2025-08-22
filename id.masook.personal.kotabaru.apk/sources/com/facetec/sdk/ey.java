package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;

public abstract class ey<T> {

    /* renamed from: f  reason: collision with root package name */
    public static int f11168f;
    public static int j;

    public static int h() {
        int i6 = f11168f;
        int i9 = i6 % 6856405;
        f11168f = i6 + 1;
        if (i9 != 0) {
            return j;
        }
        int myTid = Process.myTid();
        j = myTid;
        return myTid;
    }

    public abstract T b(gm gmVar);

    public abstract void b(gr grVar, T t2);

    public final ej c(T t2) {
        try {
            fw fwVar = new fw();
            b(fwVar, t2);
            return fwVar.c();
        } catch (IOException e9) {
            throw new eg((Throwable) e9);
        }
    }

    public final ey<T> e() {
        return new ey<T>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11169b;

            /* renamed from: d  reason: collision with root package name */
            public static int f11170d;

            public final void b(gr grVar, T t2) {
                if (t2 == null) {
                    grVar.f();
                } else {
                    ey.this.b(grVar, t2);
                }
            }

            public final T b(gm gmVar) {
                if (gmVar.h() != gi.NULL) {
                    return ey.this.b(gmVar);
                }
                gmVar.m();
                return null;
            }

            public static int b() {
                int i6 = f11170d;
                int i9 = i6 % 9935153;
                f11170d = i6 + 1;
                if (i9 != 0) {
                    return f11169b;
                }
                int id2 = (int) Thread.currentThread().getId();
                f11169b = id2;
                return id2;
            }
        };
    }
}
