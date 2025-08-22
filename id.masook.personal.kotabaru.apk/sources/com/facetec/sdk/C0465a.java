package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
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
import com.facetec.sdk.fu;
import com.facetec.sdk.gd;
import com.facetec.sdk.qj;

/* renamed from: com.facetec.sdk.a  reason: case insensitive filesystem */
public final class C0465a extends aq {

    /* renamed from: a  reason: collision with root package name */
    private View f9550a;

    /* renamed from: b  reason: collision with root package name */
    private View f9551b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f9552c;

    /* renamed from: d  reason: collision with root package name */
    private FrameLayout f9553d;

    /* renamed from: e  reason: collision with root package name */
    private View f9554e;

    /* renamed from: h  reason: collision with root package name */
    private TextView f9555h;

    /* access modifiers changed from: private */
    public /* synthetic */ void a() {
        d(new B(this, 0), (long) di.l());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        d(new B(this, 4), 1000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        dm.a(this.f9552c);
        this.f9551b.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new B(this, 1))).start();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.facetec_additional_review_fragment, viewGroup, false);
        this.f9550a = inflate;
        return inflate;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        this.f9554e = view.findViewById(R.id.backgroundView);
        this.f9551b = view.findViewById(R.id.contentLayout);
        this.f9553d = (FrameLayout) view.findViewById(R.id.iconFrameLayout);
        this.f9552c = (ImageView) view.findViewById(R.id.iconImageView);
        this.f9555h = (TextView) view.findViewById(R.id.messageTextView);
        float a3 = di.a() * di.e();
        int j = pl.j();
        int d9 = gd.AnonymousClass9.d();
        int intValue = ((Integer) di.c(pl.j(), -522567958, j, 522567998, new Object[0], qj.a.e(), d9)).intValue();
        int round = Math.round(ba.d(80) * di.bh() * a3);
        int round2 = Math.round(ba.d(-55) * a3);
        int round3 = Math.round(a3 * 24.0f);
        Typeface typeface = FaceTecSDK.f9398a.f9361i.messageFont;
        int e9 = dm.e(activity, di.Q());
        getActivity();
        int ba = di.ba();
        int bb = di.bb();
        if (bb != 0) {
            dm.a(this.f9552c, bb, (Animatable2Compat$AnimationCallback) null, false);
        } else if (ba != 0) {
            this.f9552c.setImageDrawable(e.e(activity, ba));
        } else {
            this.f9552c.setVisibility(8);
        }
        this.f9551b.setTranslationY((float) round2);
        this.f9553d.getLayoutParams().height = round;
        this.f9553d.getLayoutParams().width = round;
        ((RelativeLayout.LayoutParams) this.f9553d.getLayoutParams()).setMargins(0, intValue, 0, 0);
        dg.c(this.f9555h, R.string.FaceTec_idscan_additional_review_message);
        this.f9555h.setTextColor(e9);
        this.f9555h.setTypeface(typeface);
        this.f9555h.setTextSize((float) round3);
        ((RelativeLayout.LayoutParams) this.f9555h.getLayoutParams()).setMargins(0, intValue, 0, intValue);
        Object[] objArr = {this.f9554e};
        di.c(hk.d(), -51359945, fu.e.c(), 51359984, objArr, fu.e.c(), hk.d());
        this.f9554e.getBackground().setAlpha(di.aW());
        a(new B(this, 3));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.f9551b.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new B(this, 2))).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        bf bfVar = (bf) getActivity();
        if (bfVar != null) {
            C0497q.d((Context) bfVar, C0469c.ADDITIONAL_REVIEW_BUTTON_PRESSED, (String) null, (Throwable) null);
            bfVar.B();
        }
    }
}
