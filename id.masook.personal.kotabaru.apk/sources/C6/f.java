package c6;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final F f9170a;

    /* renamed from: b  reason: collision with root package name */
    public final F f9171b;

    /* renamed from: c  reason: collision with root package name */
    public final F f9172c;

    public f(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "dataPresensi");
        this.f9170a = f9;
        this.f9171b = f10;
        this.f9172c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (k.a(this.f9170a, fVar.f9170a) && k.a(this.f9171b, fVar.f9171b) && k.a(this.f9172c, fVar.f9172c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9172c.hashCode() + c.c(this.f9171b, this.f9170a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavePresensiToDbResult(error=");
        sb.append(this.f9170a);
        sb.append(", loading=");
        sb.append(this.f9171b);
        sb.append(", dataPresensi=");
        return c.m(sb, this.f9172c, ")");
    }
}
