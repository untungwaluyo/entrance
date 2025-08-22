package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final F f5708a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5709b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5710c;

    public s(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "postApprovCuti");
        this.f5708a = f9;
        this.f5709b = f10;
        this.f5710c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (k.a(this.f5708a, sVar.f5708a) && k.a(this.f5709b, sVar.f5709b) && k.a(this.f5710c, sVar.f5710c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5710c.hashCode() + c.c(this.f5709b, this.f5708a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostApprovCutiResult(error=");
        sb.append(this.f5708a);
        sb.append(", loading=");
        sb.append(this.f5709b);
        sb.append(", postApprovCuti=");
        return c.m(sb, this.f5710c, ")");
    }
}
