package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final F f5705a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5706b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5707c;

    public r(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "postAjukanCuti");
        this.f5705a = f9;
        this.f5706b = f10;
        this.f5707c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (k.a(this.f5705a, rVar.f5705a) && k.a(this.f5706b, rVar.f5706b) && k.a(this.f5707c, rVar.f5707c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5707c.hashCode() + c.c(this.f5706b, this.f5705a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostAjukanCutiResult(error=");
        sb.append(this.f5705a);
        sb.append(", loading=");
        sb.append(this.f5706b);
        sb.append(", postAjukanCuti=");
        return c.m(sb, this.f5707c, ")");
    }
}
