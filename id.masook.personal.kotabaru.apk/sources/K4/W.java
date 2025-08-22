package k4;

import java.util.List;

public final class W extends B0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f20013a;

    /* renamed from: b  reason: collision with root package name */
    public final int f20014b;

    /* renamed from: c  reason: collision with root package name */
    public final List f20015c;

    public W(String str, int i6, List list) {
        this.f20013a = str;
        this.f20014b = i6;
        this.f20015c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B0)) {
            return false;
        }
        B0 b02 = (B0) obj;
        if (this.f20013a.equals(((W) b02).f20013a)) {
            W w7 = (W) b02;
            if (this.f20014b != w7.f20014b || !this.f20015c.equals(w7.f20015c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f20013a.hashCode() ^ 1000003) * 1000003) ^ this.f20014b) * 1000003) ^ this.f20015c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f20013a + ", importance=" + this.f20014b + ", frames=" + this.f20015c + "}";
    }
}
