package io.sentry;

import io.sentry.hints.d;
import io.sentry.hints.f;
import io.sentry.hints.g;
import io.sentry.hints.j;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.t  reason: case insensitive filesystem */
public final class C1253t implements d, g, j, f {

    /* renamed from: a  reason: collision with root package name */
    public boolean f19388a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f19389b = false;

    /* renamed from: c  reason: collision with root package name */
    public final CountDownLatch f19390c;

    /* renamed from: d  reason: collision with root package name */
    public final long f19391d;

    /* renamed from: e  reason: collision with root package name */
    public final ILogger f19392e;

    /* renamed from: f  reason: collision with root package name */
    public final String f19393f;

    /* renamed from: g  reason: collision with root package name */
    public final B2 f19394g;

    public C1253t(long j, ILogger iLogger, String str, B2 b22) {
        this.f19391d = j;
        this.f19393f = str;
        this.f19394g = b22;
        this.f19390c = new CountDownLatch(1);
        this.f19392e = iLogger;
    }

    public final boolean a() {
        return this.f19388a;
    }

    public final void b(boolean z9) {
        this.f19389b = z9;
        this.f19390c.countDown();
    }

    public final boolean c() {
        return this.f19389b;
    }

    public final boolean d() {
        try {
            return this.f19390c.await(this.f19391d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            Thread.currentThread().interrupt();
            this.f19392e.q(S1.ERROR, "Exception while awaiting on lock.", e9);
            return false;
        }
    }

    public final void e(boolean z9) {
        this.f19388a = z9;
    }
}
