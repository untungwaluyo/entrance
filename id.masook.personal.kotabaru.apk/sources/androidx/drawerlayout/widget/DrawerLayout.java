package androidx.drawerlayout.widget;

import K.e;
import M.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import b0.C0330b;
import c0.d;
import com.google.android.material.datepicker.h;
import g6.C1006w;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import k0.C1319a;
import l0.C1383b;
import l0.C1384c;
import l0.C1385d;
import l0.C1386e;
import l0.C1387f;

public class DrawerLayout extends ViewGroup {

    /* renamed from: D  reason: collision with root package name */
    public static final int[] f7508D = {16843828};

    /* renamed from: E  reason: collision with root package name */
    public static final int[] f7509E = {16842931};

    /* renamed from: F  reason: collision with root package name */
    public static final boolean f7510F = true;

    /* renamed from: G  reason: collision with root package name */
    public static final boolean f7511G = true;

    /* renamed from: H  reason: collision with root package name */
    public static final boolean f7512H;

    /* renamed from: A  reason: collision with root package name */
    public Rect f7513A;

    /* renamed from: B  reason: collision with root package name */
    public Matrix f7514B;

    /* renamed from: C  reason: collision with root package name */
    public final C1006w f7515C = new C1006w((Object) this);

    /* renamed from: a  reason: collision with root package name */
    public final h f7516a = new h(3);

    /* renamed from: b  reason: collision with root package name */
    public float f7517b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7518c;

    /* renamed from: d  reason: collision with root package name */
    public int f7519d = -1728053248;

    /* renamed from: e  reason: collision with root package name */
    public float f7520e;

    /* renamed from: f  reason: collision with root package name */
    public final Paint f7521f = new Paint();

    /* renamed from: g  reason: collision with root package name */
    public final d f7522g;

    /* renamed from: h  reason: collision with root package name */
    public final d f7523h;

    /* renamed from: i  reason: collision with root package name */
    public final C1387f f7524i;
    public final C1387f j;

    /* renamed from: k  reason: collision with root package name */
    public int f7525k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f7526l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f7527m = true;

    /* renamed from: n  reason: collision with root package name */
    public int f7528n = 3;

    /* renamed from: o  reason: collision with root package name */
    public int f7529o = 3;

    /* renamed from: p  reason: collision with root package name */
    public int f7530p = 3;

    /* renamed from: q  reason: collision with root package name */
    public int f7531q = 3;

    /* renamed from: r  reason: collision with root package name */
    public boolean f7532r;

    /* renamed from: s  reason: collision with root package name */
    public C1384c f7533s;

    /* renamed from: t  reason: collision with root package name */
    public ArrayList f7534t;

    /* renamed from: u  reason: collision with root package name */
    public float f7535u;

    /* renamed from: v  reason: collision with root package name */
    public float f7536v;

    /* renamed from: w  reason: collision with root package name */
    public Drawable f7537w;
    public WindowInsets x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f7538y;

    /* renamed from: z  reason: collision with root package name */
    public final ArrayList f7539z;

    static {
        int i6 = Build.VERSION.SDK_INT;
        boolean z9 = true;
        if (i6 < 29) {
            z9 = false;
        }
        f7512H = z9;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, android.view.View$OnApplyWindowInsetsListener] */
    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.drawerLayoutStyle);
        setDescendantFocusability(262144);
        float f9 = getResources().getDisplayMetrics().density;
        this.f7518c = (int) ((64.0f * f9) + 0.5f);
        float f10 = f9 * 400.0f;
        C1387f fVar = new C1387f(this, 3);
        this.f7524i = fVar;
        C1387f fVar2 = new C1387f(this, 5);
        this.j = fVar2;
        d dVar = new d(getContext(), this, fVar);
        dVar.f8929b = (int) (((float) dVar.f8929b) * 1.0f);
        this.f7522g = dVar;
        dVar.f8943q = 1;
        dVar.f8940n = f10;
        fVar.f20347d = dVar;
        d dVar2 = new d(getContext(), this, fVar2);
        dVar2.f8929b = (int) (1.0f * ((float) dVar2.f8929b));
        this.f7523h = dVar2;
        dVar2.f8943q = 2;
        dVar2.f8940n = f10;
        fVar2.f20347d = dVar2;
        setFocusableInTouchMode(true);
        ViewCompat.j0(this, 1);
        ViewCompat.b0(this, new C1383b(this));
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.p(this)) {
            setOnApplyWindowInsetsListener(new Object());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f7508D);
            try {
                this.f7537w = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C1319a.f19865a, R.attr.drawerLayoutStyle, 0);
        try {
            if (obtainStyledAttributes2.hasValue(0)) {
                this.f7517b = obtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f7517b = getResources().getDimension(R.dimen.def_drawer_elevation);
            }
            obtainStyledAttributes2.recycle();
            this.f7539z = new ArrayList();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static String k(int i6) {
        if ((i6 & 3) == 3) {
            return "LEFT";
        }
        if ((i6 & 5) == 5) {
            return "RIGHT";
        }
        return Integer.toHexString(i6);
    }

    public static boolean l(View view) {
        if (ViewCompat.q(view) == 4 || ViewCompat.q(view) == 2) {
            return false;
        }
        return true;
    }

    public static boolean m(View view) {
        if (((C1385d) view.getLayoutParams()).f20337a == 0) {
            return true;
        }
        return false;
    }

    public static boolean n(View view) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        } else if ((((C1385d) view.getLayoutParams()).f20340d & 1) == 1) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean o(View view) {
        int absoluteGravity = Gravity.getAbsoluteGravity(((C1385d) view.getLayoutParams()).f20337a, ViewCompat.s(view));
        if ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) {
            return false;
        }
        return true;
    }

    public static boolean p(View view) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        } else if (((C1385d) view.getLayoutParams()).f20338b > 0.0f) {
            return true;
        } else {
            return false;
        }
    }

    public final void a(C1384c cVar) {
        if (cVar != null) {
            if (this.f7534t == null) {
                this.f7534t = new ArrayList();
            }
            this.f7534t.add(cVar);
        }
    }

    public final void addFocusables(ArrayList arrayList, int i6, int i9) {
        ArrayList arrayList2;
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            int i10 = 0;
            boolean z9 = false;
            while (true) {
                arrayList2 = this.f7539z;
                if (i10 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i10);
                if (!o(childAt)) {
                    arrayList2.add(childAt);
                } else if (n(childAt)) {
                    childAt.addFocusables(arrayList, i6, i9);
                    z9 = true;
                }
                i10++;
            }
            if (!z9) {
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    View view = (View) arrayList2.get(i11);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i6, i9);
                    }
                }
            }
            arrayList2.clear();
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (f() != null || o(view)) {
            ViewCompat.j0(view, 4);
        } else {
            ViewCompat.j0(view, 1);
        }
        if (!f7510F) {
            ViewCompat.b0(view, this.f7516a);
        }
    }

    public final boolean b(View view, int i6) {
        if ((j(view) & i6) == i6) {
            return true;
        }
        return false;
    }

    public final void c(View view, boolean z9) {
        if (o(view)) {
            C1385d dVar = (C1385d) view.getLayoutParams();
            if (this.f7527m) {
                dVar.f20338b = 0.0f;
                dVar.f20340d = 0;
            } else if (z9) {
                dVar.f20340d |= 4;
                if (b(view, 3)) {
                    this.f7522g.r(view, -view.getWidth(), view.getTop());
                } else {
                    this.f7523h.r(view, getWidth(), view.getTop());
                }
            } else {
                float f9 = ((C1385d) view.getLayoutParams()).f20338b;
                float width = (float) view.getWidth();
                int i6 = ((int) (width * 0.0f)) - ((int) (f9 * width));
                if (!b(view, 3)) {
                    i6 = -i6;
                }
                view.offsetLeftAndRight(i6);
                t(view, 0.0f);
                w(view, 0);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof C1385d) || !super.checkLayoutParams(layoutParams)) {
            return false;
        }
        return true;
    }

    public final void computeScroll() {
        int childCount = getChildCount();
        float f9 = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            f9 = Math.max(f9, ((C1385d) getChildAt(i6).getLayoutParams()).f20338b);
        }
        this.f7520e = f9;
        boolean g5 = this.f7522g.g();
        boolean g9 = this.f7523h.g();
        if (g5 || g9) {
            ViewCompat.T(this);
        }
    }

    public final void d(boolean z9) {
        boolean r7;
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C1385d dVar = (C1385d) childAt.getLayoutParams();
            if (o(childAt) && (!z9 || dVar.f20339c)) {
                int width = childAt.getWidth();
                if (b(childAt, 3)) {
                    int top = childAt.getTop();
                    r7 = this.f7522g.r(childAt, -width, top);
                } else {
                    r7 = this.f7523h.r(childAt, getWidth(), childAt.getTop());
                }
                z10 |= r7;
                dVar.f20339c = false;
            }
        }
        C1387f fVar = this.f7524i;
        fVar.f20349f.removeCallbacks(fVar.f20348e);
        C1387f fVar2 = this.j;
        fVar2.f20349f.removeCallbacks(fVar2.f20348e);
        if (z10) {
            invalidate();
        }
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean z9;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f7520e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x9 = motionEvent.getX();
        float y8 = motionEvent.getY();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt = getChildAt(i6);
            if (this.f7513A == null) {
                this.f7513A = new Rect();
            }
            childAt.getHitRect(this.f7513A);
            if (this.f7513A.contains((int) x9, (int) y8) && !m(childAt)) {
                if (!childAt.getMatrix().isIdentity()) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation((float) (getScrollX() - childAt.getLeft()), (float) (getScrollY() - childAt.getTop()));
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.f7514B == null) {
                            this.f7514B = new Matrix();
                        }
                        matrix.invert(this.f7514B);
                        obtain.transform(this.f7514B);
                    }
                    z9 = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                } else {
                    float scrollX = (float) (getScrollX() - childAt.getLeft());
                    float scrollY = (float) (getScrollY() - childAt.getTop());
                    motionEvent.offsetLocation(scrollX, scrollY);
                    z9 = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                }
                if (z9) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean drawChild(Canvas canvas, View view, long j5) {
        Drawable background;
        int height = getHeight();
        boolean m4 = m(view);
        int width = getWidth();
        int save = canvas.save();
        int i6 = 0;
        if (m4) {
            int childCount = getChildCount();
            int i9 = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && o(childAt) && childAt.getHeight() >= height) {
                    if (b(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i9) {
                            i9 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i9, 0, width, getHeight());
            i6 = i9;
        }
        boolean drawChild = super.drawChild(canvas, view, j5);
        canvas.restoreToCount(save);
        float f9 = this.f7520e;
        if (f9 > 0.0f && m4) {
            int i11 = this.f7519d;
            Paint paint = this.f7521f;
            paint.setColor((((int) (((float) ((-16777216 & i11) >>> 24)) * f9)) << 24) | (i11 & 16777215));
            canvas.drawRect((float) i6, 0.0f, (float) width, (float) getHeight(), paint);
        }
        return drawChild;
    }

    public final View e(int i6) {
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, ViewCompat.s(this)) & 7;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if ((j(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((((C1385d) childAt.getLayoutParams()).f20340d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View g() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (o(childAt) && p(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, l0.d] */
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.f20337a = 0;
        return marginLayoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, l0.d] */
    /* JADX WARNING: type inference failed for: r0v3, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, l0.d] */
    /* JADX WARNING: type inference failed for: r0v4, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, l0.d] */
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1385d) {
            C1385d dVar = (C1385d) layoutParams;
            ? marginLayoutParams = new ViewGroup.MarginLayoutParams(dVar);
            marginLayoutParams.f20337a = 0;
            marginLayoutParams.f20337a = dVar.f20337a;
            return marginLayoutParams;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ? marginLayoutParams2 = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            marginLayoutParams2.f20337a = 0;
            return marginLayoutParams2;
        } else {
            ? marginLayoutParams3 = new ViewGroup.MarginLayoutParams(layoutParams);
            marginLayoutParams3.f20337a = 0;
            return marginLayoutParams3;
        }
    }

    public float getDrawerElevation() {
        if (f7511G) {
            return this.f7517b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f7537w;
    }

    public final int h(int i6) {
        int i9;
        int i10;
        int i11;
        int i12;
        int s3 = ViewCompat.s(this);
        if (i6 == 3) {
            int i13 = this.f7528n;
            if (i13 != 3) {
                return i13;
            }
            if (s3 == 0) {
                i9 = this.f7530p;
            } else {
                i9 = this.f7531q;
            }
            if (i9 != 3) {
                return i9;
            }
            return 0;
        } else if (i6 == 5) {
            int i14 = this.f7529o;
            if (i14 != 3) {
                return i14;
            }
            if (s3 == 0) {
                i10 = this.f7531q;
            } else {
                i10 = this.f7530p;
            }
            if (i10 != 3) {
                return i10;
            }
            return 0;
        } else if (i6 == 8388611) {
            int i15 = this.f7530p;
            if (i15 != 3) {
                return i15;
            }
            if (s3 == 0) {
                i11 = this.f7528n;
            } else {
                i11 = this.f7529o;
            }
            if (i11 != 3) {
                return i11;
            }
            return 0;
        } else if (i6 != 8388613) {
            return 0;
        } else {
            int i16 = this.f7531q;
            if (i16 != 3) {
                return i16;
            }
            if (s3 == 0) {
                i12 = this.f7529o;
            } else {
                i12 = this.f7528n;
            }
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
    }

    public final int i(View view) {
        if (o(view)) {
            return h(((C1385d) view.getLayoutParams()).f20337a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public final int j(View view) {
        return Gravity.getAbsoluteGravity(((C1385d) view.getLayoutParams()).f20337a, ViewCompat.s(this));
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7527m = true;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f7527m = true;
    }

    public final void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        if (this.f7538y && this.f7537w != null) {
            WindowInsets windowInsets = this.x;
            if (windowInsets != null) {
                i6 = windowInsets.getSystemWindowInsetTop();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f7537w.setBounds(0, 0, getWidth(), i6);
                this.f7537w.draw(canvas);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r0 != 3) goto L_0x0066;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getActionMasked()
            c0.d r1 = r8.f7522g
            boolean r2 = r1.q(r9)
            c0.d r3 = r8.f7523h
            boolean r3 = r3.q(r9)
            r2 = r2 | r3
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0068
            if (r0 == r3) goto L_0x0061
            r9 = 2
            if (r0 == r9) goto L_0x001e
            r9 = 3
            if (r0 == r9) goto L_0x0061
            goto L_0x0066
        L_0x001e:
            float[] r9 = r1.f8931d
            int r9 = r9.length
            r0 = 0
        L_0x0022:
            if (r0 >= r9) goto L_0x0066
            int r5 = r1.f8937k
            int r6 = r3 << r0
            r5 = r5 & r6
            if (r5 == 0) goto L_0x005e
            float[] r5 = r1.f8933f
            r5 = r5[r0]
            float[] r6 = r1.f8931d
            r6 = r6[r0]
            float r5 = r5 - r6
            float[] r6 = r1.f8934g
            r6 = r6[r0]
            float[] r7 = r1.f8932e
            r7 = r7[r0]
            float r6 = r6 - r7
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r5 = r1.f8929b
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x005e
            l0.f r9 = r8.f7524i
            io.sentry.android.replay.capture.c r0 = r9.f20348e
            androidx.drawerlayout.widget.DrawerLayout r9 = r9.f20349f
            r9.removeCallbacks(r0)
            l0.f r9 = r8.j
            io.sentry.android.replay.capture.c r0 = r9.f20348e
            androidx.drawerlayout.widget.DrawerLayout r9 = r9.f20349f
            r9.removeCallbacks(r0)
            goto L_0x0066
        L_0x005e:
            int r0 = r0 + 1
            goto L_0x0022
        L_0x0061:
            r8.d(r3)
            r8.f7532r = r4
        L_0x0066:
            r9 = 0
            goto L_0x008e
        L_0x0068:
            float r0 = r9.getX()
            float r9 = r9.getY()
            r8.f7535u = r0
            r8.f7536v = r9
            float r5 = r8.f7520e
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x008b
            int r0 = (int) r0
            int r9 = (int) r9
            android.view.View r9 = r1.h(r0, r9)
            if (r9 == 0) goto L_0x008b
            boolean r9 = m(r9)
            if (r9 == 0) goto L_0x008b
            r9 = 1
            goto L_0x008c
        L_0x008b:
            r9 = 0
        L_0x008c:
            r8.f7532r = r4
        L_0x008e:
            if (r2 != 0) goto L_0x00b1
            if (r9 != 0) goto L_0x00b1
            int r9 = r8.getChildCount()
            r0 = 0
        L_0x0097:
            if (r0 >= r9) goto L_0x00ab
            android.view.View r1 = r8.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            l0.d r1 = (l0.C1385d) r1
            boolean r1 = r1.f20339c
            if (r1 == 0) goto L_0x00a8
            goto L_0x00b1
        L_0x00a8:
            int r0 = r0 + 1
            goto L_0x0097
        L_0x00ab:
            boolean r9 = r8.f7532r
            if (r9 == 0) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r3 = 0
        L_0x00b1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 != 4 || g() == null) {
            return super.onKeyDown(i6, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    public final boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            return super.onKeyUp(i6, keyEvent);
        }
        View g5 = g();
        if (g5 != null && i(g5) == 0) {
            d(false);
        }
        if (g5 != null) {
            return true;
        }
        return false;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        WindowInsets g5;
        float f9;
        int i12;
        boolean z10;
        int i13;
        this.f7526l = true;
        int i14 = i10 - i6;
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C1385d dVar = (C1385d) childAt.getLayoutParams();
                if (m(childAt)) {
                    int i16 = dVar.leftMargin;
                    childAt.layout(i16, dVar.topMargin, childAt.getMeasuredWidth() + i16, childAt.getMeasuredHeight() + dVar.topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b(childAt, 3)) {
                        float f10 = (float) measuredWidth;
                        i12 = (-measuredWidth) + ((int) (dVar.f20338b * f10));
                        f9 = ((float) (measuredWidth + i12)) / f10;
                    } else {
                        float f11 = (float) measuredWidth;
                        int i17 = i14 - ((int) (dVar.f20338b * f11));
                        f9 = ((float) (i14 - i17)) / f11;
                        i12 = i17;
                    }
                    if (f9 != dVar.f20338b) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i18 = dVar.f20337a & 112;
                    if (i18 == 16) {
                        int i19 = i11 - i9;
                        int i20 = (i19 - measuredHeight) / 2;
                        int i21 = dVar.topMargin;
                        if (i20 < i21) {
                            i20 = i21;
                        } else {
                            int i22 = i20 + measuredHeight;
                            int i23 = i19 - dVar.bottomMargin;
                            if (i22 > i23) {
                                i20 = i23 - measuredHeight;
                            }
                        }
                        childAt.layout(i12, i20, measuredWidth + i12, measuredHeight + i20);
                    } else if (i18 != 80) {
                        int i24 = dVar.topMargin;
                        childAt.layout(i12, i24, measuredWidth + i12, measuredHeight + i24);
                    } else {
                        int i25 = i11 - i9;
                        childAt.layout(i12, (i25 - dVar.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i12, i25 - dVar.bottomMargin);
                    }
                    if (z10) {
                        t(childAt, f9);
                    }
                    if (dVar.f20338b > 0.0f) {
                        i13 = 0;
                    } else {
                        i13 = 4;
                    }
                    if (childAt.getVisibility() != i13) {
                        childAt.setVisibility(i13);
                    }
                }
            }
        }
        if (f7512H && (g5 = getRootWindowInsets()) != null) {
            c g9 = WindowInsetsCompat.r(g5).g();
            d dVar2 = this.f7522g;
            dVar2.f8941o = Math.max(dVar2.f8942p, g9.f3877a);
            d dVar3 = this.f7523h;
            dVar3.f8941o = Math.max(dVar3.f8942p, g9.f3879c);
        }
        this.f7526l = false;
        this.f7527m = false;
    }

    public final void onMeasure(int i6, int i9) {
        boolean z9;
        boolean z10;
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i9);
        if (!(mode == 1073741824 && mode2 == 1073741824)) {
            if (isInEditMode()) {
                if (mode == 0) {
                    size = 300;
                }
                if (mode2 == 0) {
                    size2 = 300;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        if (this.x == null || !ViewCompat.p(this)) {
            z9 = false;
        } else {
            z9 = true;
        }
        int s3 = ViewCompat.s(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C1385d dVar = (C1385d) childAt.getLayoutParams();
                if (z9) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(dVar.f20337a, s3);
                    if (ViewCompat.p(childAt)) {
                        WindowInsets windowInsets = this.x;
                        if (absoluteGravity == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        WindowInsets windowInsets2 = this.x;
                        if (absoluteGravity == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), 0, windowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(0, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        dVar.leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        dVar.topMargin = windowInsets2.getSystemWindowInsetTop();
                        dVar.rightMargin = windowInsets2.getSystemWindowInsetRight();
                        dVar.bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - dVar.leftMargin) - dVar.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - dVar.topMargin) - dVar.bottomMargin, 1073741824));
                } else if (o(childAt)) {
                    if (f7511G) {
                        float n5 = ViewCompat.n(childAt);
                        float f9 = this.f7517b;
                        if (n5 != f9) {
                            ViewCompat.i0(childAt, f9);
                        }
                    }
                    int j5 = j(childAt) & 7;
                    if (j5 == 3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((!z10 || !z11) && (z10 || !z12)) {
                        if (z10) {
                            z11 = true;
                        } else {
                            z12 = true;
                        }
                        int i11 = i6;
                        childAt.measure(ViewGroup.getChildMeasureSpec(i11, this.f7518c + dVar.leftMargin + dVar.rightMargin, dVar.width), ViewGroup.getChildMeasureSpec(i9, dVar.topMargin + dVar.bottomMargin, dVar.height));
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + k(j5) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i10 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            int i12 = i6;
            int i13 = i9;
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        View e9;
        if (!(parcelable instanceof C1386e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1386e eVar = (C1386e) parcelable;
        super.onRestoreInstanceState(eVar.f7980a);
        int i6 = eVar.f20341c;
        if (!(i6 == 0 || (e9 = e(i6)) == null)) {
            q(e9);
        }
        int i9 = eVar.f20342d;
        if (i9 != 3) {
            s(i9, 3);
        }
        int i10 = eVar.f20343e;
        if (i10 != 3) {
            s(i10, 5);
        }
        int i11 = eVar.f20344f;
        if (i11 != 3) {
            s(i11, 8388611);
        }
        int i12 = eVar.f20345g;
        if (i12 != 3) {
            s(i12, 8388613);
        }
    }

    public final void onRtlPropertiesChanged(int i6) {
        if (!f7511G) {
            ViewCompat.s(this);
            ViewCompat.s(this);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, l0.e, b0.b] */
    public final Parcelable onSaveInstanceState() {
        C1385d dVar;
        boolean z9;
        ? bVar = new C0330b(super.onSaveInstanceState());
        bVar.f20341c = 0;
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            dVar = (C1385d) getChildAt(i6).getLayoutParams();
            int i9 = dVar.f20340d;
            boolean z10 = true;
            if (i9 == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (i9 != 2) {
                z10 = false;
            }
            if (z9 || z10) {
                bVar.f20341c = dVar.f20337a;
            } else {
                i6++;
            }
        }
        bVar.f20341c = dVar.f20337a;
        bVar.f20342d = this.f7528n;
        bVar.f20343e = this.f7529o;
        bVar.f20344f = this.f7530p;
        bVar.f20345g = this.f7531q;
        return bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0055, code lost:
        if (i(r7) != 2) goto L_0x0058;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            c0.d r0 = r6.f7522g
            r0.j(r7)
            c0.d r1 = r6.f7523h
            r1.j(r7)
            int r1 = r7.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x005c
            if (r1 == r3) goto L_0x0020
            r7 = 3
            if (r1 == r7) goto L_0x001a
            goto L_0x006a
        L_0x001a:
            r6.d(r3)
            r6.f7532r = r2
            goto L_0x006a
        L_0x0020:
            float r1 = r7.getX()
            float r7 = r7.getY()
            int r4 = (int) r1
            int r5 = (int) r7
            android.view.View r4 = r0.h(r4, r5)
            if (r4 == 0) goto L_0x0057
            boolean r4 = m(r4)
            if (r4 == 0) goto L_0x0057
            float r4 = r6.f7535u
            float r1 = r1 - r4
            float r4 = r6.f7536v
            float r7 = r7 - r4
            int r0 = r0.f8929b
            float r1 = r1 * r1
            float r7 = r7 * r7
            float r7 = r7 + r1
            int r0 = r0 * r0
            float r0 = (float) r0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L_0x0057
            android.view.View r7 = r6.f()
            if (r7 == 0) goto L_0x0057
            int r7 = r6.i(r7)
            r0 = 2
            if (r7 != r0) goto L_0x0058
        L_0x0057:
            r2 = 1
        L_0x0058:
            r6.d(r2)
            goto L_0x006a
        L_0x005c:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f7535u = r0
            r6.f7536v = r7
            r6.f7532r = r2
        L_0x006a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void q(View view) {
        if (o(view)) {
            C1385d dVar = (C1385d) view.getLayoutParams();
            if (this.f7527m) {
                dVar.f20338b = 1.0f;
                dVar.f20340d = 1;
                v(view, true);
                u(view);
            } else {
                dVar.f20340d |= 2;
                if (b(view, 3)) {
                    this.f7522g.r(view, 0, view.getTop());
                } else {
                    this.f7523h.r(view, getWidth() - view.getWidth(), view.getTop());
                }
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public final void r() {
        View e9 = e(8388611);
        if (e9 != null) {
            q(e9);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + k(8388611));
    }

    public final void requestDisallowInterceptTouchEvent(boolean z9) {
        super.requestDisallowInterceptTouchEvent(z9);
        if (z9) {
            d(true);
        }
    }

    public final void requestLayout() {
        if (!this.f7526l) {
            super.requestLayout();
        }
    }

    public final void s(int i6, int i9) {
        View e9;
        d dVar;
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, ViewCompat.s(this));
        if (i9 == 3) {
            this.f7528n = i6;
        } else if (i9 == 5) {
            this.f7529o = i6;
        } else if (i9 == 8388611) {
            this.f7530p = i6;
        } else if (i9 == 8388613) {
            this.f7531q = i6;
        }
        if (i6 != 0) {
            if (absoluteGravity == 3) {
                dVar = this.f7522g;
            } else {
                dVar = this.f7523h;
            }
            dVar.a();
        }
        if (i6 == 1) {
            View e10 = e(absoluteGravity);
            if (e10 != null) {
                c(e10, true);
            }
        } else if (i6 == 2 && (e9 = e(absoluteGravity)) != null) {
            q(e9);
        }
    }

    public void setDrawerElevation(float f9) {
        this.f7517b = f9;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (o(childAt)) {
                ViewCompat.i0(childAt, this.f7517b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(C1384c cVar) {
        ArrayList arrayList;
        C1384c cVar2 = this.f7533s;
        if (!(cVar2 == null || (arrayList = this.f7534t) == null)) {
            arrayList.remove(cVar2);
        }
        if (cVar != null) {
            a(cVar);
        }
        this.f7533s = cVar;
    }

    public void setDrawerLockMode(int i6) {
        s(i6, 3);
        s(i6, 5);
    }

    public void setScrimColor(int i6) {
        this.f7519d = i6;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f7537w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i6) {
        this.f7537w = new ColorDrawable(i6);
        invalidate();
    }

    public final void t(View view, float f9) {
        C1385d dVar = (C1385d) view.getLayoutParams();
        if (f9 != dVar.f20338b) {
            dVar.f20338b = f9;
            ArrayList arrayList = this.f7534t;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((C1384c) this.f7534t.get(size)).a(f9);
                }
            }
        }
    }

    public final void u(View view) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7300y;
        ViewCompat.W(view, accessibilityActionCompat.b());
        if (n(view) && i(view) != 2) {
            ViewCompat.Y(view, accessibilityActionCompat, (CharSequence) null, this.f7515C);
        }
    }

    public final void v(View view, boolean z9) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((z9 || o(childAt)) && (!z9 || childAt != view)) {
                ViewCompat.j0(childAt, 4);
            } else {
                ViewCompat.j0(childAt, 1);
            }
        }
    }

    public final void w(View view, int i6) {
        int i9;
        View rootView;
        int i10 = this.f7522g.f8928a;
        int i11 = this.f7523h.f8928a;
        if (i10 == 1 || i11 == 1) {
            i9 = 1;
        } else {
            i9 = 2;
            if (!(i10 == 2 || i11 == 2)) {
                i9 = 0;
            }
        }
        if (view != null && i6 == 0) {
            float f9 = ((C1385d) view.getLayoutParams()).f20338b;
            if (f9 == 0.0f) {
                C1385d dVar = (C1385d) view.getLayoutParams();
                if ((dVar.f20340d & 1) == 1) {
                    dVar.f20340d = 0;
                    ArrayList arrayList = this.f7534t;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ((C1384c) this.f7534t.get(size)).c(view);
                        }
                    }
                    v(view, false);
                    u(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f9 == 1.0f) {
                C1385d dVar2 = (C1385d) view.getLayoutParams();
                if ((dVar2.f20340d & 1) == 0) {
                    dVar2.f20340d = 1;
                    ArrayList arrayList2 = this.f7534t;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            ((C1384c) this.f7534t.get(size2)).b(view);
                        }
                    }
                    v(view, true);
                    u(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i9 != this.f7525k) {
            this.f7525k = i9;
            ArrayList arrayList3 = this.f7534t;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    ((C1384c) this.f7534t.get(size3)).getClass();
                }
            }
        }
    }

    public void setStatusBarBackground(int i6) {
        this.f7537w = i6 != 0 ? e.e(getContext(), i6) : null;
        invalidate();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, l0.d] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f20337a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7509E);
        marginLayoutParams.f20337a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        return marginLayoutParams;
    }
}
