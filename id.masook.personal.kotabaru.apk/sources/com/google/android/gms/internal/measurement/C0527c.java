package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.c  reason: case insensitive filesystem */
public final class C0527c implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Iterator f13496a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Iterator f13497b;

    public C0527c(C0532d dVar, Iterator it, Iterator it2) {
        this.f13496a = it;
        this.f13497b = it2;
        Objects.requireNonNull(dVar);
    }

    public final boolean hasNext() {
        if (this.f13496a.hasNext()) {
            return true;
        }
        return this.f13497b.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f13496a;
        if (it.hasNext()) {
            return new C0597q(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f13497b;
        if (it2.hasNext()) {
            return new C0597q((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
