package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.hints.a;
import io.sentry.hints.b;
import io.sentry.hints.c;
import io.sentry.protocol.t;

/* renamed from: io.sentry.android.core.w  reason: case insensitive filesystem */
public final class C1181w extends c implements b, a {

    /* renamed from: d  reason: collision with root package name */
    public final long f18623d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f18624e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f18625f;

    public C1181w(long j, ILogger iLogger, long j5, boolean z9, boolean z10) {
        super(j, iLogger);
        this.f18623d = j5;
        this.f18624e = z9;
        this.f18625f = z10;
    }

    public final boolean a() {
        return this.f18624e;
    }

    public final Long b() {
        return Long.valueOf(this.f18623d);
    }

    public final boolean c() {
        return false;
    }

    public final String e() {
        if (this.f18625f) {
            return "anr_background";
        }
        return "anr_foreground";
    }

    public final boolean f(t tVar) {
        return true;
    }

    public final void g(t tVar) {
    }
}
