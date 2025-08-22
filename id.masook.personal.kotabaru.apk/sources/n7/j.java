package N7;

import L7.d;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.v;

public abstract class j extends c implements g {

    /* renamed from: d  reason: collision with root package name */
    public final int f4378d;

    public j(int i6, d dVar) {
        super(dVar);
        this.f4378d = i6;
    }

    public final int getArity() {
        return this.f4378d;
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
