package x3;

import D3.d;
import F3.g;
import K.e;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

public final class k extends i {

    /* renamed from: N  reason: collision with root package name */
    public StateListAnimator f24144N;

    public final float e() {
        return this.f24140v.getElevation();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        r0 = r3.f24140v;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.graphics.Rect r4) {
        /*
            r3 = this;
            io.sentry.v1 r0 = r3.f24141w
            java.lang.Object r0 = r0.f19476a
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r0
            boolean r0 = r0.f14072k
            if (r0 == 0) goto L_0x000e
            super.f(r4)
            goto L_0x002c
        L_0x000e:
            boolean r0 = r3.f24125f
            if (r0 == 0) goto L_0x0028
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r3.f24140v
            int r1 = r0.getSizeDimension()
            int r2 = r3.f24129k
            if (r1 < r2) goto L_0x001d
            goto L_0x0028
        L_0x001d:
            int r0 = r0.getSizeDimension()
            int r2 = r2 - r0
            int r2 = r2 / 2
            r4.set(r2, r2, r2, r2)
            goto L_0x002c
        L_0x0028:
            r0 = 0
            r4.set(r0, r0, r0, r0)
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.k.f(android.graphics.Rect):void");
    }

    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6) {
        Drawable drawable;
        F3.k kVar = this.f24120a;
        kVar.getClass();
        g gVar = new g(kVar);
        this.f24121b = gVar;
        gVar.setTintList(colorStateList);
        if (mode != null) {
            this.f24121b.setTintMode(mode);
        }
        g gVar2 = this.f24121b;
        FloatingActionButton floatingActionButton = this.f24140v;
        gVar2.j(floatingActionButton.getContext());
        if (i6 > 0) {
            Context context = floatingActionButton.getContext();
            F3.k kVar2 = this.f24120a;
            kVar2.getClass();
            C1837a aVar = new C1837a(kVar2);
            int c9 = e.c(context, R.color.design_fab_stroke_top_outer_color);
            int c10 = e.c(context, R.color.design_fab_stroke_top_inner_color);
            int c11 = e.c(context, R.color.design_fab_stroke_end_inner_color);
            int c12 = e.c(context, R.color.design_fab_stroke_end_outer_color);
            aVar.f24075i = c9;
            aVar.j = c10;
            aVar.f24076k = c11;
            aVar.f24077l = c12;
            float f9 = (float) i6;
            if (aVar.f24074h != f9) {
                aVar.f24074h = f9;
                aVar.f24068b.setStrokeWidth(f9 * 1.3333f);
                aVar.f24079n = true;
                aVar.invalidateSelf();
            }
            if (colorStateList != null) {
                aVar.f24078m = colorStateList.getColorForState(aVar.getState(), aVar.f24078m);
            }
            aVar.f24081p = colorStateList;
            aVar.f24079n = true;
            aVar.invalidateSelf();
            this.f24123d = aVar;
            C1837a aVar2 = this.f24123d;
            aVar2.getClass();
            g gVar3 = this.f24121b;
            gVar3.getClass();
            drawable = new LayerDrawable(new Drawable[]{aVar2, gVar3});
        } else {
            this.f24123d = null;
            drawable = this.f24121b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(d.c(colorStateList2), drawable, (Drawable) null);
        this.f24122c = rippleDrawable;
        this.f24124e = rippleDrawable;
    }

    public final void i() {
        r();
    }

    public final void j(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            FloatingActionButton floatingActionButton = this.f24140v;
            if (floatingActionButton.isEnabled()) {
                floatingActionButton.setElevation(this.f24127h);
                if (floatingActionButton.isPressed()) {
                    floatingActionButton.setTranslationZ(this.j);
                } else if (floatingActionButton.isFocused() || floatingActionButton.isHovered()) {
                    floatingActionButton.setTranslationZ(this.f24128i);
                } else {
                    floatingActionButton.setTranslationZ(0.0f);
                }
            } else {
                floatingActionButton.setElevation(0.0f);
                floatingActionButton.setTranslationZ(0.0f);
            }
        }
    }

    public final void k(float f9, float f10, float f11) {
        int i6 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f24140v;
        if (i6 == 21) {
            floatingActionButton.refreshDrawableState();
        } else if (floatingActionButton.getStateListAnimator() == this.f24144N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(i.f24112H, s(f9, f11));
            stateListAnimator.addState(i.f24113I, s(f9, f10));
            stateListAnimator.addState(i.f24114J, s(f9, f10));
            stateListAnimator.addState(i.f24115K, s(f9, f10));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", new float[]{f9}).setDuration(0));
            if (i6 >= 22 && i6 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{floatingActionButton.getTranslationZ()}).setDuration(100));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{0.0f}).setDuration(100));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(i.f24107C);
            stateListAnimator.addState(i.f24116L, animatorSet);
            stateListAnimator.addState(i.f24117M, s(0.0f, 0.0f));
            this.f24144N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (p()) {
            r();
        }
    }

    public final void n(ColorStateList colorStateList) {
        Drawable drawable = this.f24122c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(d.c(colorStateList));
        } else {
            super.n(colorStateList);
        }
    }

    public final boolean p() {
        if (((FloatingActionButton) this.f24141w.f19476a).f14072k || (this.f24125f && this.f24140v.getSizeDimension() < this.f24129k)) {
            return true;
        }
        return false;
    }

    public final AnimatorSet s(float f9, float f10) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f9};
        FloatingActionButton floatingActionButton = this.f24140v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0)).with(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{f10}).setDuration(100));
        animatorSet.setInterpolator(i.f24107C);
        return animatorSet;
    }

    public final void h() {
    }

    public final void q() {
    }
}
