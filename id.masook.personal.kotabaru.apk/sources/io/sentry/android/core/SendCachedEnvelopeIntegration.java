package io.sentry.android.core;

import W6.c;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.C1255t1;
import io.sentry.C1258u1;
import io.sentry.K;
import io.sentry.L;
import io.sentry.M;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.util.a;
import io.sentry.util.d;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

final class SendCachedEnvelopeIntegration implements C1227m0, L, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final C1258u1 f18338a;

    /* renamed from: b  reason: collision with root package name */
    public final d f18339b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f18340c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    public M f18341d;

    /* renamed from: e  reason: collision with root package name */
    public C1255t1 f18342e;

    /* renamed from: f  reason: collision with root package name */
    public SentryAndroidOptions f18343f;

    /* renamed from: g  reason: collision with root package name */
    public c f18344g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f18345h = new AtomicBoolean(false);

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f18346i = new AtomicBoolean(false);
    public final a j = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public SendCachedEnvelopeIntegration(C1258u1 u1Var, d dVar) {
        this.f18338a = u1Var;
        this.f18339b = dVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:7|8|9|11|12) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0045 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(io.sentry.C1255t1 r7, io.sentry.android.core.SentryAndroidOptions r8) {
        /*
            r6 = this;
            io.sentry.util.a r0 = r6.j     // Catch:{ RejectedExecutionException -> 0x006e, all -> 0x006c }
            io.sentry.q r0 = r0.a()     // Catch:{ RejectedExecutionException -> 0x006e, all -> 0x006c }
            io.sentry.a0 r1 = r8.getExecutorService()     // Catch:{ all -> 0x0043 }
            io.sentry.android.core.S r2 = new io.sentry.android.core.S     // Catch:{ all -> 0x0043 }
            r3 = 0
            r2.<init>(r6, r8, r7, r3)     // Catch:{ all -> 0x0043 }
            java.util.concurrent.Future r7 = r1.submit(r2)     // Catch:{ all -> 0x0043 }
            io.sentry.util.d r1 = r6.f18339b     // Catch:{ all -> 0x0043 }
            java.lang.Object r1 = r1.a()     // Catch:{ all -> 0x0043 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0043 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0043 }
            r2 = 0
            if (r1 == 0) goto L_0x0052
            java.util.concurrent.atomic.AtomicBoolean r1 = r6.f18340c     // Catch:{ all -> 0x0043 }
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)     // Catch:{ all -> 0x0043 }
            if (r1 == 0) goto L_0x0052
            io.sentry.ILogger r1 = r8.getLogger()     // Catch:{ all -> 0x0043 }
            io.sentry.S1 r3 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0043 }
            java.lang.String r4 = "Startup Crash marker exists, blocking flush."
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x0043 }
            r1.h(r3, r4, r5)     // Catch:{ all -> 0x0043 }
            long r3 = r8.getStartupCrashFlushTimeoutMillis()     // Catch:{ TimeoutException -> 0x0045 }
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x0045 }
            r7.get(r3, r1)     // Catch:{ TimeoutException -> 0x0045 }
            goto L_0x0052
        L_0x0043:
            r7 = move-exception
            goto L_0x0063
        L_0x0045:
            io.sentry.ILogger r7 = r8.getLogger()     // Catch:{ all -> 0x0043 }
            io.sentry.S1 r1 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = "Synchronous send timed out, continuing in the background."
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x0043 }
            r7.h(r1, r3, r4)     // Catch:{ all -> 0x0043 }
        L_0x0052:
            io.sentry.ILogger r7 = r8.getLogger()     // Catch:{ all -> 0x0043 }
            io.sentry.S1 r1 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = "SendCachedEnvelopeIntegration installed."
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x0043 }
            r7.h(r1, r3, r2)     // Catch:{ all -> 0x0043 }
            r0.close()     // Catch:{ RejectedExecutionException -> 0x006e, all -> 0x006c }
            goto L_0x0087
        L_0x0063:
            r0.close()     // Catch:{ all -> 0x0067 }
            goto L_0x006b
        L_0x0067:
            r0 = move-exception
            r7.addSuppressed(r0)     // Catch:{ RejectedExecutionException -> 0x006e, all -> 0x006c }
        L_0x006b:
            throw r7     // Catch:{ RejectedExecutionException -> 0x006e, all -> 0x006c }
        L_0x006c:
            r7 = move-exception
            goto L_0x0070
        L_0x006e:
            r7 = move-exception
            goto L_0x007c
        L_0x0070:
            io.sentry.ILogger r8 = r8.getLogger()
            io.sentry.S1 r0 = io.sentry.S1.ERROR
            java.lang.String r1 = "Failed to call the executor. Cached events will not be sent"
            r8.q(r0, r1, r7)
            goto L_0x0087
        L_0x007c:
            io.sentry.ILogger r8 = r8.getLogger()
            io.sentry.S1 r0 = io.sentry.S1.ERROR
            java.lang.String r1 = "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?"
            r8.q(r0, r1, r7)
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.SendCachedEnvelopeIntegration.a(io.sentry.t1, io.sentry.android.core.SentryAndroidOptions):void");
    }

    public final void c(K k2) {
        SentryAndroidOptions sentryAndroidOptions;
        C1255t1 t1Var = this.f18342e;
        if (t1Var != null && (sentryAndroidOptions = this.f18343f) != null) {
            a(t1Var, sentryAndroidOptions);
        }
    }

    public final void close() {
        this.f18346i.set(true);
        M m4 = this.f18341d;
        if (m4 != null) {
            m4.d(this);
        }
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        C1255t1 t1Var = C1255t1.f19396a;
        this.f18342e = t1Var;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18343f = sentryAndroidOptions;
        if (!this.f18338a.h(m2Var.getCacheDirPath(), m2Var.getLogger())) {
            m2Var.getLogger().h(S1.ERROR, "No cache dir path is defined in options.", new Object[0]);
            return;
        }
        C0540e2.d("SendCachedEnvelope");
        a(t1Var, this.f18343f);
    }
}
