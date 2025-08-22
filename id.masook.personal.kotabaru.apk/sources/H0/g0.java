package H0;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import c5.C0459a;
import d5.C0850c;
import java.util.ArrayList;
import me.relex.circleindicator.CircleIndicator2;

public final class g0 extends Q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1662a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1663b;

    public /* synthetic */ g0(Object obj, int i6) {
        this.f1662a = i6;
        this.f1663b = obj;
    }

    public final void a() {
        int i6;
        int i9;
        View view;
        switch (this.f1662a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f1663b;
                recyclerView.k((String) null);
                recyclerView.v0.f1693f = true;
                recyclerView.X(true);
                if (!recyclerView.f7760e.h()) {
                    recyclerView.requestLayout();
                    return;
                }
                return;
            case 1:
                ((C0850c) this.f1663b).f15708k = true;
                return;
            default:
                CircleIndicator2 circleIndicator2 = (CircleIndicator2) this.f1663b;
                RecyclerView recyclerView2 = circleIndicator2.f20669k;
                if (recyclerView2 != null) {
                    O adapter = recyclerView2.getAdapter();
                    int i10 = 0;
                    if (adapter != null) {
                        i6 = adapter.a();
                    } else {
                        i6 = 0;
                    }
                    if (i6 != circleIndicator2.getChildCount()) {
                        View view2 = null;
                        int i11 = -1;
                        if (circleIndicator2.j < i6) {
                            Y layoutManager = circleIndicator2.f20669k.getLayoutManager();
                            if (layoutManager != null) {
                                L l5 = circleIndicator2.f20670l;
                                l5.getClass();
                                if (layoutManager.e()) {
                                    view = L.d(layoutManager, l5.f(layoutManager));
                                } else if (layoutManager.d()) {
                                    view = L.d(layoutManager, l5.e(layoutManager));
                                } else {
                                    view = null;
                                }
                                if (view != null) {
                                    i9 = Y.G(view);
                                    circleIndicator2.j = i9;
                                }
                            }
                            i9 = -1;
                            circleIndicator2.j = i9;
                        } else {
                            circleIndicator2.j = -1;
                        }
                        O adapter2 = circleIndicator2.f20669k.getAdapter();
                        if (adapter2 != null) {
                            i10 = adapter2.a();
                        }
                        Y layoutManager2 = circleIndicator2.f20669k.getLayoutManager();
                        if (layoutManager2 != null) {
                            L l7 = circleIndicator2.f20670l;
                            l7.getClass();
                            if (layoutManager2.e()) {
                                view2 = L.d(layoutManager2, l7.f(layoutManager2));
                            } else if (layoutManager2.d()) {
                                view2 = L.d(layoutManager2, l7.e(layoutManager2));
                            }
                            if (view2 != null) {
                                i11 = Y.G(view2);
                            }
                        }
                        circleIndicator2.a(i10, i11);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public void b() {
        switch (this.f1662a) {
            case 2:
                a();
                return;
            default:
                return;
        }
    }

    public void c(int i6, int i9, C0459a aVar) {
        switch (this.f1662a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f1663b;
                recyclerView.k((String) null);
                C0004b bVar = recyclerView.f7760e;
                if (i9 < 1) {
                    bVar.getClass();
                    return;
                }
                ArrayList arrayList = (ArrayList) bVar.f1621c;
                arrayList.add(bVar.i(4, i6, i9, aVar));
                bVar.f1619a |= 4;
                if (arrayList.size() == 1) {
                    g();
                    return;
                }
                return;
            case 2:
                a();
                a();
                return;
            default:
                super.c(i6, i9, aVar);
                return;
        }
    }

    public void d(int i6, int i9) {
        switch (this.f1662a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f1663b;
                recyclerView.k((String) null);
                C0004b bVar = recyclerView.f7760e;
                if (i9 < 1) {
                    bVar.getClass();
                    return;
                }
                ArrayList arrayList = (ArrayList) bVar.f1621c;
                arrayList.add(bVar.i(1, i6, i9, (C0459a) null));
                bVar.f1619a |= 1;
                if (arrayList.size() == 1) {
                    g();
                    return;
                }
                return;
            case 2:
                a();
                return;
            default:
                return;
        }
    }

    public void e(int i6, int i9) {
        switch (this.f1662a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f1663b;
                recyclerView.k((String) null);
                C0004b bVar = recyclerView.f7760e;
                bVar.getClass();
                if (i6 != i9) {
                    ArrayList arrayList = (ArrayList) bVar.f1621c;
                    arrayList.add(bVar.i(8, i6, i9, (C0459a) null));
                    bVar.f1619a |= 8;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                a();
                return;
            default:
                return;
        }
    }

    public void f(int i6, int i9) {
        switch (this.f1662a) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) this.f1663b;
                recyclerView.k((String) null);
                C0004b bVar = recyclerView.f7760e;
                if (i9 < 1) {
                    bVar.getClass();
                    return;
                }
                ArrayList arrayList = (ArrayList) bVar.f1621c;
                arrayList.add(bVar.i(2, i6, i9, (C0459a) null));
                bVar.f1619a |= 2;
                if (arrayList.size() == 1) {
                    g();
                    return;
                }
                return;
            case 2:
                a();
                return;
            default:
                return;
        }
    }

    public void g() {
        boolean z9 = RecyclerView.f7715T0;
        RecyclerView recyclerView = (RecyclerView) this.f1663b;
        if (!z9 || !recyclerView.f7778t || !recyclerView.f7776s) {
            recyclerView.f7720A = true;
            recyclerView.requestLayout();
            return;
        }
        ViewCompat.U(recyclerView, recyclerView.f7764i);
    }
}
