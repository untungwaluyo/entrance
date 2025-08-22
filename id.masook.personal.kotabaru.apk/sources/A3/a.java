package A3;

import K3.k;
import M.b;
import V.Q;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import h3.C1041a;
import i.C1073J;
import i.C1096w;
import p1.C1572a;
import p1.u;
import x1.c;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f28a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f29b;

    public /* synthetic */ a(Q q5, View view) {
        this.f28a = 2;
        this.f29b = q5;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f28a) {
            case 0:
                ((DrawerLayout) this.f29b).setScrimColor(b.d(-1728053248, C1041a.c(valueAnimator.getAnimatedFraction(), c.f33a, 0)));
                return;
            case 1:
                k kVar = (k) this.f29b;
                kVar.getClass();
                kVar.f3479d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ((View) ((C1073J) ((C1096w) ((Q) this.f29b)).f17359b).f17255e.getParent()).invalidate();
                return;
            default:
                u uVar = (u) this.f29b;
                C1572a aVar = uVar.f22061L;
                if (aVar == null) {
                    aVar = C1572a.f21978a;
                }
                if (aVar == C1572a.f21979b) {
                    uVar.invalidateSelf();
                    return;
                }
                c cVar = uVar.f22080o;
                if (cVar != null) {
                    cVar.r(uVar.f22068b.a());
                    return;
                }
                return;
        }
    }

    public /* synthetic */ a(Object obj, int i6) {
        this.f28a = i6;
        this.f29b = obj;
    }
}
