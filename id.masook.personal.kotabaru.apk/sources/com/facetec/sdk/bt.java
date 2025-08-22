package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.GuidanceCenterContentFragment;
import com.facetec.sdk.aq;
import com.facetec.sdk.bg;
import com.facetec.sdk.du;

public final class bt extends bc {

    /* renamed from: l  reason: collision with root package name */
    static boolean f10243l = false;

    /* renamed from: m  reason: collision with root package name */
    private Handler f10244m;

    /* renamed from: o  reason: collision with root package name */
    private bg.d f10245o;

    /* renamed from: p  reason: collision with root package name */
    private int f10246p = 0;

    /* renamed from: q  reason: collision with root package name */
    private GuidanceCenterContentFragment f10247q;

    /* renamed from: r  reason: collision with root package name */
    private final Runnable f10248r = new K0(this, 3);

    /* renamed from: s  reason: collision with root package name */
    private Handler f10249s;

    /* renamed from: t  reason: collision with root package name */
    private GuidanceCenterContentFragment f10250t;

    /* access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.f9959a.setImportantForAccessibility(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.f9967i = true;
        if (!this.f9960b.isEnabled()) {
            this.f9960b.e(true, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() {
        az azVar = this.f9963e;
        if (azVar != null) {
            azVar.d((int) CloseCodes.NORMAL_CLOSURE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() {
        dg.c(this.f9960b, R.string.FaceTec_action_im_ready);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        this.f9960b.e(false, true);
        this.f9959a.setEnabled(false);
        e(false);
        bg i6 = i();
        if (i6 == null) {
            return;
        }
        if (u()) {
            i6.t();
        } else {
            i6.f();
        }
    }

    private void b(boolean z9) {
        this.f10247q = GuidanceCenterContentFragment.d(R.string.FaceTec_instructions_header_ready_1, R.string.FaceTec_instructions_message_ready_2, GuidanceCenterContentFragment.ScreenType.READY_OVAL, this.f9963e.h().top, this.f9963e.h().bottom, 0);
        if (z9) {
            b((Context) getActivity(), false);
            dm.d((Button) this.f9960b, FaceTecSDK.f9398a.j.buttonTextNormalColor);
        } else {
            this.f9960b.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            this.f9960b.setEnabled(false);
            a(this.f10247q);
            this.f9963e.f9911d.setAlpha(255);
            this.f9963e.a();
            d(new K0(this, 4), 1000);
        }
        this.f10246p = 2;
        a(z9);
    }

    public static bt c(bg.d dVar, boolean z9) {
        bt btVar = new bt();
        Bundle bundle = new Bundle();
        bundle.putInt("PERMISSION_STATUS", dVar.ordinal());
        bundle.putBoolean("IDSCAN_ONLY_MODE", z9);
        btVar.setArguments(bundle);
        f10243l = false;
        return btVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Runnable runnable) {
        d(runnable, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
    }

    private void p() {
        Handler handler = this.f10249s;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
            this.f10249s = null;
        }
    }

    private void q() {
        Handler handler = this.f10244m;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
            this.f10244m = null;
        }
    }

    private void s() {
        if (this.f10244m == null) {
            this.f10244m = new Handler();
        }
        this.f10244m.postDelayed(new aq.c(new K0(this, 5)), 600000);
    }

    private boolean u() {
        if (this.f10245o != bg.d.GRANTED) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() {
        bg i6 = i();
        if (i6 != null) {
            i6.k();
            C0497q.d((Context) i6, C0469c.GET_READY_IM_READY_PRESSED, (String) null, (Throwable) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f9959a.setEnabled(true);
        e(true);
        this.f9960b.e(true, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.f9963e.e();
        GuidanceCenterContentFragment guidanceCenterContentFragment = this.f10247q;
        if (guidanceCenterContentFragment != null) {
            guidanceCenterContentFragment.a(true);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void y() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (this.f10247q != null && c()) {
            a(this.f10247q);
            this.f9963e.a();
            dg.c(this.f9960b, R.string.FaceTec_action_im_ready);
            this.f9961c.animate().alpha(0.0f).setDuration(500).start();
        }
    }

    public final void a() {
        C0497q.f12654c = as.f9819m;
        this.f9964f.setVisibility(8);
        a(this.f10250t);
        if (this.f10244m == null) {
            this.f10244m = new Handler();
        }
        this.f10244m.post(new aq.c(new K0(this, 0)));
    }

    public final void d() {
        boolean z9;
        this.f9959a.setImportantForAccessibility(2);
        if (this.f10247q != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 && c()) {
            GuidanceCenterContentFragment guidanceCenterContentFragment = this.f10247q;
            LinearLayout linearLayout = guidanceCenterContentFragment.f9438a;
            if (linearLayout != null) {
                linearLayout.setImportantForAccessibility(2);
            }
            RelativeLayout relativeLayout = guidanceCenterContentFragment.f9445h;
            if (relativeLayout != null) {
                relativeLayout.setImportantForAccessibility(2);
            }
        }
        bg i6 = i();
        if (i6 != null) {
            if (u()) {
                i6.e();
            } else {
                this.f9960b.e(false, true);
                this.f9960b.setVisibility(4);
                f10243l = true;
                q();
                p();
                d(new aq.c(new K0(this, 7)), 300);
            }
            n();
        }
    }

    public final void g() {
    }

    public final boolean h() {
        return true;
    }

    public final void l() {
        super.l();
        this.f9962d.setVisibility(4);
    }

    public final void m() {
        bg i6 = i();
        if (i6 != null) {
            if (!u()) {
                if (this.f10246p < 2) {
                    Handler handler = new Handler();
                    int i9 = this.f10246p;
                    if (i9 == 0) {
                        this.f10246p = i9 + 1;
                    }
                    if (this.f10246p == 1) {
                        getFragmentManager().beginTransaction().setCustomAnimations(R.anim.facetec_slide_in_left, R.anim.facetec_slide_out_left).replace(R.id.centerContentFrameLayout, this.f10247q, "centerContentFrameLayout").commitAllowingStateLoss();
                        this.f9963e.b();
                        handler.postDelayed(new aq.c(new K0(this, 9)), 900);
                    }
                    handler.postDelayed(new aq.c(new K0(this, 10)), 900);
                } else {
                    super.m();
                }
                this.f10246p++;
            } else if (this.f10245o == bg.d.NOT_GRANTED) {
                q();
                i6.e();
            } else {
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", i6.getPackageName(), (String) null));
                i6.startActivity(intent);
                i6.t();
            }
            n();
        }
    }

    public final void onCreate(Bundle bundle) {
        boolean z9;
        super.onCreate(bundle);
        this.f10245o = bg.d.values()[getArguments().getInt("PERMISSION_STATUS")];
        this.f9965g = getArguments().getBoolean("IDSCAN_ONLY_MODE");
        s();
        if (this.f10245o == bg.d.NOT_GRANTED) {
            z9 = true;
        } else {
            z9 = false;
        }
        GuidanceCenterContentFragment guidanceCenterContentFragment = new GuidanceCenterContentFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("screenType", GuidanceCenterContentFragment.ScreenType.GENERIC);
        bundle2.putSerializable("isCameraPermissionsShowing", Boolean.valueOf(z9));
        if (z9) {
            bundle2.putInt("header", R.string.FaceTec_camera_permission_header);
        }
        guidanceCenterContentFragment.setArguments(bundle2);
        this.f10250t = guidanceCenterContentFragment;
        int i6 = R.string.FaceTec_instructions_header_ready_1;
        int i9 = R.string.FaceTec_instructions_message_ready_2;
        GuidanceCenterContentFragment.ScreenType screenType = GuidanceCenterContentFragment.ScreenType.READY_OVAL;
        GuidanceCenterContentFragment guidanceCenterContentFragment2 = new GuidanceCenterContentFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("header", i6);
        bundle3.putInt("message", i9);
        bundle3.putSerializable("screenType", screenType);
        guidanceCenterContentFragment2.setArguments(bundle3);
        this.f10247q = guidanceCenterContentFragment2;
    }

    public final /* bridge */ /* synthetic */ Animator onCreateAnimator(int i6, boolean z9, int i9) {
        return super.onCreateAnimator(i6, z9, i9);
    }

    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f10250t = null;
        this.f10247q = null;
    }

    public final void onPause() {
        super.onPause();
        q();
        p();
    }

    public final /* bridge */ /* synthetic */ void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public final void r() {
        if (c()) {
            s();
            this.f10245o = bg.d.GRANTED;
            bf j = j();
            if (j == null || !this.f9965g) {
                b(true);
            } else {
                a(new D(this, new aq.c(new C0502s0(j, 15)), 17));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() {
        bf j = j();
        if (j != null) {
            if (u()) {
                this.f9959a.setImportantForAccessibility(2);
                C0497q.d((Context) j(), C0469c.CAMERA_PERMISSION_SHOWN, (String) null, (Throwable) null);
                getActivity();
                if (di.aV() != 0) {
                    ImageView imageView = this.f10250t.f9441d;
                    Activity activity = getActivity();
                    getActivity();
                    imageView.setImageDrawable(e.e(activity, di.aV()));
                    this.f10250t.f9441d.setVisibility(0);
                } else {
                    this.f10250t.f9441d.setVisibility(8);
                }
                this.f10250t.f9442e.setVisibility(0);
                dg.c(this.f10250t.f9439b, R.string.FaceTec_camera_permission_header);
                if (this.f10245o == bg.d.NOT_GRANTED) {
                    dg.c(this.f9960b, R.string.FaceTec_camera_permission_enable_camera);
                    this.f10250t.c(R.string.FaceTec_camera_permission_message_enroll);
                } else {
                    dg.c(this.f9960b, R.string.FaceTec_camera_permission_launch_settings);
                    this.f10250t.c(R.string.FaceTec_camera_permission_message_auth);
                }
                this.f10250t.f9439b.setVisibility(0);
                this.f10250t.f9440c.setVisibility(0);
                this.f9960b.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
                this.f9960b.setEnabled(true);
                if (!FaceTecSDK.f9398a.f9362k.hideForCameraPermissions) {
                    b(true, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 0);
                }
                bf j5 = j();
                if (j5 != null) {
                    j5.f10030m = true;
                    cp.M(as.ad, true);
                }
                new Handler().postDelayed(new aq.c(new K0(this, 8)), 1000);
                C0497q.b(df.CAMERA_PERMISSION);
                j.x();
            } else if (this.f9965g) {
                q();
                p();
                d(new C0514y0(5), 300);
                j.u();
                return;
            } else {
                b(false);
                j.x();
            }
            this.f9962d.setVisibility(0);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f9962d, View.ALPHA, new float[]{0.0f, 1.0f});
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(500);
            animatorSet.play(ofFloat);
            animatorSet.start();
            C0497q.b(df.INITIAL_FACE_SCAN_GET_READY);
            C0497q.d((Context) i(), C0469c.GET_READY_IM_READY_SHOWN_AND_READY, (String) null, (Throwable) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() {
        du.a(i(), du.d.GET_READY_PRESS_BUTTON_DELAYED);
    }

    public final void e() {
        new Handler().post(new aq.c(new K0(this, 6)));
    }

    private void a(boolean z9) {
        this.f9963e.e(di.aW(), HttpStatus.HTTP_INTERNAL_SERVER_ERROR, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
        if (z9) {
            this.f9961c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new K0(this, 1))).start();
            this.f10246p++;
        } else {
            dg.c(this.f9960b, R.string.FaceTec_action_im_ready);
        }
        this.f9959a.setEnabled(true);
        e(true);
        b(true, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 0);
        if (du.d()) {
            this.f9960b.e(true, false);
        } else {
            this.f9960b.e(false, true);
            new Handler().postDelayed(new aq.c(new K0(this, 2)), 4500);
        }
        if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            du.a(i(), du.d.GET_READY_FRAME_YOUR_FACE_AUTOMATIC);
            Handler handler = new Handler();
            this.f10249s = handler;
            handler.postDelayed(this.f10248r, 4500);
        }
    }

    public final void b() {
        q();
        p();
        this.j = null;
        bg i6 = i();
        if (i6 != null) {
            if (u()) {
                i6.t();
            } else {
                i6.n();
            }
        }
    }

    private void a(GuidanceCenterContentFragment guidanceCenterContentFragment) {
        getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).replace(R.id.centerContentFrameLayout, guidanceCenterContentFragment).commitAllowingStateLoss();
    }
}
