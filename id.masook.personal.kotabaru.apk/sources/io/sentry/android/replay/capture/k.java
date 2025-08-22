package io.sentry.android.replay.capture;

import io.sentry.C1216i1;
import io.sentry.F;
import io.sentry.X;
import io.sentry.o2;

public final class k extends m {

    /* renamed from: a  reason: collision with root package name */
    public final o2 f18711a;

    /* renamed from: b  reason: collision with root package name */
    public final C1216i1 f18712b;

    public k(o2 o2Var, C1216i1 i1Var) {
        this.f18711a = o2Var;
        this.f18712b = i1Var;
    }

    public static void a(k kVar, X x) {
        F f9 = new F();
        if (x != null) {
            f9.f18051g = kVar.f18712b;
            x.N(kVar.f18711a, f9);
            return;
        }
        kVar.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.k.a(this.f18711a, kVar.f18711a) && kotlin.jvm.internal.k.a(this.f18712b, kVar.f18712b);
    }

    public final int hashCode() {
        return this.f18712b.hashCode() + (this.f18711a.hashCode() * 31);
    }

    public final String toString() {
        return "Created(replay=" + this.f18711a + ", recording=" + this.f18712b + ')';
    }
}
