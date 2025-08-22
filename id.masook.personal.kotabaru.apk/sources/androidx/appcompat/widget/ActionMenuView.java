package androidx.appcompat.widget;

import J1.C;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import b3.B;
import io.sentry.C1261v1;
import o.i;
import o.j;
import o.k;
import o.m;
import o.v;
import o.w;
import o.y;
import p.C1523f;
import p.C1529i;
import p.C1533k;
import p.C1535l;
import p.C1537m;
import p.C1539n;
import p.C1544p0;
import p.l1;

public class ActionMenuView extends LinearLayoutCompat implements j, y {

    /* renamed from: A  reason: collision with root package name */
    public C1539n f6930A;

    /* renamed from: p  reason: collision with root package name */
    public k f6931p;

    /* renamed from: q  reason: collision with root package name */
    public Context f6932q;

    /* renamed from: r  reason: collision with root package name */
    public int f6933r = 0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f6934s;

    /* renamed from: t  reason: collision with root package name */
    public C1533k f6935t;

    /* renamed from: u  reason: collision with root package name */
    public C f6936u;

    /* renamed from: v  reason: collision with root package name */
    public i f6937v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f6938w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public final int f6939y;

    /* renamed from: z  reason: collision with root package name */
    public final int f6940z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f9 = context.getResources().getDisplayMetrics().density;
        this.f6939y = (int) (56.0f * f9);
        this.f6940z = (int) (f9 * 4.0f);
        this.f6932q = context;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, p.m] */
    public static C1537m l() {
        ? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.f21861a = false;
        layoutParams.gravity = 16;
        return layoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v3, types: [android.widget.LinearLayout$LayoutParams, p.m] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static p.C1537m m(android.view.ViewGroup.LayoutParams r1) {
        /*
            if (r1 == 0) goto L_0x0020
            boolean r0 = r1 instanceof p.C1537m
            if (r0 == 0) goto L_0x0012
            p.m r0 = new p.m
            p.m r1 = (p.C1537m) r1
            r0.<init>(r1)
            boolean r1 = r1.f21861a
            r0.f21861a = r1
            goto L_0x0017
        L_0x0012:
            p.m r0 = new p.m
            r0.<init>(r1)
        L_0x0017:
            int r1 = r0.gravity
            if (r1 > 0) goto L_0x001f
            r1 = 16
            r0.gravity = r1
        L_0x001f:
            return r0
        L_0x0020:
            p.m r1 = l()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.m(android.view.ViewGroup$LayoutParams):p.m");
    }

    public final void c(k kVar) {
        this.f6931p = kVar;
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1537m;
    }

    public final boolean d(m mVar) {
        return this.f6931p.q(mVar, (w) null, 0);
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public Menu getMenu() {
        if (this.f6931p == null) {
            Context context = getContext();
            k kVar = new k(context);
            this.f6931p = kVar;
            kVar.f21062e = new C1261v1((Object) this);
            C1533k kVar2 = new C1533k(context);
            this.f6935t = kVar2;
            kVar2.f21834m = true;
            kVar2.f21835n = true;
            v vVar = this.f6936u;
            if (vVar == null) {
                vVar = new B(26);
            }
            kVar2.f21827e = vVar;
            this.f6931p.b(kVar2, this.f6932q);
            C1533k kVar3 = this.f6935t;
            kVar3.f21830h = this;
            this.f6931p = kVar3.f21825c;
        }
        return this.f6931p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1533k kVar = this.f6935t;
        C1529i iVar = kVar.j;
        if (iVar != null) {
            return iVar.getDrawable();
        }
        if (kVar.f21833l) {
            return kVar.f21832k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f6933r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final /* bridge */ /* synthetic */ C1544p0 h() {
        return l();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, p.p0] */
    public final C1544p0 i(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    public final /* bridge */ /* synthetic */ C1544p0 j(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i6) {
        boolean z9 = false;
        if (i6 == 0) {
            return false;
        }
        View childAt = getChildAt(i6 - 1);
        View childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof C1535l)) {
            z9 = ((C1535l) childAt).b();
        }
        if (i6 <= 0 || !(childAt2 instanceof C1535l)) {
            return z9;
        }
        return z9 | ((C1535l) childAt2).c();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1533k kVar = this.f6935t;
        if (kVar != null) {
            kVar.e(false);
            if (this.f6935t.f()) {
                this.f6935t.c();
                this.f6935t.n();
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1533k kVar = this.f6935t;
        if (kVar != null) {
            kVar.c();
            C1523f fVar = kVar.f21842u;
            if (fVar != null && fVar.b()) {
                fVar.f21130i.dismiss();
            }
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        int i14;
        if (!this.f6938w) {
            super.onLayout(z9, i6, i9, i10, i11);
            return;
        }
        int childCount = getChildCount();
        int i15 = (i11 - i9) / 2;
        int dividerWidth = getDividerWidth();
        int i16 = i10 - i6;
        int paddingRight = (i16 - getPaddingRight()) - getPaddingLeft();
        boolean z11 = l1.f21858a;
        if (getLayoutDirection() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                C1537m mVar = (C1537m) childAt.getLayoutParams();
                if (mVar.f21861a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i19)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z10) {
                        i13 = getPaddingLeft() + mVar.leftMargin;
                        i14 = i13 + measuredWidth;
                    } else {
                        i14 = (getWidth() - getPaddingRight()) - mVar.rightMargin;
                        i13 = i14 - measuredWidth;
                    }
                    int i20 = i15 - (measuredHeight / 2);
                    childAt.layout(i13, i20, i14, measuredHeight + i20);
                    paddingRight -= measuredWidth;
                    i17 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + mVar.leftMargin) + mVar.rightMargin;
                    n(i19);
                    i18++;
                }
            }
        }
        if (childCount == 1 && i17 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i21 = (i16 / 2) - (measuredWidth2 / 2);
            int i22 = i15 - (measuredHeight2 / 2);
            childAt2.layout(i21, i22, measuredWidth2 + i21, measuredHeight2 + i22);
            return;
        }
        int i23 = i18 - (i17 ^ 1);
        if (i23 > 0) {
            i12 = paddingRight / i23;
        } else {
            i12 = 0;
        }
        int max = Math.max(0, i12);
        if (z10) {
            int width = getWidth() - getPaddingRight();
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt3 = getChildAt(i24);
                C1537m mVar2 = (C1537m) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !mVar2.f21861a) {
                    int i25 = width - mVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i26 = i15 - (measuredHeight3 / 2);
                    childAt3.layout(i25 - measuredWidth3, i26, i25, measuredHeight3 + i26);
                    width = i25 - ((measuredWidth3 + mVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt4 = getChildAt(i27);
            C1537m mVar3 = (C1537m) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !mVar3.f21861a) {
                int i28 = paddingLeft + mVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i29 = i15 - (measuredHeight4 / 2);
                childAt4.layout(i28, i29, i28 + measuredWidth4, measuredHeight4 + i29);
                paddingLeft = measuredWidth4 + mVar3.rightMargin + max + i28;
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        boolean z9;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z14;
        int i16;
        int i17;
        boolean z15;
        int i18;
        ActionMenuItemView actionMenuItemView;
        boolean z16;
        int i19;
        boolean z17;
        k kVar;
        boolean z18 = this.f6938w;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f6938w = z9;
        if (z18 != z9) {
            this.x = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (!(!this.f6938w || (kVar = this.f6931p) == null || size == this.x)) {
            this.x = size;
            kVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f6938w || childCount <= 0) {
            int i20 = i9;
            for (int i21 = 0; i21 < childCount; i21++) {
                C1537m mVar = (C1537m) getChildAt(i21).getLayoutParams();
                mVar.rightMargin = 0;
                mVar.leftMargin = 0;
            }
            super.onMeasure(i6, i9);
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i6);
        int size3 = View.MeasureSpec.getSize(i9);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, paddingBottom, -2);
        int i22 = size2 - paddingRight;
        int i23 = this.f6939y;
        int i24 = i22 / i23;
        int i25 = i22 % i23;
        if (i24 == 0) {
            setMeasuredDimension(i22, 0);
            return;
        }
        int i26 = (i25 / i24) + i23;
        int childCount2 = getChildCount();
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        boolean z19 = false;
        long j = 0;
        int i31 = 0;
        while (true) {
            i10 = this.f6940z;
            if (i30 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i30);
            int i32 = size3;
            int i33 = i22;
            if (childAt.getVisibility() == 8) {
                i16 = mode;
                i17 = paddingBottom;
            } else {
                boolean z20 = childAt instanceof ActionMenuItemView;
                int i34 = i28 + 1;
                if (z20) {
                    childAt.setPadding(i10, 0, i10, 0);
                }
                C1537m mVar2 = (C1537m) childAt.getLayoutParams();
                mVar2.f21866f = false;
                mVar2.f21863c = 0;
                mVar2.f21862b = 0;
                mVar2.f21864d = false;
                mVar2.leftMargin = 0;
                mVar2.rightMargin = 0;
                if (!z20 || TextUtils.isEmpty(((ActionMenuItemView) childAt).getText())) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                mVar2.f21865e = z15;
                if (mVar2.f21861a) {
                    i18 = 1;
                } else {
                    i18 = i24;
                }
                int i35 = i34;
                C1537m mVar3 = (C1537m) childAt.getLayoutParams();
                i16 = mode;
                i17 = paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                if (z20) {
                    actionMenuItemView = (ActionMenuItemView) childAt;
                } else {
                    actionMenuItemView = null;
                }
                if (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) {
                    z16 = false;
                } else {
                    z16 = true;
                }
                if (i18 <= 0 || (z16 && i18 < 2)) {
                    i19 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i18 * i26, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i19 = measuredWidth / i26;
                    if (measuredWidth % i26 != 0) {
                        i19++;
                    }
                    if (z16 && i19 < 2) {
                        i19 = 2;
                    }
                }
                if (mVar3.f21861a || !z16) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                mVar3.f21864d = z17;
                mVar3.f21862b = i19;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19 * i26, 1073741824), makeMeasureSpec);
                i29 = Math.max(i29, i19);
                if (mVar2.f21864d) {
                    i31++;
                }
                if (mVar2.f21861a) {
                    z19 = true;
                }
                i24 -= i19;
                i27 = Math.max(i27, childAt.getMeasuredHeight());
                if (i19 == 1) {
                    j |= (long) (1 << i30);
                }
                i28 = i35;
            }
            i30++;
            size3 = i32;
            i22 = i33;
            paddingBottom = i17;
            mode = i16;
        }
        int i36 = mode;
        int i37 = i22;
        int i38 = size3;
        if (!z19 || i28 != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z21 = false;
        while (true) {
            if (i31 <= 0 || i24 <= 0) {
                z11 = z21;
            } else {
                int i39 = Integer.MAX_VALUE;
                int i40 = 0;
                int i41 = 0;
                long j5 = 0;
                while (i41 < childCount2) {
                    C1537m mVar4 = (C1537m) getChildAt(i41).getLayoutParams();
                    boolean z22 = z21;
                    if (mVar4.f21864d) {
                        int i42 = mVar4.f21862b;
                        if (i42 < i39) {
                            j5 = 1 << i41;
                            i39 = i42;
                            i40 = 1;
                        } else if (i42 == i39) {
                            j5 |= 1 << i41;
                            i40++;
                        }
                    }
                    i41++;
                    z21 = z22;
                }
                z11 = z21;
                j |= j5;
                if (i40 > i24) {
                    break;
                }
                int i43 = i39 + 1;
                int i44 = 0;
                while (i44 < childCount2) {
                    View childAt2 = getChildAt(i44);
                    C1537m mVar5 = (C1537m) childAt2.getLayoutParams();
                    int i45 = i27;
                    int i46 = childMeasureSpec;
                    int i47 = childCount2;
                    long j9 = (long) (1 << i44);
                    if ((j5 & j9) != 0) {
                        if (!z10 || !mVar5.f21865e) {
                            z14 = true;
                        } else {
                            z14 = true;
                            if (i24 == 1) {
                                childAt2.setPadding(i10 + i26, 0, i10, 0);
                            }
                        }
                        mVar5.f21862b += z14 ? 1 : 0;
                        mVar5.f21866f = z14;
                        i24--;
                    } else if (mVar5.f21862b == i43) {
                        j |= j9;
                    }
                    i44++;
                    childMeasureSpec = i46;
                    i27 = i45;
                    childCount2 = i47;
                }
                z21 = true;
            }
        }
        z11 = z21;
        int i48 = i27;
        int i49 = childMeasureSpec;
        int i50 = childCount2;
        if (z19 || i28 != 1) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (i24 <= 0 || j == 0 || (i24 >= i28 - 1 && !z12 && i29 <= 1)) {
            i11 = i50;
            z13 = z11;
        } else {
            float bitCount = (float) Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((C1537m) getChildAt(0).getLayoutParams()).f21865e) {
                    bitCount -= 0.5f;
                }
                int i51 = i50 - 1;
                if ((j & ((long) (1 << i51))) != 0 && !((C1537m) getChildAt(i51).getLayoutParams()).f21865e) {
                    bitCount -= 0.5f;
                }
            }
            if (bitCount > 0.0f) {
                i15 = (int) (((float) (i24 * i26)) / bitCount);
            } else {
                i15 = 0;
            }
            boolean z23 = z11;
            i11 = i50;
            for (int i52 = 0; i52 < i11; i52++) {
                if ((j & ((long) (1 << i52))) != 0) {
                    View childAt3 = getChildAt(i52);
                    C1537m mVar6 = (C1537m) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        mVar6.f21863c = i15;
                        mVar6.f21866f = true;
                        if (i52 == 0 && !mVar6.f21865e) {
                            mVar6.leftMargin = (-i15) / 2;
                        }
                        z23 = true;
                    } else {
                        if (mVar6.f21861a) {
                            mVar6.f21863c = i15;
                            mVar6.f21866f = true;
                            mVar6.rightMargin = (-i15) / 2;
                            z23 = true;
                        } else {
                            if (i52 != 0) {
                                mVar6.leftMargin = i15 / 2;
                            }
                            if (i52 != i11 - 1) {
                                mVar6.rightMargin = i15 / 2;
                            }
                        }
                    }
                }
            }
            z13 = z23;
        }
        if (z13) {
            int i53 = 0;
            while (i53 < i11) {
                View childAt4 = getChildAt(i53);
                C1537m mVar7 = (C1537m) childAt4.getLayoutParams();
                if (!mVar7.f21866f) {
                    i14 = i49;
                } else {
                    i14 = i49;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((mVar7.f21862b * i26) + mVar7.f21863c, 1073741824), i14);
                }
                i53++;
                i49 = i14;
            }
        }
        if (i36 != 1073741824) {
            i13 = i37;
            i12 = i48;
        } else {
            i12 = i38;
            i13 = i37;
        }
        setMeasuredDimension(i13, i12);
    }

    public void setExpandedActionViewsExclusive(boolean z9) {
        this.f6935t.f21839r = z9;
    }

    public void setOnMenuItemClickListener(C1539n nVar) {
        this.f6930A = nVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1533k kVar = this.f6935t;
        C1529i iVar = kVar.j;
        if (iVar != null) {
            iVar.setImageDrawable(drawable);
            return;
        }
        kVar.f21833l = true;
        kVar.f21832k = drawable;
    }

    public void setOverflowReserved(boolean z9) {
        this.f6934s = z9;
    }

    public void setPopupTheme(int i6) {
        if (this.f6933r != i6) {
            this.f6933r = i6;
            if (i6 == 0) {
                this.f6932q = getContext();
            } else {
                this.f6932q = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(C1533k kVar) {
        this.f6935t = kVar;
        kVar.f21830h = this;
        this.f6931p = kVar.f21825c;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }
}
