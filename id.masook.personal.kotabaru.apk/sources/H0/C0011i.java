package H0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: H0.i  reason: case insensitive filesystem */
public final class C0011i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1668a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f1669b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0017o f1670c;

    public /* synthetic */ C0011i(C0017o oVar, ArrayList arrayList, int i6) {
        this.f1668a = i6;
        this.f1670c = oVar;
        this.f1669b = arrayList;
    }

    public final void run() {
        View view;
        View view2;
        Iterator it;
        switch (this.f1668a) {
            case 0:
                ArrayList arrayList = this.f1669b;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C0017o oVar = this.f1670c;
                    if (hasNext) {
                        C0016n nVar = (C0016n) it2.next();
                        o0 o0Var = nVar.f1712a;
                        oVar.getClass();
                        View view3 = o0Var.f1737a;
                        int i6 = nVar.f1715d - nVar.f1713b;
                        int i9 = nVar.f1716e - nVar.f1714c;
                        if (i6 != 0) {
                            view3.animate().translationX(0.0f);
                        }
                        if (i9 != 0) {
                            view3.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view3.animate();
                        oVar.f1733p.add(o0Var);
                        animate.setDuration(oVar.f1591e).setListener(new C0013k(oVar, o0Var, i6, view3, i9, animate)).start();
                    } else {
                        arrayList.clear();
                        oVar.f1730m.remove(arrayList);
                        return;
                    }
                }
            case 1:
                ArrayList arrayList2 = this.f1669b;
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it3.hasNext();
                    C0017o oVar2 = this.f1670c;
                    if (hasNext2) {
                        C0015m mVar = (C0015m) it3.next();
                        oVar2.getClass();
                        o0 o0Var2 = mVar.f1706a;
                        if (o0Var2 == null) {
                            view = null;
                        } else {
                            view = o0Var2.f1737a;
                        }
                        o0 o0Var3 = mVar.f1707b;
                        if (o0Var3 != null) {
                            view2 = o0Var3.f1737a;
                        } else {
                            view2 = null;
                        }
                        ArrayList arrayList3 = oVar2.f1735r;
                        long j = oVar2.f1592f;
                        if (view != null) {
                            ViewPropertyAnimator duration = view.animate().setDuration(j);
                            arrayList3.add(mVar.f1706a);
                            duration.translationX((float) (mVar.f1710e - mVar.f1708c));
                            duration.translationY((float) (mVar.f1711f - mVar.f1709d));
                            C0014l lVar = r4;
                            it = it3;
                            C0014l lVar2 = new C0014l(oVar2, mVar, duration, view, 0);
                            duration.alpha(0.0f).setListener(lVar).start();
                        } else {
                            it = it3;
                        }
                        if (view2 != null) {
                            ViewPropertyAnimator animate2 = view2.animate();
                            arrayList3.add(mVar.f1707b);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new C0014l(oVar2, mVar, animate2, view2, 1)).start();
                        }
                        it3 = it;
                    } else {
                        arrayList2.clear();
                        oVar2.f1731n.remove(arrayList2);
                        return;
                    }
                }
            default:
                ArrayList arrayList4 = this.f1669b;
                Iterator it4 = arrayList4.iterator();
                while (true) {
                    boolean hasNext3 = it4.hasNext();
                    C0017o oVar3 = this.f1670c;
                    if (hasNext3) {
                        o0 o0Var4 = (o0) it4.next();
                        oVar3.getClass();
                        View view4 = o0Var4.f1737a;
                        ViewPropertyAnimator animate3 = view4.animate();
                        oVar3.f1732o.add(o0Var4);
                        animate3.alpha(1.0f).setDuration(oVar3.f1589c).setListener(new C0012j(oVar3, o0Var4, view4, animate3)).start();
                    } else {
                        arrayList4.clear();
                        oVar3.f1729l.remove(arrayList4);
                        return;
                    }
                }
        }
    }
}
