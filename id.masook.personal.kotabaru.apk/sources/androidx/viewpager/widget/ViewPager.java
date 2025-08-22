package androidx.viewpager.widget;

import E2.e;
import G.h;
import H0.N;
import I6.B;
import J3.b;
import V2.n;
import a1.C0254a;
import a1.C0255b;
import a1.C0256c;
import a1.C0257d;
import a1.C0258e;
import a1.f;
import a1.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import b0.C0330b;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Collections;
import s0.C1709q;

public class ViewPager extends ViewGroup {

    /* renamed from: p0  reason: collision with root package name */
    public static final int[] f7899p0 = {16842931};

    /* renamed from: q0  reason: collision with root package name */
    public static final h f7900q0 = new h(10);

    /* renamed from: r0  reason: collision with root package name */
    public static final Interpolator f7901r0 = new N(2);

    /* renamed from: A  reason: collision with root package name */
    public final int f7902A;

    /* renamed from: B  reason: collision with root package name */
    public float f7903B;

    /* renamed from: C  reason: collision with root package name */
    public float f7904C;

    /* renamed from: D  reason: collision with root package name */
    public float f7905D;

    /* renamed from: E  reason: collision with root package name */
    public float f7906E;

    /* renamed from: F  reason: collision with root package name */
    public int f7907F = -1;

    /* renamed from: G  reason: collision with root package name */
    public VelocityTracker f7908G;

    /* renamed from: H  reason: collision with root package name */
    public final int f7909H;

    /* renamed from: I  reason: collision with root package name */
    public final int f7910I;

    /* renamed from: J  reason: collision with root package name */
    public final int f7911J;

    /* renamed from: K  reason: collision with root package name */
    public final int f7912K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f7913L;

    /* renamed from: M  reason: collision with root package name */
    public long f7914M;

    /* renamed from: N  reason: collision with root package name */
    public final EdgeEffect f7915N;

    /* renamed from: O  reason: collision with root package name */
    public final EdgeEffect f7916O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f7917P = true;
    public boolean Q;

    /* renamed from: R  reason: collision with root package name */
    public int f7918R;

    /* renamed from: S  reason: collision with root package name */
    public ArrayList f7919S;

    /* renamed from: T  reason: collision with root package name */
    public f f7920T;

    /* renamed from: U  reason: collision with root package name */
    public ArrayList f7921U;

    /* renamed from: V  reason: collision with root package name */
    public final e f7922V = new e((Object) this, 10);

    /* renamed from: W  reason: collision with root package name */
    public int f7923W = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f7924a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f7925b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final C0256c f7926c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f7927d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public C0254a f7928e;

    /* renamed from: f  reason: collision with root package name */
    public int f7929f;

    /* renamed from: g  reason: collision with root package name */
    public int f7930g = -1;

    /* renamed from: h  reason: collision with root package name */
    public Parcelable f7931h;

    /* renamed from: i  reason: collision with root package name */
    public Scroller f7932i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public J3.e f7933k;

    /* renamed from: l  reason: collision with root package name */
    public int f7934l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f7935m;

    /* renamed from: n  reason: collision with root package name */
    public int f7936n;

    /* renamed from: o  reason: collision with root package name */
    public int f7937o;

    /* renamed from: p  reason: collision with root package name */
    public float f7938p = -3.4028235E38f;

    /* renamed from: q  reason: collision with root package name */
    public float f7939q = Float.MAX_VALUE;

    /* renamed from: r  reason: collision with root package name */
    public int f7940r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f7941s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f7942t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f7943u;

    /* renamed from: v  reason: collision with root package name */
    public int f7944v = 1;

    /* renamed from: w  reason: collision with root package name */
    public boolean f7945w;
    public boolean x;

    /* renamed from: y  reason: collision with root package name */
    public final int f7946y;

    /* renamed from: z  reason: collision with root package name */
    public int f7947z;

    /* JADX WARNING: type inference failed for: r4v2, types: [a1.c, java.lang.Object] */
    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.f7932i = new Scroller(context2, f7901r0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f9 = context2.getResources().getDisplayMetrics().density;
        this.f7902A = viewConfiguration.getScaledPagingTouchSlop();
        this.f7909H = (int) (400.0f * f9);
        this.f7910I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7915N = new EdgeEffect(context2);
        this.f7916O = new EdgeEffect(context2);
        this.f7911J = (int) (25.0f * f9);
        this.f7912K = (int) (2.0f * f9);
        this.f7946y = (int) (f9 * 16.0f);
        ViewCompat.b0(this, new C0258e(this, 0));
        if (ViewCompat.q(this) == 0) {
            ViewCompat.j0(this, 1);
        }
        ViewCompat.m0(this, new n(this));
    }

    public static boolean d(int i6, int i9, int i10, View view, boolean z9) {
        int i11;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i12 = i9 + scrollX;
                if (i12 >= childAt.getLeft() && i12 < childAt.getRight() && (i11 = i10 + scrollY) >= childAt.getTop() && i11 < childAt.getBottom() && d(i6, i12 - childAt.getLeft(), i11 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        if (!z9 || !view.canScrollHorizontally(-i6)) {
            return false;
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z9) {
        if (this.f7942t != z9) {
            this.f7942t = z9;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: s0.q} */
    /* JADX WARNING: type inference failed for: r0v0, types: [a1.c, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final a1.C0256c a(int r12, int r13) {
        /*
            r11 = this;
            a1.c r0 = new a1.c
            r0.<init>()
            r0.f6677b = r12
            a1.a r1 = r11.f7928e
            I6.B r1 = (I6.B) r1
            s0.a r2 = r1.f2700d
            s0.E r3 = r1.f2698b
            if (r2 != 0) goto L_0x001b
            r3.getClass()
            s0.a r2 = new s0.a
            r2.<init>(r3)
            r1.f2700d = r2
        L_0x001b:
            long r4 = (long) r12
            int r2 = r11.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "android:switcher:"
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r2 = ":"
            r6.append(r2)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            s0.q r3 = r3.C(r6)
            r6 = 1
            if (r3 == 0) goto L_0x004c
            s0.a r12 = r1.f2700d
            r12.getClass()
            s0.L r2 = new s0.L
            r4 = 7
            r2.<init>(r4, r3)
            r12.b(r2)
            goto L_0x0079
        L_0x004c:
            java.util.ArrayList r3 = r1.f2703g
            java.lang.Object r12 = r3.get(r12)
            java.lang.String r3 = "get(...)"
            kotlin.jvm.internal.k.e(r12, r3)
            r3 = r12
            s0.q r3 = (s0.C1709q) r3
            s0.a r12 = r1.f2700d
            int r8 = r11.getId()
            int r9 = r11.getId()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r7)
            r10.append(r9)
            r10.append(r2)
            r10.append(r4)
            java.lang.String r2 = r10.toString()
            r12.e(r8, r3, r2, r6)
        L_0x0079:
            s0.q r12 = r1.f2701e
            if (r3 == r12) goto L_0x0090
            r12 = 0
            r3.W(r12)
            int r2 = r1.f2699c
            if (r2 != r6) goto L_0x008d
            s0.a r12 = r1.f2700d
            androidx.lifecycle.o r1 = androidx.lifecycle.C0316o.f7629d
            r12.g(r3, r1)
            goto L_0x0090
        L_0x008d:
            r3.X(r12)
        L_0x0090:
            r0.f6676a = r3
            a1.a r12 = r11.f7928e
            r12.getClass()
            r12 = 1065353216(0x3f800000, float:1.0)
            r0.f6679d = r12
            java.util.ArrayList r12 = r11.f7925b
            if (r13 < 0) goto L_0x00aa
            int r1 = r12.size()
            if (r13 < r1) goto L_0x00a6
            goto L_0x00aa
        L_0x00a6:
            r12.add(r13, r0)
            goto L_0x00ad
        L_0x00aa:
            r12.add(r0)
        L_0x00ad:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.a(int, int):a1.c");
    }

    public final void addFocusables(ArrayList arrayList, int i6, int i9) {
        C0256c l5;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() == 0 && (l5 = l(childAt)) != null && l5.f6677b == this.f7929f) {
                    childAt.addFocusables(arrayList, i6, i9);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i9 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    public final void addTouchables(ArrayList arrayList) {
        C0256c l5;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (l5 = l(childAt)) != null && l5.f6677b == this.f7929f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        boolean z9;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        C0257d dVar = (C0257d) layoutParams;
        boolean z10 = dVar.f6681a;
        if (view.getClass().getAnnotation(C0255b.class) != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        boolean z11 = z10 | z9;
        dVar.f6681a = z11;
        if (!this.f7941s) {
            super.addView(view, i6, layoutParams);
        } else if (!z11) {
            dVar.f6684d = true;
            addViewInLayout(view, i6, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public final void b(f fVar) {
        if (this.f7919S == null) {
            this.f7919S = new ArrayList();
        }
        this.f7919S.add(fVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(int r8) {
        /*
            r7 = this;
            android.view.View r0 = r7.findFocus()
            r1 = 0
            if (r0 != r7) goto L_0x0009
        L_0x0007:
            r0 = r1
            goto L_0x002b
        L_0x0009:
            if (r0 == 0) goto L_0x002b
            android.view.ViewParent r2 = r0.getParent()
        L_0x000f:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x001b
            if (r2 != r7) goto L_0x0016
            goto L_0x002b
        L_0x0016:
            android.view.ViewParent r2 = r2.getParent()
            goto L_0x000f
        L_0x001b:
            android.view.ViewParent r0 = r0.getParent()
        L_0x001f:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0007
            r0.getClass()
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x001f
        L_0x002b:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r7, r0, r8)
            r2 = 1
            r3 = 0
            r4 = 66
            r5 = 17
            if (r1 == 0) goto L_0x007e
            if (r1 == r0) goto L_0x007e
            android.graphics.Rect r6 = r7.f7927d
            if (r8 != r5) goto L_0x0062
            android.graphics.Rect r4 = r7.k(r1, r6)
            int r4 = r4.left
            android.graphics.Rect r5 = r7.k(r0, r6)
            int r5 = r5.left
            if (r0 == 0) goto L_0x005c
            if (r4 < r5) goto L_0x005c
            int r0 = r7.f7929f
            if (r0 <= 0) goto L_0x0098
            int r0 = r0 - r2
            r7.f7943u = r3
            r7.y(r0, r3, r2, r3)
            goto L_0x0099
        L_0x005c:
            boolean r0 = r1.requestFocus()
        L_0x0060:
            r3 = r0
            goto L_0x009a
        L_0x0062:
            if (r8 != r4) goto L_0x009a
            android.graphics.Rect r2 = r7.k(r1, r6)
            int r2 = r2.left
            android.graphics.Rect r3 = r7.k(r0, r6)
            int r3 = r3.left
            if (r0 == 0) goto L_0x0079
            if (r2 > r3) goto L_0x0079
            boolean r0 = r7.q()
            goto L_0x0060
        L_0x0079:
            boolean r0 = r1.requestFocus()
            goto L_0x0060
        L_0x007e:
            if (r8 == r5) goto L_0x008d
            if (r8 != r2) goto L_0x0083
            goto L_0x008d
        L_0x0083:
            if (r8 == r4) goto L_0x0088
            r0 = 2
            if (r8 != r0) goto L_0x009a
        L_0x0088:
            boolean r3 = r7.q()
            goto L_0x009a
        L_0x008d:
            int r0 = r7.f7929f
            if (r0 <= 0) goto L_0x0098
            int r0 = r0 - r2
            r7.f7943u = r3
            r7.y(r0, r3, r2, r3)
            goto L_0x0099
        L_0x0098:
            r2 = 0
        L_0x0099:
            r3 = r2
        L_0x009a:
            if (r3 == 0) goto L_0x00a3
            int r8 = android.view.SoundEffectConstants.getContantForFocusDirection(r8)
            r7.playSoundEffect(r8)
        L_0x00a3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.c(int):boolean");
    }

    public final boolean canScrollHorizontally(int i6) {
        if (this.f7928e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i6 < 0) {
            if (scrollX > ((int) (((float) clientWidth) * this.f7938p))) {
                return true;
            }
            return false;
        } else if (i6 <= 0 || scrollX >= ((int) (((float) clientWidth) * this.f7939q))) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof C0257d) || !super.checkLayoutParams(layoutParams)) {
            return false;
        }
        return true;
    }

    public final void computeScroll() {
        this.j = true;
        if (this.f7932i.isFinished() || !this.f7932i.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f7932i.getCurrX();
        int currY = this.f7932i.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!r(currX)) {
                this.f7932i.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.T(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0065 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L_0x0066
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L_0x0061
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L_0x0048
            r3 = 22
            if (r0 == r3) goto L_0x0036
            r3 = 61
            if (r0 == r3) goto L_0x0020
            goto L_0x0061
        L_0x0020:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L_0x002b
            boolean r6 = r5.c(r4)
            goto L_0x0062
        L_0x002b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L_0x0061
            boolean r6 = r5.c(r1)
            goto L_0x0062
        L_0x0036:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L_0x0041
            boolean r6 = r5.q()
            goto L_0x0062
        L_0x0041:
            r6 = 66
            boolean r6 = r5.c(r6)
            goto L_0x0062
        L_0x0048:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L_0x005a
            int r6 = r5.f7929f
            if (r6 <= 0) goto L_0x0061
            int r6 = r6 - r1
            r5.f7943u = r2
            r5.y(r6, r2, r1, r2)
            r6 = 1
            goto L_0x0062
        L_0x005a:
            r6 = 17
            boolean r6 = r5.c(r6)
            goto L_0x0062
        L_0x0061:
            r6 = 0
        L_0x0062:
            if (r6 == 0) goto L_0x0065
            goto L_0x0066
        L_0x0065:
            r1 = 0
        L_0x0066:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0256c l5;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (l5 = l(childAt)) != null && l5.f6677b == this.f7929f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public final void draw(Canvas canvas) {
        C0254a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z9 = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f7928e) != null && ((B) aVar).f2703g.size() > 1)) {
            if (!this.f7915N.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((float) (getPaddingTop() + (-height)), this.f7938p * ((float) width));
                this.f7915N.setSize(height, width);
                z9 = this.f7915N.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f7916O.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate((float) (-getPaddingTop()), (-(this.f7939q + 1.0f)) * ((float) width2));
                this.f7916O.setSize(height2, width2);
                z9 |= this.f7916O.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f7915N.finish();
            this.f7916O.finish();
        }
        if (z9) {
            ViewCompat.T(this);
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7935m;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public final void e(boolean z9) {
        boolean z10;
        if (this.f7923W == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            setScrollingCacheEnabled(false);
            if (!this.f7932i.isFinished()) {
                this.f7932i.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f7932i.getCurrX();
                int currY = this.f7932i.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        r(currX);
                    }
                }
            }
        }
        this.f7943u = false;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f7925b;
            if (i6 >= arrayList.size()) {
                break;
            }
            C0256c cVar = (C0256c) arrayList.get(i6);
            if (cVar.f6678c) {
                cVar.f6678c = false;
                z10 = true;
            }
            i6++;
        }
        if (z10) {
            e eVar = this.f7922V;
            if (z9) {
                ViewCompat.U(this, eVar);
            } else {
                eVar.run();
            }
        }
    }

    public final void f() {
        boolean z9;
        int size = ((B) this.f7928e).f2703g.size();
        this.f7924a = size;
        ArrayList arrayList = this.f7925b;
        if (arrayList.size() >= (this.f7944v * 2) + 1 || arrayList.size() >= size) {
            z9 = false;
        } else {
            z9 = true;
        }
        int i6 = this.f7929f;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            C0254a aVar = this.f7928e;
            C1709q qVar = ((C0256c) arrayList.get(i9)).f6676a;
            aVar.getClass();
        }
        Collections.sort(arrayList, f7900q0);
        if (z9) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                C0257d dVar = (C0257d) getChildAt(i10).getLayoutParams();
                if (!dVar.f6681a) {
                    dVar.f6683c = 0.0f;
                }
            }
            y(i6, 0, false, true);
            requestLayout();
        }
    }

    public final int g(int i6, float f9, int i9, int i10) {
        float f10;
        if (Math.abs(i10) <= this.f7911J || Math.abs(i9) <= this.f7909H) {
            if (i6 >= this.f7929f) {
                f10 = 0.4f;
            } else {
                f10 = 0.6f;
            }
            i6 += (int) (f9 + f10);
        } else if (i9 <= 0) {
            i6++;
        }
        ArrayList arrayList = this.f7925b;
        if (arrayList.size() > 0) {
            return Math.max(((C0256c) arrayList.get(0)).f6677b, Math.min(i6, ((C0256c) arrayList.get(arrayList.size() - 1)).f6677b));
        }
        return i6;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, a1.d] */
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ? layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.f6683c = 0.0f;
        return layoutParams;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public C0254a getAdapter() {
        return this.f7928e;
    }

    public final int getChildDrawingOrder(int i6, int i9) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f7929f;
    }

    public int getOffscreenPageLimit() {
        return this.f7944v;
    }

    public int getPageMargin() {
        return this.f7934l;
    }

    public final void h(int i6) {
        f fVar = this.f7920T;
        if (fVar != null) {
            fVar.b(i6);
        }
        ArrayList arrayList = this.f7919S;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                f fVar2 = (f) this.f7919S.get(i9);
                if (fVar2 != null) {
                    fVar2.b(i6);
                }
            }
        }
    }

    public final void i() {
        if (this.f7913L) {
            if (this.f7928e != null) {
                VelocityTracker velocityTracker = this.f7908G;
                velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, (float) this.f7910I);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f7907F);
                this.f7943u = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C0256c m4 = m();
                y(g(m4.f6677b, ((((float) scrollX) / ((float) clientWidth)) - m4.f6680e) / m4.f6679d, xVelocity, (int) (this.f7903B - this.f7905D)), xVelocity, true, true);
            }
            this.f7945w = false;
            this.x = false;
            VelocityTracker velocityTracker2 = this.f7908G;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f7908G = null;
            }
            this.f7913L = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final void j(float f9) {
        if (!this.f7913L) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.f7928e != null) {
            this.f7903B += f9;
            float scrollX = ((float) getScrollX()) - f9;
            float clientWidth = (float) getClientWidth();
            float f10 = this.f7938p * clientWidth;
            float f11 = this.f7939q * clientWidth;
            ArrayList arrayList = this.f7925b;
            C0256c cVar = (C0256c) arrayList.get(0);
            C0256c cVar2 = (C0256c) arrayList.get(arrayList.size() - 1);
            if (cVar.f6677b != 0) {
                f10 = cVar.f6680e * clientWidth;
            }
            if (cVar2.f6677b != ((B) this.f7928e).f2703g.size() - 1) {
                f11 = cVar2.f6680e * clientWidth;
            }
            if (scrollX < f10) {
                scrollX = f10;
            } else if (scrollX > f11) {
                scrollX = f11;
            }
            int i6 = (int) scrollX;
            this.f7903B = (scrollX - ((float) i6)) + this.f7903B;
            scrollTo(i6, getScrollY());
            r(i6);
            MotionEvent obtain = MotionEvent.obtain(this.f7914M, SystemClock.uptimeMillis(), 2, this.f7903B, 0.0f, 0);
            this.f7908G.addMovement(obtain);
            obtain.recycle();
        }
    }

    public final Rect k(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final C0256c l(View view) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f7925b;
            if (i6 >= arrayList.size()) {
                return null;
            }
            C0256c cVar = (C0256c) arrayList.get(i6);
            C0254a aVar = this.f7928e;
            C1709q qVar = cVar.f6676a;
            ((B) aVar).getClass();
            if (qVar.f23076G == view) {
                return cVar;
            }
            i6++;
        }
    }

    public final C0256c m() {
        float f9;
        float f10;
        C0256c cVar;
        int i6;
        int clientWidth = getClientWidth();
        float f11 = 0.0f;
        if (clientWidth > 0) {
            f9 = ((float) getScrollX()) / ((float) clientWidth);
        } else {
            f9 = 0.0f;
        }
        if (clientWidth > 0) {
            f10 = ((float) this.f7934l) / ((float) clientWidth);
        } else {
            f10 = 0.0f;
        }
        C0256c cVar2 = null;
        float f12 = 0.0f;
        int i9 = -1;
        int i10 = 0;
        boolean z9 = true;
        while (true) {
            ArrayList arrayList = this.f7925b;
            if (i10 >= arrayList.size()) {
                return cVar2;
            }
            C0256c cVar3 = (C0256c) arrayList.get(i10);
            if (z9 || cVar3.f6677b == (i6 = i9 + 1)) {
                cVar = cVar3;
            } else {
                C0256c cVar4 = this.f7926c;
                cVar4.f6680e = f11 + f12 + f10;
                cVar4.f6677b = i6;
                this.f7928e.getClass();
                cVar4.f6679d = 1.0f;
                i10--;
                cVar = cVar4;
            }
            f11 = cVar.f6680e;
            float f13 = cVar.f6679d + f11 + f10;
            if (!z9 && f9 < f11) {
                return cVar2;
            }
            if (f9 < f13 || i10 == arrayList.size() - 1) {
                return cVar;
            }
            int i11 = cVar.f6677b;
            float f14 = cVar.f6679d;
            i10++;
            z9 = false;
            C0256c cVar5 = cVar;
            i9 = i11;
            f12 = f14;
            cVar2 = cVar5;
        }
        return cVar;
    }

    public final C0256c n(int i6) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f7925b;
            if (i9 >= arrayList.size()) {
                return null;
            }
            C0256c cVar = (C0256c) arrayList.get(i9);
            if (cVar.f6677b == i6) {
                return cVar;
            }
            i9++;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(float r13, int r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f7918R
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006c
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L_0x001b:
            if (r7 >= r6) goto L_0x006c
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            a1.d r9 = (a1.C0257d) r9
            boolean r10 = r9.f6681a
            if (r10 != 0) goto L_0x002c
            goto L_0x0069
        L_0x002c:
            int r9 = r9.f6682b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x0050
            r10 = 3
            if (r9 == r10) goto L_0x004a
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005d
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L_0x0046:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L_0x005d
        L_0x004a:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005d
        L_0x0050:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L_0x0046
        L_0x005d:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0068
            r8.offsetLeftAndRight(r3)
        L_0x0068:
            r3 = r9
        L_0x0069:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006c:
            a1.f r0 = r12.f7920T
            if (r0 == 0) goto L_0x0073
            r0.c(r13, r14, r15)
        L_0x0073:
            java.util.ArrayList r0 = r12.f7919S
            if (r0 == 0) goto L_0x008d
            int r0 = r0.size()
        L_0x007b:
            if (r1 >= r0) goto L_0x008d
            java.util.ArrayList r3 = r12.f7919S
            java.lang.Object r3 = r3.get(r1)
            a1.f r3 = (a1.f) r3
            if (r3 == 0) goto L_0x008a
            r3.c(r13, r14, r15)
        L_0x008a:
            int r1 = r1 + 1
            goto L_0x007b
        L_0x008d:
            r12.Q = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.o(float, int, int):void");
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7917P = true;
    }

    public final void onDetachedFromWindow() {
        removeCallbacks(this.f7922V);
        Scroller scroller = this.f7932i;
        if (scroller != null && !scroller.isFinished()) {
            this.f7932i.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r19) {
        /*
            r18 = this;
            r0 = r18
            super.onDraw(r19)
            int r1 = r0.f7934l
            if (r1 <= 0) goto L_0x00aa
            android.graphics.drawable.Drawable r1 = r0.f7935m
            if (r1 == 0) goto L_0x00aa
            java.util.ArrayList r1 = r0.f7925b
            int r2 = r1.size()
            if (r2 <= 0) goto L_0x00aa
            a1.a r2 = r0.f7928e
            if (r2 == 0) goto L_0x00aa
            int r2 = r18.getScrollX()
            int r3 = r18.getWidth()
            int r4 = r0.f7934l
            float r4 = (float) r4
            float r5 = (float) r3
            float r4 = r4 / r5
            r6 = 0
            java.lang.Object r7 = r1.get(r6)
            a1.c r7 = (a1.C0256c) r7
            float r8 = r7.f6680e
            int r9 = r1.size()
            int r10 = r7.f6677b
            int r11 = r9 + -1
            java.lang.Object r11 = r1.get(r11)
            a1.c r11 = (a1.C0256c) r11
            int r11 = r11.f6677b
        L_0x003f:
            if (r10 >= r11) goto L_0x00aa
        L_0x0041:
            int r12 = r7.f6677b
            if (r10 <= r12) goto L_0x0050
            if (r6 >= r9) goto L_0x0050
            int r6 = r6 + 1
            java.lang.Object r7 = r1.get(r6)
            a1.c r7 = (a1.C0256c) r7
            goto L_0x0041
        L_0x0050:
            if (r10 != r12) goto L_0x005d
            float r8 = r7.f6680e
            float r12 = r7.f6679d
            float r13 = r8 + r12
            float r13 = r13 * r5
            float r8 = r8 + r12
            float r8 = r8 + r4
            goto L_0x006b
        L_0x005d:
            a1.a r12 = r0.f7928e
            r12.getClass()
            r12 = 1065353216(0x3f800000, float:1.0)
            float r13 = r8 + r12
            float r13 = r13 * r5
            float r12 = r12 + r4
            float r12 = r12 + r8
            r8 = r12
        L_0x006b:
            int r12 = r0.f7934l
            float r12 = (float) r12
            float r12 = r12 + r13
            float r14 = (float) r2
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto L_0x0095
            android.graphics.drawable.Drawable r12 = r0.f7935m
            int r14 = java.lang.Math.round(r13)
            int r15 = r0.f7936n
            r16 = r1
            int r1 = r0.f7934l
            float r1 = (float) r1
            float r1 = r1 + r13
            int r1 = java.lang.Math.round(r1)
            r17 = r4
            int r4 = r0.f7937o
            r12.setBounds(r14, r15, r1, r4)
            android.graphics.drawable.Drawable r1 = r0.f7935m
            r4 = r19
            r1.draw(r4)
            goto L_0x009b
        L_0x0095:
            r16 = r1
            r17 = r4
            r4 = r19
        L_0x009b:
            int r1 = r2 + r3
            float r1 = (float) r1
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00a3
            goto L_0x00aa
        L_0x00a3:
            int r10 = r10 + 1
            r1 = r16
            r4 = r17
            goto L_0x003f
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onDraw(android.graphics.Canvas):void");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f9;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            w();
            return false;
        }
        if (action != 0) {
            if (this.f7945w) {
                return true;
            }
            if (this.x) {
                return false;
            }
        }
        if (action == 0) {
            float x9 = motionEvent.getX();
            this.f7905D = x9;
            this.f7903B = x9;
            float y8 = motionEvent.getY();
            this.f7906E = y8;
            this.f7904C = y8;
            this.f7907F = motionEvent.getPointerId(0);
            this.x = false;
            this.j = true;
            this.f7932i.computeScrollOffset();
            if (this.f7923W != 2 || Math.abs(this.f7932i.getFinalX() - this.f7932i.getCurrX()) <= this.f7912K) {
                e(false);
                this.f7945w = false;
            } else {
                this.f7932i.abortAnimation();
                this.f7943u = false;
                t();
                this.f7945w = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i6 = this.f7907F;
            if (i6 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i6);
                float x10 = motionEvent.getX(findPointerIndex);
                float f10 = x10 - this.f7903B;
                float abs = Math.abs(f10);
                float y9 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y9 - this.f7906E);
                int i9 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    float f11 = this.f7903B;
                    if ((f11 >= ((float) this.f7947z) || i9 <= 0) && ((f11 <= ((float) (getWidth() - this.f7947z)) || f10 >= 0.0f) && d((int) f10, (int) x10, (int) y9, this, false))) {
                        this.f7903B = x10;
                        this.f7904C = y9;
                        this.x = true;
                        return false;
                    }
                }
                float f12 = (float) this.f7902A;
                if (abs > f12 && abs * 0.5f > abs2) {
                    this.f7945w = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f13 = this.f7905D;
                    float f14 = (float) this.f7902A;
                    if (i9 > 0) {
                        f9 = f13 + f14;
                    } else {
                        f9 = f13 - f14;
                    }
                    this.f7903B = f9;
                    this.f7904C = y9;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > f12) {
                    this.x = true;
                }
                if (this.f7945w && s(x10)) {
                    ViewCompat.T(this);
                }
            }
        } else if (action == 6) {
            p(motionEvent);
        }
        if (this.f7908G == null) {
            this.f7908G = VelocityTracker.obtain();
        }
        this.f7908G.addMovement(motionEvent);
        return this.f7945w;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r18.getPaddingLeft()
            int r5 = r18.getPaddingTop()
            int r6 = r18.getPaddingRight()
            int r7 = r18.getPaddingBottom()
            int r8 = r18.getScrollX()
            r10 = 0
            r11 = 0
        L_0x0020:
            r12 = 8
            if (r10 >= r1) goto L_0x00b8
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto L_0x00b4
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            a1.d r12 = (a1.C0257d) r12
            boolean r14 = r12.f6681a
            if (r14 == 0) goto L_0x00b4
            int r12 = r12.f6682b
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L_0x0061
            r15 = 3
            if (r14 == r15) goto L_0x005b
            r15 = 5
            if (r14 == r15) goto L_0x0049
            r14 = r4
            goto L_0x006e
        L_0x0049:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
        L_0x0055:
            r17 = r14
            r14 = r4
            r4 = r17
            goto L_0x006e
        L_0x005b:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L_0x006e
        L_0x0061:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
            goto L_0x0055
        L_0x006e:
            r15 = 16
            if (r12 == r15) goto L_0x0094
            r15 = 48
            if (r12 == r15) goto L_0x008e
            r15 = 80
            if (r12 == r15) goto L_0x007c
            r12 = r5
            goto L_0x00a1
        L_0x007c:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
        L_0x0088:
            r17 = r12
            r12 = r5
            r5 = r17
            goto L_0x00a1
        L_0x008e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto L_0x00a1
        L_0x0094:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
            goto L_0x0088
        L_0x00a1:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r16 + r5
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        L_0x00b4:
            int r10 = r10 + 1
            goto L_0x0020
        L_0x00b8:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        L_0x00bb:
            if (r6 >= r1) goto L_0x010a
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L_0x0107
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            a1.d r9 = (a1.C0257d) r9
            boolean r10 = r9.f6681a
            if (r10 != 0) goto L_0x0107
            a1.c r10 = r0.l(r8)
            if (r10 == 0) goto L_0x0107
            float r13 = (float) r2
            float r10 = r10.f6680e
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.f6684d
            if (r14 == 0) goto L_0x00fa
            r14 = 0
            r9.f6684d = r14
            float r9 = r9.f6683c
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        L_0x00fa:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L_0x0107:
            int r6 = r6 + 1
            goto L_0x00bb
        L_0x010a:
            r0.f7936n = r5
            int r3 = r3 - r7
            r0.f7937o = r3
            r0.f7918R = r11
            boolean r1 = r0.f7917P
            if (r1 == 0) goto L_0x011c
            int r1 = r0.f7929f
            r2 = 0
            r0.x(r1, r2, r2, r2)
            goto L_0x011d
        L_0x011c:
            r2 = 0
        L_0x011d:
            r0.f7917P = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r14, int r15) {
        /*
            r13 = this;
            r0 = 0
            int r14 = android.view.View.getDefaultSize(r0, r14)
            int r15 = android.view.View.getDefaultSize(r0, r15)
            r13.setMeasuredDimension(r14, r15)
            int r14 = r13.getMeasuredWidth()
            int r15 = r14 / 10
            int r1 = r13.f7946y
            int r15 = java.lang.Math.min(r15, r1)
            r13.f7947z = r15
            int r15 = r13.getPaddingLeft()
            int r14 = r14 - r15
            int r15 = r13.getPaddingRight()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredHeight()
            int r1 = r13.getPaddingTop()
            int r15 = r15 - r1
            int r1 = r13.getPaddingBottom()
            int r15 = r15 - r1
            int r1 = r13.getChildCount()
            r2 = 0
        L_0x0037:
            r3 = 8
            r4 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 >= r1) goto L_0x00b1
            android.view.View r6 = r13.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 == r3) goto L_0x00ae
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            a1.d r3 = (a1.C0257d) r3
            if (r3 == 0) goto L_0x00ae
            boolean r7 = r3.f6681a
            if (r7 == 0) goto L_0x00ae
            int r7 = r3.f6682b
            r8 = r7 & 7
            r7 = r7 & 112(0x70, float:1.57E-43)
            r9 = 48
            if (r7 == r9) goto L_0x0065
            r9 = 80
            if (r7 != r9) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            r7 = 0
            goto L_0x0066
        L_0x0065:
            r7 = 1
        L_0x0066:
            r9 = 3
            if (r8 == r9) goto L_0x006e
            r9 = 5
            if (r8 != r9) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r4 = 0
        L_0x006e:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == 0) goto L_0x0077
            r8 = 1073741824(0x40000000, float:2.0)
        L_0x0074:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x007b
        L_0x0077:
            if (r4 == 0) goto L_0x0074
            r9 = 1073741824(0x40000000, float:2.0)
        L_0x007b:
            int r10 = r3.width
            r11 = -1
            r12 = -2
            if (r10 == r12) goto L_0x0088
            if (r10 == r11) goto L_0x0086
        L_0x0083:
            r8 = 1073741824(0x40000000, float:2.0)
            goto L_0x0089
        L_0x0086:
            r10 = r14
            goto L_0x0083
        L_0x0088:
            r10 = r14
        L_0x0089:
            int r3 = r3.height
            if (r3 == r12) goto L_0x0092
            if (r3 == r11) goto L_0x0090
            goto L_0x0094
        L_0x0090:
            r3 = r15
            goto L_0x0094
        L_0x0092:
            r3 = r15
            r5 = r9
        L_0x0094:
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r8)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r5)
            r6.measure(r8, r3)
            if (r7 == 0) goto L_0x00a7
            int r3 = r6.getMeasuredHeight()
            int r15 = r15 - r3
            goto L_0x00ae
        L_0x00a7:
            if (r4 == 0) goto L_0x00ae
            int r3 = r6.getMeasuredWidth()
            int r14 = r14 - r3
        L_0x00ae:
            int r2 = r2 + 1
            goto L_0x0037
        L_0x00b1:
            android.view.View.MeasureSpec.makeMeasureSpec(r14, r5)
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r5)
            r13.f7940r = r15
            r13.f7941s = r4
            r13.t()
            r13.f7941s = r0
            int r15 = r13.getChildCount()
        L_0x00c5:
            if (r0 >= r15) goto L_0x00ef
            android.view.View r1 = r13.getChildAt(r0)
            int r2 = r1.getVisibility()
            if (r2 == r3) goto L_0x00ec
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            a1.d r2 = (a1.C0257d) r2
            if (r2 == 0) goto L_0x00dd
            boolean r4 = r2.f6681a
            if (r4 != 0) goto L_0x00ec
        L_0x00dd:
            float r4 = (float) r14
            float r2 = r2.f6683c
            float r4 = r4 * r2
            int r2 = (int) r4
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r5)
            int r4 = r13.f7940r
            r1.measure(r2, r4)
        L_0x00ec:
            int r0 = r0 + 1
            goto L_0x00c5
        L_0x00ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        int i9;
        int i10;
        int i11;
        C0256c l5;
        int childCount = getChildCount();
        if ((i6 & 2) != 0) {
            i10 = childCount;
            i11 = 0;
            i9 = 1;
        } else {
            i11 = childCount - 1;
            i10 = -1;
            i9 = -1;
        }
        while (i11 != i10) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (l5 = l(childAt)) != null && l5.f6677b == this.f7929f && childAt.requestFocus(i6, rect)) {
                return true;
            }
            i11 += i9;
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f7980a);
        if (this.f7928e != null) {
            y(gVar.f6687c, 0, false, true);
            return;
        }
        this.f7930g = gVar.f6687c;
        this.f7931h = gVar.f6688d;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, a1.g, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        bVar.f6687c = this.f7929f;
        C0254a aVar = this.f7928e;
        if (aVar != null) {
            aVar.getClass();
            bVar.f6688d = null;
        }
        return bVar;
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        if (i6 != i10) {
            int i12 = this.f7934l;
            v(i6, i10, i12, i12);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0254a aVar;
        float f9;
        if (this.f7913L) {
            return true;
        }
        boolean z9 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f7928e) == null || ((B) aVar).f2703g.size() == 0) {
            return false;
        }
        if (this.f7908G == null) {
            this.f7908G = VelocityTracker.obtain();
        }
        this.f7908G.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f7932i.abortAnimation();
            this.f7943u = false;
            t();
            float x9 = motionEvent.getX();
            this.f7905D = x9;
            this.f7903B = x9;
            float y8 = motionEvent.getY();
            this.f7906E = y8;
            this.f7904C = y8;
            this.f7907F = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f7945w) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f7907F);
                    if (findPointerIndex == -1) {
                        z9 = w();
                    } else {
                        float x10 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x10 - this.f7903B);
                        float y9 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y9 - this.f7904C);
                        if (abs > ((float) this.f7902A) && abs > abs2) {
                            this.f7945w = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            float f10 = this.f7905D;
                            if (x10 - f10 > 0.0f) {
                                f9 = f10 + ((float) this.f7902A);
                            } else {
                                f9 = f10 - ((float) this.f7902A);
                            }
                            this.f7903B = f9;
                            this.f7904C = y9;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f7945w) {
                    z9 = s(motionEvent.getX(motionEvent.findPointerIndex(this.f7907F)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.f7903B = motionEvent.getX(actionIndex);
                    this.f7907F = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    p(motionEvent);
                    this.f7903B = motionEvent.getX(motionEvent.findPointerIndex(this.f7907F));
                }
            } else if (this.f7945w) {
                x(this.f7929f, 0, true, false);
                z9 = w();
            }
        } else if (this.f7945w) {
            VelocityTracker velocityTracker = this.f7908G;
            velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, (float) this.f7910I);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f7907F);
            this.f7943u = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C0256c m4 = m();
            float f11 = (float) clientWidth;
            y(g(m4.f6677b, ((((float) scrollX) / f11) - m4.f6680e) / (m4.f6679d + (((float) this.f7934l) / f11)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f7907F)) - this.f7905D)), xVelocity, true, true);
            z9 = w();
        }
        if (z9) {
            ViewCompat.T(this);
        }
        return true;
    }

    public final void p(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7907F) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f7903B = motionEvent.getX(i6);
            this.f7907F = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f7908G;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean q() {
        C0254a aVar = this.f7928e;
        if (aVar == null || this.f7929f >= ((B) aVar).f2703g.size() - 1) {
            return false;
        }
        this.f7943u = false;
        y(this.f7929f + 1, 0, true, false);
        return true;
    }

    public final boolean r(int i6) {
        if (this.f7925b.size() != 0) {
            C0256c m4 = m();
            int clientWidth = getClientWidth();
            int i9 = this.f7934l;
            int i10 = clientWidth + i9;
            float f9 = (float) clientWidth;
            int i11 = m4.f6677b;
            float f10 = ((((float) i6) / f9) - m4.f6680e) / (m4.f6679d + (((float) i9) / f9));
            this.Q = false;
            o(f10, i11, (int) (((float) i10) * f10));
            if (this.Q) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f7917P) {
            return false;
        } else {
            this.Q = false;
            o(0.0f, 0, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    public final void removeView(View view) {
        if (this.f7941s) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final boolean s(float f9) {
        boolean z9;
        boolean z10;
        float f10 = this.f7903B - f9;
        this.f7903B = f9;
        float scrollX = ((float) getScrollX()) + f10;
        float clientWidth = (float) getClientWidth();
        float f11 = this.f7938p * clientWidth;
        float f12 = this.f7939q * clientWidth;
        ArrayList arrayList = this.f7925b;
        boolean z11 = false;
        C0256c cVar = (C0256c) arrayList.get(0);
        C0256c cVar2 = (C0256c) arrayList.get(arrayList.size() - 1);
        if (cVar.f6677b != 0) {
            f11 = cVar.f6680e * clientWidth;
            z9 = false;
        } else {
            z9 = true;
        }
        if (cVar2.f6677b != ((B) this.f7928e).f2703g.size() - 1) {
            f12 = cVar2.f6680e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (scrollX < f11) {
            if (z9) {
                this.f7915N.onPull(Math.abs(f11 - scrollX) / clientWidth);
                z11 = true;
            }
            scrollX = f11;
        } else if (scrollX > f12) {
            if (z10) {
                this.f7916O.onPull(Math.abs(scrollX - f12) / clientWidth);
                z11 = true;
            }
            scrollX = f12;
        }
        int i6 = (int) scrollX;
        this.f7903B = (scrollX - ((float) i6)) + this.f7903B;
        scrollTo(i6, getScrollY());
        r(i6);
        return z11;
    }

    public void setAdapter(C0254a aVar) {
        ArrayList arrayList;
        C0254a aVar2 = this.f7928e;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            this.f7928e.d(this);
            int i6 = 0;
            while (true) {
                arrayList = this.f7925b;
                if (i6 >= arrayList.size()) {
                    break;
                }
                C0256c cVar = (C0256c) arrayList.get(i6);
                C0254a aVar3 = this.f7928e;
                int i9 = cVar.f6677b;
                aVar3.a(cVar.f6676a);
                i6++;
            }
            this.f7928e.b();
            arrayList.clear();
            int i10 = 0;
            while (i10 < getChildCount()) {
                if (!((C0257d) getChildAt(i10).getLayoutParams()).f6681a) {
                    removeViewAt(i10);
                    i10--;
                }
                i10++;
            }
            this.f7929f = 0;
            scrollTo(0, 0);
        }
        this.f7928e = aVar;
        this.f7924a = 0;
        if (aVar != null) {
            if (this.f7933k == null) {
                this.f7933k = new J3.e(this, 2);
            }
            this.f7928e.c();
            this.f7943u = false;
            boolean z9 = this.f7917P;
            this.f7917P = true;
            this.f7924a = ((B) this.f7928e).f2703g.size();
            if (this.f7930g >= 0) {
                this.f7928e.getClass();
                y(this.f7930g, 0, false, true);
                this.f7930g = -1;
            } else if (!z9) {
                t();
            } else {
                requestLayout();
            }
        }
        ArrayList arrayList2 = this.f7921U;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = this.f7921U.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f7921U.get(i11);
                TabLayout tabLayout = bVar.f3108b;
                if (tabLayout.f14152N == this) {
                    tabLayout.g(aVar, bVar.f3107a);
                }
            }
        }
    }

    public void setCurrentItem(int i6) {
        this.f7943u = false;
        y(i6, 0, !this.f7917P, false);
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1) {
            i6 = 1;
        }
        if (i6 != this.f7944v) {
            this.f7944v = i6;
            t();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(f fVar) {
        this.f7920T = fVar;
    }

    public void setPageMargin(int i6) {
        int i9 = this.f7934l;
        this.f7934l = i6;
        int width = getWidth();
        v(width, width, i6, i9);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f7935m = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i6) {
        if (this.f7923W != i6) {
            this.f7923W = i6;
            f fVar = this.f7920T;
            if (fVar != null) {
                fVar.a(i6);
            }
            ArrayList arrayList = this.f7919S;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    f fVar2 = (f) this.f7919S.get(i9);
                    if (fVar2 != null) {
                        fVar2.a(i6);
                    }
                }
            }
        }
    }

    public final void t() {
        u(this.f7929f);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005c, code lost:
        if (r10 == r11) goto L_0x0063;
     */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x02f6  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:267:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(int r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = r0.f7929f
            if (r2 == r1) goto L_0x000f
            a1.c r2 = r0.n(r2)
            r0.f7929f = r1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            a1.a r1 = r0.f7928e
            if (r1 != 0) goto L_0x0015
            return
        L_0x0015:
            boolean r1 = r0.f7943u
            if (r1 == 0) goto L_0x001a
            return
        L_0x001a:
            android.os.IBinder r1 = r18.getWindowToken()
            if (r1 != 0) goto L_0x0021
            return
        L_0x0021:
            a1.a r1 = r0.f7928e
            r1.d(r0)
            int r1 = r0.f7944v
            int r4 = r0.f7929f
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            a1.a r6 = r0.f7928e
            I6.B r6 = (I6.B) r6
            java.util.ArrayList r6 = r6.f2703g
            int r6 = r6.size()
            int r7 = r6 + -1
            int r8 = r0.f7929f
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.f7924a
            if (r6 != r7) goto L_0x036b
            r7 = 0
        L_0x0048:
            java.util.ArrayList r8 = r0.f7925b
            int r9 = r8.size()
            if (r7 >= r9) goto L_0x0062
            java.lang.Object r9 = r8.get(r7)
            a1.c r9 = (a1.C0256c) r9
            int r10 = r9.f6677b
            int r11 = r0.f7929f
            if (r10 < r11) goto L_0x005f
            if (r10 != r11) goto L_0x0062
            goto L_0x0063
        L_0x005f:
            int r7 = r7 + 1
            goto L_0x0048
        L_0x0062:
            r9 = 0
        L_0x0063:
            if (r9 != 0) goto L_0x006d
            if (r6 <= 0) goto L_0x006d
            int r9 = r0.f7929f
            a1.c r9 = r0.a(r9, r7)
        L_0x006d:
            if (r9 == 0) goto L_0x02e9
            int r11 = r7 + -1
            if (r11 < 0) goto L_0x007a
            java.lang.Object r12 = r8.get(r11)
            a1.c r12 = (a1.C0256c) r12
            goto L_0x007b
        L_0x007a:
            r12 = 0
        L_0x007b:
            int r13 = r18.getClientWidth()
            r14 = 1073741824(0x40000000, float:2.0)
            if (r13 > 0) goto L_0x0085
            r3 = 0
            goto L_0x0091
        L_0x0085:
            float r15 = r9.f6679d
            float r15 = r14 - r15
            int r3 = r18.getPaddingLeft()
            float r3 = (float) r3
            float r10 = (float) r13
            float r3 = r3 / r10
            float r3 = r3 + r15
        L_0x0091:
            int r10 = r0.f7929f
            r15 = 1
            int r10 = r10 - r15
            r16 = 0
        L_0x0097:
            if (r10 < 0) goto L_0x00f2
            int r17 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r17 < 0) goto L_0x00c4
            if (r10 >= r4) goto L_0x00c4
            if (r12 != 0) goto L_0x00a2
            goto L_0x00f2
        L_0x00a2:
            int r5 = r12.f6677b
            if (r10 != r5) goto L_0x00ee
            boolean r5 = r12.f6678c
            if (r5 != 0) goto L_0x00ee
            r8.remove(r11)
            a1.a r5 = r0.f7928e
            s0.q r12 = r12.f6676a
            r5.a(r12)
            int r11 = r11 + -1
            int r7 = r7 + -1
            if (r11 < 0) goto L_0x00c1
            java.lang.Object r5 = r8.get(r11)
            a1.c r5 = (a1.C0256c) r5
            goto L_0x00c2
        L_0x00c1:
            r5 = 0
        L_0x00c2:
            r12 = r5
            goto L_0x00ee
        L_0x00c4:
            if (r12 == 0) goto L_0x00d9
            int r5 = r12.f6677b
            if (r10 != r5) goto L_0x00d9
            float r5 = r12.f6679d
            float r16 = r16 + r5
            int r11 = r11 + -1
            if (r11 < 0) goto L_0x00c1
            java.lang.Object r5 = r8.get(r11)
            a1.c r5 = (a1.C0256c) r5
            goto L_0x00c2
        L_0x00d9:
            int r5 = r11 + 1
            a1.c r5 = r0.a(r10, r5)
            float r5 = r5.f6679d
            float r16 = r16 + r5
            int r7 = r7 + 1
            if (r11 < 0) goto L_0x00c1
            java.lang.Object r5 = r8.get(r11)
            a1.c r5 = (a1.C0256c) r5
            goto L_0x00c2
        L_0x00ee:
            int r10 = r10 + -1
            r5 = 0
            goto L_0x0097
        L_0x00f2:
            float r3 = r9.f6679d
            int r4 = r7 + 1
            int r5 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r5 >= 0) goto L_0x0174
            int r5 = r8.size()
            if (r4 >= r5) goto L_0x0107
            java.lang.Object r5 = r8.get(r4)
            a1.c r5 = (a1.C0256c) r5
            goto L_0x0108
        L_0x0107:
            r5 = 0
        L_0x0108:
            if (r13 > 0) goto L_0x010c
            r10 = 0
            goto L_0x0114
        L_0x010c:
            int r10 = r18.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r13
            float r10 = r10 / r11
            float r10 = r10 + r14
        L_0x0114:
            int r11 = r0.f7929f
            int r11 = r11 + r15
            r12 = r4
        L_0x0118:
            if (r11 >= r6) goto L_0x0174
            int r13 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r13 < 0) goto L_0x0144
            if (r11 <= r1) goto L_0x0144
            if (r5 != 0) goto L_0x0123
            goto L_0x0174
        L_0x0123:
            int r13 = r5.f6677b
            if (r11 != r13) goto L_0x0171
            boolean r13 = r5.f6678c
            if (r13 != 0) goto L_0x0171
            r8.remove(r12)
            a1.a r13 = r0.f7928e
            s0.q r5 = r5.f6676a
            r13.a(r5)
            int r5 = r8.size()
            if (r12 >= r5) goto L_0x0142
            java.lang.Object r5 = r8.get(r12)
            a1.c r5 = (a1.C0256c) r5
            goto L_0x0171
        L_0x0142:
            r5 = 0
            goto L_0x0171
        L_0x0144:
            if (r5 == 0) goto L_0x015c
            int r13 = r5.f6677b
            if (r11 != r13) goto L_0x015c
            float r5 = r5.f6679d
            float r3 = r3 + r5
            int r12 = r12 + 1
            int r5 = r8.size()
            if (r12 >= r5) goto L_0x0142
            java.lang.Object r5 = r8.get(r12)
            a1.c r5 = (a1.C0256c) r5
            goto L_0x0171
        L_0x015c:
            a1.c r5 = r0.a(r11, r12)
            int r12 = r12 + 1
            float r5 = r5.f6679d
            float r3 = r3 + r5
            int r5 = r8.size()
            if (r12 >= r5) goto L_0x0142
            java.lang.Object r5 = r8.get(r12)
            a1.c r5 = (a1.C0256c) r5
        L_0x0171:
            int r11 = r11 + 1
            goto L_0x0118
        L_0x0174:
            a1.a r1 = r0.f7928e
            I6.B r1 = (I6.B) r1
            java.util.ArrayList r1 = r1.f2703g
            int r1 = r1.size()
            int r3 = r18.getClientWidth()
            if (r3 <= 0) goto L_0x018a
            int r5 = r0.f7934l
            float r5 = (float) r5
            float r3 = (float) r3
            float r5 = r5 / r3
            goto L_0x018b
        L_0x018a:
            r5 = 0
        L_0x018b:
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x0216
            int r6 = r2.f6677b
            int r10 = r9.f6677b
            if (r6 >= r10) goto L_0x01d9
            float r10 = r2.f6680e
            float r2 = r2.f6679d
            float r10 = r10 + r2
            float r10 = r10 + r5
            int r6 = r6 + r15
            r2 = 0
        L_0x019d:
            int r11 = r9.f6677b
            if (r6 > r11) goto L_0x0216
            int r11 = r8.size()
            if (r2 >= r11) goto L_0x0216
            java.lang.Object r11 = r8.get(r2)
            a1.c r11 = (a1.C0256c) r11
        L_0x01ad:
            int r12 = r11.f6677b
            if (r6 <= r12) goto L_0x01c1
            int r12 = r8.size()
            int r12 = r12 - r15
            if (r2 >= r12) goto L_0x01c1
            int r2 = r2 + 1
            java.lang.Object r11 = r8.get(r2)
            a1.c r11 = (a1.C0256c) r11
            goto L_0x01ad
        L_0x01c1:
            int r12 = r11.f6677b
            if (r6 >= r12) goto L_0x01d0
            a1.a r12 = r0.f7928e
            r12.getClass()
            float r12 = r3 + r5
            float r10 = r10 + r12
            int r6 = r6 + 1
            goto L_0x01c1
        L_0x01d0:
            r11.f6680e = r10
            float r11 = r11.f6679d
            float r11 = r11 + r5
            float r10 = r10 + r11
            int r6 = r6 + 1
            goto L_0x019d
        L_0x01d9:
            if (r6 <= r10) goto L_0x0216
            int r10 = r8.size()
            int r10 = r10 - r15
            float r2 = r2.f6680e
            int r6 = r6 - r15
        L_0x01e3:
            int r11 = r9.f6677b
            if (r6 < r11) goto L_0x0216
            if (r10 < 0) goto L_0x0216
            java.lang.Object r11 = r8.get(r10)
            a1.c r11 = (a1.C0256c) r11
        L_0x01ef:
            int r12 = r11.f6677b
            if (r6 >= r12) goto L_0x01fe
            if (r10 <= 0) goto L_0x01fe
            int r10 = r10 + -1
            java.lang.Object r11 = r8.get(r10)
            a1.c r11 = (a1.C0256c) r11
            goto L_0x01ef
        L_0x01fe:
            int r12 = r11.f6677b
            if (r6 <= r12) goto L_0x020d
            a1.a r12 = r0.f7928e
            r12.getClass()
            float r12 = r3 + r5
            float r2 = r2 - r12
            int r6 = r6 + -1
            goto L_0x01fe
        L_0x020d:
            float r12 = r11.f6679d
            float r12 = r12 + r5
            float r2 = r2 - r12
            r11.f6680e = r2
            int r6 = r6 + -1
            goto L_0x01e3
        L_0x0216:
            int r2 = r8.size()
            float r6 = r9.f6680e
            int r10 = r9.f6677b
            int r11 = r10 + -1
            if (r10 != 0) goto L_0x0224
            r12 = r6
            goto L_0x0227
        L_0x0224:
            r12 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x0227:
            r0.f7938p = r12
            int r1 = r1 - r15
            if (r10 != r1) goto L_0x0231
            float r10 = r9.f6679d
            float r10 = r10 + r6
            float r10 = r10 - r3
            goto L_0x0234
        L_0x0231:
            r10 = 2139095039(0x7f7fffff, float:3.4028235E38)
        L_0x0234:
            r0.f7939q = r10
            int r7 = r7 - r15
        L_0x0237:
            if (r7 < 0) goto L_0x025d
            java.lang.Object r10 = r8.get(r7)
            a1.c r10 = (a1.C0256c) r10
        L_0x023f:
            int r12 = r10.f6677b
            if (r11 <= r12) goto L_0x024e
            a1.a r12 = r0.f7928e
            int r11 = r11 + -1
            r12.getClass()
            float r12 = r3 + r5
            float r6 = r6 - r12
            goto L_0x023f
        L_0x024e:
            float r13 = r10.f6679d
            float r13 = r13 + r5
            float r6 = r6 - r13
            r10.f6680e = r6
            if (r12 != 0) goto L_0x0258
            r0.f7938p = r6
        L_0x0258:
            int r7 = r7 + -1
            int r11 = r11 + -1
            goto L_0x0237
        L_0x025d:
            float r6 = r9.f6680e
            float r7 = r9.f6679d
            float r6 = r6 + r7
            float r6 = r6 + r5
            int r7 = r9.f6677b
            int r7 = r7 + r15
        L_0x0266:
            if (r4 >= r2) goto L_0x0290
            java.lang.Object r10 = r8.get(r4)
            a1.c r10 = (a1.C0256c) r10
        L_0x026e:
            int r11 = r10.f6677b
            if (r7 >= r11) goto L_0x027d
            a1.a r11 = r0.f7928e
            int r7 = r7 + 1
            r11.getClass()
            float r11 = r3 + r5
            float r6 = r6 + r11
            goto L_0x026e
        L_0x027d:
            if (r11 != r1) goto L_0x0285
            float r11 = r10.f6679d
            float r11 = r11 + r6
            float r11 = r11 - r3
            r0.f7939q = r11
        L_0x0285:
            r10.f6680e = r6
            float r10 = r10.f6679d
            float r10 = r10 + r5
            float r6 = r6 + r10
            int r4 = r4 + 1
            int r7 = r7 + 1
            goto L_0x0266
        L_0x0290:
            a1.a r1 = r0.f7928e
            s0.q r2 = r9.f6676a
            I6.B r1 = (I6.B) r1
            r1.getClass()
            s0.q r3 = r1.f2701e
            if (r2 == r3) goto L_0x02e9
            s0.E r4 = r1.f2698b
            int r5 = r1.f2699c
            r6 = 0
            if (r3 == 0) goto L_0x02c8
            r3.W(r6)
            if (r5 != r15) goto L_0x02c2
            s0.a r3 = r1.f2700d
            if (r3 != 0) goto L_0x02b7
            r4.getClass()
            s0.a r3 = new s0.a
            r3.<init>(r4)
            r1.f2700d = r3
        L_0x02b7:
            s0.a r3 = r1.f2700d
            s0.q r6 = r1.f2701e
            androidx.lifecycle.o r7 = androidx.lifecycle.C0316o.f7629d
            r3.g(r6, r7)
            r6 = 0
            goto L_0x02c8
        L_0x02c2:
            s0.q r3 = r1.f2701e
            r6 = 0
            r3.X(r6)
        L_0x02c8:
            r2.W(r15)
            if (r5 != r15) goto L_0x02e3
            s0.a r3 = r1.f2700d
            if (r3 != 0) goto L_0x02db
            r4.getClass()
            s0.a r3 = new s0.a
            r3.<init>(r4)
            r1.f2700d = r3
        L_0x02db:
            s0.a r3 = r1.f2700d
            androidx.lifecycle.o r4 = androidx.lifecycle.C0316o.f7630e
            r3.g(r2, r4)
            goto L_0x02e6
        L_0x02e3:
            r2.X(r15)
        L_0x02e6:
            r1.f2701e = r2
            goto L_0x02ea
        L_0x02e9:
            r6 = 0
        L_0x02ea:
            a1.a r1 = r0.f7928e
            r1.b()
            int r1 = r18.getChildCount()
            r2 = 0
        L_0x02f4:
            if (r2 >= r1) goto L_0x031d
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            a1.d r4 = (a1.C0257d) r4
            r4.getClass()
            boolean r5 = r4.f6681a
            if (r5 != 0) goto L_0x0319
            float r5 = r4.f6683c
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x031a
            a1.c r3 = r0.l(r3)
            if (r3 == 0) goto L_0x031a
            float r3 = r3.f6679d
            r4.f6683c = r3
            goto L_0x031a
        L_0x0319:
            r7 = 0
        L_0x031a:
            int r2 = r2 + 1
            goto L_0x02f4
        L_0x031d:
            boolean r1 = r18.hasFocus()
            if (r1 == 0) goto L_0x036a
            android.view.View r1 = r18.findFocus()
            if (r1 == 0) goto L_0x033f
        L_0x0329:
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == r0) goto L_0x033a
            if (r2 == 0) goto L_0x033f
            boolean r1 = r2 instanceof android.view.View
            if (r1 != 0) goto L_0x0336
            goto L_0x033f
        L_0x0336:
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            goto L_0x0329
        L_0x033a:
            a1.c r3 = r0.l(r1)
            goto L_0x0340
        L_0x033f:
            r3 = 0
        L_0x0340:
            if (r3 == 0) goto L_0x0348
            int r1 = r3.f6677b
            int r2 = r0.f7929f
            if (r1 == r2) goto L_0x036a
        L_0x0348:
            r5 = 0
        L_0x0349:
            int r1 = r18.getChildCount()
            if (r5 >= r1) goto L_0x036a
            android.view.View r1 = r0.getChildAt(r5)
            a1.c r2 = r0.l(r1)
            if (r2 == 0) goto L_0x0367
            int r2 = r2.f6677b
            int r3 = r0.f7929f
            if (r2 != r3) goto L_0x0367
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 == 0) goto L_0x0367
            goto L_0x036a
        L_0x0367:
            int r5 = r5 + 1
            goto L_0x0349
        L_0x036a:
            return
        L_0x036b:
            android.content.res.Resources r1 = r18.getResources()     // Catch:{ NotFoundException -> 0x0378 }
            int r2 = r18.getId()     // Catch:{ NotFoundException -> 0x0378 }
            java.lang.String r1 = r1.getResourceName(r2)     // Catch:{ NotFoundException -> 0x0378 }
            goto L_0x0380
        L_0x0378:
            int r1 = r18.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L_0x0380:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.<init>(r4)
            int r4 = r0.f7924a
            r3.append(r4)
            java.lang.String r4 = ", found: "
            r3.append(r4)
            r3.append(r6)
            java.lang.String r4 = " Pager id: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r18.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            a1.a r1 = r0.f7928e
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.u(int):void");
    }

    public final void v(int i6, int i9, int i10, int i11) {
        float f9;
        if (i9 <= 0 || this.f7925b.isEmpty()) {
            C0256c n5 = n(this.f7929f);
            if (n5 != null) {
                f9 = Math.min(n5.f6680e, this.f7939q);
            } else {
                f9 = 0.0f;
            }
            int paddingLeft = (int) (f9 * ((float) ((i6 - getPaddingLeft()) - getPaddingRight())));
            if (paddingLeft != getScrollX()) {
                e(false);
                scrollTo(paddingLeft, getScrollY());
            }
        } else if (!this.f7932i.isFinished()) {
            this.f7932i.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((((float) getScrollX()) / ((float) (((i9 - getPaddingLeft()) - getPaddingRight()) + i11))) * ((float) (((i6 - getPaddingLeft()) - getPaddingRight()) + i10))), getScrollY());
        }
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f7935m) {
            return true;
        }
        return false;
    }

    public final boolean w() {
        this.f7907F = -1;
        this.f7945w = false;
        this.x = false;
        VelocityTracker velocityTracker = this.f7908G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7908G = null;
        }
        this.f7915N.onRelease();
        this.f7916O.onRelease();
        if (this.f7915N.isFinished() || this.f7916O.isFinished()) {
            return true;
        }
        return false;
    }

    public final void x(int i6, int i9, boolean z9, boolean z10) {
        int i10;
        int scrollX;
        int i11;
        C0256c n5 = n(i6);
        if (n5 != null) {
            i10 = (int) (Math.max(this.f7938p, Math.min(n5.f6680e, this.f7939q)) * ((float) getClientWidth()));
        } else {
            i10 = 0;
        }
        if (z9) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.f7932i;
                if (scroller == null || scroller.isFinished()) {
                    scrollX = getScrollX();
                } else {
                    if (this.j) {
                        scrollX = this.f7932i.getCurrX();
                    } else {
                        scrollX = this.f7932i.getStartX();
                    }
                    this.f7932i.abortAnimation();
                    setScrollingCacheEnabled(false);
                }
                int i12 = scrollX;
                int scrollY = getScrollY();
                int i13 = i10 - i12;
                int i14 = 0 - scrollY;
                if (i13 == 0 && i14 == 0) {
                    e(false);
                    t();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i15 = clientWidth / 2;
                    float f9 = (float) clientWidth;
                    float f10 = (float) i15;
                    float sin = (((float) Math.sin((double) ((Math.min(1.0f, (((float) Math.abs(i13)) * 1.0f) / f9) - 0.5f) * 0.47123894f))) * f10) + f10;
                    int abs = Math.abs(i9);
                    if (abs > 0) {
                        i11 = Math.round(Math.abs(sin / ((float) abs)) * 1000.0f) * 4;
                    } else {
                        this.f7928e.getClass();
                        i11 = (int) (((((float) Math.abs(i13)) / ((f9 * 1.0f) + ((float) this.f7934l))) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(i11, 600);
                    this.j = false;
                    this.f7932i.startScroll(i12, scrollY, i13, i14, min);
                    ViewCompat.T(this);
                }
            }
            if (z10) {
                h(i6);
                return;
            }
            return;
        }
        if (z10) {
            h(i6);
        }
        e(false);
        scrollTo(i10, 0);
        r(i10);
    }

    public final void y(int i6, int i9, boolean z9, boolean z10) {
        C0254a aVar = this.f7928e;
        boolean z11 = false;
        if (aVar == null || ((B) aVar).f2703g.size() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.f7925b;
        if (z10 || this.f7929f != i6 || arrayList.size() == 0) {
            if (i6 < 0) {
                i6 = 0;
            } else if (i6 >= ((B) this.f7928e).f2703g.size()) {
                i6 = ((B) this.f7928e).f2703g.size() - 1;
            }
            int i10 = this.f7944v;
            int i11 = this.f7929f;
            if (i6 > i11 + i10 || i6 < i11 - i10) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((C0256c) arrayList.get(i12)).f6678c = true;
                }
            }
            if (this.f7929f != i6) {
                z11 = true;
            }
            if (this.f7917P) {
                this.f7929f = i6;
                if (z11) {
                    h(i6);
                }
                requestLayout();
                return;
            }
            u(i6);
            x(i6, i9, z9, z11);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, a1.d] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? layoutParams = new ViewGroup.LayoutParams(context, attributeSet);
        layoutParams.f6683c = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7899p0);
        layoutParams.f6682b = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    public void setPageMarginDrawable(int i6) {
        setPageMarginDrawable(K.e.e(getContext(), i6));
    }
}
