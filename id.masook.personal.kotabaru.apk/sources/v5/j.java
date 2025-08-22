package V5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final F f6139a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6140b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6141c;

    public j(F f9, F f10, F f11) {
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f6139a = f9;
        this.f6140b = f10;
        this.f6141c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f6139a.equals(jVar.f6139a) && k.a(this.f6140b, jVar.f6140b) && k.a(this.f6141c, jVar.f6141c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6141c.hashCode() + c.c(this.f6140b, this.f6139a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HistoryResult(riwayatPresensi=");
        sb.append(this.f6139a);
        sb.append(", error=");
        sb.append(this.f6140b);
        sb.append(", loading=");
        return c.m(sb, this.f6141c, ")");
    }
}
