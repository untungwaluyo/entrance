package I0;

import L7.f;
import L7.g;
import L7.h;
import Q2.e;
import V7.p;
import io.sentry.hints.i;
import java.util.concurrent.atomic.AtomicInteger;

public final class X implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final i f2248c = new i(4);

    /* renamed from: a  reason: collision with root package name */
    public final f f2249a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f2250b = new AtomicInteger(0);

    public X(f fVar) {
        this.f2249a = fVar;
    }

    public final h getKey() {
        return f2248c;
    }

    public final L7.i o(L7.i iVar) {
        return e.w(this, iVar);
    }

    public final L7.i r(h hVar) {
        return e.s(this, hVar);
    }

    public final g u(h hVar) {
        return e.f(this, hVar);
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }
}
