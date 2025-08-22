package io.sentry.android.core;

import io.sentry.C1199e0;
import io.sentry.C1245q;
import io.sentry.E1;
import io.sentry.Q0;
import io.sentry.S0;
import io.sentry.T;
import io.sentry.Y1;
import io.sentry.android.core.internal.util.n;
import io.sentry.android.core.internal.util.o;
import io.sentry.util.a;
import java.util.Date;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import w.C1807a;

public final class X implements T, n {

    /* renamed from: h  reason: collision with root package name */
    public static final long f18377h = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: i  reason: collision with root package name */
    public static final Y1 f18378i = new Y1(new Date(0), 0);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f18379a;

    /* renamed from: b  reason: collision with root package name */
    public final a f18380b = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    public final o f18381c;

    /* renamed from: d  reason: collision with root package name */
    public volatile String f18382d;

    /* renamed from: e  reason: collision with root package name */
    public final TreeSet f18383e = new TreeSet(new S.a(5));

    /* renamed from: f  reason: collision with root package name */
    public final ConcurrentSkipListSet f18384f = new ConcurrentSkipListSet();

    /* renamed from: g  reason: collision with root package name */
    public long f18385g = 16666666;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public X(SentryAndroidOptions sentryAndroidOptions, o oVar) {
        boolean z9;
        this.f18381c = oVar;
        if (!sentryAndroidOptions.isEnablePerformanceV2() || !sentryAndroidOptions.isEnableFramesTracking()) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f18379a = z9;
    }

    public static long g(E1 e12) {
        if (e12 instanceof Y1) {
            return e12.b(f18378i);
        }
        return System.nanoTime() - ((System.currentTimeMillis() * 1000000) - e12.d());
    }

    public final void c(long j, long j5, long j9, long j10, boolean z9, boolean z10, float f9) {
        ConcurrentSkipListSet concurrentSkipListSet = this.f18384f;
        if (concurrentSkipListSet.size() <= 3600) {
            long j11 = (long) (((double) f18377h) / ((double) f9));
            this.f18385g = j11;
            if (z9 || z10) {
                W w7 = r4;
                W w9 = new W(j, j5, j9, j10, z9, z10, j11);
                concurrentSkipListSet.add(w7);
            }
        }
    }

    public final void d() {
        C1245q a3 = this.f18380b.a();
        try {
            if (this.f18382d != null) {
                this.f18381c.a(this.f18382d);
                this.f18382d = null;
            }
            this.f18384f.clear();
            this.f18383e.clear();
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x01ee A[Catch:{ all -> 0x0213 }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0223 A[Catch:{ all -> 0x0227, all -> 0x024e }] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x022a A[Catch:{ all -> 0x0227, all -> 0x024e }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0174  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(io.sentry.C1199e0 r32) {
        /*
            r31 = this;
            r1 = r31
            r0 = r32
            boolean r3 = r1.f18379a
            if (r3 != 0) goto L_0x0009
            return
        L_0x0009:
            boolean r3 = r0 instanceof io.sentry.Q0
            if (r3 == 0) goto L_0x000e
            return
        L_0x000e:
            boolean r3 = r0 instanceof io.sentry.S0
            if (r3 == 0) goto L_0x0013
            return
        L_0x0013:
            io.sentry.util.a r3 = r1.f18380b
            io.sentry.q r4 = r3.a()
            java.util.TreeSet r5 = r1.f18383e
            boolean r6 = r5.contains(r0)     // Catch:{ all -> 0x0263 }
            if (r6 != 0) goto L_0x0025
            r4.close()
            return
        L_0x0025:
            r4.close()
            io.sentry.q r4 = r3.a()
            boolean r6 = r5.remove(r0)     // Catch:{ all -> 0x0254 }
            java.util.concurrent.ConcurrentSkipListSet r7 = r1.f18384f
            if (r6 != 0) goto L_0x003d
        L_0x0034:
            r4.close()
            r29 = r3
            r25 = r7
            goto L_0x0219
        L_0x003d:
            io.sentry.E1 r6 = r32.n()     // Catch:{ all -> 0x0254 }
            if (r6 != 0) goto L_0x0044
            goto L_0x0034
        L_0x0044:
            io.sentry.E1 r8 = r32.u()     // Catch:{ all -> 0x0254 }
            long r8 = g(r8)     // Catch:{ all -> 0x0254 }
            long r10 = g(r6)     // Catch:{ all -> 0x0254 }
            long r12 = r10 - r8
            r14 = 0
            int r6 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r6 > 0) goto L_0x0059
            goto L_0x0034
        L_0x0059:
            long r14 = r1.f18385g     // Catch:{ all -> 0x0254 }
            boolean r6 = r7.isEmpty()     // Catch:{ all -> 0x0254 }
            r16 = 0
            if (r6 != 0) goto L_0x0141
            io.sentry.android.core.W r6 = new io.sentry.android.core.W     // Catch:{ all -> 0x0132 }
            r6.<init>(r8)     // Catch:{ all -> 0x0132 }
            java.util.NavigableSet r6 = r7.tailSet(r6)     // Catch:{ all -> 0x0132 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x0132 }
            r17 = 0
            r19 = 0
            r21 = 0
            r23 = 0
            r24 = 0
        L_0x007a:
            boolean r25 = r6.hasNext()     // Catch:{ all -> 0x0132 }
            if (r25 == 0) goto L_0x0136
            java.lang.Object r25 = r6.next()     // Catch:{ all -> 0x0132 }
            r2 = r25
            io.sentry.android.core.W r2 = (io.sentry.android.core.W) r2     // Catch:{ all -> 0x0132 }
            r26 = r14
            long r14 = r2.f18370a     // Catch:{ all -> 0x0132 }
            int r25 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r25 <= 0) goto L_0x0098
            r29 = r3
            r30 = r4
            r25 = r7
            goto L_0x013e
        L_0x0098:
            r28 = r6
            r25 = r7
            long r6 = r2.f18373d
            r29 = r3
            r30 = r4
            long r3 = r2.f18376g
            long r0 = r2.f18371b
            int r26 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r26 < 0) goto L_0x00cc
            int r26 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r26 > 0) goto L_0x00cc
            long r0 = r2.f18372c     // Catch:{ all -> 0x0121 }
            boolean r14 = r2.f18374e     // Catch:{ all -> 0x0121 }
            boolean r2 = r2.f18375f     // Catch:{ all -> 0x0121 }
            long r17 = r17 + r0
            if (r2 == 0) goto L_0x00bf
            long r21 = r21 + r6
            r0 = 1
            int r24 = r24 + 1
            goto L_0x0123
        L_0x00bf:
            r0 = 1
            if (r14 == 0) goto L_0x0123
            long r19 = r19 + r6
            int r23 = r23 + 1
            goto L_0x0123
        L_0x00c7:
            r1 = r31
        L_0x00c9:
            r2 = r0
            goto L_0x0259
        L_0x00cc:
            int r26 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r26 <= 0) goto L_0x00d4
            int r26 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r26 < 0) goto L_0x00dc
        L_0x00d4:
            int r26 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r26 <= 0) goto L_0x0123
            int r26 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r26 >= 0) goto L_0x0123
        L_0x00dc:
            long r14 = r8 - r14
            r26 = r0
            r0 = 0
            long r14 = java.lang.Math.max(r0, r14)     // Catch:{ all -> 0x0121 }
            long r14 = r14 - r3
            long r14 = java.lang.Math.max(r0, r14)     // Catch:{ all -> 0x0121 }
            long r6 = r6 - r14
            long r0 = java.lang.Math.min(r6, r12)     // Catch:{ all -> 0x0121 }
            long r6 = r2.f18370a     // Catch:{ all -> 0x0121 }
            long r6 = java.lang.Math.max(r8, r6)     // Catch:{ all -> 0x0121 }
            r14 = r26
            long r14 = java.lang.Math.min(r10, r14)     // Catch:{ all -> 0x0121 }
            long r14 = r14 - r6
            int r2 = io.sentry.android.core.internal.util.o.f18536p     // Catch:{ all -> 0x0121 }
            int r2 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r2 <= 0) goto L_0x0105
            r2 = 1
            goto L_0x0106
        L_0x0105:
            r2 = 0
        L_0x0106:
            long r6 = io.sentry.android.core.internal.util.o.f18535o     // Catch:{ all -> 0x0121 }
            int r26 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r26 <= 0) goto L_0x010e
            r6 = 1
            goto L_0x010f
        L_0x010e:
            r6 = 0
        L_0x010f:
            long r17 = r17 + r14
            if (r6 == 0) goto L_0x0119
            long r21 = r21 + r0
            r6 = 1
            int r24 = r24 + 1
            goto L_0x0123
        L_0x0119:
            r6 = 1
            if (r2 == 0) goto L_0x0123
            long r19 = r19 + r0
            int r23 = r23 + 1
            goto L_0x0123
        L_0x0121:
            r0 = move-exception
            goto L_0x00c7
        L_0x0123:
            r1 = r31
            r0 = r32
            r14 = r3
            r7 = r25
            r6 = r28
            r3 = r29
            r4 = r30
            goto L_0x007a
        L_0x0132:
            r0 = move-exception
            r30 = r4
            goto L_0x00c7
        L_0x0136:
            r29 = r3
            r30 = r4
            r25 = r7
            r26 = r14
        L_0x013e:
            r14 = r26
            goto L_0x0151
        L_0x0141:
            r29 = r3
            r30 = r4
            r25 = r7
            r17 = 0
            r19 = 0
            r21 = 0
            r23 = 0
            r24 = 0
        L_0x0151:
            int r0 = r23 + r24
            r1 = r31
            io.sentry.android.core.internal.util.o r2 = r1.f18381c     // Catch:{ all -> 0x0213 }
            android.view.Choreographer r3 = r2.j     // Catch:{ all -> 0x0213 }
            r6 = -1
            if (r3 == 0) goto L_0x016f
            java.lang.reflect.Field r2 = r2.f18546k     // Catch:{ all -> 0x0213 }
            if (r2 == 0) goto L_0x016f
            java.lang.Object r2 = r2.get(r3)     // Catch:{ IllegalAccessException -> 0x016e }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ IllegalAccessException -> 0x016e }
            if (r2 == 0) goto L_0x016f
            long r2 = r2.longValue()     // Catch:{ IllegalAccessException -> 0x016e }
            goto L_0x0170
        L_0x016e:
        L_0x016f:
            r2 = r6
        L_0x0170:
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x01bb
            long r10 = r10 - r2
            r2 = 0
            long r6 = java.lang.Math.max(r2, r10)     // Catch:{ all -> 0x0213 }
            int r2 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r2 <= 0) goto L_0x0181
            r2 = 1
            goto L_0x0182
        L_0x0181:
            r2 = 0
        L_0x0182:
            if (r2 == 0) goto L_0x01a5
            long r2 = io.sentry.android.core.internal.util.o.f18535o     // Catch:{ all -> 0x0213 }
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x018c
            r2 = 1
            goto L_0x018d
        L_0x018c:
            r2 = 0
        L_0x018d:
            long r3 = r6 - r14
            r8 = 0
            long r3 = java.lang.Math.max(r8, r3)     // Catch:{ all -> 0x0213 }
            long r17 = r17 + r6
            if (r2 == 0) goto L_0x019f
            long r21 = r21 + r3
            r2 = 1
            int r24 = r24 + 1
            goto L_0x01a6
        L_0x019f:
            r2 = 1
            long r19 = r19 + r3
            int r23 = r23 + 1
            goto L_0x01a6
        L_0x01a5:
            r2 = 0
        L_0x01a6:
            int r0 = r0 + r2
            long r12 = r12 - r17
            r2 = 0
            int r4 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x01b9
            double r2 = (double) r12     // Catch:{ all -> 0x0213 }
            double r6 = (double) r14     // Catch:{ all -> 0x0213 }
            double r2 = r2 / r6
            double r2 = java.lang.Math.ceil(r2)     // Catch:{ all -> 0x0213 }
            int r2 = (int) r2     // Catch:{ all -> 0x0213 }
            r16 = r2
        L_0x01b9:
            int r0 = r0 + r16
        L_0x01bb:
            long r2 = r19 + r21
            double r2 = (double) r2     // Catch:{ all -> 0x0213 }
            r6 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r2 = r2 / r6
            java.lang.String r4 = "frames.total"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0213 }
            r7 = r32
            r7.r(r6, r4)     // Catch:{ all -> 0x0213 }
            java.lang.String r4 = "frames.slow"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r23)     // Catch:{ all -> 0x0213 }
            r7.r(r6, r4)     // Catch:{ all -> 0x0213 }
            java.lang.String r4 = "frames.frozen"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r24)     // Catch:{ all -> 0x0213 }
            r7.r(r6, r4)     // Catch:{ all -> 0x0213 }
            java.lang.String r4 = "frames.delay"
            java.lang.Double r6 = java.lang.Double.valueOf(r2)     // Catch:{ all -> 0x0213 }
            r7.r(r6, r4)     // Catch:{ all -> 0x0213 }
            boolean r4 = r7 instanceof io.sentry.C1207g0     // Catch:{ all -> 0x0213 }
            if (r4 == 0) goto L_0x0216
            java.lang.String r4 = "frames_total"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0213 }
            r7.o(r4, r0)     // Catch:{ all -> 0x0213 }
            java.lang.String r0 = "frames_slow"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r23)     // Catch:{ all -> 0x0213 }
            r7.o(r0, r4)     // Catch:{ all -> 0x0213 }
            java.lang.String r0 = "frames_frozen"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r24)     // Catch:{ all -> 0x0213 }
            r7.o(r0, r4)     // Catch:{ all -> 0x0213 }
            java.lang.String r0 = "frames_delay"
            java.lang.Double r2 = java.lang.Double.valueOf(r2)     // Catch:{ all -> 0x0213 }
            r7.o(r0, r2)     // Catch:{ all -> 0x0213 }
            goto L_0x0216
        L_0x0213:
            r0 = move-exception
            goto L_0x00c9
        L_0x0216:
            r30.close()
        L_0x0219:
            io.sentry.q r2 = r29.a()
            boolean r0 = r5.isEmpty()     // Catch:{ all -> 0x0227 }
            if (r0 == 0) goto L_0x022a
            r31.d()     // Catch:{ all -> 0x0227 }
            goto L_0x0246
        L_0x0227:
            r0 = move-exception
            r3 = r0
            goto L_0x024a
        L_0x022a:
            java.lang.Object r0 = r5.first()     // Catch:{ all -> 0x0227 }
            io.sentry.e0 r0 = (io.sentry.C1199e0) r0     // Catch:{ all -> 0x0227 }
            io.sentry.android.core.W r3 = new io.sentry.android.core.W     // Catch:{ all -> 0x0227 }
            io.sentry.E1 r0 = r0.u()     // Catch:{ all -> 0x0227 }
            long r4 = g(r0)     // Catch:{ all -> 0x0227 }
            r3.<init>(r4)     // Catch:{ all -> 0x0227 }
            r0 = r25
            java.util.NavigableSet r0 = r0.headSet(r3)     // Catch:{ all -> 0x0227 }
            r0.clear()     // Catch:{ all -> 0x0227 }
        L_0x0246:
            r2.close()
            return
        L_0x024a:
            r2.close()     // Catch:{ all -> 0x024e }
            goto L_0x0253
        L_0x024e:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)
        L_0x0253:
            throw r3
        L_0x0254:
            r0 = move-exception
            r30 = r4
            goto L_0x00c9
        L_0x0259:
            r30.close()     // Catch:{ all -> 0x025d }
            goto L_0x0262
        L_0x025d:
            r0 = move-exception
            r3 = r0
            r2.addSuppressed(r3)
        L_0x0262:
            throw r2
        L_0x0263:
            r0 = move-exception
            r2 = r0
            r4.close()     // Catch:{ all -> 0x0269 }
            goto L_0x026e
        L_0x0269:
            r0 = move-exception
            r3 = r0
            r2.addSuppressed(r3)
        L_0x026e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.X.e(io.sentry.e0):void");
    }

    public final void f(C1199e0 e0Var) {
        String str;
        if (this.f18379a && !(e0Var instanceof Q0) && !(e0Var instanceof S0)) {
            C1245q a3 = this.f18380b.a();
            try {
                this.f18383e.add(e0Var);
                if (this.f18382d == null) {
                    o oVar = this.f18381c;
                    if (!oVar.f18543g) {
                        str = null;
                    } else {
                        String m4 = C1807a.m();
                        oVar.f18542f.put(m4, this);
                        oVar.c();
                        str = m4;
                    }
                    this.f18382d = str;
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
}
