package Z1;

import A1.c;
import J1.v;
import a2.C0261c;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import d2.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.j;

public final class e implements Future, C0261c {

    /* renamed from: a  reason: collision with root package name */
    public Object f6601a;

    /* renamed from: b  reason: collision with root package name */
    public c f6602b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6603c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6604d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6605e;

    /* renamed from: f  reason: collision with root package name */
    public v f6606f;

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r1 == null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        r1.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0020, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cancel(boolean r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isDone()     // Catch:{ all -> 0x000a }
            if (r0 == 0) goto L_0x000c
            monitor-exit(r2)     // Catch:{ all -> 0x000a }
            r3 = 0
            return r3
        L_0x000a:
            r3 = move-exception
            goto L_0x0021
        L_0x000c:
            r0 = 1
            r2.f6603c = r0     // Catch:{ all -> 0x000a }
            r2.notifyAll()     // Catch:{ all -> 0x000a }
            r1 = 0
            if (r3 == 0) goto L_0x001a
            Z1.c r3 = r2.f6602b     // Catch:{ all -> 0x000a }
            r2.f6602b = r1     // Catch:{ all -> 0x000a }
            r1 = r3
        L_0x001a:
            monitor-exit(r2)     // Catch:{ all -> 0x000a }
            if (r1 == 0) goto L_0x0020
            r1.clear()
        L_0x0020:
            return r0
        L_0x0021:
            monitor-exit(r2)     // Catch:{ all -> 0x000a }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.e.cancel(boolean):boolean");
    }

    public final synchronized Object e(Long l5) {
        boolean z9;
        if (!isDone()) {
            char[] cArr = m.f15672a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                throw new IllegalArgumentException("You must call this method on a background thread");
            }
        }
        if (this.f6603c) {
            throw new CancellationException();
        } else if (this.f6605e) {
            throw new ExecutionException(this.f6606f);
        } else if (this.f6604d) {
            return this.f6601a;
        } else {
            if (l5 == null) {
                wait(0);
            } else if (l5.longValue() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long longValue = l5.longValue() + currentTimeMillis;
                while (!isDone() && currentTimeMillis < longValue) {
                    wait(longValue - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            } else if (this.f6605e) {
                throw new ExecutionException(this.f6606f);
            } else if (this.f6603c) {
                throw new CancellationException();
            } else if (this.f6604d) {
                return this.f6601a;
            } else {
                throw new TimeoutException();
            }
        }
    }

    public final synchronized c f() {
        return this.f6602b;
    }

    public final synchronized void g(Drawable drawable) {
    }

    public final Object get() {
        try {
            return e((Long) null);
        } catch (TimeoutException e9) {
            throw new AssertionError(e9);
        }
    }

    public final void h(g gVar) {
        gVar.m(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final synchronized void i(c cVar) {
        this.f6602b = cVar;
    }

    public final synchronized boolean isCancelled() {
        return this.f6603c;
    }

    public final synchronized boolean isDone() {
        boolean z9;
        if (this.f6603c || this.f6604d || this.f6605e) {
            z9 = true;
        } else {
            z9 = false;
        }
        return z9;
    }

    public final synchronized void m(Object obj) {
    }

    public final synchronized void n(v vVar) {
        this.f6605e = true;
        this.f6606f = vVar;
        notifyAll();
    }

    public final synchronized void o(Object obj) {
        this.f6604d = true;
        this.f6601a = obj;
        notifyAll();
    }

    public final String toString() {
        c cVar;
        String str;
        String n5 = c.n(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                cVar = null;
                if (this.f6603c) {
                    str = "CANCELLED";
                } else if (this.f6605e) {
                    str = "FAILURE";
                } else if (this.f6604d) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    cVar = this.f6602b;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (cVar == null) {
            return j.g(n5, str, "]");
        }
        return n5 + str + ", request=[" + cVar + "]]";
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return e(Long.valueOf(timeUnit.toMillis(j)));
    }

    public final void a() {
    }

    public final void c() {
    }

    public final void d() {
    }

    public final void j(g gVar) {
    }

    public final void k(Drawable drawable) {
    }

    public final void l(Drawable drawable) {
    }
}
