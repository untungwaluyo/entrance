package c2;

import H1.e;
import d2.f;
import java.security.MessageDigest;

public final class b implements e {

    /* renamed from: b  reason: collision with root package name */
    public final Object f9066b;

    public b(Object obj) {
        f.c(obj, "Argument must not be null");
        this.f9066b = obj;
    }

    public final void a(MessageDigest messageDigest) {
        messageDigest.update(this.f9066b.toString().getBytes(e.f1874a));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f9066b.equals(((b) obj).f9066b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9066b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f9066b + '}';
    }
}
