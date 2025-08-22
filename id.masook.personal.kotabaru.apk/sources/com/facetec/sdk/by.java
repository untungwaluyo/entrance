package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewPropertyAnimator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.aq;
import com.facetec.sdk.dy;
import com.facetec.sdk.fu;
import com.facetec.sdk.gd;
import java.lang.ref.WeakReference;
import java.util.Objects;

final class by {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<bg> f10321a;

    /* renamed from: b  reason: collision with root package name */
    final dy.c f10322b = new dy.c() {

        /* renamed from: b  reason: collision with root package name */
        public static int f10330b;

        /* renamed from: e  reason: collision with root package name */
        public static int f10331e;

        public static int e() {
            int i6 = f10330b;
            int i9 = i6 % 6222919;
            f10330b = i6 + 1;
            if (i9 != 0) {
                return f10331e;
            }
            int id2 = (int) Thread.currentThread().getId();
            f10331e = id2;
            return id2;
        }

        public final void a(dy.a aVar) {
            by.c(by.this, aVar.f11002e.optString("debug", ""));
        }

        public final void a(dz dzVar, String str) {
            by.d(by.this, dzVar, str);
        }
    };

    /* renamed from: c  reason: collision with root package name */
    dy f10323c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final cu f10324d;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f10325e = new Handler(Looper.getMainLooper());

    /* renamed from: f  reason: collision with root package name */
    private boolean f10326f = false;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f10327h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10328i = false;

    public by(cu cuVar, boolean z9, Activity activity) {
        this.f10324d = cuVar;
        this.f10327h = z9;
        this.f10321a = new WeakReference<>((bg) activity);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() {
        e(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() {
        b(di.b(cf.STARTING, this.f10327h));
        this.f10324d.f10647c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10324d.getActivity();
        if (faceTecSessionActivity != null) {
            FaceTecCancelButtonCustomization.ButtonLocation buttonLocation = FaceTecSDK.f9398a.f9362k.f9347c;
            FaceTecCancelButtonCustomization.ButtonLocation buttonLocation2 = FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM;
            if (buttonLocation != buttonLocation2 && FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
                this.f10324d.f10653i.setVisibility(0);
            } else if (FaceTecSDK.f9398a.f9362k.f9347c == buttonLocation2) {
                faceTecSessionActivity.f10041y.setVisibility(0);
                faceTecSessionActivity.f10041y.setAlpha(0.0f);
            }
            if (!dy.b(this.f10324d.getActivity()) || dy.e(faceTecSessionActivity)) {
                b(di.b(cf.STARTING, this.f10327h));
            } else {
                a(true);
                faceTecSessionActivity.D();
                b(di.b(cf.DISABLED, this.f10327h));
            }
            this.f10324d.f10645a.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            this.f10324d.d().animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            c(true);
            this.f10324d.d(new O0(this, 12), 100);
        }
    }

    private void a() {
        this.f10324d.f10648d.setImageDrawable((Drawable) null);
    }

    private void b(String str) {
        if (this.f10324d.getActivity() != null) {
            this.f10324d.a(new D(this, str, 8));
        }
    }

    private void c(boolean z9) {
        float f9 = z9 ? 1.0f : 0.0f;
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10324d.getActivity();
        if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            this.f10324d.f10653i.animate().alpha(f9).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            this.f10324d.f10653i.setEnabled(z9);
            return;
        }
        faceTecSessionActivity.f10041y.animate().alpha(f9).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        faceTecSessionActivity.f10041y.setEnabled(z9);
    }

    private void e(boolean z9) {
        a();
        this.f10324d.a(new P0(this, z9, 1));
    }

    private void f() {
        Handler handler = this.f10325e;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(boolean z9) {
        int i6;
        int i9;
        int i10 = 0;
        if (this.f10327h) {
            int c9 = fu.e.c();
            int a3 = rg.a();
            i9 = ((Integer) di.c(gd.AnonymousClass9.d(), -631119403, c9, 631119441, new Object[0], gd.AnonymousClass8.d(), a3)).intValue();
            i6 = di.be();
        } else {
            int f9 = eh.f();
            int c10 = fu.e.c();
            i9 = ((Integer) di.c(hq.c(), 2004500, f9, -2004481, new Object[0], pl.j(), c10)).intValue();
            i6 = di.bf();
        }
        Activity activity = this.f10324d.getActivity();
        if (z9 && i6 != 0) {
            i10 = i6;
        } else if (!z9 && i9 != 0) {
            i10 = i9;
        }
        if (i10 != 0) {
            dm.a(this.f10324d.f10648d, i10, new Animatable2Compat$AnimationCallback() {
                /* access modifiers changed from: private */
                public /* synthetic */ void d() {
                    dm.a(by.this.f10324d.f10648d);
                }

                public final void onAnimationEnd(Drawable drawable) {
                    by.this.f10324d.a(new C(this, 3));
                }
            }, true);
            return;
        }
        this.f10324d.f10648d.getLayoutParams().width = (int) (((float) this.f10324d.f10648d.getLayoutParams().height) * 0.875f);
        this.f10324d.f10648d.requestLayout();
        Drawable e9 = e.e(activity, R.drawable.facetec_internal_nfc);
        if (e9 != null) {
            this.f10324d.f10648d.setImageDrawable(e9);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(boolean z9) {
        j();
        if (z9) {
            ViewPropertyAnimator listener = this.f10324d.f10647c.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null);
            cu cuVar = this.f10324d;
            Objects.requireNonNull(cuVar);
            listener.withEndAction(new aq.c(new O0(this, 2))).start();
            return;
        }
        this.f10324d.g((Runnable) new O0(this, 3));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        if (!this.f10328i) {
            int i6 = (this.f10324d.f10650f.getAlpha() != 1.0f || !this.f10324d.f10650f.isEnabled()) ? 4000 : 0;
            b(false);
            Handler handler = this.f10325e;
            cu cuVar = this.f10324d;
            Objects.requireNonNull(cuVar);
            handler.postDelayed(new aq.c(new O0(this, 4)), (long) i6);
        }
    }

    private void j() {
        int i6;
        if (!((FaceTecSessionActivity) this.f10321a.get()).f10034q) {
            if (this.f10324d.f10650f.getAlpha() == 1.0f) {
                i6 = 0;
            } else {
                i6 = bd.f9991e ? 30000 : 6000;
            }
            f();
            a(false);
            b(false);
            Handler handler = this.f10325e;
            cu cuVar = this.f10324d;
            Objects.requireNonNull(cuVar);
            handler.postDelayed(new aq.c(new O0(this, 6)), (long) i6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() {
        a();
        this.f10324d.d().setVisibility(8);
        this.f10324d.f10646b.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.f10324d.f10650f.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        a(true);
        c(false);
        ViewPropertyAnimator listener = this.f10324d.f10645a.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null);
        cu cuVar = this.f10324d;
        Objects.requireNonNull(cuVar);
        listener.withEndAction(new aq.c(new O0(this, 0))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() {
        C0467b bVar = this.f10324d.f10650f;
        bVar.e(false, bVar.getAlpha() > 0.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        a(true);
        c(false);
        this.f10324d.f10648d.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        ViewPropertyAnimator listener = this.f10324d.f10647c.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null);
        cu cuVar = this.f10324d;
        Objects.requireNonNull(cuVar);
        listener.withEndAction(new aq.c(new O0(this, 13))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() {
        j();
        this.f10324d.f10648d.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        ViewPropertyAnimator listener = this.f10324d.f10647c.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null);
        cu cuVar = this.f10324d;
        Objects.requireNonNull(cuVar);
        listener.withEndAction(new aq.c(new O0(this, 7))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() {
        e(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        b(di.b(cf.SCANNING, this.f10327h));
        this.f10324d.f10648d.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        this.f10324d.f10647c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        this.f10324d.d(new O0(this, 8), 100);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() {
        b(di.b(cf.WEAK_CONNECTION, this.f10327h));
        this.f10324d.f10648d.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        this.f10324d.f10647c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        c(true);
        this.f10324d.d(new O0(this, 10), 100);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() {
        e(true);
    }

    public final void d() {
        this.f10324d.a(new O0(this, 1));
    }

    private void a(boolean z9) {
        this.f10326f = z9;
        if (z9) {
            f();
            b(true);
            this.f10324d.a(new O0(this, 14));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(String str) {
        this.f10324d.f10647c.setText(str);
    }

    private void b(boolean z9) {
        this.f10328i = z9;
        if (z9) {
            f();
            this.f10324d.a(new O0(this, 9));
        }
    }

    private void d(boolean z9) {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10321a.get();
        e();
        faceTecSessionActivity.f10037t = true;
        faceTecSessionActivity.d(z9);
    }

    private void e() {
        this.f10324d.a(new O0(this, 5));
    }

    public final void e(boolean z9, boolean z10) {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10321a.get();
        if (!faceTecSessionActivity.f10037t && !faceTecSessionActivity.f10036s) {
            if (this.f10323c == null) {
                this.f10323c = dy.d(faceTecSessionActivity, faceTecSessionActivity.f10001D, bd.f9993g);
            }
            dy dyVar = this.f10323c;
            if (dyVar == null) {
                d(false);
            } else if (!faceTecSessionActivity.f10003F) {
                Class<FaceTecSessionActivity> cls = FaceTecSessionActivity.class;
                try {
                    String str = faceTecSessionActivity.f10032o;
                    Activity activity = dyVar.f10992b.get();
                    if (activity == null) {
                        C0497q.a((Context) faceTecSessionActivity, dz.Unknown, "did not start");
                        d(false);
                        return;
                    }
                    dyVar.f10995e = str;
                    Intent intent = new Intent(activity, cls);
                    intent.addFlags(536870912);
                    dyVar.f10993c.enableForegroundDispatch(activity, PendingIntent.getActivity(activity, 0, intent, dy.b()), (IntentFilter[]) null, new String[][]{new String[]{"android.nfc.tech.IsoDep"}});
                    if (!z9 && this.f10324d.getActivity() != null) {
                        this.f10324d.a(new P0(this, z10, 0));
                    }
                } catch (Exception e9) {
                    e9.printStackTrace();
                    C0497q.a((Context) faceTecSessionActivity, dz.Unknown, e9.getMessage());
                    d(false);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        if (!this.f10326f) {
            ViewPropertyAnimator listener = this.f10324d.f10650f.animate().alpha(1.0f).setDuration((long) (this.f10324d.f10650f.getAlpha() == 1.0f ? 0 : HttpStatus.HTTP_INTERNAL_SERVER_ERROR)).setListener((Animator.AnimatorListener) null);
            cu cuVar = this.f10324d;
            Objects.requireNonNull(cuVar);
            listener.withEndAction(new aq.c(new O0(this, 11)));
        }
    }

    public final void b() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10321a.get();
        dy dyVar = this.f10323c;
        if (dyVar != null) {
            if (!faceTecSessionActivity.f10003F) {
                try {
                    dyVar.d();
                } catch (Exception unused) {
                }
            }
            this.f10323c = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0030, code lost:
        if (r4 > 5) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void d(com.facetec.sdk.by r2, com.facetec.sdk.dz r3, java.lang.String r4) {
        /*
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r0 = r2.f10321a
            java.lang.Object r0 = r0.get()
            com.facetec.sdk.FaceTecSessionActivity r0 = (com.facetec.sdk.FaceTecSessionActivity) r0
            r1 = 0
            r0.f10036s = r1
            r2.b()
            com.facetec.sdk.C0497q.a((android.content.Context) r0, (com.facetec.sdk.dz) r3, (java.lang.String) r4)
            com.facetec.sdk.dz r4 = com.facetec.sdk.dz.ConnectionError
            if (r3 == r4) goto L_0x0019
            com.facetec.sdk.dz r4 = com.facetec.sdk.dz.UnknownRetry
            if (r3 != r4) goto L_0x0033
        L_0x0019:
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r3 = r2.f10321a
            java.lang.Object r3 = r3.get()
            com.facetec.sdk.FaceTecSessionActivity r3 = (com.facetec.sdk.FaceTecSessionActivity) r3
            boolean r4 = r3.f10034q
            r0 = 1
            if (r4 != 0) goto L_0x0037
            int r4 = r3.f10033p
            int r4 = r4 + r0
            r3.f10033p = r4
            com.facetec.sdk.cu r3 = r2.f10324d
            if (r3 == 0) goto L_0x0037
            r3 = 5
            if (r4 > r3) goto L_0x0033
            goto L_0x0037
        L_0x0033:
            r2.d((boolean) r1)
            return
        L_0x0037:
            r2.e(r0, r1)
            com.facetec.sdk.cu r3 = r2.f10324d
            com.facetec.sdk.O0 r4 = new com.facetec.sdk.O0
            r0 = 15
            r4.<init>(r2, r0)
            r3.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.d(com.facetec.sdk.by, com.facetec.sdk.dz, java.lang.String):void");
    }

    public final void c() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10321a.get();
        b();
        e();
        faceTecSessionActivity.f10037t = true;
        faceTecSessionActivity.f10002E = true;
        faceTecSessionActivity.A();
    }

    public static /* synthetic */ void c(by byVar, String str) {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) byVar.f10321a.get();
        faceTecSessionActivity.f10036s = false;
        byVar.b();
        if (!str.isEmpty()) {
            C0497q.a((Context) faceTecSessionActivity, dz.Unknown, str);
        }
        byVar.d(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        if (!this.f10328i && this.f10324d.f10650f.getAlpha() == 1.0f && !this.f10324d.f10650f.isEnabled()) {
            C0467b bVar = this.f10324d.f10650f;
            bVar.e(true, bVar.getAlpha() > 0.0f);
        }
    }
}
