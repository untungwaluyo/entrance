package H0;

import C.c;
import G0.a;
import L8.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public abstract class Y {

    /* renamed from: a  reason: collision with root package name */
    public c f1597a;

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f1598b;

    /* renamed from: c  reason: collision with root package name */
    public final io.sentry.internal.debugmeta.c f1599c;

    /* renamed from: d  reason: collision with root package name */
    public final io.sentry.internal.debugmeta.c f1600d;

    /* renamed from: e  reason: collision with root package name */
    public F f1601e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1602f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1603g = false;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f1604h = true;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f1605i = true;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1606k;

    /* renamed from: l  reason: collision with root package name */
    public int f1607l;

    /* renamed from: m  reason: collision with root package name */
    public int f1608m;

    /* renamed from: n  reason: collision with root package name */
    public int f1609n;

    /* renamed from: o  reason: collision with root package name */
    public int f1610o;

    public Y() {
        K4.c cVar = new K4.c((Object) this, 5);
        h hVar = new h((Object) this, 6);
        this.f1599c = new io.sentry.internal.debugmeta.c((y0) cVar);
        this.f1600d = new io.sentry.internal.debugmeta.c((y0) hVar);
    }

    public static int A(View view) {
        Rect rect = ((Z) view.getLayoutParams()).f1612b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int G(View view) {
        return ((Z) view.getLayoutParams()).f1611a.b();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [H0.X, java.lang.Object] */
    public static X H(Context context, AttributeSet attributeSet, int i6, int i9) {
        ? obj = new Object();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1382a, i6, i9);
        obj.f1593a = obtainStyledAttributes.getInt(0, 1);
        obj.f1594b = obtainStyledAttributes.getInt(10, 1);
        obj.f1595c = obtainStyledAttributes.getBoolean(9, false);
        obj.f1596d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return obj;
    }

    public static boolean L(int i6, int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (i10 > 0 && i6 != i10) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode == 1073741824 && size == i6) {
                return true;
            }
            return false;
        } else if (size >= i6) {
            return true;
        } else {
            return false;
        }
    }

    public static void M(View view, int i6, int i9, int i10, int i11) {
        Z z9 = (Z) view.getLayoutParams();
        Rect rect = z9.f1612b;
        view.layout(i6 + rect.left + z9.leftMargin, i9 + rect.top + z9.topMargin, (i10 - rect.right) - z9.rightMargin, (i11 - rect.bottom) - z9.bottomMargin);
    }

    public static int g(int i6, int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(size, Math.max(i9, i10));
        }
        if (mode != 1073741824) {
            return Math.max(i9, i10);
        }
        return size;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0019, code lost:
        if (r5 == 1073741824) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int w(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L_0x001e
            if (r7 < 0) goto L_0x0013
        L_0x0010:
            r5 = 1073741824(0x40000000, float:2.0)
            goto L_0x0031
        L_0x0013:
            if (r7 != r1) goto L_0x001b
            if (r5 == r2) goto L_0x0023
            if (r5 == 0) goto L_0x001b
            if (r5 == r3) goto L_0x0023
        L_0x001b:
            r5 = 0
            r7 = 0
            goto L_0x0031
        L_0x001e:
            if (r7 < 0) goto L_0x0021
            goto L_0x0010
        L_0x0021:
            if (r7 != r1) goto L_0x0025
        L_0x0023:
            r7 = r4
            goto L_0x0031
        L_0x0025:
            if (r7 != r0) goto L_0x001b
            if (r5 == r2) goto L_0x002e
            if (r5 != r3) goto L_0x002c
            goto L_0x002e
        L_0x002c:
            r5 = 0
            goto L_0x0023
        L_0x002e:
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0023
        L_0x0031:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.Y.w(int, int, int, int, boolean):int");
    }

    public static int z(View view) {
        Rect rect = ((Z) view.getLayoutParams()).f1612b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public boolean A0() {
        return false;
    }

    public final int B() {
        O o5;
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            o5 = recyclerView.getAdapter();
        } else {
            o5 = null;
        }
        if (o5 != null) {
            return o5.a();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int I(e0 e0Var, k0 k0Var) {
        return -1;
    }

    public final void J(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((Z) view.getLayoutParams()).f1612b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (!(this.f1598b == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
            RectF rectF = this.f1598b.f7766l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean K();

    public void N(int i6) {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            int q5 = recyclerView.f7761f.q();
            for (int i9 = 0; i9 < q5; i9++) {
                recyclerView.f7761f.p(i9).offsetLeftAndRight(i6);
            }
        }
    }

    public void O(int i6) {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            int q5 = recyclerView.f7761f.q();
            for (int i9 = 0; i9 < q5; i9++) {
                recyclerView.f7761f.p(i9).offsetTopAndBottom(i6);
            }
        }
    }

    public abstract void R(RecyclerView recyclerView);

    public abstract View S(View view, int i6, e0 e0Var, k0 k0Var);

    public void T(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1598b;
        e0 e0Var = recyclerView.f7758c;
        k0 k0Var = recyclerView.v0;
        if (recyclerView != null && accessibilityEvent != null) {
            boolean z9 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1598b.canScrollVertically(-1) && !this.f1598b.canScrollHorizontally(-1) && !this.f1598b.canScrollHorizontally(1)) {
                z9 = false;
            }
            accessibilityEvent.setScrollable(z9);
            O o5 = this.f1598b.f7767m;
            if (o5 != null) {
                accessibilityEvent.setItemCount(o5.a());
            }
        }
    }

    public void U(e0 e0Var, k0 k0Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.f1598b.canScrollVertically(-1) || this.f1598b.canScrollHorizontally(-1)) {
            accessibilityNodeInfoCompat.a(8192);
            accessibilityNodeInfoCompat.v0(true);
        }
        if (this.f1598b.canScrollVertically(1) || this.f1598b.canScrollHorizontally(1)) {
            accessibilityNodeInfoCompat.a(4096);
            accessibilityNodeInfoCompat.v0(true);
        }
        accessibilityNodeInfoCompat.d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.b(I(e0Var, k0Var), x(e0Var, k0Var), false, 0));
    }

    public final void W(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        o0 L9 = RecyclerView.L(view);
        if (L9 != null && !L9.i() && !((ArrayList) this.f1597a.f463b).contains(L9.f1737a)) {
            RecyclerView recyclerView = this.f1598b;
            V(recyclerView.f7758c, recyclerView.v0, view, accessibilityNodeInfoCompat);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.view.View r9, int r10, boolean r11) {
        /*
            r8 = this;
            H0.o0 r0 = androidx.recyclerview.widget.RecyclerView.L(r9)
            r1 = 1
            if (r11 != 0) goto L_0x0016
            boolean r11 = r0.i()
            if (r11 == 0) goto L_0x000e
            goto L_0x0016
        L_0x000e:
            androidx.recyclerview.widget.RecyclerView r11 = r8.f1598b
            io.sentry.internal.debugmeta.c r11 = r11.f7762g
            r11.I(r0)
            goto L_0x0032
        L_0x0016:
            androidx.recyclerview.widget.RecyclerView r11 = r8.f1598b
            io.sentry.internal.debugmeta.c r11 = r11.f7762g
            java.lang.Object r11 = r11.f18995b
            u.i r11 = (u.i) r11
            java.lang.Object r2 = r11.get(r0)
            H0.z0 r2 = (H0.z0) r2
            if (r2 != 0) goto L_0x002d
            H0.z0 r2 = H0.z0.a()
            r11.put(r0, r2)
        L_0x002d:
            int r11 = r2.f1866a
            r11 = r11 | r1
            r2.f1866a = r11
        L_0x0032:
            android.view.ViewGroup$LayoutParams r11 = r9.getLayoutParams()
            H0.Z r11 = (H0.Z) r11
            boolean r2 = r0.q()
            r3 = 0
            if (r2 != 0) goto L_0x012d
            boolean r2 = r0.j()
            if (r2 == 0) goto L_0x0047
            goto L_0x012d
        L_0x0047:
            android.view.ViewParent r2 = r9.getParent()
            androidx.recyclerview.widget.RecyclerView r4 = r8.f1598b
            r5 = -1
            if (r2 != r4) goto L_0x0108
            C.c r2 = r8.f1597a
            java.lang.Object r4 = r2.f464c
            L8.h r4 = (L8.h) r4
            java.lang.Object r4 = r4.f3856b
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            int r4 = r4.indexOfChild(r9)
            if (r4 != r5) goto L_0x0062
        L_0x0060:
            r4 = -1
            goto L_0x0072
        L_0x0062:
            java.lang.Object r2 = r2.f465d
            H0.h r2 = (H0.C0010h) r2
            boolean r6 = r2.d(r4)
            if (r6 == 0) goto L_0x006d
            goto L_0x0060
        L_0x006d:
            int r2 = r2.b(r4)
            int r4 = r4 - r2
        L_0x0072:
            if (r10 != r5) goto L_0x007a
            C.c r10 = r8.f1597a
            int r10 = r10.q()
        L_0x007a:
            if (r4 == r5) goto L_0x00ec
            if (r4 == r10) goto L_0x0148
            androidx.recyclerview.widget.RecyclerView r9 = r8.f1598b
            H0.Y r9 = r9.f7768n
            android.view.View r2 = r9.u(r4)
            if (r2 == 0) goto L_0x00cf
            r9.u(r4)
            C.c r5 = r9.f1597a
            r5.o(r4)
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            H0.Z r4 = (H0.Z) r4
            H0.o0 r5 = androidx.recyclerview.widget.RecyclerView.L(r2)
            boolean r6 = r5.i()
            if (r6 == 0) goto L_0x00bd
            androidx.recyclerview.widget.RecyclerView r6 = r9.f1598b
            io.sentry.internal.debugmeta.c r6 = r6.f7762g
            java.lang.Object r6 = r6.f18995b
            u.i r6 = (u.i) r6
            java.lang.Object r7 = r6.get(r5)
            H0.z0 r7 = (H0.z0) r7
            if (r7 != 0) goto L_0x00b7
            H0.z0 r7 = H0.z0.a()
            r6.put(r5, r7)
        L_0x00b7:
            int r6 = r7.f1866a
            r1 = r1 | r6
            r7.f1866a = r1
            goto L_0x00c4
        L_0x00bd:
            androidx.recyclerview.widget.RecyclerView r1 = r9.f1598b
            io.sentry.internal.debugmeta.c r1 = r1.f7762g
            r1.I(r5)
        L_0x00c4:
            C.c r9 = r9.f1597a
            boolean r1 = r5.i()
            r9.l(r2, r10, r4, r1)
            goto L_0x0148
        L_0x00cf:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot move a child from non-existing index:"
            r11.<init>(r0)
            r11.append(r4)
            androidx.recyclerview.widget.RecyclerView r9 = r9.f1598b
            java.lang.String r9 = r9.toString()
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        L_0x00ec:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Added View has RecyclerView as parent but view is not a real child. Unfiltered index:"
            r11.<init>(r0)
            androidx.recyclerview.widget.RecyclerView r0 = r8.f1598b
            int r9 = r0.indexOfChild(r9)
            r11.append(r9)
            androidx.recyclerview.widget.RecyclerView r9 = r8.f1598b
            java.lang.String r9 = A1.c.i(r9, r11)
            r10.<init>(r9)
            throw r10
        L_0x0108:
            C.c r2 = r8.f1597a
            r2.k(r9, r10, r3)
            r11.f1613c = r1
            H0.F r10 = r8.f1601e
            if (r10 == 0) goto L_0x0148
            boolean r1 = r10.f1557e
            if (r1 == 0) goto L_0x0148
            androidx.recyclerview.widget.RecyclerView r1 = r10.f1554b
            r1.getClass()
            H0.o0 r1 = androidx.recyclerview.widget.RecyclerView.L(r9)
            if (r1 == 0) goto L_0x0126
            int r5 = r1.b()
        L_0x0126:
            int r1 = r10.f1553a
            if (r5 != r1) goto L_0x0148
            r10.f1558f = r9
            goto L_0x0148
        L_0x012d:
            boolean r1 = r0.j()
            if (r1 == 0) goto L_0x0139
            H0.e0 r1 = r0.f1749n
            r1.l(r0)
            goto L_0x013f
        L_0x0139:
            int r1 = r0.j
            r1 = r1 & -33
            r0.j = r1
        L_0x013f:
            C.c r1 = r8.f1597a
            android.view.ViewGroup$LayoutParams r2 = r9.getLayoutParams()
            r1.l(r9, r10, r2, r3)
        L_0x0148:
            boolean r9 = r11.f1614d
            if (r9 == 0) goto L_0x015c
            boolean r9 = androidx.recyclerview.widget.RecyclerView.f7711P0
            if (r9 == 0) goto L_0x0155
            H0.o0 r9 = r11.f1611a
            java.util.Objects.toString(r9)
        L_0x0155:
            android.view.View r9 = r0.f1737a
            r9.invalidate()
            r11.f1614d = r3
        L_0x015c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.Y.b(android.view.View, int, boolean):void");
    }

    public void c(String str) {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            recyclerView.k(str);
        }
    }

    public abstract void c0(e0 e0Var, k0 k0Var);

    public abstract boolean d();

    public abstract void d0(k0 k0Var);

    public abstract boolean e();

    public boolean f(Z z9) {
        if (z9 != null) {
            return true;
        }
        return false;
    }

    public Parcelable f0() {
        return null;
    }

    public final void h0(e0 e0Var) {
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            if (!RecyclerView.L(u(v9)).p()) {
                View u9 = u(v9);
                k0(v9);
                e0Var.h(u9);
            }
        }
    }

    public final void i0(e0 e0Var) {
        ArrayList arrayList;
        int size = e0Var.f1642a.size();
        int i6 = size - 1;
        while (true) {
            arrayList = e0Var.f1642a;
            if (i6 < 0) {
                break;
            }
            View view = ((o0) arrayList.get(i6)).f1737a;
            o0 L9 = RecyclerView.L(view);
            if (!L9.p()) {
                L9.o(false);
                if (L9.k()) {
                    this.f1598b.removeDetachedView(view, false);
                }
                V v9 = this.f1598b.f7742L;
                if (v9 != null) {
                    v9.d(L9);
                }
                L9.o(true);
                o0 L10 = RecyclerView.L(view);
                L10.f1749n = null;
                L10.f1750o = false;
                L10.j &= -33;
                e0Var.i(L10);
            }
            i6--;
        }
        arrayList.clear();
        ArrayList arrayList2 = e0Var.f1643b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f1598b.invalidate();
        }
    }

    public abstract int j(k0 k0Var);

    public final void j0(View view, e0 e0Var) {
        c cVar = this.f1597a;
        h hVar = (h) cVar.f464c;
        int indexOfChild = ((RecyclerView) hVar.f3856b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((C0010h) cVar.f465d).f(indexOfChild)) {
                cVar.E(view);
            }
            hVar.D(indexOfChild);
        }
        e0Var.h(view);
    }

    public abstract int k(k0 k0Var);

    public final void k0(int i6) {
        if (u(i6) != null) {
            c cVar = this.f1597a;
            int s3 = cVar.s(i6);
            h hVar = (h) cVar.f464c;
            View childAt = ((RecyclerView) hVar.f3856b).getChildAt(s3);
            if (childAt != null) {
                if (((C0010h) cVar.f465d).f(s3)) {
                    cVar.E(childAt);
                }
                hVar.D(s3);
            }
        }
    }

    public abstract int l(k0 k0Var);

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00ad, code lost:
        if ((r5.bottom - r10) > r2) goto L_0x00b0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean l0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.D()
            int r1 = r8.F()
            int r2 = r8.f1609n
            int r3 = r8.E()
            int r2 = r2 - r3
            int r3 = r8.f1610o
            int r4 = r8.C()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            androidx.recyclerview.widget.RecyclerView r3 = r8.f1598b
            int r3 = androidx.core.view.ViewCompat.s(r3)
            r7 = 1
            if (r3 != r7) goto L_0x005e
            if (r2 == 0) goto L_0x0059
            goto L_0x0066
        L_0x0059:
            int r2 = java.lang.Math.max(r6, r10)
            goto L_0x0066
        L_0x005e:
            if (r6 == 0) goto L_0x0061
            goto L_0x0065
        L_0x0061:
            int r6 = java.lang.Math.min(r4, r2)
        L_0x0065:
            r2 = r6
        L_0x0066:
            if (r1 == 0) goto L_0x0069
            goto L_0x006d
        L_0x0069:
            int r1 = java.lang.Math.min(r5, r11)
        L_0x006d:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto L_0x00b0
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L_0x007e
            goto L_0x00b5
        L_0x007e:
            int r1 = r8.D()
            int r2 = r8.F()
            int r3 = r8.f1609n
            int r4 = r8.E()
            int r3 = r3 - r4
            int r4 = r8.f1610o
            int r5 = r8.C()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.f1598b
            android.graphics.Rect r5 = r5.j
            r8.y(r13, r5)
            int r13 = r5.left
            int r13 = r13 - r11
            if (r13 >= r3) goto L_0x00b5
            int r13 = r5.right
            int r13 = r13 - r11
            if (r13 <= r1) goto L_0x00b5
            int r13 = r5.top
            int r13 = r13 - r10
            if (r13 >= r4) goto L_0x00b5
            int r13 = r5.bottom
            int r13 = r13 - r10
            if (r13 > r2) goto L_0x00b0
            goto L_0x00b5
        L_0x00b0:
            if (r11 != 0) goto L_0x00b6
            if (r10 == 0) goto L_0x00b5
            goto L_0x00b6
        L_0x00b5:
            return r0
        L_0x00b6:
            if (r12 == 0) goto L_0x00bc
            r9.scrollBy(r11, r10)
            goto L_0x00bf
        L_0x00bc:
            r9.h0(r11, r10, r0)
        L_0x00bf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.Y.l0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public abstract int m(k0 k0Var);

    public final void m0() {
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int n(k0 k0Var);

    public abstract int n0(int i6, e0 e0Var, k0 k0Var);

    public abstract int o(k0 k0Var);

    public abstract void o0(int i6);

    public final void p(e0 e0Var) {
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            View u9 = u(v9);
            o0 L9 = RecyclerView.L(u9);
            if (L9.p()) {
                if (RecyclerView.f7711P0) {
                    L9.toString();
                }
            } else if (!L9.g() || L9.i() || this.f1598b.f7767m.f1583b) {
                u(v9);
                this.f1597a.o(v9);
                e0Var.j(u9);
                this.f1598b.f7762g.I(L9);
            } else {
                k0(v9);
                e0Var.i(L9);
            }
        }
    }

    public abstract int p0(int i6, e0 e0Var, k0 k0Var);

    public View q(int i6) {
        int v9 = v();
        for (int i9 = 0; i9 < v9; i9++) {
            View u9 = u(i9);
            o0 L9 = RecyclerView.L(u9);
            if (L9 != null && L9.b() == i6 && !L9.p() && (this.f1598b.v0.f1694g || !L9.i())) {
                return u9;
            }
        }
        return null;
    }

    public final void q0(RecyclerView recyclerView) {
        r0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public abstract Z r();

    public final void r0(int i6, int i9) {
        this.f1609n = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        this.f1607l = mode;
        if (mode == 0 && !RecyclerView.f7714S0) {
            this.f1609n = 0;
        }
        this.f1610o = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i9);
        this.f1608m = mode2;
        if (mode2 == 0 && !RecyclerView.f7714S0) {
            this.f1610o = 0;
        }
    }

    public Z s(Context context, AttributeSet attributeSet) {
        return new Z(context, attributeSet);
    }

    public void s0(Rect rect, int i6, int i9) {
        int E9 = E() + D() + rect.width();
        int C2 = C() + F() + rect.height();
        this.f1598b.setMeasuredDimension(g(i6, E9, ViewCompat.u(this.f1598b)), g(i9, C2, ViewCompat.t(this.f1598b)));
    }

    public Z t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof Z) {
            return new Z((Z) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new Z((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new Z(layoutParams);
    }

    public final void t0(int i6, int i9) {
        int v9 = v();
        if (v9 == 0) {
            this.f1598b.q(i6, i9);
            return;
        }
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MAX_VALUE;
        for (int i14 = 0; i14 < v9; i14++) {
            View u9 = u(i14);
            Rect rect = this.f1598b.j;
            y(u9, rect);
            int i15 = rect.left;
            if (i15 < i12) {
                i12 = i15;
            }
            int i16 = rect.right;
            if (i16 > i10) {
                i10 = i16;
            }
            int i17 = rect.top;
            if (i17 < i13) {
                i13 = i17;
            }
            int i18 = rect.bottom;
            if (i18 > i11) {
                i11 = i18;
            }
        }
        this.f1598b.j.set(i12, i13, i10, i11);
        s0(this.f1598b.j, i6, i9);
    }

    public final View u(int i6) {
        c cVar = this.f1597a;
        if (cVar != null) {
            return cVar.p(i6);
        }
        return null;
    }

    public final void u0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1598b = null;
            this.f1597a = null;
            this.f1609n = 0;
            this.f1610o = 0;
        } else {
            this.f1598b = recyclerView;
            this.f1597a = recyclerView.f7761f;
            this.f1609n = recyclerView.getWidth();
            this.f1610o = recyclerView.getHeight();
        }
        this.f1607l = 1073741824;
        this.f1608m = 1073741824;
    }

    public final int v() {
        c cVar = this.f1597a;
        if (cVar != null) {
            return cVar.q();
        }
        return 0;
    }

    public final boolean v0(View view, int i6, int i9, Z z9) {
        if (view.isLayoutRequested() || !this.f1604h || !L(view.getWidth(), i6, z9.width) || !L(view.getHeight(), i9, z9.height)) {
            return true;
        }
        return false;
    }

    public boolean w0() {
        return false;
    }

    public int x(e0 e0Var, k0 k0Var) {
        return -1;
    }

    public final boolean x0(View view, int i6, int i9, Z z9) {
        if (!this.f1604h || !L(view.getMeasuredWidth(), i6, z9.width) || !L(view.getMeasuredHeight(), i9, z9.height)) {
            return true;
        }
        return false;
    }

    public void y(View view, Rect rect) {
        boolean z9 = RecyclerView.f7710O0;
        Z z10 = (Z) view.getLayoutParams();
        Rect rect2 = z10.f1612b;
        rect.set((view.getLeft() - rect2.left) - z10.leftMargin, (view.getTop() - rect2.top) - z10.topMargin, view.getRight() + rect2.right + z10.rightMargin, view.getBottom() + rect2.bottom + z10.bottomMargin);
    }

    public abstract void y0(RecyclerView recyclerView, int i6);

    public final void z0(F f9) {
        F f10 = this.f1601e;
        if (!(f10 == null || f9 == f10 || !f10.f1557e)) {
            f10.i();
        }
        this.f1601e = f9;
        RecyclerView recyclerView = this.f1598b;
        n0 n0Var = recyclerView.f7777s0;
        n0Var.f1723g.removeCallbacks(n0Var);
        n0Var.f1719c.abortAnimation();
        f9.f1554b = recyclerView;
        f9.f1555c = this;
        int i6 = f9.f1553a;
        if (i6 != -1) {
            recyclerView.v0.f1688a = i6;
            f9.f1557e = true;
            f9.f1556d = true;
            f9.f1558f = recyclerView.f7768n.q(i6);
            f9.f1554b.f7777s0.b();
            return;
        }
        throw new IllegalArgumentException("Invalid target position");
    }

    public void P() {
    }

    public void Y() {
    }

    public void Q(RecyclerView recyclerView) {
    }

    public void e0(Parcelable parcelable) {
    }

    public void g0(int i6) {
    }

    public void X(int i6, int i9) {
    }

    public void Z(int i6, int i9) {
    }

    public void a0(int i6, int i9) {
    }

    public void b0(int i6, int i9) {
    }

    public void i(int i6, C0024w wVar) {
    }

    public void V(e0 e0Var, k0 k0Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    public void h(int i6, int i9, k0 k0Var, C0024w wVar) {
    }
}
