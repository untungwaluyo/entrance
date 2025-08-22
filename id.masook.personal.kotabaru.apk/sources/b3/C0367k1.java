package b3;

import I0.Y;
import I2.D;
import O3.b;
import V2.d;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.ComponentName;
import android.view.View;
import androidx.core.view.ViewCompat;
import c1.G;
import c4.C0457j;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.behavior.SwipeDismissBehavior;
import e1.C0860a;
import f3.C0926c;
import f3.C0927d;
import f3.C0928e;
import f3.C0929f;
import f3.C0931h;
import f3.C0932i;
import f3.C0934k;
import f3.C0936m;
import f3.C0937n;
import f3.C0939p;
import f8.C0952h;
import f8.Q;
import f8.r;
import g6.V;
import h1.C1029d;
import h1.p;
import io.sentry.C1245q;
import io.sentry.S1;
import io.sentry.android.core.NetworkBreadcrumbsIntegration;
import io.sentry.android.core.P;
import io.sentry.android.core.internal.util.a;
import io.sentry.android.replay.capture.c;
import io.sentry.m2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import k1.C1320a;
import k8.C1375b;
import k8.h;
import l1.q;
import m1.e;
import m7.C1423a;
import o7.f;
import q4.C1613b;
import y7.C1890b;

/* renamed from: b3.k1  reason: case insensitive filesystem */
public final class C0367k1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8628a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f8629b;

    /* renamed from: c  reason: collision with root package name */
    public Object f8630c;

    public /* synthetic */ C0367k1(int i6, Object obj, Object obj2, boolean z9) {
        this.f8628a = i6;
        this.f8630c = obj;
        this.f8629b = obj2;
    }

    private final void a() {
        synchronized (((C0937n) this.f8629b).f16167b) {
            ((C0927d) ((C0937n) this.f8629b).f16169d).u((C0939p) this.f8630c);
        }
    }

    private final void b() {
        synchronized (((C0937n) this.f8629b).f16167b) {
            try {
                C0928e eVar = (C0928e) ((C0937n) this.f8629b).f16169d;
                if (eVar != null) {
                    Exception g5 = ((C0939p) this.f8630c).g();
                    D.g(g5);
                    eVar.o(g5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        synchronized (((C0937n) this.f8629b).f16167b) {
            try {
                C0929f fVar = (C0929f) ((C0937n) this.f8629b).f16169d;
                if (fVar != null) {
                    fVar.i(((C0939p) this.f8630c).h());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        q c9 = ((C1320a) this.f8629b).f19866a.f15638h.c((String) this.f8630c);
        if (c9 != null && c9.c()) {
            synchronized (((C1320a) this.f8629b).f19868c) {
                ((C1320a) this.f8629b).f19871f.put(b.l(c9), c9);
                C1320a aVar = (C1320a) this.f8629b;
                ((C1320a) this.f8629b).f19872g.put(b.l(c9), p.a(aVar.f19873h, c9, (r) aVar.f19867b.f2684c, aVar));
            }
        }
    }

    private final void e() {
        int i6 = 0;
        while (true) {
            try {
                ((Runnable) this.f8630c).run();
            } catch (Throwable th) {
                h hVar = (h) this.f8629b;
                synchronized (hVar.f20288g) {
                    h.f20283h.decrementAndGet(hVar);
                    throw th;
                }
            }
            Runnable q02 = ((h) this.f8629b).q0();
            if (q02 != null) {
                this.f8630c = q02;
                i6++;
                if (i6 >= 16) {
                    h hVar2 = (h) this.f8629b;
                    if (C1375b.j(hVar2.f20285d, hVar2)) {
                        h hVar3 = (h) this.f8629b;
                        C1375b.i(hVar3.f20285d, hVar3, this);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    private final void f() {
        synchronized (((e) this.f8629b).f20517c) {
            try {
                ArrayList d9 = ((e) this.f8629b).f20518d.d(this.f8630c);
                e eVar = (e) this.f8629b;
                ArrayList arrayList = eVar.f20515a;
                if (arrayList == null && d9 != null) {
                    eVar.f20515a = d9;
                    eVar.f20519e.h(d9);
                } else if (arrayList != null && !arrayList.equals(d9)) {
                    e eVar2 = (e) this.f8629b;
                    eVar2.f20515a = d9;
                    eVar2.f20519e.h(d9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void g() {
        try {
            ((Runnable) this.f8629b).run();
            synchronized (((Y) this.f8630c).f2252b) {
                ((Y) this.f8630c).d();
            }
        } catch (Throwable th) {
            synchronized (((Y) this.f8630c).f2252b) {
                ((Y) this.f8630c).d();
                throw th;
            }
        }
    }

    private final void h() {
        synchronized (((LinkedHashSet) ((C1613b) this.f8630c).f22361a)) {
            C1613b.a((C1613b) this.f8630c, (byte[]) this.f8629b);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        if (r1 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (r1 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0045, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0052, code lost:
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        ((java.lang.Runnable) r10.f8630c).run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0062, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        c4.C0457j.f9099f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f8630c), r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            java.lang.Object r2 = r10.f8629b     // Catch:{ all -> 0x005e }
            c4.j r2 = (c4.C0457j) r2     // Catch:{ all -> 0x005e }
            java.util.ArrayDeque r2 = r2.f9101b     // Catch:{ all -> 0x005e }
            monitor-enter(r2)     // Catch:{ all -> 0x005e }
            r3 = 1
            if (r0 != 0) goto L_0x002c
            java.lang.Object r0 = r10.f8629b     // Catch:{ all -> 0x0020 }
            c4.j r0 = (c4.C0457j) r0     // Catch:{ all -> 0x0020 }
            int r4 = r0.f9102c     // Catch:{ all -> 0x0020 }
            r5 = 4
            if (r4 != r5) goto L_0x0022
            monitor-exit(r2)     // Catch:{ all -> 0x0020 }
            if (r1 == 0) goto L_0x001f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x001f:
            return
        L_0x0020:
            r0 = move-exception
            goto L_0x0083
        L_0x0022:
            long r6 = r0.f9103d     // Catch:{ all -> 0x0020 }
            r8 = 1
            long r6 = r6 + r8
            r0.f9103d = r6     // Catch:{ all -> 0x0020 }
            r0.f9102c = r5     // Catch:{ all -> 0x0020 }
            r0 = 1
        L_0x002c:
            java.lang.Object r4 = r10.f8629b     // Catch:{ all -> 0x0020 }
            c4.j r4 = (c4.C0457j) r4     // Catch:{ all -> 0x0020 }
            java.util.ArrayDeque r4 = r4.f9101b     // Catch:{ all -> 0x0020 }
            java.lang.Object r4 = r4.poll()     // Catch:{ all -> 0x0020 }
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch:{ all -> 0x0020 }
            r10.f8630c = r4     // Catch:{ all -> 0x0020 }
            if (r4 != 0) goto L_0x004d
            java.lang.Object r0 = r10.f8629b     // Catch:{ all -> 0x0020 }
            c4.j r0 = (c4.C0457j) r0     // Catch:{ all -> 0x0020 }
            r0.f9102c = r3     // Catch:{ all -> 0x0020 }
            monitor-exit(r2)     // Catch:{ all -> 0x0020 }
            if (r1 == 0) goto L_0x004c
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x004c:
            return
        L_0x004d:
            monitor-exit(r2)     // Catch:{ all -> 0x0020 }
            boolean r2 = java.lang.Thread.interrupted()     // Catch:{ all -> 0x005e }
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f8630c     // Catch:{ RuntimeException -> 0x0062 }
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch:{ RuntimeException -> 0x0062 }
            r3.run()     // Catch:{ RuntimeException -> 0x0062 }
        L_0x005b:
            r10.f8630c = r2     // Catch:{ all -> 0x005e }
            goto L_0x0002
        L_0x005e:
            r0 = move-exception
            goto L_0x0085
        L_0x0060:
            r0 = move-exception
            goto L_0x0080
        L_0x0062:
            r3 = move-exception
            java.util.logging.Logger r4 = c4.C0457j.f9099f     // Catch:{ all -> 0x0060 }
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch:{ all -> 0x0060 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0060 }
            r6.<init>()     // Catch:{ all -> 0x0060 }
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch:{ all -> 0x0060 }
            java.lang.Object r7 = r10.f8630c     // Catch:{ all -> 0x0060 }
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch:{ all -> 0x0060 }
            r6.append(r7)     // Catch:{ all -> 0x0060 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0060 }
            r4.log(r5, r6, r3)     // Catch:{ all -> 0x0060 }
            goto L_0x005b
        L_0x0080:
            r10.f8630c = r2     // Catch:{ all -> 0x005e }
            throw r0     // Catch:{ all -> 0x005e }
        L_0x0083:
            monitor-exit(r2)     // Catch:{ all -> 0x0020 }
            throw r0     // Catch:{ all -> 0x005e }
        L_0x0085:
            if (r1 == 0) goto L_0x008e
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L_0x008e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0367k1.i():void");
    }

    public final void run() {
        switch (this.f8628a) {
            case 0:
                ((C0373m1) this.f8629b).f8654c.x((ComponentName) this.f8630c);
                return;
            case 1:
                C0376n1 n1Var = ((C0373m1) this.f8629b).f8654c;
                n1Var.f8662e = null;
                if (((F2.b) this.f8630c).f1132b == 7777) {
                    if (n1Var.f8665h == null) {
                        n1Var.f8665h = Executors.newScheduledThreadPool(1);
                    }
                    n1Var.f8665h.schedule(new E2.e((Object) this, 15), ((Long) H.f8149a0.a((Object) null)).longValue(), TimeUnit.MILLISECONDS);
                    return;
                }
                n1Var.B();
                return;
            case 2:
                K1 k12 = (K1) this.f8630c;
                k12.A();
                k12.c().m();
                if (k12.f8250p == null) {
                    k12.f8250p = new ArrayList();
                }
                k12.f8250p.add((Runnable) this.f8629b);
                k12.q();
                return;
            case 3:
                ((C0385q1) ((Service) ((L8.h) this.f8630c).f3856b)).c((JobParameters) this.f8629b);
                return;
            case 4:
                try {
                    i();
                    return;
                } catch (Error e9) {
                    synchronized (((C0457j) this.f8629b).f9101b) {
                        ((C0457j) this.f8629b).f9102c = 1;
                        throw e9;
                    }
                }
            case 5:
                G b9 = G.b();
                int i6 = C0860a.f15828e;
                b9.getClass();
                ((C0860a) this.f8629b).f15829a.c((q) this.f8630c);
                return;
            case 6:
                if (((C0939p) this.f8630c).f16173d) {
                    ((C0936m) this.f8629b).f16165d.n();
                    return;
                }
                try {
                    ((C0936m) this.f8629b).f16165d.m(((C0936m) this.f8629b).f16164c.p((C0939p) this.f8630c));
                    return;
                } catch (C0931h e10) {
                    if (e10.getCause() instanceof Exception) {
                        ((C0936m) this.f8629b).f16165d.l((Exception) e10.getCause());
                        return;
                    } else {
                        ((C0936m) this.f8629b).f16165d.l(e10);
                        return;
                    }
                } catch (Exception e11) {
                    ((C0936m) this.f8629b).f16165d.l(e11);
                    return;
                }
            case 7:
                C0936m mVar = (C0936m) this.f8629b;
                try {
                    C0939p pVar = (C0939p) mVar.f16164c.p((C0939p) this.f8630c);
                    if (pVar == null) {
                        mVar.o(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    d dVar = C0934k.f16153b;
                    pVar.d(dVar, mVar);
                    pVar.c(dVar, mVar);
                    pVar.f16171b.e(new C0937n(dVar, (C0926c) mVar));
                    pVar.q();
                    return;
                } catch (C0931h e12) {
                    if (e12.getCause() instanceof Exception) {
                        mVar.f16165d.l((Exception) e12.getCause());
                        return;
                    } else {
                        mVar.f16165d.l(e12);
                        return;
                    }
                } catch (Exception e13) {
                    mVar.f16165d.l(e13);
                    return;
                }
            case 8:
                a();
                return;
            case 9:
                b();
                return;
            case 10:
                c();
                return;
            case 11:
                C0937n nVar = (C0937n) this.f8629b;
                try {
                    C0939p o5 = ((C0932i) nVar.f16167b).o(((C0939p) this.f8630c).h());
                    d dVar2 = C0934k.f16153b;
                    o5.d(dVar2, nVar);
                    o5.c(dVar2, nVar);
                    o5.f16171b.e(new C0937n(dVar2, (C0926c) nVar));
                    o5.q();
                    return;
                } catch (C0931h e14) {
                    if (e14.getCause() instanceof Exception) {
                        nVar.o((Exception) e14.getCause());
                        return;
                    } else {
                        nVar.o(e14);
                        return;
                    }
                } catch (CancellationException unused) {
                    nVar.b();
                    return;
                } catch (Exception e15) {
                    nVar.o(e15);
                    return;
                }
            case 12:
                C0939p pVar2 = (C0939p) this.f8630c;
                try {
                    pVar2.m(((Callable) this.f8629b).call());
                    return;
                } catch (Exception e16) {
                    pVar2.l(e16);
                    return;
                } catch (Throwable th) {
                    pVar2.l(new RuntimeException(th));
                    return;
                }
            case 13:
                ((C0952h) this.f8629b).D((Q) this.f8630c);
                return;
            case 14:
                if (!((NetworkBreadcrumbsIntegration) this.f8629b).f18313e) {
                    C1245q a3 = ((NetworkBreadcrumbsIntegration) this.f8629b).f18312d.a();
                    try {
                        ((NetworkBreadcrumbsIntegration) this.f8629b).f18315g = new P(((NetworkBreadcrumbsIntegration) this.f8629b).f18310b, ((m2) this.f8630c).getDateProvider());
                        NetworkBreadcrumbsIntegration networkBreadcrumbsIntegration = (NetworkBreadcrumbsIntegration) this.f8629b;
                        if (a.f(networkBreadcrumbsIntegration.f18309a, networkBreadcrumbsIntegration.f18311c, networkBreadcrumbsIntegration.f18310b, networkBreadcrumbsIntegration.f18315g)) {
                            ((NetworkBreadcrumbsIntegration) this.f8629b).f18311c.h(S1.DEBUG, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                            C0540e2.d("NetworkBreadcrumbs");
                        } else {
                            ((NetworkBreadcrumbsIntegration) this.f8629b).f18311c.h(S1.DEBUG, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
                        }
                        a3.close();
                        return;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        break;
                    }
                } else {
                    return;
                }
            case 15:
                d();
                return;
            case 16:
                c0.d dVar3 = ((SwipeDismissBehavior) this.f8629b).f13782a;
                if (dVar3 != null && dVar3.g()) {
                    ViewCompat.U((View) this.f8630c, this);
                    return;
                }
                return;
            case 17:
                e();
                return;
            case 18:
                f();
                return;
            case 19:
                g();
                return;
            case 20:
                h();
                return;
            default:
                V v9 = (V) this.f8630c;
                try {
                    f.f21357b.post(new c(new C1029d(2, new B7.a(this, V.H(v9), 6))));
                    return;
                } catch (C1423a unused2) {
                    ((C0334A) v9.f16483c).getClass();
                    f.f21357b.post(new c(new C1029d(2, new C1890b(this, 0))));
                    return;
                } catch (InterruptedException unused3) {
                    ((C0334A) v9.f16483c).getClass();
                    return;
                } catch (CancellationException unused4) {
                    ((C0334A) v9.f16483c).getClass();
                    return;
                } catch (ExecutionException unused5) {
                    ((C0334A) v9.f16483c).getClass();
                    f.f21357b.post(new c(new C1029d(2, new C1890b(this, 1))));
                    return;
                }
        }
        throw th;
    }

    public String toString() {
        String str;
        switch (this.f8628a) {
            case 4:
                Runnable runnable = (Runnable) this.f8630c;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i6 = ((C0457j) this.f8629b).f9102c;
                if (i6 == 1) {
                    str = "IDLE";
                } else if (i6 == 2) {
                    str = "QUEUING";
                } else if (i6 == 3) {
                    str = "QUEUED";
                } else if (i6 != 4) {
                    str = "null";
                } else {
                    str = "RUNNING";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0367k1(Object obj, Object obj2, int i6) {
        this.f8628a = i6;
        this.f8630c = obj2;
        this.f8629b = obj;
    }

    public C0367k1(L8.h hVar, K1 k12, Runnable runnable) {
        this.f8628a = 2;
        this.f8630c = k12;
        this.f8629b = runnable;
        Objects.requireNonNull(hVar);
    }

    public C0367k1(C0373m1 m1Var, F2.b bVar) {
        this.f8628a = 1;
        this.f8630c = bVar;
        Objects.requireNonNull(m1Var);
        this.f8629b = m1Var;
    }

    public C0367k1(C0457j jVar) {
        this.f8628a = 4;
        this.f8629b = jVar;
    }

    public C0367k1(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z9) {
        this.f8628a = 16;
        this.f8629b = swipeDismissBehavior;
        this.f8630c = view;
    }
}
