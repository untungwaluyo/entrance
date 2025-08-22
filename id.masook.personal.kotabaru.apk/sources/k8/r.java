package k8;

import L7.i;
import N7.d;
import c1.K;
import f8.C0945a;
import f8.C0966w;

public class r extends C0945a implements d {

    /* renamed from: d  reason: collision with root package name */
    public final L7.d f20304d;

    public r(L7.d dVar, i iVar) {
        super(iVar, true);
        this.f20304d = dVar;
    }

    public final boolean Q() {
        return true;
    }

    public final d e() {
        L7.d dVar = this.f20304d;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public void v(Object obj) {
        C1375b.h(K.p(this.f20304d), C0966w.s(obj));
    }

    public void x(Object obj) {
        this.f20304d.h(C0966w.s(obj));
    }

    public void h0() {
    }
}
