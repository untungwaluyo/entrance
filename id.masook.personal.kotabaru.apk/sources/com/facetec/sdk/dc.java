package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import com.facetec.sdk.aq;
import com.facetec.sdk.gd;
import com.facetec.sdk.qj;

public final class dc extends aq {

    /* renamed from: a  reason: collision with root package name */
    b f10769a;

    /* renamed from: b  reason: collision with root package name */
    final aq.c f10770b = new aq.c(new l1(this, 1));

    /* renamed from: c  reason: collision with root package name */
    boolean f10771c = false;

    /* renamed from: d  reason: collision with root package name */
    ImageView f10772d;

    /* renamed from: e  reason: collision with root package name */
    Handler f10773e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f10774f;

    /* renamed from: g  reason: collision with root package name */
    private View f10775g;

    /* renamed from: h  reason: collision with root package name */
    private Animatable2Compat$AnimationCallback f10776h;

    /* renamed from: i  reason: collision with root package name */
    private RelativeLayout f10777i;
    private TextView j;

    /* renamed from: m  reason: collision with root package name */
    private boolean f10778m = false;

    public interface b {
        void q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i6) {
        AnonymousClass3 r02 = new Animatable2Compat$AnimationCallback() {
            /* access modifiers changed from: private */
            public /* synthetic */ void c() {
                dm.a(dc.this.f10772d);
            }

            public final void onAnimationEnd(Drawable drawable) {
                dc.this.a(new C(this, 9));
            }
        };
        this.f10776h = r02;
        dm.a(this.f10772d, i6, r02, true);
    }

    public final void d() {
        if (this.f10771c && this.f10778m) {
            a(new k1(this, new aq.c(new l1(this, 0)), 1));
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_securing_camera_fragment, viewGroup, false);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Drawable drawable;
        super.onViewCreated(view, bundle);
        this.f10777i = (RelativeLayout) view.findViewById(R.id.mainContainer);
        this.f10775g = view.findViewById(R.id.mainBackgroundView);
        this.j = (TextView) view.findViewById(R.id.messageTextView);
        this.f10774f = (ImageView) view.findViewById(R.id.animationBackgroundImageView);
        this.f10772d = (ImageView) view.findViewById(R.id.animationForegroundImageView);
        Object[] objArr = {this.f10775g};
        di.c(rg.a(), 824739903, eh.f(), -824739860, objArr, hl.d(), ga.a());
        this.f10775g.getBackground().setAlpha(di.aW());
        float a3 = di.a() * di.e();
        float bh = di.bh();
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        int intValue = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
        int round = Math.round(ba.d(40) * bh * a3);
        this.f10777i.setTranslationY((float) Math.round(ba.d(-55) * a3));
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.animationFrameLayout);
        frameLayout.getLayoutParams().height = round;
        frameLayout.getLayoutParams().width = round;
        int aQ = di.aQ();
        int aM = di.aM();
        if (aQ != 0) {
            drawable = e.e(getActivity(), aQ);
        } else {
            drawable = null;
        }
        if (aM != 0) {
            this.f10774f.setVisibility(8);
            a(new V(this, aM, 4));
        } else if (aQ != 0) {
            this.f10774f.setVisibility(8);
            this.f10772d.setImageDrawable(drawable);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration((long) FaceTecSDK.f9398a.f9365n.customAnimationImageRotationInterval);
            rotateAnimation.setRepeatCount(-1);
            this.f10772d.startAnimation(rotateAnimation);
        } else {
            ImageView imageView = this.f10774f;
            int t2 = di.t((Context) getActivity());
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView.setColorFilter(t2, mode);
            this.f10772d.setColorFilter(di.p((Context) getActivity()), mode);
            RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation2.setDuration(1000);
            rotateAnimation2.setInterpolator(new LinearInterpolator());
            rotateAnimation2.setRepeatCount(-1);
            this.f10772d.startAnimation(rotateAnimation2);
        }
        dm.a(this.j, di.p((Context) getActivity()));
        this.j.setTypeface(FaceTecSDK.f9398a.f9365n.messageFont);
        dg.c(this.j, R.string.FaceTec_initializing_camera);
        this.j.setTextSize(2, a3 * 16.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams.topMargin = intValue;
        layoutParams.leftMargin = intValue;
        layoutParams.rightMargin = intValue;
        this.j.setLayoutParams(layoutParams);
        C0497q.b(df.SECURING_CAMERA);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(aq.c cVar) {
        this.f10777i.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new k1(this, cVar, 0))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(aq.c cVar) {
        a(new k1(this, cVar, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a() {
        b bVar = this.f10769a;
        if (bVar != null) {
            bVar.q();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.f10778m = true;
        d();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(aq.c cVar) {
        RelativeLayout relativeLayout = this.f10777i;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (cVar != null) {
            cVar.run();
        }
    }
}
