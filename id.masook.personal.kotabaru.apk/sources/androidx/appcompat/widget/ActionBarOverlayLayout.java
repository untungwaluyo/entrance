package androidx.appcompat.widget;

import G3.f;
import H0.U;
import H5.a;
import M.c;
import V.C0202l;
import V.C0203m;
import V.b0;
import V.c0;
import V.d0;
import V.e0;
import V.f0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import i.C1073J;
import id.masook.personal.kotabaru.R;
import o.k;
import o.v;
import p.C1514a0;
import p.C1516b0;
import p.C1517c;
import p.C1519d;
import p.C1521e;
import p.C1533k;
import p.Y0;
import p.d1;
import w.C1807a;

public class ActionBarOverlayLayout extends ViewGroup implements C1514a0, C0202l, C0203m {

    /* renamed from: C  reason: collision with root package name */
    public static final int[] f6901C = {R.attr.actionBarSize, 16842841};

    /* renamed from: D  reason: collision with root package name */
    public static final WindowInsetsCompat f6902D;

    /* renamed from: E  reason: collision with root package name */
    public static final Rect f6903E = new Rect();

    /* renamed from: A  reason: collision with root package name */
    public final U f6904A;

    /* renamed from: B  reason: collision with root package name */
    public final a f6905B;

    /* renamed from: a  reason: collision with root package name */
    public int f6906a;

    /* renamed from: b  reason: collision with root package name */
    public int f6907b = 0;

    /* renamed from: c  reason: collision with root package name */
    public ContentFrameLayout f6908c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarContainer f6909d;

    /* renamed from: e  reason: collision with root package name */
    public C1516b0 f6910e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f6911f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6912g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6913h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6914i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public int f6915k;

    /* renamed from: l  reason: collision with root package name */
    public int f6916l;

    /* renamed from: m  reason: collision with root package name */
    public final Rect f6917m = new Rect();

    /* renamed from: n  reason: collision with root package name */
    public final Rect f6918n = new Rect();

    /* renamed from: o  reason: collision with root package name */
    public final Rect f6919o = new Rect();

    /* renamed from: p  reason: collision with root package name */
    public final Rect f6920p = new Rect();

    /* renamed from: q  reason: collision with root package name */
    public WindowInsetsCompat f6921q;

    /* renamed from: r  reason: collision with root package name */
    public WindowInsetsCompat f6922r;

    /* renamed from: s  reason: collision with root package name */
    public WindowInsetsCompat f6923s;

    /* renamed from: t  reason: collision with root package name */
    public WindowInsetsCompat f6924t;

    /* renamed from: u  reason: collision with root package name */
    public C1519d f6925u;

    /* renamed from: v  reason: collision with root package name */
    public OverScroller f6926v;

    /* renamed from: w  reason: collision with root package name */
    public ViewPropertyAnimator f6927w;
    public final f x;

    /* renamed from: y  reason: collision with root package name */
    public final C1517c f6928y;

    /* renamed from: z  reason: collision with root package name */
    public final C1517c f6929z;

    static {
        f0 f0Var;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f0Var = new e0();
        } else if (i6 >= 30) {
            f0Var = new d0();
        } else if (i6 >= 29) {
            f0Var = new c0();
        } else {
            f0Var = new b0();
        }
        f0Var.g(c.b(0, 1, 0, 1));
        f6902D = f0Var.b();
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, H0.U] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f7255b;
        this.f6921q = windowInsetsCompat;
        this.f6922r = windowInsetsCompat;
        this.f6923s = windowInsetsCompat;
        this.f6924t = windowInsetsCompat;
        this.x = new f((Object) this, 11);
        this.f6928y = new C1517c(this, 0);
        this.f6929z = new C1517c(this, 1);
        i(context);
        this.f6904A = new Object();
        a aVar = new a(context, 1);
        aVar.setWillNotDraw(true);
        this.f6905B = aVar;
        addView(aVar);
    }

    public static boolean g(View view, Rect rect, boolean z9) {
        boolean z10;
        int i6;
        C1521e eVar = (C1521e) view.getLayoutParams();
        int i9 = eVar.leftMargin;
        int i10 = rect.left;
        if (i9 != i10) {
            eVar.leftMargin = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        int i11 = eVar.topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            eVar.topMargin = i12;
            z10 = true;
        }
        int i13 = eVar.rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            eVar.rightMargin = i14;
            z10 = true;
        }
        if (!z9 || eVar.bottomMargin == (i6 = rect.bottom)) {
            return z10;
        }
        eVar.bottomMargin = i6;
        return true;
    }

    public final void a(View view, View view2, int i6, int i9) {
        if (i9 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    public final void b(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    public final void c(View view, int i6, int i9, int[] iArr, int i10) {
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1521e;
    }

    public final void d(View view, int i6, int i9, int i10, int i11, int i12, int[] iArr) {
        e(view, i6, i9, i10, i11, i12);
    }

    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        if (this.f6911f != null) {
            if (this.f6909d.getVisibility() == 0) {
                i6 = (int) (this.f6909d.getTranslationY() + ((float) this.f6909d.getBottom()) + 0.5f);
            } else {
                i6 = 0;
            }
            this.f6911f.setBounds(0, i6, getWidth(), this.f6911f.getIntrinsicHeight() + i6);
            this.f6911f.draw(canvas);
        }
    }

    public final void e(View view, int i6, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            onNestedScroll(view, i6, i9, i10, i11);
        }
    }

    public final boolean f(View view, View view2, int i6, int i9) {
        if (i9 != 0 || !onStartNestedScroll(view, view2, i6)) {
            return false;
        }
        return true;
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f6909d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        U u9 = this.f6904A;
        return u9.f1586b | u9.f1585a;
    }

    public CharSequence getTitle() {
        k();
        return ((d1) this.f6910e).f21772a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f6928y);
        removeCallbacks(this.f6929z);
        ViewPropertyAnimator viewPropertyAnimator = this.f6927w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f6901C);
        boolean z9 = false;
        this.f6906a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f6911f = drawable;
        if (drawable == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        obtainStyledAttributes.recycle();
        this.f6926v = new OverScroller(context);
    }

    public final void j(int i6) {
        k();
        if (i6 == 2) {
            this.f6910e.getClass();
        } else if (i6 == 5) {
            this.f6910e.getClass();
        } else if (i6 == 109) {
            setOverlayMode(true);
        }
    }

    public final void k() {
        C1516b0 b0Var;
        if (this.f6908c == null) {
            this.f6908c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f6909d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof C1516b0) {
                b0Var = (C1516b0) findViewById;
            } else if (findViewById instanceof Toolbar) {
                b0Var = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f6910e = b0Var;
        }
    }

    public final void l(k kVar, v vVar) {
        k();
        d1 d1Var = (d1) this.f6910e;
        C1533k kVar2 = d1Var.f21783m;
        Toolbar toolbar = d1Var.f21772a;
        if (kVar2 == null) {
            C1533k kVar3 = new C1533k(toolbar.getContext());
            d1Var.f21783m = kVar3;
            kVar3.f21831i = R.id.action_menu_presenter;
        }
        C1533k kVar4 = d1Var.f21783m;
        kVar4.f21827e = vVar;
        if (kVar != null || toolbar.f7124a != null) {
            toolbar.f();
            k kVar5 = toolbar.f7124a.f6931p;
            if (kVar5 != kVar) {
                if (kVar5 != null) {
                    kVar5.r(toolbar.f7116L);
                    kVar5.r(toolbar.f7117M);
                }
                if (toolbar.f7117M == null) {
                    toolbar.f7117M = new Y0(toolbar);
                }
                kVar4.f21839r = true;
                if (kVar != null) {
                    kVar.b(kVar4, toolbar.j);
                    kVar.b(toolbar.f7117M, toolbar.j);
                } else {
                    kVar4.i(toolbar.j, (k) null);
                    toolbar.f7117M.i(toolbar.j, (k) null);
                    kVar4.e(true);
                    toolbar.f7117M.e(true);
                }
                toolbar.f7124a.setPopupTheme(toolbar.f7133k);
                toolbar.f7124a.setPresenter(kVar4);
                toolbar.f7116L = kVar4;
                toolbar.w();
            }
        }
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        WindowInsetsCompat s3 = WindowInsetsCompat.s(windowInsets, this);
        boolean g5 = g(this.f6909d, new Rect(s3.i(), s3.k(), s3.j(), s3.h()), false);
        Rect rect = this.f6917m;
        ViewCompat.c(this, s3, rect);
        WindowInsetsCompat m4 = s3.m(rect.left, rect.top, rect.right, rect.bottom);
        this.f6921q = m4;
        boolean z9 = true;
        if (!this.f6922r.equals(m4)) {
            this.f6922r = this.f6921q;
            g5 = true;
        }
        Rect rect2 = this.f6918n;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z9 = g5;
        }
        if (z9) {
            requestLayout();
        }
        return s3.a().c().b().q();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        ViewCompat.Z(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C1521e eVar = (C1521e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = eVar.leftMargin + paddingLeft;
                int i14 = eVar.topMargin + paddingTop;
                childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0102  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r12, int r13) {
        /*
            r11 = this;
            r11.k()
            androidx.appcompat.widget.ActionBarContainer r1 = r11.f6909d
            r3 = 0
            r5 = 0
            r0 = r11
            r2 = r12
            r4 = r13
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            androidx.appcompat.widget.ActionBarContainer r0 = r11.f6909d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            p.e r0 = (p.C1521e) r0
            androidx.appcompat.widget.ActionBarContainer r1 = r11.f6909d
            int r1 = r1.getMeasuredWidth()
            int r2 = r0.leftMargin
            int r1 = r1 + r2
            int r2 = r0.rightMargin
            int r1 = r1 + r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            androidx.appcompat.widget.ActionBarContainer r3 = r11.f6909d
            int r3 = r3.getMeasuredHeight()
            int r4 = r0.topMargin
            int r3 = r3 + r4
            int r0 = r0.bottomMargin
            int r3 = r3 + r0
            int r0 = java.lang.Math.max(r2, r3)
            androidx.appcompat.widget.ActionBarContainer r3 = r11.f6909d
            int r3 = r3.getMeasuredState()
            int r3 = android.view.View.combineMeasuredStates(r2, r3)
            int r4 = androidx.core.view.ViewCompat.C(r11)
            r4 = r4 & 256(0x100, float:3.59E-43)
            r5 = 1
            if (r4 == 0) goto L_0x004b
            r4 = 1
            goto L_0x004c
        L_0x004b:
            r4 = 0
        L_0x004c:
            if (r4 == 0) goto L_0x0060
            int r6 = r11.f6906a
            boolean r7 = r11.f6913h
            if (r7 == 0) goto L_0x0072
            androidx.appcompat.widget.ActionBarContainer r7 = r11.f6909d
            android.view.View r7 = r7.getTabContainer()
            if (r7 == 0) goto L_0x0072
            int r7 = r11.f6906a
            int r6 = r6 + r7
            goto L_0x0072
        L_0x0060:
            androidx.appcompat.widget.ActionBarContainer r6 = r11.f6909d
            int r6 = r6.getVisibility()
            r7 = 8
            if (r6 == r7) goto L_0x0071
            androidx.appcompat.widget.ActionBarContainer r6 = r11.f6909d
            int r6 = r6.getMeasuredHeight()
            goto L_0x0072
        L_0x0071:
            r6 = 0
        L_0x0072:
            android.graphics.Rect r7 = r11.f6917m
            android.graphics.Rect r8 = r11.f6919o
            r8.set(r7)
            androidx.core.view.WindowInsetsCompat r7 = r11.f6921q
            r11.f6923s = r7
            boolean r7 = r11.f6912g
            if (r7 != 0) goto L_0x00a6
            if (r4 != 0) goto L_0x00a6
            H5.a r4 = r11.f6905B
            androidx.core.view.WindowInsetsCompat r7 = f6902D
            android.graphics.Rect r9 = r11.f6920p
            androidx.core.view.ViewCompat.c(r4, r7, r9)
            android.graphics.Rect r4 = f6903E
            boolean r4 = r9.equals(r4)
            if (r4 != 0) goto L_0x00a6
            int r4 = r8.top
            int r4 = r4 + r6
            r8.top = r4
            int r4 = r8.bottom
            r8.bottom = r4
            androidx.core.view.WindowInsetsCompat r4 = r11.f6923s
            androidx.core.view.WindowInsetsCompat r2 = r4.m(r2, r6, r2, r2)
            r11.f6923s = r2
            goto L_0x00f3
        L_0x00a6:
            androidx.core.view.WindowInsetsCompat r2 = r11.f6923s
            int r2 = r2.i()
            androidx.core.view.WindowInsetsCompat r4 = r11.f6923s
            int r4 = r4.k()
            int r4 = r4 + r6
            androidx.core.view.WindowInsetsCompat r6 = r11.f6923s
            int r6 = r6.j()
            androidx.core.view.WindowInsetsCompat r7 = r11.f6923s
            int r7 = r7.h()
            M.c r2 = M.c.b(r2, r4, r6, r7)
            androidx.core.view.WindowInsetsCompat r4 = r11.f6923s
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 34
            if (r6 < r7) goto L_0x00d1
            V.e0 r6 = new V.e0
            r6.<init>(r4)
            goto L_0x00ea
        L_0x00d1:
            r7 = 30
            if (r6 < r7) goto L_0x00db
            V.d0 r6 = new V.d0
            r6.<init>(r4)
            goto L_0x00ea
        L_0x00db:
            r7 = 29
            if (r6 < r7) goto L_0x00e5
            V.c0 r6 = new V.c0
            r6.<init>(r4)
            goto L_0x00ea
        L_0x00e5:
            V.b0 r6 = new V.b0
            r6.<init>(r4)
        L_0x00ea:
            r6.g(r2)
            androidx.core.view.WindowInsetsCompat r2 = r6.b()
            r11.f6923s = r2
        L_0x00f3:
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.f6908c
            g(r2, r8, r5)
            androidx.core.view.WindowInsetsCompat r2 = r11.f6924t
            androidx.core.view.WindowInsetsCompat r4 = r11.f6923s
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x010b
            androidx.core.view.WindowInsetsCompat r2 = r11.f6923s
            r11.f6924t = r2
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.f6908c
            androidx.core.view.ViewCompat.d(r4, r2)
        L_0x010b:
            androidx.appcompat.widget.ContentFrameLayout r6 = r11.f6908c
            r8 = 0
            r10 = 0
            r5 = r11
            r7 = r12
            r9 = r13
            r5.measureChildWithMargins(r6, r7, r8, r9, r10)
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.f6908c
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            p.e r2 = (p.C1521e) r2
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.f6908c
            int r4 = r4.getMeasuredWidth()
            int r5 = r2.leftMargin
            int r4 = r4 + r5
            int r5 = r2.rightMargin
            int r4 = r4 + r5
            int r1 = java.lang.Math.max(r1, r4)
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.f6908c
            int r4 = r4.getMeasuredHeight()
            int r5 = r2.topMargin
            int r4 = r4 + r5
            int r2 = r2.bottomMargin
            int r4 = r4 + r2
            int r0 = java.lang.Math.max(r0, r4)
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.f6908c
            int r2 = r2.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r3, r2)
            int r3 = r11.getPaddingLeft()
            int r4 = r11.getPaddingRight()
            int r4 = r4 + r3
            int r4 = r4 + r1
            int r1 = r11.getPaddingTop()
            int r3 = r11.getPaddingBottom()
            int r3 = r3 + r1
            int r3 = r3 + r0
            int r0 = r11.getSuggestedMinimumHeight()
            int r0 = java.lang.Math.max(r3, r0)
            int r1 = r11.getSuggestedMinimumWidth()
            int r1 = java.lang.Math.max(r4, r1)
            int r12 = android.view.View.resolveSizeAndState(r1, r12, r2)
            int r1 = r2 << 16
            int r13 = android.view.View.resolveSizeAndState(r0, r13, r1)
            r11.setMeasuredDimension(r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f9, float f10, boolean z9) {
        if (!this.f6914i || !z9) {
            return false;
        }
        this.f6926v.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f6926v.getFinalY() > this.f6909d.getHeight()) {
            h();
            this.f6929z.run();
        } else {
            h();
            this.f6928y.run();
        }
        this.j = true;
        return true;
    }

    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return false;
    }

    public final void onNestedPreScroll(View view, int i6, int i9, int[] iArr) {
    }

    public final void onNestedScroll(View view, int i6, int i9, int i10, int i11) {
        int i12 = this.f6915k + i9;
        this.f6915k = i12;
        setActionBarHideOffset(i12);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
        r1 = (i.C1073J) r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onNestedScrollAccepted(android.view.View r1, android.view.View r2, int r3) {
        /*
            r0 = this;
            H0.U r1 = r0.f6904A
            r1.f1585a = r3
            int r1 = r0.getActionBarHideOffset()
            r0.f6915k = r1
            r0.h()
            p.d r1 = r0.f6925u
            if (r1 == 0) goto L_0x001d
            i.J r1 = (i.C1073J) r1
            n.j r2 = r1.f17269t
            if (r2 == 0) goto L_0x001d
            r2.a()
            r2 = 0
            r1.f17269t = r2
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onNestedScrollAccepted(android.view.View, android.view.View, int):void");
    }

    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) == 0 || this.f6909d.getVisibility() != 0) {
            return false;
        }
        return this.f6914i;
    }

    public final void onStopNestedScroll(View view) {
        if (this.f6914i && !this.j) {
            if (this.f6915k <= this.f6909d.getHeight()) {
                h();
                postDelayed(this.f6928y, 600);
                return;
            }
            h();
            postDelayed(this.f6929z, 600);
        }
    }

    public final void onWindowSystemUiVisibilityChanged(int i6) {
        boolean z9;
        boolean z10;
        super.onWindowSystemUiVisibilityChanged(i6);
        k();
        int i9 = this.f6916l ^ i6;
        this.f6916l = i6;
        if ((i6 & 4) == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if ((i6 & 256) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        C1519d dVar = this.f6925u;
        if (dVar != null) {
            C1073J j5 = (C1073J) dVar;
            j5.f17265p = !z10;
            if (z9 || !z10) {
                if (j5.f17266q) {
                    j5.f17266q = false;
                    j5.M(true);
                }
            } else if (!j5.f17266q) {
                j5.f17266q = true;
                j5.M(true);
            }
        }
        if ((i9 & 256) != 0 && this.f6925u != null) {
            ViewCompat.Z(this);
        }
    }

    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f6907b = i6;
        C1519d dVar = this.f6925u;
        if (dVar != null) {
            ((C1073J) dVar).f17264o = i6;
        }
    }

    public void setActionBarHideOffset(int i6) {
        h();
        this.f6909d.setTranslationY((float) (-Math.max(0, Math.min(i6, this.f6909d.getHeight()))));
    }

    public void setActionBarVisibilityCallback(C1519d dVar) {
        this.f6925u = dVar;
        if (getWindowToken() != null) {
            ((C1073J) this.f6925u).f17264o = this.f6907b;
            int i6 = this.f6916l;
            if (i6 != 0) {
                onWindowSystemUiVisibilityChanged(i6);
                ViewCompat.Z(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z9) {
        this.f6913h = z9;
    }

    public void setHideOnContentScrollEnabled(boolean z9) {
        if (z9 != this.f6914i) {
            this.f6914i = z9;
            if (!z9) {
                h();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i6) {
        k();
        d1 d1Var = (d1) this.f6910e;
        d1Var.f21775d = i6 != 0 ? C1807a.n(d1Var.f21772a.getContext(), i6) : null;
        d1Var.c();
    }

    public void setLogo(int i6) {
        Drawable drawable;
        k();
        d1 d1Var = (d1) this.f6910e;
        if (i6 != 0) {
            drawable = C1807a.n(d1Var.f21772a.getContext(), i6);
        } else {
            drawable = null;
        }
        d1Var.f21776e = drawable;
        d1Var.c();
    }

    public void setOverlayMode(boolean z9) {
        this.f6912g = z9;
    }

    public void setShowingForActionMode(boolean z9) {
    }

    public void setUiOptions(int i6) {
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((d1) this.f6910e).f21781k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        d1 d1Var = (d1) this.f6910e;
        if (!d1Var.f21778g) {
            d1Var.f21779h = charSequence;
            if ((d1Var.f21773b & 8) != 0) {
                Toolbar toolbar = d1Var.f21772a;
                toolbar.setTitle(charSequence);
                if (d1Var.f21778g) {
                    ViewCompat.e0(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        d1 d1Var = (d1) this.f6910e;
        d1Var.f21775d = drawable;
        d1Var.c();
    }
}
