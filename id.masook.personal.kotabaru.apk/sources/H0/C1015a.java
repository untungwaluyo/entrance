package h0;

import R.b;
import V2.n;
import V7.l;
import W6.c;
import a.C0252a;
import android.os.Build;
import android.support.v4.media.session.h;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import b3.C0334A;
import b3.C0392t0;
import f3.C0932i;
import f3.C0939p;
import g6.V;
import h4.m;
import h8.u;
import i.C1068E;
import i.C1091r;
import io.sentry.C1255t1;
import io.sentry.C1258u1;
import io.sentry.ILogger;
import io.sentry.J0;
import io.sentry.S1;
import io.sentry.W0;
import io.sentry.android.core.C1172m;
import io.sentry.android.core.D;
import io.sentry.android.core.H;
import io.sentry.m2;
import io.sentry.util.d;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import k4.u0;
import kotlin.jvm.internal.k;
import o.i;
import o3.C1497a;
import p.P;
import p.Z;
import p0.g;
import p4.C1586a;
import s0.s;
import y3.C1879f;
import z7.C1912a;

/* renamed from: h0.a  reason: case insensitive filesystem */
public class C1015a implements C0932i, Z, i, C1258u1, C1497a, P, b, C1879f {

    /* renamed from: a  reason: collision with root package name */
    public final Object f16829a;

    public /* synthetic */ C1015a(Object obj) {
        this.f16829a = obj;
    }

    public static V j(C1015a aVar) {
        u uVar = new u(C1912a.f24713h, 1);
        V v9 = (V) aVar.f16829a;
        FutureTask futureTask = new FutureTask(new C0392t0(v9, (l) uVar));
        ExecutorService executorService = (ExecutorService) v9.f16484d;
        executorService.execute(futureTask);
        return new V((Future) futureTask, (C0334A) v9.f16483c, executorService);
    }

    public c b(C1255t1 t1Var, m2 m2Var) {
        u0.y(t1Var, "Scopes are required");
        u0.y(m2Var, "SentryOptions is required");
        String outboxPath = ((C1172m) this.f16829a).f18551a.getOutboxPath();
        if (outboxPath == null || !h.c(outboxPath, m2Var.getLogger())) {
            m2Var.getLogger().h(S1.ERROR, "No outbox dir path is defined in options.", new Object[0]);
            return null;
        }
        return new c(m2Var.getLogger(), outboxPath, new W0(t1Var, m2Var.getEnvelopeReader(), m2Var.getSerializer(), m2Var.getLogger(), m2Var.getFlushTimeoutMillis(), m2Var.getMaxQueueSize()), new File(outboxPath));
    }

    public void c() {
        ((s0.P) this.f16829a).a();
    }

    public void f(H h5) {
        ((D) this.f16829a).getClass();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26 && i6 <= 28) {
            String callingPackage = h5.getCallingPackage();
            String packageName = h5.getContext().getPackageName();
            if (callingPackage == null || !callingPackage.equals(packageName)) {
                throw new SecurityException("Provider does not allow for granting of Uri permissions");
            }
        }
    }

    public void g() {
        ((s) this.f16829a).f23118d.M();
    }

    public /* synthetic */ boolean h(String str, ILogger iLogger) {
        return h.c(str, iLogger);
    }

    public void i(File file) {
        k.g(file, "file");
        u uVar = new u(file);
        V v9 = (V) this.f16829a;
        ((ExecutorService) v9.f16484d).execute(new FutureTask(new C0392t0(v9, (l) uVar)));
        k.g((C0334A) v9.f16483c, "logger");
    }

    public boolean n(o.k kVar, MenuItem menuItem) {
        return false;
    }

    public C0939p o(Object obj) {
        if (((C1586a) obj) == null) {
            return C0252a.q((Object) null);
        }
        n nVar = (n) this.f16829a;
        m.a((m) nVar.f5931c);
        m mVar = (m) nVar.f5931c;
        mVar.f16975m.q(mVar.f16968e.f17438a, (String) null);
        mVar.f16979q.c((Object) null);
        return C0252a.q((Object) null);
    }

    public void v(o.k kVar) {
        C1068E e9 = (C1068E) this.f16829a;
        boolean p5 = e9.f17229b.f21772a.p();
        C1091r rVar = e9.f17230c;
        if (p5) {
            rVar.onPanelClosed(108, kVar);
        } else if (rVar.onPreparePanel(0, (View) null, kVar)) {
            rVar.onMenuOpened(108, kVar);
        }
    }

    public C1015a(int i6) {
        switch (i6) {
            case 5:
                this.f16829a = new D((ILogger) J0.f18096a);
                return;
            case 6:
                this.f16829a = new d(new X0.l(22));
                return;
            case 13:
                this.f16829a = new LinkedHashSet();
                return;
            default:
                this.f16829a = new AtomicBoolean(false);
                return;
        }
    }

    public C1015a(TextView textView) {
        this.f16829a = new g(textView);
    }

    public void a(int i6) {
    }

    public void d(int i6) {
    }

    public void e(int i6, float f9) {
    }
}
