package com.facetec.sdk;

import android.support.v4.media.session.h;
import java.util.ArrayList;
import java.util.Iterator;

public final class eh extends ej implements Iterable<ej> {

    /* renamed from: a  reason: collision with root package name */
    public static int f11139a;

    /* renamed from: b  reason: collision with root package name */
    public static int f11140b;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<ej> f11141e = new ArrayList<>();

    public static int f() {
        int i6 = f11140b;
        int i9 = i6 % 7585933;
        f11140b = i6 + 1;
        if (i9 != 0) {
            return f11139a;
        }
        int h5 = h.h();
        f11139a = h5;
        return h5;
    }

    private ej k() {
        int size = this.f11141e.size();
        if (size == 1) {
            return this.f11141e.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size ".concat(String.valueOf(size)));
    }

    public final long a() {
        return k().a();
    }

    public final void b(String str) {
        this.f11141e.add(str == null ? ek.f11144b : new el(str));
    }

    public final String c() {
        return k().c();
    }

    public final void d(ej ejVar) {
        if (ejVar == null) {
            ejVar = ek.f11144b;
        }
        this.f11141e.add(ejVar);
    }

    public final double e() {
        return k().e();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eh) || !((eh) obj).f11141e.equals(this.f11141e)) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        return k().g();
    }

    public final int hashCode() {
        return this.f11141e.hashCode();
    }

    public final Iterator<ej> iterator() {
        return this.f11141e.iterator();
    }

    public final Number b() {
        return k().b();
    }

    public final int d() {
        return k().d();
    }
}
