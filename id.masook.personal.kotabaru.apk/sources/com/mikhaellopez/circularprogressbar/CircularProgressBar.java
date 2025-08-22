package com.mikhaellopez.circularprogressbar;

import D5.a;
import H7.r;
import V7.l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import id.masook.personal.kotabaru.R;
import io.sentry.android.replay.capture.c;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import r5.C1672a;
import r5.C1673b;
import r5.C1674c;

public final class CircularProgressBar extends View {

    /* renamed from: A  reason: collision with root package name */
    public final c f15434A;

    /* renamed from: a  reason: collision with root package name */
    public ValueAnimator f15435a;

    /* renamed from: b  reason: collision with root package name */
    public Handler f15436b;

    /* renamed from: c  reason: collision with root package name */
    public final RectF f15437c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    public final Paint f15438d;

    /* renamed from: e  reason: collision with root package name */
    public final Paint f15439e;

    /* renamed from: f  reason: collision with root package name */
    public float f15440f;

    /* renamed from: g  reason: collision with root package name */
    public float f15441g;

    /* renamed from: h  reason: collision with root package name */
    public float f15442h;

    /* renamed from: i  reason: collision with root package name */
    public float f15443i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public Integer f15444k;

    /* renamed from: l  reason: collision with root package name */
    public Integer f15445l;

    /* renamed from: m  reason: collision with root package name */
    public C1672a f15446m;

    /* renamed from: n  reason: collision with root package name */
    public int f15447n;

    /* renamed from: o  reason: collision with root package name */
    public Integer f15448o;

    /* renamed from: p  reason: collision with root package name */
    public Integer f15449p;

    /* renamed from: q  reason: collision with root package name */
    public C1672a f15450q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f15451r;

    /* renamed from: s  reason: collision with root package name */
    public float f15452s;

    /* renamed from: t  reason: collision with root package name */
    public C1673b f15453t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f15454u;

    /* renamed from: v  reason: collision with root package name */
    public l f15455v;

    /* renamed from: w  reason: collision with root package name */
    public l f15456w;
    public float x;

    /* renamed from: y  reason: collision with root package name */
    public C1673b f15457y;

    /* renamed from: z  reason: collision with root package name */
    public float f15458z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.g(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f15438d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        this.f15439e = paint2;
        this.f15441g = 100.0f;
        this.f15442h = getResources().getDimension(R.dimen.default_stroke_width);
        this.f15443i = getResources().getDimension(R.dimen.default_background_stroke_width);
        this.j = -16777216;
        C1672a aVar = C1672a.LEFT_TO_RIGHT;
        this.f15446m = aVar;
        this.f15447n = -7829368;
        this.f15450q = aVar;
        this.f15452s = 270.0f;
        C1673b bVar = C1673b.TO_RIGHT;
        this.f15453t = bVar;
        this.f15457y = bVar;
        this.f15458z = 270.0f;
        this.f15434A = new c(this, 9);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1674c.f22871a, 0, 0);
        k.b(obtainStyledAttributes, "context.theme.obtainStyl…ircularProgressBar, 0, 0)");
        setProgress(obtainStyledAttributes.getFloat(6, this.f15440f));
        setProgressMax(obtainStyledAttributes.getFloat(8, this.f15441g));
        float dimension = obtainStyledAttributes.getDimension(13, this.f15442h);
        Resources system = Resources.getSystem();
        k.b(system, "Resources.getSystem()");
        setProgressBarWidth(dimension / system.getDisplayMetrics().density);
        float dimension2 = obtainStyledAttributes.getDimension(4, this.f15443i);
        Resources system2 = Resources.getSystem();
        k.b(system2, "Resources.getSystem()");
        setBackgroundProgressBarWidth(dimension2 / system2.getDisplayMetrics().density);
        setProgressBarColor(obtainStyledAttributes.getInt(9, this.j));
        int color = obtainStyledAttributes.getColor(12, 0);
        if (color != 0) {
            setProgressBarColorStart(Integer.valueOf(color));
        }
        int color2 = obtainStyledAttributes.getColor(11, 0);
        if (color2 != 0) {
            setProgressBarColorEnd(Integer.valueOf(color2));
        }
        setProgressBarColorDirection(i(obtainStyledAttributes.getInteger(10, this.f15446m.f22866a)));
        setBackgroundProgressBarColor(obtainStyledAttributes.getInt(0, this.f15447n));
        int color3 = obtainStyledAttributes.getColor(3, 0);
        if (color3 != 0) {
            setBackgroundProgressBarColorStart(Integer.valueOf(color3));
        }
        int color4 = obtainStyledAttributes.getColor(2, 0);
        if (color4 != 0) {
            setBackgroundProgressBarColorEnd(Integer.valueOf(color4));
        }
        setBackgroundProgressBarColorDirection(i(obtainStyledAttributes.getInteger(1, this.f15450q.f22866a)));
        int integer = obtainStyledAttributes.getInteger(7, this.f15453t.f22870a);
        if (integer != 1) {
            if (integer == 2) {
                bVar = C1673b.TO_LEFT;
            } else {
                throw new IllegalArgumentException(j.e(integer, "This value is not supported for ProgressDirection: "));
            }
        }
        setProgressDirection(bVar);
        setRoundBorder(obtainStyledAttributes.getBoolean(14, this.f15451r));
        setStartAngle(obtainStyledAttributes.getFloat(15, 0.0f));
        setIndeterminateMode(obtainStyledAttributes.getBoolean(5, this.f15454u));
        obtainStyledAttributes.recycle();
    }

    public static boolean e(C1673b bVar) {
        if (bVar == C1673b.TO_RIGHT) {
            return true;
        }
        return false;
    }

    public static void h(CircularProgressBar circularProgressBar, float f9, Long l5, int i6) {
        float f10;
        if ((i6 & 2) != 0) {
            l5 = null;
        }
        ValueAnimator valueAnimator = circularProgressBar.f15435a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (circularProgressBar.f15454u) {
            f10 = circularProgressBar.x;
        } else {
            f10 = circularProgressBar.f15440f;
        }
        circularProgressBar.f15435a = ValueAnimator.ofFloat(new float[]{f10, f9});
        if (l5 != null) {
            long longValue = l5.longValue();
            ValueAnimator valueAnimator2 = circularProgressBar.f15435a;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(longValue);
            }
        }
        ValueAnimator valueAnimator3 = circularProgressBar.f15435a;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new a(circularProgressBar, 5));
        }
        ValueAnimator valueAnimator4 = circularProgressBar.f15435a;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public static C1672a i(int i6) {
        if (i6 == 1) {
            return C1672a.LEFT_TO_RIGHT;
        }
        if (i6 == 2) {
            return C1672a.RIGHT_TO_LEFT;
        }
        if (i6 == 3) {
            return C1672a.TOP_TO_BOTTOM;
        }
        if (i6 == 4) {
            return C1672a.BOTTOM_TO_END;
        }
        throw new IllegalArgumentException(j.e(i6, "This value is not supported for GradientDirection: "));
    }

    /* access modifiers changed from: private */
    public final void setProgressDirectionIndeterminateMode(C1673b bVar) {
        this.f15457y = bVar;
        invalidate();
    }

    /* access modifiers changed from: private */
    public final void setProgressIndeterminateMode(float f9) {
        this.x = f9;
        invalidate();
    }

    /* access modifiers changed from: private */
    public final void setStartAngleIndeterminateMode(float f9) {
        this.f15458z = f9;
        invalidate();
    }

    public final LinearGradient d(int i6, int i9, C1672a aVar) {
        float f9;
        float f10;
        float f11;
        float f12;
        int ordinal = aVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                f12 = (float) getWidth();
            } else if (ordinal == 2) {
                f9 = (float) getHeight();
                f12 = 0.0f;
                f11 = 0.0f;
                f10 = 0.0f;
                return new LinearGradient(f12, f11, f10, f9, i6, i9, Shader.TileMode.CLAMP);
            } else if (ordinal != 3) {
                f12 = 0.0f;
            } else {
                f11 = (float) getHeight();
                f12 = 0.0f;
                f10 = 0.0f;
            }
            f11 = 0.0f;
            f10 = 0.0f;
        } else {
            f10 = (float) getWidth();
            f12 = 0.0f;
            f11 = 0.0f;
        }
        f9 = 0.0f;
        return new LinearGradient(f12, f11, f10, f9, i6, i9, Shader.TileMode.CLAMP);
    }

    public final void f() {
        int i6;
        int i9;
        Paint paint = this.f15438d;
        Integer num = this.f15448o;
        if (num != null) {
            i6 = num.intValue();
        } else {
            i6 = this.f15447n;
        }
        Integer num2 = this.f15449p;
        if (num2 != null) {
            i9 = num2.intValue();
        } else {
            i9 = this.f15447n;
        }
        paint.setShader(d(i6, i9, this.f15450q));
    }

    public final void g() {
        int i6;
        int i9;
        Paint paint = this.f15439e;
        Integer num = this.f15444k;
        if (num != null) {
            i6 = num.intValue();
        } else {
            i6 = this.j;
        }
        Integer num2 = this.f15445l;
        if (num2 != null) {
            i9 = num2.intValue();
        } else {
            i9 = this.j;
        }
        paint.setShader(d(i6, i9, this.f15446m));
    }

    public final int getBackgroundProgressBarColor() {
        return this.f15447n;
    }

    public final C1672a getBackgroundProgressBarColorDirection() {
        return this.f15450q;
    }

    public final Integer getBackgroundProgressBarColorEnd() {
        return this.f15449p;
    }

    public final Integer getBackgroundProgressBarColorStart() {
        return this.f15448o;
    }

    public final float getBackgroundProgressBarWidth() {
        return this.f15443i;
    }

    public final boolean getIndeterminateMode() {
        return this.f15454u;
    }

    public final l getOnIndeterminateModeChangeListener() {
        return this.f15456w;
    }

    public final l getOnProgressChangeListener() {
        return this.f15455v;
    }

    public final float getProgress() {
        return this.f15440f;
    }

    public final int getProgressBarColor() {
        return this.j;
    }

    public final C1672a getProgressBarColorDirection() {
        return this.f15446m;
    }

    public final Integer getProgressBarColorEnd() {
        return this.f15445l;
    }

    public final Integer getProgressBarColorStart() {
        return this.f15444k;
    }

    public final float getProgressBarWidth() {
        return this.f15442h;
    }

    public final C1673b getProgressDirection() {
        return this.f15453t;
    }

    public final float getProgressMax() {
        return this.f15441g;
    }

    public final boolean getRoundBorder() {
        return this.f15451r;
    }

    public final float getStartAngle() {
        return this.f15452s;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f15435a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler = this.f15436b;
        if (handler != null) {
            handler.removeCallbacks(this.f15434A);
        }
    }

    public final void onDraw(Canvas canvas) {
        float f9;
        boolean z9;
        int i6;
        float f10;
        k.g(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.f15437c;
        canvas.drawOval(rectF, this.f15438d);
        boolean z10 = this.f15454u;
        if (z10) {
            f9 = this.x;
        } else {
            f9 = this.f15440f;
        }
        float f11 = (f9 * 100.0f) / this.f15441g;
        boolean z11 = false;
        if (!z10 || !e(this.f15457y)) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!this.f15454u && e(this.f15453t)) {
            z11 = true;
        }
        if (z9 || z11) {
            i6 = 360;
        } else {
            i6 = -360;
        }
        float f12 = (((float) i6) * f11) / ((float) 100);
        if (this.f15454u) {
            f10 = this.f15458z;
        } else {
            f10 = this.f15452s;
        }
        canvas.drawArc(rectF, f10, f12, false, this.f15439e);
    }

    public final void onMeasure(int i6, int i9) {
        int min = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i6), View.getDefaultSize(getSuggestedMinimumHeight(), i9));
        setMeasuredDimension(min, min);
        float f9 = this.f15442h;
        float f10 = this.f15443i;
        if (f9 <= f10) {
            f9 = f10;
        }
        float f11 = f9 / ((float) 2);
        float f12 = ((float) 0) + f11;
        float f13 = ((float) min) - f11;
        this.f15437c.set(f12, f12, f13, f13);
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        g();
        f();
        invalidate();
    }

    public void setBackgroundColor(int i6) {
        setBackgroundProgressBarColor(i6);
    }

    public final void setBackgroundProgressBarColor(int i6) {
        this.f15447n = i6;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarColorDirection(C1672a aVar) {
        k.g(aVar, "value");
        this.f15450q = aVar;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarColorEnd(Integer num) {
        this.f15449p = num;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarColorStart(Integer num) {
        this.f15448o = num;
        f();
        invalidate();
    }

    public final void setBackgroundProgressBarWidth(float f9) {
        Resources system = Resources.getSystem();
        k.b(system, "Resources.getSystem()");
        float f10 = f9 * system.getDisplayMetrics().density;
        this.f15443i = f10;
        this.f15438d.setStrokeWidth(f10);
        requestLayout();
        invalidate();
    }

    public final void setIndeterminateMode(boolean z9) {
        this.f15454u = z9;
        l lVar = this.f15456w;
        if (lVar != null) {
            r rVar = (r) lVar.invoke(Boolean.valueOf(z9));
        }
        setProgressIndeterminateMode(0.0f);
        setProgressDirectionIndeterminateMode(C1673b.TO_RIGHT);
        setStartAngleIndeterminateMode(270.0f);
        Handler handler = this.f15436b;
        c cVar = this.f15434A;
        if (handler != null) {
            handler.removeCallbacks(cVar);
        }
        ValueAnimator valueAnimator = this.f15435a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler2 = new Handler();
        this.f15436b = handler2;
        if (this.f15454u) {
            handler2.post(cVar);
        }
    }

    public final void setOnIndeterminateModeChangeListener(l lVar) {
        this.f15456w = lVar;
    }

    public final void setOnProgressChangeListener(l lVar) {
        this.f15455v = lVar;
    }

    public final void setProgress(float f9) {
        float f10 = this.f15440f;
        float f11 = this.f15441g;
        if (f10 > f11) {
            f9 = f11;
        }
        this.f15440f = f9;
        l lVar = this.f15455v;
        if (lVar != null) {
            r rVar = (r) lVar.invoke(Float.valueOf(f9));
        }
        invalidate();
    }

    public final void setProgressBarColor(int i6) {
        this.j = i6;
        g();
        invalidate();
    }

    public final void setProgressBarColorDirection(C1672a aVar) {
        k.g(aVar, "value");
        this.f15446m = aVar;
        g();
        invalidate();
    }

    public final void setProgressBarColorEnd(Integer num) {
        this.f15445l = num;
        g();
        invalidate();
    }

    public final void setProgressBarColorStart(Integer num) {
        this.f15444k = num;
        g();
        invalidate();
    }

    public final void setProgressBarWidth(float f9) {
        Resources system = Resources.getSystem();
        k.b(system, "Resources.getSystem()");
        float f10 = f9 * system.getDisplayMetrics().density;
        this.f15442h = f10;
        this.f15439e.setStrokeWidth(f10);
        requestLayout();
        invalidate();
    }

    public final void setProgressDirection(C1673b bVar) {
        k.g(bVar, "value");
        this.f15453t = bVar;
        invalidate();
    }

    public final void setProgressMax(float f9) {
        if (this.f15441g < ((float) 0)) {
            f9 = 100.0f;
        }
        this.f15441g = f9;
        invalidate();
    }

    public final void setProgressWithAnimation(float f9) {
        h(this, f9, (Long) null, 14);
    }

    public final void setRoundBorder(boolean z9) {
        Paint.Cap cap;
        this.f15451r = z9;
        if (z9) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = Paint.Cap.BUTT;
        }
        this.f15439e.setStrokeCap(cap);
        invalidate();
    }

    public final void setStartAngle(float f9) {
        int i6;
        float f10 = f9 + 270.0f;
        while (true) {
            float f11 = (float) 360;
            i6 = (f10 > f11 ? 1 : (f10 == f11 ? 0 : -1));
            if (i6 <= 0) {
                break;
            }
            f10 -= f11;
        }
        if (f10 < ((float) 0)) {
            f10 = 0.0f;
        } else if (i6 > 0) {
            f10 = 360.0f;
        }
        this.f15452s = f10;
        invalidate();
    }
}
