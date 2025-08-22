package I6;

import L7.d;
import L7.i;
import V5.h;
import androidx.lifecycle.C;
import androidx.lifecycle.E;
import androidx.lifecycle.F;
import androidx.lifecycle.Q;
import androidx.lifecycle.X;
import f8.C0965v;
import f8.C0966w;
import kotlin.jvm.internal.k;

public final class y extends X {

    /* renamed from: b  reason: collision with root package name */
    public final h f2786b;

    /* renamed from: c  reason: collision with root package name */
    public final F f2787c;

    /* renamed from: d  reason: collision with root package name */
    public final F f2788d;

    /* renamed from: e  reason: collision with root package name */
    public final F f2789e;

    /* renamed from: f  reason: collision with root package name */
    public final E f2790f;

    /* renamed from: g  reason: collision with root package name */
    public final E f2791g;

    /* renamed from: h  reason: collision with root package name */
    public final E f2792h;

    /* renamed from: i  reason: collision with root package name */
    public final F f2793i;
    public final F j;

    /* renamed from: k  reason: collision with root package name */
    public final F f2794k;

    /* renamed from: l  reason: collision with root package name */
    public final E f2795l;

    /* renamed from: m  reason: collision with root package name */
    public final E f2796m;

    /* renamed from: n  reason: collision with root package name */
    public final E f2797n;

    /* renamed from: o  reason: collision with root package name */
    public final F f2798o;

    /* renamed from: p  reason: collision with root package name */
    public final E f2799p;

    /* renamed from: q  reason: collision with root package name */
    public final E f2800q;

    /* JADX WARNING: type inference failed for: r3v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r3v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r3v4, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r3v5, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r3v7, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public y(h hVar) {
        k.f(hVar, "historyRepository");
        this.f2786b = hVar;
        ? c9 = new C();
        this.f2787c = c9;
        this.f2788d = c9;
        ? c10 = new C();
        this.f2789e = c10;
        this.f2790f = Q.h(c10, new H6.k(5));
        this.f2791g = Q.h(c10, new H6.k(6));
        this.f2792h = Q.h(c10, new H6.k(7));
        ? c11 = new C();
        this.f2793i = c11;
        this.j = c11;
        ? c12 = new C();
        this.f2794k = c12;
        this.f2795l = Q.h(c12, new H6.k(8));
        this.f2796m = Q.h(c12, new H6.k(9));
        this.f2797n = Q.h(c12, new H6.k(10));
        ? c13 = new C();
        this.f2798o = c13;
        this.f2799p = Q.h(c13, new H6.k(11));
        Q.h(c13, new H6.k(12));
        this.f2800q = Q.h(c13, new H6.k(13));
    }

    public final void e(int i6, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "tglAwal");
        String str8 = str2;
        k.f(str8, "tglAkhir");
        String str9 = str3;
        k.f(str9, "isAktivitas");
        C0966w.q(Q.g(this), (i) null, (C0965v) null, new u(this, i6, str, str8, str9, str4, str5, str6, str7, (d) null), 3);
    }

    public final void f() {
        C0966w.q(Q.g(this), (i) null, (C0965v) null, new w(this, (d) null), 3);
    }
}
