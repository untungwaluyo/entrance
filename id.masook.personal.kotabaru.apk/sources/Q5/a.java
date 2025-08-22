package Q5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final F f4819a;

    public a(F f9) {
        k.f(f9, "aktivitasManualId");
        this.f4819a = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && k.a(this.f4819a, ((a) obj).f4819a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4819a.hashCode();
    }

    public final String toString() {
        return c.m(new StringBuilder("AktivitasManualResult(aktivitasManualId="), this.f4819a, ")");
    }
}
