package a6;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

/* renamed from: a6.b  reason: case insensitive filesystem */
public final class C0265b {

    /* renamed from: a  reason: collision with root package name */
    public final F f6725a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6726b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6727c;

    public C0265b(F f9, F f10, F f11) {
        k.f(f9, "dataPostPresensi");
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f6725a = f9;
        this.f6726b = f10;
        this.f6727c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0265b)) {
            return false;
        }
        C0265b bVar = (C0265b) obj;
        if (k.a(this.f6725a, bVar.f6725a) && k.a(this.f6726b, bVar.f6726b) && k.a(this.f6727c, bVar.f6727c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6727c.hashCode() + c.c(this.f6726b, this.f6725a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostPresensiUserResult(dataPostPresensi=");
        sb.append(this.f6725a);
        sb.append(", error=");
        sb.append(this.f6726b);
        sb.append(", loading=");
        return c.m(sb, this.f6727c, ")");
    }
}
