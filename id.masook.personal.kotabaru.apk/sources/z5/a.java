package Z5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final F f6650a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6651b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6652c;

    public a(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "dataAuthenticate2D");
        this.f6650a = f9;
        this.f6651b = f10;
        this.f6652c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (k.a(this.f6650a, aVar.f6650a) && k.a(this.f6651b, aVar.f6651b) && k.a(this.f6652c, aVar.f6652c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6652c.hashCode() + c.c(this.f6651b, this.f6650a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostAuthenticate2DResult(error=");
        sb.append(this.f6650a);
        sb.append(", loading=");
        sb.append(this.f6651b);
        sb.append(", dataAuthenticate2D=");
        return c.m(sb, this.f6652c, ")");
    }
}
