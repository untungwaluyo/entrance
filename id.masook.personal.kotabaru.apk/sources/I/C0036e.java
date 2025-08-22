package I;

import U3.a;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: I.e  reason: case insensitive filesystem */
public final class C0036e implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public Object f2083a;

    /* renamed from: b  reason: collision with root package name */
    public Activity f2084b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2085c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2086d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2087e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2088f = false;

    public C0036e(Activity activity) {
        this.f2084b = activity;
        this.f2085c = activity.hashCode();
    }

    public final void onActivityDestroyed(Activity activity) {
        if (this.f2084b == activity) {
            this.f2084b = null;
            this.f2087e = true;
        }
    }

    public final void onActivityPaused(Activity activity) {
        if (this.f2087e && !this.f2088f && !this.f2086d) {
            Object obj = this.f2083a;
            try {
                Object obj2 = C0037f.f2091c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f2085c) {
                    C0037f.f2095g.postAtFrontOfQueue(new a(C0037f.f2090b.get(activity), obj2, 12));
                    this.f2088f = true;
                    this.f2083a = null;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void onActivityStarted(Activity activity) {
        if (this.f2084b == activity) {
            this.f2086d = true;
        }
    }

    public final void onActivityResumed(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
