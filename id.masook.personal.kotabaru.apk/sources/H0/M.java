package H0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

public final class M implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1579a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1580b;

    public /* synthetic */ M(RecyclerView recyclerView, int i6) {
        this.f1579a = i6;
        this.f1580b = recyclerView;
    }

    public final void run() {
        boolean z9;
        long j;
        switch (this.f1579a) {
            case 0:
                RecyclerView recyclerView = this.f1580b;
                if (recyclerView.f7780u && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.f7776s) {
                        recyclerView.requestLayout();
                        return;
                    } else if (recyclerView.x) {
                        recyclerView.f7783w = true;
                        return;
                    } else {
                        recyclerView.p();
                        return;
                    }
                } else {
                    return;
                }
            default:
                RecyclerView recyclerView2 = this.f1580b;
                V v9 = recyclerView2.f7742L;
                if (v9 != null) {
                    C0017o oVar = (C0017o) v9;
                    ArrayList arrayList = oVar.f1726h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = oVar.j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = oVar.f1728k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = oVar.f1727i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            long j5 = oVar.f1590d;
                            if (hasNext) {
                                o0 o0Var = (o0) it.next();
                                View view = o0Var.f1737a;
                                Iterator it2 = it;
                                ViewPropertyAnimator animate = view.animate();
                                oVar.f1734q.add(o0Var);
                                animate.setDuration(j5).alpha(0.0f).setListener(new C0012j(oVar, o0Var, animate, view)).start();
                                it = it2;
                            } else {
                                arrayList.clear();
                                if (!isEmpty2) {
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    oVar.f1730m.add(arrayList5);
                                    arrayList2.clear();
                                    C0011i iVar = new C0011i(oVar, arrayList5, 0);
                                    if (!isEmpty) {
                                        ViewCompat.V(((C0016n) arrayList5.get(0)).f1712a.f1737a, iVar, j5);
                                    } else {
                                        iVar.run();
                                    }
                                }
                                if (!isEmpty3) {
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    oVar.f1731n.add(arrayList6);
                                    arrayList3.clear();
                                    C0011i iVar2 = new C0011i(oVar, arrayList6, 1);
                                    if (!isEmpty) {
                                        ViewCompat.V(((C0015m) arrayList6.get(0)).f1706a.f1737a, iVar2, j5);
                                    } else {
                                        iVar2.run();
                                    }
                                }
                                if (!isEmpty4) {
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    oVar.f1729l.add(arrayList7);
                                    arrayList4.clear();
                                    C0011i iVar3 = new C0011i(oVar, arrayList7, 2);
                                    if (!isEmpty || !isEmpty2 || !isEmpty3) {
                                        long j9 = 0;
                                        if (isEmpty) {
                                            j5 = 0;
                                        }
                                        if (!isEmpty2) {
                                            j = oVar.f1591e;
                                        } else {
                                            j = 0;
                                        }
                                        if (!isEmpty3) {
                                            j9 = oVar.f1592f;
                                        }
                                        z9 = false;
                                        ViewCompat.V(((o0) arrayList7.get(0)).f1737a, iVar3, Math.max(j, j9) + j5);
                                        recyclerView2.f7723B0 = z9;
                                        return;
                                    }
                                    iVar3.run();
                                }
                            }
                        }
                    }
                }
                z9 = false;
                recyclerView2.f7723B0 = z9;
                return;
        }
    }
}
