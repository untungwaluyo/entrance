package androidx.recyclerview.widget;

import H0.B;
import H0.C;
import H0.C0005c;
import H0.C0024w;
import H0.D;
import H0.E;
import H0.F;
import H0.J;
import H0.X;
import H0.Y;
import H0.Z;
import H0.e0;
import H0.j0;
import H0.k0;
import H0.o0;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.j;

public class LinearLayoutManager extends Y implements j0 {

    /* renamed from: A  reason: collision with root package name */
    public final B f7696A = new B();

    /* renamed from: B  reason: collision with root package name */
    public final C f7697B = new Object();

    /* renamed from: C  reason: collision with root package name */
    public final int f7698C = 2;

    /* renamed from: D  reason: collision with root package name */
    public final int[] f7699D = new int[2];

    /* renamed from: p  reason: collision with root package name */
    public int f7700p = 1;

    /* renamed from: q  reason: collision with root package name */
    public D f7701q;

    /* renamed from: r  reason: collision with root package name */
    public J f7702r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f7703s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f7704t = false;

    /* renamed from: u  reason: collision with root package name */
    public boolean f7705u = false;

    /* renamed from: v  reason: collision with root package name */
    public boolean f7706v = false;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f7707w = true;
    public int x = -1;

    /* renamed from: y  reason: collision with root package name */
    public int f7708y = Integer.MIN_VALUE;

    /* renamed from: z  reason: collision with root package name */
    public E f7709z = null;

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, H0.C] */
    public LinearLayoutManager(int i6) {
        b1(i6);
        c((String) null);
        if (this.f7704t) {
            this.f7704t = false;
            m0();
        }
    }

    public boolean A0() {
        if (this.f7709z == null && this.f7703s == this.f7706v) {
            return true;
        }
        return false;
    }

    public void B0(k0 k0Var, int[] iArr) {
        int i6;
        int i9;
        if (k0Var.f1688a != -1) {
            i6 = this.f7702r.n();
        } else {
            i6 = 0;
        }
        if (this.f7701q.f1544f == -1) {
            i9 = 0;
        } else {
            i9 = i6;
            i6 = 0;
        }
        iArr[0] = i6;
        iArr[1] = i9;
    }

    public void C0(k0 k0Var, D d9, C0024w wVar) {
        int i6 = d9.f1542d;
        if (i6 >= 0 && i6 < k0Var.b()) {
            wVar.b(i6, Math.max(0, d9.f1545g));
        }
    }

    public final int D0(k0 k0Var) {
        if (v() == 0) {
            return 0;
        }
        H0();
        J j = this.f7702r;
        boolean z9 = !this.f7707w;
        return C0005c.c(k0Var, j, K0(z9), J0(z9), this, this.f7707w);
    }

    public final int E0(k0 k0Var) {
        if (v() == 0) {
            return 0;
        }
        H0();
        J j = this.f7702r;
        boolean z9 = !this.f7707w;
        return C0005c.d(k0Var, j, K0(z9), J0(z9), this, this.f7707w, this.f7705u);
    }

    public final int F0(k0 k0Var) {
        if (v() == 0) {
            return 0;
        }
        H0();
        J j = this.f7702r;
        boolean z9 = !this.f7707w;
        return C0005c.e(k0Var, j, K0(z9), J0(z9), this, this.f7707w);
    }

    public final int G0(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130 && this.f7700p == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        } else if (this.f7700p == 0) {
                            return 1;
                        } else {
                            return Integer.MIN_VALUE;
                        }
                    } else if (this.f7700p == 1) {
                        return -1;
                    } else {
                        return Integer.MIN_VALUE;
                    }
                } else if (this.f7700p == 0) {
                    return -1;
                } else {
                    return Integer.MIN_VALUE;
                }
            } else if (this.f7700p != 1 && U0()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.f7700p != 1 && U0()) {
            return 1;
        } else {
            return -1;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, H0.D] */
    public final void H0() {
        if (this.f7701q == null) {
            ? obj = new Object();
            obj.f1539a = true;
            obj.f1546h = 0;
            obj.f1547i = 0;
            obj.f1548k = null;
            this.f7701q = obj;
        }
    }

    public final int I0(e0 e0Var, D d9, k0 k0Var, boolean z9) {
        int i6;
        int i9 = d9.f1541c;
        int i10 = d9.f1545g;
        if (i10 != Integer.MIN_VALUE) {
            if (i9 < 0) {
                d9.f1545g = i10 + i9;
            }
            X0(e0Var, d9);
        }
        int i11 = d9.f1541c + d9.f1546h;
        while (true) {
            if ((!d9.f1549l && i11 <= 0) || (i6 = d9.f1542d) < 0 || i6 >= k0Var.b()) {
                break;
            }
            C c9 = this.f7697B;
            c9.f1535a = 0;
            c9.f1536b = false;
            c9.f1537c = false;
            c9.f1538d = false;
            V0(e0Var, k0Var, d9, c9);
            if (!c9.f1536b) {
                int i12 = d9.f1540b;
                int i13 = c9.f1535a;
                d9.f1540b = (d9.f1544f * i13) + i12;
                if (!c9.f1537c || d9.f1548k != null || !k0Var.f1694g) {
                    d9.f1541c -= i13;
                    i11 -= i13;
                }
                int i14 = d9.f1545g;
                if (i14 != Integer.MIN_VALUE) {
                    int i15 = i14 + i13;
                    d9.f1545g = i15;
                    int i16 = d9.f1541c;
                    if (i16 < 0) {
                        d9.f1545g = i15 + i16;
                    }
                    X0(e0Var, d9);
                }
                if (z9 && c9.f1538d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i9 - d9.f1541c;
    }

    public final View J0(boolean z9) {
        if (this.f7705u) {
            return O0(0, v(), z9, true);
        }
        return O0(v() - 1, -1, z9, true);
    }

    public final boolean K() {
        return true;
    }

    public final View K0(boolean z9) {
        if (this.f7705u) {
            return O0(v() - 1, -1, z9, true);
        }
        return O0(0, v(), z9, true);
    }

    public final int L0() {
        View O02 = O0(0, v(), false, true);
        if (O02 == null) {
            return -1;
        }
        return Y.G(O02);
    }

    public final int M0() {
        View O02 = O0(v() - 1, -1, false, true);
        if (O02 == null) {
            return -1;
        }
        return Y.G(O02);
    }

    public final View N0(int i6, int i9) {
        int i10;
        int i11;
        H0();
        if (i9 <= i6 && i9 >= i6) {
            return u(i6);
        }
        if (this.f7702r.g(u(i6)) < this.f7702r.m()) {
            i11 = 16644;
            i10 = 16388;
        } else {
            i11 = 4161;
            i10 = 4097;
        }
        if (this.f7700p == 0) {
            return this.f1599c.j(i6, i9, i11, i10);
        }
        return this.f1600d.j(i6, i9, i11, i10);
    }

    public final View O0(int i6, int i9, boolean z9, boolean z10) {
        int i10;
        H0();
        int i11 = 320;
        if (z9) {
            i10 = 24579;
        } else {
            i10 = 320;
        }
        if (!z10) {
            i11 = 0;
        }
        if (this.f7700p == 0) {
            return this.f1599c.j(i6, i9, i10, i11);
        }
        return this.f1600d.j(i6, i9, i10, i11);
    }

    public View P0(e0 e0Var, k0 k0Var, boolean z9, boolean z10) {
        int i6;
        int i9;
        int i10;
        boolean z11;
        boolean z12;
        H0();
        int v9 = v();
        if (z10) {
            i10 = v() - 1;
            i9 = -1;
            i6 = -1;
        } else {
            i9 = v9;
            i10 = 0;
            i6 = 1;
        }
        int b9 = k0Var.b();
        int m4 = this.f7702r.m();
        int i11 = this.f7702r.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i10 != i9) {
            View u9 = u(i10);
            int G9 = Y.G(u9);
            int g5 = this.f7702r.g(u9);
            int d9 = this.f7702r.d(u9);
            if (G9 >= 0 && G9 < b9) {
                if (!((Z) u9.getLayoutParams()).f1611a.i()) {
                    if (d9 > m4 || g5 >= m4) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (g5 < i11 || d9 <= i11) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (!z11 && !z12) {
                        return u9;
                    }
                    if (z9) {
                        if (!z12) {
                            if (view != null) {
                            }
                            view = u9;
                        }
                    } else if (!z11) {
                        if (view != null) {
                        }
                        view = u9;
                    }
                    view2 = u9;
                } else if (view3 == null) {
                    view3 = u9;
                }
            }
            i10 += i6;
        }
        if (view != null) {
            return view;
        }
        if (view2 != null) {
            return view2;
        }
        return view3;
    }

    public final int Q0(int i6, e0 e0Var, k0 k0Var, boolean z9) {
        int i9;
        int i10 = this.f7702r.i() - i6;
        if (i10 <= 0) {
            return 0;
        }
        int i11 = -a1(-i10, e0Var, k0Var);
        int i12 = i6 + i11;
        if (!z9 || (i9 = this.f7702r.i() - i12) <= 0) {
            return i11;
        }
        this.f7702r.r(i9);
        return i9 + i11;
    }

    public final int R0(int i6, e0 e0Var, k0 k0Var, boolean z9) {
        int m4;
        int m9 = i6 - this.f7702r.m();
        if (m9 <= 0) {
            return 0;
        }
        int i9 = -a1(m9, e0Var, k0Var);
        int i10 = i6 + i9;
        if (!z9 || (m4 = i10 - this.f7702r.m()) <= 0) {
            return i9;
        }
        this.f7702r.r(-m4);
        return i9 - m4;
    }

    public View S(View view, int i6, e0 e0Var, k0 k0Var) {
        int G02;
        View view2;
        View view3;
        Z0();
        if (v() == 0 || (G02 = G0(i6)) == Integer.MIN_VALUE) {
            return null;
        }
        H0();
        d1(G02, (int) (((float) this.f7702r.n()) * 0.33333334f), false, k0Var);
        D d9 = this.f7701q;
        d9.f1545g = Integer.MIN_VALUE;
        d9.f1539a = false;
        I0(e0Var, d9, k0Var, true);
        if (G02 == -1) {
            if (this.f7705u) {
                view2 = N0(v() - 1, -1);
            } else {
                view2 = N0(0, v());
            }
        } else if (this.f7705u) {
            view2 = N0(0, v());
        } else {
            view2 = N0(v() - 1, -1);
        }
        if (G02 == -1) {
            view3 = T0();
        } else {
            view3 = S0();
        }
        if (!view3.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return view3;
    }

    public final View S0() {
        int i6;
        if (this.f7705u) {
            i6 = 0;
        } else {
            i6 = v() - 1;
        }
        return u(i6);
    }

    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(L0());
            accessibilityEvent.setToIndex(M0());
        }
    }

    public final View T0() {
        int i6;
        if (this.f7705u) {
            i6 = v() - 1;
        } else {
            i6 = 0;
        }
        return u(i6);
    }

    public final boolean U0() {
        if (ViewCompat.s(this.f1598b) == 1) {
            return true;
        }
        return false;
    }

    public void V0(e0 e0Var, k0 k0Var, D d9, C c9) {
        int i6;
        int i9;
        int i10;
        int i11;
        boolean z9;
        boolean z10;
        View b9 = d9.b(e0Var);
        if (b9 == null) {
            c9.f1536b = true;
            return;
        }
        Z z11 = (Z) b9.getLayoutParams();
        if (d9.f1548k == null) {
            boolean z12 = this.f7705u;
            if (d9.f1544f == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z12 == z10) {
                b(b9, -1, false);
            } else {
                b(b9, 0, false);
            }
        } else {
            boolean z13 = this.f7705u;
            if (d9.f1544f == -1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z13 == z9) {
                b(b9, -1, true);
            } else {
                b(b9, 0, true);
            }
        }
        Z z14 = (Z) b9.getLayoutParams();
        Rect M8 = this.f1598b.M(b9);
        int i12 = M8.left + M8.right;
        int i13 = M8.top + M8.bottom;
        int w7 = Y.w(this.f1609n, this.f1607l, E() + D() + z14.leftMargin + z14.rightMargin + i12, z14.width, d());
        int w9 = Y.w(this.f1610o, this.f1608m, C() + F() + z14.topMargin + z14.bottomMargin + i13, z14.height, e());
        if (v0(b9, w7, w9, z14)) {
            b9.measure(w7, w9);
        }
        c9.f1535a = this.f7702r.e(b9);
        if (this.f7700p == 1) {
            if (U0()) {
                i11 = this.f1609n - E();
                i10 = i11 - this.f7702r.f(b9);
            } else {
                i10 = D();
                i11 = this.f7702r.f(b9) + i10;
            }
            if (d9.f1544f == -1) {
                i6 = d9.f1540b;
                i9 = i6 - c9.f1535a;
            } else {
                i9 = d9.f1540b;
                i6 = c9.f1535a + i9;
            }
        } else {
            int F4 = F();
            int f9 = this.f7702r.f(b9) + F4;
            if (d9.f1544f == -1) {
                int i14 = d9.f1540b;
                int i15 = i14 - c9.f1535a;
                int i16 = F4;
                i11 = i14;
                i6 = f9;
                i10 = i15;
                i9 = i16;
            } else {
                int i17 = d9.f1540b;
                int i18 = c9.f1535a + i17;
                int i19 = f9;
                i10 = i17;
                i6 = i19;
                int i20 = i18;
                i9 = F4;
                i11 = i20;
            }
        }
        Y.M(b9, i10, i9, i11, i6);
        if (z11.f1611a.i() || z11.f1611a.l()) {
            c9.f1537c = true;
        }
        c9.f1538d = b9.hasFocusable();
    }

    public final void X0(e0 e0Var, D d9) {
        if (d9.f1539a && !d9.f1549l) {
            int i6 = d9.f1545g;
            int i9 = d9.f1547i;
            if (d9.f1544f == -1) {
                int v9 = v();
                if (i6 >= 0) {
                    int h5 = (this.f7702r.h() - i6) + i9;
                    if (this.f7705u) {
                        for (int i10 = 0; i10 < v9; i10++) {
                            View u9 = u(i10);
                            if (this.f7702r.g(u9) < h5 || this.f7702r.q(u9) < h5) {
                                Y0(e0Var, 0, i10);
                                return;
                            }
                        }
                        return;
                    }
                    int i11 = v9 - 1;
                    for (int i12 = i11; i12 >= 0; i12--) {
                        View u10 = u(i12);
                        if (this.f7702r.g(u10) < h5 || this.f7702r.q(u10) < h5) {
                            Y0(e0Var, i11, i12);
                            return;
                        }
                    }
                }
            } else if (i6 >= 0) {
                int i13 = i6 - i9;
                int v10 = v();
                if (this.f7705u) {
                    int i14 = v10 - 1;
                    for (int i15 = i14; i15 >= 0; i15--) {
                        View u11 = u(i15);
                        if (this.f7702r.d(u11) > i13 || this.f7702r.p(u11) > i13) {
                            Y0(e0Var, i14, i15);
                            return;
                        }
                    }
                    return;
                }
                for (int i16 = 0; i16 < v10; i16++) {
                    View u12 = u(i16);
                    if (this.f7702r.d(u12) > i13 || this.f7702r.p(u12) > i13) {
                        Y0(e0Var, 0, i16);
                        return;
                    }
                }
            }
        }
    }

    public final void Y0(e0 e0Var, int i6, int i9) {
        if (i6 != i9) {
            if (i9 > i6) {
                for (int i10 = i9 - 1; i10 >= i6; i10--) {
                    View u9 = u(i10);
                    k0(i10);
                    e0Var.h(u9);
                }
                return;
            }
            while (i6 > i9) {
                View u10 = u(i6);
                k0(i6);
                e0Var.h(u10);
                i6--;
            }
        }
    }

    public final void Z0() {
        if (this.f7700p == 1 || !U0()) {
            this.f7705u = this.f7704t;
        } else {
            this.f7705u = !this.f7704t;
        }
    }

    public final PointF a(int i6) {
        if (v() == 0) {
            return null;
        }
        boolean z9 = false;
        int i9 = 1;
        if (i6 < Y.G(u(0))) {
            z9 = true;
        }
        if (z9 != this.f7705u) {
            i9 = -1;
        }
        if (this.f7700p == 0) {
            return new PointF((float) i9, 0.0f);
        }
        return new PointF(0.0f, (float) i9);
    }

    public final int a1(int i6, e0 e0Var, k0 k0Var) {
        int i9;
        if (v() == 0 || i6 == 0) {
            return 0;
        }
        H0();
        this.f7701q.f1539a = true;
        if (i6 > 0) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        int abs = Math.abs(i6);
        d1(i9, abs, true, k0Var);
        D d9 = this.f7701q;
        int I02 = I0(e0Var, d9, k0Var, false) + d9.f1545g;
        if (I02 < 0) {
            return 0;
        }
        if (abs > I02) {
            i6 = i9 * I02;
        }
        this.f7702r.r(-i6);
        this.f7701q.j = i6;
        return i6;
    }

    public final void b1(int i6) {
        if (i6 == 0 || i6 == 1) {
            c((String) null);
            if (i6 != this.f7700p || this.f7702r == null) {
                J b9 = J.b(this, i6);
                this.f7702r = b9;
                this.f7696A.f1530a = b9;
                this.f7700p = i6;
                m0();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(j.e(i6, "invalid orientation:"));
    }

    public final void c(String str) {
        if (this.f7709z == null) {
            super.c(str);
        }
    }

    public void c0(e0 e0Var, k0 k0Var) {
        View view;
        int i6;
        boolean z9;
        int i9;
        int i10;
        List list;
        boolean z10;
        int i11;
        int i12;
        int Q02;
        int i13;
        View q5;
        int g5;
        int i14;
        int i15;
        View view2;
        View P02;
        boolean z11;
        boolean z12;
        int i16;
        boolean z13;
        boolean z14;
        int i17;
        int i18;
        e0 e0Var2 = e0Var;
        k0 k0Var2 = k0Var;
        int i19 = -1;
        if (!(this.f7709z == null && this.x == -1) && k0Var.b() == 0) {
            h0(e0Var);
            return;
        }
        E e9 = this.f7709z;
        if (e9 != null && (i18 = e9.f1550a) >= 0) {
            this.x = i18;
        }
        H0();
        this.f7701q.f1539a = false;
        Z0();
        RecyclerView recyclerView = this.f1598b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) this.f1597a.f463b).contains(view)) {
            view = null;
        }
        B b9 = this.f7696A;
        if (!b9.f1534e || this.x != -1 || this.f7709z != null) {
            b9.d();
            b9.f1533d = this.f7705u ^ this.f7706v;
            if (!k0Var2.f1694g && (i16 = this.x) != -1) {
                if (i16 < 0 || i16 >= k0Var.b()) {
                    this.x = -1;
                    this.f7708y = Integer.MIN_VALUE;
                } else {
                    int i20 = this.x;
                    b9.f1531b = i20;
                    E e10 = this.f7709z;
                    if (e10 == null || e10.f1550a < 0) {
                        if (this.f7708y == Integer.MIN_VALUE) {
                            View q9 = q(i20);
                            if (q9 == null) {
                                if (v() > 0) {
                                    if (this.x < Y.G(u(0))) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13 == this.f7705u) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    b9.f1533d = z14;
                                }
                                b9.a();
                            } else if (this.f7702r.e(q9) > this.f7702r.n()) {
                                b9.a();
                            } else if (this.f7702r.g(q9) - this.f7702r.m() < 0) {
                                b9.f1532c = this.f7702r.m();
                                b9.f1533d = false;
                            } else if (this.f7702r.i() - this.f7702r.d(q9) < 0) {
                                b9.f1532c = this.f7702r.i();
                                b9.f1533d = true;
                            } else {
                                if (b9.f1533d) {
                                    i17 = this.f7702r.o() + this.f7702r.d(q9);
                                } else {
                                    i17 = this.f7702r.g(q9);
                                }
                                b9.f1532c = i17;
                            }
                        } else {
                            boolean z15 = this.f7705u;
                            b9.f1533d = z15;
                            if (z15) {
                                b9.f1532c = this.f7702r.i() - this.f7708y;
                            } else {
                                b9.f1532c = this.f7702r.m() + this.f7708y;
                            }
                        }
                        b9.f1534e = true;
                    } else {
                        boolean z16 = e10.f1552c;
                        b9.f1533d = z16;
                        if (z16) {
                            b9.f1532c = this.f7702r.i() - this.f7709z.f1551b;
                        } else {
                            b9.f1532c = this.f7702r.m() + this.f7709z.f1551b;
                        }
                        b9.f1534e = true;
                    }
                }
            }
            if (v() != 0) {
                RecyclerView recyclerView2 = this.f1598b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.f1597a.f463b).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    Z z17 = (Z) view2.getLayoutParams();
                    if (!z17.f1611a.i() && z17.f1611a.b() >= 0 && z17.f1611a.b() < k0Var.b()) {
                        b9.c(view2, Y.G(view2));
                        b9.f1534e = true;
                    }
                }
                boolean z18 = this.f7703s;
                boolean z19 = this.f7706v;
                if (z18 == z19 && (P02 = P0(e0Var2, k0Var2, b9.f1533d, z19)) != null) {
                    b9.b(P02, Y.G(P02));
                    if (!k0Var2.f1694g && A0()) {
                        int g9 = this.f7702r.g(P02);
                        int d9 = this.f7702r.d(P02);
                        int m4 = this.f7702r.m();
                        int i21 = this.f7702r.i();
                        if (d9 > m4 || g9 >= m4) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (g9 < i21 || d9 <= i21) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (z11 || z12) {
                            if (b9.f1533d) {
                                m4 = i21;
                            }
                            b9.f1532c = m4;
                        }
                    }
                    b9.f1534e = true;
                }
            }
            b9.a();
            if (this.f7706v) {
                i15 = k0Var.b() - 1;
            } else {
                i15 = 0;
            }
            b9.f1531b = i15;
            b9.f1534e = true;
        } else if (view != null && (this.f7702r.g(view) >= this.f7702r.i() || this.f7702r.d(view) <= this.f7702r.m())) {
            b9.c(view, Y.G(view));
        }
        D d10 = this.f7701q;
        if (d10.j >= 0) {
            i6 = 1;
        } else {
            i6 = -1;
        }
        d10.f1544f = i6;
        int[] iArr = this.f7699D;
        iArr[0] = 0;
        iArr[1] = 0;
        B0(k0Var2, iArr);
        int m9 = this.f7702r.m() + Math.max(0, iArr[0]);
        int j = this.f7702r.j() + Math.max(0, iArr[1]);
        if (!(!k0Var2.f1694g || (i13 = this.x) == -1 || this.f7708y == Integer.MIN_VALUE || (q5 = q(i13)) == null)) {
            if (this.f7705u) {
                i14 = this.f7702r.i() - this.f7702r.d(q5);
                g5 = this.f7708y;
            } else {
                g5 = this.f7702r.g(q5) - this.f7702r.m();
                i14 = this.f7708y;
            }
            int i22 = i14 - g5;
            if (i22 > 0) {
                m9 += i22;
            } else {
                j -= i22;
            }
        }
        if (!b9.f1533d ? !this.f7705u : this.f7705u) {
            i19 = 1;
        }
        W0(e0Var2, k0Var2, b9, i19);
        p(e0Var);
        D d11 = this.f7701q;
        if (this.f7702r.k() == 0 && this.f7702r.h() == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        d11.f1549l = z9;
        this.f7701q.getClass();
        this.f7701q.f1547i = 0;
        if (b9.f1533d) {
            f1(b9.f1531b, b9.f1532c);
            D d12 = this.f7701q;
            d12.f1546h = m9;
            I0(e0Var2, d12, k0Var2, false);
            D d13 = this.f7701q;
            i10 = d13.f1540b;
            int i23 = d13.f1542d;
            int i24 = d13.f1541c;
            if (i24 > 0) {
                j += i24;
            }
            e1(b9.f1531b, b9.f1532c);
            D d14 = this.f7701q;
            d14.f1546h = j;
            d14.f1542d += d14.f1543e;
            I0(e0Var2, d14, k0Var2, false);
            D d15 = this.f7701q;
            i9 = d15.f1540b;
            int i25 = d15.f1541c;
            if (i25 > 0) {
                f1(i23, i10);
                D d16 = this.f7701q;
                d16.f1546h = i25;
                I0(e0Var2, d16, k0Var2, false);
                i10 = this.f7701q.f1540b;
            }
        } else {
            e1(b9.f1531b, b9.f1532c);
            D d17 = this.f7701q;
            d17.f1546h = j;
            I0(e0Var2, d17, k0Var2, false);
            D d18 = this.f7701q;
            i9 = d18.f1540b;
            int i26 = d18.f1542d;
            int i27 = d18.f1541c;
            if (i27 > 0) {
                m9 += i27;
            }
            f1(b9.f1531b, b9.f1532c);
            D d19 = this.f7701q;
            d19.f1546h = m9;
            d19.f1542d += d19.f1543e;
            I0(e0Var2, d19, k0Var2, false);
            D d20 = this.f7701q;
            int i28 = d20.f1540b;
            int i29 = d20.f1541c;
            if (i29 > 0) {
                e1(i26, i9);
                D d21 = this.f7701q;
                d21.f1546h = i29;
                I0(e0Var2, d21, k0Var2, false);
                i9 = this.f7701q.f1540b;
            }
            i10 = i28;
        }
        if (v() > 0) {
            if (this.f7705u ^ this.f7706v) {
                int Q03 = Q0(i9, e0Var2, k0Var2, true);
                i11 = i10 + Q03;
                i12 = i9 + Q03;
                Q02 = R0(i11, e0Var2, k0Var2, false);
            } else {
                int R02 = R0(i10, e0Var2, k0Var2, true);
                i11 = i10 + R02;
                i12 = i9 + R02;
                Q02 = Q0(i12, e0Var2, k0Var2, false);
            }
            i10 = i11 + Q02;
            i9 = i12 + Q02;
        }
        if (k0Var2.f1697k && v() != 0 && !k0Var2.f1694g && A0()) {
            List list2 = e0Var2.f1645d;
            int size = list2.size();
            int G9 = Y.G(u(0));
            int i30 = 0;
            int i31 = 0;
            for (int i32 = 0; i32 < size; i32++) {
                o0 o0Var = (o0) list2.get(i32);
                if (!o0Var.i()) {
                    if (o0Var.b() < G9) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z20 = this.f7705u;
                    View view3 = o0Var.f1737a;
                    if (z10 != z20) {
                        i30 += this.f7702r.e(view3);
                    } else {
                        i31 += this.f7702r.e(view3);
                    }
                }
            }
            this.f7701q.f1548k = list2;
            if (i30 > 0) {
                f1(Y.G(T0()), i10);
                D d22 = this.f7701q;
                d22.f1546h = i30;
                d22.f1541c = 0;
                d22.a((View) null);
                I0(e0Var2, this.f7701q, k0Var2, false);
            }
            if (i31 > 0) {
                e1(Y.G(S0()), i9);
                D d23 = this.f7701q;
                d23.f1546h = i31;
                d23.f1541c = 0;
                list = null;
                d23.a((View) null);
                I0(e0Var2, this.f7701q, k0Var2, false);
            } else {
                list = null;
            }
            this.f7701q.f1548k = list;
        }
        if (!k0Var2.f1694g) {
            J j5 = this.f7702r;
            j5.f1570a = j5.n();
        } else {
            b9.d();
        }
        this.f7703s = this.f7706v;
    }

    public void c1(boolean z9) {
        c((String) null);
        if (this.f7706v != z9) {
            this.f7706v = z9;
            m0();
        }
    }

    public final boolean d() {
        if (this.f7700p == 0) {
            return true;
        }
        return false;
    }

    public void d0(k0 k0Var) {
        this.f7709z = null;
        this.x = -1;
        this.f7708y = Integer.MIN_VALUE;
        this.f7696A.d();
    }

    public final void d1(int i6, int i9, boolean z9, k0 k0Var) {
        boolean z10;
        int i10;
        int i11;
        D d9 = this.f7701q;
        boolean z11 = false;
        int i12 = 1;
        if (this.f7702r.k() == 0 && this.f7702r.h() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        d9.f1549l = z10;
        this.f7701q.f1544f = i6;
        int[] iArr = this.f7699D;
        iArr[0] = 0;
        iArr[1] = 0;
        B0(k0Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i6 == 1) {
            z11 = true;
        }
        D d10 = this.f7701q;
        if (z11) {
            i10 = max2;
        } else {
            i10 = max;
        }
        d10.f1546h = i10;
        if (!z11) {
            max = max2;
        }
        d10.f1547i = max;
        if (z11) {
            d10.f1546h = this.f7702r.j() + i10;
            View S02 = S0();
            D d11 = this.f7701q;
            if (this.f7705u) {
                i12 = -1;
            }
            d11.f1543e = i12;
            int G9 = Y.G(S02);
            D d12 = this.f7701q;
            d11.f1542d = G9 + d12.f1543e;
            d12.f1540b = this.f7702r.d(S02);
            i11 = this.f7702r.d(S02) - this.f7702r.i();
        } else {
            View T02 = T0();
            D d13 = this.f7701q;
            d13.f1546h = this.f7702r.m() + d13.f1546h;
            D d14 = this.f7701q;
            if (!this.f7705u) {
                i12 = -1;
            }
            d14.f1543e = i12;
            int G10 = Y.G(T02);
            D d15 = this.f7701q;
            d14.f1542d = G10 + d15.f1543e;
            d15.f1540b = this.f7702r.g(T02);
            i11 = (-this.f7702r.g(T02)) + this.f7702r.m();
        }
        D d16 = this.f7701q;
        d16.f1541c = i9;
        if (z9) {
            d16.f1541c = i9 - i11;
        }
        d16.f1545g = i11;
    }

    public final boolean e() {
        if (this.f7700p == 1) {
            return true;
        }
        return false;
    }

    public final void e0(Parcelable parcelable) {
        if (parcelable instanceof E) {
            E e9 = (E) parcelable;
            this.f7709z = e9;
            if (this.x != -1) {
                e9.f1550a = -1;
            }
            m0();
        }
    }

    public final void e1(int i6, int i9) {
        int i10;
        this.f7701q.f1541c = this.f7702r.i() - i9;
        D d9 = this.f7701q;
        if (this.f7705u) {
            i10 = -1;
        } else {
            i10 = 1;
        }
        d9.f1543e = i10;
        d9.f1542d = i6;
        d9.f1544f = 1;
        d9.f1540b = i9;
        d9.f1545g = Integer.MIN_VALUE;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, java.lang.Object, H0.E] */
    /* JADX WARNING: type inference failed for: r1v9, types: [android.os.Parcelable, java.lang.Object, H0.E] */
    public final Parcelable f0() {
        E e9 = this.f7709z;
        if (e9 != null) {
            ? obj = new Object();
            obj.f1550a = e9.f1550a;
            obj.f1551b = e9.f1551b;
            obj.f1552c = e9.f1552c;
            return obj;
        }
        ? obj2 = new Object();
        if (v() > 0) {
            H0();
            boolean z9 = this.f7703s ^ this.f7705u;
            obj2.f1552c = z9;
            if (z9) {
                View S02 = S0();
                obj2.f1551b = this.f7702r.i() - this.f7702r.d(S02);
                obj2.f1550a = Y.G(S02);
            } else {
                View T02 = T0();
                obj2.f1550a = Y.G(T02);
                obj2.f1551b = this.f7702r.g(T02) - this.f7702r.m();
            }
        } else {
            obj2.f1550a = -1;
        }
        return obj2;
    }

    public final void f1(int i6, int i9) {
        int i10;
        this.f7701q.f1541c = i9 - this.f7702r.m();
        D d9 = this.f7701q;
        d9.f1542d = i6;
        if (this.f7705u) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        d9.f1543e = i10;
        d9.f1544f = -1;
        d9.f1540b = i9;
        d9.f1545g = Integer.MIN_VALUE;
    }

    public final void h(int i6, int i9, k0 k0Var, C0024w wVar) {
        int i10;
        if (this.f7700p != 0) {
            i6 = i9;
        }
        if (v() != 0 && i6 != 0) {
            H0();
            if (i6 > 0) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            d1(i10, Math.abs(i6), true, k0Var);
            C0(k0Var, this.f7701q, wVar);
        }
    }

    public final void i(int i6, C0024w wVar) {
        int i9;
        boolean z9;
        E e9 = this.f7709z;
        int i10 = -1;
        if (e9 == null || (i9 = e9.f1550a) < 0) {
            Z0();
            z9 = this.f7705u;
            i9 = this.x;
            if (i9 == -1) {
                if (z9) {
                    i9 = i6 - 1;
                } else {
                    i9 = 0;
                }
            }
        } else {
            z9 = e9.f1552c;
        }
        if (!z9) {
            i10 = 1;
        }
        for (int i11 = 0; i11 < this.f7698C && i9 >= 0 && i9 < i6; i11++) {
            wVar.b(i9, 0);
            i9 += i10;
        }
    }

    public final int j(k0 k0Var) {
        return D0(k0Var);
    }

    public int k(k0 k0Var) {
        return E0(k0Var);
    }

    public int l(k0 k0Var) {
        return F0(k0Var);
    }

    public final int m(k0 k0Var) {
        return D0(k0Var);
    }

    public int n(k0 k0Var) {
        return E0(k0Var);
    }

    public int n0(int i6, e0 e0Var, k0 k0Var) {
        if (this.f7700p == 1) {
            return 0;
        }
        return a1(i6, e0Var, k0Var);
    }

    public int o(k0 k0Var) {
        return F0(k0Var);
    }

    public final void o0(int i6) {
        this.x = i6;
        this.f7708y = Integer.MIN_VALUE;
        E e9 = this.f7709z;
        if (e9 != null) {
            e9.f1550a = -1;
        }
        m0();
    }

    public int p0(int i6, e0 e0Var, k0 k0Var) {
        if (this.f7700p == 0) {
            return 0;
        }
        return a1(i6, e0Var, k0Var);
    }

    public final View q(int i6) {
        int v9 = v();
        if (v9 == 0) {
            return null;
        }
        int G9 = i6 - Y.G(u(0));
        if (G9 >= 0 && G9 < v9) {
            View u9 = u(G9);
            if (Y.G(u9) == i6) {
                return u9;
            }
        }
        return super.q(i6);
    }

    public Z r() {
        return new Z(-2, -2);
    }

    public final boolean w0() {
        if (this.f1608m == 1073741824 || this.f1607l == 1073741824) {
            return false;
        }
        int v9 = v();
        for (int i6 = 0; i6 < v9; i6++) {
            ViewGroup.LayoutParams layoutParams = u(i6).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public void y0(RecyclerView recyclerView, int i6) {
        F f9 = new F(recyclerView.getContext());
        f9.f1553a = i6;
        z0(f9);
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, H0.C] */
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i9) {
        X H8 = Y.H(context, attributeSet, i6, i9);
        b1(H8.f1593a);
        boolean z9 = H8.f1595c;
        c((String) null);
        if (z9 != this.f7704t) {
            this.f7704t = z9;
            m0();
        }
        c1(H8.f1596d);
    }

    public final void R(RecyclerView recyclerView) {
    }

    public void W0(e0 e0Var, k0 k0Var, B b9, int i6) {
    }
}
