package s1;

import C1.b;
import io.sentry.internal.debugmeta.c;
import p1.F;

public final class g extends c {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f23148d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(c cVar) {
        super(2);
        this.f23148d = cVar;
    }

    public final Object s(b bVar) {
        Float f9 = (Float) ((F) this.f23148d.f18996c);
        if (f9 == null) {
            return null;
        }
        return Float.valueOf(f9.floatValue() * 2.55f);
    }
}
