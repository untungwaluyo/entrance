package io.sentry.android.core;

import io.sentry.C1207g0;
import io.sentry.C1228m1;
import io.sentry.S1;
import io.sentry.V;

/* renamed from: io.sentry.android.core.f  reason: case insensitive filesystem */
public final /* synthetic */ class C1165f implements C1228m1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f18426a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18427b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f18428c;

    public /* synthetic */ C1165f(ActivityLifecycleIntegration activityLifecycleIntegration, Object obj, Object obj2) {
        this.f18426a = activityLifecycleIntegration;
        this.f18427b = obj;
        this.f18428c = obj2;
    }

    public void d(C1207g0 g0Var) {
        C1207g0 g0Var2 = (C1207g0) this.f18428c;
        ActivityLifecycleIntegration activityLifecycleIntegration = this.f18426a;
        if (g0Var == null) {
            activityLifecycleIntegration.getClass();
            ((V) this.f18427b).s(g0Var2);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f18222d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", g0Var2.getName());
        }
    }
}
