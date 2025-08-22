package androidx.core.widget;

import H0.U;
import L8.h;
import V.C0192b;
import V.C0197g;
import V.C0201k;
import V.C0203m;
import V.C0209t;
import Y.d;
import Y.f;
import Y.g;
import Y.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.c;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

public class NestedScrollView extends FrameLayout implements C0203m, ScrollingView {

    /* renamed from: C  reason: collision with root package name */
    public static final float f7314C = ((float) (Math.log(0.78d) / Math.log(0.9d)));

    /* renamed from: D  reason: collision with root package name */
    public static final f f7315D = new C0192b();

    /* renamed from: E  reason: collision with root package name */
    public static final int[] f7316E = {16843130};

    /* renamed from: A  reason: collision with root package name */
    public float f7317A;

    /* renamed from: B  reason: collision with root package name */
    public final C0197g f7318B = new C0197g(getContext(), new h((Object) this, 19));

    /* renamed from: a  reason: collision with root package name */
    public final float f7319a;

    /* renamed from: b  reason: collision with root package name */
    public long f7320b;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f7321c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final OverScroller f7322d;

    /* renamed from: e  reason: collision with root package name */
    public final EdgeEffect f7323e;

    /* renamed from: f  reason: collision with root package name */
    public final EdgeEffect f7324f;

    /* renamed from: g  reason: collision with root package name */
    public C0209t f7325g;

    /* renamed from: h  reason: collision with root package name */
    public int f7326h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7327i = true;
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public View f7328k = null;

    /* renamed from: l  reason: collision with root package name */
    public boolean f7329l = false;

    /* renamed from: m  reason: collision with root package name */
    public VelocityTracker f7330m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f7331n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f7332o = true;

    /* renamed from: p  reason: collision with root package name */
    public final int f7333p;

    /* renamed from: q  reason: collision with root package name */
    public final int f7334q;

    /* renamed from: r  reason: collision with root package name */
    public final int f7335r;

    /* renamed from: s  reason: collision with root package name */
    public int f7336s = -1;

    /* renamed from: t  reason: collision with root package name */
    public final int[] f7337t = new int[2];

    /* renamed from: u  reason: collision with root package name */
    public final int[] f7338u = new int[2];

    /* renamed from: v  reason: collision with root package name */
    public int f7339v;

    /* renamed from: w  reason: collision with root package name */
    public int f7340w;
    public i x;

    /* renamed from: y  reason: collision with root package name */
    public final U f7341y;

    /* renamed from: z  reason: collision with root package name */
    public final C0201k f7342z;

    /* JADX WARNING: type inference failed for: r7v2, types: [java.lang.Object, H0.U] */
    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.nestedScrollViewStyle);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            edgeEffect = d.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f7323e = edgeEffect;
        if (i6 >= 31) {
            edgeEffect2 = d.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f7324f = edgeEffect2;
        this.f7319a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f7322d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f7333p = viewConfiguration.getScaledTouchSlop();
        this.f7334q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7335r = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7316E, R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f7341y = new Object();
        this.f7342z = new C0201k(this);
        setNestedScrollingEnabled(true);
        ViewCompat.b0(this, f7315D);
    }

    private C0209t getScrollFeedbackProvider() {
        if (this.f7325g == null) {
            this.f7325g = new C0209t(this);
        }
        return this.f7325g;
    }

    public static boolean l(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || !l((View) parent, nestedScrollView)) {
            return false;
        }
        return true;
    }

    public final void a(View view, View view2, int i6, int i9) {
        U u9 = this.f7341y;
        if (i9 == 1) {
            u9.f1586b = i6;
        } else {
            u9.f1585a = i6;
        }
        this.f7342z.g(2, i9);
    }

    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void b(View view, int i6) {
        U u9 = this.f7341y;
        if (i6 == 1) {
            u9.f1586b = 0;
        } else {
            u9.f1585a = 0;
        }
        w(i6);
    }

    public final void c(View view, int i6, int i9, int[] iArr, int i10) {
        this.f7342z.c(i6, i9, i10, iArr, (int[]) null);
    }

    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00fd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void computeScroll() {
        /*
            r14 = this;
            android.widget.OverScroller r0 = r14.f7322d
            boolean r0 = r0.isFinished()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            android.widget.OverScroller r0 = r14.f7322d
            r0.computeScrollOffset()
            android.widget.OverScroller r0 = r14.f7322d
            int r0 = r0.getCurrY()
            int r1 = r14.f7340w
            int r1 = r0 - r1
            int r2 = r14.getHeight()
            android.widget.EdgeEffect r3 = r14.f7324f
            android.widget.EdgeEffect r4 = r14.f7323e
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 0
            r7 = 1082130432(0x40800000, float:4.0)
            if (r1 <= 0) goto L_0x0049
            float r8 = com.bumptech.glide.c.g(r4)
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0049
            int r6 = -r1
            float r6 = (float) r6
            float r6 = r6 * r7
            float r8 = (float) r2
            float r6 = r6 / r8
            int r2 = -r2
            float r2 = (float) r2
            float r2 = r2 / r7
            float r5 = com.bumptech.glide.c.j(r4, r6, r5)
            float r5 = r5 * r2
            int r2 = java.lang.Math.round(r5)
            if (r2 == r1) goto L_0x0047
            r4.finish()
        L_0x0047:
            int r1 = r1 - r2
            goto L_0x0069
        L_0x0049:
            if (r1 >= 0) goto L_0x0069
            float r8 = com.bumptech.glide.c.g(r3)
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0069
            float r6 = (float) r1
            float r6 = r6 * r7
            float r2 = (float) r2
            float r6 = r6 / r2
            float r2 = r2 / r7
            float r5 = com.bumptech.glide.c.j(r3, r6, r5)
            float r5 = r5 * r2
            int r2 = java.lang.Math.round(r5)
            if (r2 == r1) goto L_0x0047
            r3.finish()
            goto L_0x0047
        L_0x0069:
            r14.f7340w = r0
            int[] r0 = r14.f7338u
            r2 = 1
            r11 = 0
            r0[r2] = r11
            r10 = 0
            V.k r5 = r14.f7342z
            r6 = 0
            r8 = 1
            r7 = r1
            r9 = r0
            r5.c(r6, r7, r8, r9, r10)
            r5 = r0[r2]
            int r1 = r1 - r5
            int r13 = r14.getScrollRange()
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 35
            if (r5 < r6) goto L_0x0095
            android.widget.OverScroller r5 = r14.f7322d
            float r5 = r5.getCurrVelocity()
            float r5 = java.lang.Math.abs(r5)
            Y.g.a(r14, r5)
        L_0x0095:
            if (r1 == 0) goto L_0x00ba
            int r5 = r14.getScrollY()
            int r6 = r14.getScrollX()
            r14.p(r1, r6, r5, r13)
            int r6 = r14.getScrollY()
            int r7 = r6 - r5
            int r1 = r1 - r7
            r0[r2] = r11
            r6 = 0
            r8 = 0
            V.k r5 = r14.f7342z
            int[] r10 = r14.f7337t
            r11 = 1
            r9 = r1
            r12 = r0
            r5.d(r6, r7, r8, r9, r10, r11, r12)
            r0 = r0[r2]
            int r1 = r1 - r0
        L_0x00ba:
            if (r1 == 0) goto L_0x00f1
            int r0 = r14.getOverScrollMode()
            if (r0 == 0) goto L_0x00c6
            if (r0 != r2) goto L_0x00e9
            if (r13 <= 0) goto L_0x00e9
        L_0x00c6:
            if (r1 >= 0) goto L_0x00d9
            boolean r0 = r4.isFinished()
            if (r0 == 0) goto L_0x00e9
            android.widget.OverScroller r0 = r14.f7322d
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r4.onAbsorb(r0)
            goto L_0x00e9
        L_0x00d9:
            boolean r0 = r3.isFinished()
            if (r0 == 0) goto L_0x00e9
            android.widget.OverScroller r0 = r14.f7322d
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r3.onAbsorb(r0)
        L_0x00e9:
            android.widget.OverScroller r0 = r14.f7322d
            r0.abortAnimation()
            r14.w(r2)
        L_0x00f1:
            android.widget.OverScroller r0 = r14.f7322d
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x00fd
            r14.postInvalidateOnAnimation()
            goto L_0x0100
        L_0x00fd:
            r14.w(r2)
        L_0x0100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return bottom + (scrollY - max);
        }
        return bottom;
    }

    public final void d(View view, int i6, int i9, int i10, int i11, int i12, int[] iArr) {
        n(i11, i12, iArr);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent) || i(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean dispatchNestedFling(float f9, float f10, boolean z9) {
        return this.f7342z.a(f9, f10, z9);
    }

    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return this.f7342z.b(f9, f10);
    }

    public final boolean dispatchNestedPreScroll(int i6, int i9, int[] iArr, int[] iArr2) {
        return this.f7342z.c(i6, i9, 0, iArr, iArr2);
    }

    public final boolean dispatchNestedScroll(int i6, int i9, int i10, int i11, int[] iArr) {
        return this.f7342z.d(i6, i9, i10, i11, iArr, 0, (int[]) null);
    }

    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f7323e;
        int i9 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i6 = getPaddingLeft();
            } else {
                i6 = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate((float) i6, (float) min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f7324f;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i9 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i9 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    public final void e(View view, int i6, int i9, int i10, int i11, int i12) {
        n(i11, i12, (int[]) null);
    }

    public final boolean f(View view, View view2, int i6, int i9) {
        return (i6 & 2) != 0;
    }

    public final boolean g(int i6) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m(findNextFocus, maxScrollAmount, getHeight())) {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            s(maxScrollAmount, -1, (MotionEvent) null, 0, 1, true);
        } else {
            Rect rect = this.f7321c;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            s(h(rect), -1, (MotionEvent) null, 0, 1, true);
            findNextFocus.requestFocus(i6);
        }
        if (findFocus == null || !findFocus.isFocused() || m(findFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        U u9 = this.f7341y;
        return u9.f1586b | u9.f1585a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f7317A == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f7317A = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f7317A;
    }

    public final int h(Rect rect) {
        int i6;
        int i9;
        int i10;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i11 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i6 = i11 - verticalFadingEdgeLength;
        } else {
            i6 = i11;
        }
        int i12 = rect.bottom;
        if (i12 > i6 && rect.top > scrollY) {
            if (rect.height() > height) {
                i10 = rect.top - scrollY;
            } else {
                i10 = rect.bottom - i6;
            }
            return Math.min(i10, (childAt.getBottom() + layoutParams.bottomMargin) - i11);
        } else if (rect.top >= scrollY || i12 >= i6) {
            return 0;
        } else {
            if (rect.height() > height) {
                i9 = 0 - (i6 - rect.bottom);
            } else {
                i9 = 0 - (scrollY - rect.top);
            }
            return Math.max(i9, -getScrollY());
        }
    }

    public final boolean hasNestedScrollingParent() {
        return this.f7342z.f(0);
    }

    public final boolean i(KeyEvent keyEvent) {
        this.f7321c.setEmpty();
        int i6 = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19) {
                    if (keyCode != 20) {
                        if (keyCode == 62) {
                            if (keyEvent.isShiftPressed()) {
                                i6 = 33;
                            }
                            q(i6);
                            return false;
                        } else if (keyCode == 92) {
                            return k(33);
                        } else {
                            if (keyCode == 93) {
                                return k(130);
                            }
                            if (keyCode == 122) {
                                q(33);
                                return false;
                            } else if (keyCode != 123) {
                                return false;
                            } else {
                                q(130);
                                return false;
                            }
                        }
                    } else if (keyEvent.isAltPressed()) {
                        return k(130);
                    } else {
                        return g(130);
                    }
                } else if (keyEvent.isAltPressed()) {
                    return k(33);
                } else {
                    return g(33);
                }
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
        if (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) {
            return false;
        }
        return true;
    }

    public final boolean isNestedScrollingEnabled() {
        return this.f7342z.f5868d;
    }

    public final void j(int i6) {
        if (getChildCount() > 0) {
            this.f7322d.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.f7342z.g(2, 1);
            this.f7340w = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                g.a(this, Math.abs(this.f7322d.getCurrVelocity()));
            }
        }
    }

    public final boolean k(int i6) {
        boolean z9;
        int childCount;
        if (i6 == 130) {
            z9 = true;
        } else {
            z9 = false;
        }
        int height = getHeight();
        Rect rect = this.f7321c;
        rect.top = 0;
        rect.bottom = height;
        if (z9 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return r(i6, rect.top, rect.bottom);
    }

    public final boolean m(View view, int i6, int i9) {
        Rect rect = this.f7321c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.bottom + i6 < getScrollY() || rect.top - i6 > getScrollY() + i9) {
            return false;
        }
        return true;
    }

    public final void measureChild(View view, int i6, int i9) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final void measureChildWithMargins(View view, int i6, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(int i6, int i9, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f7342z.d(0, scrollY2, 0, i6 - scrollY2, (int[]) null, i9, iArr);
    }

    public final void o(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7336s) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f7326h = (int) motionEvent.getY(i6);
            this.f7336s = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f7330m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00de, code lost:
        if (r5 >= 0) goto L_0x00af;
     */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r27) {
        /*
            r26 = this;
            r7 = r26
            r8 = r27
            int r0 = r27.getAction()
            r1 = 8
            if (r0 != r1) goto L_0x034b
            boolean r0 = r7.f7329l
            if (r0 != 0) goto L_0x034b
            int r0 = r27.getSource()
            r12 = 2
            r0 = r0 & r12
            if (r0 != r12) goto L_0x001a
            r0 = 1
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            r13 = 0
            r14 = 4194304(0x400000, float:5.877472E-39)
            r15 = 26
            if (r0 == 0) goto L_0x0031
            r0 = 9
            float r1 = r8.getAxisValue(r0)
            float r2 = r27.getX()
            int r2 = (int) r2
            r4 = r2
            r6 = 9
            goto L_0x0048
        L_0x0031:
            int r0 = r27.getSource()
            r0 = r0 & r14
            if (r0 != r14) goto L_0x0045
            float r1 = r8.getAxisValue(r15)
            int r0 = r26.getWidth()
            int r0 = r0 / r12
            r4 = r0
            r6 = 26
            goto L_0x0048
        L_0x0045:
            r1 = 0
            r4 = 0
            r6 = 0
        L_0x0048:
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x034b
            float r0 = r26.getVerticalScrollFactorCompat()
            float r0 = r0 * r1
            int r0 = (int) r0
            int r1 = r27.getSource()
            r2 = 8194(0x2002, float:1.1482E-41)
            r1 = r1 & r2
            if (r1 != r2) goto L_0x005f
            r16 = 1
            goto L_0x0061
        L_0x005f:
            r16 = 0
        L_0x0061:
            int r1 = -r0
            r5 = 1
            r0 = r26
            r2 = r6
            r3 = r27
            r12 = r6
            r6 = r16
            r0.s(r1, r2, r3, r4, r5, r6)
            if (r12 == 0) goto L_0x0349
            V.g r0 = r7.f7318B
            r0.getClass()
            int r1 = r27.getSource()
            int r2 = r27.getDeviceId()
            int r3 = r0.f5847f
            int[] r4 = r0.f5849h
            r6 = 34
            if (r3 != r1) goto L_0x0092
            int r3 = r0.f5848g
            if (r3 != r2) goto L_0x0092
            int r3 = r0.f5846e
            if (r3 == r12) goto L_0x008e
            goto L_0x0092
        L_0x008e:
            r1 = 0
            r11 = 0
            goto L_0x0148
        L_0x0092:
            android.content.Context r3 = r0.f5842a
            android.view.ViewConfiguration r9 = android.view.ViewConfiguration.get(r3)
            int r13 = r27.getDeviceId()
            int r5 = r27.getSource()
            int r10 = android.os.Build.VERSION.SDK_INT
            java.lang.String r11 = "android"
            java.lang.String r15 = "dimen"
            r14 = -1
            if (r10 < r6) goto L_0x00b1
            java.lang.reflect.Method r21 = V.L.f5792a
            int r5 = V.C0212w.g(r9, r13, r12, r5)
        L_0x00af:
            r6 = 0
            goto L_0x00ea
        L_0x00b1:
            java.lang.reflect.Method r21 = V.L.f5792a
            android.view.InputDevice r13 = android.view.InputDevice.getDevice(r13)
            if (r13 == 0) goto L_0x00e6
            android.view.InputDevice$MotionRange r13 = r13.getMotionRange(r12, r5)
            if (r13 == 0) goto L_0x00e6
            android.content.res.Resources r13 = r3.getResources()
            r6 = 4194304(0x400000, float:5.877472E-39)
            if (r5 != r6) goto L_0x00d2
            r5 = 26
            if (r12 != r5) goto L_0x00d2
            java.lang.String r5 = "config_viewMinRotaryEncoderFlingVelocity"
            int r5 = r13.getIdentifier(r5, r15, r11)
            goto L_0x00d3
        L_0x00d2:
            r5 = -1
        L_0x00d3:
            java.util.Objects.requireNonNull(r9)
            if (r5 == r14) goto L_0x00e1
            if (r5 == 0) goto L_0x00e6
            int r5 = r13.getDimensionPixelSize(r5)
            if (r5 >= 0) goto L_0x00af
            goto L_0x00e6
        L_0x00e1:
            int r5 = r9.getScaledMinimumFlingVelocity()
            goto L_0x00af
        L_0x00e6:
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x00af
        L_0x00ea:
            r4[r6] = r5
            int r5 = r27.getDeviceId()
            int r6 = r27.getSource()
            r13 = 34
            if (r10 < r13) goto L_0x00fe
            int r3 = V.C0212w.f(r9, r5, r12, r6)
        L_0x00fc:
            r5 = 1
            goto L_0x013e
        L_0x00fe:
            android.view.InputDevice r5 = android.view.InputDevice.getDevice(r5)
            if (r5 == 0) goto L_0x010c
            android.view.InputDevice$MotionRange r5 = r5.getMotionRange(r12, r6)
            if (r5 == 0) goto L_0x010c
            r5 = 1
            goto L_0x010d
        L_0x010c:
            r5 = 0
        L_0x010d:
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != 0) goto L_0x0114
        L_0x0111:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x00fc
        L_0x0114:
            android.content.res.Resources r3 = r3.getResources()
            r5 = 4194304(0x400000, float:5.877472E-39)
            if (r6 != r5) goto L_0x0127
            r5 = 26
            if (r12 != r5) goto L_0x0127
            java.lang.String r5 = "config_viewMaxRotaryEncoderFlingVelocity"
            int r5 = r3.getIdentifier(r5, r15, r11)
            goto L_0x0128
        L_0x0127:
            r5 = -1
        L_0x0128:
            java.util.Objects.requireNonNull(r9)
            if (r5 == r14) goto L_0x0139
            if (r5 == 0) goto L_0x0111
            int r3 = r3.getDimensionPixelSize(r5)
            if (r3 >= 0) goto L_0x0136
            goto L_0x0137
        L_0x0136:
            r10 = r3
        L_0x0137:
            r3 = r10
            goto L_0x00fc
        L_0x0139:
            int r3 = r9.getScaledMaximumFlingVelocity()
            goto L_0x00fc
        L_0x013e:
            r4[r5] = r3
            r0.f5847f = r1
            r0.f5848g = r2
            r0.f5846e = r12
            r1 = 0
            r11 = 1
        L_0x0148:
            r2 = r4[r1]
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L_0x015b
            android.view.VelocityTracker r1 = r0.f5844c
            if (r1 == 0) goto L_0x0349
            r1.recycle()
            r1 = 0
            r0.f5844c = r1
            goto L_0x0349
        L_0x015b:
            android.view.VelocityTracker r1 = r0.f5844c
            if (r1 != 0) goto L_0x0165
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r0.f5844c = r1
        L_0x0165:
            android.view.VelocityTracker r1 = r0.f5844c
            java.util.Map r2 = V.C0213x.f5886a
            r1.addMovement(r8)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 < r3) goto L_0x0173
            goto L_0x01ce
        L_0x0173:
            int r2 = r27.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            if (r2 != r3) goto L_0x01ce
            java.util.Map r2 = V.C0213x.f5886a
            boolean r3 = r2.containsKey(r1)
            if (r3 != 0) goto L_0x018b
            V.y r3 = new V.y
            r3.<init>()
            r2.put(r1, r3)
        L_0x018b:
            java.lang.Object r2 = r2.get(r1)
            V.y r2 = (V.C0214y) r2
            r2.getClass()
            long r5 = r27.getEventTime()
            int r3 = r2.f5890d
            long[] r9 = r2.f5888b
            if (r3 == 0) goto L_0x01b0
            int r3 = r2.f5891e
            r13 = r9[r3]
            long r13 = r5 - r13
            r22 = 40
            int r3 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r3 <= 0) goto L_0x01b0
            r3 = 0
            r2.f5890d = r3
            r3 = 0
            r2.f5889c = r3
        L_0x01b0:
            int r3 = r2.f5891e
            r10 = 1
            int r3 = r3 + r10
            r13 = 20
            int r3 = r3 % r13
            r2.f5891e = r3
            int r14 = r2.f5890d
            if (r14 == r13) goto L_0x01c0
            int r14 = r14 + r10
            r2.f5890d = r14
        L_0x01c0:
            r10 = 26
            float r8 = r8.getAxisValue(r10)
            float[] r10 = r2.f5887a
            r10[r3] = r8
            int r2 = r2.f5891e
            r9[r2] = r5
        L_0x01ce:
            r2 = 1000(0x3e8, float:1.401E-42)
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r1.computeCurrentVelocity(r2, r3)
            java.util.Map r5 = V.C0213x.f5886a
            java.lang.Object r5 = r5.get(r1)
            V.y r5 = (V.C0214y) r5
            if (r5 == 0) goto L_0x02c7
            int r6 = r5.f5890d
            r8 = 2
            if (r6 >= r8) goto L_0x01ea
        L_0x01e5:
            r2 = 0
        L_0x01e6:
            r3 = 1000(0x3e8, float:1.401E-42)
            goto L_0x029e
        L_0x01ea:
            int r8 = r5.f5891e
            r9 = 20
            int r10 = r8 + 20
            r13 = 1
            int r6 = r6 - r13
            int r10 = r10 - r6
            int r10 = r10 % r9
            long[] r6 = r5.f5888b
            r8 = r6[r8]
        L_0x01f8:
            r13 = r6[r10]
            long r22 = r8 - r13
            r24 = 100
            int r15 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r15 <= 0) goto L_0x020e
            int r13 = r5.f5890d
            r15 = 1
            int r13 = r13 - r15
            r5.f5890d = r13
            int r10 = r10 + r15
            r16 = 20
            int r10 = r10 % 20
            goto L_0x01f8
        L_0x020e:
            r15 = 1
            r16 = 20
            int r8 = r5.f5890d
            r9 = 2
            if (r8 >= r9) goto L_0x0217
            goto L_0x01e5
        L_0x0217:
            float[] r3 = r5.f5887a
            if (r8 != r9) goto L_0x022c
            int r10 = r10 + r15
            int r10 = r10 % 20
            r8 = r6[r10]
            int r6 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x0225
            goto L_0x01e5
        L_0x0225:
            r3 = r3[r10]
            long r8 = r8 - r13
            float r6 = (float) r8
            float r3 = r3 / r6
            r2 = r3
            goto L_0x01e6
        L_0x022c:
            r8 = 0
            r9 = 0
            r13 = 0
        L_0x022f:
            int r14 = r5.f5890d
            r15 = 1
            int r14 = r14 - r15
            r17 = 1073741824(0x40000000, float:2.0)
            r18 = 1065353216(0x3f800000, float:1.0)
            r20 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r9 >= r14) goto L_0x0287
            int r14 = r9 + r10
            r16 = 20
            int r19 = r14 % 20
            r22 = r6[r19]
            int r14 = r14 + r15
            int r14 = r14 % 20
            r24 = r6[r14]
            int r19 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r19 != 0) goto L_0x0250
            r25 = r3
            r3 = 1
            goto L_0x0281
        L_0x0250:
            int r13 = r13 + r15
            r15 = 0
            int r24 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r24 >= 0) goto L_0x0258
            r18 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x0258:
            float r15 = java.lang.Math.abs(r8)
            float r15 = r15 * r17
            r25 = r3
            double r2 = (double) r15
            double r2 = java.lang.Math.sqrt(r2)
            float r2 = (float) r2
            float r18 = r18 * r2
            r2 = r25[r14]
            r14 = r6[r14]
            long r14 = r14 - r22
            float r3 = (float) r14
            float r2 = r2 / r3
            float r3 = r2 - r18
            float r2 = java.lang.Math.abs(r2)
            float r2 = r2 * r3
            float r2 = r2 + r8
            r3 = 1
            if (r13 != r3) goto L_0x0280
            r8 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 * r8
        L_0x0280:
            r8 = r2
        L_0x0281:
            int r9 = r9 + r3
            r3 = r25
            r2 = 1000(0x3e8, float:1.401E-42)
            goto L_0x022f
        L_0x0287:
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x028e
            r18 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x028e:
            float r2 = java.lang.Math.abs(r8)
            float r2 = r2 * r17
            double r2 = (double) r2
            double r2 = java.lang.Math.sqrt(r2)
            float r2 = (float) r2
            float r2 = r2 * r18
            goto L_0x01e6
        L_0x029e:
            float r3 = (float) r3
            float r2 = r2 * r3
            r5.f5889c = r2
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r6 = java.lang.Math.abs(r3)
            float r6 = -r6
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 >= 0) goto L_0x02b7
            float r2 = java.lang.Math.abs(r3)
            float r2 = -r2
            r5.f5889c = r2
            goto L_0x02c7
        L_0x02b7:
            float r2 = r5.f5889c
            float r6 = java.lang.Math.abs(r3)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 <= 0) goto L_0x02c7
            float r2 = java.lang.Math.abs(r3)
            r5.f5889c = r2
        L_0x02c7:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 < r3) goto L_0x02d2
            float r1 = V.C0212w.b(r1, r12)
            goto L_0x02f4
        L_0x02d2:
            if (r12 != 0) goto L_0x02d9
            float r1 = r1.getXVelocity()
            goto L_0x02f4
        L_0x02d9:
            r2 = 1
            if (r12 != r2) goto L_0x02e1
            float r1 = r1.getYVelocity()
            goto L_0x02f4
        L_0x02e1:
            java.util.Map r2 = V.C0213x.f5886a
            java.lang.Object r1 = r2.get(r1)
            V.y r1 = (V.C0214y) r1
            if (r1 == 0) goto L_0x02f3
            r2 = 26
            if (r12 == r2) goto L_0x02f0
            goto L_0x02f3
        L_0x02f0:
            float r1 = r1.f5889c
            goto L_0x02f4
        L_0x02f3:
            r1 = 0
        L_0x02f4:
            L8.h r2 = r0.f5843b
            java.lang.Object r2 = r2.f3856b
            androidx.core.widget.NestedScrollView r2 = (androidx.core.widget.NestedScrollView) r2
            float r3 = r2.getVerticalScrollFactorCompat()
            float r3 = -r3
            float r1 = r1 * r3
            float r3 = java.lang.Math.signum(r1)
            if (r11 != 0) goto L_0x0316
            float r5 = r0.f5845d
            float r5 = java.lang.Math.signum(r5)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x031b
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x031b
        L_0x0316:
            android.widget.OverScroller r3 = r2.f7322d
            r3.abortAnimation()
        L_0x031b:
            float r3 = java.lang.Math.abs(r1)
            r5 = 0
            r5 = r4[r5]
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0328
            goto L_0x0349
        L_0x0328:
            r3 = 1
            r4 = r4[r3]
            int r3 = -r4
            float r3 = (float) r3
            float r4 = (float) r4
            float r1 = java.lang.Math.min(r1, r4)
            float r1 = java.lang.Math.max(r3, r1)
            r3 = 0
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 != 0) goto L_0x033d
            r13 = 0
            goto L_0x0347
        L_0x033d:
            android.widget.OverScroller r3 = r2.f7322d
            r3.abortAnimation()
            int r3 = (int) r1
            r2.j(r3)
            r13 = r1
        L_0x0347:
            r0.f5845d = r13
        L_0x0349:
            r0 = 1
            return r0
        L_0x034b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        int action = motionEvent.getAction();
        boolean z9 = true;
        if (action == 2 && this.f7329l) {
            return true;
        }
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    int i9 = this.f7336s;
                    if (!(i9 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i9)) == -1)) {
                        int y8 = (int) motionEvent.getY(findPointerIndex);
                        if (Math.abs(y8 - this.f7326h) > this.f7333p && (2 & getNestedScrollAxes()) == 0) {
                            this.f7329l = true;
                            this.f7326h = y8;
                            if (this.f7330m == null) {
                                this.f7330m = VelocityTracker.obtain();
                            }
                            this.f7330m.addMovement(motionEvent);
                            this.f7339v = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 6) {
                        o(motionEvent);
                    }
                }
            }
            this.f7329l = false;
            this.f7336s = -1;
            VelocityTracker velocityTracker = this.f7330m;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7330m = null;
            }
            if (this.f7322d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else {
            int y9 = (int) motionEvent.getY();
            int x9 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y9 >= childAt.getTop() - scrollY && y9 < childAt.getBottom() - scrollY && x9 >= childAt.getLeft() && x9 < childAt.getRight()) {
                    this.f7326h = y9;
                    this.f7336s = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f7330m;
                    if (velocityTracker2 == null) {
                        this.f7330m = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f7330m.addMovement(motionEvent);
                    this.f7322d.computeScrollOffset();
                    if (!v(motionEvent) && this.f7322d.isFinished()) {
                        z9 = false;
                    }
                    this.f7329l = z9;
                    this.f7342z.g(2, 0);
                }
            }
            if (!v(motionEvent) && this.f7322d.isFinished()) {
                z9 = false;
            }
            this.f7329l = z9;
            VelocityTracker velocityTracker3 = this.f7330m;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f7330m = null;
            }
        }
        return this.f7329l;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int i12;
        super.onLayout(z9, i6, i9, i10, i11);
        int i13 = 0;
        this.f7327i = false;
        View view = this.f7328k;
        if (view != null && l(view, this)) {
            View view2 = this.f7328k;
            Rect rect = this.f7321c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h5 = h(rect);
            if (h5 != 0) {
                scrollBy(0, h5);
            }
        }
        this.f7328k = null;
        if (!this.j) {
            if (this.x != null) {
                scrollTo(getScrollX(), this.x.f6429a);
                this.x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i12 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i12 = 0;
            }
            int paddingTop = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i12 && scrollY >= 0) {
                i13 = paddingTop + scrollY > i12 ? i12 - paddingTop : scrollY;
            }
            if (i13 != scrollY) {
                scrollTo(getScrollX(), i13);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.j = true;
    }

    public final void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
        if (this.f7331n && View.MeasureSpec.getMode(i9) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    public final boolean onNestedFling(View view, float f9, float f10, boolean z9) {
        if (z9) {
            return false;
        }
        dispatchNestedFling(0.0f, f10, true);
        j((int) f10);
        return true;
    }

    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return this.f7342z.b(f9, f10);
    }

    public final void onNestedPreScroll(View view, int i6, int i9, int[] iArr) {
        this.f7342z.c(i6, i9, 0, iArr, (int[]) null);
    }

    public final void onNestedScroll(View view, int i6, int i9, int i10, int i11) {
        n(i11, 0, (int[]) null);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        a(view, view2, i6, 0);
    }

    public final void onOverScrolled(int i6, int i9, boolean z9, boolean z10) {
        super.scrollTo(i6, i9);
    }

    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        View view;
        if (i6 == 2) {
            i6 = 130;
        } else if (i6 == 1) {
            i6 = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, (View) null, i6);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i6);
        }
        if (view != null && m(view, 0, getHeight())) {
            return view.requestFocus(i6, rect);
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        this.x = iVar;
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, Y.i] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f6429a = getScrollY();
        return baseSavedState;
    }

    public final void onScrollChanged(int i6, int i9, int i10, int i11) {
        super.onScrollChanged(i6, i9, i10, i11);
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && m(findFocus, 0, i11)) {
            Rect rect = this.f7321c;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            int h5 = h(rect);
            if (h5 == 0) {
                return;
            }
            if (this.f7332o) {
                u(0, h5, false);
            } else {
                scrollBy(0, h5);
            }
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        return f(view, view2, i6, 0);
    }

    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0133  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            r20 = this;
            r7 = r20
            r3 = r21
            android.view.VelocityTracker r0 = r7.f7330m
            if (r0 != 0) goto L_0x000e
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r7.f7330m = r0
        L_0x000e:
            int r0 = r21.getActionMasked()
            r1 = 0
            if (r0 != 0) goto L_0x0017
            r7.f7339v = r1
        L_0x0017:
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r21)
            int r2 = r7.f7339v
            float r2 = (float) r2
            r4 = 0
            r8.offsetLocation(r4, r2)
            V.k r2 = r7.f7342z
            r9 = 1
            r5 = 2
            if (r0 == 0) goto L_0x01db
            android.widget.EdgeEffect r6 = r7.f7324f
            android.widget.EdgeEffect r10 = r7.f7323e
            r11 = 0
            r12 = -1
            if (r0 == r9) goto L_0x014d
            if (r0 == r5) goto L_0x00a5
            r2 = 3
            if (r0 == r2) goto L_0x0062
            r1 = 5
            if (r0 == r1) goto L_0x004f
            r1 = 6
            if (r0 == r1) goto L_0x003d
            goto L_0x020f
        L_0x003d:
            r20.o(r21)
            int r0 = r7.f7336s
            int r0 = r3.findPointerIndex(r0)
            float r0 = r3.getY(r0)
            int r0 = (int) r0
            r7.f7326h = r0
            goto L_0x020f
        L_0x004f:
            int r0 = r21.getActionIndex()
            float r1 = r3.getY(r0)
            int r1 = (int) r1
            r7.f7326h = r1
            int r0 = r3.getPointerId(r0)
            r7.f7336s = r0
            goto L_0x020f
        L_0x0062:
            boolean r0 = r7.f7329l
            if (r0 == 0) goto L_0x0089
            int r0 = r20.getChildCount()
            if (r0 <= 0) goto L_0x0089
            android.widget.OverScroller r13 = r7.f7322d
            int r14 = r20.getScrollX()
            int r15 = r20.getScrollY()
            int r19 = r20.getScrollRange()
            r16 = 0
            r17 = 0
            r18 = 0
            boolean r0 = r13.springBack(r14, r15, r16, r17, r18, r19)
            if (r0 == 0) goto L_0x0089
            r20.postInvalidateOnAnimation()
        L_0x0089:
            r7.f7336s = r12
            r7.f7329l = r1
            android.view.VelocityTracker r0 = r7.f7330m
            if (r0 == 0) goto L_0x0096
            r0.recycle()
            r7.f7330m = r11
        L_0x0096:
            r7.w(r1)
            android.widget.EdgeEffect r0 = r7.f7323e
            r0.onRelease()
            android.widget.EdgeEffect r0 = r7.f7324f
            r0.onRelease()
            goto L_0x020f
        L_0x00a5:
            int r0 = r7.f7336s
            int r0 = r3.findPointerIndex(r0)
            if (r0 != r12) goto L_0x00af
            goto L_0x020f
        L_0x00af:
            float r1 = r3.getY(r0)
            int r11 = (int) r1
            int r1 = r7.f7326h
            int r1 = r1 - r11
            float r2 = r3.getX(r0)
            int r5 = r20.getWidth()
            float r5 = (float) r5
            float r2 = r2 / r5
            float r5 = (float) r1
            int r12 = r20.getHeight()
            float r12 = (float) r12
            float r5 = r5 / r12
            float r12 = com.bumptech.glide.c.g(r10)
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L_0x00e3
            float r5 = -r5
            float r2 = com.bumptech.glide.c.j(r10, r5, r2)
            float r2 = -r2
            float r5 = com.bumptech.glide.c.g(r10)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x00e1
            r10.onRelease()
        L_0x00e1:
            r4 = r2
            goto L_0x00fe
        L_0x00e3:
            float r10 = com.bumptech.glide.c.g(r6)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L_0x00fe
            r10 = 1065353216(0x3f800000, float:1.0)
            float r10 = r10 - r2
            float r2 = com.bumptech.glide.c.j(r6, r5, r10)
            float r5 = com.bumptech.glide.c.g(r6)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x00e1
            r6.onRelease()
            goto L_0x00e1
        L_0x00fe:
            int r2 = r20.getHeight()
            float r2 = (float) r2
            float r4 = r4 * r2
            int r2 = java.lang.Math.round(r4)
            if (r2 == 0) goto L_0x010e
            r20.invalidate()
        L_0x010e:
            int r1 = r1 - r2
            boolean r2 = r7.f7329l
            if (r2 != 0) goto L_0x012f
            int r2 = java.lang.Math.abs(r1)
            int r4 = r7.f7333p
            if (r2 <= r4) goto L_0x012f
            android.view.ViewParent r2 = r20.getParent()
            if (r2 == 0) goto L_0x0124
            r2.requestDisallowInterceptTouchEvent(r9)
        L_0x0124:
            r7.f7329l = r9
            if (r1 <= 0) goto L_0x012c
            int r2 = r7.f7333p
            int r1 = r1 - r2
            goto L_0x012f
        L_0x012c:
            int r2 = r7.f7333p
            int r1 = r1 + r2
        L_0x012f:
            boolean r2 = r7.f7329l
            if (r2 == 0) goto L_0x020f
            float r0 = r3.getX(r0)
            int r4 = (int) r0
            r6 = 0
            r2 = 1
            r5 = 0
            r0 = r20
            r3 = r21
            int r0 = r0.s(r1, r2, r3, r4, r5, r6)
            int r11 = r11 - r0
            r7.f7326h = r11
            int r1 = r7.f7339v
            int r1 = r1 + r0
            r7.f7339v = r1
            goto L_0x020f
        L_0x014d:
            android.view.VelocityTracker r0 = r7.f7330m
            int r3 = r7.f7335r
            float r3 = (float) r3
            r5 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r5, r3)
            int r3 = r7.f7336s
            float r0 = r0.getYVelocity(r3)
            int r0 = (int) r0
            int r3 = java.lang.Math.abs(r0)
            int r5 = r7.f7334q
            if (r3 < r5) goto L_0x01a3
            float r3 = com.bumptech.glide.c.g(r10)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x017d
            boolean r2 = r7.t(r10, r0)
            if (r2 == 0) goto L_0x0178
            r10.onAbsorb(r0)
            goto L_0x01c0
        L_0x0178:
            int r0 = -r0
            r7.j(r0)
            goto L_0x01c0
        L_0x017d:
            float r3 = com.bumptech.glide.c.g(r6)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x0194
            int r0 = -r0
            boolean r2 = r7.t(r6, r0)
            if (r2 == 0) goto L_0x0190
            r6.onAbsorb(r0)
            goto L_0x01c0
        L_0x0190:
            r7.j(r0)
            goto L_0x01c0
        L_0x0194:
            int r0 = -r0
            float r3 = (float) r0
            boolean r2 = r2.b(r4, r3)
            if (r2 != 0) goto L_0x01c0
            r7.dispatchNestedFling(r4, r3, r9)
            r7.j(r0)
            goto L_0x01c0
        L_0x01a3:
            android.widget.OverScroller r13 = r7.f7322d
            int r14 = r20.getScrollX()
            int r15 = r20.getScrollY()
            int r19 = r20.getScrollRange()
            r16 = 0
            r17 = 0
            r18 = 0
            boolean r0 = r13.springBack(r14, r15, r16, r17, r18, r19)
            if (r0 == 0) goto L_0x01c0
            r20.postInvalidateOnAnimation()
        L_0x01c0:
            r7.f7336s = r12
            r7.f7329l = r1
            android.view.VelocityTracker r0 = r7.f7330m
            if (r0 == 0) goto L_0x01cd
            r0.recycle()
            r7.f7330m = r11
        L_0x01cd:
            r7.w(r1)
            android.widget.EdgeEffect r0 = r7.f7323e
            r0.onRelease()
            android.widget.EdgeEffect r0 = r7.f7324f
            r0.onRelease()
            goto L_0x020f
        L_0x01db:
            int r0 = r20.getChildCount()
            if (r0 != 0) goto L_0x01e2
            return r1
        L_0x01e2:
            boolean r0 = r7.f7329l
            if (r0 == 0) goto L_0x01ef
            android.view.ViewParent r0 = r20.getParent()
            if (r0 == 0) goto L_0x01ef
            r0.requestDisallowInterceptTouchEvent(r9)
        L_0x01ef:
            android.widget.OverScroller r0 = r7.f7322d
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01ff
            android.widget.OverScroller r0 = r7.f7322d
            r0.abortAnimation()
            r7.w(r9)
        L_0x01ff:
            float r0 = r21.getY()
            int r0 = (int) r0
            int r3 = r3.getPointerId(r1)
            r7.f7326h = r0
            r7.f7336s = r3
            r2.g(r5, r1)
        L_0x020f:
            android.view.VelocityTracker r0 = r7.f7330m
            if (r0 == 0) goto L_0x0216
            r0.addMovement(r8)
        L_0x0216:
            r8.recycle()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean p(int i6, int i9, int i10, int i11) {
        boolean z9;
        boolean z10;
        int overScrollMode = getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i12 = i10 + i6;
        if (i9 <= 0 && i9 >= 0) {
            z9 = false;
        } else {
            i9 = 0;
            z9 = true;
        }
        if (i12 > i11) {
            z10 = true;
        } else if (i12 < 0) {
            z10 = true;
            i11 = 0;
        } else {
            i11 = i12;
            z10 = false;
        }
        if (z10 && !this.f7342z.f(1)) {
            this.f7322d.springBack(i9, i11, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i9, i11);
        if (z9 || z10) {
            return true;
        }
        return false;
    }

    public final void q(int i6) {
        boolean z9;
        if (i6 == 130) {
            z9 = true;
        } else {
            z9 = false;
        }
        int height = getHeight();
        Rect rect = this.f7321c;
        if (z9) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i9 = rect.top;
        int i10 = height + i9;
        rect.bottom = i10;
        r(i6, i9, i10);
    }

    public final boolean r(int i6, int i9, int i10) {
        boolean z9;
        View view;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12 = i6;
        int i13 = i9;
        int i14 = i10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i15 = height + scrollY;
        if (i12 == 33) {
            z9 = true;
        } else {
            z9 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view2 = null;
        boolean z13 = false;
        for (int i16 = 0; i16 < size; i16++) {
            View view3 = focusables.get(i16);
            int top = view3.getTop();
            int bottom = view3.getBottom();
            if (i13 < bottom && top < i14) {
                if (i13 >= top || bottom >= i14) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (view2 == null) {
                    view2 = view3;
                    z13 = z11;
                } else {
                    if ((!z9 || top >= view2.getTop()) && (z9 || bottom <= view2.getBottom())) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z13) {
                        if (z11) {
                            if (!z12) {
                            }
                        }
                    } else if (z11) {
                        view2 = view3;
                        z13 = true;
                    } else if (!z12) {
                    }
                    view2 = view3;
                }
            }
        }
        if (view2 == null) {
            view = this;
        } else {
            view = view2;
        }
        if (i13 < scrollY || i14 > i15) {
            if (z9) {
                i11 = i13 - scrollY;
            } else {
                i11 = i14 - i15;
            }
            s(i11, -1, (MotionEvent) null, 0, 1, true);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i12);
        }
        return z10;
    }

    public final void requestChildFocus(View view, View view2) {
        if (!this.f7327i) {
            Rect rect = this.f7321c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int h5 = h(rect);
            if (h5 != 0) {
                scrollBy(0, h5);
            }
        } else {
            this.f7328k = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        boolean z10;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int h5 = h(rect);
        if (h5 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (z9) {
                scrollBy(0, h5);
            } else {
                u(0, h5, false);
            }
        }
        return z10;
    }

    public final void requestDisallowInterceptTouchEvent(boolean z9) {
        VelocityTracker velocityTracker;
        if (z9 && (velocityTracker = this.f7330m) != null) {
            velocityTracker.recycle();
            this.f7330m = null;
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    public final void requestLayout() {
        this.f7327i = true;
        super.requestLayout();
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0131  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int s(int r22, int r23, android.view.MotionEvent r24, int r25, int r26, boolean r27) {
        /*
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r25
            r11 = r26
            V.k r9 = r0.f7342z
            r12 = 1
            if (r11 != r12) goto L_0x0011
            r3 = 2
            r9.g(r3, r11)
        L_0x0011:
            int[] r7 = r0.f7338u
            int[] r8 = r0.f7337t
            V.k r3 = r0.f7342z
            r4 = 0
            r5 = r22
            r6 = r26
            boolean r3 = r3.c(r4, r5, r6, r7, r8)
            r13 = 0
            int[] r14 = r0.f7338u
            int[] r15 = r0.f7337t
            if (r3 == 0) goto L_0x0031
            r3 = r14[r12]
            int r3 = r22 - r3
            r4 = r15[r12]
            r10 = r3
            r16 = r4
            goto L_0x0035
        L_0x0031:
            r10 = r22
            r16 = 0
        L_0x0035:
            int r8 = r21.getScrollY()
            int r7 = r21.getScrollRange()
            int r3 = r21.getOverScrollMode()
            if (r3 == 0) goto L_0x004b
            if (r3 != r12) goto L_0x0050
            int r3 = r21.getScrollRange()
            if (r3 <= 0) goto L_0x0050
        L_0x004b:
            if (r27 != 0) goto L_0x0050
            r17 = 1
            goto L_0x0052
        L_0x0050:
            r17 = 0
        L_0x0052:
            boolean r3 = r0.p(r10, r13, r8, r7)
            if (r3 == 0) goto L_0x0061
            boolean r3 = r9.f(r11)
            if (r3 != 0) goto L_0x0061
            r18 = 1
            goto L_0x0063
        L_0x0061:
            r18 = 0
        L_0x0063:
            int r3 = r21.getScrollY()
            int r5 = r3 - r8
            if (r24 == 0) goto L_0x007e
            if (r5 == 0) goto L_0x007e
            V.t r3 = r21.getScrollFeedbackProvider()
            int r4 = r24.getDeviceId()
            int r6 = r24.getSource()
            V.s r3 = r3.f5880a
            r3.d(r4, r6, r1, r5)
        L_0x007e:
            int r9 = r10 - r5
            r14[r12] = r13
            r4 = 0
            r6 = 0
            V.k r3 = r0.f7342z
            int[] r13 = r0.f7337t
            r19 = r7
            r7 = r9
            r20 = r8
            r8 = r13
            r9 = r26
            r13 = r10
            r10 = r14
            r3.d(r4, r5, r6, r7, r8, r9, r10)
            r3 = r15[r12]
            int r16 = r16 + r3
            r3 = r14[r12]
            int r10 = r13 - r3
            int r8 = r20 + r10
            android.widget.EdgeEffect r3 = r0.f7324f
            android.widget.EdgeEffect r4 = r0.f7323e
            if (r8 >= 0) goto L_0x00d7
            if (r17 == 0) goto L_0x00d5
            int r5 = -r10
            float r5 = (float) r5
            int r6 = r21.getHeight()
            float r6 = (float) r6
            float r5 = r5 / r6
            float r2 = (float) r2
            int r6 = r21.getWidth()
            float r6 = (float) r6
            float r2 = r2 / r6
            com.bumptech.glide.c.j(r4, r5, r2)
            if (r24 == 0) goto L_0x00cc
            V.t r2 = r21.getScrollFeedbackProvider()
            int r5 = r24.getDeviceId()
            int r6 = r24.getSource()
            V.s r2 = r2.f5880a
            r2.b(r5, r6, r12, r1)
        L_0x00cc:
            boolean r1 = r3.isFinished()
            if (r1 != 0) goto L_0x00d5
            r3.onRelease()
        L_0x00d5:
            r7 = 0
            goto L_0x0110
        L_0x00d7:
            r5 = r19
            if (r8 <= r5) goto L_0x00d5
            if (r17 == 0) goto L_0x00d5
            float r5 = (float) r10
            int r6 = r21.getHeight()
            float r6 = (float) r6
            float r5 = r5 / r6
            float r2 = (float) r2
            int r6 = r21.getWidth()
            float r6 = (float) r6
            float r2 = r2 / r6
            r6 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 - r2
            com.bumptech.glide.c.j(r3, r5, r6)
            if (r24 == 0) goto L_0x0106
            V.t r2 = r21.getScrollFeedbackProvider()
            int r5 = r24.getDeviceId()
            int r6 = r24.getSource()
            V.s r2 = r2.f5880a
            r7 = 0
            r2.b(r5, r6, r7, r1)
            goto L_0x0107
        L_0x0106:
            r7 = 0
        L_0x0107:
            boolean r1 = r4.isFinished()
            if (r1 != 0) goto L_0x0110
            r4.onRelease()
        L_0x0110:
            boolean r1 = r4.isFinished()
            if (r1 == 0) goto L_0x0120
            boolean r1 = r3.isFinished()
            if (r1 != 0) goto L_0x011d
            goto L_0x0120
        L_0x011d:
            r13 = r18
            goto L_0x0124
        L_0x0120:
            r21.postInvalidateOnAnimation()
            r13 = 0
        L_0x0124:
            if (r13 == 0) goto L_0x012f
            if (r11 != 0) goto L_0x012f
            android.view.VelocityTracker r1 = r0.f7330m
            if (r1 == 0) goto L_0x012f
            r1.clear()
        L_0x012f:
            if (r11 != r12) goto L_0x013a
            r0.w(r11)
            r4.onRelease()
            r3.onRelease()
        L_0x013a:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.s(int, int, android.view.MotionEvent, int, int, boolean):int");
    }

    public final void scrollTo(int i6, int i9) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i6 < 0) {
                i6 = 0;
            } else if (width + i6 > width2) {
                i6 = width2 - width;
            }
            if (height >= height2 || i9 < 0) {
                i9 = 0;
            } else if (height + i9 > height2) {
                i9 = height2 - height;
            }
            if (i6 != getScrollX() || i9 != getScrollY()) {
                super.scrollTo(i6, i9);
            }
        }
    }

    public void setFillViewport(boolean z9) {
        if (z9 != this.f7331n) {
            this.f7331n = z9;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z9) {
        C0201k kVar = this.f7342z;
        if (kVar.f5868d) {
            ViewCompat.t0(kVar.f5867c);
        }
        kVar.f5868d = z9;
    }

    public void setSmoothScrollingEnabled(boolean z9) {
        this.f7332o = z9;
    }

    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean startNestedScroll(int i6) {
        return this.f7342z.g(i6, 0);
    }

    public final void stopNestedScroll() {
        w(0);
    }

    public final boolean t(EdgeEffect edgeEffect, int i6) {
        if (i6 > 0) {
            return true;
        }
        float g5 = c.g(edgeEffect) * ((float) getHeight());
        float f9 = this.f7319a * 0.015f;
        double log = Math.log((double) ((((float) Math.abs(-i6)) * 0.35f) / f9));
        double d9 = (double) f7314C;
        if (((float) (Math.exp((d9 / (d9 - 1.0d)) * log) * ((double) f9))) < g5) {
            return true;
        }
        return false;
    }

    public final void u(int i6, int i9, boolean z9) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f7320b > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f7322d;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i9 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, 250);
                if (z9) {
                    this.f7342z.g(2, 1);
                } else {
                    w(1);
                }
                this.f7340w = getScrollY();
                postInvalidateOnAnimation();
            } else {
                if (!this.f7322d.isFinished()) {
                    this.f7322d.abortAnimation();
                    w(1);
                }
                scrollBy(i6, i9);
            }
            this.f7320b = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z9;
        EdgeEffect edgeEffect = this.f7323e;
        if (c.g(edgeEffect) != 0.0f) {
            c.j(edgeEffect, 0.0f, motionEvent.getX() / ((float) getWidth()));
            z9 = true;
        } else {
            z9 = false;
        }
        EdgeEffect edgeEffect2 = this.f7324f;
        if (c.g(edgeEffect2) == 0.0f) {
            return z9;
        }
        c.j(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    public final void w(int i6) {
        this.f7342z.h(i6);
    }

    public final void addView(View view, int i6) {
        if (getChildCount() <= 0) {
            super.addView(view, i6);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i6, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(Y.h hVar) {
    }
}
