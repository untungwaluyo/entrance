package K4;

import A1.c;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f3538a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3539b;

    public a(String str, String str2) {
        this.f3538a = str;
        if (str2 != null) {
            this.f3539b = str2;
            return;
        }
        throw new NullPointerException("Null version");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f3538a.equals(aVar.f3538a) || !this.f3539b.equals(aVar.f3539b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f3538a.hashCode() ^ 1000003) * 1000003) ^ this.f3539b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f3538a);
        sb.append(", version=");
        return c.n(sb, this.f3539b, "}");
    }
}
