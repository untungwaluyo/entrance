package V4;

import A1.c;
import S4.B;
import S4.z;
import a5.C0263a;
import a5.b;
import z.e;

/* renamed from: V4.p  reason: case insensitive filesystem */
public final class C0234p extends B {

    /* renamed from: b  reason: collision with root package name */
    public static final C0233o f6061b = new C0233o(new C0234p(z.f5327b), 0);

    /* renamed from: a  reason: collision with root package name */
    public final z f6062a;

    public C0234p(z zVar) {
        this.f6062a = zVar;
    }

    public final Object b(C0263a aVar) {
        int z0 = aVar.z0();
        int d9 = e.d(z0);
        if (d9 == 5 || d9 == 6) {
            return this.f6062a.a(aVar);
        }
        if (d9 == 8) {
            aVar.v0();
            return null;
        }
        throw new RuntimeException("Expecting number, got: " + c.t(z0) + "; at path " + aVar.w(false));
    }

    public final void c(b bVar, Object obj) {
        bVar.s0((Number) obj);
    }
}
