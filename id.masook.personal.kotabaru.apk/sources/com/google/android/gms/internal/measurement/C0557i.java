package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.i  reason: case insensitive filesystem */
public final class C0557i implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Iterator f13556a;

    public C0557i(Iterator it) {
        this.f13556a = it;
    }

    public final boolean hasNext() {
        return this.f13556a.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return new C0597q((String) this.f13556a.next());
    }
}
