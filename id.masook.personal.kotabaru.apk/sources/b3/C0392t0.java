package b3;

import I0.Q;
import I2.D;
import V7.l;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.V;
import io.sentry.C1219j1;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* renamed from: b3.t0  reason: case insensitive filesystem */
public final class C0392t0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8769a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f8770b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f8771c;

    public C0392t0(V v9, l lVar) {
        this.f8771c = v9;
        this.f8770b = lVar;
    }

    public final Object call() {
        switch (this.f8769a) {
            case 0:
                C0402y0 y0Var = (C0402y0) this.f8770b;
                y0Var.f8814g.A();
                C0377o oVar = y0Var.f8814g.f8238c;
                K1.S(oVar);
                return oVar.j0((String) this.f8771c);
            case 1:
                C0402y0 y0Var2 = (C0402y0) this.f8770b;
                y0Var2.f8814g.A();
                return new C0359i(y0Var2.f8814g.o0(((R1) this.f8771c).f8352a));
            case 2:
                R1 r12 = (R1) this.f8771c;
                String str = r12.f8352a;
                D.g(str);
                K1 k12 = (K1) this.f8770b;
                E0 b9 = k12.b(str);
                D0 d02 = D0.ANALYTICS_STORAGE;
                if (b9.i(d02) && E0.c(100, r12.f8369s).i(d02)) {
                    return k12.a0(r12).E();
                }
                k12.a().f8428o.a("Analytics storage consent denied. Returning null app instance id");
                return null;
            case 3:
                Cursor z9 = C0540e2.z((WorkDatabase_Impl) ((C1219j1) this.f8770b).f19015b, (Q) this.f8771c, false);
                try {
                    Long l5 = null;
                    if (z9.moveToFirst()) {
                        if (!z9.isNull(0)) {
                            l5 = Long.valueOf(z9.getLong(0));
                        }
                    }
                    return l5;
                } finally {
                    z9.close();
                }
            default:
                return ((l) this.f8770b).invoke(((Future) ((V) this.f8771c).f16482b).get());
        }
    }

    public void finalize() {
        switch (this.f8769a) {
            case 3:
                ((Q) this.f8771c).b();
                return;
            default:
                super.finalize();
                return;
        }
    }

    public C0392t0(C0402y0 y0Var, R1 r12) {
        this.f8771c = r12;
        Objects.requireNonNull(y0Var);
        this.f8770b = y0Var;
    }

    public C0392t0(C0402y0 y0Var, String str) {
        this.f8771c = str;
        Objects.requireNonNull(y0Var);
        this.f8770b = y0Var;
    }

    public C0392t0(K1 k12, R1 r12) {
        this.f8771c = r12;
        Objects.requireNonNull(k12);
        this.f8770b = k12;
    }

    public C0392t0(C1219j1 j1Var, Q q5) {
        this.f8770b = j1Var;
        this.f8771c = q5;
    }
}
