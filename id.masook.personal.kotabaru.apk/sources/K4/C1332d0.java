package k4;

import A1.c;

/* renamed from: k4.d0  reason: case insensitive filesystem */
public final class C1332d0 extends G0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20077a;

    public C1332d0(String str) {
        this.f20077a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return false;
        }
        return this.f20077a.equals(((C1332d0) ((G0) obj)).f20077a);
    }

    public final int hashCode() {
        return this.f20077a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return c.n(new StringBuilder("Log{content="), this.f20077a, "}");
    }
}
