package p;

import android.view.View;
import o.i;
import o.k;

/* renamed from: p.h  reason: case insensitive filesystem */
public final class C1527h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final C1523f f21805a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1533k f21806b;

    public C1527h(C1533k kVar, C1523f fVar) {
        this.f21806b = kVar;
        this.f21805a = fVar;
    }

    public final void run() {
        i iVar;
        C1533k kVar = this.f21806b;
        k kVar2 = kVar.f21825c;
        if (!(kVar2 == null || (iVar = kVar2.f21062e) == null)) {
            iVar.v(kVar2);
        }
        View view = (View) kVar.f21830h;
        if (!(view == null || view.getWindowToken() == null)) {
            C1523f fVar = this.f21805a;
            if (!fVar.b()) {
                if (fVar.f21126e != null) {
                    fVar.d(0, 0, false, false);
                }
            }
            kVar.f21841t = fVar;
        }
        kVar.f21843v = null;
    }
}
