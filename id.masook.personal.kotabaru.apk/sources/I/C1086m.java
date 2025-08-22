package i;

import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* renamed from: i.m  reason: case insensitive filesystem */
public final class C1086m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17328a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1097x f17329b;

    public /* synthetic */ C1086m(C1097x xVar, int i6) {
        this.f17328a = i6;
        this.f17329b = xVar;
    }

    public final void run() {
        boolean z9;
        ViewGroup viewGroup;
        switch (this.f17328a) {
            case 0:
                C1097x xVar = this.f17329b;
                if ((xVar.f17387Z & 1) != 0) {
                    xVar.t(0);
                }
                if ((xVar.f17387Z & 4096) != 0) {
                    xVar.t(108);
                }
                xVar.f17386Y = false;
                xVar.f17387Z = 0;
                return;
            default:
                C1097x xVar2 = this.f17329b;
                xVar2.f17406w.showAtLocation(xVar2.f17405v, 55, 0, 0);
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = xVar2.f17407y;
                if (viewPropertyAnimatorCompat != null) {
                    viewPropertyAnimatorCompat.b();
                }
                if (!xVar2.f17408z || (viewGroup = xVar2.f17363A) == null || !viewGroup.isLaidOut()) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (z9) {
                    xVar2.f17405v.setAlpha(0.0f);
                    ViewPropertyAnimatorCompat a3 = ViewCompat.b(xVar2.f17405v).a(1.0f);
                    xVar2.f17407y = a3;
                    a3.f(new C1087n(this, 0));
                    return;
                }
                xVar2.f17405v.setAlpha(1.0f);
                xVar2.f17405v.setVisibility(0);
                return;
        }
    }
}
