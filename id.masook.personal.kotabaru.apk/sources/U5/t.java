package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    public final F f5711a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5712b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5713c;

    public t(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "postBatalCuti");
        this.f5711a = f9;
        this.f5712b = f10;
        this.f5713c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (k.a(this.f5711a, tVar.f5711a) && k.a(this.f5712b, tVar.f5712b) && k.a(this.f5713c, tVar.f5713c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5713c.hashCode() + c.c(this.f5712b, this.f5711a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostBatalCutiResult(error=");
        sb.append(this.f5711a);
        sb.append(", loading=");
        sb.append(this.f5712b);
        sb.append(", postBatalCuti=");
        return c.m(sb, this.f5713c, ")");
    }
}
