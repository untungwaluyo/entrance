package b3;

import android.os.Bundle;
import java.util.Iterator;
import u.C1747b;
import u.e;
import u.i;

public final class D extends E {

    /* renamed from: c  reason: collision with root package name */
    public final e f8061c = new i(0);

    /* renamed from: d  reason: collision with root package name */
    public final e f8062d = new i(0);

    /* renamed from: e  reason: collision with root package name */
    public long f8063e;

    /* JADX WARNING: type inference failed for: r2v1, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v2, types: [u.i, u.e] */
    public D(C0389s0 s0Var) {
        super(s0Var);
    }

    public final void n(long j, String str) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str == null || str.length() == 0) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Ad unit id must be a non-empty string");
            return;
        }
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new C0335a(this, str, j, 0));
    }

    public final void o(long j, String str) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str == null || str.length() == 0) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Ad unit id must be a non-empty string");
            return;
        }
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new C0335a(this, str, j, 1));
    }

    public final void p(long j) {
        C0343c1 c1Var = ((C0389s0) this.f2148b).f8742l;
        C0389s0.k(c1Var);
        Y0 s3 = c1Var.s(false);
        e eVar = this.f8061c;
        Iterator it = ((C1747b) eVar.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            r(str, j - ((Long) eVar.get(str)).longValue(), s3);
        }
        if (!eVar.isEmpty()) {
            q(j - this.f8063e, s3);
        }
        s(j);
    }

    public final void q(long j, Y0 y02) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (y02 == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8428o.a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8428o.b(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            P1.e0(y02, bundle, true);
            R0 r02 = s0Var.f8743m;
            C0389s0.k(r02);
            r02.t("am", "_xa", bundle);
        }
    }

    public final void r(String str, long j, Y0 y02) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (y02 == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8428o.a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8428o.b(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            P1.e0(y02, bundle, true);
            R0 r02 = s0Var.f8743m;
            C0389s0.k(r02);
            r02.t("am", "_xu", bundle);
        }
    }

    public final void s(long j) {
        e eVar = this.f8061c;
        Iterator it = ((C1747b) eVar.keySet()).iterator();
        while (it.hasNext()) {
            eVar.put((String) it.next(), Long.valueOf(j));
        }
        if (!eVar.isEmpty()) {
            this.f8063e = j;
        }
    }
}
