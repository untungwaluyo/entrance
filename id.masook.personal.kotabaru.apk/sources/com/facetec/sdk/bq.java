package com.facetec.sdk;

import K.e;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import com.facetec.sdk.aq;
import com.facetec.sdk.gd;
import com.facetec.sdk.qj;

public final class bq extends aq {

    /* renamed from: a  reason: collision with root package name */
    boolean f10197a = false;

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f10198b;

    /* renamed from: c  reason: collision with root package name */
    private View f10199c;

    /* renamed from: d  reason: collision with root package name */
    private View f10200d;

    /* renamed from: e  reason: collision with root package name */
    private View f10201e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f10202f;

    /* renamed from: g  reason: collision with root package name */
    private ObjectAnimator f10203g = null;

    /* renamed from: h  reason: collision with root package name */
    private ImageView f10204h;

    /* renamed from: i  reason: collision with root package name */
    private RelativeLayout f10205i;
    private TextView j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f10206l = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f10207n = false;

    /* renamed from: o  reason: collision with root package name */
    private ObjectAnimator f10208o = null;

    /* access modifiers changed from: private */
    public void a() {
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(getActivity(), R.animator.facetec_front_id_flip_animator);
        AnimatorSet animatorSet2 = (AnimatorSet) AnimatorInflater.loadAnimator(getActivity(), R.animator.facetec_back_id_flip_animator);
        animatorSet.setTarget(this.f10204h);
        animatorSet2.setTarget(this.f10202f);
        animatorSet.start();
        animatorSet2.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable) {
        this.f10197a = true;
        View view = this.f10201e;
        if (view != null) {
            view.setVisibility(8);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        if (this.f10203g == null) {
            if (this.f10205i.getVisibility() == 8 && this.j.getVisibility() == 8) {
                e();
                return;
            }
            if (this.f10206l) {
                dm.a(this.f10204h);
            } else if (this.f10207n) {
                e((Runnable) new G0(this, 2), 1000);
            }
            this.f10203g = dm.a(this.f10201e, 1.0f, (Runnable) new aq.c(new G0(this, 3)));
        }
    }

    /* access modifiers changed from: private */
    public void e() {
        this.f10197a = true;
        bf bfVar = (bf) getActivity();
        if (bfVar != null && bfVar.hasWindowFocus()) {
            bfVar.z();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.facetec_id_feedback_fragment, viewGroup, false);
        this.f10200d = inflate;
        return inflate;
    }

    public final void onResume() {
        super.onResume();
        if (this.f10203g == null) {
            a(new G0(this, 4));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        this.f10199c = view.findViewById(R.id.backgroundView);
        this.f10201e = view.findViewById(R.id.contentLayout);
        this.f10198b = (FrameLayout) view.findViewById(R.id.iconFrameLayout);
        this.f10205i = (RelativeLayout) view.findViewById(R.id.iconImageContainer);
        this.f10204h = (ImageView) view.findViewById(R.id.frontIconImageView);
        this.f10202f = (ImageView) view.findViewById(R.id.backIconImageView);
        this.j = (TextView) view.findViewById(R.id.messageTextView);
        float a3 = di.a() * di.e();
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        int intValue = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
        int round = Math.round(ba.d(80) * di.bh() * a3);
        int round2 = Math.round(ba.d(-55) * a3);
        int round3 = Math.round(a3 * 24.0f);
        Typeface typeface = FaceTecSDK.f9398a.f9361i.messageFont;
        int c9 = qn.c();
        int a7 = ga.a();
        int e9 = dm.e(activity, ((Integer) di.c(gd.AnonymousClass9.d(), 1105826103, c9, -1105826074, new Object[0], qj.a.e(), a7)).intValue());
        int aY = di.aY();
        int aX = di.aX();
        int aZ = di.aZ();
        if (aZ != 0) {
            dm.a(this.f10204h, aZ, (Animatable2Compat$AnimationCallback) null, false);
            this.f10202f.setVisibility(8);
            this.f10206l = true;
        } else if (aY == 0 || aX == 0) {
            this.f10205i.setVisibility(8);
        } else {
            Drawable e10 = e.e(activity, R.drawable.facetec_internal_id_card_front);
            Drawable e11 = e.e(activity, aY);
            Drawable e12 = e.e(activity, aX);
            if (!(e10 == null || e11 == null || e12 == null || !ba.c(e10, e11))) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                e11.setColorFilter(e9, mode);
                e12.setColorFilter(e9, mode);
            }
            this.f10204h.setImageDrawable(e.e(activity, aY));
            this.f10202f.setImageDrawable(e.e(activity, aX));
            this.f10207n = true;
        }
        this.f10201e.setTranslationY((float) round2);
        this.f10198b.getLayoutParams().height = round;
        this.f10198b.getLayoutParams().width = round;
        ((RelativeLayout.LayoutParams) this.f10198b.getLayoutParams()).setMargins(0, intValue, 0, 0);
        if (!dg.e(getActivity(), R.string.FaceTec_idscan_feedback_flip_id_to_back_message)) {
            this.j.setVisibility(8);
        } else {
            dg.c(this.j, R.string.FaceTec_idscan_feedback_flip_id_to_back_message);
            this.j.setTextColor(e9);
            this.j.setTypeface(typeface);
            this.j.setTextSize((float) round3);
            ((RelativeLayout.LayoutParams) this.j.getLayoutParams()).setMargins(0, intValue, 0, intValue);
        }
        di.d(this.f10199c, di.O());
        this.f10199c.getBackground().setAlpha(di.aW());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        aq.e(new aq.c(new G0(this, 5)), (long) di.k());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        Activity activity = getActivity();
        if (activity != null && activity.hasWindowFocus()) {
            b((Runnable) new aq.c(new G0(this, 0)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        d(new G0(this, 1), 700);
    }

    public final void b(Runnable runnable) {
        a(new H0(this, runnable, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(Runnable runnable) {
        if (this.f10208o == null || runnable == null) {
            this.f10208o = dm.a(this.f10201e, 0.0f, (Runnable) new aq.c(new H0(this, runnable, 0)));
        } else {
            runnable.run();
        }
    }
}
