package k4;

import A1.c;

public final class E extends p0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19919a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19920b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19921c;

    public E(String str, String str2, String str3) {
        this.f19919a = str;
        this.f19920b = str2;
        this.f19921c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f19919a.equals(((E) p0Var).f19919a)) {
            E e9 = (E) p0Var;
            if (!this.f19920b.equals(e9.f19920b) || !this.f19921c.equals(e9.f19921c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f19919a.hashCode() ^ 1000003) * 1000003) ^ this.f19920b.hashCode()) * 1000003) ^ this.f19921c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildIdMappingForArch{arch=");
        sb.append(this.f19919a);
        sb.append(", libraryName=");
        sb.append(this.f19920b);
        sb.append(", buildId=");
        return c.n(sb, this.f19921c, "}");
    }
}
