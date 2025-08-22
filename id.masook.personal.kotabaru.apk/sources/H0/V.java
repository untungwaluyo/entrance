package H0;

import C.c;
import L8.h;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;
import y1.C1868e;

public abstract class V {

    /* renamed from: a  reason: collision with root package name */
    public C1868e f1587a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f1588b;

    /* renamed from: c  reason: collision with root package name */
    public long f1589c;

    /* renamed from: d  reason: collision with root package name */
    public long f1590d;

    /* renamed from: e  reason: collision with root package name */
    public long f1591e;

    /* renamed from: f  reason: collision with root package name */
    public long f1592f;

    public static void b(o0 o0Var) {
        RecyclerView recyclerView;
        int i6 = o0Var.j;
        if (!o0Var.g() && (i6 & 4) == 0 && (recyclerView = o0Var.f1753r) != null) {
            recyclerView.I(o0Var);
        }
    }

    public abstract boolean a(o0 o0Var, o0 o0Var2, U u9, U u10);

    public final void c(o0 o0Var) {
        C1868e eVar = this.f1587a;
        if (eVar != null) {
            boolean z9 = true;
            o0Var.o(true);
            if (o0Var.f1744h != null && o0Var.f1745i == null) {
                o0Var.f1744h = null;
            }
            o0Var.f1745i = null;
            if ((o0Var.j & 16) == 0) {
                RecyclerView recyclerView = (RecyclerView) eVar.f24377b;
                recyclerView.i0();
                c cVar = recyclerView.f7761f;
                h hVar = (h) cVar.f464c;
                View view = o0Var.f1737a;
                int indexOfChild = ((RecyclerView) hVar.f3856b).indexOfChild(view);
                if (indexOfChild == -1) {
                    cVar.E(view);
                } else {
                    C0010h hVar2 = (C0010h) cVar.f465d;
                    if (hVar2.d(indexOfChild)) {
                        hVar2.f(indexOfChild);
                        cVar.E(view);
                        hVar.D(indexOfChild);
                    } else {
                        z9 = false;
                    }
                }
                if (z9) {
                    o0 L9 = RecyclerView.L(view);
                    e0 e0Var = recyclerView.f7758c;
                    e0Var.l(L9);
                    e0Var.i(L9);
                    if (RecyclerView.f7711P0) {
                        Objects.toString(view);
                        recyclerView.toString();
                    }
                }
                recyclerView.j0(!z9);
                if (!z9 && o0Var.k()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public abstract void d(o0 o0Var);

    public abstract void e();

    public abstract boolean f();
}
