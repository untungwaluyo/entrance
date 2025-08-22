package l3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20416a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f20417b;

    public /* synthetic */ b(BottomAppBar bottomAppBar, int i6) {
        this.f20416a = i6;
        this.f20417b = bottomAppBar;
    }

    public void onAnimationEnd(Animator animator) {
        BottomAppBar bottomAppBar = this.f20417b;
        switch (this.f20416a) {
            case 1:
                int i6 = BottomAppBar.f13789J0;
                bottomAppBar.f13801W = null;
                return;
            case 2:
                int i9 = BottomAppBar.f13789J0;
                bottomAppBar.getClass();
                bottomAppBar.f13791B0 = false;
                bottomAppBar.f13802p0 = null;
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f20417b;
        switch (this.f20416a) {
            case 0:
                if (!bottomAppBar.f13791B0) {
                    bottomAppBar.H(bottomAppBar.f13803q0, bottomAppBar.f13792C0);
                    return;
                }
                return;
            case 1:
                int i6 = BottomAppBar.f13789J0;
                return;
            case 2:
                int i9 = BottomAppBar.f13789J0;
                bottomAppBar.getClass();
                return;
            default:
                bottomAppBar.f13797H0.onAnimationStart(animator);
                FloatingActionButton C2 = bottomAppBar.C();
                if (C2 != null) {
                    C2.setTranslationX(bottomAppBar.getFabTranslationX());
                    return;
                }
                return;
        }
    }
}
