package b3;

import I2.D;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: b3.d0  reason: case insensitive filesystem */
public final class C0345d0 {

    /* renamed from: A  reason: collision with root package name */
    public Long f8489A;

    /* renamed from: B  reason: collision with root package name */
    public long f8490B;

    /* renamed from: C  reason: collision with root package name */
    public String f8491C;

    /* renamed from: D  reason: collision with root package name */
    public int f8492D;

    /* renamed from: E  reason: collision with root package name */
    public int f8493E;

    /* renamed from: F  reason: collision with root package name */
    public long f8494F;

    /* renamed from: G  reason: collision with root package name */
    public String f8495G;

    /* renamed from: H  reason: collision with root package name */
    public byte[] f8496H;

    /* renamed from: I  reason: collision with root package name */
    public int f8497I;

    /* renamed from: J  reason: collision with root package name */
    public long f8498J;

    /* renamed from: K  reason: collision with root package name */
    public long f8499K;

    /* renamed from: L  reason: collision with root package name */
    public long f8500L;

    /* renamed from: M  reason: collision with root package name */
    public long f8501M;

    /* renamed from: N  reason: collision with root package name */
    public long f8502N;

    /* renamed from: O  reason: collision with root package name */
    public long f8503O;

    /* renamed from: P  reason: collision with root package name */
    public String f8504P;
    public boolean Q;

    /* renamed from: R  reason: collision with root package name */
    public long f8505R;

    /* renamed from: S  reason: collision with root package name */
    public long f8506S;

    /* renamed from: a  reason: collision with root package name */
    public final C0389s0 f8507a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8508b;

    /* renamed from: c  reason: collision with root package name */
    public String f8509c;

    /* renamed from: d  reason: collision with root package name */
    public String f8510d;

    /* renamed from: e  reason: collision with root package name */
    public String f8511e;

    /* renamed from: f  reason: collision with root package name */
    public String f8512f;

    /* renamed from: g  reason: collision with root package name */
    public long f8513g;

    /* renamed from: h  reason: collision with root package name */
    public long f8514h;

    /* renamed from: i  reason: collision with root package name */
    public long f8515i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public long f8516k;

    /* renamed from: l  reason: collision with root package name */
    public String f8517l;

    /* renamed from: m  reason: collision with root package name */
    public long f8518m;

    /* renamed from: n  reason: collision with root package name */
    public long f8519n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f8520o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f8521p;

    /* renamed from: q  reason: collision with root package name */
    public Boolean f8522q;

    /* renamed from: r  reason: collision with root package name */
    public long f8523r;

    /* renamed from: s  reason: collision with root package name */
    public ArrayList f8524s;

    /* renamed from: t  reason: collision with root package name */
    public String f8525t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f8526u;

    /* renamed from: v  reason: collision with root package name */
    public long f8527v;

    /* renamed from: w  reason: collision with root package name */
    public long f8528w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f8529y;

    /* renamed from: z  reason: collision with root package name */
    public Long f8530z;

    public C0345d0(C0389s0 s0Var, String str) {
        D.g(s0Var);
        D.d(str);
        this.f8507a = s0Var;
        this.f8508b = str;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
    }

    public final void A(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8528w != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8528w = j5;
    }

    public final void B(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8490B != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8490B = j5;
    }

    public final String C() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8491C;
    }

    public final String D() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8508b;
    }

    public final String E() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8509c;
    }

    public final void F(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        this.Q |= !Objects.equals(this.f8509c, str);
        this.f8509c = str;
    }

    public final String G() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8510d;
    }

    public final void H(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.Q |= true ^ Objects.equals(this.f8510d, str);
        this.f8510d = str;
    }

    public final void I(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        this.Q |= !Objects.equals(this.f8511e, str);
        this.f8511e = str;
    }

    public final String J() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8512f;
    }

    public final void K(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        this.Q |= !Objects.equals(this.f8512f, str);
        this.f8512f = str;
    }

    public final void L(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8514h != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8514h = j5;
    }

    public final void M(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8515i != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8515i = j5;
    }

    public final String N() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.j;
    }

    public final void O(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        this.Q |= !Objects.equals(this.j, str);
        this.j = str;
    }

    public final long P() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8516k;
    }

    public final void Q(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8516k != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8516k = j5;
    }

    public final void R(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        this.Q |= !Objects.equals(this.f8517l, str);
        this.f8517l = str;
    }

    public final void S(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8518m != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8518m = j5;
    }

    public final void a(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8519n != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8519n = j5;
    }

    public final long b() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8523r;
    }

    public final void c(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8523r != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8523r = j5;
    }

    public final void d(boolean z9) {
        boolean z10;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z11 = this.Q;
        if (this.f8520o != z9) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.Q = z11 | z10;
        this.f8520o = z9;
    }

    public final void e(long j5) {
        boolean z9;
        boolean z10 = false;
        if (j5 >= 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        D.b(z9);
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z11 = this.Q;
        if (this.f8513g != j5) {
            z10 = true;
        }
        this.Q = z11 | z10;
        this.f8513g = j5;
    }

    public final void f(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8505R != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8505R = j5;
    }

    public final void g(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8506S != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8506S = j5;
    }

    public final void h(long j5) {
        C0389s0 s0Var = this.f8507a;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        long j9 = this.f8513g + j5;
        String str = this.f8508b;
        Y y8 = s0Var.f8737f;
        if (j9 > 2147483647L) {
            C0389s0.l(y8);
            y8.j.b(Y.u(str), "Bundle index overflow. appId");
            j9 = -1 + j5;
        }
        long j10 = this.f8494F + 1;
        if (j10 > 2147483647L) {
            C0389s0.l(y8);
            y8.j.b(Y.u(str), "Delivery index overflow. appId");
            j10 = 0;
        }
        this.Q = true;
        this.f8513g = j9;
        this.f8494F = j10;
    }

    public final void i(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8498J != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8498J = j5;
    }

    public final void j(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8499K != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8499K = j5;
    }

    public final void k(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8500L != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8500L = j5;
    }

    public final void l(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8501M != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8501M = j5;
    }

    public final void m(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8503O != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8503O = j5;
    }

    public final void n(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8502N != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8502N = j5;
    }

    public final boolean o() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.Q;
    }

    public final void p(int i6) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8492D != i6) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8492D = i6;
    }

    public final void q(int i6) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8493E != i6) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8493E = i6;
    }

    public final void r(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8494F != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8494F = j5;
    }

    public final String s() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8495G;
    }

    public final int t() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8497I;
    }

    public final String u() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        String str = this.f8504P;
        v((String) null);
        return str;
    }

    public final void v(String str) {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        this.Q |= !Objects.equals(this.f8504P, str);
        this.f8504P = str;
    }

    public final Boolean w() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8522q;
    }

    public final void x(List list) {
        ArrayList arrayList;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        if (!Objects.equals(this.f8524s, list)) {
            this.Q = true;
            if (list != null) {
                arrayList = new ArrayList(list);
            } else {
                arrayList = null;
            }
            this.f8524s = arrayList;
        }
    }

    public final boolean y() {
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        return this.f8526u;
    }

    public final void z(long j5) {
        boolean z9;
        C0381p0 p0Var = this.f8507a.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        boolean z10 = this.Q;
        if (this.f8527v != j5) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.Q = z10 | z9;
        this.f8527v = j5;
    }
}
