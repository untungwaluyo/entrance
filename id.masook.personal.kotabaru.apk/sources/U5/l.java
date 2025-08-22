package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final F f5687a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5688b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5689c;

    public l(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getDaftarAjuanResult");
        this.f5687a = f9;
        this.f5688b = f10;
        this.f5689c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (k.a(this.f5687a, lVar.f5687a) && k.a(this.f5688b, lVar.f5688b) && k.a(this.f5689c, lVar.f5689c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5689c.hashCode() + c.c(this.f5688b, this.f5687a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetDaftarAjuanResult(error=");
        sb.append(this.f5687a);
        sb.append(", loading=");
        sb.append(this.f5688b);
        sb.append(", getDaftarAjuanResult=");
        return c.m(sb, this.f5689c, ")");
    }
}
