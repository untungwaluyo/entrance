package X5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final F f6398a;

    /* renamed from: b  reason: collision with root package name */
    public final F f6399b;

    /* renamed from: c  reason: collision with root package name */
    public final F f6400c;

    public f(F f9, F f10, F f11) {
        k.f(f9, "error");
        k.f(f10, "loading");
        k.f(f11, "postKuesionerResult");
        this.f6398a = f9;
        this.f6399b = f10;
        this.f6400c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (k.a(this.f6398a, fVar.f6398a) && k.a(this.f6399b, fVar.f6399b) && k.a(this.f6400c, fVar.f6400c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6400c.hashCode() + c.c(this.f6399b, this.f6398a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostKuesionerResult(error=");
        sb.append(this.f6398a);
        sb.append(", loading=");
        sb.append(this.f6399b);
        sb.append(", postKuesionerResult=");
        return c.m(sb, this.f6400c, ")");
    }
}
