package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.facebook.stetho.websocket.CloseCodes;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

final class bx {

    /* renamed from: a  reason: collision with root package name */
    static boolean f10309a = false;

    /* renamed from: b  reason: collision with root package name */
    boolean f10310b = false;

    /* renamed from: c  reason: collision with root package name */
    boolean f10311c = false;

    /* renamed from: d  reason: collision with root package name */
    boolean f10312d = false;

    /* renamed from: e  reason: collision with root package name */
    float f10313e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10314f = false;

    /* renamed from: g  reason: collision with root package name */
    private Integer f10315g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10316h = false;

    /* renamed from: i  reason: collision with root package name */
    private ValueAnimator f10317i;
    final de j;

    /* renamed from: m  reason: collision with root package name */
    private final WeakReference<bg> f10318m;

    /* renamed from: n  reason: collision with root package name */
    private Integer f10319n;

    /* renamed from: o  reason: collision with root package name */
    private Integer f10320o;

    public bx(Activity activity) {
        this.f10318m = new WeakReference<>((bg) activity);
        this.j = new de();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.f10312d = false;
        this.f10311c = true;
        c(e(), this.j.a(), 0);
        f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(FaceTecSessionActivity faceTecSessionActivity) {
        new Handler(Looper.getMainLooper()).postDelayed(new L0(this, 2), 500);
        Integer num = this.f10319n;
        ValueAnimator a3 = ba.a((View) faceTecSessionActivity.f10039v, num.intValue(), dm.e(faceTecSessionActivity, di.T()));
        a3.addUpdateListener(new N0(this, 0));
        a3.start();
        Integer num2 = this.f10315g;
        ValueAnimator a7 = ba.a(faceTecSessionActivity.f10008K, num2.intValue(), dm.e(faceTecSessionActivity, di.X()));
        a7.addUpdateListener(new N0(this, 1));
        a7.start();
        Integer num3 = this.f10320o;
        int f9 = di.f((Context) faceTecSessionActivity);
        ValueAnimator c9 = ba.c(new ArrayList(Arrays.asList(new View[]{faceTecSessionActivity.x, faceTecSessionActivity.f10038u, faceTecSessionActivity.f10040w})), (GradientDrawable) faceTecSessionActivity.x.getBackground(), (int) (ba.d(di.o()) * di.e()), num3.intValue(), f9);
        c9.addUpdateListener(new C0466a0(this, faceTecSessionActivity, 5));
        c9.start();
        if (faceTecSessionActivity.f10025g != null) {
            faceTecSessionActivity.f10025g.o();
        }
        if (faceTecSessionActivity.f10024f != null) {
            faceTecSessionActivity.f10024f.o();
        }
    }

    private void f() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10318m.get();
        if (this.f10315g == null) {
            this.f10315g = Integer.valueOf(dm.e(faceTecSessionActivity, FaceTecSDK.f9398a.f9358f.backgroundColor));
        }
        if (this.f10319n == null) {
            this.f10319n = Integer.valueOf(dm.e(faceTecSessionActivity, FaceTecSDK.f9398a.j.backgroundColors));
        }
        if (this.f10320o == null) {
            this.f10320o = Integer.valueOf(dm.e(faceTecSessionActivity, FaceTecSDK.f9398a.f9366o.borderColor));
        }
        faceTecSessionActivity.runOnUiThread(new D(this, faceTecSessionActivity, 7));
    }

    private float g() {
        return ((float) Settings.System.getInt(((FaceTecSessionActivity) this.f10318m.get()).getContentResolver(), "screen_brightness")) / 255.0f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        ValueAnimator valueAnimator = this.f10317i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f10317i.removeAllUpdateListeners();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.f10312d = false;
        this.f10311c = true;
        c(e(), this.j.d(), 0);
        f();
    }

    public final void a() {
        if (this.f10317i != null && e() != this.f10313e) {
            this.f10310b = true;
            c(e(), this.f10313e, 0);
            new Handler().postDelayed(new L0(this, 3), 800);
        }
    }

    public final void b() {
        this.f10312d = false;
        this.f10314f = false;
        ValueAnimator valueAnimator = this.f10317i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f10317i.removeAllUpdateListeners();
        }
    }

    public final void c(Boolean bool) {
        if (FaceTecSDK.c()) {
            return;
        }
        if (this.f10316h && bool.booleanValue()) {
            return;
        }
        if (!f10309a || !bool.booleanValue()) {
            if (bool.booleanValue()) {
                FaceTecSDK.f9399b = FaceTecSDK.c.LOW_LIGHT_FROM_SENSOR;
            } else {
                if (cp.B()) {
                    FaceTecSDK.f9399b = FaceTecSDK.c.LOW_LIGHT_FROM_PHX_ENV;
                } else {
                    FaceTecSDK.f9399b = FaceTecSDK.c.LOW_LIGHT_FROM_PHX_FACE;
                }
                this.f10316h = true;
            }
            cp.M(as.f9806Y, bool.booleanValue());
            cp.y();
            FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10318m.get();
            if (faceTecSessionActivity != null) {
                faceTecSessionActivity.runOnUiThread(new L0(this, 0));
            }
        }
    }

    public final void d() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10318m.get();
        if (faceTecSessionActivity != null) {
            if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM && FaceTecSDK.f9398a.f9362k.f9348d != null) {
                int aP = di.aP();
                ImageView imageView = faceTecSessionActivity.f10041y;
                if (!(imageView == null || aP == 0)) {
                    imageView.setImageDrawable(e.e(faceTecSessionActivity, aP));
                }
            }
            int aH = di.aH();
            if (FaceTecSDK.f9398a.f9358f.showBrandingImage && aH != 0) {
                faceTecSessionActivity.f10009L.setImageDrawable(e.e(faceTecSessionActivity, aH));
            }
            faceTecSessionActivity.f10039v.setBackground(di.s((Context) faceTecSessionActivity));
            if (faceTecSessionActivity.f10025g != null) {
                faceTecSessionActivity.f10025g.k();
            }
            if (faceTecSessionActivity.f10024f != null) {
                faceTecSessionActivity.f10024f.k();
            }
        }
    }

    public final void c() {
        FaceTecSDK.c cVar = FaceTecSDK.f9399b;
        FaceTecSDK.c cVar2 = FaceTecSDK.c.BRIGHT_LIGHT;
        if (cVar != cVar2) {
            FaceTecSDK.f9399b = cVar2;
            this.f10316h = true;
            cp.w();
            FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10318m.get();
            if (faceTecSessionActivity != null) {
                faceTecSessionActivity.runOnUiThread(new L0(this, 1));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(ValueAnimator valueAnimator) {
        this.f10319n = (Integer) valueAnimator.getAnimatedValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(FaceTecSessionActivity faceTecSessionActivity, ValueAnimator valueAnimator) {
        if (faceTecSessionActivity != null) {
            WindowManager.LayoutParams attributes = faceTecSessionActivity.getWindow().getAttributes();
            attributes.screenBrightness = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            faceTecSessionActivity.getWindow().setAttributes(attributes);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(FaceTecSessionActivity faceTecSessionActivity, ValueAnimator valueAnimator) {
        this.f10320o = (Integer) valueAnimator.getAnimatedValue();
        faceTecSessionActivity.x.invalidate();
        faceTecSessionActivity.f10038u.invalidate();
        faceTecSessionActivity.f10040w.invalidate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(float f9, float f10, Animator animator) {
        if (this.f10311c || this.f10310b) {
            this.f10311c = false;
            this.f10310b = false;
        } else if (this.f10312d && cp.i() == cm.ZOOM_CLOSE && !this.f10314f && f9 == this.j.a()) {
            this.f10314f = true;
            c(this.j.d(), this.j.f10785d ? 0.5f : 0.8f, CloseCodes.NORMAL_CLOSURE);
        } else if (this.f10312d) {
            c(f9, f10, CloseCodes.NORMAL_CLOSURE);
        }
    }

    public final void c(float f9, float f10, int i6) {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10318m.get();
        int i9 = this.f10310b ? 750 : 1500;
        ValueAnimator valueAnimator = this.f10317i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f10317i.removeAllUpdateListeners();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f9, f10});
        this.f10317i = ofFloat;
        ofFloat.setDuration((long) i9);
        this.f10317i.addUpdateListener(new C0470c0(faceTecSessionActivity, 1));
        this.f10317i.setInterpolator(new LinearInterpolator());
        this.f10317i.setStartDelay((long) i6);
        this.f10317i.addListener(new M0(this, f10, f9));
        this.f10317i.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(ValueAnimator valueAnimator) {
        this.f10315g = (Integer) valueAnimator.getAnimatedValue();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:11|12|18) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return g();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float e() {
        /*
            r4 = this;
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r0 = r4.f10318m
            java.lang.Object r0 = r0.get()
            com.facetec.sdk.FaceTecSessionActivity r0 = (com.facetec.sdk.FaceTecSessionActivity) r0
            r1 = 1056964608(0x3f000000, float:0.5)
            if (r0 != 0) goto L_0x000d
            return r1
        L_0x000d:
            android.view.Window r2 = r0.getWindow()
            android.view.WindowManager$LayoutParams r2 = r2.getAttributes()
            float r2 = r2.screenBrightness
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x003e
            android.content.ContentResolver r2 = r0.getContentResolver()     // Catch:{ SettingNotFoundException -> 0x003f }
            java.lang.String r3 = "screen_brightness_mode"
            int r2 = android.provider.Settings.System.getInt(r2, r3)     // Catch:{ SettingNotFoundException -> 0x003f }
            r3 = 1
            if (r2 != r3) goto L_0x0039
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch:{ SettingNotFoundException -> 0x0034 }
            java.lang.String r2 = "screen_auto_brightness_adj"
            float r1 = android.provider.Settings.System.getFloat(r0, r2)     // Catch:{ SettingNotFoundException -> 0x0034 }
            goto L_0x003f
        L_0x0034:
            float r1 = r4.g()     // Catch:{ SettingNotFoundException -> 0x003f }
            goto L_0x003f
        L_0x0039:
            float r1 = r4.g()     // Catch:{ SettingNotFoundException -> 0x003f }
            goto L_0x003f
        L_0x003e:
            r1 = r2
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bx.e():float");
    }
}
