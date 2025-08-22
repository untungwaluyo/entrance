package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final F f5696a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5697b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5698c;

    public o(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getKategoriCutiResult");
        this.f5696a = f9;
        this.f5697b = f10;
        this.f5698c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (k.a(this.f5696a, oVar.f5696a) && k.a(this.f5697b, oVar.f5697b) && k.a(this.f5698c, oVar.f5698c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5698c.hashCode() + c.c(this.f5697b, this.f5696a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetKategoriCutiResult(error=");
        sb.append(this.f5696a);
        sb.append(", loading=");
        sb.append(this.f5697b);
        sb.append(", getKategoriCutiResult=");
        return c.m(sb, this.f5698c, ")");
    }
}
