package W5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final F f6242a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6243b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6244c;

    /* renamed from: d  reason: collision with root package name */
    public final F f6245d;

    /* renamed from: e  reason: collision with root package name */
    public final F f6246e;

    /* renamed from: f  reason: collision with root package name */
    public final F f6247f;

    public m(F f9, F f10, F f11, F f12, F f13, F f14) {
        k.f(f9, "userData");
        k.f(f10, "listRecentUserPresensi");
        k.f(f11, "jadwal");
        k.f(f12, "code");
        k.f(f13, "error");
        k.f(f14, "loading");
        this.f6242a = f9;
        this.f6243b = f10;
        this.f6244c = f11;
        this.f6245d = f12;
        this.f6246e = f13;
        this.f6247f = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (k.a(this.f6242a, mVar.f6242a) && k.a(this.f6243b, mVar.f6243b) && k.a(this.f6244c, mVar.f6244c) && k.a(this.f6245d, mVar.f6245d) && k.a(this.f6246e, mVar.f6246e) && k.a(this.f6247f, mVar.f6247f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6247f.hashCode() + c.c(this.f6246e, c.c(this.f6245d, c.c(this.f6244c, c.c(this.f6243b, this.f6242a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeFragmentResult(userData=");
        sb.append(this.f6242a);
        sb.append(", listRecentUserPresensi=");
        sb.append(this.f6243b);
        sb.append(", jadwal=");
        sb.append(this.f6244c);
        sb.append(", code=");
        sb.append(this.f6245d);
        sb.append(", error=");
        sb.append(this.f6246e);
        sb.append(", loading=");
        return c.m(sb, this.f6247f, ")");
    }
}
