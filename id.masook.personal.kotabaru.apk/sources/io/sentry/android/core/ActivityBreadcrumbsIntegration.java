package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1198e;
import io.sentry.C1227m0;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.F;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.util.a;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class ActivityBreadcrumbsIntegration implements C1227m0, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final Application f18215a;

    /* renamed from: b  reason: collision with root package name */
    public C1255t1 f18216b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f18217c;

    /* renamed from: d  reason: collision with root package name */
    public final a f18218d = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public ActivityBreadcrumbsIntegration(Application application) {
        this.f18215a = application;
    }

    public final void a(Activity activity, String str) {
        if (this.f18216b != null) {
            C1198e eVar = new C1198e();
            eVar.f18932e = "navigation";
            eVar.b(str, "state");
            eVar.b(activity.getClass().getSimpleName(), "screen");
            eVar.f18934g = "ui.lifecycle";
            eVar.f18936i = S1.INFO;
            F f9 = new F();
            f9.c(activity, "android:activity");
            this.f18216b.c(eVar, f9);
        }
    }

    public final void close() {
        if (this.f18217c) {
            this.f18215a.unregisterActivityLifecycleCallbacks(this);
            C1255t1 t1Var = this.f18216b;
            if (t1Var != null) {
                t1Var.h().getLogger().h(S1.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        C1255t1 t1Var = C1255t1.f19396a;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18216b = t1Var;
        this.f18217c = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = m2Var.getLogger();
        S1 s12 = S1.DEBUG;
        logger.h(s12, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f18217c));
        if (this.f18217c) {
            this.f18215a.registerActivityLifecycleCallbacks(this);
            m2Var.getLogger().h(s12, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            C0540e2.d("ActivityBreadcrumbs");
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "created");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityDestroyed(Activity activity) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "destroyed");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityPaused(Activity activity) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "paused");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityResumed(Activity activity) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "resumed");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "saveInstanceState");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityStarted(Activity activity) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "started");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void onActivityStopped(Activity activity) {
        C1245q a3 = this.f18218d.a();
        try {
            a(activity, "stopped");
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
