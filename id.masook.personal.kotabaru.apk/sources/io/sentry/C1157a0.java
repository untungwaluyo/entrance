package io.sentry;

import java.util.concurrent.Future;

/* renamed from: io.sentry.a0  reason: case insensitive filesystem */
public interface C1157a0 {
    void i(long j);

    boolean isClosed();

    Future p(Runnable runnable, long j);

    Future submit(Runnable runnable);
}
