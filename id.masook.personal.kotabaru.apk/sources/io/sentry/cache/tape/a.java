package io.sentry.cache.tape;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class a implements Iterator {
    public final boolean hasNext() {
        return false;
    }

    public final Object next() {
        throw new NoSuchElementException("No elements in EmptyIterator!");
    }
}
