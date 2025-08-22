package androidx.recyclerview.widget;

import H0.B;
import H0.C;
import H0.C0024w;
import H0.C0027z;
import H0.D;
import H0.Y;
import H0.Z;
import H0.e0;
import H0.k0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import io.sentry.internal.debugmeta.c;
import java.util.Arrays;
import kotlin.jvm.internal.j;

public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E  reason: collision with root package name */
    public boolean f7688E = false;

    /* renamed from: F  reason: collision with root package name */
    public int f7689F = -1;

    /* renamed from: G  reason: collision with root package name */
    public int[] f7690G;

    /* renamed from: H  reason: collision with root package name */
    public View[] f7691H;

    /* renamed from: I  reason: collision with root package name */
    public final SparseIntArray f7692I = new SparseIntArray();

    /* renamed from: J  reason: collision with root package name */
    public final SparseIntArray f7693J = new SparseIntArray();

    /* renamed from: K  reason: collision with root package name */
    public final c f7694K = new c(12);

    /* renamed from: L  reason: collision with root package name */
    public final Rect f7695L = new Rect();

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i9) {
        super(context, attributeSet, i6, i9);
        n1(Y.H(context, attributeSet, i6, i9).f1594b);
    }

    public final boolean A0() {
        if (this.f7709z != null || this.f7688E) {
            return false;
        }
        return true;
    }

    public final void C0(k0 k0Var, D d9, C0024w wVar) {
        int i6 = this.f7689F;
        for (int i9 = 0; i9 < this.f7689F && (r3 = d9.f1542d) >= 0 && r3 < k0Var.b() && i6 > 0; i9++) {
            wVar.b(d9.f1542d, Math.max(0, d9.f1545g));
            this.f7694K.getClass();
            i6--;
            d9.f1542d += d9.f1543e;
        }
    }

    public final int I(e0 e0Var, k0 k0Var) {
        if (this.f7700p == 0) {
            return this.f7689F;
        }
        if (k0Var.b() < 1) {
            return 0;
        }
        return j1(k0Var.b() - 1, e0Var, k0Var) + 1;
    }

    public final View P0(e0 e0Var, k0 k0Var, boolean z9, boolean z10) {
        int i6;
        int i9;
        int v9 = v();
        int i10 = 1;
        if (z10) {
            i9 = v() - 1;
            i6 = -1;
            i10 = -1;
        } else {
            i6 = v9;
            i9 = 0;
        }
        int b9 = k0Var.b();
        H0();
        int m4 = this.f7702r.m();
        int i11 = this.f7702r.i();
        View view = null;
        View view2 = null;
        while (i9 != i6) {
            View u9 = u(i9);
            int G9 = Y.G(u9);
            if (G9 >= 0 && G9 < b9 && k1(G9, e0Var, k0Var) == 0) {
                if (((Z) u9.getLayoutParams()).f1611a.i()) {
                    if (view2 == null) {
                        view2 = u9;
                    }
                } else if (this.f7702r.g(u9) < i11 && this.f7702r.d(u9) >= m4) {
                    return u9;
                } else {
                    if (view == null) {
                        view = u9;
                    }
                }
            }
            i9 += i10;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00e1, code lost:
        if (r13 == r5) goto L_0x00c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0103, code lost:
        if (r13 == r5) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0022, code lost:
        if (((java.util.ArrayList) r0.f1597a.f463b).contains(r3) != false) goto L_0x000d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x011c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View S(android.view.View r23, int r24, H0.e0 r25, H0.k0 r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r25
            r2 = r26
            androidx.recyclerview.widget.RecyclerView r3 = r0.f1598b
            r4 = 0
            if (r3 != 0) goto L_0x000f
            r5 = r23
        L_0x000d:
            r3 = r4
            goto L_0x0025
        L_0x000f:
            r5 = r23
            android.view.View r3 = r3.D(r5)
            if (r3 != 0) goto L_0x0018
        L_0x0017:
            goto L_0x000d
        L_0x0018:
            C.c r6 = r0.f1597a
            java.lang.Object r6 = r6.f463b
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            boolean r6 = r6.contains(r3)
            if (r6 == 0) goto L_0x0025
            goto L_0x0017
        L_0x0025:
            if (r3 != 0) goto L_0x0028
            return r4
        L_0x0028:
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            H0.z r6 = (H0.C0027z) r6
            int r7 = r6.f1863e
            int r6 = r6.f1864f
            int r6 = r6 + r7
            android.view.View r5 = super.S(r23, r24, r25, r26)
            if (r5 != 0) goto L_0x003a
            return r4
        L_0x003a:
            r5 = r24
            int r5 = r0.G0(r5)
            r9 = 1
            if (r5 != r9) goto L_0x0045
            r5 = 1
            goto L_0x0046
        L_0x0045:
            r5 = 0
        L_0x0046:
            boolean r10 = r0.f7705u
            r11 = -1
            if (r5 == r10) goto L_0x0053
            int r5 = r22.v()
            int r5 = r5 - r9
            r10 = -1
            r12 = -1
            goto L_0x005a
        L_0x0053:
            int r5 = r22.v()
            r10 = r5
            r5 = 0
            r12 = 1
        L_0x005a:
            int r13 = r0.f7700p
            if (r13 != r9) goto L_0x0066
            boolean r13 = r22.U0()
            if (r13 == 0) goto L_0x0066
            r13 = 1
            goto L_0x0067
        L_0x0066:
            r13 = 0
        L_0x0067:
            int r14 = r0.j1(r5, r1, r2)
            r11 = r5
            r16 = r12
            r8 = -1
            r9 = 0
            r12 = 0
            r15 = -1
            r5 = r4
        L_0x0073:
            if (r11 == r10) goto L_0x0081
            r17 = r10
            int r10 = r0.j1(r11, r1, r2)
            android.view.View r1 = r0.u(r11)
            if (r1 != r3) goto L_0x0085
        L_0x0081:
            r21 = r5
            goto L_0x013d
        L_0x0085:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L_0x0098
            if (r10 == r14) goto L_0x0098
            if (r4 == 0) goto L_0x0090
            goto L_0x0081
        L_0x0090:
            r18 = r3
            r21 = r5
        L_0x0094:
            r19 = r9
            goto L_0x012d
        L_0x0098:
            android.view.ViewGroup$LayoutParams r10 = r1.getLayoutParams()
            H0.z r10 = (H0.C0027z) r10
            int r2 = r10.f1863e
            r18 = r3
            int r3 = r10.f1864f
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00b0
            if (r2 != r7) goto L_0x00b0
            if (r3 != r6) goto L_0x00b0
            return r1
        L_0x00b0:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00b8
            if (r4 == 0) goto L_0x00c0
        L_0x00b8:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto L_0x00c5
            if (r5 != 0) goto L_0x00c5
        L_0x00c0:
            r21 = r5
        L_0x00c2:
            r19 = r9
            goto L_0x0105
        L_0x00c5:
            int r19 = java.lang.Math.max(r2, r7)
            int r20 = java.lang.Math.min(r3, r6)
            r21 = r5
            int r5 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00e4
            if (r5 <= r9) goto L_0x00da
        L_0x00d9:
            goto L_0x00c2
        L_0x00da:
            if (r5 != r9) goto L_0x0094
            if (r2 <= r15) goto L_0x00e0
            r5 = 1
            goto L_0x00e1
        L_0x00e0:
            r5 = 0
        L_0x00e1:
            if (r13 != r5) goto L_0x0094
            goto L_0x00d9
        L_0x00e4:
            if (r4 != 0) goto L_0x0094
            r19 = r9
            io.sentry.internal.debugmeta.c r9 = r0.f1599c
            boolean r9 = r9.x(r1)
            if (r9 == 0) goto L_0x00f9
            io.sentry.internal.debugmeta.c r9 = r0.f1600d
            boolean r9 = r9.x(r1)
            if (r9 == 0) goto L_0x00f9
            goto L_0x012d
        L_0x00f9:
            if (r5 <= r12) goto L_0x00fc
            goto L_0x0105
        L_0x00fc:
            if (r5 != r12) goto L_0x012d
            if (r2 <= r8) goto L_0x0102
            r5 = 1
            goto L_0x0103
        L_0x0102:
            r5 = 0
        L_0x0103:
            if (r13 != r5) goto L_0x012d
        L_0x0105:
            boolean r5 = r1.hasFocusable()
            if (r5 == 0) goto L_0x011c
            int r4 = r10.f1863e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r9 = r3 - r2
            r15 = r4
            r5 = r21
            r4 = r1
            goto L_0x0131
        L_0x011c:
            int r5 = r10.f1863e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r12 = r3 - r2
            r8 = r5
            r9 = r19
            r5 = r1
            goto L_0x0131
        L_0x012d:
            r9 = r19
            r5 = r21
        L_0x0131:
            int r11 = r11 + r16
            r1 = r25
            r2 = r26
            r10 = r17
            r3 = r18
            goto L_0x0073
        L_0x013d:
            if (r4 == 0) goto L_0x0140
            goto L_0x0142
        L_0x0140:
            r4 = r21
        L_0x0142:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.S(android.view.View, int, H0.e0, H0.k0):android.view.View");
    }

    public final void U(e0 e0Var, k0 k0Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.U(e0Var, k0Var, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.b0(GridView.class.getName());
    }

    public final void V(e0 e0Var, k0 k0Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0027z)) {
            W(view, accessibilityNodeInfoCompat);
            return;
        }
        C0027z zVar = (C0027z) layoutParams;
        int j12 = j1(zVar.f1611a.b(), e0Var, k0Var);
        if (this.f7700p == 0) {
            accessibilityNodeInfoCompat.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(zVar.f1863e, zVar.f1864f, j12, 1, false, false));
            return;
        }
        accessibilityNodeInfoCompat.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(j12, 1, zVar.f1863e, zVar.f1864f, false, false));
    }

    public final void V0(e0 e0Var, k0 k0Var, D d9, C c9) {
        boolean z9;
        int i6;
        boolean z10;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z11;
        View b9;
        e0 e0Var2 = e0Var;
        k0 k0Var2 = k0Var;
        D d10 = d9;
        C c10 = c9;
        int l5 = this.f7702r.l();
        if (l5 != 1073741824) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (v() > 0) {
            i6 = this.f7690G[this.f7689F];
        } else {
            i6 = 0;
        }
        if (z9) {
            o1();
        }
        if (d10.f1543e == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i18 = this.f7689F;
        if (!z10) {
            i18 = k1(d10.f1542d, e0Var2, k0Var2) + l1(d10.f1542d, e0Var2, k0Var2);
        }
        int i19 = 0;
        while (i19 < this.f7689F && (r14 = d10.f1542d) >= 0 && r14 < k0Var.b() && i18 > 0) {
            int i20 = d10.f1542d;
            int l12 = l1(i20, e0Var2, k0Var2);
            if (l12 <= this.f7689F) {
                i18 -= l12;
                if (i18 < 0 || (b9 = d10.b(e0Var2)) == null) {
                    break;
                }
                this.f7691H[i19] = b9;
                i19++;
            } else {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i20);
                sb.append(" requires ");
                sb.append(l12);
                sb.append(" spans but GridLayoutManager has only ");
                throw new IllegalArgumentException(A1.c.l(sb, this.f7689F, " spans."));
            }
        }
        if (i19 == 0) {
            c10.f1536b = true;
            return;
        }
        if (z10) {
            i10 = i19;
            i11 = 0;
            i9 = 1;
        } else {
            i11 = i19 - 1;
            i10 = -1;
            i9 = -1;
        }
        int i21 = 0;
        while (i11 != i10) {
            View view = this.f7691H[i11];
            C0027z zVar = (C0027z) view.getLayoutParams();
            int l13 = l1(Y.G(view), e0Var2, k0Var2);
            zVar.f1864f = l13;
            zVar.f1863e = i21;
            i21 += l13;
            i11 += i9;
        }
        float f9 = 0.0f;
        int i22 = 0;
        for (int i23 = 0; i23 < i19; i23++) {
            View view2 = this.f7691H[i23];
            if (d10.f1548k != null) {
                z11 = false;
                if (z10) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z10) {
                z11 = false;
                b(view2, -1, false);
            } else {
                z11 = false;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f1598b;
            Rect rect = this.f7695L;
            if (recyclerView == null) {
                rect.set(z11 ? 1 : 0, z11, z11, z11);
            } else {
                rect.set(recyclerView.M(view2));
            }
            m1(view2, l5, z11);
            int e9 = this.f7702r.e(view2);
            if (e9 > i22) {
                i22 = e9;
            }
            float f10 = (((float) this.f7702r.f(view2)) * 1.0f) / ((float) ((C0027z) view2.getLayoutParams()).f1864f);
            if (f10 > f9) {
                f9 = f10;
            }
        }
        if (z9) {
            g1(Math.max(Math.round(f9 * ((float) this.f7689F)), i6));
            i22 = 0;
            for (int i24 = 0; i24 < i19; i24++) {
                View view3 = this.f7691H[i24];
                m1(view3, 1073741824, true);
                int e10 = this.f7702r.e(view3);
                if (e10 > i22) {
                    i22 = e10;
                }
            }
        }
        for (int i25 = 0; i25 < i19; i25++) {
            View view4 = this.f7691H[i25];
            if (this.f7702r.e(view4) != i22) {
                C0027z zVar2 = (C0027z) view4.getLayoutParams();
                Rect rect2 = zVar2.f1612b;
                int i26 = rect2.top + rect2.bottom + zVar2.topMargin + zVar2.bottomMargin;
                int i27 = rect2.left + rect2.right + zVar2.leftMargin + zVar2.rightMargin;
                int i110 = i1(zVar2.f1863e, zVar2.f1864f);
                if (this.f7700p == 1) {
                    i17 = Y.w(i110, 1073741824, i27, zVar2.width, false);
                    i16 = View.MeasureSpec.makeMeasureSpec(i22 - i26, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i22 - i27, 1073741824);
                    i16 = Y.w(i110, 1073741824, i26, zVar2.height, false);
                    i17 = makeMeasureSpec;
                }
                if (x0(view4, i17, i16, (Z) view4.getLayoutParams())) {
                    view4.measure(i17, i16);
                }
            }
        }
        c10.f1535a = i22;
        if (this.f7700p != 1) {
            if (d10.f1544f == -1) {
                int i28 = d10.f1540b;
                i15 = i28 - i22;
                i14 = i28;
            } else {
                int i29 = d10.f1540b;
                i14 = i29 + i22;
                i15 = i29;
            }
            i13 = 0;
            i12 = 0;
        } else if (d10.f1544f == -1) {
            i12 = d10.f1540b;
            i13 = i12 - i22;
            i15 = 0;
            i14 = 0;
        } else {
            int i30 = d10.f1540b;
            i13 = i30;
            i14 = 0;
            i12 = i30 + i22;
            i15 = 0;
        }
        for (int i31 = 0; i31 < i19; i31++) {
            View view5 = this.f7691H[i31];
            C0027z zVar3 = (C0027z) view5.getLayoutParams();
            if (this.f7700p != 1) {
                i13 = F() + this.f7690G[zVar3.f1863e];
                i12 = this.f7702r.f(view5) + i13;
            } else if (U0()) {
                int D9 = D() + this.f7690G[this.f7689F - zVar3.f1863e];
                i14 = D9;
                i15 = D9 - this.f7702r.f(view5);
            } else {
                i15 = D() + this.f7690G[zVar3.f1863e];
                i14 = this.f7702r.f(view5) + i15;
            }
            Y.M(view5, i15, i13, i14, i12);
            if (zVar3.f1611a.i() || zVar3.f1611a.l()) {
                c10.f1537c = true;
            }
            c10.f1538d = view5.hasFocusable() | c10.f1538d;
        }
        Arrays.fill(this.f7691H, (Object) null);
    }

    public final void W0(e0 e0Var, k0 k0Var, B b9, int i6) {
        boolean z9;
        o1();
        if (k0Var.b() > 0 && !k0Var.f1694g) {
            if (i6 == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            int k12 = k1(b9.f1531b, e0Var, k0Var);
            if (z9) {
                while (k12 > 0) {
                    int i9 = b9.f1531b;
                    if (i9 <= 0) {
                        break;
                    }
                    int i10 = i9 - 1;
                    b9.f1531b = i10;
                    k12 = k1(i10, e0Var, k0Var);
                }
            } else {
                int b10 = k0Var.b() - 1;
                int i11 = b9.f1531b;
                while (i11 < b10) {
                    int i12 = i11 + 1;
                    int k13 = k1(i12, e0Var, k0Var);
                    if (k13 <= k12) {
                        break;
                    }
                    i11 = i12;
                    k12 = k13;
                }
                b9.f1531b = i11;
            }
        }
        h1();
    }

    public final void X(int i6, int i9) {
        c cVar = this.f7694K;
        cVar.w();
        ((SparseIntArray) cVar.f18996c).clear();
    }

    public final void Y() {
        c cVar = this.f7694K;
        cVar.w();
        ((SparseIntArray) cVar.f18996c).clear();
    }

    public final void Z(int i6, int i9) {
        c cVar = this.f7694K;
        cVar.w();
        ((SparseIntArray) cVar.f18996c).clear();
    }

    public final void a0(int i6, int i9) {
        c cVar = this.f7694K;
        cVar.w();
        ((SparseIntArray) cVar.f18996c).clear();
    }

    public final void b0(int i6, int i9) {
        c cVar = this.f7694K;
        cVar.w();
        ((SparseIntArray) cVar.f18996c).clear();
    }

    public final void c0(e0 e0Var, k0 k0Var) {
        boolean z9 = k0Var.f1694g;
        SparseIntArray sparseIntArray = this.f7693J;
        SparseIntArray sparseIntArray2 = this.f7692I;
        if (z9) {
            int v9 = v();
            for (int i6 = 0; i6 < v9; i6++) {
                C0027z zVar = (C0027z) u(i6).getLayoutParams();
                int b9 = zVar.f1611a.b();
                sparseIntArray2.put(b9, zVar.f1864f);
                sparseIntArray.put(b9, zVar.f1863e);
            }
        }
        super.c0(e0Var, k0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    public final void c1(boolean z9) {
        if (!z9) {
            super.c1(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final void d0(k0 k0Var) {
        super.d0(k0Var);
        this.f7688E = false;
    }

    public final boolean f(Z z9) {
        return z9 instanceof C0027z;
    }

    public final void g1(int i6) {
        int i9;
        int[] iArr = this.f7690G;
        int i10 = this.f7689F;
        if (!(iArr != null && iArr.length == i10 + 1 && iArr[iArr.length - 1] == i6)) {
            iArr = new int[(i10 + 1)];
        }
        int i11 = 0;
        iArr[0] = 0;
        int i12 = i6 / i10;
        int i13 = i6 % i10;
        int i14 = 0;
        for (int i15 = 1; i15 <= i10; i15++) {
            i11 += i13;
            if (i11 <= 0 || i10 - i11 >= i13) {
                i9 = i12;
            } else {
                i9 = i12 + 1;
                i11 -= i10;
            }
            i14 += i9;
            iArr[i15] = i14;
        }
        this.f7690G = iArr;
    }

    public final void h1() {
        View[] viewArr = this.f7691H;
        if (viewArr == null || viewArr.length != this.f7689F) {
            this.f7691H = new View[this.f7689F];
        }
    }

    public final int i1(int i6, int i9) {
        if (this.f7700p != 1 || !U0()) {
            int[] iArr = this.f7690G;
            return iArr[i9 + i6] - iArr[i6];
        }
        int[] iArr2 = this.f7690G;
        int i10 = this.f7689F;
        return iArr2[i10 - i6] - iArr2[(i10 - i6) - i9];
    }

    public final int j1(int i6, e0 e0Var, k0 k0Var) {
        boolean z9 = k0Var.f1694g;
        c cVar = this.f7694K;
        if (!z9) {
            int i9 = this.f7689F;
            cVar.getClass();
            return c.q(i6, i9);
        }
        int b9 = e0Var.b(i6);
        if (b9 == -1) {
            return 0;
        }
        int i10 = this.f7689F;
        cVar.getClass();
        return c.q(b9, i10);
    }

    public final int k(k0 k0Var) {
        return E0(k0Var);
    }

    public final int k1(int i6, e0 e0Var, k0 k0Var) {
        boolean z9 = k0Var.f1694g;
        c cVar = this.f7694K;
        if (!z9) {
            int i9 = this.f7689F;
            cVar.getClass();
            return i6 % i9;
        }
        int i10 = this.f7693J.get(i6, -1);
        if (i10 != -1) {
            return i10;
        }
        int b9 = e0Var.b(i6);
        if (b9 == -1) {
            return 0;
        }
        int i11 = this.f7689F;
        cVar.getClass();
        return b9 % i11;
    }

    public final int l(k0 k0Var) {
        return F0(k0Var);
    }

    public final int l1(int i6, e0 e0Var, k0 k0Var) {
        boolean z9 = k0Var.f1694g;
        c cVar = this.f7694K;
        if (!z9) {
            cVar.getClass();
            return 1;
        }
        int i9 = this.f7692I.get(i6, -1);
        if (i9 != -1) {
            return i9;
        }
        if (e0Var.b(i6) == -1) {
            return 1;
        }
        cVar.getClass();
        return 1;
    }

    public final void m1(View view, int i6, boolean z9) {
        int i9;
        int i10;
        boolean z10;
        C0027z zVar = (C0027z) view.getLayoutParams();
        Rect rect = zVar.f1612b;
        int i11 = rect.top + rect.bottom + zVar.topMargin + zVar.bottomMargin;
        int i12 = rect.left + rect.right + zVar.leftMargin + zVar.rightMargin;
        int i13 = i1(zVar.f1863e, zVar.f1864f);
        if (this.f7700p == 1) {
            i9 = Y.w(i13, i6, i12, zVar.width, false);
            i10 = Y.w(this.f7702r.n(), this.f1608m, i11, zVar.height, true);
        } else {
            int w7 = Y.w(i13, i6, i11, zVar.height, false);
            int w9 = Y.w(this.f7702r.n(), this.f1607l, i12, zVar.width, true);
            i10 = w7;
            i9 = w9;
        }
        Z z11 = (Z) view.getLayoutParams();
        if (z9) {
            z10 = x0(view, i9, i10, z11);
        } else {
            z10 = v0(view, i9, i10, z11);
        }
        if (z10) {
            view.measure(i9, i10);
        }
    }

    public final int n(k0 k0Var) {
        return E0(k0Var);
    }

    public final int n0(int i6, e0 e0Var, k0 k0Var) {
        o1();
        h1();
        return super.n0(i6, e0Var, k0Var);
    }

    public final void n1(int i6) {
        if (i6 != this.f7689F) {
            this.f7688E = true;
            if (i6 >= 1) {
                this.f7689F = i6;
                this.f7694K.w();
                m0();
                return;
            }
            throw new IllegalArgumentException(j.e(i6, "Span count should be at least 1. Provided "));
        }
    }

    public final int o(k0 k0Var) {
        return F0(k0Var);
    }

    public final void o1() {
        int C2;
        int F4;
        if (this.f7700p == 1) {
            C2 = this.f1609n - E();
            F4 = D();
        } else {
            C2 = this.f1610o - C();
            F4 = F();
        }
        g1(C2 - F4);
    }

    public final int p0(int i6, e0 e0Var, k0 k0Var) {
        o1();
        h1();
        return super.p0(i6, e0Var, k0Var);
    }

    public final Z r() {
        if (this.f7700p == 0) {
            return new C0027z(-2, -1);
        }
        return new C0027z(-1, -2);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [H0.Z, H0.z] */
    public final Z s(Context context, AttributeSet attributeSet) {
        ? z9 = new Z(context, attributeSet);
        z9.f1863e = -1;
        z9.f1864f = 0;
        return z9;
    }

    public final void s0(Rect rect, int i6, int i9) {
        int i10;
        int i11;
        if (this.f7690G == null) {
            super.s0(rect, i6, i9);
        }
        int E9 = E() + D();
        int C2 = C() + F();
        if (this.f7700p == 1) {
            i11 = Y.g(i9, rect.height() + C2, ViewCompat.t(this.f1598b));
            int[] iArr = this.f7690G;
            i10 = Y.g(i6, iArr[iArr.length - 1] + E9, ViewCompat.u(this.f1598b));
        } else {
            i10 = Y.g(i6, rect.width() + E9, ViewCompat.u(this.f1598b));
            int[] iArr2 = this.f7690G;
            i11 = Y.g(i9, iArr2[iArr2.length - 1] + C2, ViewCompat.t(this.f1598b));
        }
        this.f1598b.setMeasuredDimension(i10, i11);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [H0.Z, H0.z] */
    /* JADX WARNING: type inference failed for: r0v2, types: [H0.Z, H0.z] */
    public final Z t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ? z9 = new Z((ViewGroup.MarginLayoutParams) layoutParams);
            z9.f1863e = -1;
            z9.f1864f = 0;
            return z9;
        }
        ? z10 = new Z(layoutParams);
        z10.f1863e = -1;
        z10.f1864f = 0;
        return z10;
    }

    public final int x(e0 e0Var, k0 k0Var) {
        if (this.f7700p == 1) {
            return this.f7689F;
        }
        if (k0Var.b() < 1) {
            return 0;
        }
        return j1(k0Var.b() - 1, e0Var, k0Var) + 1;
    }

    public GridLayoutManager(int i6) {
        super(1);
        n1(i6);
    }

    public GridLayoutManager() {
        super(1);
        n1(3);
    }
}
