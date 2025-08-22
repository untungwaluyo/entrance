package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.protocol.t;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class c implements f {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f18967a = new CountDownLatch(1);

    /* renamed from: b  reason: collision with root package name */
    public final long f18968b;

    /* renamed from: c  reason: collision with root package name */
    public final ILogger f18969c;

    public c(long j, ILogger iLogger) {
        this.f18968b = j;
        this.f18969c = iLogger;
    }

    public final boolean d() {
        try {
            return this.f18967a.await(this.f18968b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            Thread.currentThread().interrupt();
            this.f18969c.q(S1.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e9);
            return false;
        }
    }

    public abstract boolean f(t tVar);

    public abstract void g(t tVar);
}
