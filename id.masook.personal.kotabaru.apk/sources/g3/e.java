package G3;

import A1.c;
import G.b;
import android.support.v4.media.session.i;
import android.view.View;
import android.view.ViewGroup;
import c1.K;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

public final class e extends K {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1418c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f1419d;

    public /* synthetic */ e(b bVar, int i6) {
        this.f1418c = i6;
        this.f1419d = bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0073, code lost:
        if (java.lang.Math.abs(r6.getTop() - r2.C()) < java.lang.Math.abs(r6.getTop() - r2.f13819E)) goto L_0x0014;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00be, code lost:
        if (java.lang.Math.abs(r7 - r2.f13818D) < java.lang.Math.abs(r7 - r2.f13821G)) goto L_0x0014;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0115, code lost:
        if (r0.f14112a.q(r6) == false) goto L_0x0148;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0146, code lost:
        if (java.lang.Math.abs(r7 - r0.f14112a.i()) < java.lang.Math.abs(r7 - r0.f14112a.j())) goto L_0x0148;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        if (r7 > r2.f13819E) goto L_0x00e8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(android.view.View r6, float r7, float r8) {
        /*
            r5 = this;
            int r0 = r5.f1418c
            switch(r0) {
                case 0: goto L_0x00f0;
                default: goto L_0x0005;
            }
        L_0x0005:
            r0 = 6
            r1 = 3
            G.b r2 = r5.f1419d
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r2
            r3 = 0
            int r4 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r4 >= 0) goto L_0x0027
            boolean r7 = r2.f13841b
            if (r7 == 0) goto L_0x0017
        L_0x0014:
            r0 = 3
            goto L_0x00e8
        L_0x0017:
            int r7 = r6.getTop()
            java.lang.System.currentTimeMillis()
            r2.getClass()
            int r8 = r2.f13819E
            if (r7 <= r8) goto L_0x0014
            goto L_0x00e8
        L_0x0027:
            boolean r4 = r2.f13823I
            if (r4 == 0) goto L_0x0076
            boolean r4 = r2.J(r6, r8)
            if (r4 == 0) goto L_0x0076
            float r7 = java.lang.Math.abs(r7)
            float r3 = java.lang.Math.abs(r8)
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 >= 0) goto L_0x0044
            int r7 = r2.f13843d
            float r7 = (float) r7
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x0053
        L_0x0044:
            int r7 = r6.getTop()
            int r8 = r2.f13833T
            int r3 = r2.C()
            int r3 = r3 + r8
            int r3 = r3 / 2
            if (r7 <= r3) goto L_0x0056
        L_0x0053:
            r0 = 5
            goto L_0x00e8
        L_0x0056:
            boolean r7 = r2.f13841b
            if (r7 == 0) goto L_0x005b
            goto L_0x0014
        L_0x005b:
            int r7 = r6.getTop()
            int r8 = r2.C()
            int r7 = r7 - r8
            int r7 = java.lang.Math.abs(r7)
            int r8 = r6.getTop()
            int r3 = r2.f13819E
            int r8 = r8 - r3
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= r8) goto L_0x00e8
            goto L_0x0014
        L_0x0076:
            r4 = 4
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x00a7
            float r7 = java.lang.Math.abs(r7)
            float r8 = java.lang.Math.abs(r8)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L_0x0088
            goto L_0x00a7
        L_0x0088:
            boolean r7 = r2.f13841b
            if (r7 == 0) goto L_0x008e
        L_0x008c:
            r0 = 4
            goto L_0x00e8
        L_0x008e:
            int r7 = r6.getTop()
            int r8 = r2.f13819E
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r1 = r2.f13821G
            int r7 = r7 - r1
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x008c
            r2.getClass()
            goto L_0x00e8
        L_0x00a7:
            int r7 = r6.getTop()
            boolean r8 = r2.f13841b
            if (r8 == 0) goto L_0x00c2
            int r8 = r2.f13818D
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r0 = r2.f13821G
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x008c
            goto L_0x0014
        L_0x00c2:
            int r8 = r2.f13819E
            if (r7 >= r8) goto L_0x00d6
            int r8 = r2.f13821G
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= r8) goto L_0x00d2
            goto L_0x0014
        L_0x00d2:
            r2.getClass()
            goto L_0x00e8
        L_0x00d6:
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r1 = r2.f13821G
            int r7 = r7 - r1
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x008c
            r2.getClass()
        L_0x00e8:
            r2.getClass()
            r7 = 1
            r2.K(r6, r0, r7)
            return
        L_0x00f0:
            G.b r0 = r5.f1419d
            com.google.android.material.sidesheet.SideSheetBehavior r0 = (com.google.android.material.sidesheet.SideSheetBehavior) r0
            Q2.e r1 = r0.f14112a
            boolean r1 = r1.p(r7)
            r2 = 3
            if (r1 == 0) goto L_0x00fe
            goto L_0x0148
        L_0x00fe:
            Q2.e r1 = r0.f14112a
            boolean r1 = r1.y(r6, r7)
            r3 = 5
            if (r1 == 0) goto L_0x0119
            Q2.e r1 = r0.f14112a
            boolean r7 = r1.r(r7, r8)
            if (r7 != 0) goto L_0x0117
            Q2.e r7 = r0.f14112a
            boolean r7 = r7.q(r6)
            if (r7 == 0) goto L_0x0148
        L_0x0117:
            r2 = 5
            goto L_0x0148
        L_0x0119:
            r1 = 0
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x012b
            float r7 = java.lang.Math.abs(r7)
            float r8 = java.lang.Math.abs(r8)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L_0x012b
            goto L_0x0117
        L_0x012b:
            int r7 = r6.getLeft()
            Q2.e r8 = r0.f14112a
            int r8 = r8.i()
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            Q2.e r1 = r0.f14112a
            int r1 = r1.j()
            int r7 = r7 - r1
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x0117
        L_0x0148:
            r7 = 1
            r0.y(r6, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: G3.e.A(android.view.View, float, float):void");
    }

    public final boolean B(View view, int i6) {
        WeakReference weakReference;
        View view2;
        switch (this.f1418c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1419d;
                if (sideSheetBehavior.f14119h == 1 || (weakReference = sideSheetBehavior.f14126p) == null || weakReference.get() != view) {
                    return false;
                }
                return true;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1419d;
                int i9 = bottomSheetBehavior.f13826L;
                if (i9 == 1 || bottomSheetBehavior.f13857q0) {
                    return false;
                }
                if (i9 == 3 && bottomSheetBehavior.f13839Z == i6) {
                    WeakReference weakReference2 = bottomSheetBehavior.f13835V;
                    if (weakReference2 != null) {
                        view2 = (View) weakReference2.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                System.currentTimeMillis();
                WeakReference weakReference3 = bottomSheetBehavior.f13834U;
                if (weakReference3 == null || weakReference3.get() != view) {
                    return false;
                }
                return true;
        }
    }

    public final int f(View view, int i6) {
        switch (this.f1418c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1419d;
                return i.g(i6, sideSheetBehavior.f14112a.l(), sideSheetBehavior.f14112a.k());
            default:
                return view.getLeft();
        }
    }

    public final int g(View view, int i6) {
        switch (this.f1418c) {
            case 0:
                return view.getTop();
            default:
                return i.g(i6, ((BottomSheetBehavior) this.f1419d).C(), o());
        }
    }

    public int n(View view) {
        switch (this.f1418c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1419d;
                return sideSheetBehavior.f14122l + sideSheetBehavior.f14125o;
            default:
                return super.n(view);
        }
    }

    public int o() {
        switch (this.f1418c) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1419d;
                if (bottomSheetBehavior.f13823I) {
                    return bottomSheetBehavior.f13833T;
                }
                return bottomSheetBehavior.f13821G;
            default:
                return super.o();
        }
    }

    public final void y(int i6) {
        switch (this.f1418c) {
            case 0:
                if (i6 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1419d;
                    if (sideSheetBehavior.f14118g) {
                        sideSheetBehavior.w(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i6 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1419d;
                    if (bottomSheetBehavior.f13825K) {
                        bottomSheetBehavior.I(1);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void z(View view, int i6, int i9) {
        View view2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f1418c) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1419d;
                WeakReference weakReference = sideSheetBehavior.f14127q;
                if (weakReference != null) {
                    view2 = (View) weakReference.get();
                } else {
                    view2 = null;
                }
                if (!(view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null)) {
                    sideSheetBehavior.f14112a.E(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f14132v;
                if (!linkedHashSet.isEmpty()) {
                    sideSheetBehavior.f14112a.c(i6);
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw c.f(it);
                    }
                    return;
                }
                return;
            default:
                ((BottomSheetBehavior) this.f1419d).y(i9);
                return;
        }
    }
}
