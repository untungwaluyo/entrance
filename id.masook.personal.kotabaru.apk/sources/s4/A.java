package S4;

import a5.C0263a;
import a5.b;

public final class A extends B {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f5285a;

    public A(B b9) {
        this.f5285a = b9;
    }

    public final Object b(C0263a aVar) {
        if (aVar.z0() != 9) {
            return this.f5285a.b(aVar);
        }
        aVar.v0();
        return null;
    }

    public final void c(b bVar, Object obj) {
        if (obj == null) {
            bVar.w();
        } else {
            this.f5285a.c(bVar, obj);
        }
    }

    public final String toString() {
        return "NullSafeTypeAdapter[" + this.f5285a + "]";
    }
}
