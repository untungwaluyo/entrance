package com.microsoft.clarity.k;

import V7.a;
import V7.l;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.q.g;
import io.sentry.android.replay.capture.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;

public final class n implements C0767f, Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final Application f15114a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f15115b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f15116c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public WeakReference f15117d;

    /* renamed from: e  reason: collision with root package name */
    public WeakReference f15118e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f15119f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f15120g;

    public n(Application application, ClarityConfig clarityConfig) {
        k.f(application, "application");
        k.f(clarityConfig, "config");
        this.f15114a = application;
        if (!this.f15119f) {
            application.registerActivityLifecycleCallbacks(this);
            this.f15119f = true;
        }
    }

    public static final void a(n nVar, Activity activity) {
        k.f(nVar, "this$0");
        k.f(activity, "$lastResumedActivity");
        nVar.onActivityResumed(activity);
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        k.f(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        k.f(activity, "activity");
        g.a((a) new C0769h(this, activity), (l) new C0770i(this), (p) null, 26);
    }

    public final void onActivityPaused(Activity activity) {
        k.f(activity, "activity");
        g.a((a) new C0771j(this, activity), (l) new C0772k(this), (p) null, 26);
    }

    public final void onActivityResumed(Activity activity) {
        k.f(activity, "activity");
        g.a((a) new C0773l(this, activity), (l) new m(this), (p) null, 26);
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

    public final void a() {
        this.f15120g = false;
        this.f15119f = false;
        this.f15114a.unregisterActivityLifecycleCallbacks(this);
    }

    public final void a(DynamicConfig dynamicConfig) {
        Activity activity;
        k.f(dynamicConfig, "dynamicConfig");
        if (!this.f15119f) {
            this.f15114a.registerActivityLifecycleCallbacks(this);
            this.f15119f = true;
        }
        this.f15120g = true;
        WeakReference weakReference = this.f15117d;
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null && this.f15116c.get(Integer.valueOf(activity.hashCode())) == C0768g.ON_RESUME) {
            new Handler(Looper.getMainLooper()).post(new f(this, activity, 15));
        }
    }
}
