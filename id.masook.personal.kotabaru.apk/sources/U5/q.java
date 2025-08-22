package U5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final F f5702a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5703b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5704c;

    public q(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getStatistikApprov");
        this.f5702a = f9;
        this.f5703b = f10;
        this.f5704c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (k.a(this.f5702a, qVar.f5702a) && k.a(this.f5703b, qVar.f5703b) && k.a(this.f5704c, qVar.f5704c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5704c.hashCode() + c.c(this.f5703b, this.f5702a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetStatistikApprovResult(error=");
        sb.append(this.f5702a);
        sb.append(", loading=");
        sb.append(this.f5703b);
        sb.append(", getStatistikApprov=");
        return c.m(sb, this.f5704c, ")");
    }
}
