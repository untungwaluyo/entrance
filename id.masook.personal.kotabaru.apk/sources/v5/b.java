package V5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final F f6100a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6101b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6102c;

    public b(F f9, F f10, F f11) {
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f6100a = f9;
        this.f6101b = f10;
        this.f6102c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f6100a.equals(bVar.f6100a) && k.a(this.f6101b, bVar.f6101b) && k.a(this.f6102c, bVar.f6102c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6102c.hashCode() + c.c(this.f6101b, this.f6100a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetPresensiTodayResult(presensiToday=");
        sb.append(this.f6100a);
        sb.append(", error=");
        sb.append(this.f6101b);
        sb.append(", loading=");
        return c.m(sb, this.f6102c, ")");
    }
}
