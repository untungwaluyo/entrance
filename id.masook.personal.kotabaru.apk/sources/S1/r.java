package s1;

import C1.a;
import io.sentry.internal.debugmeta.c;
import java.util.Collections;

public final class r extends e {

    /* renamed from: i  reason: collision with root package name */
    public final Object f23190i;

    public r(c cVar, Object obj) {
        super(Collections.emptyList());
        j(cVar);
        this.f23190i = obj;
    }

    public final float b() {
        return 1.0f;
    }

    public final Object e() {
        c cVar = this.f23143e;
        float f9 = this.f23142d;
        Object obj = this.f23190i;
        return cVar.t(0.0f, 0.0f, obj, obj, f9, f9, f9);
    }

    public final Object f(a aVar, float f9) {
        return e();
    }

    public final void h() {
        if (this.f23143e != null) {
            super.h();
        }
    }

    public final void i(float f9) {
        this.f23142d = f9;
    }
}
