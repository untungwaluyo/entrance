package Y5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final F f6554a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6555b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6556c;

    /* renamed from: d  reason: collision with root package name */
    public final F f6557d;

    /* renamed from: e  reason: collision with root package name */
    public final F f6558e;

    public h(F f9, F f10, F f11, F f12, F f13) {
        k.f(f13, "error");
        this.f6554a = f9;
        this.f6555b = f10;
        this.f6556c = f11;
        this.f6557d = f12;
        this.f6558e = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f6554a.equals(hVar.f6554a) && this.f6555b.equals(hVar.f6555b) && this.f6556c.equals(hVar.f6556c) && this.f6557d.equals(hVar.f6557d) && k.a(this.f6558e, hVar.f6558e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6558e.hashCode() + c.c(this.f6557d, c.c(this.f6556c, c.c(this.f6555b, this.f6554a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TotalSuccess(totalSuccess=");
        sb.append(this.f6554a);
        sb.append(", totalFail=");
        sb.append(this.f6555b);
        sb.append(", status=");
        sb.append(this.f6556c);
        sb.append(", successMsg=");
        sb.append(this.f6557d);
        sb.append(", error=");
        return c.m(sb, this.f6558e, ")");
    }
}
