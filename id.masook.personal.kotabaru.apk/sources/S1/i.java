package s1;

import B1.g;
import C1.a;
import io.sentry.internal.debugmeta.c;

public final class i extends k {
    public final Object f(a aVar, float f9) {
        return Float.valueOf(m(aVar, f9));
    }

    public final float l() {
        return m(this.f23141c.e(), c());
    }

    public final float m(a aVar, float f9) {
        if (aVar.f515b == null || aVar.f516c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        c cVar = this.f23143e;
        Object obj = aVar.f515b;
        if (cVar != null) {
            float d9 = d();
            float f10 = this.f23142d;
            Float f11 = (Float) cVar.t(aVar.f520g, aVar.f521h.floatValue(), (Float) obj, (Float) aVar.f516c, f9, d9, f10);
            if (f11 != null) {
                return f11.floatValue();
            }
        }
        if (aVar.f522i == -3987645.8f) {
            aVar.f522i = ((Float) obj).floatValue();
        }
        float f12 = aVar.f522i;
        if (aVar.j == -3987645.8f) {
            aVar.j = ((Float) aVar.f516c).floatValue();
        }
        return g.f(f12, aVar.j, f9);
    }
}
