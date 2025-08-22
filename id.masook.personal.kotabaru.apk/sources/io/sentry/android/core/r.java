package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import d2.j;
import io.sentry.C1157a0;
import io.sentry.C1196d1;
import io.sentry.C1200e1;
import io.sentry.C1207g0;
import io.sentry.C1211h0;
import io.sentry.C1245q;
import io.sentry.C1267x1;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.internal.util.o;
import io.sentry.m2;
import io.sentry.t2;
import io.sentry.util.a;
import io.sentry.util.d;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class r implements C1211h0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f18601a;

    /* renamed from: b  reason: collision with root package name */
    public final ILogger f18602b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18603c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f18604d;

    /* renamed from: e  reason: collision with root package name */
    public final int f18605e;

    /* renamed from: f  reason: collision with root package name */
    public final C1157a0 f18606f;

    /* renamed from: g  reason: collision with root package name */
    public final D f18607g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f18608h = false;

    /* renamed from: i  reason: collision with root package name */
    public int f18609i = 0;
    public final o j;

    /* renamed from: k  reason: collision with root package name */
    public C1200e1 f18610k;

    /* renamed from: l  reason: collision with root package name */
    public C1175p f18611l = null;

    /* renamed from: m  reason: collision with root package name */
    public long f18612m;

    /* renamed from: n  reason: collision with root package name */
    public long f18613n;

    /* renamed from: o  reason: collision with root package name */
    public Date f18614o;

    /* renamed from: p  reason: collision with root package name */
    public final a f18615p = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v2, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public r(Context context, D d9, o oVar, ILogger iLogger, String str, boolean z9, int i6, C1157a0 a0Var) {
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18601a = applicationContext != null ? applicationContext : context;
        u0.y(iLogger, "ILogger is required");
        this.f18602b = iLogger;
        this.j = oVar;
        u0.y(d9, "The BuildInfoProvider is required.");
        this.f18607g = d9;
        this.f18603c = str;
        this.f18604d = z9;
        this.f18605e = i6;
        u0.y(a0Var, "The ISentryExecutorService is required.");
        this.f18606f = a0Var;
        this.f18614o = u0.f();
    }

    public final void a() {
        if (!this.f18608h) {
            this.f18608h = true;
            boolean z9 = this.f18604d;
            ILogger iLogger = this.f18602b;
            if (!z9) {
                iLogger.h(S1.INFO, "Profiling is disabled in options.", new Object[0]);
                return;
            }
            String str = this.f18603c;
            if (str == null) {
                iLogger.h(S1.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
                return;
            }
            int i6 = this.f18605e;
            if (i6 <= 0) {
                iLogger.h(S1.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i6));
                return;
            }
            this.f18611l = new C1175p(str, ((int) TimeUnit.SECONDS.toMicros(1)) / i6, this.j, this.f18606f, this.f18602b);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x0131 A[Catch:{ all -> 0x003f, all -> 0x016a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.C1196d1 b(java.lang.String r32, java.lang.String r33, java.lang.String r34, boolean r35, java.util.List r36, io.sentry.m2 r37) {
        /*
            r31 = this;
            r1 = r31
            r0 = r37
            r2 = 2
            r3 = 0
            r4 = 1
            io.sentry.android.core.D r5 = r1.f18607g
            io.sentry.util.a r6 = r1.f18615p
            io.sentry.q r6 = r6.a()
            io.sentry.android.core.p r7 = r1.f18611l     // Catch:{ all -> 0x003f }
            r8 = 0
            if (r7 != 0) goto L_0x0018
            r6.close()
            return r8
        L_0x0018:
            r5.getClass()     // Catch:{ all -> 0x003f }
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x003f }
            r9 = 22
            if (r7 >= r9) goto L_0x0025
            r6.close()
            return r8
        L_0x0025:
            io.sentry.e1 r7 = r1.f18610k     // Catch:{ all -> 0x003f }
            io.sentry.ILogger r9 = r1.f18602b
            if (r7 == 0) goto L_0x0154
            java.lang.String r7 = r7.f18937a     // Catch:{ all -> 0x003f }
            r15 = r33
            boolean r7 = r7.equals(r15)     // Catch:{ all -> 0x003f }
            if (r7 != 0) goto L_0x0037
            goto L_0x0154
        L_0x0037:
            int r7 = r1.f18609i     // Catch:{ all -> 0x003f }
            if (r7 <= 0) goto L_0x0043
            int r7 = r7 - r4
            r1.f18609i = r7     // Catch:{ all -> 0x003f }
            goto L_0x0043
        L_0x003f:
            r0 = move-exception
            r2 = r0
            goto L_0x0166
        L_0x0043:
            io.sentry.S1 r7 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x003f }
            java.lang.String r10 = "Transaction %s (%s) finished."
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x003f }
            r2[r3] = r32     // Catch:{ all -> 0x003f }
            r2[r4] = r34     // Catch:{ all -> 0x003f }
            r9.h(r7, r10, r2)     // Catch:{ all -> 0x003f }
            int r2 = r1.f18609i     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x007b
            io.sentry.e1 r0 = r1.f18610k     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x0077
            long r2 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x003f }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x003f }
            long r3 = r1.f18612m     // Catch:{ all -> 0x003f }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x003f }
            long r4 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x003f }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x003f }
            long r9 = r1.f18613n     // Catch:{ all -> 0x003f }
            java.lang.Long r5 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x003f }
            r0.a(r2, r3, r4, r5)     // Catch:{ all -> 0x003f }
        L_0x0077:
            r6.close()
            return r8
        L_0x007b:
            io.sentry.android.core.p r2 = r1.f18611l     // Catch:{ all -> 0x003f }
            r7 = r36
            b3.g0 r2 = r2.a(r7, r3)     // Catch:{ all -> 0x003f }
            if (r2 != 0) goto L_0x0089
            r6.close()
            return r8
        L_0x0089:
            long r9 = r2.f8563a     // Catch:{ all -> 0x003f }
            long r11 = r1.f18612m     // Catch:{ all -> 0x003f }
            long r11 = r9 - r11
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ all -> 0x003f }
            r13.<init>(r4)     // Catch:{ all -> 0x003f }
            io.sentry.e1 r4 = r1.f18610k     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x009b
            r13.add(r4)     // Catch:{ all -> 0x003f }
        L_0x009b:
            r1.f18610k = r8     // Catch:{ all -> 0x003f }
            r1.f18609i = r3     // Catch:{ all -> 0x003f }
            java.lang.String r4 = "0"
            boolean r7 = r0 instanceof io.sentry.android.core.SentryAndroidOptions     // Catch:{ all -> 0x003f }
            if (r7 == 0) goto L_0x00b0
            android.content.Context r7 = r1.f18601a     // Catch:{ all -> 0x003f }
            r8 = r0
            io.sentry.android.core.SentryAndroidOptions r8 = (io.sentry.android.core.SentryAndroidOptions) r8     // Catch:{ all -> 0x003f }
            io.sentry.android.core.G r7 = io.sentry.android.core.G.c(r7, r8)     // Catch:{ all -> 0x003f }
            java.lang.Long r8 = r7.f18284h     // Catch:{ all -> 0x003f }
        L_0x00b0:
            if (r8 == 0) goto L_0x00ba
            long r7 = r8.longValue()     // Catch:{ all -> 0x003f }
            java.lang.String r4 = java.lang.Long.toString(r7)     // Catch:{ all -> 0x003f }
        L_0x00ba:
            r25 = r4
            java.lang.String[] r4 = android.os.Build.SUPPORTED_ABIS     // Catch:{ all -> 0x003f }
            java.util.Iterator r7 = r13.iterator()     // Catch:{ all -> 0x003f }
        L_0x00c2:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x003f }
            if (r8 == 0) goto L_0x00f1
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x003f }
            io.sentry.e1 r8 = (io.sentry.C1200e1) r8     // Catch:{ all -> 0x003f }
            java.lang.Long r14 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x003f }
            r36 = r4
            long r3 = r1.f18612m     // Catch:{ all -> 0x003f }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x003f }
            r17 = r9
            long r9 = r2.f8564b     // Catch:{ all -> 0x003f }
            java.lang.Long r4 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x003f }
            long r9 = r1.f18613n     // Catch:{ all -> 0x003f }
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x003f }
            r8.a(r14, r3, r4, r9)     // Catch:{ all -> 0x003f }
            r4 = r36
            r9 = r17
            r3 = 0
            goto L_0x00c2
        L_0x00f1:
            r36 = r4
            io.sentry.d1 r3 = new io.sentry.d1     // Catch:{ all -> 0x003f }
            java.lang.Object r4 = r2.f8566d     // Catch:{ all -> 0x003f }
            java.io.File r4 = (java.io.File) r4     // Catch:{ all -> 0x003f }
            java.util.Date r7 = r1.f18614o     // Catch:{ all -> 0x003f }
            java.lang.String r17 = java.lang.Long.toString(r11)     // Catch:{ all -> 0x003f }
            int r18 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x003f }
            if (r36 == 0) goto L_0x010e
            r8 = r36
            int r9 = r8.length     // Catch:{ all -> 0x003f }
            if (r9 <= 0) goto L_0x010e
            r9 = 0
            r8 = r8[r9]     // Catch:{ all -> 0x003f }
        L_0x010b:
            r19 = r8
            goto L_0x0111
        L_0x010e:
            java.lang.String r8 = ""
            goto L_0x010b
        L_0x0111:
            io.sentry.G r8 = new io.sentry.G     // Catch:{ all -> 0x003f }
            r9 = 3
            r8.<init>(r9)     // Catch:{ all -> 0x003f }
            java.lang.String r21 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x003f }
            java.lang.String r22 = android.os.Build.MODEL     // Catch:{ all -> 0x003f }
            java.lang.String r23 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x003f }
            java.lang.Boolean r24 = r5.b()     // Catch:{ all -> 0x003f }
            java.lang.String r26 = r37.getProguardUuid()     // Catch:{ all -> 0x003f }
            java.lang.String r27 = r37.getRelease()     // Catch:{ all -> 0x003f }
            java.lang.String r28 = r37.getEnvironment()     // Catch:{ all -> 0x003f }
            boolean r0 = r2.f8565c     // Catch:{ all -> 0x003f }
            if (r0 != 0) goto L_0x0139
            if (r35 == 0) goto L_0x0134
            goto L_0x0139
        L_0x0134:
            java.lang.String r0 = "normal"
        L_0x0136:
            r29 = r0
            goto L_0x013c
        L_0x0139:
            java.lang.String r0 = "timeout"
            goto L_0x0136
        L_0x013c:
            java.lang.Object r0 = r2.f8567e     // Catch:{ all -> 0x003f }
            r30 = r0
            java.util.HashMap r30 = (java.util.HashMap) r30     // Catch:{ all -> 0x003f }
            r10 = r3
            r11 = r4
            r12 = r7
            r14 = r32
            r15 = r33
            r16 = r34
            r20 = r8
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ all -> 0x003f }
            r6.close()
            return r3
        L_0x0154:
            io.sentry.S1 r0 = io.sentry.S1.INFO     // Catch:{ all -> 0x003f }
            java.lang.String r3 = "Transaction %s (%s) finished, but was not currently being profiled. Skipping"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x003f }
            r5 = 0
            r2[r5] = r32     // Catch:{ all -> 0x003f }
            r2[r4] = r34     // Catch:{ all -> 0x003f }
            r9.h(r0, r3, r2)     // Catch:{ all -> 0x003f }
            r6.close()
            return r8
        L_0x0166:
            r6.close()     // Catch:{ all -> 0x016a }
            goto L_0x016f
        L_0x016a:
            r0 = move-exception
            r3 = r0
            r2.addSuppressed(r3)
        L_0x016f:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.r.b(java.lang.String, java.lang.String, java.lang.String, boolean, java.util.List, io.sentry.m2):io.sentry.d1");
    }

    public final C1196d1 c(t2 t2Var, List list, m2 m2Var) {
        C1245q a3 = this.f18615p.a();
        try {
            C1196d1 b9 = b(t2Var.f19401e, t2Var.f19397a.toString(), t2Var.f19398b.f19522c.f19542a.toString(), false, list, m2Var);
            a3.close();
            return b9;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void close() {
        C1200e1 e1Var = this.f18610k;
        if (e1Var != null) {
            b(e1Var.f18939c, e1Var.f18937a, e1Var.f18938b, true, (List) null, C1267x1.b().h());
        } else {
            int i6 = this.f18609i;
            if (i6 != 0) {
                this.f18609i = i6 - 1;
            }
        }
        C1175p pVar = this.f18611l;
        if (pVar != null) {
            C1245q a3 = pVar.f18567o.a();
            try {
                Future future = pVar.f18557d;
                if (future != null) {
                    future.cancel(true);
                    pVar.f18557d = null;
                }
                if (pVar.f18566n) {
                    pVar.a((List) null, true);
                }
                a3.close();
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    public final boolean isRunning() {
        if (this.f18609i != 0) {
            return true;
        }
        return false;
    }

    public final void s(C1207g0 g0Var) {
        C1245q a3 = this.f18615p.a();
        try {
            if (this.f18609i > 0 && this.f18610k == null) {
                this.f18610k = new C1200e1(g0Var, Long.valueOf(this.f18612m), Long.valueOf(this.f18613n));
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void start() {
        C1245q a3 = this.f18615p.a();
        try {
            this.f18607g.getClass();
            if (Build.VERSION.SDK_INT < 22) {
                a3.close();
                return;
            }
            a();
            int i6 = this.f18609i + 1;
            this.f18609i = i6;
            ILogger iLogger = this.f18602b;
            if (i6 == 1) {
                C1175p pVar = this.f18611l;
                if (pVar != null) {
                    j c9 = pVar.c();
                    if (c9 != null) {
                        this.f18612m = c9.f15665a;
                        this.f18613n = c9.f15666b;
                        this.f18614o = (Date) c9.f15667c;
                        iLogger.h(S1.DEBUG, "Profiler started.", new Object[0]);
                        a3.close();
                        return;
                    }
                }
            }
            this.f18609i--;
            iLogger.h(S1.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
