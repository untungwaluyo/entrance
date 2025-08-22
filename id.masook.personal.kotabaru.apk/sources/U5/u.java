package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final F f5714a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5715b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5716c;

    public u(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "postEditAjukanCuti");
        this.f5714a = f9;
        this.f5715b = f10;
        this.f5716c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (k.a(this.f5714a, uVar.f5714a) && k.a(this.f5715b, uVar.f5715b) && k.a(this.f5716c, uVar.f5716c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5716c.hashCode() + c.c(this.f5715b, this.f5714a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostEditAjukanCutiResult(error=");
        sb.append(this.f5714a);
        sb.append(", loading=");
        sb.append(this.f5715b);
        sb.append(", postEditAjukanCuti=");
        return c.m(sb, this.f5716c, ")");
    }
}
