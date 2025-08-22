package io.sentry.util;

import io.sentry.C1245q;
import java.util.concurrent.locks.ReentrantLock;

public final class a extends ReentrantLock {
    public final C1245q a() {
        lock();
        return new C1245q(this, 1);
    }
}
