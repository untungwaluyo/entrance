package A3;

import X0.C0244a;
import X0.r;
import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import j3.C1288a;
import j3.C1289b;
import m3.b;
import o.C;
import o.k;
import o.m;
import o.w;
import y3.u;

public final class o implements w {

    /* renamed from: a  reason: collision with root package name */
    public b f112a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f113b;

    /* renamed from: c  reason: collision with root package name */
    public int f114c;

    public final void d(Parcelable parcelable) {
        SparseArray sparseArray;
        C1288a aVar;
        if (parcelable instanceof n) {
            b bVar = this.f112a;
            n nVar = (n) parcelable;
            int i6 = nVar.f110a;
            int size = bVar.f84E.f21063f.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    break;
                }
                MenuItem item = bVar.f84E.getItem(i9);
                if (i6 == item.getItemId()) {
                    bVar.f91g = i6;
                    bVar.f92h = i9;
                    item.setChecked(true);
                    break;
                }
                i9++;
            }
            Context context = this.f112a.getContext();
            u uVar = nVar.f111b;
            SparseArray sparseArray2 = new SparseArray(uVar.size());
            for (int i10 = 0; i10 < uVar.size(); i10++) {
                int keyAt = uVar.keyAt(i10);
                C1289b bVar2 = (C1289b) uVar.valueAt(i10);
                if (bVar2 != null) {
                    aVar = new C1288a(context, bVar2);
                } else {
                    aVar = null;
                }
                sparseArray2.put(keyAt, aVar);
            }
            b bVar3 = this.f112a;
            bVar3.getClass();
            int i11 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = bVar3.f102s;
                if (i11 >= size2) {
                    break;
                }
                int keyAt2 = sparseArray2.keyAt(i11);
                if (sparseArray.indexOfKey(keyAt2) < 0) {
                    sparseArray.append(keyAt2, (C1288a) sparseArray2.get(keyAt2));
                }
                i11++;
            }
            i[] iVarArr = bVar3.f90f;
            if (iVarArr != null) {
                for (i iVar : iVarArr) {
                    C1288a aVar2 = (C1288a) sparseArray.get(iVar.getId());
                    if (aVar2 != null) {
                        iVar.setBadge(aVar2);
                    }
                }
            }
        }
    }

    public final void e(boolean z9) {
        boolean z10;
        C0244a aVar;
        if (!this.f113b) {
            if (z9) {
                this.f112a.a();
                return;
            }
            b bVar = this.f112a;
            k kVar = bVar.f84E;
            if (kVar != null && bVar.f90f != null) {
                int size = kVar.f21063f.size();
                if (size != bVar.f90f.length) {
                    bVar.a();
                    return;
                }
                int i6 = bVar.f91g;
                for (int i9 = 0; i9 < size; i9++) {
                    MenuItem item = bVar.f84E.getItem(i9);
                    if (item.isChecked()) {
                        bVar.f91g = item.getItemId();
                        bVar.f92h = i9;
                    }
                }
                if (!(i6 == bVar.f91g || (aVar = bVar.f85a) == null)) {
                    r.a(bVar, aVar);
                }
                int i10 = bVar.f89e;
                int size2 = bVar.f84E.l().size();
                if (i10 != -1 ? i10 != 0 : size2 <= 3) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                for (int i11 = 0; i11 < size; i11++) {
                    bVar.f83D.f113b = true;
                    bVar.f90f[i11].setLabelVisibilityMode(bVar.f89e);
                    bVar.f90f[i11].setShifting(z10);
                    bVar.f90f[i11].a((m) bVar.f84E.getItem(i11));
                    bVar.f83D.f113b = false;
                }
            }
        }
    }

    public final boolean g(m mVar) {
        return false;
    }

    public final int getId() {
        return this.f114c;
    }

    public final void i(Context context, k kVar) {
        this.f112a.f84E = kVar;
    }

    public final boolean j() {
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, java.lang.Object, A3.n] */
    /* JADX WARNING: type inference failed for: r2v0, types: [android.util.SparseArray, y3.u] */
    public final Parcelable k() {
        C1289b bVar;
        ? obj = new Object();
        obj.f110a = this.f112a.getSelectedItemId();
        SparseArray<C1288a> badgeDrawables = this.f112a.getBadgeDrawables();
        ? sparseArray = new SparseArray();
        for (int i6 = 0; i6 < badgeDrawables.size(); i6++) {
            int keyAt = badgeDrawables.keyAt(i6);
            C1288a valueAt = badgeDrawables.valueAt(i6);
            if (valueAt != null) {
                bVar = valueAt.f19620e.f19656a;
            } else {
                bVar = null;
            }
            sparseArray.put(keyAt, bVar);
        }
        obj.f111b = sparseArray;
        return obj;
    }

    public final boolean l(C c9) {
        return false;
    }

    public final boolean m(m mVar) {
        return false;
    }

    public final void b(k kVar, boolean z9) {
    }
}
