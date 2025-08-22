package me.relex.circleindicator;

import A6.h;
import H0.L;
import H0.N;
import H0.Q;
import H0.g0;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.masook.personal.kotabaru.R;
import p8.C1600a;
import p8.C1601b;

public class CircleIndicator2 extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public final int f20660a = -1;

    /* renamed from: b  reason: collision with root package name */
    public final int f20661b = -1;

    /* renamed from: c  reason: collision with root package name */
    public final int f20662c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final int f20663d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20664e;

    /* renamed from: f  reason: collision with root package name */
    public final Animator f20665f;

    /* renamed from: g  reason: collision with root package name */
    public final Animator f20666g;

    /* renamed from: h  reason: collision with root package name */
    public final Animator f20667h;

    /* renamed from: i  reason: collision with root package name */
    public final Animator f20668i;
    public int j = -1;

    /* renamed from: k  reason: collision with root package name */
    public RecyclerView f20669k;

    /* renamed from: l  reason: collision with root package name */
    public L f20670l;

    /* renamed from: m  reason: collision with root package name */
    public final h f20671m;

    /* renamed from: n  reason: collision with root package name */
    public final g0 f20672n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CircleIndicator2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Animator animator;
        Animator animator2;
        AttributeSet attributeSet2 = attributeSet;
        int i15 = -1;
        int i16 = R.drawable.white_radius;
        int i17 = 0;
        int i18 = R.animator.scale_with_alpha;
        if (attributeSet2 == null) {
            i14 = 17;
            i13 = -1;
            i12 = -1;
            i11 = 0;
            i10 = R.drawable.white_radius;
            i9 = 0;
            i6 = 0;
        } else {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet2, C1601b.f22239a);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, -1);
            i13 = obtainStyledAttributes.getDimensionPixelSize(5, -1);
            i12 = obtainStyledAttributes.getDimensionPixelSize(6, -1);
            i18 = obtainStyledAttributes.getResourceId(0, R.animator.scale_with_alpha);
            i11 = obtainStyledAttributes.getResourceId(1, 0);
            i10 = obtainStyledAttributes.getResourceId(2, R.drawable.white_radius);
            i9 = obtainStyledAttributes.getResourceId(3, i10);
            i6 = obtainStyledAttributes.getInt(7, -1);
            int i19 = obtainStyledAttributes.getInt(4, -1);
            obtainStyledAttributes.recycle();
            i14 = i19;
            i15 = dimensionPixelSize;
        }
        int applyDimension = (int) (TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()) + 0.5f);
        this.f20661b = i15 < 0 ? applyDimension : i15;
        this.f20662c = i13 < 0 ? applyDimension : i13;
        this.f20660a = i12 < 0 ? applyDimension : i12;
        this.f20665f = AnimatorInflater.loadAnimator(getContext(), i18);
        Animator loadAnimator = AnimatorInflater.loadAnimator(getContext(), i18);
        this.f20667h = loadAnimator;
        loadAnimator.setDuration(0);
        if (i11 == 0) {
            animator = AnimatorInflater.loadAnimator(getContext(), i18);
            animator.setInterpolator(new N(4));
        } else {
            animator = AnimatorInflater.loadAnimator(getContext(), i11);
        }
        this.f20666g = animator;
        if (i11 == 0) {
            animator2 = AnimatorInflater.loadAnimator(getContext(), i18);
            animator2.setInterpolator(new N(4));
        } else {
            animator2 = AnimatorInflater.loadAnimator(getContext(), i11);
        }
        this.f20668i = animator2;
        animator2.setDuration(0);
        this.f20663d = i10 != 0 ? i10 : i16;
        this.f20664e = i9 != 0 ? i9 : i10;
        setOrientation(i6 == 1 ? 1 : i17);
        setGravity(i14 < 0 ? 17 : i14);
        if (isInEditMode()) {
            a(3, 1);
        }
        this.f20671m = new h(this, 5);
        this.f20672n = new g0(this, 2);
    }

    public final void a(int i6, int i9) {
        if (this.f20667h.isRunning()) {
            this.f20667h.end();
            this.f20667h.cancel();
        }
        if (this.f20668i.isRunning()) {
            this.f20668i.end();
            this.f20668i.cancel();
        }
        int childCount = getChildCount();
        if (i6 < childCount) {
            removeViews(i6, childCount - i6);
        } else if (i6 > childCount) {
            int i10 = i6 - childCount;
            int orientation = getOrientation();
            for (int i11 = 0; i11 < i10; i11++) {
                View view = new View(getContext());
                LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
                generateDefaultLayoutParams.width = this.f20661b;
                generateDefaultLayoutParams.height = this.f20662c;
                if (orientation == 0) {
                    int i12 = this.f20660a;
                    generateDefaultLayoutParams.leftMargin = i12;
                    generateDefaultLayoutParams.rightMargin = i12;
                } else {
                    int i13 = this.f20660a;
                    generateDefaultLayoutParams.topMargin = i13;
                    generateDefaultLayoutParams.bottomMargin = i13;
                }
                addView(view, generateDefaultLayoutParams);
            }
        }
        for (int i14 = 0; i14 < i6; i14++) {
            View childAt = getChildAt(i14);
            if (i9 == i14) {
                childAt.setBackgroundResource(this.f20663d);
                this.f20667h.setTarget(childAt);
                this.f20667h.start();
                this.f20667h.end();
            } else {
                childAt.setBackgroundResource(this.f20664e);
                this.f20668i.setTarget(childAt);
                this.f20668i.start();
                this.f20668i.end();
            }
        }
        this.j = i9;
    }

    public Q getAdapterDataObserver() {
        return this.f20672n;
    }

    public /* bridge */ /* synthetic */ void setIndicatorCreatedListener(C1600a aVar) {
    }
}
