package io.sentry.backpressure;

import com.facebook.stetho.server.http.HttpStatus;
import io.sentry.C1157a0;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.m2;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;

public final class a implements b, Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18840a;

    /* renamed from: b  reason: collision with root package name */
    public final C1255t1 f18841b;

    /* renamed from: c  reason: collision with root package name */
    public int f18842c = 0;

    /* renamed from: d  reason: collision with root package name */
    public volatile Future f18843d = null;

    /* renamed from: e  reason: collision with root package name */
    public final io.sentry.util.a f18844e = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r1v2, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public a(m2 m2Var) {
        C1255t1 t1Var = C1255t1.f19396a;
        this.f18840a = m2Var;
        this.f18841b = t1Var;
    }

    public final int a() {
        return this.f18842c;
    }

    public final void b(int i6) {
        C1157a0 executorService = this.f18840a.getExecutorService();
        if (!executorService.isClosed()) {
            C1245q a3 = this.f18844e.a();
            try {
                this.f18843d = executorService.p(this, (long) i6);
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
        Future future = this.f18843d;
        if (future != null) {
            C1245q a3 = this.f18844e.a();
            try {
                future.cancel(true);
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

    public final void run() {
        boolean D9 = this.f18841b.D();
        m2 m2Var = this.f18840a;
        if (D9) {
            if (this.f18842c > 0) {
                m2Var.getLogger().h(S1.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f18842c = 0;
        } else {
            int i6 = this.f18842c;
            if (i6 < 10) {
                this.f18842c = i6 + 1;
                m2Var.getLogger().h(S1.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f18842c));
            }
        }
        b(10000);
    }

    public final void start() {
        b(HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
    }
}
