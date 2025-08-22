package com.google.protobuf;

import java.util.ListIterator;

public final class r1 implements ListIterator {

    /* renamed from: a  reason: collision with root package name */
    public ListIterator f14554a;

    public final void add(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }

    public final boolean hasNext() {
        return this.f14554a.hasNext();
    }

    public final boolean hasPrevious() {
        return this.f14554a.hasPrevious();
    }

    public final Object next() {
        return (String) this.f14554a.next();
    }

    public final int nextIndex() {
        return this.f14554a.nextIndex();
    }

    public final Object previous() {
        return (String) this.f14554a.previous();
    }

    public final int previousIndex() {
        return this.f14554a.previousIndex();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public final void set(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }
}
