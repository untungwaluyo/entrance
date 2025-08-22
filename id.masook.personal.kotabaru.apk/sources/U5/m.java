package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final F f5690a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5691b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5692c;

    public m(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getDaftarCutiResult");
        this.f5690a = f9;
        this.f5691b = f10;
        this.f5692c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (k.a(this.f5690a, mVar.f5690a) && k.a(this.f5691b, mVar.f5691b) && k.a(this.f5692c, mVar.f5692c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5692c.hashCode() + c.c(this.f5691b, this.f5690a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetDaftarCutiResult(error=");
        sb.append(this.f5690a);
        sb.append(", loading=");
        sb.append(this.f5691b);
        sb.append(", getDaftarCutiResult=");
        return c.m(sb, this.f5692c, ")");
    }
}
