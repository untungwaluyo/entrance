package com.facetec.sdk;

import android.animation.Animator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.GuidanceCenterContentFragment;
import com.facetec.sdk.aq;
import com.facetec.sdk.du;
import com.facetec.sdk.gd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class cw extends bc {

    /* renamed from: l  reason: collision with root package name */
    static boolean f10690l = false;

    /* renamed from: m  reason: collision with root package name */
    int f10691m = 0;

    /* renamed from: o  reason: collision with root package name */
    cz f10692o;

    /* renamed from: p  reason: collision with root package name */
    private GuidanceCenterContentFragment f10693p;

    /* renamed from: q  reason: collision with root package name */
    private int f10694q = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;

    /* renamed from: s  reason: collision with root package name */
    private Handler f10695s;

    /* renamed from: t  reason: collision with root package name */
    private int f10696t = 300;

    /* access modifiers changed from: private */
    public /* synthetic */ void A() {
        bg i6 = i();
        if (i6 != null) {
            i6.o();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() {
        bg i6 = i();
        if (i6 != null) {
            i6.g();
            C0497q.d((Context) i6, C0469c.GET_READY_IM_READY_PRESSED_RETRY, (String) null, (Throwable) null);
        }
        n();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() {
        this.f9967i = true;
        if (!this.f9960b.isEnabled()) {
            this.f9960b.e(true, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        bf j = j();
        if (j != null) {
            j.x();
        }
        RectF h5 = this.f9963e.h();
        this.f10693p = GuidanceCenterContentFragment.d(R.string.FaceTec_instructions_header_ready_1, R.string.FaceTec_instructions_message_ready_2, GuidanceCenterContentFragment.ScreenType.READY_OVAL, h5.top, h5.bottom, this.f9960b.getId());
        if (this.f10691m == 1) {
            getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).replace(R.id.centerContentFrameLayout, this.f10693p).commitAllowingStateLoss();
            dg.c(this.f9960b, R.string.FaceTec_action_im_ready);
            this.f9963e.f9911d.setAlpha(255);
            this.f9963e.a();
            d(new h1(this, 11), 500);
            this.f9960b.setAlpha(0.0f);
            this.f9960b.setVisibility(0);
            this.f9960b.animate().alpha(1.0f).setDuration(500).setStartDelay(300).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new h1(this, 12))).start();
            b(true, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 300);
            if (du.d()) {
                this.f9960b.setEnabled(true);
            } else {
                v();
            }
        } else if (this.f10692o != null) {
            dg.c(this.f9960b, R.string.FaceTec_action_try_again);
            this.f10692o.d(new aq.c(new h1(this, 13)));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: q */
    public void C() {
        this.f9960b.setImportantForAccessibility(1);
        this.f9959a.setImportantForAccessibility(1);
    }

    public static cw s() {
        cw cwVar = new cw();
        cwVar.setArguments(new Bundle());
        f10690l = false;
        cwVar.f9968k = true;
        return cwVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() {
        cz czVar = this.f10692o;
        if (czVar == null) {
            GuidanceCenterContentFragment guidanceCenterContentFragment = this.f10693p;
            if (guidanceCenterContentFragment != null) {
                guidanceCenterContentFragment.a(false);
            }
        } else if (czVar.c()) {
            ba.e((List<TextView>) new ArrayList(Arrays.asList(new TextView[]{czVar.j})), czVar.j.getCurrentTextColor(), di.i((Context) czVar.getActivity())).start();
            ba.e((List<TextView>) new ArrayList(Arrays.asList(new TextView[]{czVar.f10737h, czVar.f10738i, czVar.f10736g, czVar.f10743o, czVar.f10742n})), czVar.f10737h.getCurrentTextColor(), di.g((Context) czVar.getActivity())).start();
            ba.c(new ArrayList(Arrays.asList(new ImageView[]{czVar.f10734e, czVar.f10730a})), czVar.f10740l, di.m(), dm.e(czVar.getActivity(), FaceTecSDK.f9398a.j.retryScreenImageBorderColor), di.q((Context) czVar.getActivity())).start();
            int e9 = dm.e(czVar.getActivity(), FaceTecSDK.f9398a.j.retryScreenOvalStrokeColor);
            Object[] objArr = {czVar.getActivity()};
            ba.d(czVar.f10731b, e9, ((Integer) di.c(gd.AnonymousClass8.d(), -1884758766, gd.AnonymousClass9.d(), 1884758782, objArr, gd.AnonymousClass8.d(), qn.c())).intValue()).start();
        }
    }

    private void v() {
        new Handler().postDelayed(new aq.c(new h1(this, 6)), 4500);
    }

    private void w() {
        dj djVar;
        cz czVar = this.f10692o;
        if (czVar != null && (djVar = czVar.f10739k) != null) {
            djVar.b();
        }
    }

    private void x() {
        if (du.d()) {
            this.f9960b.e(true, false);
        } else {
            v();
        }
        b(false, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 0);
        this.f9960b.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        e((Runnable) new h1(this, 14), 800);
        C0497q.f12654c = as.f9819m;
        a(this.f10693p);
        d(new h1(this, 15), 1000);
        this.f9963e.b();
        C0497q.d((Context) i(), C0469c.GET_READY_IM_READY_SHOWN_AND_READY_RETRY, (String) null, (Throwable) null);
        C0497q.b(df.RETRY_GET_READY);
        bc.t();
    }

    private void y() {
        Handler handler = this.f10695s;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
            this.f10695s = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() {
        n();
    }

    public final void a() {
        bg i6 = i();
        if (i6 != null && FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            du.a(i6, du.d.RETRY);
        }
        cz czVar = this.f10692o;
        if (czVar != null) {
            czVar.j.setAlpha(0.0f);
            czVar.f10737h.setAlpha(0.0f);
            czVar.f10735f.setAlpha(0.0f);
            czVar.f10732c.setAlpha(0.0f);
            czVar.f10738i.setAlpha(0.0f);
            czVar.f10736g.setAlpha(0.0f);
            this.f9960b.setVisibility(4);
            this.f9960b.setAlpha(0.0f);
        }
        this.f9964f.setVisibility(8);
        this.f9960b.setEnabled(false);
        this.f9959a.setEnabled(false);
        e(false);
        this.f9963e.e(di.aW(), 0, 0);
        if (this.f10695s == null) {
            Handler handler = new Handler();
            this.f10695s = handler;
            handler.postDelayed(new aq.c(new h1(this, 4)), 600000);
        }
        a(new h1(this, 5));
    }

    public final void b() {
        if (this.f10691m == 0) {
            x();
            cp.X();
            this.f10691m++;
            return;
        }
        bg i6 = i();
        if (i6 != null) {
            i6.m();
        }
        y();
        w();
    }

    public final void d() {
        w();
        if (this.f10691m == 0) {
            x();
            cp.X();
            if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
                du.a(i(), du.d.GET_READY_FRAME_YOUR_FACE_AUTOMATIC);
            }
            e((Runnable) new h1(this, 8), 1000);
        } else {
            f10690l = true;
            y();
            d(new aq.c(new h1(this, 9)), HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
        }
        this.f10691m++;
    }

    public final void e() {
        a(new h1(this, 2));
        this.f9963e.e();
    }

    public final void g() {
        ImageView f9 = f();
        if (f9 != null && f9.isEnabled() && !f10690l) {
            b();
        }
    }

    public final boolean h() {
        if (this.f10691m == 1) {
            return true;
        }
        return false;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Handler handler = new Handler();
        this.f10695s = handler;
        handler.postDelayed(new aq.c(new h1(this, 7)), 600000);
        if (cp.b(i(), false).length != 0) {
            C0497q.f12654c = as.f9821o;
            this.f10692o = new cz();
            getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(R.id.centerContentFrameLayout, this.f10692o).commitAllowingStateLoss();
            C0497q.b(df.RETRY_SIDE_BY_SIDE);
            bx.f10309a = true;
            cp.A(true);
            return;
        }
        C0497q.f12654c = as.f9819m;
        this.f10691m = 1;
        C0497q.b(df.RETRY_GET_READY);
        bc.t();
    }

    public final /* bridge */ /* synthetic */ Animator onCreateAnimator(int i6, boolean z9, int i9) {
        return super.onCreateAnimator(i6, z9, i9);
    }

    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    public final void onPause() {
        super.onPause();
        y();
        w();
    }

    public final /* bridge */ /* synthetic */ void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public final void p() {
        if (this.f10695s == null) {
            this.f10695s = new Handler();
        }
        this.f10695s.postDelayed(new aq.c(new h1(this, 1)), 600000);
    }

    public final boolean r() {
        if (this.f10691m == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() {
        if (di.aR().length != 0) {
            e((Runnable) new h1(this, 16), 10);
        }
        e((Runnable) new h1(this, 17), 300);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.f9959a.setEnabled(true);
        e(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() {
        dg.c(this.f9960b, R.string.FaceTec_action_im_ready);
        this.f9960b.animate().alpha(1.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        b(true, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 0);
        e((Runnable) new h1(this, 0), 500);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() {
        this.f10692o.b().setImportantForAccessibility(1);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            this.f10692o.b().setAccessibilityHeading(true);
        }
        this.f9960b.setImportantForAccessibility(1);
        this.f9959a.setImportantForAccessibility(1);
        if (i6 >= 28) {
            this.f10692o.b().setScreenReaderFocusable(true);
        }
        this.f10692o.b().sendAccessibilityEvent(8);
        this.f9960b.setAlpha(0.0f);
        this.f9960b.setVisibility(0);
        this.f9960b.animate().alpha(1.0f).setDuration(500).setStartDelay(300).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new h1(this, 10))).start();
        b(true, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 300);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J() {
        dj djVar = this.f10692o.f10739k;
        if (djVar.f10822b.length != 0) {
            djVar.f10824d = 0;
            djVar.f10821a = true;
            djVar.d();
            djVar.h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K() {
        if (j() != null) {
            C();
            this.f9959a.setEnabled(true);
            e(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L() {
        e((Runnable) new h1(this, 3), 300);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() {
        if (j() != null) {
            this.f9960b.e(true, true);
            this.f9959a.setEnabled(true);
            e(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N() {
        this.f9963e.d((int) HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P() {
        bg i6 = i();
        if (i6 != null) {
            i6.o();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() {
        bg i6 = i();
        if (i6 != null) {
            i6.o();
        }
    }

    private void a(GuidanceCenterContentFragment guidanceCenterContentFragment) {
        if (guidanceCenterContentFragment != null) {
            getFragmentManager().beginTransaction().setCustomAnimations(R.anim.facetec_slide_in_left, R.anim.facetec_slide_out_left).replace(R.id.centerContentFrameLayout, guidanceCenterContentFragment, "centerContentFrameLayout").commitAllowingStateLoss();
        }
    }
}
