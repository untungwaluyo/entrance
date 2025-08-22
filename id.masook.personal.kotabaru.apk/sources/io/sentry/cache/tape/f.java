package io.sentry.cache.tape;

import java.io.Closeable;

public abstract class f implements Iterable, Closeable {
    public abstract void a(Object obj);

    public abstract void b(int i6);

    public void clear() {
        b(size());
    }

    public abstract int size();
}
