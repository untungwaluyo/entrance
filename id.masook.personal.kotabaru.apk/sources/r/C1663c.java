package r;

import java.util.Map;

/* renamed from: r.c  reason: case insensitive filesystem */
public final class C1663c implements Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public final Object f22644a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f22645b;

    /* renamed from: c  reason: collision with root package name */
    public C1663c f22646c;

    /* renamed from: d  reason: collision with root package name */
    public C1663c f22647d;

    public C1663c(Object obj, Object obj2) {
        this.f22644a = obj;
        this.f22645b = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1663c)) {
            return false;
        }
        C1663c cVar = (C1663c) obj;
        if (!this.f22644a.equals(cVar.f22644a) || !this.f22645b.equals(cVar.f22645b)) {
            return false;
        }
        return true;
    }

    public final Object getKey() {
        return this.f22644a;
    }

    public final Object getValue() {
        return this.f22645b;
    }

    public final int hashCode() {
        return this.f22644a.hashCode() ^ this.f22645b.hashCode();
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f22644a + "=" + this.f22645b;
    }
}
