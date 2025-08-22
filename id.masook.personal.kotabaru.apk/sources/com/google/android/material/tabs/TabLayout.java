package com.google.android.material.tabs;

import F3.e;
import I6.j;
import J3.b;
import J3.c;
import J3.g;
import J3.h;
import J3.i;
import J3.k;
import M3.a;
import U.d;
import a1.C0254a;
import a1.C0255b;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.datastore.preferences.protobuf.i0;
import androidx.viewpager.widget.ViewPager;
import g3.C0975a;
import h.C1014a;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import l1.C1393f;
import w.C1807a;
import y3.D;

@C0255b
public class TabLayout extends HorizontalScrollView {

    /* renamed from: V  reason: collision with root package name */
    public static final d f14138V = new d(16);

    /* renamed from: A  reason: collision with root package name */
    public int f14139A;

    /* renamed from: B  reason: collision with root package name */
    public int f14140B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f14141C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f14142D;

    /* renamed from: E  reason: collision with root package name */
    public int f14143E = -1;

    /* renamed from: F  reason: collision with root package name */
    public int f14144F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f14145G;

    /* renamed from: H  reason: collision with root package name */
    public e f14146H;

    /* renamed from: I  reason: collision with root package name */
    public final TimeInterpolator f14147I;

    /* renamed from: J  reason: collision with root package name */
    public c f14148J;

    /* renamed from: K  reason: collision with root package name */
    public final ArrayList f14149K = new ArrayList();

    /* renamed from: L  reason: collision with root package name */
    public j f14150L;

    /* renamed from: M  reason: collision with root package name */
    public ValueAnimator f14151M;

    /* renamed from: N  reason: collision with root package name */
    public ViewPager f14152N;

    /* renamed from: O  reason: collision with root package name */
    public C0254a f14153O;

    /* renamed from: P  reason: collision with root package name */
    public J3.e f14154P;
    public i Q;

    /* renamed from: R  reason: collision with root package name */
    public b f14155R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f14156S;

    /* renamed from: T  reason: collision with root package name */
    public int f14157T;

    /* renamed from: U  reason: collision with root package name */
    public final U.c f14158U = new U.c(12);

    /* renamed from: a  reason: collision with root package name */
    public int f14159a = -1;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f14160b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public h f14161c;

    /* renamed from: d  reason: collision with root package name */
    public final g f14162d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14163e;

    /* renamed from: f  reason: collision with root package name */
    public final int f14164f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14165g;

    /* renamed from: h  reason: collision with root package name */
    public final int f14166h;

    /* renamed from: i  reason: collision with root package name */
    public final int f14167i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f14168k = -1;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f14169l;

    /* renamed from: m  reason: collision with root package name */
    public ColorStateList f14170m;

    /* renamed from: n  reason: collision with root package name */
    public ColorStateList f14171n;

    /* renamed from: o  reason: collision with root package name */
    public Drawable f14172o;

    /* renamed from: p  reason: collision with root package name */
    public int f14173p = 0;

    /* renamed from: q  reason: collision with root package name */
    public final float f14174q;

    /* renamed from: r  reason: collision with root package name */
    public final float f14175r;

    /* renamed from: s  reason: collision with root package name */
    public final int f14176s;

    /* renamed from: t  reason: collision with root package name */
    public int f14177t = Integer.MAX_VALUE;

    /* renamed from: u  reason: collision with root package name */
    public final int f14178u;

    /* renamed from: v  reason: collision with root package name */
    public final int f14179v;

    /* renamed from: w  reason: collision with root package name */
    public final int f14180w;
    public final int x;

    /* renamed from: y  reason: collision with root package name */
    public int f14181y;

    /* renamed from: z  reason: collision with root package name */
    public final int f14182z;

    /* JADX INFO: finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.tabStyle, 2131886937), attributeSet, R.attr.tabStyle);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        g gVar = new g(this, context2);
        this.f14162d = gVar;
        super.addView(gVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray h5 = D.h(context2, attributeSet, C0975a.f16314J, R.attr.tabStyle, 2131886937, 24);
        ColorStateList j5 = i0.j(getBackground());
        if (j5 != null) {
            F3.g gVar2 = new F3.g();
            gVar2.l(j5);
            gVar2.j(context2);
            gVar2.k(ViewCompat.n(this));
            ViewCompat.f0(this, gVar2);
        }
        setSelectedTabIndicator(com.bumptech.glide.d.o(context2, h5, 5));
        setSelectedTabIndicatorColor(h5.getColor(8, 0));
        gVar.b(h5.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(h5.getInt(10, 0));
        setTabIndicatorAnimationMode(h5.getInt(7, 0));
        setTabIndicatorFullWidth(h5.getBoolean(9, true));
        int dimensionPixelSize = h5.getDimensionPixelSize(16, 0);
        this.f14166h = dimensionPixelSize;
        this.f14165g = dimensionPixelSize;
        this.f14164f = dimensionPixelSize;
        this.f14163e = dimensionPixelSize;
        this.f14163e = h5.getDimensionPixelSize(19, dimensionPixelSize);
        this.f14164f = h5.getDimensionPixelSize(20, dimensionPixelSize);
        this.f14165g = h5.getDimensionPixelSize(18, dimensionPixelSize);
        this.f14166h = h5.getDimensionPixelSize(17, dimensionPixelSize);
        if (com.bumptech.glide.c.n(context2, R.attr.isMaterial3Theme, false)) {
            this.f14167i = R.attr.textAppearanceTitleSmall;
        } else {
            this.f14167i = R.attr.textAppearanceButton;
        }
        int resourceId = h5.getResourceId(24, 2131886574);
        this.j = resourceId;
        int[] iArr = C1014a.f16827y;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = (float) obtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f14174q = dimensionPixelSize2;
            this.f14169l = com.bumptech.glide.d.j(context2, obtainStyledAttributes, 3);
            obtainStyledAttributes.recycle();
            if (h5.hasValue(22)) {
                this.f14168k = h5.getResourceId(22, resourceId);
            }
            int i6 = this.f14168k;
            if (i6 != -1) {
                TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(i6, iArr);
                try {
                    obtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList j9 = com.bumptech.glide.d.j(context2, obtainStyledAttributes2, 3);
                    if (j9 != null) {
                        int defaultColor = this.f14169l.getDefaultColor();
                        int colorForState = j9.getColorForState(new int[]{16842913}, j9.getDefaultColor());
                        this.f14169l = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{colorForState, defaultColor});
                    }
                } finally {
                    obtainStyledAttributes2.recycle();
                }
            }
            if (h5.hasValue(25)) {
                this.f14169l = com.bumptech.glide.d.j(context2, h5, 25);
            }
            if (h5.hasValue(23)) {
                int color = h5.getColor(23, 0);
                int defaultColor2 = this.f14169l.getDefaultColor();
                this.f14169l = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{color, defaultColor2});
            }
            this.f14170m = com.bumptech.glide.d.j(context2, h5, 3);
            D.j(h5.getInt(4, -1), (PorterDuff.Mode) null);
            this.f14171n = com.bumptech.glide.d.j(context2, h5, 21);
            this.f14182z = h5.getInt(6, 300);
            this.f14147I = C1393f.u(context2, R.attr.motionEasingEmphasizedInterpolator, C1041a.f16919b);
            this.f14178u = h5.getDimensionPixelSize(14, -1);
            this.f14179v = h5.getDimensionPixelSize(13, -1);
            this.f14176s = h5.getResourceId(0, 0);
            this.x = h5.getDimensionPixelSize(1, 0);
            this.f14140B = h5.getInt(15, 1);
            this.f14181y = h5.getInt(2, 0);
            this.f14141C = h5.getBoolean(12, false);
            this.f14145G = h5.getBoolean(26, false);
            h5.recycle();
            Resources resources = getResources();
            this.f14175r = (float) resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.f14180w = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            b();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f14160b;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = (h) arrayList.get(i6);
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i6 = this.f14178u;
        if (i6 != -1) {
            return i6;
        }
        int i9 = this.f14140B;
        if (i9 == 0 || i9 == 2) {
            return this.f14180w;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f14162d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i6) {
        boolean z9;
        boolean z10;
        g gVar = this.f14162d;
        int childCount = gVar.getChildCount();
        if (i6 < childCount) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = gVar.getChildAt(i9);
                boolean z11 = true;
                if ((i9 != i6 || childAt.isSelected()) && (i9 == i6 || !childAt.isSelected())) {
                    if (i9 == i6) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    childAt.setSelected(z10);
                    if (i9 != i6) {
                        z11 = false;
                    }
                    childAt.setActivated(z11);
                } else {
                    if (i9 == i6) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    childAt.setSelected(z9);
                    if (i9 != i6) {
                        z11 = false;
                    }
                    childAt.setActivated(z11);
                    if (childAt instanceof k) {
                        ((k) childAt).f();
                    }
                }
            }
        }
    }

    public final void a(int i6) {
        if (i6 != -1) {
            if (getWindowToken() != null && ViewCompat.I(this)) {
                g gVar = this.f14162d;
                int childCount = gVar.getChildCount();
                int i9 = 0;
                while (i9 < childCount) {
                    if (gVar.getChildAt(i9).getWidth() > 0) {
                        i9++;
                    }
                }
                int scrollX = getScrollX();
                int c9 = c(i6, 0.0f);
                if (scrollX != c9) {
                    d();
                    this.f14151M.setIntValues(new int[]{scrollX, c9});
                    this.f14151M.start();
                }
                ValueAnimator valueAnimator = gVar.f3115a;
                if (!(valueAnimator == null || !valueAnimator.isRunning() || gVar.f3117c.f14159a == i6)) {
                    gVar.f3115a.cancel();
                }
                gVar.d(i6, this.f14182z, true);
                return;
            }
            h(i6, 0.0f, true, true, true);
        }
    }

    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r0 != 2) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r4 = this;
            int r0 = r4.f14140B
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L_0x000b
            if (r0 != r1) goto L_0x0009
            goto L_0x000b
        L_0x0009:
            r0 = 0
            goto L_0x0014
        L_0x000b:
            int r0 = r4.x
            int r3 = r4.f14163e
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L_0x0014:
            J3.g r3 = r4.f14162d
            androidx.core.view.ViewCompat.n0(r3, r0, r2, r2, r2)
            int r0 = r4.f14140B
            r2 = 1
            if (r0 == 0) goto L_0x0027
            if (r0 == r2) goto L_0x0023
            if (r0 == r1) goto L_0x0023
            goto L_0x003a
        L_0x0023:
            r3.setGravity(r2)
            goto L_0x003a
        L_0x0027:
            int r0 = r4.f14181y
            if (r0 == 0) goto L_0x0034
            if (r0 == r2) goto L_0x0030
            if (r0 == r1) goto L_0x0034
            goto L_0x003a
        L_0x0030:
            r3.setGravity(r2)
            goto L_0x003a
        L_0x0034:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravity(r0)
        L_0x003a:
            r4.j(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.b():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r5.f14162d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(int r6, float r7) {
        /*
            r5 = this;
            int r0 = r5.f14140B
            r1 = 0
            r2 = 2
            if (r0 == 0) goto L_0x000a
            if (r0 != r2) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            return r1
        L_0x000a:
            J3.g r0 = r5.f14162d
            android.view.View r3 = r0.getChildAt(r6)
            if (r3 != 0) goto L_0x0013
            return r1
        L_0x0013:
            int r6 = r6 + 1
            int r4 = r0.getChildCount()
            if (r6 >= r4) goto L_0x0020
            android.view.View r6 = r0.getChildAt(r6)
            goto L_0x0021
        L_0x0020:
            r6 = 0
        L_0x0021:
            int r0 = r3.getWidth()
            if (r6 == 0) goto L_0x002b
            int r1 = r6.getWidth()
        L_0x002b:
            int r6 = r3.getLeft()
            int r3 = r0 / 2
            int r3 = r3 + r6
            int r6 = r5.getWidth()
            int r6 = r6 / r2
            int r3 = r3 - r6
            int r0 = r0 + r1
            float r6 = (float) r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r6 = r6 * r0
            float r6 = r6 * r7
            int r6 = (int) r6
            int r7 = androidx.core.view.ViewCompat.s(r5)
            if (r7 != 0) goto L_0x0049
            int r3 = r3 + r6
            goto L_0x004a
        L_0x0049:
            int r3 = r3 - r6
        L_0x004a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.c(int, float):int");
    }

    public final void d() {
        if (this.f14151M == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f14151M = valueAnimator;
            valueAnimator.setInterpolator(this.f14147I);
            this.f14151M.setDuration((long) this.f14182z);
            this.f14151M.addUpdateListener(new D5.a(this, 2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.CharSequence} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.CharSequence} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: J3.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: J3.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: J3.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: java.lang.CharSequence} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v14, resolved type: J3.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: J3.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v18, resolved type: J3.k} */
    /* JADX WARNING: type inference failed for: r11v4, types: [J3.h, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r16 = this;
            r0 = r16
            J3.g r1 = r0.f14162d
            int r2 = r1.getChildCount()
            r3 = 1
            int r2 = r2 - r3
        L_0x000a:
            U.c r4 = r0.f14158U
            r5 = 0
            r6 = 0
            if (r2 < 0) goto L_0x002a
            android.view.View r7 = r1.getChildAt(r2)
            J3.k r7 = (J3.k) r7
            r1.removeViewAt(r2)
            if (r7 == 0) goto L_0x0024
            r7.setTab(r6)
            r7.setSelected(r5)
            r4.c(r7)
        L_0x0024:
            r16.requestLayout()
            int r2 = r2 + -1
            goto L_0x000a
        L_0x002a:
            java.util.ArrayList r2 = r0.f14160b
            java.util.Iterator r7 = r2.iterator()
        L_0x0030:
            boolean r8 = r7.hasNext()
            U.d r9 = f14138V
            r10 = -1
            if (r8 == 0) goto L_0x0050
            java.lang.Object r8 = r7.next()
            J3.h r8 = (J3.h) r8
            r7.remove()
            r8.f3121d = r6
            r8.f3122e = r6
            r8.f3118a = r6
            r8.f3119b = r10
            r8.f3120c = r6
            r9.c(r8)
            goto L_0x0030
        L_0x0050:
            r0.f14161c = r6
            a1.a r7 = r0.f14153O
            if (r7 == 0) goto L_0x0160
            I6.B r7 = (I6.B) r7
            java.util.ArrayList r7 = r7.f2703g
            int r7 = r7.size()
            r8 = 0
        L_0x005f:
            if (r8 >= r7) goto L_0x0135
            java.lang.Object r11 = r9.a()
            J3.h r11 = (J3.h) r11
            if (r11 != 0) goto L_0x0070
            J3.h r11 = new J3.h
            r11.<init>()
            r11.f3119b = r10
        L_0x0070:
            r11.f3121d = r0
            if (r4 == 0) goto L_0x007b
            java.lang.Object r12 = r4.a()
            J3.k r12 = (J3.k) r12
            goto L_0x007c
        L_0x007b:
            r12 = r6
        L_0x007c:
            if (r12 != 0) goto L_0x0087
            J3.k r12 = new J3.k
            android.content.Context r13 = r16.getContext()
            r12.<init>(r0, r13)
        L_0x0087:
            r12.setTab(r11)
            r12.setFocusable(r3)
            int r13 = r16.getTabMinWidth()
            r12.setMinimumWidth(r13)
            boolean r13 = android.text.TextUtils.isEmpty(r6)
            if (r13 == 0) goto L_0x00a0
            java.lang.CharSequence r13 = r11.f3118a
            r12.setContentDescription(r13)
            goto L_0x00a3
        L_0x00a0:
            r12.setContentDescription(r6)
        L_0x00a3:
            r11.f3122e = r12
            a1.a r12 = r0.f14153O
            I6.B r12 = (I6.B) r12
            java.util.ArrayList r12 = r12.f2704h
            java.lang.Object r12 = r12.get(r8)
            java.lang.String r13 = "get(...)"
            kotlin.jvm.internal.k.e(r12, r13)
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            boolean r13 = android.text.TextUtils.isEmpty(r6)
            if (r13 == 0) goto L_0x00c7
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 != 0) goto L_0x00c7
            J3.k r13 = r11.f3122e
            r13.setContentDescription(r12)
        L_0x00c7:
            r11.f3118a = r12
            J3.k r12 = r11.f3122e
            if (r12 == 0) goto L_0x00d0
            r12.d()
        L_0x00d0:
            int r12 = r2.size()
            com.google.android.material.tabs.TabLayout r13 = r11.f3121d
            if (r13 != r0) goto L_0x012d
            r11.f3119b = r12
            r2.add(r12, r11)
            int r13 = r2.size()
            int r12 = r12 + 1
            r14 = -1
        L_0x00e4:
            if (r12 >= r13) goto L_0x00ff
            java.lang.Object r15 = r2.get(r12)
            J3.h r15 = (J3.h) r15
            int r15 = r15.f3119b
            int r6 = r0.f14159a
            if (r15 != r6) goto L_0x00f3
            r14 = r12
        L_0x00f3:
            java.lang.Object r6 = r2.get(r12)
            J3.h r6 = (J3.h) r6
            r6.f3119b = r12
            int r12 = r12 + 1
            r6 = 0
            goto L_0x00e4
        L_0x00ff:
            r0.f14159a = r14
            J3.k r6 = r11.f3122e
            r6.setSelected(r5)
            r6.setActivated(r5)
            int r11 = r11.f3119b
            android.widget.LinearLayout$LayoutParams r12 = new android.widget.LinearLayout$LayoutParams
            r13 = -2
            r12.<init>(r13, r10)
            int r14 = r0.f14140B
            if (r14 != r3) goto L_0x0120
            int r14 = r0.f14181y
            if (r14 != 0) goto L_0x0120
            r12.width = r5
            r13 = 1065353216(0x3f800000, float:1.0)
            r12.weight = r13
            goto L_0x0125
        L_0x0120:
            r12.width = r13
            r13 = 0
            r12.weight = r13
        L_0x0125:
            r1.addView(r6, r11, r12)
            int r8 = r8 + 1
            r6 = 0
            goto L_0x005f
        L_0x012d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Tab belongs to a different TabLayout."
            r1.<init>(r2)
            throw r1
        L_0x0135:
            androidx.viewpager.widget.ViewPager r1 = r0.f14152N
            if (r1 == 0) goto L_0x0160
            if (r7 <= 0) goto L_0x0160
            int r1 = r1.getCurrentItem()
            int r4 = r16.getSelectedTabPosition()
            if (r1 == r4) goto L_0x0160
            int r4 = r16.getTabCount()
            if (r1 >= r4) goto L_0x0160
            if (r1 < 0) goto L_0x015c
            int r4 = r16.getTabCount()
            if (r1 < r4) goto L_0x0154
            goto L_0x015c
        L_0x0154:
            java.lang.Object r1 = r2.get(r1)
            r6 = r1
            J3.h r6 = (J3.h) r6
            goto L_0x015d
        L_0x015c:
            r6 = 0
        L_0x015d:
            r0.f(r6, r3)
        L_0x0160:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.e():void");
    }

    public final void f(h hVar, boolean z9) {
        int i6;
        h hVar2 = this.f14161c;
        ArrayList arrayList = this.f14149K;
        if (hVar2 != hVar) {
            if (hVar != null) {
                i6 = hVar.f3119b;
            } else {
                i6 = -1;
            }
            if (z9) {
                if ((hVar2 == null || hVar2.f3119b == -1) && i6 != -1) {
                    h(i6, 0.0f, true, true, true);
                } else {
                    a(i6);
                }
                if (i6 != -1) {
                    setSelectedTabView(i6);
                }
            }
            this.f14161c = hVar;
            if (!(hVar2 == null || hVar2.f3121d == null)) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((c) arrayList.get(size)).getClass();
                }
            }
            if (hVar != null) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((c) arrayList.get(size2)).a(hVar);
                }
            }
        } else if (hVar2 != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((c) arrayList.get(size3)).getClass();
            }
            a(hVar.f3119b);
        }
    }

    public final void g(C0254a aVar, boolean z9) {
        J3.e eVar;
        C0254a aVar2 = this.f14153O;
        if (!(aVar2 == null || (eVar = this.f14154P) == null)) {
            aVar2.f6675a.unregisterObserver(eVar);
        }
        this.f14153O = aVar;
        if (z9 && aVar != null) {
            if (this.f14154P == null) {
                this.f14154P = new J3.e(this, 0);
            }
            aVar.f6675a.registerObserver(this.f14154P);
        }
        e();
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        h hVar = this.f14161c;
        if (hVar != null) {
            return hVar.f3119b;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f14160b.size();
    }

    public int getTabGravity() {
        return this.f14181y;
    }

    public ColorStateList getTabIconTint() {
        return this.f14170m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f14144F;
    }

    public int getTabIndicatorGravity() {
        return this.f14139A;
    }

    public int getTabMaxWidth() {
        return this.f14177t;
    }

    public int getTabMode() {
        return this.f14140B;
    }

    public ColorStateList getTabRippleColor() {
        return this.f14171n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f14172o;
    }

    public ColorStateList getTabTextColors() {
        return this.f14169l;
    }

    public final void h(int i6, float f9, boolean z9, boolean z10, boolean z11) {
        boolean z12;
        float f10 = ((float) i6) + f9;
        int round = Math.round(f10);
        if (round >= 0) {
            g gVar = this.f14162d;
            if (round < gVar.getChildCount()) {
                if (z10) {
                    gVar.f3117c.f14159a = Math.round(f10);
                    ValueAnimator valueAnimator = gVar.f3115a;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        gVar.f3115a.cancel();
                    }
                    gVar.c(gVar.getChildAt(i6), gVar.getChildAt(i6 + 1), f9);
                }
                ValueAnimator valueAnimator2 = this.f14151M;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.f14151M.cancel();
                }
                int c9 = c(i6, f9);
                int scrollX = getScrollX();
                if ((i6 >= getSelectedTabPosition() || c9 < scrollX) && ((i6 <= getSelectedTabPosition() || c9 > scrollX) && i6 != getSelectedTabPosition())) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (ViewCompat.s(this) == 1) {
                    if ((i6 >= getSelectedTabPosition() || c9 > scrollX) && ((i6 <= getSelectedTabPosition() || c9 < scrollX) && i6 != getSelectedTabPosition())) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                }
                if (z12 || this.f14157T == 1 || z11) {
                    if (i6 < 0) {
                        c9 = 0;
                    }
                    scrollTo(c9, 0);
                }
                if (z9) {
                    setSelectedTabView(round);
                }
            }
        }
    }

    public final void i(ViewPager viewPager, boolean z9) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f14152N;
        if (viewPager2 != null) {
            i iVar = this.Q;
            if (!(iVar == null || (arrayList2 = viewPager2.f7919S) == null)) {
                arrayList2.remove(iVar);
            }
            b bVar = this.f14155R;
            if (!(bVar == null || (arrayList = this.f14152N.f7921U) == null)) {
                arrayList.remove(bVar);
            }
        }
        j jVar = this.f14150L;
        ArrayList arrayList3 = this.f14149K;
        if (jVar != null) {
            arrayList3.remove(jVar);
            this.f14150L = null;
        }
        if (viewPager != null) {
            this.f14152N = viewPager;
            if (this.Q == null) {
                this.Q = new i(this);
            }
            i iVar2 = this.Q;
            iVar2.f3125c = 0;
            iVar2.f3124b = 0;
            viewPager.b(iVar2);
            j jVar2 = new j(viewPager, 1);
            this.f14150L = jVar2;
            if (!arrayList3.contains(jVar2)) {
                arrayList3.add(jVar2);
            }
            C0254a adapter = viewPager.getAdapter();
            if (adapter != null) {
                g(adapter, true);
            }
            if (this.f14155R == null) {
                this.f14155R = new b(this);
            }
            b bVar2 = this.f14155R;
            bVar2.f3107a = true;
            if (viewPager.f7921U == null) {
                viewPager.f7921U = new ArrayList();
            }
            viewPager.f7921U.add(bVar2);
            h(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            this.f14152N = null;
            g((C0254a) null, false);
        }
        this.f14156S = z9;
    }

    public final void j(boolean z9) {
        int i6 = 0;
        while (true) {
            g gVar = this.f14162d;
            if (i6 < gVar.getChildCount()) {
                View childAt = gVar.getChildAt(i6);
                childAt.setMinimumWidth(getTabMinWidth());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (this.f14140B == 1 && this.f14181y == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                if (z9) {
                    childAt.requestLayout();
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i0.w(this);
        if (this.f14152N == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                i((ViewPager) parent, true);
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f14156S) {
            setupWithViewPager((ViewPager) null);
            this.f14156S = false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
        r1 = (J3.k) r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r8) {
        /*
            r7 = this;
            r0 = 0
        L_0x0001:
            J3.g r1 = r7.f14162d
            int r2 = r1.getChildCount()
            if (r0 >= r2) goto L_0x0032
            android.view.View r1 = r1.getChildAt(r0)
            boolean r2 = r1 instanceof J3.k
            if (r2 == 0) goto L_0x002f
            J3.k r1 = (J3.k) r1
            android.graphics.drawable.Drawable r2 = r1.f3137i
            if (r2 == 0) goto L_0x002f
            int r3 = r1.getLeft()
            int r4 = r1.getTop()
            int r5 = r1.getRight()
            int r6 = r1.getBottom()
            r2.setBounds(r3, r4, r5, r6)
            android.graphics.drawable.Drawable r1 = r1.f3137i
            r1.draw(r8)
        L_0x002f:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0032:
            super.onDraw(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onDraw(android.graphics.Canvas):void");
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo).d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.b(1, getTabCount(), false, 1));
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if ((getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void onMeasure(int i6, int i9) {
        int round = Math.round(D.e(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i9);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i9 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + round, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i9) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i6);
        if (View.MeasureSpec.getMode(i6) != 0) {
            int i10 = this.f14179v;
            if (i10 <= 0) {
                i10 = (int) (((float) size) - D.e(getContext(), 56));
            }
            this.f14177t = i10;
        }
        super.onMeasure(i6, i9);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i11 = this.f14140B;
            if (i11 != 0) {
                if (i11 == 1) {
                    if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                        return;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i9, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
                } else if (i11 != 2) {
                    return;
                }
            }
            if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i9, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        i0.t(this, f9);
    }

    public void setInlineLabel(boolean z9) {
        if (this.f14141C != z9) {
            this.f14141C = z9;
            int i6 = 0;
            while (true) {
                g gVar = this.f14162d;
                if (i6 < gVar.getChildCount()) {
                    View childAt = gVar.getChildAt(i6);
                    if (childAt instanceof k) {
                        k kVar = (k) childAt;
                        kVar.setOrientation(kVar.f3138k.f14141C ^ true ? 1 : 0);
                        TextView textView = kVar.f3135g;
                        if (textView == null && kVar.f3136h == null) {
                            kVar.g(kVar.f3130b, kVar.f3131c, true);
                        } else {
                            kVar.g(textView, kVar.f3136h, false);
                        }
                    }
                    i6++;
                } else {
                    b();
                    return;
                }
            }
        }
    }

    public void setInlineLabelResource(int i6) {
        setInlineLabel(getResources().getBoolean(i6));
    }

    @Deprecated
    public void setOnTabSelectedListener(J3.d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        d();
        this.f14151M.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = com.bumptech.glide.d.H(drawable).mutate();
        this.f14172o = mutate;
        i0.x(mutate, this.f14173p);
        int i6 = this.f14143E;
        if (i6 == -1) {
            i6 = this.f14172o.getIntrinsicHeight();
        }
        this.f14162d.b(i6);
    }

    public void setSelectedTabIndicatorColor(int i6) {
        this.f14173p = i6;
        i0.x(this.f14172o, i6);
        j(false);
    }

    public void setSelectedTabIndicatorGravity(int i6) {
        if (this.f14139A != i6) {
            this.f14139A = i6;
            ViewCompat.T(this.f14162d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i6) {
        this.f14143E = i6;
        this.f14162d.b(i6);
    }

    public void setTabGravity(int i6) {
        if (this.f14181y != i6) {
            this.f14181y = i6;
            b();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f14170m != colorStateList) {
            this.f14170m = colorStateList;
            ArrayList arrayList = this.f14160b;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                k kVar = ((h) arrayList.get(i6)).f3122e;
                if (kVar != null) {
                    kVar.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i6) {
        setTabIconTint(K.e.d(getContext(), i6));
    }

    public void setTabIndicatorAnimationMode(int i6) {
        this.f14144F = i6;
        if (i6 == 0) {
            this.f14146H = new e(7);
        } else if (i6 == 1) {
            this.f14146H = new J3.a(0);
        } else if (i6 == 2) {
            this.f14146H = new J3.a(1);
        } else {
            throw new IllegalArgumentException(i6 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z9) {
        this.f14142D = z9;
        int i6 = g.f3114d;
        g gVar = this.f14162d;
        gVar.a(gVar.f3117c.getSelectedTabPosition());
        ViewCompat.T(gVar);
    }

    public void setTabMode(int i6) {
        if (i6 != this.f14140B) {
            this.f14140B = i6;
            b();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f14171n != colorStateList) {
            this.f14171n = colorStateList;
            int i6 = 0;
            while (true) {
                g gVar = this.f14162d;
                if (i6 < gVar.getChildCount()) {
                    View childAt = gVar.getChildAt(i6);
                    if (childAt instanceof k) {
                        Context context = getContext();
                        int i9 = k.f3128l;
                        ((k) childAt).e(context);
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public void setTabRippleColorResource(int i6) {
        setTabRippleColor(K.e.d(getContext(), i6));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f14169l != colorStateList) {
            this.f14169l = colorStateList;
            ArrayList arrayList = this.f14160b;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                k kVar = ((h) arrayList.get(i6)).f3122e;
                if (kVar != null) {
                    kVar.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(C0254a aVar) {
        g(aVar, false);
    }

    public void setUnboundedRipple(boolean z9) {
        if (this.f14145G != z9) {
            this.f14145G = z9;
            int i6 = 0;
            while (true) {
                g gVar = this.f14162d;
                if (i6 < gVar.getChildCount()) {
                    View childAt = gVar.getChildAt(i6);
                    if (childAt instanceof k) {
                        Context context = getContext();
                        int i9 = k.f3128l;
                        ((k) childAt).e(context);
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i6) {
        setUnboundedRipple(getResources().getBoolean(i6));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        i(viewPager, false);
    }

    public final boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    public final void addView(View view, int i6) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: generateLayoutParams  reason: collision with other method in class */
    public final FrameLayout.LayoutParams m2generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.f14148J;
        ArrayList arrayList = this.f14149K;
        if (cVar2 != null) {
            arrayList.remove(cVar2);
        }
        this.f14148J = cVar;
        if (cVar != null && !arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public void setSelectedTabIndicator(int i6) {
        if (i6 != 0) {
            setSelectedTabIndicator(C1807a.n(getContext(), i6));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
