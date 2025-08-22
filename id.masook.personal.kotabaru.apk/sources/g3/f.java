package G3;

import H5.a;
import K3.k;
import V.P;
import X0.n;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import g6.V;
import h2.C1039b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1420a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1421b;

    public /* synthetic */ f(Object obj, int i6) {
        this.f1420a = i6;
        this.f1421b = obj;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.f1420a) {
            case 4:
                ((P) this.f1421b).b();
                return;
            case 11:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1421b;
                actionBarOverlayLayout.f6927w = null;
                actionBarOverlayLayout.j = false;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public void onAnimationEnd(Animator animator) {
        switch (this.f1420a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1421b;
                sideSheetBehavior.w(5);
                WeakReference weakReference = sideSheetBehavior.f14126p;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) sideSheetBehavior.f14126p.get()).requestLayout();
                    return;
                }
                return;
            case 1:
                ((a) this.f1421b).setVisibility(4);
                return;
            case 2:
                k kVar = (k) this.f1421b;
                kVar.q();
                kVar.f3446r.start();
                return;
            case 3:
                ((ExpandableTransformationBehavior) this.f1421b).f14298b = null;
                return;
            case 4:
                ((P) this.f1421b).a();
                return;
            case 5:
                kotlin.jvm.internal.k.f(animator, "animation");
                ((LinearLayoutCompat) this.f1421b).setVisibility(8);
                return;
            case 6:
                ((n) this.f1421b).l();
                animator.removeListener(this);
                return;
            case 7:
                AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) this.f1421b;
                ArrayList arrayList = new ArrayList(animatedVectorDrawableCompat.f7817e);
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((Animatable2Compat$AnimationCallback) arrayList.get(i6)).onAnimationEnd(animatedVectorDrawableCompat);
                }
                return;
            case 9:
                ((HideBottomViewOnScrollBehavior) this.f1421b).f13781i = null;
                return;
            case 10:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1421b;
                bottomSheetBehavior.I(5);
                WeakReference weakReference2 = bottomSheetBehavior.f13834U;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) bottomSheetBehavior.f13834U.get()).requestLayout();
                    return;
                }
                return;
            case 11:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1421b;
                actionBarOverlayLayout.f6927w = null;
                actionBarOverlayLayout.j = false;
                return;
            case 12:
                V v9 = (V) this.f1421b;
                if (((ValueAnimator) v9.f16483c) == animator) {
                    v9.f16483c = null;
                    return;
                }
                return;
            case 13:
                z3.f fVar = (z3.f) this.f1421b;
                fVar.f24656b.setTranslationY(0.0f);
                fVar.b(0.0f);
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public void onAnimationRepeat(Animator animator) {
        switch (this.f1420a) {
            case 8:
                kotlin.jvm.internal.k.f(animator, "animation");
                C1039b bVar = (C1039b) this.f1421b;
                boolean z9 = bVar.f16912i;
                bVar.f16912i = !z9;
                if (!z9) {
                    bVar.f16911h = (bVar.f16911h + 100.0f) % ((float) 360);
                }
                bVar.j = false;
                return;
            default:
                super.onAnimationRepeat(animator);
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.f1420a) {
            case 1:
                ((a) this.f1421b).setVisibility(0);
                return;
            case 4:
                ((P) this.f1421b).c();
                return;
            case 7:
                AnimatedVectorDrawableCompat animatedVectorDrawableCompat = (AnimatedVectorDrawableCompat) this.f1421b;
                ArrayList arrayList = new ArrayList(animatedVectorDrawableCompat.f7817e);
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((Animatable2Compat$AnimationCallback) arrayList.get(i6)).onAnimationStart(animatedVectorDrawableCompat);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public f(P p5, View view) {
        this.f1420a = 4;
        this.f1421b = p5;
    }
}
