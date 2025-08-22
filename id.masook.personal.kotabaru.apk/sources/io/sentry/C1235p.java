package io.sentry;

import B5.d;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.X;
import io.sentry.protocol.t;
import io.sentry.util.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

/* renamed from: io.sentry.p  reason: case insensitive filesystem */
public final class C1235p implements C1220k {

    /* renamed from: a  reason: collision with root package name */
    public final a f19066a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public volatile Timer f19067b = null;

    /* renamed from: c  reason: collision with root package name */
    public final ConcurrentHashMap f19068c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f19069d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f19070e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f19071f;

    /* renamed from: g  reason: collision with root package name */
    public final SentryAndroidOptions f19072g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f19073h;

    /* renamed from: i  reason: collision with root package name */
    public long f19074i;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public C1235p(SentryAndroidOptions sentryAndroidOptions) {
        boolean z9 = false;
        this.f19073h = new AtomicBoolean(false);
        this.f19074i = 0;
        u0.y(sentryAndroidOptions, "The options object is required.");
        this.f19072g = sentryAndroidOptions;
        this.f19069d = new ArrayList();
        this.f19070e = new ArrayList();
        for (S next : sentryAndroidOptions.getPerformanceCollectors()) {
            if (next instanceof U) {
                this.f19069d.add((U) next);
            }
            if (next instanceof T) {
                this.f19070e.add((T) next);
            }
        }
        if (this.f19069d.isEmpty() && this.f19070e.isEmpty()) {
            z9 = true;
        }
        this.f19071f = z9;
    }

    public final void a(w2 w2Var) {
        Iterator it = this.f19070e.iterator();
        while (it.hasNext()) {
            ((X) ((T) it.next())).f(w2Var);
        }
    }

    public final void b(t2 t2Var) {
        boolean z9 = this.f19071f;
        SentryAndroidOptions sentryAndroidOptions = this.f19072g;
        if (z9) {
            sentryAndroidOptions.getLogger().h(S1.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator it = this.f19070e.iterator();
        while (it.hasNext()) {
            ((X) ((T) it.next())).f(t2Var);
        }
        ConcurrentHashMap concurrentHashMap = this.f19068c;
        t tVar = t2Var.f19397a;
        if (!concurrentHashMap.containsKey(tVar.toString())) {
            concurrentHashMap.put(tVar.toString(), new ArrayList());
            try {
                sentryAndroidOptions.getExecutorService().p(new d((Object) this, (Object) t2Var, 20), 30000);
            } catch (RejectedExecutionException e9) {
                sentryAndroidOptions.getLogger().q(S1.ERROR, "Failed to call the executor. Performance collector will not be automatically finished. Did you call Sentry.close()?", e9);
            }
        }
        c(tVar.toString());
    }

    public final void c(String str) {
        if (this.f19071f) {
            this.f19072g.getLogger().h(S1.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        if (!this.f19068c.containsKey(str)) {
            this.f19068c.put(str, new ArrayList());
        }
        if (!this.f19073h.getAndSet(true)) {
            C1245q a3 = this.f19066a.a();
            try {
                if (this.f19067b == null) {
                    this.f19067b = new Timer(true);
                }
                this.f19067b.schedule(new C1232o(this, 0), 0);
                this.f19067b.scheduleAtFixedRate(new C1232o(this, 1), 100, 100);
                a3.close();
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    public final void close() {
        this.f19072g.getLogger().h(S1.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f19068c.clear();
        Iterator it = this.f19070e.iterator();
        while (it.hasNext()) {
            ((X) ((T) it.next())).d();
        }
        if (this.f19073h.getAndSet(false)) {
            C1245q a3 = this.f19066a.a();
            try {
                if (this.f19067b != null) {
                    this.f19067b.cancel();
                    this.f19067b = null;
                }
                a3.close();
                return;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    public final void d(w2 w2Var) {
        Iterator it = this.f19070e.iterator();
        while (it.hasNext()) {
            ((X) ((T) it.next())).e(w2Var);
        }
    }

    public final List e(C1207g0 g0Var) {
        this.f19072g.getLogger().h(S1.DEBUG, "stop collecting performance info for transactions %s (%s)", g0Var.getName(), g0Var.k().f19542a.toString());
        Iterator it = this.f19070e.iterator();
        while (it.hasNext()) {
            ((X) ((T) it.next())).e(g0Var);
        }
        return f(g0Var.g().toString());
    }

    public final List f(String str) {
        ConcurrentHashMap concurrentHashMap = this.f19068c;
        List list = (List) concurrentHashMap.remove(str);
        if (concurrentHashMap.isEmpty()) {
            close();
        }
        return list;
    }
}
