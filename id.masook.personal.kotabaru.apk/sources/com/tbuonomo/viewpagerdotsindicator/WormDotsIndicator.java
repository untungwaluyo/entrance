package com.tbuonomo.viewpagerdotsindicator;

import I6.B;
import a1.C0254a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import m0.d;
import m0.e;
import u5.C1770b;
import u5.C1771c;
import u5.C1772d;
import u5.C1773e;
import u5.C1774f;

public final class WormDotsIndicator extends C1772d {

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ int f15460p = 0;

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f15461h;

    /* renamed from: i  reason: collision with root package name */
    public final ViewGroup f15462i;
    public float j = (getContext().getResources().getDisplayMetrics().density * 2.0f);

    /* renamed from: k  reason: collision with root package name */
    public int f15463k;

    /* renamed from: l  reason: collision with root package name */
    public int f15464l;

    /* renamed from: m  reason: collision with root package name */
    public final d f15465m;

    /* renamed from: n  reason: collision with root package name */
    public final d f15466n;

    /* renamed from: o  reason: collision with root package name */
    public final LinearLayout f15467o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WormDotsIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewPager viewPager;
        C0254a adapter;
        k.f(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15467o = linearLayout;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i6 = (int) (getContext().getResources().getDisplayMetrics().density * ((float) 24));
        setPadding(i6, 0, i6, 0);
        setClipToPadding(false);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(0);
        addView(linearLayout);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        int i9 = typedValue.data;
        this.f15463k = i9;
        this.f15464l = i9;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1773e.f23482c);
            k.e(obtainStyledAttributes, "obtainStyledAttributes(...)");
            int color = obtainStyledAttributes.getColor(1, this.f15463k);
            this.f15463k = color;
            this.f15464l = obtainStyledAttributes.getColor(5, color);
            this.j = obtainStyledAttributes.getDimension(6, this.j);
            obtainStyledAttributes.recycle();
        }
        if (isInEditMode()) {
            a(5);
            addView(d(false));
        }
        C1770b pager = getPager();
        if (pager == null || (viewPager = (ViewPager) ((C1219j1) pager).f19016c) == null || (adapter = viewPager.getAdapter()) == null || ((B) adapter).f2703g.size() != 0) {
            ImageView imageView = this.f15461h;
            if (!(imageView == null || indexOfChild(imageView) == -1)) {
                removeView(this.f15461h);
            }
            ViewGroup d9 = d(false);
            this.f15462i = d9;
            this.f15461h = (ImageView) d9.findViewById(R.id.worm_dot);
            addView(this.f15462i);
            this.f15465m = new d(this.f15462i, d.f20481l);
            e eVar = new e(0.0f);
            double d10 = (double) 1.0f;
            eVar.f20499b = d10;
            eVar.f20500c = false;
            double d11 = (double) 300.0f;
            eVar.f20498a = Math.sqrt(d11);
            eVar.f20500c = false;
            d dVar = this.f15465m;
            k.c(dVar);
            dVar.j = eVar;
            this.f15466n = new d(this.f15462i, new C1774f(this));
            e eVar2 = new e(0.0f);
            eVar2.f20499b = d10;
            eVar2.f20500c = false;
            eVar2.f20498a = Math.sqrt(d11);
            eVar2.f20500c = false;
            d dVar2 = this.f15466n;
            k.c(dVar2);
            dVar2.j = eVar2;
        }
    }

    public final ViewGroup d(boolean z9) {
        int i6;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.worm_dot_layout, this, false);
        k.d(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) inflate;
        viewGroup.setLayoutDirection(0);
        View findViewById = viewGroup.findViewById(R.id.worm_dot);
        if (z9) {
            i6 = R.drawable.worm_dot_stroke_background;
        } else {
            i6 = R.drawable.worm_dot_background;
        }
        findViewById.setBackgroundResource(i6);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        k.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int dotsSize = (int) getDotsSize();
        layoutParams2.height = dotsSize;
        layoutParams2.width = dotsSize;
        layoutParams2.addRule(15, -1);
        layoutParams2.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        e(findViewById, z9);
        return viewGroup;
    }

    public final void e(View view, boolean z9) {
        Drawable background = view.getBackground();
        k.d(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        if (z9) {
            gradientDrawable.setStroke((int) this.j, this.f15464l);
        } else {
            gradientDrawable.setColor(this.f15463k);
        }
        gradientDrawable.setCornerRadius(getDotsCornerRadius());
    }

    public C1771c getType() {
        return C1771c.WORM;
    }

    public final void setDotIndicatorColor(int i6) {
        ImageView imageView = this.f15461h;
        if (imageView != null) {
            this.f15463k = i6;
            k.c(imageView);
            e(imageView, false);
        }
    }

    public final void setDotsStrokeWidth(float f9) {
        this.j = f9;
        Iterator it = this.f23473a.iterator();
        while (it.hasNext()) {
            ImageView imageView = (ImageView) it.next();
            k.c(imageView);
            e(imageView, true);
        }
    }

    public final void setStrokeDotsIndicatorColor(int i6) {
        this.f15464l = i6;
        Iterator it = this.f23473a.iterator();
        while (it.hasNext()) {
            ImageView imageView = (ImageView) it.next();
            k.c(imageView);
            e(imageView, true);
        }
    }
}
