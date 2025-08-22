package z3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import u0.C1750a;

public final class f extends C1908a {

    /* renamed from: g  reason: collision with root package name */
    public final float f24664g;

    /* renamed from: h  reason: collision with root package name */
    public final float f24665h;

    public f(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f24664g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f24665h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet a() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f24656b;
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{1.0f})});
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i6), View.SCALE_Y, new float[]{1.0f})});
            }
        }
        animatorSet.setInterpolator(new C1750a(1));
        return animatorSet;
    }

    public final void b(float f9) {
        float f10;
        float interpolation = this.f24655a.getInterpolation(f9);
        View view = this.f24656b;
        float width = (float) view.getWidth();
        float height = (float) view.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float a3 = 1.0f - C1041a.a(0.0f, this.f24664g / width, interpolation);
            float a7 = 1.0f - C1041a.a(0.0f, this.f24665h / height, interpolation);
            view.setScaleX(a3);
            view.setPivotY(height);
            view.setScaleY(a7);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    View childAt = viewGroup.getChildAt(i6);
                    childAt.setPivotY((float) (-childAt.getTop()));
                    if (a7 != 0.0f) {
                        f10 = a3 / a7;
                    } else {
                        f10 = 1.0f;
                    }
                    childAt.setScaleY(f10);
                }
            }
        }
    }
}
