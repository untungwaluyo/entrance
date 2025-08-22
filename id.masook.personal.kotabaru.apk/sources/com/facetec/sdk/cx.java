package com.facetec.sdk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;

class cx extends View {

    /* renamed from: p  reason: collision with root package name */
    private static final int f10697p = ((int) ba.d(10));

    /* renamed from: a  reason: collision with root package name */
    RectF f10698a;

    /* renamed from: b  reason: collision with root package name */
    protected Paint f10699b;

    /* renamed from: c  reason: collision with root package name */
    protected Paint f10700c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10701d;

    /* renamed from: e  reason: collision with root package name */
    protected RectF f10702e;

    /* renamed from: f  reason: collision with root package name */
    protected RectF f10703f;

    /* renamed from: g  reason: collision with root package name */
    protected final float f10704g = (ba.d(di.z()) * di.e());

    /* renamed from: h  reason: collision with root package name */
    AnimatorSet f10705h;

    /* renamed from: i  reason: collision with root package name */
    protected RectF f10706i;
    protected final float j = (ba.d(di.A()) * di.e());

    /* renamed from: k  reason: collision with root package name */
    private d f10707k;

    /* renamed from: l  reason: collision with root package name */
    private AnimatorSet f10708l;

    /* renamed from: m  reason: collision with root package name */
    AnimatorSet f10709m;

    /* renamed from: n  reason: collision with root package name */
    private Paint f10710n;

    /* renamed from: o  reason: collision with root package name */
    AnimatorSet f10711o;

    /* renamed from: r  reason: collision with root package name */
    private final Handler f10712r = new Handler();

    /* renamed from: s  reason: collision with root package name */
    private boolean f10713s = false;

    /* renamed from: t  reason: collision with root package name */
    private Animator f10714t = null;

    /* renamed from: com.facetec.sdk.cx$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10715a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.facetec.sdk.FaceTecExitAnimationStyle[] r0 = com.facetec.sdk.FaceTecExitAnimationStyle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10715a = r0
                com.facetec.sdk.FaceTecExitAnimationStyle r1 = com.facetec.sdk.FaceTecExitAnimationStyle.NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10715a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecExitAnimationStyle r1 = com.facetec.sdk.FaceTecExitAnimationStyle.RIPPLE_IN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10715a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecExitAnimationStyle r1 = com.facetec.sdk.FaceTecExitAnimationStyle.RIPPLE_OUT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10715a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecExitAnimationStyle r1 = com.facetec.sdk.FaceTecExitAnimationStyle.CIRCLE_FADE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cx.AnonymousClass3.<clinit>():void");
        }
    }

    public class d {

        /* renamed from: a  reason: collision with root package name */
        final Paint f10718a;

        /* renamed from: b  reason: collision with root package name */
        RectF f10719b = null;

        /* renamed from: c  reason: collision with root package name */
        final Paint f10720c;

        /* renamed from: d  reason: collision with root package name */
        float f10721d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        AnimatorSet f10722e = null;

        /* renamed from: f  reason: collision with root package name */
        private final int f10723f;

        /* renamed from: g  reason: collision with root package name */
        float f10724g = 0.0f;

        /* renamed from: h  reason: collision with root package name */
        private final ValueAnimator.AnimatorUpdateListener f10725h = new C0470c0(this, 2);

        /* renamed from: i  reason: collision with root package name */
        private final TimeInterpolator f10726i;
        private final int j;

        public d(Context context) {
            int e9 = dm.e(context, FaceTecSDK.f9398a.f9364m.progressColor1);
            int e10 = dm.e(context, FaceTecSDK.f9398a.f9364m.progressColor2);
            this.f10718a = e(e9);
            this.f10720c = e(e10);
            this.f10723f = di.a(context, FaceTecSDK.f9398a.f9364m.progressColor1);
            this.j = di.a(context, FaceTecSDK.f9398a.f9364m.progressColor2);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f10726i = new AccelerateDecelerateInterpolator();
            } else {
                this.f10726i = new AccelerateDecelerateInterpolator();
            }
        }

        private ObjectAnimator c(Paint paint, int i6) {
            long j5;
            paint.setAlpha(Math.max(0, i6 - 50));
            double d9 = (double) i6;
            ObjectAnimator ofInt = ObjectAnimator.ofInt(paint, "alpha", new int[]{(int) (0.8d * d9), (int) (d9 * 0.24d)});
            ofInt.setDuration(500);
            ofInt.setInterpolator(new DecelerateInterpolator());
            if (cx.this.j()) {
                j5 = 600;
            } else {
                j5 = 400;
            }
            ofInt.setStartDelay(j5);
            return ofInt;
        }

        private Paint e(int i6) {
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cx.this.j);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setColor(i6);
            return paint;
        }

        public final void setEndStrokePosition(float f9) {
            this.f10724g = f9;
        }

        public final void setStartStrokePosition(float f9) {
            this.f10721d = f9;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(ValueAnimator valueAnimator) {
            cx.this.invalidate();
        }

        public final void e() {
            float f9;
            AnimatorSet animatorSet = this.f10722e;
            if (animatorSet == null || !animatorSet.isStarted()) {
                if (this.f10719b == null) {
                    int i6 = FaceTecSDK.f9398a.f9364m.progressRadialOffset;
                    if (i6 == 0) {
                        cx cxVar = cx.this;
                        f9 = cxVar.j + cxVar.f10704g;
                    } else {
                        f9 = ba.d((int) (((float) i6) * di.e()));
                    }
                    RectF rectF = cx.this.f10706i;
                    this.f10719b = new RectF(rectF.left + f9, rectF.top + f9, rectF.right - f9, rectF.bottom - f9);
                }
                ObjectAnimator c9 = c(this.f10718a, this.f10723f);
                ObjectAnimator c10 = c(this.f10720c, this.j);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "startStrokePosition", new float[]{0.0f, 360.0f});
                boolean j5 = cx.this.j();
                ofFloat.addUpdateListener(this.f10725h);
                ofFloat.setInterpolator(this.f10726i);
                long j9 = 800;
                ofFloat.setDuration(j5 ? 1000 : 800);
                this.f10724g = 0.0f;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "endStrokePosition", new float[]{0.0f, 360.0f});
                if (j5) {
                    j9 = 1000;
                }
                ofFloat2.setDuration(j9);
                ofFloat2.addUpdateListener(this.f10725h);
                ofFloat2.setInterpolator(this.f10726i);
                ofFloat2.setStartDelay(j5 ? 200 : 100);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f10722e = animatorSet2;
                animatorSet2.playTogether(new Animator[]{ofFloat, ofFloat2, c9, c10});
                this.f10722e.start();
            }
        }
    }

    public cx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        post(new C(this, 8));
    }

    private void e() {
        if (this.f10710n != null) {
            Context context = getContext();
            this.f10700c.setColor(di.o(context));
            this.f10710n.setColor(di.n(context));
        }
    }

    public final void d() {
        d dVar = this.f10707k;
        if (dVar != null) {
            dVar.e();
        }
    }

    public final int f() {
        return (int) this.f10702e.bottom;
    }

    public final void g() {
        setOvalHasExpanded(false);
        d(this.f10711o);
    }

    public final RectF h() {
        c(false);
        return this.f10702e;
    }

    public final boolean j() {
        return this.f10701d;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f10702e != null) {
            Canvas canvas2 = canvas;
            canvas2.drawRect(-400.0f, -400.0f, (float) (getWidth() + 800), (float) (getHeight() + 800), this.f10710n);
            canvas.drawOval(this.f10702e, this.f10699b);
            canvas.drawOval(this.f10706i, this.f10700c);
        }
        d dVar = this.f10707k;
        if (dVar != null && dVar.f10722e != null) {
            float f9 = dVar.f10721d;
            float f10 = -(f9 - dVar.f10724g);
            canvas.drawArc(dVar.f10719b, f9, f10, false, dVar.f10720c);
            Canvas canvas3 = canvas;
            canvas3.drawArc(dVar.f10719b, (dVar.f10721d + 180.0f) % 360.0f, f10, false, dVar.f10718a);
        }
    }

    public void setOvalHasExpanded(boolean z9) {
        this.f10701d = z9;
    }

    public void setOvalStrokeWidth(int i6) {
        if (this.f10700c == null) {
            a();
            e();
        }
        this.f10700c.setStrokeWidth((float) i6);
        invalidate();
    }

    public void setTransparentBackground() {
        if (this.f10710n == null) {
            a();
            e();
        }
        this.f10710n.setColor(0);
        invalidate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AnimatorSet animatorSet) {
        if (animatorSet != null) {
            animatorSet.start();
        } else {
            C0497q.d(getContext(), C0469c.NON_FATAL_ERROR, "animatorSet is null unexpectedly.", (Throwable) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        c(false);
        a();
        float width = this.f10698a.width() / this.f10702e.width();
        float height = this.f10698a.height() / this.f10702e.height();
        Property property = View.SCALE_X;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, property, new float[]{1.0f, width});
        Property property2 = View.SCALE_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, property2, new float[]{1.0f, height});
        AnimatorSet animatorSet = new AnimatorSet();
        this.f10705h = animatorSet;
        animatorSet.setInterpolator(new OvershootInterpolator(0.8f));
        this.f10705h.setDuration(1600);
        this.f10705h.playTogether(new Animator[]{ofFloat, ofFloat2});
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f10708l = animatorSet2;
        animatorSet2.setDuration(0);
        this.f10708l.playTogether(new Animator[]{ofFloat, ofFloat2});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, property, new float[]{1.0f, width});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, property2, new float[]{1.0f, height});
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f10709m = animatorSet3;
        animatorSet3.setInterpolator(new OvershootInterpolator(1.5f));
        this.f10709m.setDuration(1200);
        this.f10709m.playTogether(new Animator[]{ofFloat3, ofFloat4});
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this, property, new float[]{width, 1.0f});
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this, property2, new float[]{height, 1.0f});
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f10711o = animatorSet4;
        animatorSet4.setDuration(700);
        this.f10711o.playTogether(new Animator[]{ofFloat5, ofFloat6});
    }

    public final void c() {
        e();
        invalidate();
    }

    public final void d(AnimatorSet animatorSet) {
        this.f10714t = animatorSet;
        this.f10712r.post(new D(this, animatorSet, 14));
    }

    private void a() {
        setLayerType(1, (Paint) null);
        Paint paint = new Paint(1);
        this.f10699b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f10699b.setAlpha(0);
        this.f10699b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(2, (Paint) null);
        Paint paint2 = new Paint(1);
        this.f10700c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f10700c.setStrokeWidth(this.f10704g);
        String[] strArr = {"Nokia 2.2", "Nokia_2_2", "G5", "G5_Plus", "LM-X320", "LM-X420", "LM-X520", "LM-X525", "JAT-L29", "Infinix X650B", "moto e(6) plus", "Multilaser_G_Max"};
        for (int i6 = 0; i6 < 12; i6++) {
            if (Build.MODEL.equals(strArr[i6])) {
                this.f10700c.setAntiAlias(false);
            }
        }
        Paint paint3 = new Paint(1);
        this.f10710n = paint3;
        paint3.setStyle(Paint.Style.FILL);
        e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable, Animator animator) {
        setVisibility(4);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void c(boolean z9) {
        try {
            if (!this.f10713s || z9) {
                this.f10713s = true;
                int width = getWidth();
                int height = di.e() < 1.0f ? dm.b().heightPixels : getHeight();
                float f9 = (float) width;
                float f10 = 0.65f * f9;
                float f11 = (f9 - f10) / 2.0f;
                float height2 = (((float) getHeight()) - (f10 * 1.48f)) / 2.0f;
                RectF rectF = new RectF();
                this.f10702e = rectF;
                rectF.set(f11, height2, f9 - f11, ((float) getHeight()) - height2);
                RectF rectF2 = new RectF();
                this.f10706i = rectF2;
                RectF rectF3 = this.f10702e;
                float f12 = rectF3.left;
                float f13 = this.f10704g;
                rectF2.set((f13 / 2.0f) + f12, (f13 / 2.0f) + rectF3.top, rectF3.right - (f13 / 2.0f), rectF3.bottom - (f13 / 2.0f));
                RectF rectF4 = new RectF();
                this.f10703f = rectF4;
                RectF rectF5 = this.f10702e;
                float f14 = rectF5.left;
                float f15 = this.f10704g;
                rectF4.set(f14 + f15, rectF5.top + f15, rectF5.right - f15, rectF5.bottom - f15);
                float f16 = 0.98f * f9;
                float f17 = (f9 - f16) / 2.0f;
                float f18 = f16 * 1.7f;
                float f19 = (float) (height - (f10697p << 1));
                if (f19 <= f18) {
                    f18 = f19;
                }
                float height3 = (((float) getHeight()) - f18) / 2.0f;
                RectF rectF6 = new RectF();
                this.f10698a = rectF6;
                rectF6.set(f17, height3, f9 - f17, ((float) getHeight()) - height3);
                this.f10707k = new d(getContext());
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.Runnable r10, boolean r11) {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            r2 = 2
            r9.c()
            if (r11 == 0) goto L_0x000d
            com.facetec.sdk.FaceTecCustomization r11 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecExitAnimationStyle r11 = r11.f9368r
            goto L_0x0011
        L_0x000d:
            com.facetec.sdk.FaceTecCustomization r11 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecExitAnimationStyle r11 = r11.f9367p
        L_0x0011:
            int[] r3 = com.facetec.sdk.cx.AnonymousClass3.f10715a
            int r4 = r11.ordinal()
            r3 = r3[r4]
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 800(0x320, float:1.121E-42)
            if (r3 == r2) goto L_0x002b
            r6 = 3
            r7 = 1074161254(0x40066666, float:2.1)
            r8 = 1072064102(0x3fe66666, float:1.8)
            if (r3 == r6) goto L_0x003d
            r6 = 4
            if (r3 == r6) goto L_0x002e
        L_0x002b:
            r7 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0040
        L_0x002e:
            android.content.Context r3 = r9.getContext()
            int r3 = com.facetec.sdk.di.n((android.content.Context) r3)
            android.graphics.Paint r4 = r9.f10700c
            r4.setColor(r3)
            r5 = 1000(0x3e8, float:1.401E-42)
        L_0x003d:
            r4 = 1072064102(0x3fe66666, float:1.8)
        L_0x0040:
            com.facetec.sdk.FaceTecExitAnimationStyle r3 = com.facetec.sdk.FaceTecExitAnimationStyle.NONE
            if (r11 == r3) goto L_0x0091
            android.util.Property r11 = android.view.View.SCALE_X
            float r3 = r9.getScaleX()
            float[] r6 = new float[r2]
            r6[r0] = r3
            r6[r1] = r4
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofFloat(r9, r11, r6)
            android.util.Property r3 = android.view.View.SCALE_Y
            float r4 = r9.getScaleY()
            float[] r6 = new float[r2]
            r6[r0] = r4
            r6[r1] = r7
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r9, r3, r6)
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            long r5 = (long) r5
            r4.setDuration(r5)
            android.view.animation.DecelerateInterpolator r5 = new android.view.animation.DecelerateInterpolator
            r5.<init>()
            r4.setInterpolator(r5)
            android.animation.Animator[] r2 = new android.animation.Animator[r2]
            r2[r0] = r11
            r2[r1] = r3
            r4.playTogether(r2)
            com.facetec.sdk.J0 r11 = new com.facetec.sdk.J0
            r11.<init>(r9, r10, r1)
            r4.addListener(r11)
            com.facetec.sdk.cx$5 r10 = new com.facetec.sdk.cx$5
            r10.<init>()
            r4.addListener(r10)
            r9.d(r4)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cx.b(java.lang.Runnable, boolean):void");
    }
}
