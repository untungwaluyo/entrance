package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import io.sentry.C1211h0;
import io.sentry.C1245q;
import io.sentry.ILogger;
import io.sentry.J0;
import io.sentry.N;
import io.sentry.android.core.C;
import io.sentry.android.core.C1167h;
import io.sentry.android.core.D;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.h;
import io.sentry.android.core.r;
import io.sentry.util.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public final class f extends a {

    /* renamed from: o  reason: collision with root package name */
    public static long f18577o = SystemClock.uptimeMillis();

    /* renamed from: p  reason: collision with root package name */
    public static volatile f f18578p;

    /* renamed from: q  reason: collision with root package name */
    public static final a f18579q = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public e f18580a = e.UNKNOWN;

    /* renamed from: b  reason: collision with root package name */
    public boolean f18581b = ((Boolean) C.f18259a.a()).booleanValue();

    /* renamed from: c  reason: collision with root package name */
    public final g f18582c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final g f18583d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public final g f18584e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f18585f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f18586g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public r f18587h = null;

    /* renamed from: i  reason: collision with root package name */
    public C1167h f18588i = null;
    public D8.a j = null;

    /* renamed from: k  reason: collision with root package name */
    public boolean f18589k = false;

    /* renamed from: l  reason: collision with root package name */
    public boolean f18590l = true;

    /* renamed from: m  reason: collision with root package name */
    public final AtomicInteger f18591m = new AtomicInteger();

    /* renamed from: n  reason: collision with root package name */
    public final AtomicBoolean f18592n = new AtomicBoolean(false);

    public static f d() {
        if (f18578p == null) {
            C1245q a3 = f18579q.a();
            try {
                if (f18578p == null) {
                    f18578p = new f();
                }
                a3.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return f18578p;
        throw th;
    }

    public final N a() {
        return this.f18588i;
    }

    public final C1211h0 b() {
        return this.f18587h;
    }

    /* JADX WARNING: type inference failed for: r8v1, types: [io.sentry.android.core.performance.g, java.lang.Object] */
    public final g c(SentryAndroidOptions sentryAndroidOptions) {
        if (this.f18580a != e.UNKNOWN && this.f18581b) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                g gVar = this.f18582c;
                if (gVar.b() && gVar.a() <= TimeUnit.MINUTES.toMillis(1)) {
                    return gVar;
                }
            }
            g gVar2 = this.f18583d;
            if (gVar2.b() && gVar2.a() <= TimeUnit.MINUTES.toMillis(1)) {
                return gVar2;
            }
        }
        return new Object();
    }

    public final synchronized void e() {
        if (!this.f18592n.getAndSet(true)) {
            f d9 = d();
            g gVar = d9.f18583d;
            gVar.getClass();
            gVar.f18596d = SystemClock.uptimeMillis();
            g gVar2 = d9.f18582c;
            gVar2.getClass();
            gVar2.f18596d = SystemClock.uptimeMillis();
        }
    }

    public final void f(Application application) {
        if (!this.f18589k) {
            boolean z9 = true;
            this.f18589k = true;
            if (!this.f18581b && !((Boolean) C.f18259a.a()).booleanValue()) {
                z9 = false;
            }
            this.f18581b = z9;
            application.registerActivityLifecycleCallbacks(f18578p);
            new Handler(Looper.getMainLooper()).post(new d(this, 2));
        }
    }

    public final void g() {
        this.f18588i = null;
    }

    public final void h() {
        this.f18587h = null;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        e eVar;
        D.f18265b.d(activity);
        if (this.f18591m.incrementAndGet() == 1 && !this.f18592n.get()) {
            long uptimeMillis = SystemClock.uptimeMillis();
            g gVar = this.f18582c;
            long j5 = uptimeMillis - gVar.f18595c;
            if (!this.f18581b || j5 > TimeUnit.MINUTES.toMillis(1)) {
                this.f18580a = e.WARM;
                this.f18590l = true;
                gVar.f18593a = null;
                gVar.f18595c = 0;
                gVar.f18596d = 0;
                gVar.f18594b = 0;
                gVar.f18595c = SystemClock.uptimeMillis();
                gVar.f18594b = System.currentTimeMillis();
                gVar.c(uptimeMillis);
                f18577o = uptimeMillis;
                this.f18585f.clear();
                g gVar2 = this.f18584e;
                gVar2.f18593a = null;
                gVar2.f18595c = 0;
                gVar2.f18596d = 0;
                gVar2.f18594b = 0;
            } else {
                if (bundle == null) {
                    eVar = e.COLD;
                } else {
                    eVar = e.WARM;
                }
                this.f18580a = eVar;
            }
        }
        this.f18581b = true;
    }

    public final void onActivityDestroyed(Activity activity) {
        D d9 = D.f18265b;
        WeakReference weakReference = (WeakReference) d9.f18266a;
        if (weakReference == null || weakReference.get() == activity) {
            d9.f18266a = null;
        }
        if (this.f18591m.decrementAndGet() == 0 && !activity.isChangingConfigurations()) {
            this.f18581b = false;
            this.f18590l = true;
            this.f18592n.set(false);
        }
    }

    public final void onActivityPaused(Activity activity) {
        D d9 = D.f18265b;
        WeakReference weakReference = (WeakReference) d9.f18266a;
        if (weakReference == null || weakReference.get() == activity) {
            d9.f18266a = null;
        }
    }

    public final void onActivityResumed(Activity activity) {
        D.f18265b.d(activity);
    }

    public final void onActivityStarted(Activity activity) {
        D.f18265b.d(activity);
        if (!this.f18592n.get()) {
            if (activity.getWindow() != null) {
                h.a(activity, new d(this, 0), new D((ILogger) J0.f18096a));
            } else {
                new Handler(Looper.getMainLooper()).post(new d(this, 1));
            }
        }
    }

    public final void onActivityStopped(Activity activity) {
        D d9 = D.f18265b;
        WeakReference weakReference = (WeakReference) d9.f18266a;
        if (weakReference == null || weakReference.get() == activity) {
            d9.f18266a = null;
        }
    }
}
