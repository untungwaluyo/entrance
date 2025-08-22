package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final F f5699a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5700b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5701c;

    public p(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getSaldoCutiResult");
        this.f5699a = f9;
        this.f5700b = f10;
        this.f5701c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (k.a(this.f5699a, pVar.f5699a) && k.a(this.f5700b, pVar.f5700b) && k.a(this.f5701c, pVar.f5701c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5701c.hashCode() + c.c(this.f5700b, this.f5699a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetSaldoCutiResult(error=");
        sb.append(this.f5699a);
        sb.append(", loading=");
        sb.append(this.f5700b);
        sb.append(", getSaldoCutiResult=");
        return c.m(sb, this.f5701c, ")");
    }
}
