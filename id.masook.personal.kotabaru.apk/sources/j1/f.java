package J1;

import H1.e;
import java.security.MessageDigest;

public final class f implements e {

    /* renamed from: b  reason: collision with root package name */
    public final e f2980b;

    /* renamed from: c  reason: collision with root package name */
    public final e f2981c;

    public f(e eVar, e eVar2) {
        this.f2980b = eVar;
        this.f2981c = eVar2;
    }

    public final void a(MessageDigest messageDigest) {
        this.f2980b.a(messageDigest);
        this.f2981c.a(messageDigest);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!this.f2980b.equals(fVar.f2980b) || !this.f2981c.equals(fVar.f2981c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2981c.hashCode() + (this.f2980b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f2980b + ", signature=" + this.f2981c + '}';
    }
}
