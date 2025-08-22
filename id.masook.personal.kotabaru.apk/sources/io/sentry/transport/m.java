package io.sentry.transport;

import g6.C1006w;
import io.sentry.E1;
import io.sentry.F1;
import io.sentry.H;
import io.sentry.ILogger;
import io.sentry.S1;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class m extends ThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    public final int f19439a;

    /* renamed from: b  reason: collision with root package name */
    public E1 f19440b = null;

    /* renamed from: c  reason: collision with root package name */
    public final ILogger f19441c;

    /* renamed from: d  reason: collision with root package name */
    public final F1 f19442d;

    /* renamed from: e  reason: collision with root package name */
    public final C1006w f19443e = new C1006w(6, false);

    public m(int i6, H h5, a aVar, ILogger iLogger, F1 f12) {
        super(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), h5, aVar);
        this.f19439a = i6;
        this.f19441c = iLogger;
        this.f19442d = f12;
    }

    public final void afterExecute(Runnable runnable, Throwable th) {
        C1006w wVar = this.f19443e;
        try {
            super.afterExecute(runnable, th);
        } finally {
            wVar.getClass();
            int i6 = p.f19451a;
            ((p) wVar.f16763a).releaseShared(1);
        }
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [java.util.concurrent.Future, java.lang.Object] */
    public final Future submit(Runnable runnable) {
        C1006w wVar = this.f19443e;
        if (p.a((p) wVar.f16763a) < this.f19439a) {
            p.b((p) wVar.f16763a);
            return super.submit(runnable);
        }
        this.f19440b = this.f19442d.a();
        this.f19441c.h(S1.WARNING, "Submit cancelled", new Object[0]);
        return new Object();
    }
}
