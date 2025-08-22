package io.sentry.android.core;

import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.internal.util.d;
import io.sentry.m2;
import java.io.Closeable;
import k4.u0;

public final class AppLifecycleIntegration implements C1227m0, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public volatile M f18252a;

    /* renamed from: b  reason: collision with root package name */
    public SentryAndroidOptions f18253b;

    /* renamed from: c  reason: collision with root package name */
    public final D f18254c = new D();

    public final void b() {
        SentryAndroidOptions sentryAndroidOptions = this.f18253b;
        if (sentryAndroidOptions != null) {
            this.f18252a = new M(sentryAndroidOptions.getSessionTrackingIntervalMillis(), this.f18253b.isEnableAutoSessionTracking(), this.f18253b.isEnableAppLifecycleBreadcrumbs());
            try {
                ProcessLifecycleOwner.f7580i.f7586f.a(this.f18252a);
                this.f18253b.getLogger().h(S1.DEBUG, "AppLifecycleIntegration installed.", new Object[0]);
                C0540e2.d("AppLifecycle");
            } catch (Throwable th) {
                this.f18252a = null;
                this.f18253b.getLogger().q(S1.ERROR, "AppLifecycleIntegration failed to get Lifecycle and could not be installed.", th);
            }
        }
    }

    public final void close() {
        if (this.f18252a != null) {
            if (d.f18506a.c()) {
                e();
            } else {
                this.f18254c.c(new A(this, 1));
            }
        }
    }

    public final void e() {
        M m4 = this.f18252a;
        if (m4 != null) {
            ProcessLifecycleOwner.f7580i.f7586f.f(m4);
            SentryAndroidOptions sentryAndroidOptions = this.f18253b;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().h(S1.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
            }
        }
        this.f18252a = null;
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18253b = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        S1 s12 = S1.DEBUG;
        logger.h(s12, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f18253b.isEnableAutoSessionTracking()));
        this.f18253b.getLogger().h(s12, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f18253b.isEnableAppLifecycleBreadcrumbs()));
        if (this.f18253b.isEnableAutoSessionTracking() || this.f18253b.isEnableAppLifecycleBreadcrumbs()) {
            try {
                ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f7580i;
                if (d.f18506a.c()) {
                    b();
                } else {
                    this.f18254c.c(new A(this, 0));
                }
            } catch (ClassNotFoundException unused) {
                m2Var.getLogger().h(S1.WARNING, "androidx.lifecycle is not available, AppLifecycleIntegration won't be installed", new Object[0]);
            } catch (IllegalStateException e9) {
                m2Var.getLogger().q(S1.ERROR, "AppLifecycleIntegration could not be installed", e9);
            }
        }
    }
}
