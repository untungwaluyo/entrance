package P5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final F f4593a;

    /* renamed from: b  reason: collision with root package name */
    public final F f4594b;

    /* renamed from: c  reason: collision with root package name */
    public final F f4595c;

    public f(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        this.f4593a = f9;
        this.f4594b = f10;
        this.f4595c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (k.a(this.f4593a, fVar.f4593a) && k.a(this.f4594b, fVar.f4594b) && k.a(this.f4595c, fVar.f4595c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int c9 = c.c(this.f4594b, this.f4593a.hashCode() * 31, 31);
        F f9 = this.f4595c;
        if (f9 == null) {
            i6 = 0;
        } else {
            i6 = f9.hashCode();
        }
        return c9 + i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AktivasiUserResult(error=");
        sb.append(this.f4593a);
        sb.append(", loading=");
        sb.append(this.f4594b);
        sb.append(", data=");
        return c.m(sb, this.f4595c, ")");
    }
}
