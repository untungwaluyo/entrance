package com.microsoft.clarity.g;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.microsoft.clarity.k.C0767f;
import com.microsoft.clarity.k.n;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.q.l;
import kotlin.jvm.internal.k;

public final class D implements ComponentCallbacks2, b {

    /* renamed from: a  reason: collision with root package name */
    public int f14740a;

    public D(C0767f fVar) {
        k.f(fVar, "lifecycleObserver");
        l.d("Register callback.");
        ((n) fVar).f15115b.add(this);
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
    }

    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
    }

    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
        activity.unregisterComponentCallbacks(this);
    }

    public final void onActivityResumed(Activity activity) {
        k.f(activity, "activity");
        this.f14740a = 0;
        activity.registerComponentCallbacks(this);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        k.f(configuration, "newConfig");
    }

    public final void onLowMemory() {
        this.f14740a = 3;
    }

    public final void onTrimMemory(int i6) {
        if (i6 == 5) {
            this.f14740a = 2;
        } else if (i6 == 10 || i6 == 15) {
            this.f14740a = 3;
        }
    }
}
