package R5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final F f5052a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5053b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5054c;

    public h(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "result");
        this.f5052a = f9;
        this.f5053b = f10;
        this.f5054c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (k.a(this.f5052a, hVar.f5052a) && k.a(this.f5053b, hVar.f5053b) && k.a(this.f5054c, hVar.f5054c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5054c.hashCode() + c.c(this.f5053b, this.f5052a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoreFCMTokenResult(error=");
        sb.append(this.f5052a);
        sb.append(", loading=");
        sb.append(this.f5053b);
        sb.append(", result=");
        return c.m(sb, this.f5054c, ")");
    }
}
