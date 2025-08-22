package N7;

import L7.d;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.v;

public abstract class i extends h implements g {

    /* renamed from: b  reason: collision with root package name */
    public final int f4377b = 2;

    public i(d dVar) {
        super(dVar);
    }

    public final int getArity() {
        return this.f4377b;
    }

    public final String toString() {
        if (this.f4368a != null) {
            return super.toString();
        }
        u.f20331a.getClass();
        String a3 = v.a(this);
        k.e(a3, "renderLambdaToString(...)");
        return a3;
    }
}
