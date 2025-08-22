package n0;

import android.util.SparseArray;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray f20769a;

    /* renamed from: b  reason: collision with root package name */
    public s f20770b;

    public p(int i6) {
        this.f20769a = new SparseArray(i6);
    }

    public final void a(s sVar, int i6, int i9) {
        p pVar;
        int a3 = sVar.a(i6);
        SparseArray sparseArray = this.f20769a;
        if (sparseArray == null) {
            pVar = null;
        } else {
            pVar = (p) sparseArray.get(a3);
        }
        if (pVar == null) {
            pVar = new p(1);
            sparseArray.put(sVar.a(i6), pVar);
        }
        if (i9 > i6) {
            pVar.a(sVar, i6 + 1, i9);
        } else {
            pVar.f20770b = sVar;
        }
    }
}
