package io.sentry.android.core;

import A3.u;
import E1.c;
import I2.C0075g;
import X0.l;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.core.app.FrameMetricsAggregator;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.A2;
import io.sentry.C0;
import io.sentry.C1199e0;
import io.sentry.C1207g0;
import io.sentry.C1224l0;
import io.sentry.C1227m0;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.E;
import io.sentry.E1;
import io.sentry.E2;
import io.sentry.F2;
import io.sentry.S0;
import io.sentry.S1;
import io.sentry.X1;
import io.sentry.Y1;
import io.sentry.android.core.internal.util.h;
import io.sentry.android.core.performance.b;
import io.sentry.android.core.performance.e;
import io.sentry.android.core.performance.f;
import io.sentry.android.core.performance.g;
import io.sentry.m2;
import io.sentry.protocol.C;
import io.sentry.util.a;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class ActivityLifecycleIntegration implements C1227m0, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final Application f18219a;

    /* renamed from: b  reason: collision with root package name */
    public final D f18220b;

    /* renamed from: c  reason: collision with root package name */
    public C1255t1 f18221c;

    /* renamed from: d  reason: collision with root package name */
    public SentryAndroidOptions f18222d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f18223e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f18224f = false;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f18225g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f18226h = false;

    /* renamed from: i  reason: collision with root package name */
    public E f18227i = null;
    public C1199e0 j;

    /* renamed from: k  reason: collision with root package name */
    public final WeakHashMap f18228k = new WeakHashMap();

    /* renamed from: l  reason: collision with root package name */
    public final WeakHashMap f18229l = new WeakHashMap();

    /* renamed from: m  reason: collision with root package name */
    public final WeakHashMap f18230m = new WeakHashMap();

    /* renamed from: n  reason: collision with root package name */
    public E1 f18231n = new Y1(new Date(0), 0);

    /* renamed from: o  reason: collision with root package name */
    public Future f18232o = null;

    /* renamed from: p  reason: collision with root package name */
    public final WeakHashMap f18233p = new WeakHashMap();

    /* renamed from: q  reason: collision with root package name */
    public final C0075g f18234q;

    /* renamed from: r  reason: collision with root package name */
    public final a f18235r = new ReentrantLock();

    /* renamed from: s  reason: collision with root package name */
    public final a f18236s = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public ActivityLifecycleIntegration(Application application, D d9, C0075g gVar) {
        this.f18219a = application;
        this.f18220b = d9;
        this.f18234q = gVar;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f18225g = true;
        }
    }

    public static void c(C1199e0 e0Var, C1199e0 e0Var2) {
        E1 e12;
        if (e0Var != null && !e0Var.f()) {
            String b9 = e0Var.b();
            if (b9 == null || !b9.endsWith(" - Deadline Exceeded")) {
                b9 = e0Var.b() + " - Deadline Exceeded";
            }
            e0Var.d(b9);
            if (e0Var2 != null) {
                e12 = e0Var2.n();
            } else {
                e12 = null;
            }
            if (e12 == null) {
                e12 = e0Var.u();
            }
            d(e0Var, e12, A2.DEADLINE_EXCEEDED);
        }
    }

    public static void d(C1199e0 e0Var, E1 e12, A2 a22) {
        if (e0Var != null && !e0Var.f()) {
            if (a22 == null) {
                if (e0Var.m() != null) {
                    a22 = e0Var.m();
                } else {
                    a22 = A2.OK;
                }
            }
            e0Var.p(a22, e12);
        }
    }

    public final void b() {
        boolean z9;
        X1 x12;
        g c9 = f.d().c(this.f18222d);
        long j5 = 0;
        if (c9.f18596d != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            if (c9.b()) {
                j5 = c9.f18594b + c9.a();
            }
            x12 = new X1(j5 * 1000000);
        } else {
            x12 = null;
        }
        if (this.f18223e && x12 != null) {
            d(this.j, x12, (A2) null);
        }
    }

    public final void close() {
        this.f18219a.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f18222d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        C0075g gVar = this.f18234q;
        C1245q a3 = ((a) gVar.f2504f).a();
        try {
            if (gVar.o()) {
                gVar.p(new u((Object) gVar, 26), "FrameMetricsAggregator.stop");
                ((FrameMetricsAggregator) gVar.f2499a).f7200a.p();
            }
            ((ConcurrentHashMap) gVar.f2501c).clear();
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void e(C1207g0 g0Var, C1199e0 e0Var, C1199e0 e0Var2) {
        if (g0Var != null && !g0Var.f()) {
            A2 a22 = A2.DEADLINE_EXCEEDED;
            if (e0Var != null && !e0Var.f()) {
                e0Var.l(a22);
            }
            c(e0Var2, e0Var);
            Future future = this.f18232o;
            if (future != null) {
                future.cancel(false);
                this.f18232o = null;
            }
            A2 m4 = g0Var.m();
            if (m4 == null) {
                m4 = A2.OK;
            }
            g0Var.l(m4);
            C1255t1 t1Var = this.f18221c;
            if (t1Var != null) {
                t1Var.I(new C1164e(this, g0Var, 0));
            }
        }
    }

    public final void n(C1199e0 e0Var, C1199e0 e0Var2) {
        f d9 = f.d();
        g gVar = d9.f18582c;
        if (gVar.b() && gVar.f18596d == 0) {
            gVar.f18596d = SystemClock.uptimeMillis();
        }
        g gVar2 = d9.f18583d;
        if (gVar2.b() && gVar2.f18596d == 0) {
            gVar2.f18596d = SystemClock.uptimeMillis();
        }
        b();
        C1245q a3 = this.f18236s.a();
        try {
            SentryAndroidOptions sentryAndroidOptions = this.f18222d;
            if (sentryAndroidOptions != null && e0Var2 != null) {
                E1 a7 = sentryAndroidOptions.getDateProvider().a();
                e0Var2.j("time_to_initial_display", Long.valueOf(TimeUnit.NANOSECONDS.toMillis(a7.b(e0Var2.u()))), C0.MILLISECOND);
                d(e0Var2, a7, (A2) null);
            } else if (e0Var2 != null && !e0Var2.f()) {
                e0Var2.q();
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        boolean z9;
        C1255t1 t1Var = C1255t1.f19396a;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18222d = sentryAndroidOptions;
        this.f18221c = t1Var;
        if (!sentryAndroidOptions.isTracingEnabled() || !sentryAndroidOptions.isEnableAutoActivityLifecycleTracing()) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f18223e = z9;
        this.f18227i = this.f18222d.getFullyDisplayedReporter();
        this.f18224f = this.f18222d.isEnableTimeToFullDisplayTracing();
        this.f18219a.registerActivityLifecycleCallbacks(this);
        this.f18222d.getLogger().h(S1.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        C0540e2.d("ActivityLifecycle");
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        E e9;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.f18225g) {
            onActivityPreCreated(activity, bundle);
        }
        C1245q a3 = this.f18235r.a();
        try {
            if (!(this.f18221c == null || (sentryAndroidOptions = this.f18222d) == null || !sentryAndroidOptions.isEnableScreenTracking())) {
                this.f18221c.I(new U4.a(B8.g.h(activity), 5));
            }
            p(activity);
            C1199e0 e0Var = (C1199e0) this.f18228k.get(activity);
            C1199e0 e0Var2 = (C1199e0) this.f18229l.get(activity);
            this.f18226h = true;
            if (!(!this.f18223e || e0Var == null || e0Var2 == null || (e9 = this.f18227i) == null)) {
                e9.f18038a.add(new l(14));
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityDestroyed(Activity activity) {
        C1245q a3 = this.f18235r.a();
        WeakHashMap weakHashMap = this.f18230m;
        try {
            b bVar = (b) weakHashMap.remove(activity);
            if (bVar != null) {
                C1199e0 e0Var = bVar.f18571d;
                if (e0Var != null && !e0Var.f()) {
                    bVar.f18571d.l(A2.CANCELLED);
                }
                bVar.f18571d = null;
                C1199e0 e0Var2 = bVar.f18572e;
                if (e0Var2 != null && !e0Var2.f()) {
                    bVar.f18572e.l(A2.CANCELLED);
                }
                bVar.f18572e = null;
            }
            boolean z9 = this.f18223e;
            WeakHashMap weakHashMap2 = this.f18233p;
            if (z9) {
                C1199e0 e0Var3 = this.j;
                A2 a22 = A2.CANCELLED;
                if (e0Var3 != null && !e0Var3.f()) {
                    e0Var3.l(a22);
                }
                WeakHashMap weakHashMap3 = this.f18228k;
                C1199e0 e0Var4 = (C1199e0) weakHashMap3.get(activity);
                WeakHashMap weakHashMap4 = this.f18229l;
                C1199e0 e0Var5 = (C1199e0) weakHashMap4.get(activity);
                A2 a23 = A2.DEADLINE_EXCEEDED;
                if (e0Var4 != null && !e0Var4.f()) {
                    e0Var4.l(a23);
                }
                c(e0Var5, e0Var4);
                Future future = this.f18232o;
                if (future != null) {
                    future.cancel(false);
                    this.f18232o = null;
                }
                if (this.f18223e) {
                    e((C1207g0) weakHashMap2.get(activity), (C1199e0) null, (C1199e0) null);
                }
                this.j = null;
                weakHashMap3.remove(activity);
                weakHashMap4.remove(activity);
            }
            weakHashMap2.remove(activity);
            if (weakHashMap2.isEmpty() && !activity.isChangingConfigurations()) {
                this.f18226h = false;
                this.f18231n = new Y1(new Date(0), 0);
                weakHashMap.clear();
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityPaused(Activity activity) {
        C1245q a3 = this.f18235r.a();
        try {
            if (!this.f18225g) {
                onActivityPrePaused(activity);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: io.sentry.e0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onActivityPostCreated(android.app.Activity r3, android.os.Bundle r4) {
        /*
            r2 = this;
            java.util.WeakHashMap r4 = r2.f18230m
            java.lang.Object r4 = r4.get(r3)
            io.sentry.android.core.performance.b r4 = (io.sentry.android.core.performance.b) r4
            if (r4 == 0) goto L_0x0031
            io.sentry.e0 r0 = r2.j
            if (r0 == 0) goto L_0x000f
            goto L_0x0018
        L_0x000f:
            java.util.WeakHashMap r0 = r2.f18233p
            java.lang.Object r3 = r0.get(r3)
            r0 = r3
            io.sentry.e0 r0 = (io.sentry.C1199e0) r0
        L_0x0018:
            io.sentry.E1 r3 = r4.f18569b
            if (r3 == 0) goto L_0x0031
            if (r0 == 0) goto L_0x0031
            java.lang.String r3 = r4.f18568a
            java.lang.String r1 = ".onCreate"
            java.lang.String r3 = r3.concat(r1)
            io.sentry.E1 r1 = r4.f18569b
            io.sentry.e0 r3 = io.sentry.android.core.performance.b.a(r0, r3, r1)
            r4.f18571d = r3
            r3.q()
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ActivityLifecycleIntegration.onActivityPostCreated(android.app.Activity, android.os.Bundle):void");
    }

    public final void onActivityPostResumed(Activity activity) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: io.sentry.e0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onActivityPostStarted(android.app.Activity r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            java.util.WeakHashMap r2 = r0.f18230m
            java.lang.Object r2 = r2.get(r1)
            io.sentry.android.core.performance.b r2 = (io.sentry.android.core.performance.b) r2
            if (r2 == 0) goto L_0x00df
            io.sentry.e0 r3 = r0.j
            if (r3 == 0) goto L_0x0013
            goto L_0x001c
        L_0x0013:
            java.util.WeakHashMap r3 = r0.f18233p
            java.lang.Object r1 = r3.get(r1)
            r3 = r1
            io.sentry.e0 r3 = (io.sentry.C1199e0) r3
        L_0x001c:
            io.sentry.E1 r1 = r2.f18570c
            if (r1 == 0) goto L_0x0035
            if (r3 == 0) goto L_0x0035
            java.lang.String r1 = r2.f18568a
            java.lang.String r4 = ".onStart"
            java.lang.String r1 = r1.concat(r4)
            io.sentry.E1 r4 = r2.f18570c
            io.sentry.e0 r1 = io.sentry.android.core.performance.b.a(r3, r1, r4)
            r2.f18572e = r1
            r1.q()
        L_0x0035:
            io.sentry.e0 r1 = r2.f18571d
            if (r1 == 0) goto L_0x00df
            io.sentry.e0 r3 = r2.f18572e
            if (r3 != 0) goto L_0x003f
            goto L_0x00df
        L_0x003f:
            io.sentry.E1 r1 = r1.n()
            io.sentry.e0 r3 = r2.f18572e
            io.sentry.E1 r3 = r3.n()
            if (r1 == 0) goto L_0x00df
            if (r3 != 0) goto L_0x004f
            goto L_0x00df
        L_0x004f:
            long r4 = android.os.SystemClock.uptimeMillis()
            io.sentry.android.core.U r6 = io.sentry.android.core.C1169j.f18549a
            r6.getClass()
            io.sentry.Y1 r6 = new io.sentry.Y1
            r6.<init>()
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.NANOSECONDS
            io.sentry.e0 r8 = r2.f18571d
            io.sentry.E1 r8 = r8.u()
            long r8 = r6.b(r8)
            long r8 = r7.toMillis(r8)
            long r10 = r6.b(r1)
            long r10 = r7.toMillis(r10)
            io.sentry.e0 r1 = r2.f18572e
            io.sentry.E1 r1 = r1.u()
            long r12 = r6.b(r1)
            long r12 = r7.toMillis(r12)
            long r14 = r6.b(r3)
            long r14 = r7.toMillis(r14)
            io.sentry.android.core.performance.c r1 = new io.sentry.android.core.performance.c
            r1.<init>()
            io.sentry.e0 r3 = r2.f18571d
            java.lang.String r3 = r3.b()
            io.sentry.e0 r6 = r2.f18571d
            io.sentry.E1 r6 = r6.u()
            r16 = r14
            long r14 = r6.d()
            long r14 = r7.toMillis(r14)
            long r8 = r4 - r8
            long r10 = r4 - r10
            io.sentry.android.core.performance.g r6 = r1.f18573a
            r6.f18593a = r3
            r6.f18594b = r14
            r6.f18595c = r8
            r6.f18596d = r10
            io.sentry.e0 r3 = r2.f18572e
            java.lang.String r3 = r3.b()
            io.sentry.e0 r2 = r2.f18572e
            io.sentry.E1 r2 = r2.u()
            long r8 = r2.d()
            long r6 = r7.toMillis(r8)
            long r8 = r4 - r12
            long r4 = r4 - r16
            io.sentry.android.core.performance.g r2 = r1.f18574b
            r2.f18593a = r3
            r2.f18594b = r6
            r2.f18595c = r8
            r2.f18596d = r4
            io.sentry.android.core.performance.f r2 = io.sentry.android.core.performance.f.d()
            java.util.ArrayList r2 = r2.f18586g
            r2.add(r1)
        L_0x00df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ActivityLifecycleIntegration.onActivityPostStarted(android.app.Activity):void");
    }

    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        E1 e12;
        b bVar = new b(activity.getClass().getName());
        this.f18230m.put(activity, bVar);
        if (!this.f18226h) {
            C1255t1 t1Var = this.f18221c;
            if (t1Var != null) {
                e12 = t1Var.h().getDateProvider().a();
            } else {
                C1169j.f18549a.getClass();
                e12 = new Y1();
            }
            this.f18231n = e12;
            bVar.f18569b = e12;
        }
    }

    public final void onActivityPrePaused(Activity activity) {
        E1 e12;
        this.f18226h = true;
        C1255t1 t1Var = this.f18221c;
        if (t1Var != null) {
            e12 = t1Var.h().getDateProvider().a();
        } else {
            C1169j.f18549a.getClass();
            e12 = new Y1();
        }
        this.f18231n = e12;
    }

    public final void onActivityPreStarted(Activity activity) {
        E1 e12;
        b bVar = (b) this.f18230m.get(activity);
        if (bVar != null) {
            SentryAndroidOptions sentryAndroidOptions = this.f18222d;
            if (sentryAndroidOptions != null) {
                e12 = sentryAndroidOptions.getDateProvider().a();
            } else {
                C1169j.f18549a.getClass();
                e12 = new Y1();
            }
            bVar.f18570c = e12;
        }
    }

    public final void onActivityResumed(Activity activity) {
        C1245q a3 = this.f18235r.a();
        try {
            if (!this.f18225g) {
                onActivityPostStarted(activity);
            }
            if (this.f18223e) {
                C1199e0 e0Var = (C1199e0) this.f18228k.get(activity);
                C1199e0 e0Var2 = (C1199e0) this.f18229l.get(activity);
                if (activity.getWindow() != null) {
                    h.a(activity, new C1163d(this, e0Var2, e0Var, 0), this.f18220b);
                } else {
                    new Handler(Looper.getMainLooper()).post(new C1163d(this, e0Var2, e0Var, 1));
                }
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
        C1245q a3 = this.f18235r.a();
        try {
            if (!this.f18225g) {
                onActivityPostCreated(activity, (Bundle) null);
                onActivityPreStarted(activity);
            }
            if (this.f18223e) {
                this.f18234q.a(activity);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void p(Activity activity) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        X1 x12;
        Boolean bool;
        E1 e12;
        String str;
        String str2;
        X1 x13;
        boolean z9;
        Activity activity2 = activity;
        WeakReference weakReference = new WeakReference(activity2);
        if (this.f18221c != null) {
            WeakHashMap weakHashMap3 = this.f18233p;
            if (weakHashMap3.containsKey(activity2)) {
                return;
            }
            if (!this.f18223e) {
                weakHashMap3.put(activity2, S0.f18148a);
                if (this.f18222d.isEnableAutoTraceIdGeneration()) {
                    this.f18221c.I(new l(24));
                    return;
                }
                return;
            }
            Iterator it = weakHashMap3.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                weakHashMap = this.f18229l;
                weakHashMap2 = this.f18228k;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                e((C1207g0) entry.getValue(), (C1199e0) weakHashMap2.get(entry.getKey()), (C1199e0) weakHashMap.get(entry.getKey()));
            }
            String simpleName = activity.getClass().getSimpleName();
            g c9 = f.d().c(this.f18222d);
            D8.a aVar = null;
            boolean z10 = false;
            if (!((Boolean) C.f18259a.a()).booleanValue() || !c9.b()) {
                bool = null;
                x12 = null;
            } else {
                if (c9.b()) {
                    x13 = new X1(c9.f18594b * 1000000);
                } else {
                    x13 = null;
                }
                if (f.d().f18580a == e.COLD) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                bool = Boolean.valueOf(z9);
                x12 = x13;
            }
            F2 f22 = new F2();
            f22.f18055i = 30000L;
            if (this.f18222d.isEnableActivityLifecycleTracingAutoFinish()) {
                f22.f18054h = this.f18222d.getIdleTimeout();
                f22.f907c = true;
            }
            f22.f18053g = true;
            f22.j = new C1165f(this, weakReference, simpleName);
            if (this.f18226h || x12 == null || bool == null) {
                e12 = this.f18231n;
            } else {
                D8.a aVar2 = f.d().j;
                f.d().j = null;
                aVar = aVar2;
                e12 = x12;
            }
            f22.f908d = e12;
            if (aVar != null) {
                z10 = true;
            }
            f22.f18052f = z10;
            f22.f909e = "auto.ui.activity";
            C1207g0 G9 = this.f18221c.G(new E2(simpleName, C.COMPONENT, "ui.load", aVar), f22);
            c cVar = new c();
            cVar.f909e = "auto.ui.activity";
            if (!(this.f18226h || x12 == null || bool == null)) {
                if (bool.booleanValue()) {
                    str = "app.start.cold";
                } else {
                    str = "app.start.warm";
                }
                String str3 = str;
                if (bool.booleanValue()) {
                    str2 = "Cold Start";
                } else {
                    str2 = "Warm Start";
                }
                this.j = G9.s(str3, str2, x12, C1224l0.SENTRY, cVar);
                b();
            }
            String concat = simpleName.concat(" initial display");
            C1224l0 l0Var = C1224l0.SENTRY;
            C1199e0 s3 = G9.s("ui.load.initial_display", concat, e12, l0Var, cVar);
            weakHashMap2.put(activity2, s3);
            if (!(!this.f18224f || this.f18227i == null || this.f18222d == null)) {
                C1199e0 s9 = G9.s("ui.load.full_display", simpleName.concat(" full display"), e12, l0Var, cVar);
                try {
                    weakHashMap.put(activity2, s9);
                    this.f18232o = this.f18222d.getExecutorService().p(new C1163d(this, s9, s3, 2), 25000);
                } catch (RejectedExecutionException e9) {
                    this.f18222d.getLogger().q(S1.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e9);
                }
            }
            this.f18221c.I(new C1164e(this, G9, 1));
            weakHashMap3.put(activity2, G9);
        }
    }
}
