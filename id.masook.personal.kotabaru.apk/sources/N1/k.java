package N1;

import A1.c;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final String f4225a;

    public k(String str) {
        this.f4225a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f4225a.equals(((k) obj).f4225a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4225a.hashCode();
    }

    public final String toString() {
        return c.n(new StringBuilder("StringHeaderFactory{value='"), this.f4225a, "'}");
    }
}
