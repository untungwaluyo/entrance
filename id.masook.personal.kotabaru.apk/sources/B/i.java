package B;

import C.o;
import java.util.ArrayList;

public abstract class i extends d {

    /* renamed from: q0  reason: collision with root package name */
    public d[] f328q0 = new d[4];

    /* renamed from: r0  reason: collision with root package name */
    public int f329r0 = 0;

    public final void R(int i6, o oVar, ArrayList arrayList) {
        for (int i9 = 0; i9 < this.f329r0; i9++) {
            d dVar = this.f328q0[i9];
            ArrayList arrayList2 = oVar.f496a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i10 = 0; i10 < this.f329r0; i10++) {
            C.i.b(this.f328q0[i10], i6, arrayList, oVar);
        }
    }

    public void S() {
    }
}
