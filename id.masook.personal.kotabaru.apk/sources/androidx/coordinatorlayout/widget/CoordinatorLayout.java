package androidx.coordinatorlayout.widget;

import F.a;
import G.b;
import G.c;
import G.e;
import G.f;
import G.g;
import G.h;
import H0.U;
import I4.w;
import U.d;
import V.C0202l;
import V.C0203m;
import V.C0204n;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import b0.C0330b;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u.i;
import y1.C1868e;

public class CoordinatorLayout extends ViewGroup implements C0202l, C0203m {

    /* renamed from: t  reason: collision with root package name */
    public static final String f7177t;

    /* renamed from: u  reason: collision with root package name */
    public static final Class[] f7178u = {Context.class, AttributeSet.class};

    /* renamed from: v  reason: collision with root package name */
    public static final ThreadLocal f7179v = new ThreadLocal();

    /* renamed from: w  reason: collision with root package name */
    public static final h f7180w = new h(0);
    public static final d x = new d(12);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7181a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final w f7182b = new w(1);

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f7183c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f7184d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final int[] f7185e = new int[2];

    /* renamed from: f  reason: collision with root package name */
    public final int[] f7186f = new int[2];

    /* renamed from: g  reason: collision with root package name */
    public boolean f7187g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7188h;

    /* renamed from: i  reason: collision with root package name */
    public final int[] f7189i;
    public View j;

    /* renamed from: k  reason: collision with root package name */
    public View f7190k;

    /* renamed from: l  reason: collision with root package name */
    public f f7191l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f7192m;

    /* renamed from: n  reason: collision with root package name */
    public WindowInsetsCompat f7193n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f7194o;

    /* renamed from: p  reason: collision with root package name */
    public Drawable f7195p;

    /* renamed from: q  reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f7196q;

    /* renamed from: r  reason: collision with root package name */
    public C1868e f7197r;

    /* renamed from: s  reason: collision with root package name */
    public final U f7198s = new Object();

    static {
        String str;
        Package packageR = CoordinatorLayout.class.getPackage();
        if (packageR != null) {
            str = packageR.getName();
        } else {
            str = null;
        }
        f7177t = str;
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.Object, H0.U] */
    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        int[] iArr = a.f1039a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f7189i = intArray;
            float f9 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i6 = 0; i6 < length; i6++) {
                int[] iArr2 = this.f7189i;
                iArr2[i6] = (int) (((float) iArr2[i6]) * f9);
            }
        }
        this.f7195p = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        v();
        super.setOnHierarchyChangeListener(new G.d(this));
        if (ViewCompat.q(this) == 0) {
            ViewCompat.j0(this, 1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) x.a();
        if (rect == null) {
            return new Rect();
        }
        return rect;
    }

    public static void l(int i6, Rect rect, Rect rect2, e eVar, int i9, int i10) {
        int i11;
        int i12;
        int i13 = eVar.f1362c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i6);
        int i14 = eVar.f1363d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i6);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & 112;
        if (i17 == 1) {
            i11 = rect.left + (rect.width() / 2);
        } else if (i17 != 5) {
            i11 = rect.left;
        } else {
            i11 = rect.right;
        }
        if (i18 == 16) {
            i12 = rect.top + (rect.height() / 2);
        } else if (i18 != 80) {
            i12 = rect.top;
        } else {
            i12 = rect.bottom;
        }
        if (i15 == 1) {
            i11 -= i9 / 2;
        } else if (i15 != 5) {
            i11 -= i9;
        }
        if (i16 == 16) {
            i12 -= i10 / 2;
        } else if (i16 != 80) {
            i12 -= i10;
        }
        rect2.set(i11, i12, i9 + i11, i10 + i12);
    }

    public static e m(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.f1361b) {
            if (view instanceof G.a) {
                b behavior = ((G.a) view).getBehavior();
                b bVar = eVar.f1360a;
                if (bVar != behavior) {
                    if (bVar != null) {
                        bVar.i();
                    }
                    eVar.f1360a = behavior;
                    eVar.f1361b = true;
                    if (behavior != null) {
                        behavior.g(eVar);
                    }
                }
                eVar.f1361b = true;
            } else {
                c cVar = null;
                for (Class cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    cVar = (c) cls.getAnnotation(c.class);
                    if (cVar != null) {
                        break;
                    }
                }
                if (cVar != null) {
                    try {
                        b bVar2 = (b) cVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        b bVar3 = eVar.f1360a;
                        if (bVar3 != bVar2) {
                            if (bVar3 != null) {
                                bVar3.i();
                            }
                            eVar.f1360a = bVar2;
                            eVar.f1361b = true;
                            if (bVar2 != null) {
                                bVar2.g(eVar);
                            }
                        }
                    } catch (Exception unused) {
                        cVar.value().getClass();
                    }
                }
                eVar.f1361b = true;
            }
        }
        return eVar;
    }

    public static void t(View view, int i6) {
        e eVar = (e) view.getLayoutParams();
        int i9 = eVar.f1368i;
        if (i9 != i6) {
            ViewCompat.N(view, i6 - i9);
            eVar.f1368i = i6;
        }
    }

    public static void u(View view, int i6) {
        e eVar = (e) view.getLayoutParams();
        int i9 = eVar.j;
        if (i9 != i6) {
            ViewCompat.O(view, i6 - i9);
            eVar.j = i6;
        }
    }

    public final void a(View view, View view2, int i6, int i9) {
        U u9 = this.f7198s;
        if (i9 == 1) {
            u9.f1586b = i6;
        } else {
            u9.f1585a = i6;
        }
        this.f7190k = view2;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((e) getChildAt(i10).getLayoutParams()).getClass();
        }
    }

    public final void b(View view, int i6) {
        U u9 = this.f7198s;
        if (i6 == 1) {
            u9.f1586b = 0;
        } else {
            u9.f1585a = 0;
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i6)) {
                b bVar = eVar.f1360a;
                if (bVar != null) {
                    bVar.t(childAt, view, i6);
                }
                if (i6 == 0) {
                    eVar.f1371m = false;
                } else if (i6 == 1) {
                    eVar.f1372n = false;
                }
                eVar.f1373o = false;
            }
        }
        this.f7190k = null;
    }

    public final void c(View view, int i6, int i9, int[] iArr, int i10) {
        b bVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z9 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 8) {
                int i14 = i10;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i10) && (bVar = eVar.f1360a) != null) {
                    int[] iArr2 = this.f7185e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    int[] iArr3 = iArr2;
                    bVar.n(this, childAt, view, i6, i9, iArr2, i10);
                    if (i6 > 0) {
                        min = Math.max(i11, iArr3[0]);
                    } else {
                        min = Math.min(i11, iArr3[0]);
                    }
                    i11 = min;
                    if (i9 > 0) {
                        min2 = Math.max(i12, iArr3[1]);
                    } else {
                        min2 = Math.min(i12, iArr3[1]);
                    }
                    i12 = min2;
                    z9 = true;
                }
            }
        }
        iArr[0] = i11;
        iArr[1] = i12;
        if (z9) {
            o(1);
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof e) || !super.checkLayoutParams(layoutParams)) {
            return false;
        }
        return true;
    }

    public final void d(View view, int i6, int i9, int i10, int i11, int i12, int[] iArr) {
        b bVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z9 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 8) {
                int i16 = i12;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i12) && (bVar = eVar.f1360a) != null) {
                    int[] iArr2 = this.f7185e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.o(this, childAt, i9, i10, i11, iArr2);
                    if (i10 > 0) {
                        min = Math.max(i13, iArr2[0]);
                    } else {
                        min = Math.min(i13, iArr2[0]);
                    }
                    i13 = min;
                    if (i11 > 0) {
                        min2 = Math.max(i14, iArr2[1]);
                    } else {
                        min2 = Math.min(i14, iArr2[1]);
                    }
                    i14 = min2;
                    z9 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i13;
        iArr[1] = iArr[1] + i14;
        if (z9) {
            o(1);
        }
    }

    public final boolean drawChild(Canvas canvas, View view, long j5) {
        b bVar = ((e) view.getLayoutParams()).f1360a;
        if (bVar != null) {
            bVar.getClass();
        }
        return super.drawChild(canvas, view, j5);
    }

    public final void drawableStateChanged() {
        boolean z9;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7195p;
        if (drawable == null || !drawable.isStateful()) {
            z9 = false;
        } else {
            z9 = drawable.setState(drawableState);
        }
        if (z9) {
            invalidate();
        }
    }

    public final void e(View view, int i6, int i9, int i10, int i11, int i12) {
        d(view, i6, i9, i10, i11, 0, this.f7186f);
    }

    public final boolean f(View view, View view2, int i6, int i9) {
        int i10 = i9;
        int childCount = getChildCount();
        boolean z9 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                b bVar = eVar.f1360a;
                if (bVar != null) {
                    boolean s3 = bVar.s(this, childAt, view, view2, i6, i9);
                    z9 |= s3;
                    if (i10 == 0) {
                        eVar.f1371m = s3;
                    } else if (i10 == 1) {
                        eVar.f1372n = s3;
                    }
                } else if (i10 == 0) {
                    eVar.f1371m = false;
                } else if (i10 == 1) {
                    eVar.f1372n = false;
                }
            }
        }
        return z9;
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        r();
        return Collections.unmodifiableList(this.f7181a);
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f7193n;
    }

    public int getNestedScrollAxes() {
        U u9 = this.f7198s;
        return u9.f1586b | u9.f1585a;
    }

    public Drawable getStatusBarBackground() {
        return this.f7195p;
    }

    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(e eVar, Rect rect, int i6, int i9) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + eVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i6) - eVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + eVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i9) - eVar.bottomMargin));
        rect.set(max, max2, i6 + max, i9 + max2);
    }

    public final void i(View view, Rect rect, boolean z9) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z9) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        i iVar = (i) this.f7182b.f2684c;
        int i6 = iVar.f23408c;
        ArrayList arrayList = null;
        for (int i9 = 0; i9 < i6; i9++) {
            ArrayList arrayList2 = (ArrayList) iVar.j(i9);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(iVar.f(i9));
            }
        }
        ArrayList arrayList3 = this.f7184d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = G.i.f1380a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = G.i.f1380a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        G.i.a(this, view, matrix);
        ThreadLocal threadLocal3 = G.i.f1381b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final boolean n(View view, int i6, int i9) {
        d dVar = x;
        Rect g5 = g();
        k(view, g5);
        try {
            return g5.contains(i6, i9);
        } finally {
            g5.setEmpty();
            dVar.c(g5);
        }
    }

    public final void o(int i6) {
        int i9;
        Rect rect;
        int i10;
        ArrayList arrayList;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        Rect rect2;
        e eVar;
        int i17;
        int i18;
        int i19;
        ArrayList arrayList2;
        View view;
        d dVar;
        int i20;
        boolean z13;
        e eVar2;
        b bVar;
        int i21 = i6;
        int s3 = ViewCompat.s(this);
        ArrayList arrayList3 = this.f7181a;
        int size = arrayList3.size();
        Rect g5 = g();
        Rect g9 = g();
        Rect g10 = g();
        int i22 = 0;
        while (true) {
            d dVar2 = x;
            if (i22 < size) {
                View view2 = (View) arrayList3.get(i22);
                e eVar3 = (e) view2.getLayoutParams();
                if (i21 != 0 || view2.getVisibility() != 8) {
                    int i23 = 0;
                    while (i23 < i22) {
                        if (eVar3.f1370l == ((View) arrayList3.get(i23))) {
                            e eVar4 = (e) view2.getLayoutParams();
                            if (eVar4.f1369k != null) {
                                Rect g11 = g();
                                Rect g12 = g();
                                arrayList2 = arrayList3;
                                Rect g13 = g();
                                i19 = i23;
                                k(eVar4.f1369k, g11);
                                i(view2, g12, false);
                                int measuredWidth = view2.getMeasuredWidth();
                                i18 = size;
                                int measuredHeight = view2.getMeasuredHeight();
                                Rect rect3 = g11;
                                e eVar5 = eVar4;
                                i17 = i22;
                                int i24 = measuredWidth;
                                eVar = eVar3;
                                view = view2;
                                rect2 = g10;
                                dVar = dVar2;
                                l(s3, rect3, g13, eVar5, i24, measuredHeight);
                                if (g13.left == g12.left && g13.top == g12.top) {
                                    eVar2 = eVar5;
                                    i20 = i24;
                                    z13 = false;
                                } else {
                                    eVar2 = eVar5;
                                    i20 = i24;
                                    z13 = true;
                                }
                                h(eVar2, g13, i20, measuredHeight);
                                int i25 = g13.left - g12.left;
                                int i26 = g13.top - g12.top;
                                if (i25 != 0) {
                                    ViewCompat.N(view, i25);
                                }
                                if (i26 != 0) {
                                    ViewCompat.O(view, i26);
                                }
                                if (z13 && (bVar = eVar2.f1360a) != null) {
                                    bVar.h(this, view, eVar2.f1369k);
                                }
                                rect3.setEmpty();
                                dVar.c(rect3);
                                g12.setEmpty();
                                dVar.c(g12);
                                g13.setEmpty();
                                dVar.c(g13);
                                i23 = i19 + 1;
                                dVar2 = dVar;
                                view2 = view;
                                arrayList3 = arrayList2;
                                size = i18;
                                i22 = i17;
                                eVar3 = eVar;
                                g10 = rect2;
                            }
                        }
                        i19 = i23;
                        eVar = eVar3;
                        arrayList2 = arrayList3;
                        i18 = size;
                        rect2 = g10;
                        i17 = i22;
                        view = view2;
                        dVar = dVar2;
                        i23 = i19 + 1;
                        dVar2 = dVar;
                        view2 = view;
                        arrayList3 = arrayList2;
                        size = i18;
                        i22 = i17;
                        eVar3 = eVar;
                        g10 = rect2;
                    }
                    ArrayList arrayList4 = arrayList3;
                    int i27 = size;
                    Rect rect4 = g10;
                    i9 = i22;
                    View view3 = view2;
                    d dVar3 = dVar2;
                    i(view3, g9, true);
                    e eVar6 = eVar3;
                    if (eVar6.f1366g != 0 && !g9.isEmpty()) {
                        int absoluteGravity = Gravity.getAbsoluteGravity(eVar6.f1366g, s3);
                        int i28 = absoluteGravity & 112;
                        if (i28 == 48) {
                            g5.top = Math.max(g5.top, g9.bottom);
                        } else if (i28 == 80) {
                            g5.bottom = Math.max(g5.bottom, getHeight() - g9.top);
                        }
                        int i29 = absoluteGravity & 7;
                        if (i29 == 3) {
                            g5.left = Math.max(g5.left, g9.right);
                        } else if (i29 == 5) {
                            g5.right = Math.max(g5.right, getWidth() - g9.left);
                        }
                    }
                    if (eVar6.f1367h != 0 && view3.getVisibility() == 0 && ViewCompat.I(view3) && view3.getWidth() > 0 && view3.getHeight() > 0) {
                        e eVar7 = (e) view3.getLayoutParams();
                        b bVar2 = eVar7.f1360a;
                        Rect g14 = g();
                        Rect g15 = g();
                        g15.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                        if (bVar2 == null || !bVar2.e(view3, g14)) {
                            g14.set(g15);
                        } else if (!g15.contains(g14)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + g14.toShortString() + " | Bounds:" + g15.toShortString());
                        }
                        g15.setEmpty();
                        dVar3.c(g15);
                        if (g14.isEmpty()) {
                            g14.setEmpty();
                            dVar3.c(g14);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar7.f1367h, s3);
                            if ((absoluteGravity2 & 48) != 48 || (i15 = (g14.top - eVar7.topMargin) - eVar7.j) >= (i16 = g5.top)) {
                                z10 = false;
                            } else {
                                u(view3, i16 - i15);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - g14.bottom) - eVar7.bottomMargin) + eVar7.j) < (i14 = g5.bottom)) {
                                u(view3, height - i14);
                                z10 = true;
                            }
                            if (!z10) {
                                u(view3, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i12 = (g14.left - eVar7.leftMargin) - eVar7.f1368i) >= (i13 = g5.left)) {
                                z11 = false;
                            } else {
                                t(view3, i13 - i12);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 5) != 5 || (width = ((getWidth() - g14.right) - eVar7.rightMargin) + eVar7.f1368i) >= (i11 = g5.right)) {
                                z12 = z11;
                            } else {
                                t(view3, width - i11);
                                z12 = true;
                            }
                            if (!z12) {
                                t(view3, 0);
                            }
                            g14.setEmpty();
                            dVar3.c(g14);
                        }
                    }
                    if (i21 != 2) {
                        rect = rect4;
                        rect.set(((e) view3.getLayoutParams()).f1374p);
                        if (rect.equals(g9)) {
                            arrayList = arrayList4;
                            i10 = i27;
                        } else {
                            ((e) view3.getLayoutParams()).f1374p.set(g9);
                        }
                    } else {
                        rect = rect4;
                    }
                    int i30 = i9 + 1;
                    i10 = i27;
                    while (true) {
                        arrayList = arrayList4;
                        if (i30 >= i10) {
                            break;
                        }
                        View view4 = (View) arrayList.get(i30);
                        e eVar8 = (e) view4.getLayoutParams();
                        b bVar3 = eVar8.f1360a;
                        if (bVar3 != null && bVar3.f(view4, view3)) {
                            if (i21 != 0 || !eVar8.f1373o) {
                                if (i21 != 2) {
                                    z9 = bVar3.h(this, view4, view3);
                                } else {
                                    z9 = true;
                                }
                                if (i21 == 1) {
                                    eVar8.f1373o = z9;
                                }
                            } else {
                                eVar8.f1373o = false;
                            }
                        }
                        i30++;
                        arrayList4 = arrayList;
                    }
                } else {
                    arrayList = arrayList3;
                    i10 = size;
                    rect = g10;
                    i9 = i22;
                }
                i22 = i9 + 1;
                g10 = rect;
                size = i10;
                arrayList3 = arrayList;
            } else {
                Rect rect5 = g10;
                d dVar4 = dVar2;
                g5.setEmpty();
                dVar4.c(g5);
                g9.setEmpty();
                dVar4.c(g9);
                rect5.setEmpty();
                dVar4.c(rect5);
                return;
            }
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s(false);
        if (this.f7192m) {
            if (this.f7191l == null) {
                this.f7191l = new f(this, 0);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f7191l);
        }
        if (this.f7193n == null && ViewCompat.p(this)) {
            ViewCompat.Z(this);
        }
        this.f7188h = true;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s(false);
        if (this.f7192m && this.f7191l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f7191l);
        }
        View view = this.f7190k;
        if (view != null) {
            b(view, 0);
        }
        this.f7188h = false;
    }

    public final void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        if (this.f7194o && this.f7195p != null) {
            WindowInsetsCompat windowInsetsCompat = this.f7193n;
            if (windowInsetsCompat != null) {
                i6 = windowInsetsCompat.k();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f7195p.setBounds(0, 0, getWidth(), i6);
                this.f7195p.draw(canvas);
            }
        }
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s(true);
        }
        boolean q5 = q(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            s(true);
        }
        return q5;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        b bVar;
        int s3 = ViewCompat.s(this);
        ArrayList arrayList = this.f7181a;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) arrayList.get(i12);
            if (view.getVisibility() != 8 && ((bVar = ((e) view.getLayoutParams()).f1360a) == null || !bVar.k(this, view, s3))) {
                p(view, s3);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:84:0x019f, code lost:
        if (r0.l(r30, r19, r25, r20, r26) == false) goto L_0x01b5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r31, int r32) {
        /*
            r30 = this;
            r6 = r30
            r30.r()
            int r0 = r30.getChildCount()
            r7 = 0
            r1 = 0
        L_0x000b:
            r2 = 1
            if (r1 >= r0) goto L_0x0033
            android.view.View r3 = r6.getChildAt(r1)
            I4.w r4 = r6.f7182b
            java.lang.Object r4 = r4.f2684c
            u.i r4 = (u.i) r4
            int r5 = r4.f23408c
            r8 = 0
        L_0x001b:
            if (r8 >= r5) goto L_0x0030
            java.lang.Object r9 = r4.j(r8)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 == 0) goto L_0x002d
            boolean r9 = r9.contains(r3)
            if (r9 == 0) goto L_0x002d
            r0 = 1
            goto L_0x0034
        L_0x002d:
            int r8 = r8 + 1
            goto L_0x001b
        L_0x0030:
            int r1 = r1 + 1
            goto L_0x000b
        L_0x0033:
            r0 = 0
        L_0x0034:
            boolean r1 = r6.f7192m
            if (r0 == r1) goto L_0x0069
            if (r0 == 0) goto L_0x0056
            boolean r0 = r6.f7188h
            if (r0 == 0) goto L_0x0053
            G.f r0 = r6.f7191l
            if (r0 != 0) goto L_0x004a
            G.f r0 = new G.f
            r1 = 0
            r0.<init>(r6, r1)
            r6.f7191l = r0
        L_0x004a:
            android.view.ViewTreeObserver r0 = r30.getViewTreeObserver()
            G.f r1 = r6.f7191l
            r0.addOnPreDrawListener(r1)
        L_0x0053:
            r6.f7192m = r2
            goto L_0x0069
        L_0x0056:
            boolean r0 = r6.f7188h
            if (r0 == 0) goto L_0x0067
            G.f r0 = r6.f7191l
            if (r0 == 0) goto L_0x0067
            android.view.ViewTreeObserver r0 = r30.getViewTreeObserver()
            G.f r1 = r6.f7191l
            r0.removeOnPreDrawListener(r1)
        L_0x0067:
            r6.f7192m = r7
        L_0x0069:
            int r8 = r30.getPaddingLeft()
            int r0 = r30.getPaddingTop()
            int r9 = r30.getPaddingRight()
            int r1 = r30.getPaddingBottom()
            int r10 = androidx.core.view.ViewCompat.s(r30)
            if (r10 != r2) goto L_0x0081
            r11 = 1
            goto L_0x0082
        L_0x0081:
            r11 = 0
        L_0x0082:
            int r12 = android.view.View.MeasureSpec.getMode(r31)
            int r13 = android.view.View.MeasureSpec.getSize(r31)
            int r14 = android.view.View.MeasureSpec.getMode(r32)
            int r15 = android.view.View.MeasureSpec.getSize(r32)
            int r16 = r8 + r9
            int r17 = r0 + r1
            int r0 = r30.getSuggestedMinimumWidth()
            int r1 = r30.getSuggestedMinimumHeight()
            androidx.core.view.WindowInsetsCompat r3 = r6.f7193n
            if (r3 == 0) goto L_0x00ab
            boolean r3 = androidx.core.view.ViewCompat.p(r30)
            if (r3 == 0) goto L_0x00ab
            r18 = 1
            goto L_0x00ad
        L_0x00ab:
            r18 = 0
        L_0x00ad:
            java.util.ArrayList r5 = r6.f7181a
            int r4 = r5.size()
            r3 = r0
            r2 = r1
            r0 = 0
            r1 = 0
        L_0x00b7:
            if (r1 >= r4) goto L_0x01fd
            java.lang.Object r19 = r5.get(r1)
            android.view.View r19 = (android.view.View) r19
            int r7 = r19.getVisibility()
            r21 = r0
            r0 = 8
            if (r7 != r0) goto L_0x00db
            r28 = r4
            r29 = r5
            r23 = r8
            r24 = r9
            r27 = r10
            r0 = r21
            r22 = 0
            r21 = r1
            goto L_0x01ee
        L_0x00db:
            android.view.ViewGroup$LayoutParams r0 = r19.getLayoutParams()
            r7 = r0
            G.e r7 = (G.e) r7
            int r0 = r7.f1364e
            if (r0 < 0) goto L_0x013b
            if (r12 == 0) goto L_0x013b
            r22 = r1
            int[] r1 = r6.f7189i
            if (r1 != 0) goto L_0x00f5
            r30.toString()
            r23 = r2
        L_0x00f3:
            r0 = 0
            goto L_0x0104
        L_0x00f5:
            r23 = r2
            if (r0 < 0) goto L_0x0100
            int r2 = r1.length
            if (r0 < r2) goto L_0x00fd
            goto L_0x0100
        L_0x00fd:
            r0 = r1[r0]
            goto L_0x0104
        L_0x0100:
            r30.toString()
            goto L_0x00f3
        L_0x0104:
            int r1 = r7.f1362c
            if (r1 != 0) goto L_0x010b
            r1 = 8388661(0x800035, float:1.1755018E-38)
        L_0x010b:
            int r1 = android.view.Gravity.getAbsoluteGravity(r1, r10)
            r1 = r1 & 7
            r2 = 3
            if (r1 != r2) goto L_0x0116
            if (r11 == 0) goto L_0x011b
        L_0x0116:
            r2 = 5
            if (r1 != r2) goto L_0x0127
            if (r11 == 0) goto L_0x0127
        L_0x011b:
            int r1 = r13 - r9
            int r1 = r1 - r0
            r0 = 0
            int r1 = java.lang.Math.max(r0, r1)
            r20 = r1
            r2 = 0
            goto L_0x0142
        L_0x0127:
            if (r1 != r2) goto L_0x012b
            if (r11 == 0) goto L_0x0130
        L_0x012b:
            r2 = 3
            if (r1 != r2) goto L_0x0139
            if (r11 == 0) goto L_0x0139
        L_0x0130:
            int r0 = r0 - r8
            r2 = 0
            int r0 = java.lang.Math.max(r2, r0)
            r20 = r0
            goto L_0x0142
        L_0x0139:
            r2 = 0
            goto L_0x0140
        L_0x013b:
            r22 = r1
            r23 = r2
            goto L_0x0139
        L_0x0140:
            r20 = 0
        L_0x0142:
            if (r18 == 0) goto L_0x0175
            boolean r0 = androidx.core.view.ViewCompat.p(r19)
            if (r0 != 0) goto L_0x0175
            androidx.core.view.WindowInsetsCompat r0 = r6.f7193n
            int r0 = r0.i()
            androidx.core.view.WindowInsetsCompat r1 = r6.f7193n
            int r1 = r1.j()
            int r1 = r1 + r0
            androidx.core.view.WindowInsetsCompat r0 = r6.f7193n
            int r0 = r0.k()
            androidx.core.view.WindowInsetsCompat r2 = r6.f7193n
            int r2 = r2.h()
            int r2 = r2 + r0
            int r0 = r13 - r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r12)
            int r1 = r15 - r2
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r14)
            r25 = r0
            r26 = r1
            goto L_0x0179
        L_0x0175:
            r25 = r31
            r26 = r32
        L_0x0179:
            G.b r0 = r7.f1360a
            if (r0 == 0) goto L_0x01a2
            r2 = r21
            r21 = r22
            r1 = r30
            r24 = r9
            r9 = r23
            r22 = 0
            r23 = r8
            r8 = r2
            r2 = r19
            r27 = r10
            r10 = r3
            r3 = r25
            r28 = r4
            r4 = r20
            r29 = r5
            r5 = r26
            boolean r0 = r0.l(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L_0x01c3
            goto L_0x01b5
        L_0x01a2:
            r28 = r4
            r29 = r5
            r24 = r9
            r27 = r10
            r9 = r23
            r10 = r3
            r23 = r8
            r8 = r21
            r21 = r22
            r22 = 0
        L_0x01b5:
            r5 = 0
            r0 = r30
            r1 = r19
            r2 = r25
            r3 = r20
            r4 = r26
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
        L_0x01c3:
            int r0 = r19.getMeasuredWidth()
            int r0 = r0 + r16
            int r1 = r7.leftMargin
            int r0 = r0 + r1
            int r1 = r7.rightMargin
            int r0 = r0 + r1
            int r0 = java.lang.Math.max(r10, r0)
            int r1 = r19.getMeasuredHeight()
            int r1 = r1 + r17
            int r2 = r7.topMargin
            int r1 = r1 + r2
            int r2 = r7.bottomMargin
            int r1 = r1 + r2
            int r1 = java.lang.Math.max(r9, r1)
            int r2 = r19.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r8, r2)
            r3 = r0
            r0 = r2
            r2 = r1
        L_0x01ee:
            int r1 = r21 + 1
            r8 = r23
            r9 = r24
            r10 = r27
            r4 = r28
            r5 = r29
            r7 = 0
            goto L_0x00b7
        L_0x01fd:
            r8 = r0
            r9 = r2
            r10 = r3
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r8
            r1 = r31
            int r0 = android.view.View.resolveSizeAndState(r10, r1, r0)
            int r1 = r8 << 16
            r2 = r32
            int r1 = android.view.View.resolveSizeAndState(r9, r2, r1)
            r6.setMeasuredDimension(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f9, float f10, boolean z9) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0)) {
                    b bVar = eVar.f1360a;
                }
            }
        }
        return false;
    }

    public final boolean onNestedPreFling(View view, float f9, float f10) {
        b bVar;
        int childCount = getChildCount();
        boolean z9 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f1360a) != null) {
                    z9 |= bVar.m(view);
                }
            }
        }
        return z9;
    }

    public final void onNestedPreScroll(View view, int i6, int i9, int[] iArr) {
        c(view, i6, i9, iArr, 0);
    }

    public final void onNestedScroll(View view, int i6, int i9, int i10, int i11) {
        e(view, i6, i9, i10, i11, 0);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        a(view, view2, i6, 0);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f7980a);
        SparseArray sparseArray = gVar.f1377c;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id2 = childAt.getId();
            b bVar = m(childAt).f1360a;
            if (!(id2 == -1 || bVar == null || (parcelable2 = (Parcelable) sparseArray.get(id2)) == null)) {
                bVar.q(childAt, parcelable2);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [G.g, android.os.Parcelable, b0.b] */
    public final Parcelable onSaveInstanceState() {
        Parcelable r7;
        ? bVar = new C0330b(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id2 = childAt.getId();
            b bVar2 = ((e) childAt.getLayoutParams()).f1360a;
            if (!(id2 == -1 || bVar2 == null || (r7 = bVar2.r(childAt)) == null)) {
                sparseArray.append(id2, r7);
            }
        }
        bVar.f1377c = sparseArray;
        return bVar;
    }

    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        return f(view, view2, i6, 0);
    }

    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3 != false) goto L_0x0018;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.j
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.q(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = 0
            goto L_0x002a
        L_0x0017:
            r3 = 0
        L_0x0018:
            android.view.View r6 = r0.j
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            G.e r6 = (G.e) r6
            G.b r6 = r6.f1360a
            if (r6 == 0) goto L_0x0015
            android.view.View r7 = r0.j
            boolean r6 = r6.u(r7, r1)
        L_0x002a:
            android.view.View r7 = r0.j
            r8 = 0
            if (r7 != 0) goto L_0x0035
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x0048
        L_0x0035:
            if (r3 == 0) goto L_0x0048
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x0048:
            if (r8 == 0) goto L_0x004d
            r8.recycle()
        L_0x004d:
            if (r2 == r4) goto L_0x0052
            r1 = 3
            if (r2 != r1) goto L_0x0055
        L_0x0052:
            r0.s(r5)
        L_0x0055:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(android.view.View r13, int r14) {
        /*
            r12 = this;
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            G.e r0 = (G.e) r0
            android.view.View r1 = r0.f1369k
            if (r1 != 0) goto L_0x0018
            int r2 = r0.f1365f
            r3 = -1
            if (r2 != r3) goto L_0x0010
            goto L_0x0018
        L_0x0010:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete."
            r13.<init>(r14)
            throw r13
        L_0x0018:
            U.d r2 = x
            if (r1 == 0) goto L_0x0068
            android.graphics.Rect r0 = g()
            android.graphics.Rect r9 = g()
            r12.k(r1, r0)     // Catch:{ all -> 0x005a }
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()     // Catch:{ all -> 0x005a }
            G.e r1 = (G.e) r1     // Catch:{ all -> 0x005a }
            int r10 = r13.getMeasuredWidth()     // Catch:{ all -> 0x005a }
            int r11 = r13.getMeasuredHeight()     // Catch:{ all -> 0x005a }
            r3 = r14
            r4 = r0
            r5 = r9
            r6 = r1
            r7 = r10
            r8 = r11
            l(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x005a }
            r12.h(r1, r9, r10, r11)     // Catch:{ all -> 0x005a }
            int r14 = r9.left     // Catch:{ all -> 0x005a }
            int r1 = r9.top     // Catch:{ all -> 0x005a }
            int r3 = r9.right     // Catch:{ all -> 0x005a }
            int r4 = r9.bottom     // Catch:{ all -> 0x005a }
            r13.layout(r14, r1, r3, r4)     // Catch:{ all -> 0x005a }
            r0.setEmpty()
            r2.c(r0)
            r9.setEmpty()
            r2.c(r9)
            goto L_0x01a6
        L_0x005a:
            r13 = move-exception
            r0.setEmpty()
            r2.c(r0)
            r9.setEmpty()
            r2.c(r9)
            throw r13
        L_0x0068:
            int r0 = r0.f1364e
            if (r0 < 0) goto L_0x00fd
            android.view.ViewGroup$LayoutParams r1 = r13.getLayoutParams()
            G.e r1 = (G.e) r1
            int r2 = r1.f1362c
            if (r2 != 0) goto L_0x0079
            r2 = 8388661(0x800035, float:1.1755018E-38)
        L_0x0079:
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r14)
            r3 = r2 & 7
            r2 = r2 & 112(0x70, float:1.57E-43)
            int r4 = r12.getWidth()
            int r5 = r12.getHeight()
            int r6 = r13.getMeasuredWidth()
            int r7 = r13.getMeasuredHeight()
            r8 = 1
            if (r14 != r8) goto L_0x0096
            int r0 = r4 - r0
        L_0x0096:
            int[] r14 = r12.f7189i
            r9 = 0
            if (r14 != 0) goto L_0x00a0
            r12.toString()
        L_0x009e:
            r14 = 0
            goto L_0x00ad
        L_0x00a0:
            if (r0 < 0) goto L_0x00a9
            int r10 = r14.length
            if (r0 < r10) goto L_0x00a6
            goto L_0x00a9
        L_0x00a6:
            r14 = r14[r0]
            goto L_0x00ad
        L_0x00a9:
            r12.toString()
            goto L_0x009e
        L_0x00ad:
            int r14 = r14 - r6
            if (r3 == r8) goto L_0x00b6
            r0 = 5
            if (r3 == r0) goto L_0x00b4
            goto L_0x00b9
        L_0x00b4:
            int r14 = r14 + r6
            goto L_0x00b9
        L_0x00b6:
            int r0 = r6 / 2
            int r14 = r14 + r0
        L_0x00b9:
            r0 = 16
            if (r2 == r0) goto L_0x00c4
            r0 = 80
            if (r2 == r0) goto L_0x00c2
            goto L_0x00c6
        L_0x00c2:
            r9 = r7
            goto L_0x00c6
        L_0x00c4:
            int r9 = r7 / 2
        L_0x00c6:
            int r0 = r12.getPaddingLeft()
            int r2 = r1.leftMargin
            int r0 = r0 + r2
            int r2 = r12.getPaddingRight()
            int r4 = r4 - r2
            int r4 = r4 - r6
            int r2 = r1.rightMargin
            int r4 = r4 - r2
            int r14 = java.lang.Math.min(r14, r4)
            int r14 = java.lang.Math.max(r0, r14)
            int r0 = r12.getPaddingTop()
            int r2 = r1.topMargin
            int r0 = r0 + r2
            int r2 = r12.getPaddingBottom()
            int r5 = r5 - r2
            int r5 = r5 - r7
            int r1 = r1.bottomMargin
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r9, r5)
            int r0 = java.lang.Math.max(r0, r1)
            int r6 = r6 + r14
            int r7 = r7 + r0
            r13.layout(r14, r0, r6, r7)
            goto L_0x01a6
        L_0x00fd:
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            G.e r0 = (G.e) r0
            android.graphics.Rect r1 = g()
            int r3 = r12.getPaddingLeft()
            int r4 = r0.leftMargin
            int r3 = r3 + r4
            int r4 = r12.getPaddingTop()
            int r5 = r0.topMargin
            int r4 = r4 + r5
            int r5 = r12.getWidth()
            int r6 = r12.getPaddingRight()
            int r5 = r5 - r6
            int r6 = r0.rightMargin
            int r5 = r5 - r6
            int r6 = r12.getHeight()
            int r7 = r12.getPaddingBottom()
            int r6 = r6 - r7
            int r7 = r0.bottomMargin
            int r6 = r6 - r7
            r1.set(r3, r4, r5, r6)
            androidx.core.view.WindowInsetsCompat r3 = r12.f7193n
            if (r3 == 0) goto L_0x016c
            boolean r3 = androidx.core.view.ViewCompat.p(r12)
            if (r3 == 0) goto L_0x016c
            boolean r3 = androidx.core.view.ViewCompat.p(r13)
            if (r3 != 0) goto L_0x016c
            int r3 = r1.left
            androidx.core.view.WindowInsetsCompat r4 = r12.f7193n
            int r4 = r4.i()
            int r4 = r4 + r3
            r1.left = r4
            int r3 = r1.top
            androidx.core.view.WindowInsetsCompat r4 = r12.f7193n
            int r4 = r4.k()
            int r4 = r4 + r3
            r1.top = r4
            int r3 = r1.right
            androidx.core.view.WindowInsetsCompat r4 = r12.f7193n
            int r4 = r4.j()
            int r3 = r3 - r4
            r1.right = r3
            int r3 = r1.bottom
            androidx.core.view.WindowInsetsCompat r4 = r12.f7193n
            int r4 = r4.h()
            int r3 = r3 - r4
            r1.bottom = r3
        L_0x016c:
            android.graphics.Rect r9 = g()
            int r0 = r0.f1362c
            r3 = r0 & 7
            if (r3 != 0) goto L_0x017a
            r3 = 8388611(0x800003, float:1.1754948E-38)
            r0 = r0 | r3
        L_0x017a:
            r3 = r0 & 112(0x70, float:1.57E-43)
            if (r3 != 0) goto L_0x0180
            r0 = r0 | 48
        L_0x0180:
            r3 = r0
            int r4 = r13.getMeasuredWidth()
            int r5 = r13.getMeasuredHeight()
            r6 = r1
            r7 = r9
            r8 = r14
            android.view.Gravity.apply(r3, r4, r5, r6, r7, r8)
            int r14 = r9.left
            int r0 = r9.top
            int r3 = r9.right
            int r4 = r9.bottom
            r13.layout(r14, r0, r3, r4)
            r1.setEmpty()
            r2.c(r1)
            r9.setEmpty()
            r2.c(r9)
        L_0x01a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.p(android.view.View, int):void");
    }

    public final boolean q(MotionEvent motionEvent, int i6) {
        int i9;
        MotionEvent motionEvent2 = motionEvent;
        int i10 = i6;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f7183c;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            if (isChildrenDrawingOrderEnabled) {
                i9 = getChildDrawingOrder(childCount, i11);
            } else {
                i9 = i11;
            }
            arrayList.add(getChildAt(i9));
        }
        h hVar = f7180w;
        if (hVar != null) {
            Collections.sort(arrayList, hVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent3 = null;
        boolean z9 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) arrayList.get(i12);
            b bVar = ((e) view.getLayoutParams()).f1360a;
            if (z9 && actionMasked != 0) {
                if (bVar != null) {
                    if (motionEvent3 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent3 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i10 == 0) {
                        bVar.j(this, view, motionEvent3);
                    } else if (i10 == 1) {
                        bVar.u(view, motionEvent3);
                    }
                }
            } else if (!z9 && bVar != null) {
                if (i10 == 0) {
                    z9 = bVar.j(this, view, motionEvent2);
                } else if (i10 == 1) {
                    z9 = bVar.u(view, motionEvent2);
                }
                if (z9) {
                    this.j = view;
                }
            }
        }
        arrayList.clear();
        return z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00de, code lost:
        r12 = androidx.core.view.ViewCompat.s(r15);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r() {
        /*
            r15 = this;
            java.util.ArrayList r0 = r15.f7181a
            r0.clear()
            I4.w r1 = r15.f7182b
            java.lang.Object r2 = r1.f2684c
            u.i r2 = (u.i) r2
            int r3 = r2.f23408c
            r4 = 0
            r5 = 0
        L_0x000f:
            java.lang.Object r6 = r1.f2683b
            U.c r6 = (U.c) r6
            if (r5 >= r3) goto L_0x0026
            java.lang.Object r7 = r2.j(r5)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            if (r7 == 0) goto L_0x0023
            r7.clear()
            r6.c(r7)
        L_0x0023:
            int r5 = r5 + 1
            goto L_0x000f
        L_0x0026:
            r2.clear()
            int r2 = r15.getChildCount()
            r3 = 0
        L_0x002e:
            java.lang.Object r5 = r1.f2684c
            u.i r5 = (u.i) r5
            if (r3 >= r2) goto L_0x016d
            android.view.View r7 = r15.getChildAt(r3)
            G.e r8 = m(r7)
            int r9 = r8.f1365f
            r10 = 0
            r11 = -1
            if (r9 != r11) goto L_0x0048
            r8.f1370l = r10
            r8.f1369k = r10
            goto L_0x00c7
        L_0x0048:
            android.view.View r11 = r8.f1369k
            if (r11 == 0) goto L_0x0074
            int r11 = r11.getId()
            if (r11 == r9) goto L_0x0053
            goto L_0x0074
        L_0x0053:
            android.view.View r11 = r8.f1369k
            android.view.ViewParent r12 = r11.getParent()
        L_0x0059:
            if (r12 == r15) goto L_0x0071
            if (r12 == 0) goto L_0x006c
            if (r12 != r7) goto L_0x0060
            goto L_0x006c
        L_0x0060:
            boolean r13 = r12 instanceof android.view.View
            if (r13 == 0) goto L_0x0067
            r11 = r12
            android.view.View r11 = (android.view.View) r11
        L_0x0067:
            android.view.ViewParent r12 = r12.getParent()
            goto L_0x0059
        L_0x006c:
            r8.f1370l = r10
            r8.f1369k = r10
            goto L_0x0074
        L_0x0071:
            r8.f1370l = r11
            goto L_0x00c7
        L_0x0074:
            android.view.View r11 = r15.findViewById(r9)
            r8.f1369k = r11
            if (r11 == 0) goto L_0x00bd
            if (r11 != r15) goto L_0x0091
            boolean r9 = r15.isInEditMode()
            if (r9 == 0) goto L_0x0089
            r8.f1370l = r10
            r8.f1369k = r10
            goto L_0x00c7
        L_0x0089:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "View can not be anchored to the the parent CoordinatorLayout"
            r0.<init>(r1)
            throw r0
        L_0x0091:
            android.view.ViewParent r9 = r11.getParent()
        L_0x0095:
            if (r9 == r15) goto L_0x00ba
            if (r9 == 0) goto L_0x00ba
            if (r9 != r7) goto L_0x00ae
            boolean r9 = r15.isInEditMode()
            if (r9 == 0) goto L_0x00a6
            r8.f1370l = r10
            r8.f1369k = r10
            goto L_0x00c7
        L_0x00a6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Anchor must not be a descendant of the anchored view"
            r0.<init>(r1)
            throw r0
        L_0x00ae:
            boolean r12 = r9 instanceof android.view.View
            if (r12 == 0) goto L_0x00b5
            r11 = r9
            android.view.View r11 = (android.view.View) r11
        L_0x00b5:
            android.view.ViewParent r9 = r9.getParent()
            goto L_0x0095
        L_0x00ba:
            r8.f1370l = r11
            goto L_0x00c7
        L_0x00bd:
            boolean r11 = r15.isInEditMode()
            if (r11 == 0) goto L_0x0149
            r8.f1370l = r10
            r8.f1369k = r10
        L_0x00c7:
            boolean r9 = r5.containsKey(r7)
            if (r9 != 0) goto L_0x00d0
            r5.put(r7, r10)
        L_0x00d0:
            r9 = 0
        L_0x00d1:
            if (r9 >= r2) goto L_0x0145
            if (r9 != r3) goto L_0x00d6
            goto L_0x013a
        L_0x00d6:
            android.view.View r11 = r15.getChildAt(r9)
            android.view.View r12 = r8.f1370l
            if (r11 == r12) goto L_0x0104
            int r12 = androidx.core.view.ViewCompat.s(r15)
            android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
            G.e r13 = (G.e) r13
            int r13 = r13.f1366g
            int r13 = android.view.Gravity.getAbsoluteGravity(r13, r12)
            if (r13 == 0) goto L_0x00fa
            int r14 = r8.f1367h
            int r12 = android.view.Gravity.getAbsoluteGravity(r14, r12)
            r12 = r12 & r13
            if (r12 != r13) goto L_0x00fa
            goto L_0x0104
        L_0x00fa:
            G.b r12 = r8.f1360a
            if (r12 == 0) goto L_0x013a
            boolean r12 = r12.f(r7, r11)
            if (r12 == 0) goto L_0x013a
        L_0x0104:
            boolean r12 = r5.containsKey(r11)
            if (r12 != 0) goto L_0x0113
            boolean r12 = r5.containsKey(r11)
            if (r12 != 0) goto L_0x0113
            r5.put(r11, r10)
        L_0x0113:
            boolean r12 = r5.containsKey(r11)
            if (r12 == 0) goto L_0x013d
            boolean r12 = r5.containsKey(r7)
            if (r12 == 0) goto L_0x013d
            java.lang.Object r12 = r5.get(r11)
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            if (r12 != 0) goto L_0x0137
            java.lang.Object r12 = r6.a()
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            if (r12 != 0) goto L_0x0134
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L_0x0134:
            r5.put(r11, r12)
        L_0x0137:
            r12.add(r7)
        L_0x013a:
            int r9 = r9 + 1
            goto L_0x00d1
        L_0x013d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "All nodes must be present in the graph before being added as an edge"
            r0.<init>(r1)
            throw r0
        L_0x0145:
            int r3 = r3 + 1
            goto L_0x002e
        L_0x0149:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find CoordinatorLayout descendant view with id "
            r1.<init>(r2)
            android.content.res.Resources r2 = r15.getResources()
            java.lang.String r2 = r2.getResourceName(r9)
            r1.append(r2)
            java.lang.String r2 = " to anchor view "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x016d:
            java.lang.Object r2 = r1.f2685d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.clear()
            java.lang.Object r3 = r1.f2686e
            java.util.HashSet r3 = (java.util.HashSet) r3
            r3.clear()
            int r6 = r5.f23408c
        L_0x017d:
            if (r4 >= r6) goto L_0x0189
            java.lang.Object r7 = r5.f(r4)
            r1.f(r7, r2, r3)
            int r4 = r4 + 1
            goto L_0x017d
        L_0x0189:
            r0.addAll(r2)
            java.util.Collections.reverse(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.r():void");
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        b bVar = ((e) view.getLayoutParams()).f1360a;
        if (bVar != null) {
            bVar.p(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z9);
    }

    public final void requestDisallowInterceptTouchEvent(boolean z9) {
        super.requestDisallowInterceptTouchEvent(z9);
        if (z9 && !this.f7187g) {
            s(false);
            this.f7187g = true;
        }
    }

    public final void s(boolean z9) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            b bVar = ((e) childAt.getLayoutParams()).f1360a;
            if (bVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z9) {
                    bVar.j(this, childAt, obtain);
                } else {
                    bVar.u(childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            ((e) getChildAt(i9).getLayoutParams()).getClass();
        }
        this.j = null;
        this.f7187g = false;
    }

    public void setFitsSystemWindows(boolean z9) {
        super.setFitsSystemWindows(z9);
        v();
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f7196q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        boolean z9;
        Drawable drawable2 = this.f7195p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f7195p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f7195p.setState(getDrawableState());
                }
                com.bumptech.glide.d.A(this.f7195p, ViewCompat.s(this));
                Drawable drawable4 = this.f7195p;
                if (getVisibility() == 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                drawable4.setVisible(z9, false);
                this.f7195p.setCallback(this);
            }
            ViewCompat.T(this);
        }
    }

    public void setStatusBarBackgroundColor(int i6) {
        setStatusBarBackground(new ColorDrawable(i6));
    }

    public void setStatusBarBackgroundResource(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = K.e.e(getContext(), i6);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    public void setVisibility(int i6) {
        boolean z9;
        super.setVisibility(i6);
        if (i6 == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        Drawable drawable = this.f7195p;
        if (drawable != null && drawable.isVisible() != z9) {
            this.f7195p.setVisible(z9, false);
        }
    }

    public final void v() {
        if (ViewCompat.p(this)) {
            if (this.f7197r == null) {
                this.f7197r = new C1868e(this, 3);
            }
            ViewCompat.m0(this, this.f7197r);
            setSystemUiVisibility(1280);
            return;
        }
        ViewCompat.m0(this, (C0204n) null);
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f7195p) {
            return true;
        }
        return false;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new e((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new e(layoutParams);
    }
}
