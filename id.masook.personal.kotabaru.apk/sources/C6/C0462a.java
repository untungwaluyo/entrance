package c6;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

/* renamed from: c6.a  reason: case insensitive filesystem */
public final class C0462a {

    /* renamed from: a  reason: collision with root package name */
    public final F f9138a;

    /* renamed from: b  reason: collision with root package name */
    public final F f9139b;

    /* renamed from: c  reason: collision with root package name */
    public final F f9140c;

    public C0462a(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "dataPresensi");
        this.f9138a = f9;
        this.f9139b = f10;
        this.f9140c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0462a)) {
            return false;
        }
        C0462a aVar = (C0462a) obj;
        if (k.a(this.f9138a, aVar.f9138a) && k.a(this.f9139b, aVar.f9139b) && k.a(this.f9140c, aVar.f9140c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9140c.hashCode() + c.c(this.f9139b, this.f9138a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostPresensiNonBiometrikResult(error=");
        sb.append(this.f9138a);
        sb.append(", loading=");
        sb.append(this.f9139b);
        sb.append(", dataPresensi=");
        return c.m(sb, this.f9140c, ")");
    }
}
