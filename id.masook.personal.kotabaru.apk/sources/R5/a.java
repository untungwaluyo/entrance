package R5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final F f5024a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5025b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5026c;

    public a(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "result");
        this.f5024a = f9;
        this.f5025b = f10;
        this.f5026c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (k.a(this.f5024a, aVar.f5024a) && k.a(this.f5025b, aVar.f5025b) && k.a(this.f5026c, aVar.f5026c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5026c.hashCode() + c.c(this.f5025b, this.f5024a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteFCMTokenResult(error=");
        sb.append(this.f5024a);
        sb.append(", loading=");
        sb.append(this.f5025b);
        sb.append(", result=");
        return c.m(sb, this.f5026c, ")");
    }
}
