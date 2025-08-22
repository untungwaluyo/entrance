package R5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final F f5049a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5050b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5051c;

    public g(F f9, F f10, F f11) {
        k.f(f9, "tokenData");
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f5049a = f9;
        this.f5050b = f10;
        this.f5051c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (k.a(this.f5049a, gVar.f5049a) && k.a(this.f5050b, gVar.f5050b) && k.a(this.f5051c, gVar.f5051c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5051c.hashCode() + c.c(this.f5050b, this.f5049a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginResult(tokenData=");
        sb.append(this.f5049a);
        sb.append(", error=");
        sb.append(this.f5050b);
        sb.append(", loading=");
        return c.m(sb, this.f5051c, ")");
    }
}
