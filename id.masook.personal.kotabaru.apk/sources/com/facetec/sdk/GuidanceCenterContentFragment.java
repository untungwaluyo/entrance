package com.facetec.sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facetec.sdk.aq;
import com.facetec.sdk.ba;
import com.facetec.sdk.fu;
import com.facetec.sdk.gd;
import com.facetec.sdk.qj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class GuidanceCenterContentFragment extends aq {
    /* access modifiers changed from: package-private */

    /* renamed from: a  reason: collision with root package name */
    public LinearLayout f9438a;

    /* renamed from: b  reason: collision with root package name */
    TextView f9439b;

    /* renamed from: c  reason: collision with root package name */
    TextView f9440c;

    /* renamed from: d  reason: collision with root package name */
    ImageView f9441d;

    /* renamed from: e  reason: collision with root package name */
    LinearLayout f9442e;

    /* renamed from: f  reason: collision with root package name */
    boolean f9443f = false;

    /* renamed from: g  reason: collision with root package name */
    GradientDrawable f9444g;
    /* access modifiers changed from: package-private */

    /* renamed from: h  reason: collision with root package name */
    public RelativeLayout f9445h;

    /* renamed from: i  reason: collision with root package name */
    View f9446i;
    GradientDrawable j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public TextView f9447k;

    /* renamed from: l  reason: collision with root package name */
    private TextView f9448l;

    /* renamed from: m  reason: collision with root package name */
    private TextView f9449m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public TextView f9450n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public TextView f9451o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public TextView f9452p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public RelativeLayout f9453q;

    /* renamed from: r  reason: collision with root package name */
    private RelativeLayout f9454r;

    /* renamed from: s  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f9455s = new ViewTreeObserver.OnGlobalLayoutListener() {
        /* access modifiers changed from: private */
        public /* synthetic */ void c() {
            boolean z9;
            boolean z10;
            int i6;
            int i9;
            int i10;
            float a3 = di.a();
            int j = pl.j();
            int d9 = gd.AnonymousClass9.d();
            int round = Math.round(((float) ((Integer) di.c(pl.j(), -522567958, j, 522567998, new Object[0], qj.a.e(), d9)).intValue()) * di.e());
            int round2 = Math.round(ba.d(35) * di.e() * a3);
            int round3 = Math.round(ba.d(5) * di.e() * a3);
            float f9 = GuidanceCenterContentFragment.this.getArguments().getFloat("bottomOval");
            float f10 = GuidanceCenterContentFragment.this.getArguments().getFloat("topOval") - ((float) (round << 1));
            int i11 = round3 << 1;
            float f11 = (float) i11;
            float f12 = f10 - f11;
            float measuredHeight = (((float) GuidanceCenterContentFragment.this.f9446i.getMeasuredHeight()) - f9) - f11;
            int measuredHeight2 = GuidanceCenterContentFragment.this.f9438a.getMeasuredHeight() - i11;
            int floor = (int) Math.floor((double) f12);
            if (f12 < ((float) measuredHeight2)) {
                floor = measuredHeight2 + (round3 << 2);
                z9 = true;
            } else {
                z9 = false;
            }
            int measuredHeight3 = GuidanceCenterContentFragment.this.f9456t.getMeasuredHeight() - i11;
            int floor2 = (int) Math.floor((double) measuredHeight);
            if (measuredHeight < ((float) measuredHeight3)) {
                floor2 = measuredHeight3 + (round3 << 2);
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z9 || !di.bp()) {
                i6 = 0;
            } else {
                i6 = round2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, floor);
            layoutParams.setMargins(i6, 0, i6, 0);
            layoutParams.addRule(10);
            GuidanceCenterContentFragment.this.f9453q.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, floor2);
            layoutParams2.setMargins(0, 0, 0, round3);
            layoutParams2.addRule(12);
            GuidanceCenterContentFragment.this.f9445h.setLayoutParams(layoutParams2);
            if (z9) {
                GuidanceCenterContentFragment.this.f9438a.setPadding(round3, round3, round3, round3);
                GuidanceCenterContentFragment.this.f9438a.setBackground(GuidanceCenterContentFragment.this.f9444g);
                GuidanceCenterContentFragment.this.f9438a.invalidate();
            }
            if (z10) {
                GuidanceCenterContentFragment.this.f9456t.setPadding(round3, round3, round3, round3);
                GuidanceCenterContentFragment.this.f9456t.setBackground(GuidanceCenterContentFragment.this.j);
                GuidanceCenterContentFragment.this.f9456t.invalidate();
            }
            if (FaceTecSDK.f9398a.f9353a) {
                GuidanceCenterContentFragment.this.f9456t.setOnClickRunnable(new A(this, 1));
            }
            int floor3 = (int) Math.floor((((double) floor) / 2.0d) / 1.3d);
            int floor4 = (int) Math.floor((((double) floor2) / 2.0d) / 1.3d);
            int width = GuidanceCenterContentFragment.this.f9453q.getWidth();
            int width2 = GuidanceCenterContentFragment.this.f9445h.getWidth();
            if (z9) {
                floor3 = (int) Math.floor(((double) (floor - i11)) / 2.0d);
                i9 = width - i11;
                i10 = i9;
            } else {
                if (!di.bp()) {
                    round2 = 0;
                }
                int i12 = width;
                i9 = width - (round2 << 1);
                i10 = i12;
            }
            if (z10) {
                floor4 = (int) Math.floor(((double) (floor2 - i11)) / 2.0d);
                width2 = GuidanceCenterContentFragment.this.f9445h.getWidth() - i11;
            }
            ba.e eVar = new ba.e(i9, floor3);
            ba.e eVar2 = new ba.e(i10, floor3);
            ba.e eVar3 = new ba.e(width2, floor4);
            int round4 = Math.round(ba.e(8));
            int round5 = Math.round(ba.e(40));
            int round6 = Math.round(ba.e(5));
            int round7 = Math.round(ba.e(36));
            int c9 = ba.c(GuidanceCenterContentFragment.this.f9451o, eVar, round4, round5);
            int c10 = ba.c(GuidanceCenterContentFragment.this.f9450n, eVar2, round4, round5);
            int c11 = ba.c(GuidanceCenterContentFragment.this.f9447k, eVar3, round6, round7);
            int c12 = ba.c(GuidanceCenterContentFragment.this.f9452p, eVar3, round6, round7);
            int min = Math.min(c9, c10);
            int round8 = (int) Math.round(((double) min) * 0.85d);
            if (c11 >= round8) {
                c11 = round8;
            }
            if (c12 >= c11) {
                c12 = c11;
            }
            float f13 = (float) min;
            GuidanceCenterContentFragment.this.f9451o.setTextSize(0, f13);
            GuidanceCenterContentFragment.this.f9450n.setTextSize(0, f13);
            float f14 = (float) c12;
            GuidanceCenterContentFragment.this.f9447k.setTextSize(0, f14);
            GuidanceCenterContentFragment.this.f9452p.setTextSize(0, f14);
            StringBuilder sb = new StringBuilder();
            sb.append(String.valueOf(GuidanceCenterContentFragment.this.f9451o.getText()));
            sb.append(GuidanceCenterContentFragment.this.f9450n.getText());
            GuidanceCenterContentFragment.this.f9438a.setContentDescription(sb.toString());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e() {
            bf bfVar = (bf) GuidanceCenterContentFragment.this.getActivity();
            if (bfVar != null) {
                bfVar.v();
            }
        }

        public final void onGlobalLayout() {
            GuidanceCenterContentFragment.this.d();
            GuidanceCenterContentFragment guidanceCenterContentFragment = GuidanceCenterContentFragment.this;
            if (!guidanceCenterContentFragment.f9443f) {
                guidanceCenterContentFragment.f9443f = true;
                guidanceCenterContentFragment.f9453q.post(new aq.c(new A(this, 0)));
            }
        }
    };
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public C0481i f9456t;

    public enum ScreenType {
        GENERIC,
        READY_OVAL
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.facetec_guidance_center_content_fragment, viewGroup, false);
        this.f9446i = inflate;
        return inflate;
    }

    public final void onDestroy() {
        super.onDestroy();
        d();
    }

    public final void onStart() {
        super.onStart();
        if (getArguments().getBoolean("isCameraPermissionsShowing")) {
            this.f9439b.setImportantForAccessibility(1);
            this.f9439b.sendAccessibilityEvent(8);
            this.f9439b.performAccessibilityAction(64, (Bundle) null);
            return;
        }
        this.f9445h.setImportantForAccessibility(1);
        RelativeLayout relativeLayout = this.f9445h;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9447k.getText());
        sb.append(" ");
        sb.append(this.f9452p.getText());
        relativeLayout.setContentDescription(sb.toString());
        this.f9438a.setImportantForAccessibility(1);
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9438a.setScreenReaderFocusable(true);
            this.f9445h.setScreenReaderFocusable(true);
        }
        this.f9438a.sendAccessibilityEvent(8);
        this.f9438a.performAccessibilityAction(64, (Bundle) null);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        View view2 = view;
        super.onViewCreated(view, bundle);
        this.f9442e = (LinearLayout) view2.findViewById(R.id.iconLayout);
        this.f9441d = (ImageView) view2.findViewById(R.id.iconImageView);
        TextView textView = (TextView) view2.findViewById(R.id.genericHeaderView);
        this.f9439b = textView;
        di.a(textView);
        this.f9439b.setTypeface(bm.f10125d);
        this.f9439b.setLineSpacing(0.0f, 1.1f);
        TextView textView2 = (TextView) view2.findViewById(R.id.feedbackIconsHeader);
        this.f9448l = textView2;
        di.a(textView2);
        this.f9448l.setTypeface(bm.f10125d);
        this.f9448l.setLineSpacing(0.0f, 1.1f);
        this.f9440c = (TextView) view2.findViewById(R.id.messageView1);
        this.f9449m = (TextView) view2.findViewById(R.id.messageView2);
        this.f9440c.setTypeface(bm.f10122a);
        this.f9449m.setTypeface(bm.f10122a);
        di.a(this.f9440c);
        di.a(this.f9449m);
        this.f9440c.setLineSpacing(0.0f, 1.1f);
        this.f9449m.setLineSpacing(0.0f, 1.1f);
        this.f9454r = (RelativeLayout) view2.findViewById(R.id.readyScreenContent);
        this.f9451o = (TextView) view2.findViewById(R.id.readyScreenHeader1);
        this.f9450n = (TextView) view2.findViewById(R.id.readyScreenHeader2);
        this.f9447k = (TextView) view2.findViewById(R.id.readyScreenSubtext1);
        this.f9452p = (TextView) view2.findViewById(R.id.readyScreenSubtext2);
        this.f9453q = (RelativeLayout) view2.findViewById(R.id.readyScreenHeaderOuterContainer);
        this.f9445h = (RelativeLayout) view2.findViewById(R.id.readyScreenSubtextOuterContainer);
        this.f9438a = (LinearLayout) view2.findViewById(R.id.readyScreenHeaderInnerContainer);
        this.f9456t = (C0481i) view2.findViewById(R.id.readyScreenSubtextInnerContainer);
        this.f9438a.setImportantForAccessibility(1);
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9438a.setAccessibilityHeading(true);
        }
        this.f9445h.setImportantForAccessibility(1);
        this.f9453q.setImportantForAccessibility(2);
        this.f9451o.setImportantForAccessibility(2);
        this.f9450n.setImportantForAccessibility(2);
        this.f9447k.setImportantForAccessibility(2);
        this.f9452p.setImportantForAccessibility(2);
        this.f9451o.setTypeface(di.N());
        this.f9450n.setTypeface(di.N());
        this.f9447k.setTypeface(di.K());
        this.f9452p.setTypeface(di.K());
        this.f9451o.setTextColor(di.h((Context) getActivity()));
        this.f9450n.setTextColor(di.h((Context) getActivity()));
        this.f9447k.setTextColor(di.j((Context) getActivity()));
        this.f9452p.setTextColor(di.j((Context) getActivity()));
        this.f9451o.setLineSpacing(0.0f, 1.1f);
        this.f9450n.setLineSpacing(0.0f, 1.1f);
        this.f9447k.setLineSpacing(0.0f, 1.1f);
        this.f9452p.setLineSpacing(0.0f, 1.1f);
        float a3 = di.a() * di.e();
        float f9 = 28.0f * a3;
        this.f9451o.setTextSize(2, f9);
        this.f9450n.setTextSize(2, f9);
        float f10 = 20.0f * a3;
        this.f9447k.setTextSize(2, f10);
        this.f9452p.setTextSize(2, f10);
        this.f9439b.setTextSize(2, f9);
        this.f9448l.setTextSize(2, f9);
        this.f9440c.setTextSize(2, f10);
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        int intValue = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
        view2.setPadding(intValue, intValue, intValue, 0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f9453q.getLayoutParams();
        layoutParams.setMarginStart(intValue);
        layoutParams.setMarginEnd(intValue);
        this.f9453q.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f9445h.getLayoutParams();
        layoutParams2.setMarginStart(intValue);
        layoutParams2.setMarginEnd(intValue);
        this.f9445h.setLayoutParams(layoutParams2);
        ScreenType screenType = (ScreenType) getArguments().get("screenType");
        int i6 = getArguments().getInt("header");
        ScreenType screenType2 = ScreenType.GENERIC;
        if (screenType == screenType2) {
            dg.c(this.f9439b, i6);
        } else {
            dg.c(this.f9448l, i6);
        }
        if (screenType == screenType2) {
            dg.c(this.f9440c, getArguments().getInt("message"));
        } else if (screenType == ScreenType.READY_OVAL) {
            this.f9454r.setVisibility(0);
            dm.a(this.f9451o, di.d(true, false));
            dm.a(this.f9450n, di.e(true, false));
            dm.a(this.f9447k, di.a(true, false));
            TextView textView3 = this.f9452p;
            Object[] objArr = {Boolean.TRUE, Boolean.FALSE};
            dm.a(textView3, (String) di.c(hl.d(), -430187921, hl.d(), 430187944, objArr, eh.f(), gd.AnonymousClass8.d()));
            Resources resources = getResources();
            GradientDrawable gradientDrawable = (GradientDrawable) resources.getDrawable(R.drawable.facetec_ready_header_background).mutate();
            this.f9444g = gradientDrawable;
            int c9 = fu.e.c();
            int e9 = qj.a.e();
            gradientDrawable.setCornerRadius(ba.d(((Integer) di.c(gd.AnonymousClass8.d(), -749436894, c9, 749436907, new Object[0], hk.d(), e9)).intValue()) * di.e());
            dm.c((Context) getActivity(), (Drawable) this.f9444g, di.W());
            GradientDrawable gradientDrawable2 = (GradientDrawable) resources.getDrawable(R.drawable.facetec_ready_subtext_background).mutate();
            this.j = gradientDrawable2;
            Object[] objArr2 = new Object[0];
            gradientDrawable2.setCornerRadius(ba.d(((Integer) di.c(gd.AnonymousClass8.d(), -749436894, fu.e.c(), 749436907, objArr2, hk.d(), qj.a.e())).intValue()) * di.e());
            dm.c((Context) getActivity(), (Drawable) this.j, di.W());
            this.f9453q.getViewTreeObserver().addOnGlobalLayoutListener(this.f9455s);
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f9442e.getLayoutParams();
        layoutParams3.height = Math.round(ba.d(78) * a3);
        layoutParams3.bottomMargin = intValue;
        this.f9442e.setLayoutParams(layoutParams3);
        ((LinearLayout.LayoutParams) this.f9439b.getLayoutParams()).bottomMargin = intValue;
    }

    public final void a(boolean z9) {
        TextView textView;
        if (c() && (textView = this.f9451o) != null && this.f9450n != null && this.f9447k != null && this.f9452p != null) {
            ba.e((List<TextView>) new ArrayList(Arrays.asList(new TextView[]{this.f9451o, this.f9450n})), textView.getCurrentTextColor(), di.h((Context) getActivity())).start();
            ba.e((List<TextView>) new ArrayList(Arrays.asList(new TextView[]{this.f9447k, this.f9452p})), this.f9447k.getCurrentTextColor(), di.j((Context) getActivity())).start();
            if (!z9) {
                return;
            }
            if (this.f9438a.getBackground() != null || this.f9456t.getBackground() != null) {
                int e9 = dm.e(getActivity(), FaceTecSDK.f9398a.j.readyScreenTextBackgroundColor);
                int e10 = dm.e(getActivity(), di.W());
                ba.e((List<Drawable>) new ArrayList(Arrays.asList(new GradientDrawable[]{this.f9444g, this.j})), (List<View>) new ArrayList(Arrays.asList(new LinearLayout[]{this.f9438a, this.f9456t})), e9, e10).start();
            }
        }
    }

    public final void c(int i6) {
        String[] split = dg.b(i6).split("\n\n");
        if (split.length == 2) {
            this.f9440c.setText(split[0]);
            this.f9449m.setText(split[1]);
            this.f9449m.setVisibility(0);
            return;
        }
        dg.c(this.f9440c, i6);
        this.f9449m.setVisibility(8);
    }

    public final void d() {
        RelativeLayout relativeLayout = this.f9453q;
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this.f9455s);
        }
    }

    public static GuidanceCenterContentFragment d(int i6, int i9, ScreenType screenType, float f9, float f10, int i10) {
        GuidanceCenterContentFragment guidanceCenterContentFragment = new GuidanceCenterContentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("header", i6);
        bundle.putInt("message", i9);
        bundle.putSerializable("screenType", screenType);
        bundle.putFloat("topOval", f9);
        bundle.putFloat("bottomOval", f10);
        bundle.putInt("retryActionButtonId", i10);
        guidanceCenterContentFragment.setArguments(bundle);
        return guidanceCenterContentFragment;
    }
}
