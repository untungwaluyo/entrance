package com.facetec.sdk;

import android.os.Process;
import android.support.v4.media.session.h;

public final class fz<T> extends gc<T> {

    /* renamed from: b  reason: collision with root package name */
    public static int f11439b;

    /* renamed from: e  reason: collision with root package name */
    public static int f11440e;

    /* renamed from: d  reason: collision with root package name */
    private final em<T> f11441d;

    /* renamed from: g  reason: collision with root package name */
    private ea f11442g;

    /* renamed from: h  reason: collision with root package name */
    private final gj<T> f11443h;

    /* renamed from: i  reason: collision with root package name */
    private final ef<T> f11444i;

    /* renamed from: k  reason: collision with root package name */
    private volatile ey<T> f11445k;

    /* renamed from: l  reason: collision with root package name */
    private final fz<T>.d f11446l = new d(this, (byte) 0);

    /* renamed from: n  reason: collision with root package name */
    private final ex f11447n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f11448o;

    public final class d {

        /* renamed from: a  reason: collision with root package name */
        public static int f11449a;

        /* renamed from: e  reason: collision with root package name */
        public static int f11450e;

        private d() {
        }

        public static int d() {
            int i6 = f11449a;
            int i9 = i6 % 6467148;
            f11449a = i6 + 1;
            if (i9 != 0) {
                return f11450e;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f11450e = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public /* synthetic */ d(fz fzVar, byte b9) {
            this();
        }
    }

    public fz(em<T> emVar, ef<T> efVar, ea eaVar, gj<T> gjVar, boolean z9) {
        this.f11441d = emVar;
        this.f11444i = efVar;
        this.f11442g = eaVar;
        this.f11443h = gjVar;
        this.f11447n = null;
        this.f11448o = z9;
    }

    public static int a() {
        int i6 = f11440e;
        int i9 = i6 % 7813176;
        f11440e = i6 + 1;
        if (i9 != 0) {
            return f11439b;
        }
        int h5 = h.h();
        f11439b = h5;
        return h5;
    }

    private ey<T> c() {
        ey<T> eyVar = this.f11445k;
        if (eyVar != null) {
            return eyVar;
        }
        ey<T> c9 = this.f11442g.c(this.f11447n, this.f11443h);
        this.f11445k = c9;
        return c9;
    }

    public final T b(gm gmVar) {
        if (this.f11444i == null) {
            return c().b(gmVar);
        }
        ej a3 = fm.a(gmVar);
        if (this.f11448o && a3.l()) {
            return null;
        }
        ef<T> efVar = this.f11444i;
        this.f11443h.a();
        return efVar.d();
    }

    public final ey<T> d() {
        if (this.f11441d != null) {
            return this;
        }
        return c();
    }

    public final void b(gr grVar, T t2) {
        em<T> emVar = this.f11441d;
        if (emVar == null) {
            c().b(grVar, t2);
        } else if (!this.f11448o || t2 != null) {
            this.f11443h.a();
            fm.a(emVar.d(), grVar);
        } else {
            grVar.f();
        }
    }
}
