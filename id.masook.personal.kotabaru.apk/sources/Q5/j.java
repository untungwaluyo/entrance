package Q5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final F f4863a;

    /* renamed from: b  reason: collision with root package name */
    public final F f4864b;

    /* renamed from: c  reason: collision with root package name */
    public final F f4865c;

    /* renamed from: d  reason: collision with root package name */
    public final F f4866d;

    public j(F f9, F f10, F f11, F f12) {
        k.f(f9, "listAktivitas");
        k.f(f10, "code");
        k.f(f11, "error");
        k.f(f12, "loading");
        this.f4863a = f9;
        this.f4864b = f10;
        this.f4865c = f11;
        this.f4866d = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (k.a(this.f4863a, jVar.f4863a) && k.a(this.f4864b, jVar.f4864b) && k.a(this.f4865c, jVar.f4865c) && k.a(this.f4866d, jVar.f4866d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4866d.hashCode() + c.c(this.f4865c, c.c(this.f4864b, this.f4863a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AktivitasResult(listAktivitas=");
        sb.append(this.f4863a);
        sb.append(", code=");
        sb.append(this.f4864b);
        sb.append(", error=");
        sb.append(this.f4865c);
        sb.append(", loading=");
        return c.m(sb, this.f4866d, ")");
    }
}
