package R8;

import L7.d;
import M7.a;
import c1.K;
import f8.C0952h;
import q8.C1642h;
import y1.C1867d;

/* renamed from: R8.n  reason: case insensitive filesystem */
public final class C0178n extends C0180p {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5191d;

    /* renamed from: e  reason: collision with root package name */
    public final C0170f f5192e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0178n(O o5, C1642h hVar, C0175k kVar, C0170f fVar, int i6) {
        super(o5, hVar, kVar);
        this.f5191d = i6;
        this.f5192e = fVar;
    }

    public final Object a(C0187x xVar, Object[] objArr) {
        switch (this.f5191d) {
            case 0:
                return this.f5192e.h(xVar);
            default:
                C0168d dVar = (C0168d) this.f5192e.h(xVar);
                d dVar2 = objArr[objArr.length - 1];
                try {
                    C0952h hVar = new C0952h(1, K.p(dVar2));
                    hVar.u();
                    hVar.w(new r(dVar, 2));
                    dVar.n0(new C1867d(hVar, 12));
                    return hVar.t();
                } catch (Exception e9) {
                    X.r(e9, dVar2);
                    return a.f4149a;
                }
        }
    }
}
