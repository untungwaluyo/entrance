package e6;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

/* renamed from: e6.c  reason: case insensitive filesystem */
public final class C0876c {

    /* renamed from: a  reason: collision with root package name */
    public final F f15885a;

    /* renamed from: b  reason: collision with root package name */
    public final F f15886b;

    /* renamed from: c  reason: collision with root package name */
    public final F f15887c;

    public C0876c(F f9, F f10, F f11) {
        k.f(f9, "versi");
        k.f(f10, "error");
        k.f(f11, "loading");
        this.f15885a = f9;
        this.f15886b = f10;
        this.f15887c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0876c)) {
            return false;
        }
        C0876c cVar = (C0876c) obj;
        if (k.a(this.f15885a, cVar.f15885a) && k.a(this.f15886b, cVar.f15886b) && k.a(this.f15887c, cVar.f15887c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15887c.hashCode() + c.c(this.f15886b, this.f15885a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplashScreenResult(versi=");
        sb.append(this.f15885a);
        sb.append(", error=");
        sb.append(this.f15886b);
        sb.append(", loading=");
        return c.m(sb, this.f15887c, ")");
    }
}
