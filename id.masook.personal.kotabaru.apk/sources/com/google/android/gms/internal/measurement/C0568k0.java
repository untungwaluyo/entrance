package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.k0  reason: case insensitive filesystem */
public final class C0568k0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0573l0 f13569a;

    public C0568k0(C0573l0 l0Var) {
        Objects.requireNonNull(l0Var);
        this.f13569a = l0Var;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f13569a.a(new C0523b0(this, bundle, activity));
    }

    public final void onActivityDestroyed(Activity activity) {
        this.f13569a.a(new C0563j0(this, activity, 4));
    }

    public final void onActivityPaused(Activity activity) {
        this.f13569a.a(new C0563j0(this, activity, 2));
    }

    public final void onActivityResumed(Activity activity) {
        this.f13569a.a(new C0563j0(this, activity, 1));
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        G g5 = new G();
        this.f13569a.a(new C0523b0(this, activity, g5));
        Bundle e9 = g5.e(50);
        if (e9 != null) {
            bundle.putAll(e9);
        }
    }

    public final void onActivityStarted(Activity activity) {
        this.f13569a.a(new C0563j0(this, activity, 0));
    }

    public final void onActivityStopped(Activity activity) {
        this.f13569a.a(new C0563j0(this, activity, 3));
    }
}
