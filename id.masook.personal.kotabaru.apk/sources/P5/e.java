package P5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final F f4590a;

    /* renamed from: b  reason: collision with root package name */
    public final F f4591b;

    /* renamed from: c  reason: collision with root package name */
    public final F f4592c;

    public e(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        this.f4590a = f9;
        this.f4591b = f10;
        this.f4592c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (k.a(this.f4590a, eVar.f4590a) && k.a(this.f4591b, eVar.f4591b) && k.a(this.f4592c, eVar.f4592c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int c9 = c.c(this.f4591b, this.f4590a.hashCode() * 31, 31);
        F f9 = this.f4592c;
        if (f9 == null) {
            i6 = 0;
        } else {
            i6 = f9.hashCode();
        }
        return c9 + i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AktivasiTokenResult(error=");
        sb.append(this.f4590a);
        sb.append(", loading=");
        sb.append(this.f4591b);
        sb.append(", data=");
        return c.m(sb, this.f4592c, ")");
    }
}
