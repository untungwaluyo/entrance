package h2;

import G3.f;
import H7.g;
import H7.j;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import h1.C1037l;
import i2.C1114d;
import kotlin.jvm.internal.k;

/* renamed from: h2.b  reason: case insensitive filesystem */
public final class C1039b extends Drawable implements Animatable {

    /* renamed from: a  reason: collision with root package name */
    public final C1114d f16904a;

    /* renamed from: b  reason: collision with root package name */
    public final float f16905b;

    /* renamed from: c  reason: collision with root package name */
    public C1040c f16906c;

    /* renamed from: d  reason: collision with root package name */
    public final j f16907d = new j(new C1037l(this, 1));

    /* renamed from: e  reason: collision with root package name */
    public final Paint f16908e;

    /* renamed from: f  reason: collision with root package name */
    public float f16909f;

    /* renamed from: g  reason: collision with root package name */
    public float f16910g;

    /* renamed from: h  reason: collision with root package name */
    public float f16911h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f16912i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public float f16913k;

    /* renamed from: l  reason: collision with root package name */
    public final AnimatorSet f16914l;

    public C1039b(C1114d dVar, float f9, int i6) {
        C1040c cVar = C1040c.f16916b;
        this.f16904a = dVar;
        this.f16905b = f9;
        this.f16906c = cVar;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f9);
        paint.setColor(i6);
        this.f16908e = paint;
        this.j = true;
        AnimatorSet animatorSet = new AnimatorSet();
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 360.0f});
        ofFloat.setInterpolator(linearInterpolator);
        ofFloat.setDuration(2000);
        ofFloat.setRepeatCount(-1);
        ofFloat.addUpdateListener(new C1038a(this, 0));
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 260.0f});
        ofFloat2.setInterpolator(accelerateDecelerateInterpolator);
        ofFloat2.setDuration(700);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.addUpdateListener(new C1038a(this, 1));
        ofFloat2.addListener(new f((Object) this, 8));
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        this.f16914l = animatorSet;
    }

    public final void draw(Canvas canvas) {
        g gVar;
        k.f(canvas, "canvas");
        int ordinal = this.f16906c.ordinal();
        if (ordinal == 0) {
            gVar = new g(Float.valueOf(-90.0f), Float.valueOf(this.f16913k * 3.6f));
        } else if (ordinal != 1) {
            throw new RuntimeException();
        } else if (this.f16912i) {
            gVar = new g(Float.valueOf(this.f16909f - this.f16911h), Float.valueOf(this.f16910g + 50.0f));
        } else {
            gVar = new g(Float.valueOf((this.f16909f - this.f16911h) + this.f16910g), Float.valueOf((360.0f - this.f16910g) - 50.0f));
        }
        Canvas canvas2 = canvas;
        canvas2.drawArc((RectF) this.f16907d.getValue(), ((Number) gVar.f2047a).floatValue(), ((Number) gVar.f2048b).floatValue(), false, this.f16908e);
    }

    public final int getOpacity() {
        return -2;
    }

    public final boolean isRunning() {
        return this.f16914l.isRunning();
    }

    public final void setAlpha(int i6) {
        this.f16908e.setAlpha(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f16908e.setColorFilter(colorFilter);
    }

    public final void start() {
        AnimatorSet animatorSet = this.f16914l;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
    }

    public final void stop() {
        AnimatorSet animatorSet = this.f16914l;
        if (animatorSet.isRunning()) {
            animatorSet.end();
        }
    }
}
