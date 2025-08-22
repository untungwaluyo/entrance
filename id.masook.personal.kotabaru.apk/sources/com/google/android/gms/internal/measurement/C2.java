package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.h;
import kotlin.jvm.internal.j;

public final class C2 implements I2 {

    /* renamed from: a  reason: collision with root package name */
    public final S1 f13210a;

    /* renamed from: b  reason: collision with root package name */
    public final C0545f2 f13211b;

    public C2(C0545f2 f2Var, S1 s12) {
        C0545f2 f2Var2 = C0525b2.f13424a;
        this.f13211b = f2Var;
        this.f13210a = s12;
    }

    public final C0555h2 a() {
        S1 s12 = this.f13210a;
        if (s12 instanceof C0555h2) {
            return (C0555h2) ((C0555h2) s12).o(4);
        }
        return ((C0550g2) ((C0555h2) s12).o(5)).d();
    }

    public final void b(Object obj) {
        this.f13211b.getClass();
        C0545f2.e(obj);
        C0545f2 f2Var = C0525b2.f13424a;
        throw j.d(obj);
    }

    public final int c(C0555h2 h2Var) {
        M2 m22 = h2Var.zzc;
        int i6 = m22.f13290d;
        if (i6 != -1) {
            return i6;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < m22.f13287a; i10++) {
            int e0 = Z1.e0(8);
            int e02 = Z1.e0(m22.f13288b[i10] >>> 3) + Z1.e0(16);
            int e03 = Z1.e0(24);
            int c9 = ((Y1) m22.f13289c[i10]).c();
            i9 += e0 + e0 + e02 + h.j(c9, c9, e03);
        }
        m22.f13290d = i9;
        return i9;
    }

    public final boolean d(C0555h2 h2Var, C0555h2 h2Var2) {
        if (!h2Var.zzc.equals(h2Var2.zzc)) {
            return false;
        }
        return true;
    }

    public final void e(Object obj, Object obj2) {
        J2.b(obj, obj2);
    }

    public final void f(Object obj, byte[] bArr, int i6, int i9, V1 v12) {
        C0555h2 h2Var = (C0555h2) obj;
        if (h2Var.zzc == M2.f13286f) {
            h2Var.zzc = M2.a();
        }
        throw j.d(obj);
    }

    public final void g(Object obj, C0624v2 v2Var) {
        throw j.d(obj);
    }

    public final int h(C0555h2 h2Var) {
        return h2Var.zzc.hashCode();
    }

    public final boolean i(Object obj) {
        throw j.d(obj);
    }
}
