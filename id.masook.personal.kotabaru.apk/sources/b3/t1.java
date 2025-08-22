package b3;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import java.util.Objects;

public final class t1 extends C0380p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8772e = 1;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f8773f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var, A0 a02) {
        super(a02);
        Objects.requireNonNull(u1Var);
        this.f8773f = u1Var;
    }

    public final void a() {
        switch (this.f8772e) {
            case 0:
                u1 u1Var = (u1) this.f8773f;
                v1 v1Var = (v1) u1Var.f8781d;
                v1Var.m();
                C0389s0 s0Var = (C0389s0) v1Var.f2148b;
                s0Var.f8741k.getClass();
                u1Var.a(SystemClock.elapsedRealtime(), false, false);
                D d9 = s0Var.f8744n;
                C0389s0.i(d9);
                s0Var.f8741k.getClass();
                d9.p(SystemClock.elapsedRealtime());
                return;
            case 1:
                A1 a12 = (A1) this.f8773f;
                a12.q();
                Y y8 = ((C0389s0) a12.f2148b).f8737f;
                C0389s0.l(y8);
                y8.f8428o.a("Starting upload from DelayedRunnable");
                a12.f8030c.q();
                return;
            default:
                K1 k12 = (K1) this.f8773f;
                k12.c().m();
                String str = (String) k12.f8251q.pollFirst();
                if (str != null) {
                    k12.e().getClass();
                    k12.f8234I = SystemClock.elapsedRealtime();
                    k12.a().f8428o.b(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    Context context = k12.f8246l.f8732a;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        context.sendBroadcast(intent, (String) null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    }
                }
                k12.F();
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t1(A1 a12, A0 a02) {
        super(a02);
        Objects.requireNonNull(a12);
        this.f8773f = a12;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t1(K1 k12, A0 a02) {
        super(a02);
        Objects.requireNonNull(k12);
        this.f8773f = k12;
    }
}
