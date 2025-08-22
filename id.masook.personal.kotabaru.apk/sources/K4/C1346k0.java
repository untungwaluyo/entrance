package k4;

import A1.c;

/* renamed from: k4.k0  reason: case insensitive filesystem */
public final class C1346k0 extends M0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20143a;

    public C1346k0(String str) {
        this.f20143a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        return this.f20143a.equals(((C1346k0) ((M0) obj)).f20143a);
    }

    public final int hashCode() {
        return this.f20143a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return c.n(new StringBuilder("User{identifier="), this.f20143a, "}");
    }
}
