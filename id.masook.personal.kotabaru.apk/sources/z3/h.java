package z3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import d.C0826a;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import u0.C1750a;

public final class h extends C1908a {

    /* renamed from: g  reason: collision with root package name */
    public final float f24669g;

    /* renamed from: h  reason: collision with root package name */
    public final float f24670h;

    /* renamed from: i  reason: collision with root package name */
    public final float f24671i;

    public h(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f24669g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f24670h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f24671i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a() {
        C0826a aVar = this.f24660f;
        this.f24660f = null;
        if (aVar != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            View view = this.f24656b;
            animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{1.0f})});
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i6), View.SCALE_Y, new float[]{1.0f})});
                }
            }
            animatorSet.setDuration((long) this.f24659e);
            animatorSet.start();
        }
    }

    public final void b(C0826a aVar, int i6, AnimatorListenerAdapter animatorListenerAdapter, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z9;
        boolean z10;
        int i9;
        if (aVar.f15471d == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        View view = this.f24656b;
        if ((Gravity.getAbsoluteGravity(i6, ViewCompat.s(view)) & 3) == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        float scaleX = view.getScaleX() * ((float) view.getWidth());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z10) {
                i9 = marginLayoutParams.leftMargin;
            } else {
                i9 = marginLayoutParams.rightMargin;
            }
        } else {
            i9 = 0;
        }
        float f9 = scaleX + ((float) i9);
        Property property = View.TRANSLATION_X;
        if (z10) {
            f9 = -f9;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, new float[]{f9});
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new C1750a(1));
        ofFloat.setDuration((long) C1041a.c(aVar.f15470c, this.f24657c, this.f24658d));
        ofFloat.addListener(new g(this, z9, i6));
        ofFloat.addListener(animatorListenerAdapter);
        ofFloat.start();
    }

    public final void c(float f9, int i6, boolean z9) {
        boolean z10;
        float f10;
        float f11;
        float f12;
        float interpolation = this.f24655a.getInterpolation(f9);
        View view = this.f24656b;
        boolean z11 = true;
        if ((Gravity.getAbsoluteGravity(i6, ViewCompat.s(view)) & 3) == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 != z10) {
            z11 = false;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        float f13 = (float) width;
        if (f13 > 0.0f) {
            float f14 = (float) height;
            if (f14 > 0.0f) {
                float f15 = this.f24669g / f13;
                float f16 = this.f24670h / f13;
                float f17 = this.f24671i / f14;
                if (z10) {
                    f13 = 0.0f;
                }
                view.setPivotX(f13);
                if (!z11) {
                    f16 = -f15;
                }
                float a3 = C1041a.a(0.0f, f16, interpolation);
                float f18 = a3 + 1.0f;
                view.setScaleX(f18);
                float a7 = 1.0f - C1041a.a(0.0f, f17, interpolation);
                view.setScaleY(a7);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                        View childAt = viewGroup.getChildAt(i9);
                        if (z10) {
                            f10 = (float) (childAt.getWidth() + (width - childAt.getRight()));
                        } else {
                            f10 = (float) (-childAt.getLeft());
                        }
                        childAt.setPivotX(f10);
                        childAt.setPivotY((float) (-childAt.getTop()));
                        if (z11) {
                            f11 = 1.0f - a3;
                        } else {
                            f11 = 1.0f;
                        }
                        if (a7 != 0.0f) {
                            f12 = (f18 / a7) * f11;
                        } else {
                            f12 = 1.0f;
                        }
                        childAt.setScaleX(f11);
                        childAt.setScaleY(f12);
                    }
                }
            }
        }
    }
}
