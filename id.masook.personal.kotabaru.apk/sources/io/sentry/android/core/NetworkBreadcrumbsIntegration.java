package io.sentry.android.core;

import A3.u;
import android.content.Context;
import android.os.Build;
import b3.C0367k1;
import io.sentry.C1227m0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.util.a;
import io.sentry.util.d;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class NetworkBreadcrumbsIntegration implements C1227m0, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Context f18309a;

    /* renamed from: b  reason: collision with root package name */
    public final D f18310b;

    /* renamed from: c  reason: collision with root package name */
    public final ILogger f18311c;

    /* renamed from: d  reason: collision with root package name */
    public final a f18312d = new ReentrantLock();

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f18313e;

    /* renamed from: f  reason: collision with root package name */
    public m2 f18314f;

    /* renamed from: g  reason: collision with root package name */
    public volatile P f18315g;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public NetworkBreadcrumbsIntegration(Context context, ILogger iLogger, D d9) {
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18309a = applicationContext != null ? applicationContext : context;
        this.f18310b = d9;
        u0.y(iLogger, "ILogger is required");
        this.f18311c = iLogger;
    }

    public final void close() {
        this.f18313e = true;
        try {
            m2 m2Var = this.f18314f;
            u0.y(m2Var, "Options is required");
            m2Var.getExecutorService().submit(new u((Object) this, 29));
        } catch (Throwable th) {
            this.f18311c.q(S1.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
        }
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        S1 s12 = S1.DEBUG;
        Object[] objArr = {Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs())};
        ILogger iLogger = this.f18311c;
        iLogger.h(s12, "NetworkBreadcrumbsIntegration enabled: %s", objArr);
        this.f18314f = m2Var;
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            this.f18310b.getClass();
            if (Build.VERSION.SDK_INT < 24) {
                iLogger.h(s12, "NetworkCallbacks need Android N+.", new Object[0]);
                return;
            }
            try {
                m2Var.getExecutorService().submit(new C0367k1((Object) this, (Object) m2Var, 14));
            } catch (Throwable th) {
                iLogger.q(S1.ERROR, "Error submitting NetworkBreadcrumbsIntegration task.", th);
            }
        }
    }
}
