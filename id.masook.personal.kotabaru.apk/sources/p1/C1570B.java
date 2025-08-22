package p1;

import B1.c;
import E0.d;
import android.os.Handler;
import android.os.Looper;
import io.sentry.android.core.Z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* renamed from: p1.B  reason: case insensitive filesystem */
public final class C1570B {

    /* renamed from: e  reason: collision with root package name */
    public static final Executor f21965e;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f21966a = new LinkedHashSet(1);

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f21967b = new LinkedHashSet(1);

    /* renamed from: c  reason: collision with root package name */
    public final Handler f21968c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    public volatile z f21969d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f21965e = new d(0);
        } else {
            f21965e = Executors.newCachedThreadPool(new B1.d());
        }
    }

    public C1570B(h hVar) {
        f(new z(hVar));
    }

    public final synchronized void a(x xVar) {
        Throwable th;
        try {
            z zVar = this.f21969d;
            if (!(zVar == null || (th = zVar.f22135b) == null)) {
                xVar.onResult(th);
            }
            this.f21967b.add(xVar);
        } catch (Throwable th2) {
            while (true) {
                throw th2;
            }
        }
    }

    public final synchronized void b(x xVar) {
        h hVar;
        try {
            z zVar = this.f21969d;
            if (!(zVar == null || (hVar = zVar.f22134a) == null)) {
                xVar.onResult(hVar);
            }
            this.f21966a.add(xVar);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void c(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f21967b);
        if (arrayList.isEmpty()) {
            c.c("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((x) it.next()).onResult(th);
        }
    }

    public final void d() {
        z zVar = this.f21969d;
        if (zVar != null) {
            h hVar = zVar.f22134a;
            if (hVar != null) {
                synchronized (this) {
                    Iterator it = new ArrayList(this.f21966a).iterator();
                    while (it.hasNext()) {
                        ((x) it.next()).onResult(hVar);
                    }
                }
                return;
            }
            c(zVar.f22135b);
        }
    }

    public final synchronized void e(C1578g gVar) {
        this.f21967b.remove(gVar);
    }

    public final void f(z zVar) {
        if (this.f21969d == null) {
            this.f21969d = zVar;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                d();
                return;
            }
            this.f21968c.post(new Z(this, 16));
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [p1.A, java.util.concurrent.FutureTask, java.lang.Runnable] */
    public C1570B(Callable callable, boolean z9) {
        if (z9) {
            try {
                f((z) callable.call());
            } catch (Throwable th) {
                f(new z(th));
            }
        } else {
            Executor executor = f21965e;
            ? futureTask = new FutureTask(callable);
            futureTask.f21964a = this;
            executor.execute(futureTask);
        }
    }
}
