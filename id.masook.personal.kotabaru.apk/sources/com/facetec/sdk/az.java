package com.facetec.sdk;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

class az extends cx {

    /* renamed from: d  reason: collision with root package name */
    Paint f9911d;

    /* renamed from: k  reason: collision with root package name */
    private final Matrix f9912k = new Matrix();

    /* renamed from: l  reason: collision with root package name */
    private final Context f9913l;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f9914n;

    /* renamed from: p  reason: collision with root package name */
    private int f9915p = -1;

    /* renamed from: q  reason: collision with root package name */
    private float f9916q = 0.0f;

    /* renamed from: r  reason: collision with root package name */
    private boolean f9917r = false;

    /* renamed from: s  reason: collision with root package name */
    private final float[] f9918s = new float[9];

    /* renamed from: t  reason: collision with root package name */
    private float f9919t = 0.0f;

    /* renamed from: v  reason: collision with root package name */
    private int f9920v = -1;

    public az(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9913l = context;
        post(new U(this, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        Drawable drawable = this.f9914n;
        if (drawable != null) {
            drawable.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            postInvalidateOnAnimation();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        Paint paint = this.f10700c;
        if (paint != null) {
            paint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            postInvalidateOnAnimation();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(ValueAnimator valueAnimator) {
        this.f9920v = ((Integer) valueAnimator.getAnimatedValue()).intValue();
    }

    public final void d(int i6) {
        postDelayed(new V(this, i6, 0), 0);
    }

    public final void e() {
        Paint paint = this.f9911d;
        if (paint != null) {
            ba.c(this.f9911d, (View) this, paint.getColor(), di.k(this.f9913l)).start();
            ba.c(this.f10700c, (View) this, this.f10700c.getColor(), di.o(this.f9913l)).start();
            ValueAnimator e9 = ba.e(this.f9914n, (View) this, this.f9920v, di.T());
            e9.addUpdateListener(new S(this, 0));
            e9.start();
        }
    }

    public void onDraw(Canvas canvas) {
        Drawable drawable = this.f9914n;
        if (drawable != null) {
            drawable.draw(canvas);
            if (this.f9917r && this.f10702e != null && this.f10706i != null && this.f10703f != null && this.f9911d != null && this.f10699b != null && this.f10700c != null) {
                canvas.concat(this.f9912k);
                canvas.drawOval(this.f10702e, this.f10699b);
                canvas.drawOval(this.f10703f, this.f9911d);
                canvas.drawOval(this.f10706i, this.f10700c);
                return;
            }
            return;
        }
        canvas.drawColor(dm.a(di.n(this.f9913l), 255));
    }

    public void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        int width = getWidth();
        if (width != this.f9915p) {
            if (this.f9914n == null) {
                this.f9920v = di.T();
                Drawable s3 = di.s(this.f9913l);
                this.f9914n = s3;
                s3.setAlpha(255);
            }
            this.f9914n.setBounds(0, 0, getWidth(), getHeight());
            if (this.f9915p != -1) {
                c(true);
            }
            this.f9915p = width;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(int i6, int i9) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{255, i6});
        ofInt.setDuration((long) i9);
        ofInt.addUpdateListener(new S(this, 4));
        ofInt.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(ValueAnimator valueAnimator) {
        Paint paint = this.f9911d;
        if (paint != null) {
            paint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            postInvalidateOnAnimation();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f9916q, 0.0f});
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(800);
        ofFloat.addUpdateListener(new S(this, 3));
        ofFloat.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        setLayerType(2, (Paint) null);
        Paint paint = new Paint(1);
        this.f9911d = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f9911d.setColor(di.k(this.f9913l));
    }

    public final void a() {
        this.f9917r = true;
        postInvalidate();
    }

    public final void b() {
        this.f9917r = true;
        float e9 = ((float) dm.e().width) * di.e();
        this.f9916q = e9;
        this.f9912k.setTranslate(e9, 0.0f);
        post(new U(this, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(int i6) {
        int alpha = this.f9911d.getAlpha();
        Context context = this.f9913l;
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{alpha, di.a(context, di.k(context))});
        long j = (long) i6;
        ofInt.setDuration(j);
        ofInt.addUpdateListener(new S(this, 1));
        int alpha2 = this.f10700c.getAlpha();
        Context context2 = this.f9913l;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(new int[]{alpha2, di.a(context2, di.o(context2))});
        ofInt2.setDuration(j);
        ofInt2.addUpdateListener(new S(this, 2));
        ofInt.start();
        ofInt2.start();
    }

    public final void e(int i6, int i9, int i10) {
        postDelayed(new T(this, i6, i9), (long) i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(ValueAnimator valueAnimator) {
        Matrix matrix = this.f9912k;
        if (matrix != null) {
            matrix.getValues(this.f9918s);
            float f9 = -((valueAnimator.getAnimatedFraction() * this.f9916q) - (this.f9916q - this.f9918s[2]));
            this.f9919t = f9;
            this.f9912k.postTranslate(f9, 0.0f);
            postInvalidateOnAnimation();
        }
    }
}
