package io.sentry.android.core;

import io.sentry.C1198e;
import io.sentry.S1;

/* renamed from: io.sentry.android.core.z  reason: case insensitive filesystem */
public final /* synthetic */ class C1184z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppComponentsBreadcrumbsIntegration f18630a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f18631b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f18632c;

    public /* synthetic */ C1184z(AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long j, int i6) {
        this.f18630a = appComponentsBreadcrumbsIntegration;
        this.f18631b = j;
        this.f18632c = i6;
    }

    public final void run() {
        AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = this.f18630a;
        if (appComponentsBreadcrumbsIntegration.f18249b != null) {
            C1198e eVar = new C1198e(this.f18631b);
            eVar.f18932e = "system";
            eVar.f18934g = "device.event";
            eVar.f18931d = "Low memory";
            eVar.b("LOW_MEMORY", "action");
            eVar.b(Integer.valueOf(this.f18632c), "level");
            eVar.f18936i = S1.WARNING;
            appComponentsBreadcrumbsIntegration.f18249b.c(eVar, AppComponentsBreadcrumbsIntegration.f18247e);
        }
    }
}
