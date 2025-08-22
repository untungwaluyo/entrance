package io.sentry.transport;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class l implements Future {
    public final boolean cancel(boolean z9) {
        return true;
    }

    public final Object get() {
        throw new CancellationException();
    }

    public final boolean isCancelled() {
        return true;
    }

    public final boolean isDone() {
        return true;
    }

    public final Object get(long j, TimeUnit timeUnit) {
        throw new CancellationException();
    }
}
