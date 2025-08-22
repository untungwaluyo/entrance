package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.jvm.internal.k;

/* renamed from: androidx.lifecycle.h  reason: case insensitive filesystem */
public abstract class C0309h implements Application.ActivityLifecycleCallbacks {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
    }

    public void onActivityResumed(Activity activity) {
        k.f(activity, "activity");
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
        k.f(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        k.f(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        k.f(activity, "activity");
    }
}
