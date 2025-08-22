package m2;

import A1.c;

/* renamed from: m2.c  reason: case insensitive filesystem */
public final class C1408c {

    /* renamed from: a  reason: collision with root package name */
    public final String f20549a;

    public C1408c(String str) {
        if (str != null) {
            this.f20549a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1408c)) {
            return false;
        }
        return this.f20549a.equals(((C1408c) obj).f20549a);
    }

    public final int hashCode() {
        return this.f20549a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return c.n(new StringBuilder("Encoding{name=\""), this.f20549a, "\"}");
    }
}
