package V5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final F f6097a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6098b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6099c;

    public a(F f9, F f10, F f11) {
        k.f(f9, "presensiByDate");
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f6097a = f9;
        this.f6098b = f10;
        this.f6099c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (k.a(this.f6097a, aVar.f6097a) && k.a(this.f6098b, aVar.f6098b) && k.a(this.f6099c, aVar.f6099c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6099c.hashCode() + c.c(this.f6098b, this.f6097a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetPresensiByDateResult(presensiByDate=");
        sb.append(this.f6097a);
        sb.append(", error=");
        sb.append(this.f6098b);
        sb.append(", loading=");
        return c.m(sb, this.f6099c, ")");
    }
}
