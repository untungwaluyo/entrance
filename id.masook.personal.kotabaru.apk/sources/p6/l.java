package P6;

import K5.s;
import L7.d;
import L7.i;
import M5.b;
import a6.C0270g;
import androidx.lifecycle.C;
import androidx.lifecycle.E;
import androidx.lifecycle.F;
import androidx.lifecycle.Q;
import androidx.lifecycle.X;
import f8.C0965v;
import f8.C0966w;
import java.util.HashMap;
import kotlin.jvm.internal.k;

public final class l extends X {

    /* renamed from: b  reason: collision with root package name */
    public final C0270g f4623b;

    /* renamed from: c  reason: collision with root package name */
    public final F f4624c;

    /* renamed from: d  reason: collision with root package name */
    public final F f4625d;

    /* renamed from: e  reason: collision with root package name */
    public final E f4626e;

    /* renamed from: f  reason: collision with root package name */
    public final E f4627f;

    /* renamed from: g  reason: collision with root package name */
    public final F f4628g;

    /* renamed from: h  reason: collision with root package name */
    public final F f4629h;

    /* renamed from: i  reason: collision with root package name */
    public final F f4630i;
    public final E j;

    /* JADX WARNING: type inference failed for: r4v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r5v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r4v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public l(C0270g gVar, b bVar) {
        k.f(gVar, "repo");
        k.f(bVar, "sessionManager");
        this.f4623b = gVar;
        ? c9 = new C();
        this.f4624c = c9;
        ? c10 = new C();
        this.f4625d = c10;
        ? c11 = new C();
        this.f4626e = Q.h(c9, new s(25));
        this.f4627f = Q.h(c9, new s(26));
        Q.h(c9, new s(27));
        this.f4628g = c10;
        this.f4629h = c11;
        ? c12 = new C();
        this.f4630i = c12;
        this.j = Q.h(c12, new s(28));
    }

    public final void e(int i6) {
        try {
            C0966w.q(Q.g(this), (i) null, (C0965v) null, new h(this, i6, (d) null), 3);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void f() {
        try {
            C0966w.q(Q.g(this), (i) null, (C0965v) null, new i(this, (d) null), 3);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void g() {
        try {
            C0966w.q(Q.g(this), (i) null, (C0965v) null, new j(this, (d) null), 3);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void h(String str, HashMap hashMap) {
        C0966w.q(Q.g(this), (i) null, (C0965v) null, new k(this, str, hashMap, (d) null), 3);
    }
}
