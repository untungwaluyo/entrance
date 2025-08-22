package T5;

import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final F f5498a;

    /* renamed from: b  reason: collision with root package name */
    public final F f5499b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5500c;

    public c(F f9, F f10, F f11) {
        k.f(f9, "organisasis");
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f5498a = f9;
        this.f5499b = f10;
        this.f5500c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (k.a(this.f5498a, cVar.f5498a) && k.a(this.f5499b, cVar.f5499b) && k.a(this.f5500c, cVar.f5500c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5500c.hashCode() + A1.c.c(this.f5499b, this.f5498a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PilihOrganisasiResult(organisasis=");
        sb.append(this.f5498a);
        sb.append(", error=");
        sb.append(this.f5499b);
        sb.append(", loading=");
        return A1.c.m(sb, this.f5500c, ")");
    }
}
