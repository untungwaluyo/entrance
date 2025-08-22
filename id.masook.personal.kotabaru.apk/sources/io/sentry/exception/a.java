package io.sentry.exception;

import io.sentry.protocol.k;
import k4.u0;

public final class a extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final k f18945a;

    /* renamed from: b  reason: collision with root package name */
    public final Throwable f18946b;

    /* renamed from: c  reason: collision with root package name */
    public final Thread f18947c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f18948d;

    public a(k kVar, Throwable th, Thread thread, boolean z9) {
        this.f18945a = kVar;
        u0.y(th, "Throwable is required.");
        this.f18946b = th;
        u0.y(thread, "Thread is required.");
        this.f18947c = thread;
        this.f18948d = z9;
    }
}
