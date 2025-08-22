package io.sentry;

import io.sentry.hints.c;
import io.sentry.hints.h;
import io.sentry.hints.k;
import io.sentry.protocol.t;
import java.util.concurrent.atomic.AtomicReference;

public final class G2 extends c implements h, k {

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference f18067d = new AtomicReference();

    public G2(long j, ILogger iLogger) {
        super(j, iLogger);
    }

    public final boolean f(t tVar) {
        t tVar2 = (t) this.f18067d.get();
        if (tVar2 == null || !tVar2.equals(tVar)) {
            return false;
        }
        return true;
    }

    public final void g(t tVar) {
        this.f18067d.set(tVar);
    }
}
