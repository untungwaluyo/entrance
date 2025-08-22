package io.sentry.android.core;

import io.sentry.C1199e0;

/* renamed from: io.sentry.android.core.d  reason: case insensitive filesystem */
public final /* synthetic */ class C1163d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18419a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f18420b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1199e0 f18421c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1199e0 f18422d;

    public /* synthetic */ C1163d(ActivityLifecycleIntegration activityLifecycleIntegration, C1199e0 e0Var, C1199e0 e0Var2, int i6) {
        this.f18419a = i6;
        this.f18420b = activityLifecycleIntegration;
        this.f18421c = e0Var;
        this.f18422d = e0Var2;
    }

    public final void run() {
        switch (this.f18419a) {
            case 0:
                this.f18420b.n(this.f18421c, this.f18422d);
                return;
            case 1:
                this.f18420b.n(this.f18421c, this.f18422d);
                return;
            default:
                this.f18420b.getClass();
                ActivityLifecycleIntegration.c(this.f18421c, this.f18422d);
                return;
        }
    }
}
