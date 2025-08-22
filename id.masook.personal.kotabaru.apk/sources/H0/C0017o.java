package H0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import d5.C0848a;
import java.util.ArrayList;

/* renamed from: H0.o  reason: case insensitive filesystem */
public final class C0017o extends V {

    /* renamed from: s  reason: collision with root package name */
    public static TimeInterpolator f1724s;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1725g;

    /* renamed from: h  reason: collision with root package name */
    public ArrayList f1726h;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f1727i;
    public ArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f1728k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList f1729l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f1730m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f1731n;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f1732o;

    /* renamed from: p  reason: collision with root package name */
    public ArrayList f1733p;

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f1734q;

    /* renamed from: r  reason: collision with root package name */
    public ArrayList f1735r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((o0) arrayList.get(size)).f1737a.animate().cancel();
        }
    }

    /* JADX WARNING: type inference failed for: r12v3, types: [H0.m, java.lang.Object] */
    public final boolean a(o0 o0Var, o0 o0Var2, U u9, U u10) {
        int i6;
        int i9;
        int i10 = u9.f1585a;
        int i11 = u9.f1586b;
        if (o0Var2.p()) {
            int i12 = u9.f1585a;
            i6 = u9.f1586b;
            i9 = i12;
        } else {
            i9 = u10.f1585a;
            i6 = u10.f1586b;
        }
        if (o0Var == o0Var2) {
            return g(o0Var, i10, i11, i9, i6);
        }
        View view = o0Var.f1737a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(o0Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(o0Var2);
        View view2 = o0Var2.f1737a;
        view2.setTranslationX((float) (-((int) (((float) (i9 - i10)) - translationX))));
        view2.setTranslationY((float) (-((int) (((float) (i6 - i11)) - translationY))));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f1728k;
        ? obj = new Object();
        obj.f1706a = o0Var;
        obj.f1707b = o0Var2;
        obj.f1708c = i10;
        obj.f1709d = i11;
        obj.f1710e = i9;
        obj.f1711f = i6;
        arrayList.add(obj);
        return true;
    }

    public final void d(o0 o0Var) {
        View view = o0Var.f1737a;
        view.animate().cancel();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((C0016n) arrayList.get(size)).f1712a == o0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(o0Var);
                arrayList.remove(size);
            }
        }
        j(this.f1728k, o0Var);
        if (this.f1726h.remove(o0Var)) {
            view.setAlpha(1.0f);
            c(o0Var);
        }
        if (this.f1727i.remove(o0Var)) {
            view.setAlpha(1.0f);
            c(o0Var);
        }
        ArrayList arrayList2 = this.f1731n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, o0Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f1730m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((C0016n) arrayList5.get(size4)).f1712a == o0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(o0Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f1729l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(o0Var)) {
                view.setAlpha(1.0f);
                c(o0Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f1734q.remove(o0Var);
        this.f1732o.remove(o0Var);
        this.f1735r.remove(o0Var);
        this.f1733p.remove(o0Var);
        i();
    }

    public final void e() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0016n nVar = (C0016n) arrayList.get(size);
            View view = nVar.f1712a.f1737a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(nVar.f1712a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f1726h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((o0) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f1727i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            o0 o0Var = (o0) arrayList3.get(size3);
            o0Var.f1737a.setAlpha(1.0f);
            c(o0Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f1728k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0015m mVar = (C0015m) arrayList4.get(size4);
            o0 o0Var2 = mVar.f1706a;
            if (o0Var2 != null) {
                k(mVar, o0Var2);
            }
            o0 o0Var3 = mVar.f1707b;
            if (o0Var3 != null) {
                k(mVar, o0Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f1730m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0016n nVar2 = (C0016n) arrayList6.get(size6);
                    View view2 = nVar2.f1712a.f1737a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(nVar2.f1712a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f1729l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    o0 o0Var4 = (o0) arrayList8.get(size8);
                    o0Var4.f1737a.setAlpha(1.0f);
                    c(o0Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f1731n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0015m mVar2 = (C0015m) arrayList10.get(size10);
                    o0 o0Var5 = mVar2.f1706a;
                    if (o0Var5 != null) {
                        k(mVar2, o0Var5);
                    }
                    o0 o0Var6 = mVar2.f1707b;
                    if (o0Var6 != null) {
                        k(mVar2, o0Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f1734q);
            h(this.f1733p);
            h(this.f1732o);
            h(this.f1735r);
            ArrayList arrayList11 = this.f1588b;
            int size11 = arrayList11.size();
            for (int i6 = 0; i6 < size11; i6++) {
                ((C0848a) arrayList11.get(i6)).a();
            }
            arrayList11.clear();
        }
    }

    public final boolean f() {
        if (!this.f1727i.isEmpty() || !this.f1728k.isEmpty() || !this.j.isEmpty() || !this.f1726h.isEmpty() || !this.f1733p.isEmpty() || !this.f1734q.isEmpty() || !this.f1732o.isEmpty() || !this.f1735r.isEmpty() || !this.f1730m.isEmpty() || !this.f1729l.isEmpty() || !this.f1731n.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [H0.n, java.lang.Object] */
    public final boolean g(o0 o0Var, int i6, int i9, int i10, int i11) {
        View view = o0Var.f1737a;
        int translationX = i6 + ((int) view.getTranslationX());
        int translationY = i9 + ((int) o0Var.f1737a.getTranslationY());
        l(o0Var);
        int i12 = i10 - translationX;
        int i13 = i11 - translationY;
        if (i12 == 0 && i13 == 0) {
            c(o0Var);
            return false;
        }
        if (i12 != 0) {
            view.setTranslationX((float) (-i12));
        }
        if (i13 != 0) {
            view.setTranslationY((float) (-i13));
        }
        ArrayList arrayList = this.j;
        ? obj = new Object();
        obj.f1712a = o0Var;
        obj.f1713b = translationX;
        obj.f1714c = translationY;
        obj.f1715d = i10;
        obj.f1716e = i11;
        arrayList.add(obj);
        return true;
    }

    public final void i() {
        if (!f()) {
            ArrayList arrayList = this.f1588b;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((C0848a) arrayList.get(i6)).a();
            }
            arrayList.clear();
        }
    }

    public final void j(ArrayList arrayList, o0 o0Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0015m mVar = (C0015m) arrayList.get(size);
            if (k(mVar, o0Var) && mVar.f1706a == null && mVar.f1707b == null) {
                arrayList.remove(mVar);
            }
        }
    }

    public final boolean k(C0015m mVar, o0 o0Var) {
        if (mVar.f1707b == o0Var) {
            mVar.f1707b = null;
        } else if (mVar.f1706a != o0Var) {
            return false;
        } else {
            mVar.f1706a = null;
        }
        o0Var.f1737a.setAlpha(1.0f);
        View view = o0Var.f1737a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(o0Var);
        return true;
    }

    public final void l(o0 o0Var) {
        if (f1724s == null) {
            f1724s = new ValueAnimator().getInterpolator();
        }
        o0Var.f1737a.animate().setInterpolator(f1724s);
        d(o0Var);
    }
}
