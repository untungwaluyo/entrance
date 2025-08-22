package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.Window;
import io.sentry.S1;
import io.sentry.android.core.C;
import io.sentry.android.core.C1176q;
import io.sentry.android.core.D;
import io.sentry.util.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import k4.u0;

public final class o implements Application.ActivityLifecycleCallbacks {

    /* renamed from: n  reason: collision with root package name */
    public static final long f18534n = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: o  reason: collision with root package name */
    public static final long f18535o = TimeUnit.MILLISECONDS.toNanos(700);

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ int f18536p = 0;

    /* renamed from: a  reason: collision with root package name */
    public final D f18537a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArraySet f18538b = new CopyOnWriteArraySet();

    /* renamed from: c  reason: collision with root package name */
    public final C1176q f18539c;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f18540d;

    /* renamed from: e  reason: collision with root package name */
    public WeakReference f18541e;

    /* renamed from: f  reason: collision with root package name */
    public final ConcurrentHashMap f18542f = new ConcurrentHashMap();

    /* renamed from: g  reason: collision with root package name */
    public final boolean f18543g = false;

    /* renamed from: h  reason: collision with root package name */
    public final b f18544h;

    /* renamed from: i  reason: collision with root package name */
    public final l f18545i;
    public Choreographer j;

    /* renamed from: k  reason: collision with root package name */
    public final Field f18546k;

    /* renamed from: l  reason: collision with root package name */
    public long f18547l = 0;

    /* renamed from: m  reason: collision with root package name */
    public long f18548m = 0;

    /* JADX WARNING: type inference failed for: r0v0, types: [io.sentry.android.core.internal.util.b, java.lang.Object] */
    public o(Context context, C1176q qVar, D d9) {
        ? obj = new Object();
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        u0.y(qVar, "Logger is required");
        this.f18539c = qVar;
        u0.y(d9, "BuildInfoProvider is required");
        this.f18537a = d9;
        this.f18544h = obj;
        if ((context instanceof Application) && Build.VERSION.SDK_INT >= 24) {
            this.f18543g = true;
            HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
            handlerThread.setUncaughtExceptionHandler(new m(qVar));
            handlerThread.start();
            this.f18540d = new Handler(handlerThread.getLooper());
            ((Application) context).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new B5.d((Object) this, (Object) qVar, 25));
            try {
                Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                this.f18546k = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e9) {
                qVar.q(S1.ERROR, "Unable to get the frame timestamp from the choreographer: ", e9);
            }
            this.f18545i = new l(this, d9);
        }
    }

    public final void a(String str) {
        Window window;
        if (this.f18543g) {
            ConcurrentHashMap concurrentHashMap = this.f18542f;
            if (str != null) {
                concurrentHashMap.remove(str);
            }
            WeakReference weakReference = this.f18541e;
            if (weakReference != null) {
                window = (Window) weakReference.get();
            } else {
                window = null;
            }
            if (window != null && concurrentHashMap.isEmpty()) {
                b(window);
            }
        }
    }

    public final void b(Window window) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f18538b;
        if (copyOnWriteArraySet.contains(window)) {
            this.f18537a.getClass();
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    b bVar = this.f18544h;
                    l lVar = this.f18545i;
                    bVar.getClass();
                    window.removeOnFrameMetricsAvailableListener(lVar);
                } catch (Exception e9) {
                    this.f18539c.q(S1.ERROR, "Failed to remove frameMetricsAvailableListener", e9);
                }
            }
            copyOnWriteArraySet.remove(window);
        }
    }

    public final void c() {
        Window window;
        Handler handler;
        WeakReference weakReference = this.f18541e;
        if (weakReference != null) {
            window = (Window) weakReference.get();
        } else {
            window = null;
        }
        if (window != null && this.f18543g) {
            CopyOnWriteArraySet copyOnWriteArraySet = this.f18538b;
            if (!copyOnWriteArraySet.contains(window) && !this.f18542f.isEmpty()) {
                this.f18537a.getClass();
                if (Build.VERSION.SDK_INT >= 24 && (handler = this.f18540d) != null) {
                    copyOnWriteArraySet.add(window);
                    l lVar = this.f18545i;
                    this.f18544h.getClass();
                    window.addOnFrameMetricsAvailableListener(lVar, handler);
                }
            }
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityResumed(Activity activity) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
        Window window = activity.getWindow();
        WeakReference weakReference = this.f18541e;
        if (weakReference == null || weakReference.get() != window) {
            this.f18541e = new WeakReference(window);
            c();
        }
    }

    public final void onActivityStopped(Activity activity) {
        b(activity.getWindow());
        WeakReference weakReference = this.f18541e;
        if (weakReference != null && weakReference.get() == activity.getWindow()) {
            this.f18541e = null;
        }
    }
}
