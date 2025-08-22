package W1;

import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.C0321u;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.H;
import d2.m;
import java.util.HashSet;
import java.util.Iterator;

public final class h implements g, C0321u {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f6163a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public final C0324x f6164b;

    public h(C0324x xVar) {
        this.f6164b = xVar;
        xVar.a(this);
    }

    public final void b(i iVar) {
        this.f6163a.remove(iVar);
    }

    public final void d(i iVar) {
        this.f6163a.add(iVar);
        C0316o oVar = this.f6164b.f7642d;
        if (oVar == C0316o.f7626a) {
            iVar.d();
        } else if (oVar.compareTo(C0316o.f7629d) >= 0) {
            iVar.c();
        } else {
            iVar.a();
        }
    }

    @H(C0315n.ON_DESTROY)
    public void onDestroy(C0322v vVar) {
        Iterator it = m.e(this.f6163a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).d();
        }
        vVar.h().f(this);
    }

    @H(C0315n.ON_START)
    public void onStart(C0322v vVar) {
        Iterator it = m.e(this.f6163a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).c();
        }
    }

    @H(C0315n.ON_STOP)
    public void onStop(C0322v vVar) {
        Iterator it = m.e(this.f6163a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).a();
        }
    }
}
