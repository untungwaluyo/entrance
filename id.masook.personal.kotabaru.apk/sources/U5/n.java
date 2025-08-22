package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final F f5693a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5694b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5695c;

    public n(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getDetailCutiResult");
        this.f5693a = f9;
        this.f5694b = f10;
        this.f5695c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (k.a(this.f5693a, nVar.f5693a) && k.a(this.f5694b, nVar.f5694b) && k.a(this.f5695c, nVar.f5695c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5695c.hashCode() + c.c(this.f5694b, this.f5693a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetDetailCutiResult(error=");
        sb.append(this.f5693a);
        sb.append(", loading=");
        sb.append(this.f5694b);
        sb.append(", getDetailCutiResult=");
        return c.m(sb, this.f5695c, ")");
    }
}
