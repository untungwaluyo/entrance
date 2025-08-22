package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.hints.d;
import io.sentry.hints.f;
import io.sentry.hints.g;
import io.sentry.hints.j;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import k4.u0;

public final class I implements d, g, j, f {

    /* renamed from: a  reason: collision with root package name */
    public boolean f18286a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f18287b = false;

    /* renamed from: c  reason: collision with root package name */
    public CountDownLatch f18288c = new CountDownLatch(1);

    /* renamed from: d  reason: collision with root package name */
    public final long f18289d;

    /* renamed from: e  reason: collision with root package name */
    public final ILogger f18290e;

    public I(long j, ILogger iLogger) {
        this.f18289d = j;
        u0.y(iLogger, "ILogger is required.");
        this.f18290e = iLogger;
    }

    public final boolean a() {
        return this.f18286a;
    }

    public final void b(boolean z9) {
        this.f18287b = z9;
        this.f18288c.countDown();
    }

    public final boolean c() {
        return this.f18287b;
    }

    public final boolean d() {
        try {
            return this.f18288c.await(this.f18289d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            Thread.currentThread().interrupt();
            this.f18290e.q(S1.ERROR, "Exception while awaiting on lock.", e9);
            return false;
        }
    }

    public final void e(boolean z9) {
        this.f18286a = z9;
    }
}
