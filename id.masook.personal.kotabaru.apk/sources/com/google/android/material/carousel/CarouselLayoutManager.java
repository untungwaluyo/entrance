package com.google.android.material.carousel;

import H0.K;
import H0.Y;
import H0.Z;
import H0.e0;
import H0.j0;
import H0.k0;
import S0.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import g3.C0975a;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.j;
import m0.c;
import p3.C1582a;
import p3.C1583b;
import p3.C1584c;

public class CarouselLayoutManager extends Y implements j0 {

    /* renamed from: p  reason: collision with root package name */
    public final c f13894p;

    /* renamed from: q  reason: collision with root package name */
    public b f13895q;

    /* renamed from: r  reason: collision with root package name */
    public final View.OnLayoutChangeListener f13896r;

    public CarouselLayoutManager() {
        c cVar = new c();
        new C1583b();
        this.f13896r = new C1582a(this);
        this.f13894p = cVar;
        m0();
        D0(0);
    }

    public final boolean B0() {
        if (this.f13895q.f5257a == 0) {
            return true;
        }
        return false;
    }

    public final boolean C0() {
        if (!B0() || ViewCompat.s(this.f1598b) != 1) {
            return false;
        }
        return true;
    }

    public final void D0(int i6) {
        C1584c cVar;
        if (i6 == 0 || i6 == 1) {
            c((String) null);
            b bVar = this.f13895q;
            if (bVar == null || i6 != bVar.f5257a) {
                if (i6 == 0) {
                    cVar = new C1584c(this, 1);
                } else if (i6 == 1) {
                    cVar = new C1584c(this, 0);
                } else {
                    throw new IllegalArgumentException("invalid orientation");
                }
                this.f13895q = cVar;
                m0();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(j.e(i6, "invalid orientation:"));
    }

    public final boolean K() {
        return true;
    }

    public final void Q(RecyclerView recyclerView) {
        c cVar = this.f13894p;
        Context context = recyclerView.getContext();
        float f9 = cVar.f20479a;
        if (f9 <= 0.0f) {
            f9 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        cVar.f20479a = f9;
        float f10 = cVar.f20480b;
        if (f10 <= 0.0f) {
            f10 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        cVar.f20480b = f10;
        m0();
        recyclerView.addOnLayoutChangeListener(this.f13896r);
    }

    public final void R(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f13896r);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        if (r7 != 1) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        if (C0() != false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0034, code lost:
        if (r7 == 1) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003d, code lost:
        if (C0() != false) goto L_0x003f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0044 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View S(android.view.View r5, int r6, H0.e0 r7, H0.k0 r8) {
        /*
            r4 = this;
            int r7 = r4.v()
            r8 = 0
            if (r7 != 0) goto L_0x0008
            return r8
        L_0x0008:
            S0.b r7 = r4.f13895q
            int r7 = r7.f5257a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = -1
            r2 = 1
            if (r6 == r2) goto L_0x0041
            r3 = 2
            if (r6 == r3) goto L_0x003f
            r3 = 17
            if (r6 == r3) goto L_0x0037
            r3 = 33
            if (r6 == r3) goto L_0x0034
            r3 = 66
            if (r6 == r3) goto L_0x002b
            r3 = 130(0x82, float:1.82E-43)
            if (r6 == r3) goto L_0x0028
        L_0x0025:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0042
        L_0x0028:
            if (r7 != r2) goto L_0x0025
            goto L_0x003f
        L_0x002b:
            if (r7 != 0) goto L_0x0025
            boolean r6 = r4.C0()
            if (r6 == 0) goto L_0x003f
            goto L_0x0041
        L_0x0034:
            if (r7 != r2) goto L_0x0025
            goto L_0x0041
        L_0x0037:
            if (r7 != 0) goto L_0x0025
            boolean r6 = r4.C0()
            if (r6 == 0) goto L_0x0041
        L_0x003f:
            r6 = 1
            goto L_0x0042
        L_0x0041:
            r6 = -1
        L_0x0042:
            if (r6 != r0) goto L_0x0045
            return r8
        L_0x0045:
            r7 = 0
            if (r6 != r1) goto L_0x0079
            int r5 = H0.Y.G(r5)
            if (r5 != 0) goto L_0x004f
            return r8
        L_0x004f:
            android.view.View r5 = r4.u(r7)
            int r5 = H0.Y.G(r5)
            int r5 = r5 - r2
            if (r5 < 0) goto L_0x0068
            int r6 = r4.B()
            if (r5 < r6) goto L_0x0061
            goto L_0x0068
        L_0x0061:
            S0.b r5 = r4.f13895q
            r5.e()
            r5 = 0
            throw r5
        L_0x0068:
            boolean r5 = r4.C0()
            if (r5 == 0) goto L_0x0074
            int r5 = r4.v()
            int r7 = r5 + -1
        L_0x0074:
            android.view.View r5 = r4.u(r7)
            goto L_0x00b4
        L_0x0079:
            int r5 = H0.Y.G(r5)
            int r6 = r4.B()
            int r6 = r6 - r2
            if (r5 != r6) goto L_0x0085
            return r8
        L_0x0085:
            int r5 = r4.v()
            int r5 = r5 - r2
            android.view.View r5 = r4.u(r5)
            int r5 = H0.Y.G(r5)
            int r5 = r5 + r2
            if (r5 < 0) goto L_0x00a3
            int r6 = r4.B()
            if (r5 < r6) goto L_0x009c
            goto L_0x00a3
        L_0x009c:
            S0.b r5 = r4.f13895q
            r5.e()
            r5 = 0
            throw r5
        L_0x00a3:
            boolean r5 = r4.C0()
            if (r5 == 0) goto L_0x00aa
            goto L_0x00b0
        L_0x00aa:
            int r5 = r4.v()
            int r7 = r5 + -1
        L_0x00b0:
            android.view.View r5 = r4.u(r7)
        L_0x00b4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.S(android.view.View, int, H0.e0, H0.k0):android.view.View");
    }

    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(Y.G(u(0)));
            accessibilityEvent.setToIndex(Y.G(u(v() - 1)));
        }
    }

    public final void X(int i6, int i9) {
        B();
    }

    public final PointF a(int i6) {
        return null;
    }

    public final void a0(int i6, int i9) {
        B();
    }

    public final void c0(e0 e0Var, k0 k0Var) {
        int i6;
        if (k0Var.b() > 0) {
            if (B0()) {
                i6 = this.f1609n;
            } else {
                i6 = this.f1610o;
            }
            if (((float) i6) > 0.0f) {
                C0();
                View view = e0Var.k(0, Long.MAX_VALUE).f1737a;
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        h0(e0Var);
    }

    public final boolean d() {
        return B0();
    }

    public final void d0(k0 k0Var) {
        if (v() != 0) {
            Y.G(u(0));
        }
    }

    public final boolean e() {
        return !B0();
    }

    public final int j(k0 k0Var) {
        v();
        return 0;
    }

    public final int k(k0 k0Var) {
        return 0;
    }

    public final int l(k0 k0Var) {
        return 0;
    }

    public final boolean l0(RecyclerView recyclerView, View view, Rect rect, boolean z9, boolean z10) {
        return false;
    }

    public final int m(k0 k0Var) {
        v();
        return 0;
    }

    public final int n(k0 k0Var) {
        return 0;
    }

    public final int n0(int i6, e0 e0Var, k0 k0Var) {
        if (!B0() || v() == 0 || i6 == 0) {
            return 0;
        }
        View view = e0Var.k(0, Long.MAX_VALUE).f1737a;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final int o(k0 k0Var) {
        return 0;
    }

    public final void o0(int i6) {
    }

    public final int p0(int i6, e0 e0Var, k0 k0Var) {
        if (!e() || v() == 0 || i6 == 0) {
            return 0;
        }
        View view = e0Var.k(0, Long.MAX_VALUE).f1737a;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final Z r() {
        return new Z(-2, -2);
    }

    public final void y(View view, Rect rect) {
        super.y(view, rect);
        rect.centerY();
        if (B0()) {
            rect.centerX();
        }
        throw null;
    }

    public final void y0(RecyclerView recyclerView, int i6) {
        K k2 = new K(this, recyclerView.getContext(), 1);
        k2.f1553a = i6;
        z0(k2);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i6, int i9) {
        new C1583b();
        this.f13896r = new C1582a(this);
        this.f13894p = new c();
        m0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16323e);
            obtainStyledAttributes.getInt(0, 0);
            m0();
            D0(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
