package io.sentry.android.core;

import I4.C0093g;
import android.content.Context;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.C1245q;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.util.a;
import io.sentry.util.d;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

public final class AnrIntegration implements C1227m0, Closeable {

    /* renamed from: e  reason: collision with root package name */
    public static C1160a f18237e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f18238f = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final Context f18239a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f18240b = false;

    /* renamed from: c  reason: collision with root package name */
    public final a f18241c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public m2 f18242d;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public AnrIntegration(Context context) {
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18239a = applicationContext != null ? applicationContext : context;
    }

    public final void a(SentryAndroidOptions sentryAndroidOptions) {
        C1245q a3 = f18238f.a();
        try {
            if (f18237e == null) {
                ILogger logger = sentryAndroidOptions.getLogger();
                S1 s12 = S1.DEBUG;
                logger.h(s12, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                C1160a aVar = new C1160a(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new C0093g((Object) this, (Object) sentryAndroidOptions, 10), sentryAndroidOptions.getLogger(), this.f18239a);
                f18237e = aVar;
                aVar.start();
                sentryAndroidOptions.getLogger().h(s12, "AnrIntegration installed.", new Object[0]);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void close() {
        C1245q a3 = this.f18241c.a();
        try {
            this.f18240b = true;
            a3.close();
            C1245q a7 = f18238f.a();
            try {
                C1160a aVar = f18237e;
                if (aVar != null) {
                    aVar.interrupt();
                    f18237e = null;
                    m2 m2Var = this.f18242d;
                    if (m2Var != null) {
                        m2Var.getLogger().h(S1.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
                a7.close();
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
            throw th;
            throw th;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public final void o(m2 m2Var) {
        this.f18242d = m2Var;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        sentryAndroidOptions.getLogger().h(S1.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            C0540e2.d("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new B5.d((Object) this, (Object) sentryAndroidOptions, 23));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().q(S1.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }
}
