package io.sentry.android.core;

import A3.u;
import android.os.Build;
import b3.C0354g0;
import io.sentry.C1157a0;
import io.sentry.C1192c1;
import io.sentry.C1220k;
import io.sentry.C1226m;
import io.sentry.C1245q;
import io.sentry.C1267x1;
import io.sentry.D2;
import io.sentry.E1;
import io.sentry.ILogger;
import io.sentry.K;
import io.sentry.K0;
import io.sentry.N;
import io.sentry.S1;
import io.sentry.X;
import io.sentry.Y1;
import io.sentry.Z0;
import io.sentry.android.core.internal.util.o;
import io.sentry.m2;
import io.sentry.protocol.t;
import io.sentry.transport.n;
import io.sentry.util.a;
import io.sentry.util.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: io.sentry.android.core.h  reason: case insensitive filesystem */
public final class C1167h implements N, n {

    /* renamed from: a  reason: collision with root package name */
    public final ILogger f18430a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18431b;

    /* renamed from: c  reason: collision with root package name */
    public final int f18432c;

    /* renamed from: d  reason: collision with root package name */
    public final C1157a0 f18433d;

    /* renamed from: e  reason: collision with root package name */
    public final D f18434e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f18435f = false;

    /* renamed from: g  reason: collision with root package name */
    public final o f18436g;

    /* renamed from: h  reason: collision with root package name */
    public C1175p f18437h = null;

    /* renamed from: i  reason: collision with root package name */
    public boolean f18438i = false;
    public X j;

    /* renamed from: k  reason: collision with root package name */
    public Future f18439k;

    /* renamed from: l  reason: collision with root package name */
    public C1220k f18440l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f18441m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    public t f18442n;

    /* renamed from: o  reason: collision with root package name */
    public t f18443o;

    /* renamed from: p  reason: collision with root package name */
    public final AtomicBoolean f18444p;

    /* renamed from: q  reason: collision with root package name */
    public E1 f18445q;

    /* renamed from: r  reason: collision with root package name */
    public volatile boolean f18446r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f18447s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f18448t;

    /* renamed from: u  reason: collision with root package name */
    public int f18449u;

    /* renamed from: v  reason: collision with root package name */
    public final a f18450v;

    /* renamed from: w  reason: collision with root package name */
    public final a f18451w;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v2, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public C1167h(D d9, o oVar, ILogger iLogger, String str, int i6, C1157a0 a0Var) {
        t tVar = t.f19249b;
        this.f18442n = tVar;
        this.f18443o = tVar;
        this.f18444p = new AtomicBoolean(false);
        this.f18445q = new Y1();
        this.f18446r = true;
        this.f18447s = false;
        this.f18448t = false;
        this.f18449u = 0;
        this.f18450v = new ReentrantLock();
        this.f18451w = new ReentrantLock();
        this.f18430a = iLogger;
        this.f18436g = oVar;
        this.f18434e = d9;
        this.f18431b = str;
        this.f18432c = i6;
        this.f18433d = a0Var;
    }

    public final void a() {
        X x = this.j;
        if ((x == null || x == K0.f18102b) && C1267x1.b() != K0.f18102b) {
            this.j = C1267x1.b();
            this.f18440l = C1267x1.b().h().getCompositePerformanceCollector();
            io.sentry.transport.o A9 = this.j.A();
            if (A9 != null) {
                ((CopyOnWriteArrayList) A9.f19448e).add(this);
            }
        }
    }

    public final void b() {
        a();
        this.f18434e.getClass();
        if (Build.VERSION.SDK_INT >= 22) {
            boolean z9 = this.f18435f;
            ILogger iLogger = this.f18430a;
            if (!z9) {
                this.f18435f = true;
                String str = this.f18431b;
                if (str == null) {
                    iLogger.h(S1.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
                } else {
                    int i6 = this.f18432c;
                    if (i6 <= 0) {
                        iLogger.h(S1.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i6));
                    } else {
                        this.f18437h = new C1175p(str, ((int) TimeUnit.SECONDS.toMicros(1)) / i6, this.f18436g, (C1157a0) null, this.f18430a);
                    }
                }
            }
            if (this.f18437h != null) {
                X x = this.j;
                if (x != null) {
                    io.sentry.transport.o A9 = x.A();
                    if (A9 != null && (A9.b(C1226m.All) || A9.b(C1226m.ProfileChunkUi))) {
                        iLogger.h(S1.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                        c(false);
                        return;
                    } else if (this.j.h().getConnectionStatusProvider().a() == K.DISCONNECTED) {
                        iLogger.h(S1.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
                        c(false);
                        return;
                    } else {
                        this.f18445q = this.j.h().getDateProvider().a();
                    }
                } else {
                    this.f18445q = new Y1();
                }
                if (this.f18437h.c() != null) {
                    this.f18438i = true;
                    t tVar = this.f18442n;
                    t tVar2 = t.f19249b;
                    if (tVar == tVar2) {
                        this.f18442n = new t();
                    }
                    if (this.f18443o == tVar2) {
                        this.f18443o = new t();
                    }
                    C1220k kVar = this.f18440l;
                    if (kVar != null) {
                        kVar.c(this.f18443o.toString());
                    }
                    try {
                        this.f18439k = this.f18433d.p(new u((Object) this, 27), 60000);
                    } catch (RejectedExecutionException e9) {
                        iLogger.q(S1.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e9);
                        this.f18447s = true;
                    }
                }
            }
        }
    }

    public final void c(boolean z9) {
        List list;
        C1245q a3;
        a();
        C1245q a7 = this.f18450v.a();
        try {
            Future future = this.f18439k;
            if (future != null) {
                future.cancel(true);
            }
            if (this.f18437h != null) {
                if (this.f18438i) {
                    this.f18434e.getClass();
                    if (Build.VERSION.SDK_INT < 22) {
                        a7.close();
                        return;
                    }
                    C1220k kVar = this.f18440l;
                    if (kVar != null) {
                        list = kVar.f(this.f18443o.toString());
                    } else {
                        list = null;
                    }
                    C0354g0 a9 = this.f18437h.a(list, false);
                    ILogger iLogger = this.f18430a;
                    if (a9 == null) {
                        iLogger.h(S1.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                    } else {
                        a3 = this.f18451w.a();
                        this.f18441m.add(new Z0(this.f18442n, this.f18443o, (HashMap) a9.f8567e, (File) a9.f8566d, this.f18445q));
                        a3.close();
                    }
                    this.f18438i = false;
                    this.f18443o = t.f19249b;
                    X x = this.j;
                    if (x != null) {
                        m2 h5 = x.h();
                        try {
                            h5.getExecutorService().submit(new S(this, h5, x, 2));
                        } catch (Throwable th) {
                            h5.getLogger().q(S1.DEBUG, "Failed to send profile chunks.", th);
                        }
                    }
                    if (!z9 || this.f18447s) {
                        this.f18442n = t.f19249b;
                        iLogger.h(S1.DEBUG, "Profile chunk finished.", new Object[0]);
                    } else {
                        iLogger.h(S1.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                        b();
                    }
                    a7.close();
                    return;
                }
            }
            t tVar = t.f19249b;
            this.f18442n = tVar;
            this.f18443o = tVar;
            a7.close();
            return;
            throw th;
            throw th;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public final void d(io.sentry.transport.o oVar) {
        if (oVar.b(C1226m.All) || oVar.b(C1226m.ProfileChunkUi)) {
            this.f18430a.h(S1.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            c(false);
        }
    }

    public final void f(boolean z9) {
        C1245q a3 = this.f18450v.a();
        try {
            this.f18449u = 0;
            this.f18447s = true;
            if (z9) {
                c(false);
                this.f18444p.set(true);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void g(C1192c1 c1Var) {
        C1245q a3 = this.f18450v.a();
        try {
            int i6 = C1166g.f18429a[c1Var.ordinal()];
            if (i6 == 1) {
                int i9 = this.f18449u - 1;
                this.f18449u = i9;
                if (i9 > 0) {
                    a3.close();
                    return;
                }
                if (i9 < 0) {
                    this.f18449u = 0;
                }
                this.f18447s = true;
            } else if (i6 == 2) {
                this.f18447s = true;
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void j(C1192c1 c1Var, D2 d22) {
        boolean z9;
        C1245q a3 = this.f18450v.a();
        try {
            if (this.f18446r) {
                double c9 = h.a().c();
                Double profileSessionSampleRate = d22.f18036a.getProfileSessionSampleRate();
                if (profileSessionSampleRate == null || profileSessionSampleRate.doubleValue() < c9) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                this.f18448t = z9;
                this.f18446r = false;
            }
            if (!this.f18448t) {
                this.f18430a.h(S1.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                a3.close();
                return;
            }
            int i6 = C1166g.f18429a[c1Var.ordinal()];
            if (i6 == 1) {
                if (this.f18449u < 0) {
                    this.f18449u = 0;
                }
                this.f18449u++;
            } else if (i6 == 2) {
                if (this.f18438i) {
                    this.f18430a.h(S1.DEBUG, "Profiler is already running.", new Object[0]);
                    a3.close();
                    return;
                }
            }
            if (!this.f18438i) {
                this.f18430a.h(S1.DEBUG, "Started Profiler.", new Object[0]);
                b();
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void o() {
        this.f18446r = true;
    }

    public final t r() {
        return this.f18442n;
    }
}
