package X5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final F f6379a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6380b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6381c;

    public a(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "getAllKuesionerResult");
        this.f6379a = f9;
        this.f6380b = f10;
        this.f6381c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (k.a(this.f6379a, aVar.f6379a) && k.a(this.f6380b, aVar.f6380b) && k.a(this.f6381c, aVar.f6381c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6381c.hashCode() + c.c(this.f6380b, this.f6379a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetAllKuesionerResult(error=");
        sb.append(this.f6379a);
        sb.append(", loading=");
        sb.append(this.f6380b);
        sb.append(", getAllKuesionerResult=");
        return c.m(sb, this.f6381c, ")");
    }
}
