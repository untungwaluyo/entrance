package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

public final class L2 implements Map.Entry, Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final Comparable f13276a;

    /* renamed from: b  reason: collision with root package name */
    public Object f13277b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ K2 f13278c;

    public L2(K2 k2, Comparable comparable, Object obj) {
        Objects.requireNonNull(k2);
        this.f13278c = k2;
        this.f13276a = comparable;
        this.f13277b = obj;
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f13276a.compareTo(((L2) obj).f13276a);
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
        Comparable comparable = this.f13276a;
        if (comparable != null) {
            z9 = comparable.equals(key);
        } else if (key != null) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            Object obj2 = this.f13277b;
            Object value = entry.getValue();
            if (obj2 != null) {
                z10 = obj2.equals(value);
            } else if (value != null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ Object getKey() {
        return this.f13276a;
    }

    public final Object getValue() {
        return this.f13277b;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        Comparable comparable = this.f13276a;
        if (comparable == null) {
            i6 = 0;
        } else {
            i6 = comparable.hashCode();
        }
        Object obj = this.f13277b;
        if (obj != null) {
            i9 = obj.hashCode();
        }
        return i9 ^ i6;
    }

    public final Object setValue(Object obj) {
        this.f13278c.f();
        Object obj2 = this.f13277b;
        this.f13277b = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f13276a);
        String valueOf2 = String.valueOf(this.f13277b);
        StringBuilder sb = new StringBuilder(valueOf.length() + 1 + valueOf2.length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }
}
