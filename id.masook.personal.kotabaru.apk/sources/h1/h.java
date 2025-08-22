package H1;

import d2.c;
import java.security.MessageDigest;
import u.i;

public final class h implements e {

    /* renamed from: b  reason: collision with root package name */
    public final c f1880b = new i(0);

    public final void a(MessageDigest messageDigest) {
        int i6 = 0;
        while (true) {
            c cVar = this.f1880b;
            if (i6 < cVar.f23408c) {
                g gVar = (g) cVar.f(i6);
                Object j = this.f1880b.j(i6);
                f fVar = gVar.f1877b;
                if (gVar.f1879d == null) {
                    gVar.f1879d = gVar.f1878c.getBytes(e.f1874a);
                }
                fVar.f(gVar.f1879d, j, messageDigest);
                i6++;
            } else {
                return;
            }
        }
    }

    public final Object c(g gVar) {
        c cVar = this.f1880b;
        if (cVar.containsKey(gVar)) {
            return cVar.get(gVar);
        }
        return gVar.f1876a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f1880b.equals(((h) obj).f1880b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1880b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f1880b + '}';
    }
}
