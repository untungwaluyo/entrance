package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.facetec.sdk.fa;
import com.facetec.sdk.gd;
import com.facetec.sdk.qj;
import java.util.Random;

final class br extends View {

    /* renamed from: a  reason: collision with root package name */
    int f10209a;

    /* renamed from: b  reason: collision with root package name */
    float f10210b;

    /* renamed from: c  reason: collision with root package name */
    int f10211c;

    /* renamed from: d  reason: collision with root package name */
    Paint f10212d;

    /* renamed from: e  reason: collision with root package name */
    e f10213e = e.DEFAULT;

    /* renamed from: f  reason: collision with root package name */
    float f10214f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f10215g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10216h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10217i = false;
    private RectF j;

    /* renamed from: l  reason: collision with root package name */
    private Paint f10218l;

    /* renamed from: m  reason: collision with root package name */
    private float f10219m;

    /* renamed from: n  reason: collision with root package name */
    private float f10220n;

    public enum e {
        DEFAULT,
        SMALL_FOR_OVERZOOMED
    }

    public br(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10215g = context;
        post(new C(this, 2));
    }

    public final void onDraw(Canvas canvas) {
        RectF rectF;
        Paint paint;
        canvas.drawColor(dm.a(di.b(this.f10215g), 255));
        if (this.f10216h && (rectF = this.j) != null && (paint = this.f10218l) != null && this.f10212d != null) {
            int i6 = this.f10211c;
            canvas.drawRoundRect(rectF, (float) i6, (float) i6, paint);
            RectF rectF2 = this.j;
            int i9 = this.f10211c;
            canvas.drawRoundRect(rectF2, (float) i9, (float) i9, this.f10212d);
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        d(true);
        c();
    }

    private void a(float f9) {
        this.f10210b = f9;
        this.f10220n = f9 / 1.5f;
        this.f10219m = ((float) getWidth()) / 2.0f;
        this.f10214f = this.f10210b;
    }

    public final RectF b() {
        if (this.j == null) {
            d(false);
        }
        return this.j;
    }

    public final void c() {
        this.f10216h = true;
        postInvalidate();
    }

    /* renamed from: d */
    public final void e() {
        this.f10211c = Math.round(ba.d(di.L()) * di.e());
        int e9 = qj.a.e();
        int j5 = pl.j();
        this.f10209a = Math.round(ba.d(((Integer) di.c(fa.AnonymousClass11.e(), 2073139359, e9, -2073139318, new Object[0], hl.d(), j5)).intValue()) * di.e());
        int j9 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        a((float) ((Integer) di.c(pl.j(), -522567958, j9, 522567998, new Object[0], qj.a.e(), d9)).intValue());
        setLayerType(1, (Paint) null);
        Paint paint = new Paint(1);
        this.f10218l = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f10218l.setAlpha(0);
        this.f10218l.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(2, (Paint) null);
        Paint paint2 = new Paint(1);
        this.f10212d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f10212d.setStrokeWidth((float) Math.round((float) this.f10209a));
        this.f10212d.setColor(di.c(this.f10215g));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f10214f = floatValue;
        this.j = b(floatValue);
        this.f10211c = Math.min(Math.round(((((float) getWidth()) - (this.f10214f * 2.0f)) * 0.632f) / 2.0f), this.f10211c);
        c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable, Animator animator) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) this.f10209a, 0.0f});
        ofFloat.setDuration(100);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.addUpdateListener(new I0(this, 1));
        ofFloat.addListener(new C0480h0(runnable, 1));
        ofFloat.start();
    }

    private RectF b(float f9) {
        float width = (float) getWidth();
        float height = (float) getHeight();
        float f10 = (height - ((width - (f9 * 2.0f)) * 0.632f)) / 2.0f;
        return new RectF(f9, f10, width - f9, height - f10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f10214f = floatValue;
        this.j = b(floatValue);
        c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        this.f10212d.setStrokeWidth(((Float) valueAnimator.getAnimatedValue()).floatValue());
        c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Runnable runnable, Animator animator) {
        if (runnable != null) {
            runnable.run();
        }
    }

    private float a() {
        if (this.f10213e != e.SMALL_FOR_OVERZOOMED) {
            return 1.0f;
        }
        return 1.0f / (((((float) new Random().nextInt(Math.round(0.050000004f) + 1)) / 100.0f) + 0.1f) + 1.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f10214f, this.f10219m});
        ofFloat.setDuration(400);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.addUpdateListener(new I0(this, 2));
        ofFloat.addListener(new J0(this, runnable, 0));
        ofFloat.start();
    }

    public final void d(boolean z9) {
        if (!this.f10217i || z9) {
            this.f10217i = true;
            int width = getWidth();
            int height = getHeight();
            int j5 = pl.j();
            int d9 = gd.AnonymousClass9.d();
            float f9 = (float) width;
            float intValue = (f9 - (((float) ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue()) * 2.0f)) * a();
            float f10 = (float) height;
            float f11 = (f10 - (0.632f * intValue)) / 2.0f;
            float f12 = (f9 - intValue) / 2.0f;
            a(f12);
            RectF rectF = new RectF();
            this.j = rectF;
            rectF.set(f12, f11, f9 - f12, f10 - f11);
            ah.f9640h = this.j.centerX();
            ah.f9639g = this.j.centerY();
        }
    }

    public final void d(Runnable runnable) {
        D d9 = new D(this, runnable, 6);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f10214f, this.f10220n});
        ofFloat.setDuration(200);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new I0(this, 0));
        ofFloat.addListener(new Z(d9, 1));
        ofFloat.start();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(Runnable runnable, Animator animator) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
