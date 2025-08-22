package h8;

import kotlin.jvm.internal.k;

public final class p {

    /* renamed from: b  reason: collision with root package name */
    public static final o f17205b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f17206a;

    public /* synthetic */ p(Object obj) {
        this.f17206a = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        if (!k.a(this.f17206a, ((p) obj).f17206a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f17206a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f17206a;
        if (obj instanceof n) {
            return ((n) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
