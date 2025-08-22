package io.sentry.android.core;

import I4.C0093g;
import io.sentry.C1207g0;
import io.sentry.C1237p1;
import io.sentry.V;

/* renamed from: io.sentry.android.core.e  reason: case insensitive filesystem */
public final /* synthetic */ class C1164e implements C1237p1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18423a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f18424b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1207g0 f18425c;

    public /* synthetic */ C1164e(ActivityLifecycleIntegration activityLifecycleIntegration, C1207g0 g0Var, int i6) {
        this.f18423a = i6;
        this.f18424b = activityLifecycleIntegration;
        this.f18425c = g0Var;
    }

    public final void c(V v9) {
        switch (this.f18423a) {
            case 0:
                this.f18424b.getClass();
                v9.p(new C0093g((Object) this.f18425c, (Object) v9, 9));
                return;
            default:
                ActivityLifecycleIntegration activityLifecycleIntegration = this.f18424b;
                activityLifecycleIntegration.getClass();
                v9.p(new C1165f(activityLifecycleIntegration, v9, this.f18425c));
                return;
        }
    }
}
