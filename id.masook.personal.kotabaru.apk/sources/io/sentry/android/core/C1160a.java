package io.sentry.android.core;

import A3.u;
import I4.C0093g;
import X0.l;
import android.content.Context;
import io.sentry.ILogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.android.core.a  reason: case insensitive filesystem */
public final class C1160a extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f18392a;

    /* renamed from: b  reason: collision with root package name */
    public final C0093g f18393b;

    /* renamed from: c  reason: collision with root package name */
    public final D f18394c;

    /* renamed from: d  reason: collision with root package name */
    public final l f18395d;

    /* renamed from: e  reason: collision with root package name */
    public final long f18396e;

    /* renamed from: f  reason: collision with root package name */
    public final long f18397f;

    /* renamed from: g  reason: collision with root package name */
    public final ILogger f18398g;

    /* renamed from: h  reason: collision with root package name */
    public volatile long f18399h = 0;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f18400i = new AtomicBoolean(false);
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final u f18401k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1160a(long j5, boolean z9, C0093g gVar, ILogger iLogger, Context context) {
        super("|ANR-WatchDog|");
        l lVar = new l(13);
        D d9 = new D();
        this.f18395d = lVar;
        this.f18397f = j5;
        this.f18396e = 500;
        this.f18392a = z9;
        this.f18393b = gVar;
        this.f18398g = iLogger;
        this.f18394c = d9;
        this.j = context;
        this.f18401k = new u(this, lVar);
        if (j5 < 1000) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", new Object[]{1000L}));
        }
    }

    /* JADX WARNING: type inference failed for: r2v23, types: [java.lang.Object, io.sentry.protocol.k] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0007 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            A3.u r2 = r9.f18401k
            r2.run()
        L_0x0007:
            boolean r2 = r9.isInterrupted()
            if (r2 != 0) goto L_0x0150
            io.sentry.android.core.D r2 = r9.f18394c
            A3.u r3 = r9.f18401k
            r2.c(r3)
            long r2 = r9.f18396e     // Catch:{ InterruptedException -> 0x0125 }
            java.lang.Thread.sleep(r2)     // Catch:{ InterruptedException -> 0x0125 }
            X0.l r2 = r9.f18395d
            r2.getClass()
            long r2 = android.os.SystemClock.uptimeMillis()
            long r4 = r9.f18399h
            long r2 = r2 - r4
            long r4 = r9.f18397f
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0007
            boolean r2 = r9.f18392a
            if (r2 != 0) goto L_0x004c
            boolean r2 = android.os.Debug.isDebuggerConnected()
            if (r2 != 0) goto L_0x003b
            boolean r2 = android.os.Debug.waitingForDebugger()
            if (r2 == 0) goto L_0x004c
        L_0x003b:
            io.sentry.ILogger r2 = r9.f18398g
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            java.lang.String r4 = "An ANR was detected but ignored because the debugger is connected."
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r2.h(r3, r4, r5)
            java.util.concurrent.atomic.AtomicBoolean r2 = r9.f18400i
            r2.set(r0)
            goto L_0x0007
        L_0x004c:
            android.content.Context r2 = r9.j
            java.lang.String r3 = "activity"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2
            if (r2 == 0) goto L_0x007f
            java.util.List r2 = r2.getProcessesInErrorState()     // Catch:{ all -> 0x005d }
            goto L_0x0068
        L_0x005d:
            r2 = move-exception
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r4 = "Error getting ActivityManager#getProcessesInErrorState."
            io.sentry.ILogger r5 = r9.f18398g
            r5.q(r3, r4, r2)
            r2 = 0
        L_0x0068:
            if (r2 == 0) goto L_0x0007
            java.util.Iterator r2 = r2.iterator()
        L_0x006e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0007
            java.lang.Object r3 = r2.next()
            android.app.ActivityManager$ProcessErrorStateInfo r3 = (android.app.ActivityManager.ProcessErrorStateInfo) r3
            int r3 = r3.condition
            r4 = 2
            if (r3 != r4) goto L_0x006e
        L_0x007f:
            java.util.concurrent.atomic.AtomicBoolean r2 = r9.f18400i
            boolean r2 = r2.compareAndSet(r1, r0)
            if (r2 == 0) goto L_0x0007
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Application Not Responding for at least "
            r2.<init>(r3)
            long r3 = r9.f18397f
            java.lang.String r5 = " ms."
            java.lang.String r2 = android.support.v4.media.session.h.p(r2, r3, r5)
            io.sentry.android.core.ApplicationNotResponding r3 = new io.sentry.android.core.ApplicationNotResponding
            io.sentry.android.core.D r4 = r9.f18394c
            java.lang.Object r4 = r4.f18266a
            android.os.Handler r4 = (android.os.Handler) r4
            android.os.Looper r4 = r4.getLooper()
            java.lang.Thread r4 = r4.getThread()
            r3.<init>(r2, r4)
            I4.g r2 = r9.f18393b
            r2.getClass()
            io.sentry.android.core.a r4 = io.sentry.android.core.AnrIntegration.f18237e
            java.lang.Object r4 = r2.f2640b
            io.sentry.android.core.AnrIntegration r4 = (io.sentry.android.core.AnrIntegration) r4
            r4.getClass()
            java.lang.Object r2 = r2.f2641c
            io.sentry.android.core.SentryAndroidOptions r2 = (io.sentry.android.core.SentryAndroidOptions) r2
            io.sentry.ILogger r4 = r2.getLogger()
            io.sentry.S1 r6 = io.sentry.S1.INFO
            java.lang.String r7 = r3.getMessage()
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r1] = r7
            java.lang.String r7 = "ANR triggered with message: %s"
            r4.h(r6, r7, r8)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            io.sentry.android.core.B r6 = io.sentry.android.core.B.f18256c
            java.lang.Boolean r6 = r6.f18258b
            boolean r4 = r4.equals(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "ANR for at least "
            r6.<init>(r7)
            long r7 = r2.getAnrTimeoutIntervalMillis()
            r6.append(r7)
            r6.append(r5)
            java.lang.String r2 = r6.toString()
            if (r4 == 0) goto L_0x00f5
            java.lang.String r5 = "Background "
            java.lang.String r2 = A1.c.j(r5, r2)
        L_0x00f5:
            io.sentry.android.core.ApplicationNotResponding r5 = new io.sentry.android.core.ApplicationNotResponding
            java.lang.Thread r3 = r3.f18255a
            r5.<init>(r2, r3)
            io.sentry.protocol.k r2 = new io.sentry.protocol.k
            r2.<init>()
            java.lang.String r3 = "ANR"
            r2.f19194a = r3
            io.sentry.exception.a r3 = new io.sentry.exception.a
            java.lang.Thread r6 = r5.f18255a
            r3.<init>(r2, r5, r6, r0)
            io.sentry.M1 r2 = new io.sentry.M1
            r2.<init>(r3)
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r2.f18124u = r3
            io.sentry.android.core.t r3 = new io.sentry.android.core.t
            r3.<init>(r4)
            io.sentry.F r3 = com.google.android.gms.internal.measurement.A1.e(r3)
            io.sentry.t1 r4 = io.sentry.C1255t1.f19396a
            r4.P(r2, r3)
            goto L_0x0007
        L_0x0125:
            r2 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch:{ SecurityException -> 0x013f }
            r3.interrupt()     // Catch:{ SecurityException -> 0x013f }
            io.sentry.ILogger r3 = r9.f18398g
            io.sentry.S1 r4 = io.sentry.S1.WARNING
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r2
            java.lang.String r1 = "Interrupted: %s"
            r3.h(r4, r1, r0)
            return
        L_0x013f:
            io.sentry.ILogger r3 = r9.f18398g
            io.sentry.S1 r4 = io.sentry.S1.WARNING
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r2
            java.lang.String r1 = "Failed to interrupt due to SecurityException: %s"
            r3.h(r4, r1, r0)
        L_0x0150:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C1160a.run():void");
    }
}
