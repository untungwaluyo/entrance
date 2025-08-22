package H2;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: H2.d  reason: case insensitive filesystem */
public final class C0031d implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e  reason: collision with root package name */
    public static final C0031d f1896e = new C0031d();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f1897a = new AtomicBoolean();

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f1898b = new AtomicBoolean();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1899c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f1900d = false;

    public static void b(Application application) {
        C0031d dVar = f1896e;
        synchronized (dVar) {
            try {
                if (!dVar.f1900d) {
                    application.registerActivityLifecycleCallbacks(dVar);
                    application.registerComponentCallbacks(dVar);
                    dVar.f1900d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(C0030c cVar) {
        synchronized (f1896e) {
            this.f1899c.add(cVar);
        }
    }

    public final void c(boolean z9) {
        synchronized (f1896e) {
            try {
                Iterator it = this.f1899c.iterator();
                while (it.hasNext()) {
                    ((C0030c) it.next()).a(z9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f1898b;
        boolean compareAndSet = this.f1897a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f1898b;
        boolean compareAndSet = this.f1897a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    public final void onTrimMemory(int i6) {
        if (i6 == 20 && this.f1897a.compareAndSet(false, true)) {
            this.f1898b.set(true);
            c(true);
        }
    }

    public final void onLowMemory() {
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
