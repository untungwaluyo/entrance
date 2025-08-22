package androidx.recyclerview.widget;

import E2.e;
import H0.A;
import H0.C0005c;
import H0.C0024w;
import H0.F;
import H0.J;
import H0.X;
import H0.Y;
import H0.Z;
import H0.e0;
import H0.j0;
import H0.k0;
import H0.s0;
import H0.t0;
import H0.v0;
import H0.w0;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

public class StaggeredGridLayoutManager extends Y implements j0 {

    /* renamed from: A  reason: collision with root package name */
    public int f7789A = Integer.MIN_VALUE;

    /* renamed from: B  reason: collision with root package name */
    public final c f7790B;

    /* renamed from: C  reason: collision with root package name */
    public final int f7791C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f7792D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f7793E;

    /* renamed from: F  reason: collision with root package name */
    public v0 f7794F;

    /* renamed from: G  reason: collision with root package name */
    public final Rect f7795G;

    /* renamed from: H  reason: collision with root package name */
    public final s0 f7796H;

    /* renamed from: I  reason: collision with root package name */
    public final boolean f7797I;

    /* renamed from: J  reason: collision with root package name */
    public int[] f7798J;

    /* renamed from: K  reason: collision with root package name */
    public final e f7799K;

    /* renamed from: p  reason: collision with root package name */
    public final int f7800p = -1;

    /* renamed from: q  reason: collision with root package name */
    public final w0[] f7801q;

    /* renamed from: r  reason: collision with root package name */
    public final J f7802r;

    /* renamed from: s  reason: collision with root package name */
    public final J f7803s;

    /* renamed from: t  reason: collision with root package name */
    public final int f7804t;

    /* renamed from: u  reason: collision with root package name */
    public int f7805u;

    /* renamed from: v  reason: collision with root package name */
    public final A f7806v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f7807w = false;
    public boolean x = false;

    /* renamed from: y  reason: collision with root package name */
    public final BitSet f7808y;

    /* renamed from: z  reason: collision with root package name */
    public int f7809z = -1;

    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, H0.A] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i9) {
        c cVar = new c(13, false);
        this.f7790B = cVar;
        this.f7791C = 2;
        this.f7795G = new Rect();
        this.f7796H = new s0(this);
        this.f7797I = true;
        this.f7799K = new e((Object) this, 3);
        X H8 = Y.H(context, attributeSet, i6, i9);
        int i10 = H8.f1593a;
        if (i10 == 0 || i10 == 1) {
            c((String) null);
            if (i10 != this.f7804t) {
                this.f7804t = i10;
                J j = this.f7802r;
                this.f7802r = this.f7803s;
                this.f7803s = j;
                m0();
            }
            int i11 = H8.f1594b;
            c((String) null);
            if (i11 != this.f7800p) {
                cVar.h();
                m0();
                this.f7800p = i11;
                this.f7808y = new BitSet(this.f7800p);
                this.f7801q = new w0[this.f7800p];
                for (int i12 = 0; i12 < this.f7800p; i12++) {
                    this.f7801q[i12] = new w0(this, i12);
                }
                m0();
            }
            boolean z9 = H8.f1595c;
            c((String) null);
            v0 v0Var = this.f7794F;
            if (!(v0Var == null || v0Var.f1833h == z9)) {
                v0Var.f1833h = z9;
            }
            this.f7807w = z9;
            m0();
            ? obj = new Object();
            obj.f1521a = true;
            obj.f1526f = 0;
            obj.f1527g = 0;
            this.f7806v = obj;
            this.f7802r = J.b(this, this.f7804t);
            this.f7803s = J.b(this, 1 - this.f7804t);
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public static int e1(int i6, int i9, int i10) {
        if (i9 == 0 && i10 == 0) {
            return i6;
        }
        int mode = View.MeasureSpec.getMode(i6);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - i9) - i10), mode);
        }
        return i6;
    }

    public final boolean A0() {
        if (this.f7794F == null) {
            return true;
        }
        return false;
    }

    public final int B0(int i6) {
        boolean z9;
        if (v() != 0) {
            if (i6 < L0()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9 != this.x) {
                return -1;
            }
            return 1;
        } else if (this.x) {
            return 1;
        } else {
            return -1;
        }
    }

    public final boolean C0() {
        int i6;
        if (!(v() == 0 || this.f7791C == 0 || !this.f1603g)) {
            if (this.x) {
                i6 = M0();
                L0();
            } else {
                i6 = L0();
                M0();
            }
            c cVar = this.f7790B;
            if (i6 == 0 && Q0() != null) {
                cVar.h();
                this.f1602f = true;
                m0();
                return true;
            }
        }
        return false;
    }

    public final int D0(k0 k0Var) {
        if (v() == 0) {
            return 0;
        }
        J j = this.f7802r;
        boolean z9 = !this.f7797I;
        return C0005c.c(k0Var, j, I0(z9), H0(z9), this, this.f7797I);
    }

    public final int E0(k0 k0Var) {
        if (v() == 0) {
            return 0;
        }
        J j = this.f7802r;
        boolean z9 = !this.f7797I;
        return C0005c.d(k0Var, j, I0(z9), H0(z9), this, this.f7797I, this.x);
    }

    public final int F0(k0 k0Var) {
        if (v() == 0) {
            return 0;
        }
        J j = this.f7802r;
        boolean z9 = !this.f7797I;
        return C0005c.e(k0Var, j, I0(z9), H0(z9), this, this.f7797I);
    }

    public final int G0(e0 e0Var, A a3, k0 k0Var) {
        int i6;
        int i9;
        boolean z9;
        int i10;
        int i11;
        w0 w0Var;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        e0 e0Var2 = e0Var;
        A a7 = a3;
        int i20 = 1;
        this.f7808y.set(0, this.f7800p, true);
        A a9 = this.f7806v;
        if (a9.f1529i) {
            if (a7.f1525e == 1) {
                i6 = Integer.MAX_VALUE;
            } else {
                i6 = Integer.MIN_VALUE;
            }
        } else if (a7.f1525e == 1) {
            i6 = a7.f1527g + a7.f1522b;
        } else {
            i6 = a7.f1526f - a7.f1522b;
        }
        int i21 = a7.f1525e;
        for (int i22 = 0; i22 < this.f7800p; i22++) {
            if (!((ArrayList) this.f7801q[i22].f1845f).isEmpty()) {
                d1(this.f7801q[i22], i21, i6);
            }
        }
        if (this.x) {
            i9 = this.f7802r.i();
        } else {
            i9 = this.f7802r.m();
        }
        boolean z11 = false;
        while (true) {
            int i23 = a7.f1523c;
            if (i23 < 0 || i23 >= k0Var.b()) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9 && (a9.f1529i || !this.f7808y.isEmpty())) {
                View view = e0Var2.k(a7.f1523c, Long.MAX_VALUE).f1737a;
                a7.f1523c += a7.f1524d;
                t0 t0Var = (t0) view.getLayoutParams();
                int b9 = t0Var.f1611a.b();
                c cVar = this.f7790B;
                int[] iArr = (int[]) cVar.f18995b;
                if (iArr == null || b9 >= iArr.length) {
                    i11 = -1;
                } else {
                    i11 = iArr[b9];
                }
                if (i11 == -1) {
                    if (U0(a7.f1525e)) {
                        i19 = this.f7800p - i20;
                        i18 = -1;
                        i17 = -1;
                    } else {
                        i18 = this.f7800p;
                        i19 = 0;
                        i17 = 1;
                    }
                    w0 w0Var2 = null;
                    if (a7.f1525e == i20) {
                        int m4 = this.f7802r.m();
                        int i24 = Integer.MAX_VALUE;
                        while (i19 != i18) {
                            w0 w0Var3 = this.f7801q[i19];
                            int h5 = w0Var3.h(m4);
                            if (h5 < i24) {
                                i24 = h5;
                                w0Var2 = w0Var3;
                            }
                            i19 += i17;
                        }
                    } else {
                        int i25 = this.f7802r.i();
                        int i26 = Integer.MIN_VALUE;
                        while (i19 != i18) {
                            w0 w0Var4 = this.f7801q[i19];
                            int j = w0Var4.j(i25);
                            if (j > i26) {
                                w0Var2 = w0Var4;
                                i26 = j;
                            }
                            i19 += i17;
                        }
                    }
                    w0Var = w0Var2;
                    cVar.i(b9);
                    ((int[]) cVar.f18995b)[b9] = w0Var.f1844e;
                } else {
                    w0Var = this.f7801q[i11];
                }
                t0Var.f1790e = w0Var;
                if (a7.f1525e == 1) {
                    z10 = false;
                    b(view, -1, false);
                } else {
                    z10 = false;
                    b(view, 0, false);
                }
                if (this.f7804t == 1) {
                    i12 = 1;
                    S0(view, Y.w(this.f7805u, this.f1607l, z10 ? 1 : 0, t0Var.width, z10), Y.w(this.f1610o, this.f1608m, C() + F(), t0Var.height, true));
                } else {
                    i12 = 1;
                    S0(view, Y.w(this.f1609n, this.f1607l, E() + D(), t0Var.width, true), Y.w(this.f7805u, this.f1608m, 0, t0Var.height, false));
                }
                if (a7.f1525e == i12) {
                    i14 = w0Var.h(i9);
                    i13 = this.f7802r.e(view) + i14;
                } else {
                    i13 = w0Var.j(i9);
                    i14 = i13 - this.f7802r.e(view);
                }
                if (a7.f1525e == 1) {
                    w0 w0Var5 = t0Var.f1790e;
                    w0Var5.getClass();
                    t0 t0Var2 = (t0) view.getLayoutParams();
                    t0Var2.f1790e = w0Var5;
                    ArrayList arrayList = (ArrayList) w0Var5.f1845f;
                    arrayList.add(view);
                    w0Var5.f1842c = Integer.MIN_VALUE;
                    if (arrayList.size() == 1) {
                        w0Var5.f1841b = Integer.MIN_VALUE;
                    }
                    if (t0Var2.f1611a.i() || t0Var2.f1611a.l()) {
                        w0Var5.f1843d = ((StaggeredGridLayoutManager) w0Var5.f1846g).f7802r.e(view) + w0Var5.f1843d;
                    }
                } else {
                    w0 w0Var6 = t0Var.f1790e;
                    w0Var6.getClass();
                    t0 t0Var3 = (t0) view.getLayoutParams();
                    t0Var3.f1790e = w0Var6;
                    ArrayList arrayList2 = (ArrayList) w0Var6.f1845f;
                    arrayList2.add(0, view);
                    w0Var6.f1841b = Integer.MIN_VALUE;
                    if (arrayList2.size() == 1) {
                        w0Var6.f1842c = Integer.MIN_VALUE;
                    }
                    if (t0Var3.f1611a.i() || t0Var3.f1611a.l()) {
                        w0Var6.f1843d = ((StaggeredGridLayoutManager) w0Var6.f1846g).f7802r.e(view) + w0Var6.f1843d;
                    }
                }
                if (!R0() || this.f7804t != 1) {
                    i15 = this.f7803s.m() + (w0Var.f1844e * this.f7805u);
                    i16 = this.f7803s.e(view) + i15;
                } else {
                    i16 = this.f7803s.i() - (((this.f7800p - 1) - w0Var.f1844e) * this.f7805u);
                    i15 = i16 - this.f7803s.e(view);
                }
                if (this.f7804t == 1) {
                    Y.M(view, i15, i14, i16, i13);
                } else {
                    Y.M(view, i14, i15, i13, i16);
                }
                d1(w0Var, a9.f1525e, i6);
                W0(e0Var2, a9);
                if (a9.f1528h && view.hasFocusable()) {
                    this.f7808y.set(w0Var.f1844e, false);
                }
                i20 = 1;
                z11 = true;
            }
        }
        if (!z11) {
            W0(e0Var2, a9);
        }
        if (a9.f1525e == -1) {
            i10 = this.f7802r.m() - O0(this.f7802r.m());
        } else {
            i10 = N0(this.f7802r.i()) - this.f7802r.i();
        }
        if (i10 > 0) {
            return Math.min(a7.f1522b, i10);
        }
        return 0;
    }

    public final View H0(boolean z9) {
        int m4 = this.f7802r.m();
        int i6 = this.f7802r.i();
        View view = null;
        for (int v9 = v() - 1; v9 >= 0; v9--) {
            View u9 = u(v9);
            int g5 = this.f7802r.g(u9);
            int d9 = this.f7802r.d(u9);
            if (d9 > m4 && g5 < i6) {
                if (d9 <= i6 || !z9) {
                    return u9;
                }
                if (view == null) {
                    view = u9;
                }
            }
        }
        return view;
    }

    public final View I0(boolean z9) {
        int m4 = this.f7802r.m();
        int i6 = this.f7802r.i();
        int v9 = v();
        View view = null;
        for (int i9 = 0; i9 < v9; i9++) {
            View u9 = u(i9);
            int g5 = this.f7802r.g(u9);
            if (this.f7802r.d(u9) > m4 && g5 < i6) {
                if (g5 >= m4 || !z9) {
                    return u9;
                }
                if (view == null) {
                    view = u9;
                }
            }
        }
        return view;
    }

    public final void J0(e0 e0Var, k0 k0Var, boolean z9) {
        int i6;
        int N02 = N0(Integer.MIN_VALUE);
        if (N02 != Integer.MIN_VALUE && (i6 = this.f7802r.i() - N02) > 0) {
            int i9 = i6 - (-a1(-i6, e0Var, k0Var));
            if (z9 && i9 > 0) {
                this.f7802r.r(i9);
            }
        }
    }

    public final boolean K() {
        if (this.f7791C != 0) {
            return true;
        }
        return false;
    }

    public final void K0(e0 e0Var, k0 k0Var, boolean z9) {
        int m4;
        int O02 = O0(Integer.MAX_VALUE);
        if (O02 != Integer.MAX_VALUE && (m4 = O02 - this.f7802r.m()) > 0) {
            int a12 = m4 - a1(m4, e0Var, k0Var);
            if (z9 && a12 > 0) {
                this.f7802r.r(-a12);
            }
        }
    }

    public final int L0() {
        if (v() == 0) {
            return 0;
        }
        return Y.G(u(0));
    }

    public final int M0() {
        int v9 = v();
        if (v9 == 0) {
            return 0;
        }
        return Y.G(u(v9 - 1));
    }

    public final void N(int i6) {
        super.N(i6);
        for (int i9 = 0; i9 < this.f7800p; i9++) {
            w0 w0Var = this.f7801q[i9];
            int i10 = w0Var.f1841b;
            if (i10 != Integer.MIN_VALUE) {
                w0Var.f1841b = i10 + i6;
            }
            int i11 = w0Var.f1842c;
            if (i11 != Integer.MIN_VALUE) {
                w0Var.f1842c = i11 + i6;
            }
        }
    }

    public final int N0(int i6) {
        int h5 = this.f7801q[0].h(i6);
        for (int i9 = 1; i9 < this.f7800p; i9++) {
            int h9 = this.f7801q[i9].h(i6);
            if (h9 > h5) {
                h5 = h9;
            }
        }
        return h5;
    }

    public final void O(int i6) {
        super.O(i6);
        for (int i9 = 0; i9 < this.f7800p; i9++) {
            w0 w0Var = this.f7801q[i9];
            int i10 = w0Var.f1841b;
            if (i10 != Integer.MIN_VALUE) {
                w0Var.f1841b = i10 + i6;
            }
            int i11 = w0Var.f1842c;
            if (i11 != Integer.MIN_VALUE) {
                w0Var.f1842c = i11 + i6;
            }
        }
    }

    public final int O0(int i6) {
        int j = this.f7801q[0].j(i6);
        for (int i9 = 1; i9 < this.f7800p; i9++) {
            int j5 = this.f7801q[i9].j(i6);
            if (j5 < j) {
                j = j5;
            }
        }
        return j;
    }

    public final void P() {
        this.f7790B.h();
        for (int i6 = 0; i6 < this.f7800p; i6++) {
            this.f7801q[i6].b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00cc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P0(int r11, int r12, int r13) {
        /*
            r10 = this;
            boolean r0 = r10.x
            if (r0 == 0) goto L_0x0009
            int r0 = r10.M0()
            goto L_0x000d
        L_0x0009:
            int r0 = r10.L0()
        L_0x000d:
            r1 = 8
            if (r13 != r1) goto L_0x001b
            if (r11 >= r12) goto L_0x0017
            int r2 = r12 + 1
        L_0x0015:
            r3 = r11
            goto L_0x001e
        L_0x0017:
            int r2 = r11 + 1
            r3 = r12
            goto L_0x001e
        L_0x001b:
            int r2 = r11 + r12
            goto L_0x0015
        L_0x001e:
            io.sentry.internal.debugmeta.c r4 = r10.f7790B
            java.lang.Object r5 = r4.f18995b
            int[] r5 = (int[]) r5
            r6 = -1
            if (r5 != 0) goto L_0x0029
            goto L_0x00b3
        L_0x0029:
            int r5 = r5.length
            if (r3 < r5) goto L_0x002e
            goto L_0x00b3
        L_0x002e:
            java.lang.Object r5 = r4.f18996c
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 != 0) goto L_0x0036
        L_0x0034:
            r5 = -1
            goto L_0x0091
        L_0x0036:
            r7 = 0
            if (r5 != 0) goto L_0x003a
            goto L_0x0055
        L_0x003a:
            int r5 = r5.size()
            int r5 = r5 + -1
        L_0x0040:
            if (r5 < 0) goto L_0x0055
            java.lang.Object r8 = r4.f18996c
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.lang.Object r8 = r8.get(r5)
            H0.u0 r8 = (H0.u0) r8
            int r9 = r8.f1794a
            if (r9 != r3) goto L_0x0052
            r7 = r8
            goto L_0x0055
        L_0x0052:
            int r5 = r5 + -1
            goto L_0x0040
        L_0x0055:
            if (r7 == 0) goto L_0x005e
            java.lang.Object r5 = r4.f18996c
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            r5.remove(r7)
        L_0x005e:
            java.lang.Object r5 = r4.f18996c
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r5 = r5.size()
            r7 = 0
        L_0x0067:
            if (r7 >= r5) goto L_0x007b
            java.lang.Object r8 = r4.f18996c
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.lang.Object r8 = r8.get(r7)
            H0.u0 r8 = (H0.u0) r8
            int r8 = r8.f1794a
            if (r8 < r3) goto L_0x0078
            goto L_0x007c
        L_0x0078:
            int r7 = r7 + 1
            goto L_0x0067
        L_0x007b:
            r7 = -1
        L_0x007c:
            if (r7 == r6) goto L_0x0034
            java.lang.Object r5 = r4.f18996c
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r5 = r5.get(r7)
            H0.u0 r5 = (H0.u0) r5
            java.lang.Object r8 = r4.f18996c
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            r8.remove(r7)
            int r5 = r5.f1794a
        L_0x0091:
            if (r5 != r6) goto L_0x00a1
            java.lang.Object r5 = r4.f18995b
            int[] r5 = (int[]) r5
            int r7 = r5.length
            java.util.Arrays.fill(r5, r3, r7, r6)
            java.lang.Object r5 = r4.f18995b
            int[] r5 = (int[]) r5
            int r5 = r5.length
            goto L_0x00b3
        L_0x00a1:
            int r5 = r5 + 1
            java.lang.Object r7 = r4.f18995b
            int[] r7 = (int[]) r7
            int r7 = r7.length
            int r5 = java.lang.Math.min(r5, r7)
            java.lang.Object r7 = r4.f18995b
            int[] r7 = (int[]) r7
            java.util.Arrays.fill(r7, r3, r5, r6)
        L_0x00b3:
            r5 = 1
            if (r13 == r5) goto L_0x00c7
            r6 = 2
            if (r13 == r6) goto L_0x00c3
            if (r13 == r1) goto L_0x00bc
            goto L_0x00ca
        L_0x00bc:
            r4.B(r11, r5)
            r4.A(r12, r5)
            goto L_0x00ca
        L_0x00c3:
            r4.B(r11, r12)
            goto L_0x00ca
        L_0x00c7:
            r4.A(r11, r12)
        L_0x00ca:
            if (r2 > r0) goto L_0x00cd
            return
        L_0x00cd:
            boolean r11 = r10.x
            if (r11 == 0) goto L_0x00d6
            int r11 = r10.L0()
            goto L_0x00da
        L_0x00d6:
            int r11 = r10.M0()
        L_0x00da:
            if (r3 > r11) goto L_0x00df
            r10.m0()
        L_0x00df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.P0(int, int, int):void");
    }

    public final View Q0() {
        char c9;
        boolean z9;
        boolean z10;
        int v9 = v();
        int i6 = v9 - 1;
        BitSet bitSet = new BitSet(this.f7800p);
        bitSet.set(0, this.f7800p, true);
        int i9 = -1;
        if (this.f7804t != 1 || !R0()) {
            c9 = 65535;
        } else {
            c9 = 1;
        }
        if (this.x) {
            v9 = -1;
        } else {
            i6 = 0;
        }
        if (i6 < v9) {
            i9 = 1;
        }
        while (i6 != v9) {
            View u9 = u(i6);
            t0 t0Var = (t0) u9.getLayoutParams();
            if (bitSet.get(t0Var.f1790e.f1844e)) {
                w0 w0Var = t0Var.f1790e;
                if (this.x) {
                    int i10 = w0Var.f1842c;
                    if (i10 == Integer.MIN_VALUE) {
                        w0Var.a();
                        i10 = w0Var.f1842c;
                    }
                    if (i10 < this.f7802r.i()) {
                        ArrayList arrayList = (ArrayList) w0Var.f1845f;
                        ((t0) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                    }
                    bitSet.clear(t0Var.f1790e.f1844e);
                } else {
                    int i11 = w0Var.f1841b;
                    if (i11 == Integer.MIN_VALUE) {
                        View view = (View) ((ArrayList) w0Var.f1845f).get(0);
                        w0Var.f1841b = ((StaggeredGridLayoutManager) w0Var.f1846g).f7802r.g(view);
                        ((t0) view.getLayoutParams()).getClass();
                        i11 = w0Var.f1841b;
                    }
                    if (i11 > this.f7802r.m()) {
                        ((t0) ((View) ((ArrayList) w0Var.f1845f).get(0)).getLayoutParams()).getClass();
                    }
                    bitSet.clear(t0Var.f1790e.f1844e);
                }
                return u9;
            }
            i6 += i9;
            if (i6 != v9) {
                View u10 = u(i6);
                if (this.x) {
                    int d9 = this.f7802r.d(u9);
                    int d10 = this.f7802r.d(u10);
                    if (d9 < d10) {
                        return u9;
                    }
                    if (d9 != d10) {
                        continue;
                    }
                } else {
                    int g5 = this.f7802r.g(u9);
                    int g9 = this.f7802r.g(u10);
                    if (g5 > g9) {
                        return u9;
                    }
                    if (g5 != g9) {
                        continue;
                    }
                }
                if (t0Var.f1790e.f1844e - ((t0) u10.getLayoutParams()).f1790e.f1844e < 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (c9 < 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z9 != z10) {
                    return u9;
                }
            }
        }
        return null;
    }

    public final void R(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1598b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f7799K);
        }
        for (int i6 = 0; i6 < this.f7800p; i6++) {
            this.f7801q[i6].b();
        }
        recyclerView.requestLayout();
    }

    public final boolean R0() {
        if (ViewCompat.s(this.f1598b) == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0050, code lost:
        if (r8.f7804t == 1) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0055, code lost:
        if (r8.f7804t == 0) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0062, code lost:
        if (R0() == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x006f, code lost:
        if (R0() == false) goto L_0x0064;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0074 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View S(android.view.View r9, int r10, H0.e0 r11, H0.k0 r12) {
        /*
            r8 = this;
            int r0 = r8.v()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            androidx.recyclerview.widget.RecyclerView r0 = r8.f1598b
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            r9 = r1
            goto L_0x0022
        L_0x000e:
            android.view.View r9 = r0.D(r9)
            if (r9 != 0) goto L_0x0015
            goto L_0x000c
        L_0x0015:
            C.c r0 = r8.f1597a
            java.lang.Object r0 = r0.f463b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L_0x0022
            goto L_0x000c
        L_0x0022:
            if (r9 != 0) goto L_0x0025
            return r1
        L_0x0025:
            r8.Z0()
            r0 = 1
            r2 = -1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == r0) goto L_0x0066
            r4 = 2
            if (r10 == r4) goto L_0x0058
            r4 = 17
            if (r10 == r4) goto L_0x0053
            r4 = 33
            if (r10 == r4) goto L_0x004e
            r4 = 66
            if (r10 == r4) goto L_0x0049
            r4 = 130(0x82, float:1.82E-43)
            if (r10 == r4) goto L_0x0044
        L_0x0041:
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0072
        L_0x0044:
            int r10 = r8.f7804t
            if (r10 != r0) goto L_0x0041
            goto L_0x005c
        L_0x0049:
            int r10 = r8.f7804t
            if (r10 != 0) goto L_0x0041
            goto L_0x005c
        L_0x004e:
            int r10 = r8.f7804t
            if (r10 != r0) goto L_0x0041
            goto L_0x0064
        L_0x0053:
            int r10 = r8.f7804t
            if (r10 != 0) goto L_0x0041
            goto L_0x0064
        L_0x0058:
            int r10 = r8.f7804t
            if (r10 != r0) goto L_0x005e
        L_0x005c:
            r10 = 1
            goto L_0x0072
        L_0x005e:
            boolean r10 = r8.R0()
            if (r10 == 0) goto L_0x005c
        L_0x0064:
            r10 = -1
            goto L_0x0072
        L_0x0066:
            int r10 = r8.f7804t
            if (r10 != r0) goto L_0x006b
            goto L_0x0064
        L_0x006b:
            boolean r10 = r8.R0()
            if (r10 == 0) goto L_0x0064
            goto L_0x005c
        L_0x0072:
            if (r10 != r3) goto L_0x0075
            return r1
        L_0x0075:
            android.view.ViewGroup$LayoutParams r3 = r9.getLayoutParams()
            H0.t0 r3 = (H0.t0) r3
            r3.getClass()
            H0.w0 r3 = r3.f1790e
            if (r10 != r0) goto L_0x0087
            int r4 = r8.M0()
            goto L_0x008b
        L_0x0087:
            int r4 = r8.L0()
        L_0x008b:
            r8.c1(r4, r12)
            r8.b1(r10)
            H0.A r5 = r8.f7806v
            int r6 = r5.f1524d
            int r6 = r6 + r4
            r5.f1523c = r6
            H0.J r6 = r8.f7802r
            int r6 = r6.n()
            float r6 = (float) r6
            r7 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r6 = r6 * r7
            int r6 = (int) r6
            r5.f1522b = r6
            r5.f1528h = r0
            r6 = 0
            r5.f1521a = r6
            r8.G0(r11, r5, r12)
            boolean r11 = r8.x
            r8.f7792D = r11
            android.view.View r11 = r3.i(r4, r10)
            if (r11 == 0) goto L_0x00bc
            if (r11 == r9) goto L_0x00bc
            return r11
        L_0x00bc:
            boolean r11 = r8.U0(r10)
            if (r11 == 0) goto L_0x00d7
            int r11 = r8.f7800p
            int r11 = r11 - r0
        L_0x00c5:
            if (r11 < 0) goto L_0x00ec
            H0.w0[] r12 = r8.f7801q
            r12 = r12[r11]
            android.view.View r12 = r12.i(r4, r10)
            if (r12 == 0) goto L_0x00d4
            if (r12 == r9) goto L_0x00d4
            return r12
        L_0x00d4:
            int r11 = r11 + -1
            goto L_0x00c5
        L_0x00d7:
            r11 = 0
        L_0x00d8:
            int r12 = r8.f7800p
            if (r11 >= r12) goto L_0x00ec
            H0.w0[] r12 = r8.f7801q
            r12 = r12[r11]
            android.view.View r12 = r12.i(r4, r10)
            if (r12 == 0) goto L_0x00e9
            if (r12 == r9) goto L_0x00e9
            return r12
        L_0x00e9:
            int r11 = r11 + 1
            goto L_0x00d8
        L_0x00ec:
            boolean r11 = r8.f7807w
            r11 = r11 ^ r0
            if (r10 != r2) goto L_0x00f3
            r12 = 1
            goto L_0x00f4
        L_0x00f3:
            r12 = 0
        L_0x00f4:
            if (r11 != r12) goto L_0x00f8
            r11 = 1
            goto L_0x00f9
        L_0x00f8:
            r11 = 0
        L_0x00f9:
            if (r11 == 0) goto L_0x0100
            int r12 = r3.d()
            goto L_0x0104
        L_0x0100:
            int r12 = r3.e()
        L_0x0104:
            android.view.View r12 = r8.q(r12)
            if (r12 == 0) goto L_0x010d
            if (r12 == r9) goto L_0x010d
            return r12
        L_0x010d:
            boolean r10 = r8.U0(r10)
            if (r10 == 0) goto L_0x013c
            int r10 = r8.f7800p
            int r10 = r10 - r0
        L_0x0116:
            if (r10 < 0) goto L_0x015f
            int r12 = r3.f1844e
            if (r10 != r12) goto L_0x011d
            goto L_0x0139
        L_0x011d:
            if (r11 == 0) goto L_0x0128
            H0.w0[] r12 = r8.f7801q
            r12 = r12[r10]
            int r12 = r12.d()
            goto L_0x0130
        L_0x0128:
            H0.w0[] r12 = r8.f7801q
            r12 = r12[r10]
            int r12 = r12.e()
        L_0x0130:
            android.view.View r12 = r8.q(r12)
            if (r12 == 0) goto L_0x0139
            if (r12 == r9) goto L_0x0139
            return r12
        L_0x0139:
            int r10 = r10 + -1
            goto L_0x0116
        L_0x013c:
            int r10 = r8.f7800p
            if (r6 >= r10) goto L_0x015f
            if (r11 == 0) goto L_0x014b
            H0.w0[] r10 = r8.f7801q
            r10 = r10[r6]
            int r10 = r10.d()
            goto L_0x0153
        L_0x014b:
            H0.w0[] r10 = r8.f7801q
            r10 = r10[r6]
            int r10 = r10.e()
        L_0x0153:
            android.view.View r10 = r8.q(r10)
            if (r10 == 0) goto L_0x015c
            if (r10 == r9) goto L_0x015c
            return r10
        L_0x015c:
            int r6 = r6 + 1
            goto L_0x013c
        L_0x015f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.S(android.view.View, int, H0.e0, H0.k0):android.view.View");
    }

    public final void S0(View view, int i6, int i9) {
        RecyclerView recyclerView = this.f1598b;
        Rect rect = this.f7795G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.M(view));
        }
        t0 t0Var = (t0) view.getLayoutParams();
        int e12 = e1(i6, t0Var.leftMargin + rect.left, t0Var.rightMargin + rect.right);
        int e13 = e1(i9, t0Var.topMargin + rect.top, t0Var.bottomMargin + rect.bottom);
        if (v0(view, e12, e13, t0Var)) {
            view.measure(e12, e13);
        }
    }

    public final void T(AccessibilityEvent accessibilityEvent) {
        super.T(accessibilityEvent);
        if (v() > 0) {
            View I02 = I0(false);
            View H02 = H0(false);
            if (I02 != null && H02 != null) {
                int G9 = Y.G(I02);
                int G10 = Y.G(H02);
                if (G9 < G10) {
                    accessibilityEvent.setFromIndex(G9);
                    accessibilityEvent.setToIndex(G10);
                    return;
                }
                accessibilityEvent.setFromIndex(G10);
                accessibilityEvent.setToIndex(G9);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0409, code lost:
        if (C0() != false) goto L_0x040d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void T0(H0.e0 r17, H0.k0 r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            H0.v0 r3 = r0.f7794F
            r4 = -1
            H0.s0 r5 = r0.f7796H
            if (r3 != 0) goto L_0x0011
            int r3 = r0.f7809z
            if (r3 == r4) goto L_0x001e
        L_0x0011:
            int r3 = r18.b()
            if (r3 != 0) goto L_0x001e
            r16.h0(r17)
            r5.a()
            return
        L_0x001e:
            boolean r3 = r5.f1782e
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L_0x002f
            int r3 = r0.f7809z
            if (r3 != r4) goto L_0x002f
            H0.v0 r3 = r0.f7794F
            if (r3 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r3 = 0
            goto L_0x0030
        L_0x002f:
            r3 = 1
        L_0x0030:
            io.sentry.internal.debugmeta.c r8 = r0.f7790B
            androidx.recyclerview.widget.StaggeredGridLayoutManager r9 = r5.f1784g
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == 0) goto L_0x020e
            r5.a()
            H0.v0 r11 = r0.f7794F
            if (r11 == 0) goto L_0x00c3
            int r12 = r11.f1828c
            r13 = 0
            if (r12 <= 0) goto L_0x0088
            int r14 = r0.f7800p
            if (r12 != r14) goto L_0x007a
            r11 = 0
        L_0x0049:
            int r12 = r0.f7800p
            if (r11 >= r12) goto L_0x0088
            H0.w0[] r12 = r0.f7801q
            r12 = r12[r11]
            r12.b()
            H0.v0 r12 = r0.f7794F
            int[] r14 = r12.f1829d
            r14 = r14[r11]
            if (r14 == r10) goto L_0x006f
            boolean r12 = r12.f1834i
            if (r12 == 0) goto L_0x0068
            H0.J r12 = r0.f7802r
            int r12 = r12.i()
        L_0x0066:
            int r14 = r14 + r12
            goto L_0x006f
        L_0x0068:
            H0.J r12 = r0.f7802r
            int r12 = r12.m()
            goto L_0x0066
        L_0x006f:
            H0.w0[] r12 = r0.f7801q
            r12 = r12[r11]
            r12.f1841b = r14
            r12.f1842c = r14
            int r11 = r11 + 1
            goto L_0x0049
        L_0x007a:
            r11.f1829d = r13
            r11.f1828c = r6
            r11.f1830e = r6
            r11.f1831f = r13
            r11.f1832g = r13
            int r12 = r11.f1827b
            r11.f1826a = r12
        L_0x0088:
            H0.v0 r11 = r0.f7794F
            boolean r12 = r11.j
            r0.f7793E = r12
            boolean r11 = r11.f1833h
            r0.c(r13)
            H0.v0 r12 = r0.f7794F
            if (r12 == 0) goto L_0x009d
            boolean r13 = r12.f1833h
            if (r13 == r11) goto L_0x009d
            r12.f1833h = r11
        L_0x009d:
            r0.f7807w = r11
            r16.m0()
            r16.Z0()
            H0.v0 r11 = r0.f7794F
            int r12 = r11.f1826a
            if (r12 == r4) goto L_0x00b2
            r0.f7809z = r12
            boolean r12 = r11.f1834i
            r5.f1780c = r12
            goto L_0x00b6
        L_0x00b2:
            boolean r12 = r0.x
            r5.f1780c = r12
        L_0x00b6:
            int r12 = r11.f1830e
            if (r12 <= r7) goto L_0x00ca
            int[] r12 = r11.f1831f
            r8.f18995b = r12
            java.util.ArrayList r11 = r11.f1832g
            r8.f18996c = r11
            goto L_0x00ca
        L_0x00c3:
            r16.Z0()
            boolean r11 = r0.x
            r5.f1780c = r11
        L_0x00ca:
            boolean r11 = r2.f1694g
            if (r11 != 0) goto L_0x01cb
            int r11 = r0.f7809z
            if (r11 != r4) goto L_0x00d4
            goto L_0x01cb
        L_0x00d4:
            if (r11 < 0) goto L_0x01c7
            int r12 = r18.b()
            if (r11 < r12) goto L_0x00de
            goto L_0x01c7
        L_0x00de:
            H0.v0 r11 = r0.f7794F
            if (r11 == 0) goto L_0x00f3
            int r12 = r11.f1826a
            if (r12 == r4) goto L_0x00f3
            int r11 = r11.f1828c
            if (r11 >= r7) goto L_0x00eb
            goto L_0x00f3
        L_0x00eb:
            r5.f1779b = r10
            int r11 = r0.f7809z
            r5.f1778a = r11
            goto L_0x020c
        L_0x00f3:
            int r11 = r0.f7809z
            android.view.View r11 = r0.q(r11)
            if (r11 == 0) goto L_0x0188
            boolean r12 = r0.x
            if (r12 == 0) goto L_0x0104
            int r12 = r16.M0()
            goto L_0x0108
        L_0x0104:
            int r12 = r16.L0()
        L_0x0108:
            r5.f1778a = r12
            int r12 = r0.f7789A
            if (r12 == r10) goto L_0x013a
            boolean r12 = r5.f1780c
            if (r12 == 0) goto L_0x0126
            H0.J r12 = r0.f7802r
            int r12 = r12.i()
            int r13 = r0.f7789A
            int r12 = r12 - r13
            H0.J r13 = r0.f7802r
            int r11 = r13.d(r11)
            int r12 = r12 - r11
            r5.f1779b = r12
            goto L_0x020c
        L_0x0126:
            H0.J r12 = r0.f7802r
            int r12 = r12.m()
            int r13 = r0.f7789A
            int r12 = r12 + r13
            H0.J r13 = r0.f7802r
            int r11 = r13.g(r11)
            int r12 = r12 - r11
            r5.f1779b = r12
            goto L_0x020c
        L_0x013a:
            H0.J r12 = r0.f7802r
            int r12 = r12.e(r11)
            H0.J r13 = r0.f7802r
            int r13 = r13.n()
            if (r12 <= r13) goto L_0x015d
            boolean r11 = r5.f1780c
            if (r11 == 0) goto L_0x0153
            H0.J r11 = r0.f7802r
            int r11 = r11.i()
            goto L_0x0159
        L_0x0153:
            H0.J r11 = r0.f7802r
            int r11 = r11.m()
        L_0x0159:
            r5.f1779b = r11
            goto L_0x020c
        L_0x015d:
            H0.J r12 = r0.f7802r
            int r12 = r12.g(r11)
            H0.J r13 = r0.f7802r
            int r13 = r13.m()
            int r12 = r12 - r13
            if (r12 >= 0) goto L_0x0171
            int r11 = -r12
            r5.f1779b = r11
            goto L_0x020c
        L_0x0171:
            H0.J r12 = r0.f7802r
            int r12 = r12.i()
            H0.J r13 = r0.f7802r
            int r11 = r13.d(r11)
            int r12 = r12 - r11
            if (r12 >= 0) goto L_0x0184
            r5.f1779b = r12
            goto L_0x020c
        L_0x0184:
            r5.f1779b = r10
            goto L_0x020c
        L_0x0188:
            int r11 = r0.f7809z
            r5.f1778a = r11
            int r12 = r0.f7789A
            if (r12 != r10) goto L_0x01ad
            int r11 = r0.B0(r11)
            if (r11 != r7) goto L_0x0198
            r11 = 1
            goto L_0x0199
        L_0x0198:
            r11 = 0
        L_0x0199:
            r5.f1780c = r11
            if (r11 == 0) goto L_0x01a4
            H0.J r11 = r9.f7802r
            int r11 = r11.i()
            goto L_0x01aa
        L_0x01a4:
            H0.J r11 = r9.f7802r
            int r11 = r11.m()
        L_0x01aa:
            r5.f1779b = r11
            goto L_0x01c4
        L_0x01ad:
            boolean r11 = r5.f1780c
            if (r11 == 0) goto L_0x01bb
            H0.J r11 = r9.f7802r
            int r11 = r11.i()
            int r11 = r11 - r12
            r5.f1779b = r11
            goto L_0x01c4
        L_0x01bb:
            H0.J r11 = r9.f7802r
            int r11 = r11.m()
            int r11 = r11 + r12
            r5.f1779b = r11
        L_0x01c4:
            r5.f1781d = r7
            goto L_0x020c
        L_0x01c7:
            r0.f7809z = r4
            r0.f7789A = r10
        L_0x01cb:
            boolean r11 = r0.f7792D
            if (r11 == 0) goto L_0x01ec
            int r11 = r18.b()
            int r12 = r16.v()
            int r12 = r12 - r7
        L_0x01d8:
            if (r12 < 0) goto L_0x01ea
            android.view.View r13 = r0.u(r12)
            int r13 = H0.Y.G(r13)
            if (r13 < 0) goto L_0x01e7
            if (r13 >= r11) goto L_0x01e7
            goto L_0x0208
        L_0x01e7:
            int r12 = r12 + -1
            goto L_0x01d8
        L_0x01ea:
            r13 = 0
            goto L_0x0208
        L_0x01ec:
            int r11 = r18.b()
            int r12 = r16.v()
            r13 = 0
        L_0x01f5:
            if (r13 >= r12) goto L_0x01ea
            android.view.View r14 = r0.u(r13)
            int r14 = H0.Y.G(r14)
            if (r14 < 0) goto L_0x0205
            if (r14 >= r11) goto L_0x0205
            r13 = r14
            goto L_0x0208
        L_0x0205:
            int r13 = r13 + 1
            goto L_0x01f5
        L_0x0208:
            r5.f1778a = r13
            r5.f1779b = r10
        L_0x020c:
            r5.f1782e = r7
        L_0x020e:
            H0.v0 r11 = r0.f7794F
            if (r11 != 0) goto L_0x0229
            int r11 = r0.f7809z
            if (r11 != r4) goto L_0x0229
            boolean r11 = r5.f1780c
            boolean r12 = r0.f7792D
            if (r11 != r12) goto L_0x0224
            boolean r11 = r16.R0()
            boolean r12 = r0.f7793E
            if (r11 == r12) goto L_0x0229
        L_0x0224:
            r8.h()
            r5.f1781d = r7
        L_0x0229:
            int r8 = r16.v()
            if (r8 <= 0) goto L_0x02d6
            H0.v0 r8 = r0.f7794F
            if (r8 == 0) goto L_0x0237
            int r8 = r8.f1828c
            if (r8 >= r7) goto L_0x02d6
        L_0x0237:
            boolean r8 = r5.f1781d
            if (r8 == 0) goto L_0x0256
            r3 = 0
        L_0x023c:
            int r8 = r0.f7800p
            if (r3 >= r8) goto L_0x02d6
            H0.w0[] r8 = r0.f7801q
            r8 = r8[r3]
            r8.b()
            int r8 = r5.f1779b
            if (r8 == r10) goto L_0x0253
            H0.w0[] r9 = r0.f7801q
            r9 = r9[r3]
            r9.f1841b = r8
            r9.f1842c = r8
        L_0x0253:
            int r3 = r3 + 1
            goto L_0x023c
        L_0x0256:
            if (r3 != 0) goto L_0x0274
            int[] r3 = r5.f1783f
            if (r3 != 0) goto L_0x025d
            goto L_0x0274
        L_0x025d:
            r3 = 0
        L_0x025e:
            int r8 = r0.f7800p
            if (r3 >= r8) goto L_0x02d6
            H0.w0[] r8 = r0.f7801q
            r8 = r8[r3]
            r8.b()
            int[] r9 = r5.f1783f
            r9 = r9[r3]
            r8.f1841b = r9
            r8.f1842c = r9
            int r3 = r3 + 1
            goto L_0x025e
        L_0x0274:
            r3 = 0
        L_0x0275:
            int r8 = r0.f7800p
            if (r3 >= r8) goto L_0x02b5
            H0.w0[] r8 = r0.f7801q
            r8 = r8[r3]
            boolean r11 = r0.x
            int r12 = r5.f1779b
            if (r11 == 0) goto L_0x0288
            int r13 = r8.h(r10)
            goto L_0x028c
        L_0x0288:
            int r13 = r8.j(r10)
        L_0x028c:
            r8.b()
            if (r13 != r10) goto L_0x0292
            goto L_0x02b2
        L_0x0292:
            java.lang.Object r14 = r8.f1846g
            androidx.recyclerview.widget.StaggeredGridLayoutManager r14 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r14
            if (r11 == 0) goto L_0x02a0
            H0.J r15 = r14.f7802r
            int r15 = r15.i()
            if (r13 < r15) goto L_0x02b2
        L_0x02a0:
            if (r11 != 0) goto L_0x02ab
            H0.J r11 = r14.f7802r
            int r11 = r11.m()
            if (r13 <= r11) goto L_0x02ab
            goto L_0x02b2
        L_0x02ab:
            if (r12 == r10) goto L_0x02ae
            int r13 = r13 + r12
        L_0x02ae:
            r8.f1842c = r13
            r8.f1841b = r13
        L_0x02b2:
            int r3 = r3 + 1
            goto L_0x0275
        L_0x02b5:
            H0.w0[] r3 = r0.f7801q
            int r8 = r3.length
            int[] r11 = r5.f1783f
            if (r11 == 0) goto L_0x02bf
            int r11 = r11.length
            if (r11 >= r8) goto L_0x02c6
        L_0x02bf:
            H0.w0[] r9 = r9.f7801q
            int r9 = r9.length
            int[] r9 = new int[r9]
            r5.f1783f = r9
        L_0x02c6:
            r9 = 0
        L_0x02c7:
            if (r9 >= r8) goto L_0x02d6
            int[] r11 = r5.f1783f
            r12 = r3[r9]
            int r12 = r12.j(r10)
            r11[r9] = r12
            int r9 = r9 + 1
            goto L_0x02c7
        L_0x02d6:
            r16.p(r17)
            H0.A r3 = r0.f7806v
            r3.f1521a = r6
            H0.J r8 = r0.f7803s
            int r8 = r8.n()
            int r9 = r0.f7800p
            int r9 = r8 / r9
            r0.f7805u = r9
            H0.J r9 = r0.f7803s
            int r9 = r9.k()
            android.view.View.MeasureSpec.makeMeasureSpec(r8, r9)
            int r8 = r5.f1778a
            r0.c1(r8, r2)
            boolean r8 = r5.f1780c
            if (r8 == 0) goto L_0x030f
            r0.b1(r4)
            r0.G0(r1, r3, r2)
            r0.b1(r7)
            int r4 = r5.f1778a
            int r8 = r3.f1524d
            int r4 = r4 + r8
            r3.f1523c = r4
            r0.G0(r1, r3, r2)
            goto L_0x0322
        L_0x030f:
            r0.b1(r7)
            r0.G0(r1, r3, r2)
            r0.b1(r4)
            int r4 = r5.f1778a
            int r8 = r3.f1524d
            int r4 = r4 + r8
            r3.f1523c = r4
            r0.G0(r1, r3, r2)
        L_0x0322:
            H0.J r3 = r0.f7803s
            int r3 = r3.k()
            r4 = 1073741824(0x40000000, float:2.0)
            if (r3 != r4) goto L_0x032e
            goto L_0x03cf
        L_0x032e:
            int r3 = r16.v()
            r4 = 0
            r8 = 0
        L_0x0334:
            if (r8 >= r3) goto L_0x0356
            android.view.View r9 = r0.u(r8)
            H0.J r11 = r0.f7803s
            int r11 = r11.e(r9)
            float r11 = (float) r11
            int r12 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r12 >= 0) goto L_0x0346
            goto L_0x0353
        L_0x0346:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            H0.t0 r9 = (H0.t0) r9
            r9.getClass()
            float r4 = java.lang.Math.max(r4, r11)
        L_0x0353:
            int r8 = r8 + 1
            goto L_0x0334
        L_0x0356:
            int r8 = r0.f7805u
            int r9 = r0.f7800p
            float r9 = (float) r9
            float r4 = r4 * r9
            int r4 = java.lang.Math.round(r4)
            H0.J r9 = r0.f7803s
            int r9 = r9.k()
            if (r9 != r10) goto L_0x0373
            H0.J r9 = r0.f7803s
            int r9 = r9.n()
            int r4 = java.lang.Math.min(r4, r9)
        L_0x0373:
            int r9 = r0.f7800p
            int r9 = r4 / r9
            r0.f7805u = r9
            H0.J r9 = r0.f7803s
            int r9 = r9.k()
            android.view.View.MeasureSpec.makeMeasureSpec(r4, r9)
            int r4 = r0.f7805u
            if (r4 != r8) goto L_0x0387
            goto L_0x03cf
        L_0x0387:
            r4 = 0
        L_0x0388:
            if (r4 >= r3) goto L_0x03cf
            android.view.View r9 = r0.u(r4)
            android.view.ViewGroup$LayoutParams r10 = r9.getLayoutParams()
            H0.t0 r10 = (H0.t0) r10
            r10.getClass()
            boolean r11 = r16.R0()
            if (r11 == 0) goto L_0x03b5
            int r11 = r0.f7804t
            if (r11 != r7) goto L_0x03b5
            int r11 = r0.f7800p
            int r11 = r11 - r7
            H0.w0 r10 = r10.f1790e
            int r10 = r10.f1844e
            int r11 = r11 - r10
            int r10 = -r11
            int r11 = r0.f7805u
            int r11 = r11 * r10
            int r10 = r10 * r8
            int r11 = r11 - r10
            r9.offsetLeftAndRight(r11)
            goto L_0x03cc
        L_0x03b5:
            H0.w0 r10 = r10.f1790e
            int r10 = r10.f1844e
            int r11 = r0.f7805u
            int r11 = r11 * r10
            int r10 = r10 * r8
            int r12 = r0.f7804t
            if (r12 != r7) goto L_0x03c8
            int r11 = r11 - r10
            r9.offsetLeftAndRight(r11)
            goto L_0x03cc
        L_0x03c8:
            int r11 = r11 - r10
            r9.offsetTopAndBottom(r11)
        L_0x03cc:
            int r4 = r4 + 1
            goto L_0x0388
        L_0x03cf:
            int r3 = r16.v()
            if (r3 <= 0) goto L_0x03e6
            boolean r3 = r0.x
            if (r3 == 0) goto L_0x03e0
            r0.J0(r1, r2, r7)
            r0.K0(r1, r2, r6)
            goto L_0x03e6
        L_0x03e0:
            r0.K0(r1, r2, r7)
            r0.J0(r1, r2, r6)
        L_0x03e6:
            if (r19 == 0) goto L_0x040c
            boolean r3 = r2.f1694g
            if (r3 != 0) goto L_0x040c
            int r3 = r0.f7791C
            if (r3 == 0) goto L_0x040c
            int r3 = r16.v()
            if (r3 <= 0) goto L_0x040c
            android.view.View r3 = r16.Q0()
            if (r3 == 0) goto L_0x040c
            androidx.recyclerview.widget.RecyclerView r3 = r0.f1598b
            if (r3 == 0) goto L_0x0405
            E2.e r4 = r0.f7799K
            r3.removeCallbacks(r4)
        L_0x0405:
            boolean r3 = r16.C0()
            if (r3 == 0) goto L_0x040c
            goto L_0x040d
        L_0x040c:
            r7 = 0
        L_0x040d:
            boolean r3 = r2.f1694g
            if (r3 == 0) goto L_0x0414
            r5.a()
        L_0x0414:
            boolean r3 = r5.f1780c
            r0.f7792D = r3
            boolean r3 = r16.R0()
            r0.f7793E = r3
            if (r7 == 0) goto L_0x0426
            r5.a()
            r0.T0(r1, r2, r6)
        L_0x0426:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.T0(H0.e0, H0.k0, boolean):void");
    }

    public final boolean U0(int i6) {
        boolean z9;
        boolean z10;
        boolean z11;
        if (this.f7804t == 0) {
            if (i6 == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 != this.x) {
                return true;
            }
            return false;
        }
        if (i6 == -1) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 == this.x) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 == R0()) {
            return true;
        }
        return false;
    }

    public final void V0(int i6, k0 k0Var) {
        int i9;
        int i10;
        if (i6 > 0) {
            i10 = M0();
            i9 = 1;
        } else {
            i10 = L0();
            i9 = -1;
        }
        A a3 = this.f7806v;
        a3.f1521a = true;
        c1(i10, k0Var);
        b1(i9);
        a3.f1523c = i10 + a3.f1524d;
        a3.f1522b = Math.abs(i6);
    }

    public final void W0(e0 e0Var, A a3) {
        int i6;
        int i9;
        if (a3.f1521a && !a3.f1529i) {
            if (a3.f1522b != 0) {
                int i10 = 1;
                if (a3.f1525e == -1) {
                    int i11 = a3.f1526f;
                    int j = this.f7801q[0].j(i11);
                    while (i10 < this.f7800p) {
                        int j5 = this.f7801q[i10].j(i11);
                        if (j5 > j) {
                            j = j5;
                        }
                        i10++;
                    }
                    int i12 = i11 - j;
                    if (i12 < 0) {
                        i9 = a3.f1527g;
                    } else {
                        i9 = a3.f1527g - Math.min(i12, a3.f1522b);
                    }
                    X0(e0Var, i9);
                    return;
                }
                int i13 = a3.f1527g;
                int h5 = this.f7801q[0].h(i13);
                while (i10 < this.f7800p) {
                    int h9 = this.f7801q[i10].h(i13);
                    if (h9 < h5) {
                        h5 = h9;
                    }
                    i10++;
                }
                int i14 = h5 - a3.f1527g;
                if (i14 < 0) {
                    i6 = a3.f1526f;
                } else {
                    i6 = Math.min(i14, a3.f1522b) + a3.f1526f;
                }
                Y0(e0Var, i6);
            } else if (a3.f1525e == -1) {
                X0(e0Var, a3.f1527g);
            } else {
                Y0(e0Var, a3.f1526f);
            }
        }
    }

    public final void X(int i6, int i9) {
        P0(i6, i9, 1);
    }

    public final void X0(e0 e0Var, int i6) {
        int v9 = v() - 1;
        while (v9 >= 0) {
            View u9 = u(v9);
            if (this.f7802r.g(u9) >= i6 && this.f7802r.q(u9) >= i6) {
                t0 t0Var = (t0) u9.getLayoutParams();
                t0Var.getClass();
                if (((ArrayList) t0Var.f1790e.f1845f).size() != 1) {
                    w0 w0Var = t0Var.f1790e;
                    ArrayList arrayList = (ArrayList) w0Var.f1845f;
                    int size = arrayList.size();
                    View view = (View) arrayList.remove(size - 1);
                    t0 t0Var2 = (t0) view.getLayoutParams();
                    t0Var2.f1790e = null;
                    if (t0Var2.f1611a.i() || t0Var2.f1611a.l()) {
                        w0Var.f1843d -= ((StaggeredGridLayoutManager) w0Var.f1846g).f7802r.e(view);
                    }
                    if (size == 1) {
                        w0Var.f1841b = Integer.MIN_VALUE;
                    }
                    w0Var.f1842c = Integer.MIN_VALUE;
                    j0(u9, e0Var);
                    v9--;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void Y() {
        this.f7790B.h();
        m0();
    }

    public final void Y0(e0 e0Var, int i6) {
        while (v() > 0) {
            View u9 = u(0);
            if (this.f7802r.d(u9) <= i6 && this.f7802r.p(u9) <= i6) {
                t0 t0Var = (t0) u9.getLayoutParams();
                t0Var.getClass();
                if (((ArrayList) t0Var.f1790e.f1845f).size() != 1) {
                    w0 w0Var = t0Var.f1790e;
                    ArrayList arrayList = (ArrayList) w0Var.f1845f;
                    View view = (View) arrayList.remove(0);
                    t0 t0Var2 = (t0) view.getLayoutParams();
                    t0Var2.f1790e = null;
                    if (arrayList.size() == 0) {
                        w0Var.f1842c = Integer.MIN_VALUE;
                    }
                    if (t0Var2.f1611a.i() || t0Var2.f1611a.l()) {
                        w0Var.f1843d -= ((StaggeredGridLayoutManager) w0Var.f1846g).f7802r.e(view);
                    }
                    w0Var.f1841b = Integer.MIN_VALUE;
                    j0(u9, e0Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void Z(int i6, int i9) {
        P0(i6, i9, 8);
    }

    public final void Z0() {
        if (this.f7804t == 1 || !R0()) {
            this.x = this.f7807w;
        } else {
            this.x = !this.f7807w;
        }
    }

    public final PointF a(int i6) {
        int B02 = B0(i6);
        PointF pointF = new PointF();
        if (B02 == 0) {
            return null;
        }
        if (this.f7804t == 0) {
            pointF.x = (float) B02;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = (float) B02;
        }
        return pointF;
    }

    public final void a0(int i6, int i9) {
        P0(i6, i9, 2);
    }

    public final int a1(int i6, e0 e0Var, k0 k0Var) {
        if (v() == 0 || i6 == 0) {
            return 0;
        }
        V0(i6, k0Var);
        A a3 = this.f7806v;
        int G02 = G0(e0Var, a3, k0Var);
        if (a3.f1522b >= G02) {
            if (i6 < 0) {
                i6 = -G02;
            } else {
                i6 = G02;
            }
        }
        this.f7802r.r(-i6);
        this.f7792D = this.x;
        a3.f1522b = 0;
        W0(e0Var, a3);
        return i6;
    }

    public final void b0(int i6, int i9) {
        P0(i6, i9, 4);
    }

    public final void b1(int i6) {
        boolean z9;
        A a3 = this.f7806v;
        a3.f1525e = i6;
        boolean z10 = this.x;
        int i9 = 1;
        if (i6 == -1) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z10 != z9) {
            i9 = -1;
        }
        a3.f1524d = i9;
    }

    public final void c(String str) {
        if (this.f7794F == null) {
            super.c(str);
        }
    }

    public final void c0(e0 e0Var, k0 k0Var) {
        T0(e0Var, k0Var, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c1(int r5, H0.k0 r6) {
        /*
            r4 = this;
            H0.A r0 = r4.f7806v
            r1 = 0
            r0.f1522b = r1
            r0.f1523c = r5
            H0.F r2 = r4.f1601e
            r3 = 1
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.f1557e
            if (r2 == 0) goto L_0x0012
            r2 = 1
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            if (r2 == 0) goto L_0x0034
            int r6 = r6.f1688a
            r2 = -1
            if (r6 == r2) goto L_0x0034
            boolean r2 = r4.x
            if (r6 >= r5) goto L_0x0020
            r5 = 1
            goto L_0x0021
        L_0x0020:
            r5 = 0
        L_0x0021:
            if (r2 != r5) goto L_0x002b
            H0.J r5 = r4.f7802r
            int r5 = r5.n()
        L_0x0029:
            r6 = 0
            goto L_0x0036
        L_0x002b:
            H0.J r5 = r4.f7802r
            int r5 = r5.n()
            r6 = r5
            r5 = 0
            goto L_0x0036
        L_0x0034:
            r5 = 0
            goto L_0x0029
        L_0x0036:
            androidx.recyclerview.widget.RecyclerView r2 = r4.f1598b
            if (r2 == 0) goto L_0x0051
            boolean r2 = r2.f7763h
            if (r2 == 0) goto L_0x0051
            H0.J r2 = r4.f7802r
            int r2 = r2.m()
            int r2 = r2 - r6
            r0.f1526f = r2
            H0.J r6 = r4.f7802r
            int r6 = r6.i()
            int r6 = r6 + r5
            r0.f1527g = r6
            goto L_0x005d
        L_0x0051:
            H0.J r2 = r4.f7802r
            int r2 = r2.h()
            int r2 = r2 + r5
            r0.f1527g = r2
            int r5 = -r6
            r0.f1526f = r5
        L_0x005d:
            r0.f1528h = r1
            r0.f1521a = r3
            H0.J r5 = r4.f7802r
            int r5 = r5.k()
            if (r5 != 0) goto L_0x0072
            H0.J r5 = r4.f7802r
            int r5 = r5.h()
            if (r5 != 0) goto L_0x0072
            r1 = 1
        L_0x0072:
            r0.f1529i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.c1(int, H0.k0):void");
    }

    public final boolean d() {
        if (this.f7804t == 0) {
            return true;
        }
        return false;
    }

    public final void d0(k0 k0Var) {
        this.f7809z = -1;
        this.f7789A = Integer.MIN_VALUE;
        this.f7794F = null;
        this.f7796H.a();
    }

    public final void d1(w0 w0Var, int i6, int i9) {
        int i10 = w0Var.f1843d;
        int i11 = w0Var.f1844e;
        if (i6 == -1) {
            int i12 = w0Var.f1841b;
            if (i12 == Integer.MIN_VALUE) {
                View view = (View) ((ArrayList) w0Var.f1845f).get(0);
                w0Var.f1841b = ((StaggeredGridLayoutManager) w0Var.f1846g).f7802r.g(view);
                ((t0) view.getLayoutParams()).getClass();
                i12 = w0Var.f1841b;
            }
            if (i12 + i10 <= i9) {
                this.f7808y.set(i11, false);
                return;
            }
            return;
        }
        int i13 = w0Var.f1842c;
        if (i13 == Integer.MIN_VALUE) {
            w0Var.a();
            i13 = w0Var.f1842c;
        }
        if (i13 - i10 >= i9) {
            this.f7808y.set(i11, false);
        }
    }

    public final boolean e() {
        if (this.f7804t == 1) {
            return true;
        }
        return false;
    }

    public final void e0(Parcelable parcelable) {
        if (parcelable instanceof v0) {
            v0 v0Var = (v0) parcelable;
            this.f7794F = v0Var;
            if (this.f7809z != -1) {
                v0Var.f1829d = null;
                v0Var.f1828c = 0;
                v0Var.f1826a = -1;
                v0Var.f1827b = -1;
                v0Var.f1829d = null;
                v0Var.f1828c = 0;
                v0Var.f1830e = 0;
                v0Var.f1831f = null;
                v0Var.f1832g = null;
            }
            m0();
        }
    }

    public final boolean f(Z z9) {
        return z9 instanceof t0;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, java.lang.Object, H0.v0] */
    /* JADX WARNING: type inference failed for: r1v28, types: [android.os.Parcelable, java.lang.Object, H0.v0] */
    public final Parcelable f0() {
        int i6;
        View view;
        int i9;
        int m4;
        int[] iArr;
        v0 v0Var = this.f7794F;
        if (v0Var != null) {
            ? obj = new Object();
            obj.f1828c = v0Var.f1828c;
            obj.f1826a = v0Var.f1826a;
            obj.f1827b = v0Var.f1827b;
            obj.f1829d = v0Var.f1829d;
            obj.f1830e = v0Var.f1830e;
            obj.f1831f = v0Var.f1831f;
            obj.f1833h = v0Var.f1833h;
            obj.f1834i = v0Var.f1834i;
            obj.j = v0Var.j;
            obj.f1832g = v0Var.f1832g;
            return obj;
        }
        ? obj2 = new Object();
        obj2.f1833h = this.f7807w;
        obj2.f1834i = this.f7792D;
        obj2.j = this.f7793E;
        c cVar = this.f7790B;
        if (cVar == null || (iArr = (int[]) cVar.f18995b) == null) {
            obj2.f1830e = 0;
        } else {
            obj2.f1831f = iArr;
            obj2.f1830e = iArr.length;
            obj2.f1832g = (ArrayList) cVar.f18996c;
        }
        int i10 = -1;
        if (v() > 0) {
            if (this.f7792D) {
                i6 = M0();
            } else {
                i6 = L0();
            }
            obj2.f1826a = i6;
            if (this.x) {
                view = H0(true);
            } else {
                view = I0(true);
            }
            if (view != null) {
                i10 = Y.G(view);
            }
            obj2.f1827b = i10;
            int i11 = this.f7800p;
            obj2.f1828c = i11;
            obj2.f1829d = new int[i11];
            for (int i12 = 0; i12 < this.f7800p; i12++) {
                if (this.f7792D) {
                    i9 = this.f7801q[i12].h(Integer.MIN_VALUE);
                    if (i9 != Integer.MIN_VALUE) {
                        m4 = this.f7802r.i();
                    } else {
                        obj2.f1829d[i12] = i9;
                    }
                } else {
                    i9 = this.f7801q[i12].j(Integer.MIN_VALUE);
                    if (i9 != Integer.MIN_VALUE) {
                        m4 = this.f7802r.m();
                    } else {
                        obj2.f1829d[i12] = i9;
                    }
                }
                i9 -= m4;
                obj2.f1829d[i12] = i9;
            }
        } else {
            obj2.f1826a = -1;
            obj2.f1827b = -1;
            obj2.f1828c = 0;
        }
        return obj2;
    }

    public final void g0(int i6) {
        if (i6 == 0) {
            C0();
        }
    }

    public final void h(int i6, int i9, k0 k0Var, C0024w wVar) {
        A a3;
        int h5;
        int i10;
        if (this.f7804t != 0) {
            i6 = i9;
        }
        if (v() != 0 && i6 != 0) {
            V0(i6, k0Var);
            int[] iArr = this.f7798J;
            if (iArr == null || iArr.length < this.f7800p) {
                this.f7798J = new int[this.f7800p];
            }
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = this.f7800p;
                a3 = this.f7806v;
                if (i12 >= i14) {
                    break;
                }
                if (a3.f1524d == -1) {
                    h5 = a3.f1526f;
                    i10 = this.f7801q[i12].j(h5);
                } else {
                    h5 = this.f7801q[i12].h(a3.f1527g);
                    i10 = a3.f1527g;
                }
                int i15 = h5 - i10;
                if (i15 >= 0) {
                    this.f7798J[i13] = i15;
                    i13++;
                }
                i12++;
            }
            Arrays.sort(this.f7798J, 0, i13);
            while (i11 < i13) {
                int i16 = a3.f1523c;
                if (i16 >= 0 && i16 < k0Var.b()) {
                    wVar.b(a3.f1523c, this.f7798J[i11]);
                    a3.f1523c += a3.f1524d;
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    public final int j(k0 k0Var) {
        return D0(k0Var);
    }

    public final int k(k0 k0Var) {
        return E0(k0Var);
    }

    public final int l(k0 k0Var) {
        return F0(k0Var);
    }

    public final int m(k0 k0Var) {
        return D0(k0Var);
    }

    public final int n(k0 k0Var) {
        return E0(k0Var);
    }

    public final int n0(int i6, e0 e0Var, k0 k0Var) {
        return a1(i6, e0Var, k0Var);
    }

    public final int o(k0 k0Var) {
        return F0(k0Var);
    }

    public final void o0(int i6) {
        v0 v0Var = this.f7794F;
        if (!(v0Var == null || v0Var.f1826a == i6)) {
            v0Var.f1829d = null;
            v0Var.f1828c = 0;
            v0Var.f1826a = -1;
            v0Var.f1827b = -1;
        }
        this.f7809z = i6;
        this.f7789A = Integer.MIN_VALUE;
        m0();
    }

    public final int p0(int i6, e0 e0Var, k0 k0Var) {
        return a1(i6, e0Var, k0Var);
    }

    public final Z r() {
        if (this.f7804t == 0) {
            return new Z(-2, -1);
        }
        return new Z(-1, -2);
    }

    public final Z s(Context context, AttributeSet attributeSet) {
        return new Z(context, attributeSet);
    }

    public final void s0(Rect rect, int i6, int i9) {
        int i10;
        int i11;
        int E9 = E() + D();
        int C2 = C() + F();
        if (this.f7804t == 1) {
            i11 = Y.g(i9, rect.height() + C2, ViewCompat.t(this.f1598b));
            i10 = Y.g(i6, (this.f7805u * this.f7800p) + E9, ViewCompat.u(this.f1598b));
        } else {
            i10 = Y.g(i6, rect.width() + E9, ViewCompat.u(this.f1598b));
            i11 = Y.g(i9, (this.f7805u * this.f7800p) + C2, ViewCompat.t(this.f1598b));
        }
        this.f1598b.setMeasuredDimension(i10, i11);
    }

    public final Z t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new Z((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new Z(layoutParams);
    }

    public final void y0(RecyclerView recyclerView, int i6) {
        F f9 = new F(recyclerView.getContext());
        f9.f1553a = i6;
        z0(f9);
    }
}
