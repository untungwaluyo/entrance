package com.bumptech.glide;

import b2.C0332a;
import d2.m;

public final class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public C0332a f9214a;

    /* renamed from: a */
    public final a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final boolean b(Object obj) {
        if (obj instanceof a) {
            return m.b(this.f9214a, ((a) obj).f9214a);
        }
        return false;
    }

    public final int c() {
        C0332a aVar = this.f9214a;
        if (aVar != null) {
            return aVar.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a) || !b(obj)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return c();
    }
}
