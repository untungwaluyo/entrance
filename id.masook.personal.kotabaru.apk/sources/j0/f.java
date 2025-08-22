package j0;

import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final String f19585a;

    public f(String str) {
        this.f19585a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return k.a(this.f19585a, ((f) obj).f19585a);
    }

    public final int hashCode() {
        return this.f19585a.hashCode();
    }

    public final String toString() {
        return this.f19585a;
    }
}
