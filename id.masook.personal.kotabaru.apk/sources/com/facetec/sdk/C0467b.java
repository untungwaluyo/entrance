package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.fa;
import com.facetec.sdk.fu;
import com.facetec.sdk.gd;
import com.facetec.sdk.ox;

/* renamed from: com.facetec.sdk.b  reason: case insensitive filesystem */
class C0467b extends AppCompatButton {

    /* renamed from: a  reason: collision with root package name */
    private Typeface f9921a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f9922b;

    /* renamed from: c  reason: collision with root package name */
    private int f9923c;

    /* renamed from: d  reason: collision with root package name */
    private int f9924d;

    /* renamed from: e  reason: collision with root package name */
    boolean f9925e = false;

    /* renamed from: f  reason: collision with root package name */
    private int f9926f;

    /* renamed from: g  reason: collision with root package name */
    private int f9927g;

    /* renamed from: h  reason: collision with root package name */
    private int f9928h;

    /* renamed from: i  reason: collision with root package name */
    private int f9929i = HttpStatus.HTTP_OK;
    private int j;

    /* renamed from: k  reason: collision with root package name */
    private e f9930k = e.Guidance;

    /* renamed from: l  reason: collision with root package name */
    private boolean f9931l = false;

    /* renamed from: m  reason: collision with root package name */
    private ValueAnimator f9932m = new ValueAnimator();

    /* renamed from: n  reason: collision with root package name */
    private FaceTecSDK.c f9933n = FaceTecSDK.c.NORMAL;

    /* renamed from: o  reason: collision with root package name */
    private boolean f9934o = false;

    /* renamed from: p  reason: collision with root package name */
    private ValueAnimator f9935p = new ValueAnimator();

    /* renamed from: r  reason: collision with root package name */
    private ValueAnimator f9936r = new ValueAnimator();

    /* renamed from: com.facetec.sdk.b$2  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f9937e;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.facetec.sdk.b$e[] r0 = com.facetec.sdk.C0467b.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9937e = r0
                com.facetec.sdk.b$e r1 = com.facetec.sdk.C0467b.e.Guidance     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9937e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.b$e r1 = com.facetec.sdk.C0467b.e.IDScan     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9937e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.b$e r1 = com.facetec.sdk.C0467b.e.OCRConfirmation     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0467b.AnonymousClass2.<clinit>():void");
        }
    }

    /* renamed from: com.facetec.sdk.b$e */
    public enum e {
        Guidance,
        IDScan,
        OCRConfirmation
    }

    public C0467b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a() {
        if (!this.f9931l) {
            ba.b((View) this);
            this.f9931l = true;
            Context context = getContext();
            this.f9922b = K.e.e(context, R.drawable.facetec_button_background);
            int i6 = AnonymousClass2.f9937e[this.f9930k.ordinal()];
            if (i6 == 1) {
                this.f9924d = dm.e(context, isEnabled() ? di.ac() : di.ab());
                this.f9923c = dm.e(context, isEnabled() ? ((Integer) di.c(qn.c(), 393240151, ox.e.d(), -393240150, new Object[0], gd.AnonymousClass8.d(), gd.AnonymousClass8.d())).intValue() : di.Y());
                this.f9928h = dm.e(context, ((Integer) di.c(gd.AnonymousClass9.d(), 799622447, hl.d(), -799622429, new Object[0], gd.AnonymousClass9.d(), rg.a())).intValue());
                this.f9927g = di.s();
                this.j = di.I();
                this.f9926f = 20;
                this.f9921a = FaceTecSDK.f9398a.j.buttonFont;
            } else if (i6 == 2) {
                this.f9924d = dm.e(context, isEnabled() ? di.af() : di.ak());
                this.f9923c = dm.e(context, isEnabled() ? di.ad() : ((Integer) di.c(hk.d(), -254265719, ox.e.d(), 254265753, new Object[0], gd.AnonymousClass8.d(), rg.a())).intValue());
                this.f9928h = dm.e(context, di.ai());
                this.f9927g = di.q();
                this.j = di.F();
                this.f9926f = 20;
                this.f9921a = FaceTecSDK.f9398a.f9359g.buttonFont;
            } else if (i6 == 3) {
                this.f9924d = dm.e(context, isEnabled() ? di.aq() : di.ao());
                this.f9923c = dm.e(context, isEnabled() ? di.aj() : di.ap());
                this.f9928h = dm.e(context, di.ar());
                this.f9927g = di.p();
                this.j = di.H();
                this.f9926f = 20;
                this.f9921a = FaceTecSDK.f9398a.f9360h.buttonFont;
            }
            setTextSize(2, ((float) this.f9926f) * di.a() * di.e());
            setTypeface(this.f9921a);
            setMaxLines(1);
            d(false);
            setOnTouchListener(new W(this, 0));
        }
    }

    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        d(false);
    }

    private void c() {
        this.f9932m.cancel();
        this.f9936r.cancel();
        this.f9935p.cancel();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Runnable runnable, View view) {
        d(false, true);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void b(Runnable runnable) {
        setOnClickListener(new P(this, runnable, 1));
    }

    public final void d() {
        this.f9930k = e.IDScan;
        this.f9931l = false;
        a();
    }

    public final void b() {
        this.f9930k = e.OCRConfirmation;
        this.f9931l = false;
        a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(float f9, ValueAnimator valueAnimator) {
        this.f9928h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        dm.d(this.f9922b, ((Integer) valueAnimator.getAnimatedValue()).intValue(), Math.round(ba.d(this.f9927g) * f9), (double) (ba.d(this.j) * f9));
        setBackground(this.f9922b);
        postInvalidate();
    }

    private void d(boolean z9) {
        int i6;
        int i9;
        int i10;
        if (this.f9925e) {
            c();
        }
        this.f9925e = true;
        Context context = getContext();
        float e9 = di.e();
        int i11 = z9 ? this.f9929i : 0;
        int i12 = this.f9924d;
        int i13 = this.f9928h;
        int i14 = this.f9923c;
        int i15 = AnonymousClass2.f9937e[this.f9930k.ordinal()];
        if (i15 == 1) {
            i9 = dm.e(context, ((Integer) di.c(gd.AnonymousClass9.d(), 799622447, hl.d(), -799622429, new Object[0], gd.AnonymousClass9.d(), rg.a())).intValue());
            if (!isEnabled()) {
                i6 = dm.e(context, di.ab());
                i10 = dm.e(context, di.Y());
            } else if (this.f9934o) {
                i6 = dm.e(context, ((Integer) di.c(fa.AnonymousClass11.e(), 550563233, fa.AnonymousClass11.e(), -550563202, new Object[0], hk.d(), fa.AnonymousClass11.e())).intValue());
                i10 = dm.e(context, di.Z());
            } else {
                i6 = dm.e(context, di.ac());
                i10 = dm.e(context, ((Integer) di.c(qn.c(), 393240151, ox.e.d(), -393240150, new Object[0], gd.AnonymousClass8.d(), gd.AnonymousClass8.d())).intValue());
            }
        } else if (i15 == 2) {
            i9 = dm.e(context, di.ai());
            if (!isEnabled()) {
                i6 = dm.e(context, di.ak());
                i10 = dm.e(context, ((Integer) di.c(hk.d(), -254265719, ox.e.d(), 254265753, new Object[0], gd.AnonymousClass8.d(), rg.a())).intValue());
            } else if (this.f9934o) {
                i6 = dm.e(context, ((Integer) di.c(fu.e.c(), 1309003535, ox.e.d(), -1309003524, new Object[0], ga.a(), hl.d())).intValue());
                i10 = dm.e(context, ((Integer) di.c(ga.a(), 390847419, gd.AnonymousClass9.d(), -390847419, new Object[0], ga.a(), gd.AnonymousClass8.d())).intValue());
            } else {
                i6 = dm.e(context, di.af());
                i10 = dm.e(context, di.ad());
            }
        } else if (i15 != 3) {
            i10 = 0;
            i9 = 0;
            i6 = 0;
        } else {
            i9 = dm.e(context, di.ar());
            if (!isEnabled()) {
                i6 = dm.e(context, di.ao());
                i10 = dm.e(context, di.ap());
            } else if (this.f9934o) {
                i6 = dm.e(context, di.an());
                i10 = dm.e(context, di.al());
            } else {
                i6 = dm.e(context, di.aq());
                i10 = dm.e(context, di.aj());
            }
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i12), Integer.valueOf(i6)});
        this.f9932m = ofObject;
        long j5 = (long) i11;
        ofObject.setDuration(j5);
        this.f9932m.addUpdateListener(new X(this, 0));
        this.f9932m.start();
        ValueAnimator ofObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i13), Integer.valueOf(i9)});
        this.f9936r = ofObject2;
        ofObject2.setDuration(j5);
        this.f9936r.addUpdateListener(new Y(this, e9));
        this.f9936r.start();
        ValueAnimator ofObject3 = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i14), Integer.valueOf(i10)});
        this.f9935p = ofObject3;
        ofObject3.setDuration(j5);
        this.f9935p.addUpdateListener(new X(this, 1));
        this.f9935p.addListener(new Z(this, 0));
        this.f9935p.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        this.f9924d = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        dm.c(this.f9922b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public final void e(boolean z9, boolean z10) {
        if (isEnabled() != z9) {
            super.setEnabled(z9);
            this.f9929i = HttpStatus.HTTP_OK;
            d(z10);
        } else if (!this.f9925e) {
            d(false);
        }
    }

    public final void e() {
        FaceTecSDK.c cVar = this.f9933n;
        FaceTecSDK.c cVar2 = FaceTecSDK.f9399b;
        if (cVar != cVar2) {
            this.f9933n = cVar2;
            this.f9929i = CloseCodes.NORMAL_CLOSURE;
            d(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (!isEnabled()) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            d(true, false);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > ((float) getWidth()) || motionEvent.getY() < 0.0f || motionEvent.getY() > ((float) getHeight())) {
            d(false, true);
        } else if (motionEvent.getAction() == 1) {
            performClick();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.f9923c = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Animator animator) {
        this.f9925e = false;
    }

    private void d(boolean z9, boolean z10) {
        if (this.f9934o != z9 && isEnabled()) {
            this.f9934o = z9;
            d(z10);
        }
    }
}
