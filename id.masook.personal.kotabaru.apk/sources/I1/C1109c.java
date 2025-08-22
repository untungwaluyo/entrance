package i1;

import L7.d;
import L7.j;
import c1.C0436e;
import i8.C1132c;
import j1.C1280f;
import kotlin.jvm.internal.k;
import l1.q;

/* renamed from: i1.c  reason: case insensitive filesystem */
public abstract class C1109c implements e {

    /* renamed from: a  reason: collision with root package name */
    public final C1280f f17418a;

    public C1109c(C1280f fVar) {
        k.f(fVar, "tracker");
        this.f17418a = fVar;
    }

    public final C1132c a(C0436e eVar) {
        k.f(eVar, "constraints");
        return new C1132c(new C1108b(this, (d) null), j.f3822a, -2, h8.d.f17158a);
    }

    public final boolean c(q qVar) {
        if (!b(qVar) || !e(this.f17418a.a())) {
            return false;
        }
        return true;
    }

    public abstract int d();

    public abstract boolean e(Object obj);
}
