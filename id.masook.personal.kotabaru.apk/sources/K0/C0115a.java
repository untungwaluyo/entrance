package K0;

import L7.g;
import L7.h;
import L7.i;
import Q2.e;
import V7.p;
import kotlin.jvm.internal.k;
import z4.d;

/* renamed from: K0.a  reason: case insensitive filesystem */
public final class C0115a implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final d f3274b = new d(7);

    /* renamed from: a  reason: collision with root package name */
    public final x f3275a;

    public C0115a(x xVar) {
        k.f(xVar, "connectionWrapper");
        this.f3275a = xVar;
    }

    public final h getKey() {
        return f3274b;
    }

    public final i o(i iVar) {
        return e.w(this, iVar);
    }

    public final i r(h hVar) {
        return e.s(this, hVar);
    }

    public final g u(h hVar) {
        return e.f(this, hVar);
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }
}
