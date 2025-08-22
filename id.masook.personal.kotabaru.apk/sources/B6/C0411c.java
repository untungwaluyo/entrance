package b6;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

/* renamed from: b6.c  reason: case insensitive filesystem */
public final class C0411c {

    /* renamed from: a  reason: collision with root package name */
    public final F f8897a;

    /* renamed from: b  reason: collision with root package name */
    public final F f8898b;

    /* renamed from: c  reason: collision with root package name */
    public final F f8899c;

    public C0411c(F f9, F f10, F f11) {
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f8897a = f9;
        this.f8898b = f10;
        this.f8899c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0411c)) {
            return false;
        }
        C0411c cVar = (C0411c) obj;
        if (this.f8897a.equals(cVar.f8897a) && k.a(this.f8898b, cVar.f8898b) && k.a(this.f8899c, cVar.f8899c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8899c.hashCode() + c.c(this.f8898b, this.f8897a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresensiDitolakResult(presensiDitolak=");
        sb.append(this.f8897a);
        sb.append(", error=");
        sb.append(this.f8898b);
        sb.append(", loading=");
        return c.m(sb, this.f8899c, ")");
    }
}
