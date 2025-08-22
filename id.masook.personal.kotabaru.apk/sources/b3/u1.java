package b3;

import android.os.Bundle;
import android.os.SystemClock;
import io.sentry.transport.d;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.internal.k;

public final class u1 {

    /* renamed from: a  reason: collision with root package name */
    public long f8778a;

    /* renamed from: b  reason: collision with root package name */
    public long f8779b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f8780c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8781d;

    public u1(v1 v1Var) {
        Objects.requireNonNull(v1Var);
        this.f8781d = v1Var;
        C0389s0 s0Var = (C0389s0) v1Var.f2148b;
        this.f8780c = new t1(this, (A0) s0Var);
        s0Var.f8741k.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f8778a = elapsedRealtime;
        this.f8779b = elapsedRealtime;
    }

    public boolean a(long j, boolean z9, boolean z10) {
        v1 v1Var = (v1) this.f8781d;
        v1Var.m();
        v1Var.n();
        C0389s0 s0Var = (C0389s0) v1Var.f2148b;
        if (s0Var.b()) {
            C0357h0 h0Var = s0Var.f8736e;
            C0389s0.j(h0Var);
            s0Var.f8741k.getClass();
            h0Var.f8596q.b(System.currentTimeMillis());
        }
        long j5 = j - this.f8778a;
        Y y8 = s0Var.f8737f;
        if (z9 || j5 >= 1000) {
            if (!z10) {
                j5 = j - this.f8779b;
                this.f8779b = j;
            }
            C0389s0.l(y8);
            y8.f8428o.b(Long.valueOf(j5), "Recording user engagement, ms");
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j5);
            C0343c1 c1Var = s0Var.f8742l;
            C0389s0.k(c1Var);
            P1.e0(c1Var.s(!s0Var.f8735d.A()), bundle, true);
            if (!z10) {
                R0 r02 = s0Var.f8743m;
                C0389s0.k(r02);
                r02.t("auto", "_e", bundle);
            }
            this.f8778a = j;
            t1 t1Var = (t1) this.f8780c;
            t1Var.c();
            t1Var.b(((Long) H.f8191r0.a((Object) null)).longValue());
            return true;
        }
        C0389s0.l(y8);
        y8.f8428o.b(Long.valueOf(j5), "Screen exposed for less than 1000 ms. Event not sent. time");
        return false;
    }

    public u1(d dVar) {
        k.f(dVar, "dateProvider");
        this.f8780c = dVar;
        this.f8781d = new LinkedHashMap(10);
    }
}
