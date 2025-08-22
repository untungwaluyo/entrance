package io.sentry.android.core;

import androidx.lifecycle.C0306e;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.DefaultLifecycleObserver;
import io.sentry.C1245q;

public final class a0 implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SystemEventsBreadcrumbsIntegration f18402a;

    public a0(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration) {
        this.f18402a = systemEventsBreadcrumbsIntegration;
    }

    public final /* synthetic */ void onCreate(C0322v vVar) {
        C0306e.a(this, vVar);
    }

    public final /* synthetic */ void onDestroy(C0322v vVar) {
        C0306e.b(this, vVar);
    }

    public final /* synthetic */ void onPause(C0322v vVar) {
        C0306e.c(this, vVar);
    }

    public final /* synthetic */ void onResume(C0322v vVar) {
        C0306e.d(this, vVar);
    }

    public final void onStart(C0322v vVar) {
        SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = this.f18402a;
        if (systemEventsBreadcrumbsIntegration.f18356f != null && systemEventsBreadcrumbsIntegration.f18355e != null) {
            C1245q a3 = systemEventsBreadcrumbsIntegration.f18360k.a();
            try {
                this.f18402a.f18359i = false;
                a3.close();
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration2 = this.f18402a;
                systemEventsBreadcrumbsIntegration2.b(systemEventsBreadcrumbsIntegration2.f18356f, systemEventsBreadcrumbsIntegration2.f18355e, false);
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    public final void onStop(C0322v vVar) {
        this.f18402a.e();
    }
}
