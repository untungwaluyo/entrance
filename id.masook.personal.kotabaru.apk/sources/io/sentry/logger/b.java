package io.sentry.logger;

import g6.C1006w;
import io.sentry.C1;
import io.sentry.C1219j1;
import io.sentry.C1245q;
import io.sentry.S1;
import io.sentry.android.core.Z;
import io.sentry.android.replay.capture.c;
import io.sentry.m2;
import io.sentry.transport.p;
import io.sentry.util.a;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public final class b implements a {

    /* renamed from: f  reason: collision with root package name */
    public static final a f19023f = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final m2 f19024a;

    /* renamed from: b  reason: collision with root package name */
    public final C1 f19025b;

    /* renamed from: c  reason: collision with root package name */
    public final ConcurrentLinkedQueue f19026c;

    /* renamed from: d  reason: collision with root package name */
    public final C1219j1 f19027d;

    /* renamed from: e  reason: collision with root package name */
    public final C1006w f19028e = new C1006w(6, false);

    public b(m2 m2Var, C1 c12) {
        this.f19024a = m2Var;
        this.f19025b = c12;
        this.f19026c = new ConcurrentLinkedQueue();
        this.f19027d = new C1219j1(4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0013  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 100
            r2.<init>(r3)
        L_0x0009:
            java.util.concurrent.ConcurrentLinkedQueue r4 = r8.f19026c
            java.lang.Object r5 = r4.poll()
            io.sentry.U1 r5 = (io.sentry.U1) r5
            if (r5 == 0) goto L_0x0016
            r2.add(r5)
        L_0x0016:
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0022
            int r4 = r2.size()
            if (r4 < r3) goto L_0x0009
        L_0x0022:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x0063
            io.sentry.V1 r3 = new io.sentry.V1
            r3.<init>(r2, r1)
            io.sentry.C1 r4 = r8.f19025b
            r4.getClass()
            io.sentry.j1 r3 = r4.j(r3)     // Catch:{ IOException -> 0x003b }
            r5 = 0
            r4.q(r3, r5)     // Catch:{ IOException -> 0x003b }
            goto L_0x004d
        L_0x003b:
            r3 = move-exception
            java.lang.Object r4 = r4.f18017b
            io.sentry.m2 r4 = (io.sentry.m2) r4
            io.sentry.ILogger r4 = r4.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.WARNING
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r7 = "Capturing log failed."
            r4.m(r5, r3, r7, r6)
        L_0x004d:
            int r3 = r2.size()
            if (r1 >= r3) goto L_0x0063
            g6.w r3 = r8.f19028e
            r3.getClass()
            int r4 = io.sentry.transport.p.f19451a
            java.lang.Object r3 = r3.f16763a
            io.sentry.transport.p r3 = (io.sentry.transport.p) r3
            r3.releaseShared(r0)
            int r1 = r1 + r0
            goto L_0x004d
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.logger.b.a():void");
    }

    public final void b(boolean z9) {
        int i6;
        C1245q a3 = f19023f.a();
        if (z9) {
            i6 = 0;
        } else {
            i6 = 5000;
        }
        try {
            this.f19027d.p(new c(this, 2), (long) i6);
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void f(boolean z9) {
        C1219j1 j1Var = this.f19027d;
        if (z9) {
            b(true);
            j1Var.submit(new Z(this, 6));
            return;
        }
        j1Var.i(this.f19024a.getShutdownTimeoutMillis());
        while (!this.f19026c.isEmpty()) {
            a();
        }
    }

    public final void k(long j) {
        b(true);
        try {
            C1006w wVar = this.f19028e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            wVar.getClass();
            ((p) wVar.f16763a).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e9) {
            this.f19024a.getLogger().q(S1.ERROR, "Failed to flush log events", e9);
            Thread.currentThread().interrupt();
        }
    }
}
