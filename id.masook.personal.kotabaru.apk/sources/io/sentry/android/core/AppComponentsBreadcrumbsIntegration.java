package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1227m0;
import io.sentry.C1255t1;
import io.sentry.F;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.android.core.internal.util.f;
import io.sentry.m2;
import io.sentry.util.d;
import java.io.Closeable;
import k4.u0;

public final class AppComponentsBreadcrumbsIntegration implements C1227m0, Closeable, ComponentCallbacks2 {

    /* renamed from: e  reason: collision with root package name */
    public static final F f18247e = new F();

    /* renamed from: a  reason: collision with root package name */
    public final Context f18248a;

    /* renamed from: b  reason: collision with root package name */
    public C1255t1 f18249b;

    /* renamed from: c  reason: collision with root package name */
    public SentryAndroidOptions f18250c;

    /* renamed from: d  reason: collision with root package name */
    public final f f18251d = new f(0, 60000);

    public AppComponentsBreadcrumbsIntegration(Context context) {
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18248a = applicationContext != null ? applicationContext : context;
    }

    public final void a(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f18250c;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f18250c.getLogger().m(S1.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    public final void close() {
        try {
            this.f18248a.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f18250c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().m(S1.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f18250c;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().h(S1.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        this.f18249b = C1255t1.f19396a;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18250c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        S1 s12 = S1.DEBUG;
        logger.h(s12, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f18250c.isEnableAppComponentBreadcrumbs()));
        if (this.f18250c.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f18248a.registerComponentCallbacks(this);
                m2Var.getLogger().h(s12, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                C0540e2.d("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f18250c.setEnableAppComponentBreadcrumbs(false);
                m2Var.getLogger().m(S1.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        a(new C1183y(this, System.currentTimeMillis(), configuration));
    }

    public final void onLowMemory() {
    }

    public final void onTrimMemory(int i6) {
        if (i6 >= 40 && !this.f18251d.a()) {
            a(new C1184z(this, System.currentTimeMillis(), i6));
        }
    }
}
