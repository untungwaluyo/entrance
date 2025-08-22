package io.sentry.android.core;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.internal.measurement.C0540e2;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.util.d;
import k4.u0;

public final /* synthetic */ class Y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SystemEventsBreadcrumbsIntegration f18386a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1255t1 f18387b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f18388c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f18389d;

    public /* synthetic */ Y(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, C1255t1 t1Var, SentryAndroidOptions sentryAndroidOptions, boolean z9) {
        this.f18386a = systemEventsBreadcrumbsIntegration;
        this.f18387b = t1Var;
        this.f18388c = sentryAndroidOptions;
        this.f18389d = z9;
    }

    public final void run() {
        SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = this.f18386a;
        C1255t1 t1Var = this.f18387b;
        SentryAndroidOptions sentryAndroidOptions = this.f18388c;
        boolean z9 = this.f18389d;
        C1245q a3 = systemEventsBreadcrumbsIntegration.f18360k.a();
        try {
            if (!systemEventsBreadcrumbsIntegration.f18358h && !systemEventsBreadcrumbsIntegration.f18359i) {
                if (systemEventsBreadcrumbsIntegration.f18352b == null) {
                    systemEventsBreadcrumbsIntegration.f18352b = new c0(t1Var, sentryAndroidOptions);
                    if (systemEventsBreadcrumbsIntegration.j == null) {
                        systemEventsBreadcrumbsIntegration.j = new IntentFilter();
                        for (String addAction : systemEventsBreadcrumbsIntegration.f18357g) {
                            systemEventsBreadcrumbsIntegration.j.addAction(addAction);
                        }
                    }
                    try {
                        Context context = systemEventsBreadcrumbsIntegration.f18351a;
                        c0 c0Var = systemEventsBreadcrumbsIntegration.f18352b;
                        IntentFilter intentFilter = systemEventsBreadcrumbsIntegration.j;
                        d dVar = C.f18259a;
                        u0.y(sentryAndroidOptions.getLogger(), "The ILogger object is required.");
                        if (Build.VERSION.SDK_INT >= 33) {
                            Intent unused = context.registerReceiver(c0Var, intentFilter, 4);
                        } else {
                            context.registerReceiver(c0Var, intentFilter);
                        }
                        if (z9) {
                            sentryAndroidOptions.getLogger().h(S1.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
                            C0540e2.d("SystemEventsBreadcrumbs");
                        }
                    } catch (Throwable th) {
                        sentryAndroidOptions.setEnableSystemEventBreadcrumbs(false);
                        sentryAndroidOptions.getLogger().q(S1.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th);
                    }
                }
            }
            a3.close();
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }
}
