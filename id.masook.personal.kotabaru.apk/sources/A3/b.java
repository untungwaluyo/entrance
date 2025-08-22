package A3;

import V.V;
import V.Z;
import V7.a;
import X0.n;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;
import u.e;

public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f30a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f31b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f32c;

    public /* synthetic */ b(Object obj, Object obj2, int i6) {
        this.f30a = i6;
        this.f31b = obj;
        this.f32c = obj2;
    }

    /* JADX WARNING: type inference failed for: r3v11, types: [V7.a, kotlin.jvm.internal.i] */
    public final void onAnimationEnd(Animator animator) {
        switch (this.f30a) {
            case 0:
                DrawerLayout drawerLayout = (DrawerLayout) this.f31b;
                drawerLayout.c((NavigationView) this.f32c, false);
                drawerLayout.setScrimColor(-1728053248);
                return;
            case 1:
                Z z9 = (Z) this.f31b;
                z9.f5820a.d(1.0f);
                V.e((View) this.f32c, z9);
                return;
            case 2:
                ((e) this.f31b).remove(animator);
                ((n) this.f32c).f6347n.remove(animator);
                return;
            case 3:
                k.f(animator, "animation");
                ((a) this.f31b).invoke();
                ((AnimatorSet) this.f32c).removeListener(this);
                return;
            default:
                k.f(animator, "animation");
                ((i) this.f31b).invoke();
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [V7.a, kotlin.jvm.internal.i] */
    public void onAnimationStart(Animator animator) {
        switch (this.f30a) {
            case 2:
                ((n) this.f32c).f6347n.add(animator);
                return;
            case 4:
                k.f(animator, "animation");
                ((i) this.f32c).invoke();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public b(a aVar, a aVar2) {
        this.f30a = 4;
        this.f31b = (i) aVar;
        this.f32c = (i) aVar2;
    }

    public b(n nVar, e eVar) {
        this.f30a = 2;
        this.f32c = nVar;
        this.f31b = eVar;
    }
}
