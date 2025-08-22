package com.github.leandroborgesferreira.loadingbutton.customViews;

import A3.b;
import H7.j;
import K.e;
import V7.a;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.datastore.preferences.protobuf.i0;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.H;
import g2.C0974a;
import h2.C1039b;
import h2.C1040c;
import i2.C1111a;
import i2.C1112b;
import i2.C1113c;
import i2.C1114d;
import id.masook.personal.kotabaru.R;
import j2.C1286a;
import j2.C1287b;
import kotlin.jvm.internal.k;

public class CircularProgressButton extends AppCompatButton implements C1114d {

    /* renamed from: A  reason: collision with root package name */
    public Drawable f13153A;

    /* renamed from: B  reason: collision with root package name */
    public a f13154B = C1113c.f17428i;

    /* renamed from: C  reason: collision with root package name */
    public final C1286a f13155C = new C1286a(this);

    /* renamed from: D  reason: collision with root package name */
    public final j f13156D = new j(new C1112b(this, 3));

    /* renamed from: E  reason: collision with root package name */
    public final j f13157E = new j(new C1112b(this, 4));

    /* renamed from: F  reason: collision with root package name */
    public final j f13158F = new j(new C1112b(this, 5));

    /* renamed from: q  reason: collision with root package name */
    public float f13159q;

    /* renamed from: s  reason: collision with root package name */
    public float f13160s = 10.0f;

    /* renamed from: t  reason: collision with root package name */
    public int f13161t = e.c(getContext(), 17170444);

    /* renamed from: u  reason: collision with root package name */
    public float f13162u;

    /* renamed from: v  reason: collision with root package name */
    public float f13163v;

    /* renamed from: w  reason: collision with root package name */
    public C1111a f13164w;
    public final j x = new j(new C1112b(this, 1));

    /* renamed from: y  reason: collision with root package name */
    public final j f13165y = new j(new C1112b(this, 0));

    /* renamed from: z  reason: collision with root package name */
    public final j f13166z = new j(new C1112b(this, 2));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CircularProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Drawable drawable;
        Drawable newDrawable;
        Drawable mutate;
        k.f(context, "context");
        k.f(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0974a.f16304a, 0, 0);
        TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, new int[]{16842964}, 0, 0);
        if (obtainStyledAttributes2 == null || (drawable = obtainStyledAttributes2.getDrawable(0)) == null) {
            drawable = e.e(getContext(), R.drawable.shape_default);
            k.c(drawable);
            if (drawable instanceof ColorDrawable) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(((ColorDrawable) drawable).getColor());
                drawable = gradientDrawable;
            }
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState == null || (newDrawable = constantState.newDrawable()) == null || (mutate = newDrawable.mutate()) == null)) {
            drawable = mutate;
        }
        setDrawableBackground(drawable);
        setBackground(getDrawableBackground());
        if (obtainStyledAttributes != null) {
            setInitialCorner(obtainStyledAttributes.getDimension(1, 0.0f));
            setFinalCorner(obtainStyledAttributes.getDimension(0, 100.0f));
            setSpinningBarWidth(obtainStyledAttributes.getDimension(4, 10.0f));
            setSpinningBarColor(obtainStyledAttributes.getColor(2, getSpinningBarColor()));
            setPaddingProgress(obtainStyledAttributes.getDimension(3, 0.0f));
        }
        if (obtainStyledAttributes != null) {
            obtainStyledAttributes.recycle();
        }
        if (obtainStyledAttributes2 != null) {
            obtainStyledAttributes2.recycle();
        }
        i0.a(getContext(), this);
    }

    /* access modifiers changed from: private */
    public final int getInitialHeight() {
        return ((Number) this.f13166z.getValue()).intValue();
    }

    private final AnimatorSet getMorphAnimator() {
        return (AnimatorSet) this.f13156D.getValue();
    }

    private final AnimatorSet getMorphRevertAnimator() {
        return (AnimatorSet) this.f13157E.getValue();
    }

    private final C1039b getProgressAnimatedDrawable() {
        return (C1039b) this.f13158F.getValue();
    }

    public final void c(a aVar) {
        this.f13154B = aVar;
        C1286a aVar2 = this.f13155C;
        int ordinal = aVar2.f19607b.ordinal();
        CircularProgressButton circularProgressButton = aVar2.f19606a;
        if (ordinal != 2) {
            if (ordinal != 9) {
                if (ordinal == 5) {
                    circularProgressButton.getProgressAnimatedDrawable().stop();
                    circularProgressButton.h();
                    return;
                } else if (!(ordinal == 6 || ordinal == 7)) {
                    return;
                }
            }
            circularProgressButton.h();
            return;
        }
        circularProgressButton.getMorphAnimator().end();
        circularProgressButton.h();
    }

    @H(C0315n.ON_DESTROY)
    public final void dispose() {
        if (this.f13155C.f19607b != C1287b.f19608a) {
            AnimatorSet morphAnimator = getMorphAnimator();
            k.f(morphAnimator, "<this>");
            morphAnimator.end();
            morphAnimator.removeAllListeners();
            morphAnimator.cancel();
            AnimatorSet morphRevertAnimator = getMorphRevertAnimator();
            k.f(morphRevertAnimator, "<this>");
            morphRevertAnimator.end();
            morphRevertAnimator.removeAllListeners();
            morphRevertAnimator.cancel();
        }
    }

    public final void f() {
        this.f13154B = C1113c.j;
        C1286a aVar = this.f13155C;
        C1287b bVar = aVar.f19607b;
        if (bVar == C1287b.f19608a) {
            aVar.f19607b = C1287b.f19611d;
        } else if (bVar == C1287b.f19609b) {
            aVar.f19606a.g();
        }
    }

    public final void g() {
        AnimatorSet morphAnimator = getMorphAnimator();
        a aVar = this.f13154B;
        k.f(morphAnimator, "animator");
        k.f(aVar, "onAnimationEndListener");
        morphAnimator.addListener(new b(aVar, morphAnimator, 3));
        getMorphAnimator().start();
    }

    public Drawable getDrawableBackground() {
        Drawable drawable = this.f13153A;
        if (drawable != null) {
            return drawable;
        }
        k.m("drawableBackground");
        throw null;
    }

    public float getFinalCorner() {
        return this.f13162u;
    }

    public int getFinalHeight() {
        return ((Number) this.f13165y.getValue()).intValue();
    }

    public int getFinalWidth() {
        return ((Number) this.x.getValue()).intValue();
    }

    public float getInitialCorner() {
        return this.f13163v;
    }

    public float getPaddingProgress() {
        return this.f13159q;
    }

    public C1040c getProgressType() {
        return getProgressAnimatedDrawable().f16906c;
    }

    public int getSpinningBarColor() {
        return this.f13161t;
    }

    public float getSpinningBarWidth() {
        return this.f13160s;
    }

    public C1287b getState() {
        return this.f13155C.f19607b;
    }

    public final void h() {
        AnimatorSet morphRevertAnimator = getMorphRevertAnimator();
        a aVar = this.f13154B;
        k.f(morphRevertAnimator, "animator");
        k.f(aVar, "onAnimationEndListener");
        morphRevertAnimator.addListener(new b(aVar, morphRevertAnimator, 3));
        getMorphRevertAnimator().start();
    }

    public final void onDraw(Canvas canvas) {
        k.f(canvas, "canvas");
        super.onDraw(canvas);
        C1286a aVar = this.f13155C;
        aVar.getClass();
        int ordinal = aVar.f19607b.ordinal();
        CircularProgressButton circularProgressButton = aVar.f19606a;
        if (ordinal == 0) {
            aVar.f19607b = C1287b.f19609b;
            int width = circularProgressButton.getWidth();
            CharSequence text = circularProgressButton.getText();
            k.e(text, "text");
            Drawable[] compoundDrawables = circularProgressButton.getCompoundDrawables();
            k.e(compoundDrawables, "compoundDrawables");
            circularProgressButton.f13164w = new C1111a(width, text, compoundDrawables);
        } else if (ordinal == 7) {
            k.m("revealAnimatedDrawable");
            throw null;
        } else if (ordinal == 4) {
            int width2 = circularProgressButton.getWidth();
            CharSequence text2 = circularProgressButton.getText();
            k.e(text2, "text");
            Drawable[] compoundDrawables2 = circularProgressButton.getCompoundDrawables();
            k.e(compoundDrawables2, "compoundDrawables");
            circularProgressButton.f13164w = new C1111a(width2, text2, compoundDrawables2);
            circularProgressButton.g();
        } else if (ordinal == 5) {
            C1039b progressAnimatedDrawable = circularProgressButton.getProgressAnimatedDrawable();
            k.f(progressAnimatedDrawable, "<this>");
            if (progressAnimatedDrawable.f16914l.isRunning()) {
                progressAnimatedDrawable.draw(canvas);
            } else {
                progressAnimatedDrawable.start();
            }
        }
    }

    public void setDrawableBackground(Drawable drawable) {
        k.f(drawable, "<set-?>");
        this.f13153A = drawable;
    }

    public void setFinalCorner(float f9) {
        this.f13162u = f9;
    }

    public void setInitialCorner(float f9) {
        this.f13163v = f9;
    }

    public void setPaddingProgress(float f9) {
        this.f13159q = f9;
    }

    public void setProgress(float f9) {
        C1287b bVar;
        C1287b bVar2;
        C1286a aVar = this.f13155C;
        C1287b bVar3 = aVar.f19607b;
        C1287b bVar4 = C1287b.f19612e;
        if (bVar3 == bVar4 || bVar3 == (bVar = C1287b.f19610c) || bVar3 == (bVar2 = C1287b.f19611d)) {
            C1039b progressAnimatedDrawable = getProgressAnimatedDrawable();
            if (progressAnimatedDrawable.f16906c == C1040c.f16916b) {
                progressAnimatedDrawable.stop();
                progressAnimatedDrawable.f16906c = C1040c.f16915a;
            }
            if (progressAnimatedDrawable.f16913k != f9) {
                if (f9 > 100.0f) {
                    f9 = 100.0f;
                } else if (f9 < 0.0f) {
                    f9 = 0.0f;
                }
                progressAnimatedDrawable.f16913k = f9;
                progressAnimatedDrawable.f16904a.invalidate();
                return;
            }
            return;
        }
        C1287b bVar5 = aVar.f19607b;
        throw new IllegalStateException("Set progress in being called in the wrong state: " + bVar5 + ". Allowed states: " + bVar4 + ", " + bVar + ", " + bVar2);
    }

    public void setProgressType(C1040c cVar) {
        k.f(cVar, "value");
        C1039b progressAnimatedDrawable = getProgressAnimatedDrawable();
        progressAnimatedDrawable.getClass();
        progressAnimatedDrawable.f16906c = cVar;
    }

    public void setSpinningBarColor(int i6) {
        this.f13161t = i6;
    }

    public void setSpinningBarWidth(float f9) {
        this.f13160s = f9;
    }
}
