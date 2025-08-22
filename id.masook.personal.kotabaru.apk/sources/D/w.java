package d;

import I0.C0055l;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0320t;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import m6.k;

public final class w implements C0320t, b {

    /* renamed from: a  reason: collision with root package name */
    public final C0324x f15521a;

    /* renamed from: b  reason: collision with root package name */
    public final k f15522b;

    /* renamed from: c  reason: collision with root package name */
    public x f15523c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ y f15524d;

    public w(y yVar, C0324x xVar, k kVar) {
        kotlin.jvm.internal.k.f(kVar, "onBackPressedCallback");
        this.f15524d = yVar;
        this.f15521a = xVar;
        this.f15522b = kVar;
        xVar.a(this);
    }

    public final void a(C0322v vVar, C0315n nVar) {
        if (nVar == C0315n.ON_START) {
            y yVar = this.f15524d;
            yVar.getClass();
            k kVar = this.f15522b;
            kotlin.jvm.internal.k.f(kVar, "onBackPressedCallback");
            yVar.f15528b.addLast(kVar);
            x xVar = new x(yVar, kVar);
            kVar.f20605b.add(xVar);
            yVar.e();
            kVar.f20606c = new C0055l(0, yVar, y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 3);
            this.f15523c = xVar;
        } else if (nVar == C0315n.ON_STOP) {
            x xVar2 = this.f15523c;
            if (xVar2 != null) {
                xVar2.cancel();
            }
        } else if (nVar == C0315n.ON_DESTROY) {
            cancel();
        }
    }

    public final void cancel() {
        this.f15521a.f(this);
        this.f15522b.f20605b.remove(this);
        x xVar = this.f15523c;
        if (xVar != null) {
            xVar.cancel();
        }
        this.f15523c = null;
    }
}
