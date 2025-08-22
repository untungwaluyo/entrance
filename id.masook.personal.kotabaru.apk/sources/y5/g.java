package Y5;

import A1.c;
import androidx.lifecycle.F;
import kotlin.jvm.internal.k;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final F f6553a;

    public g(F f9) {
        k.f(f9, "presensiManualId");
        this.f6553a = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof g) && k.a(this.f6553a, ((g) obj).f6553a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6553a.hashCode();
    }

    public final String toString() {
        return c.m(new StringBuilder("ManualAbsensiResult(presensiManualId="), this.f6553a, ")");
    }
}
