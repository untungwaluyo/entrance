package Z5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final F f6653a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6654b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6655c;

    public b(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "status");
        this.f6653a = f9;
        this.f6654b = f10;
        this.f6655c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (k.a(this.f6653a, bVar.f6653a) && k.a(this.f6654b, bVar.f6654b) && k.a(this.f6655c, bVar.f6655c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6655c.hashCode() + c.c(this.f6654b, this.f6653a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostEnroll2DResult(error=");
        sb.append(this.f6653a);
        sb.append(", loading=");
        sb.append(this.f6654b);
        sb.append(", status=");
        return c.m(sb, this.f6655c, ")");
    }
}
