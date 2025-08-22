package io.sentry;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: io.sentry.w  reason: case insensitive filesystem */
public final class C1262w extends AbstractCollection implements Queue, Serializable {
    public final boolean add(Object obj) {
        return false;
    }

    public final void clear() {
    }

    public final Object element() {
        return null;
    }

    public final boolean isEmpty() {
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.lang.Object] */
    public final Iterator iterator() {
        return new Object();
    }

    public final boolean offer(Object obj) {
        return false;
    }

    public final Object peek() {
        return null;
    }

    public final Object poll() {
        return null;
    }

    public final Object remove() {
        throw new NoSuchElementException("queue is disabled");
    }

    public final int size() {
        return 0;
    }
}
