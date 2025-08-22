package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class t1 extends AbstractList implements C0699s0, RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final C0697r0 f14566a;

    public t1(C0697r0 r0Var) {
        this.f14566a = r0Var;
    }

    public final Object get(int i6) {
        return (String) this.f14566a.get(i6);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.lang.Object, com.google.protobuf.s1] */
    public final Iterator iterator() {
        ? obj = new Object();
        obj.f14562a = this.f14566a.iterator();
        return obj;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.ListIterator, com.google.protobuf.r1, java.lang.Object] */
    public final ListIterator listIterator(int i6) {
        ? obj = new Object();
        obj.f14554a = this.f14566a.listIterator(i6);
        return obj;
    }

    public final void o(C0691o oVar) {
        throw new UnsupportedOperationException();
    }

    public final C0699s0 p() {
        return this;
    }

    public final int size() {
        return this.f14566a.f14553b.size();
    }

    public final Object w(int i6) {
        return this.f14566a.f14553b.get(i6);
    }

    public final List y() {
        return Collections.unmodifiableList(this.f14566a.f14553b);
    }
}
