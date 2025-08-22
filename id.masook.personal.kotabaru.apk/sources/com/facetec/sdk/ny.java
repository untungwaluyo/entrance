package com.facetec.sdk;

import com.facetec.sdk.oj;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class ny {

    /* renamed from: h  reason: collision with root package name */
    private static /* synthetic */ boolean f12099h = true;

    /* renamed from: a  reason: collision with root package name */
    private Runnable f12100a;

    /* renamed from: b  reason: collision with root package name */
    final Deque<oj.b> f12101b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    public int f12102c = 64;

    /* renamed from: d  reason: collision with root package name */
    private int f12103d = 5;

    /* renamed from: e  reason: collision with root package name */
    private ExecutorService f12104e;

    /* renamed from: f  reason: collision with root package name */
    private final Deque<oj> f12105f = new ArrayDeque();

    /* renamed from: i  reason: collision with root package name */
    private final Deque<oj.b> f12106i = new ArrayDeque();

    private synchronized ExecutorService b() {
        try {
            if (this.f12104e == null) {
                this.f12104e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), or.b("OkHttp Dispatcher", false));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f12104e;
    }

    public final void c(oj.b bVar) {
        c(this.f12106i, bVar);
    }

    public final boolean e() {
        int i6;
        boolean z9;
        if (f12099h || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    Iterator<oj.b> it = this.f12101b.iterator();
                    while (true) {
                        i6 = 0;
                        if (!it.hasNext()) {
                            break;
                        }
                        oj.b next = it.next();
                        if (this.f12106i.size() >= this.f12102c) {
                            break;
                        }
                        for (oj.b next2 : this.f12106i) {
                            if (!oj.this.f12263f && next2.a().equals(next.a())) {
                                i6++;
                            }
                        }
                        if (i6 < this.f12103d) {
                            it.remove();
                            arrayList.add(next);
                            this.f12106i.add(next);
                        }
                    }
                    if (c() > 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } finally {
                }
            }
            int size = arrayList.size();
            while (i6 < size) {
                oj.b bVar = (oj.b) arrayList.get(i6);
                ExecutorService b9 = b();
                if (oj.b.f12266c || !Thread.holdsLock(oj.this.f12258a.l())) {
                    try {
                        b9.execute(bVar);
                    } catch (RejectedExecutionException e9) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e9);
                        nz unused = oj.this.f12260c;
                        bVar.f12268e.b((IOException) interruptedIOException);
                        oj.this.f12258a.l().c(bVar);
                    } catch (Throwable th) {
                        oj.this.f12258a.l().c(bVar);
                        throw th;
                    }
                    i6++;
                } else {
                    throw new AssertionError();
                }
            }
            return z9;
        }
        throw new AssertionError();
    }

    private <T> void c(Deque<T> deque, T t2) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t2)) {
                runnable = this.f12100a;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!e() && runnable != null) {
            runnable.run();
        }
    }

    private synchronized int c() {
        return this.f12106i.size() + this.f12105f.size();
    }
}
