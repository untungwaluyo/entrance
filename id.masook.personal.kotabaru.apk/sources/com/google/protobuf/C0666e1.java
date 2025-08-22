package com.google.protobuf;

import java.util.Map;

/* renamed from: com.google.protobuf.e1  reason: case insensitive filesystem */
public final class C0666e1 implements Map.Entry, Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final Comparable f14494a;

    /* renamed from: b  reason: collision with root package name */
    public Object f14495b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0657b1 f14496c;

    public C0666e1(C0657b1 b1Var, Comparable comparable, Object obj) {
        this.f14496c = b1Var;
        this.f14494a = comparable;
        this.f14495b = obj;
    }

    public final int compareTo(Object obj) {
        return this.f14494a.compareTo(((C0666e1) obj).f14494a);
    }

    public final boolean equals(Object obj) {
        boolean z9;
        boolean z10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f14494a;
        if (comparable != null) {
            z9 = comparable.equals(key);
        } else if (key == null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            Object obj2 = this.f14495b;
            Object value = entry.getValue();
            if (obj2 != null) {
                z10 = obj2.equals(value);
            } else if (value == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final Object getKey() {
        return this.f14494a;
    }

    public final Object getValue() {
        return this.f14495b;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        Comparable comparable = this.f14494a;
        if (comparable == null) {
            i6 = 0;
        } else {
            i6 = comparable.hashCode();
        }
        Object obj = this.f14495b;
        if (obj != null) {
            i9 = obj.hashCode();
        }
        return i9 ^ i6;
    }

    public final Object setValue(Object obj) {
        this.f14496c.b();
        Object obj2 = this.f14495b;
        this.f14495b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f14494a + "=" + this.f14495b;
    }
}
