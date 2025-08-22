package M4;

import H7.r;
import I4.w;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.jvm.internal.k;

public final class g0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f4060a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static boolean f4061b;

    /* renamed from: c  reason: collision with root package name */
    public static w f4062c;

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
    }

    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
        w wVar = f4062c;
        if (wVar != null) {
            wVar.w(2);
        }
    }

    public final void onActivityResumed(Activity activity) {
        r rVar;
        k.f(activity, "activity");
        w wVar = f4062c;
        if (wVar != null) {
            wVar.w(1);
            rVar = r.f2055a;
        } else {
            rVar = null;
        }
        if (rVar == null) {
            f4061b = true;
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
        k.f(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        k.f(activity, "activity");
    }

    public final void onActivityStopped(Activity activity) {
        k.f(activity, "activity");
    }
}
