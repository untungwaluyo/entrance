package io.sentry;

import java.time.Instant;

public final class O1 extends E1 {

    /* renamed from: a  reason: collision with root package name */
    public final Instant f18136a = Instant.now();

    public final long d() {
        return (this.f18136a.getEpochSecond() * 1000000000) + ((long) this.f18136a.getNano());
    }
}
