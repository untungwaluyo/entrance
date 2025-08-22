package X0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

public final class q implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public n f6358a;

    /* renamed from: b  reason: collision with root package name */
    public ViewGroup f6359b;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: X0.v} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01e0 A[EDGE_INSN: B:130:0x01e0->B:87:0x01e0 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0206  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onPreDraw() {
        /*
            r17 = this;
            r0 = r17
            android.view.ViewGroup r1 = r0.f6359b
            android.view.ViewTreeObserver r2 = r1.getViewTreeObserver()
            r2.removeOnPreDrawListener(r0)
            r1.removeOnAttachStateChangeListener(r0)
            java.util.ArrayList r1 = X0.r.f6362c
            android.view.ViewGroup r3 = r0.f6359b
            boolean r1 = r1.remove(r3)
            r8 = 1
            if (r1 != 0) goto L_0x001a
            return r8
        L_0x001a:
            u.e r1 = X0.r.b()
            java.lang.Object r2 = r1.get(r3)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 != 0) goto L_0x0030
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.put(r3, r2)
        L_0x002e:
            r5 = 0
            goto L_0x003b
        L_0x0030:
            int r5 = r2.size()
            if (r5 <= 0) goto L_0x002e
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r2)
        L_0x003b:
            X0.n r9 = r0.f6358a
            r2.add(r9)
            X0.p r2 = new X0.p
            r2.<init>(r0, r1)
            r9.a(r2)
            r1 = 0
            r9.g(r3, r1)
            if (r5 == 0) goto L_0x0062
            java.util.Iterator r2 = r5.iterator()
        L_0x0052:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0062
            java.lang.Object r5 = r2.next()
            X0.n r5 = (X0.n) r5
            r5.A(r3)
            goto L_0x0052
        L_0x0062:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r9.f6344k = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r9.f6345l = r2
            I4.w r2 = r9.f6341g
            I4.w r5 = r9.f6342h
            u.e r6 = new u.e
            java.lang.Object r7 = r2.f2683b
            u.e r7 = (u.e) r7
            r6.<init>(r7)
            u.e r7 = new u.e
            java.lang.Object r10 = r5.f2683b
            u.e r10 = (u.e) r10
            r7.<init>(r10)
            r10 = 0
        L_0x0087:
            int[] r11 = r9.j
            int r12 = r11.length
            if (r10 >= r12) goto L_0x01e0
            r11 = r11[r10]
            if (r11 == r8) goto L_0x019f
            r12 = 2
            if (r11 == r12) goto L_0x014e
            r12 = 3
            if (r11 == r12) goto L_0x00f6
            r12 = 4
            if (r11 == r12) goto L_0x009c
        L_0x0099:
            r1 = r2
            goto L_0x01d7
        L_0x009c:
            java.lang.Object r11 = r2.f2685d
            u.g r11 = (u.g) r11
            int r12 = r11.i()
            r13 = 0
        L_0x00a5:
            if (r13 >= r12) goto L_0x0099
            java.lang.Object r14 = r11.j(r13)
            android.view.View r14 = (android.view.View) r14
            if (r14 == 0) goto L_0x00ee
            boolean r15 = r9.t(r14)
            if (r15 == 0) goto L_0x00ee
            r16 = r2
            long r1 = r11.g(r13)
            java.lang.Object r15 = r5.f2685d
            u.g r15 = (u.g) r15
            java.lang.Object r1 = r15.d(r1)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L_0x00f0
            boolean r2 = r9.t(r1)
            if (r2 == 0) goto L_0x00f0
            java.lang.Object r2 = r6.get(r14)
            X0.v r2 = (X0.v) r2
            java.lang.Object r15 = r7.get(r1)
            X0.v r15 = (X0.v) r15
            if (r2 == 0) goto L_0x00f0
            if (r15 == 0) goto L_0x00f0
            java.util.ArrayList r4 = r9.f6344k
            r4.add(r2)
            java.util.ArrayList r2 = r9.f6345l
            r2.add(r15)
            r6.remove(r14)
            r7.remove(r1)
            goto L_0x00f0
        L_0x00ee:
            r16 = r2
        L_0x00f0:
            int r13 = r13 + 1
            r2 = r16
            r1 = 0
            goto L_0x00a5
        L_0x00f6:
            r1 = r2
            java.lang.Object r2 = r1.f2684c
            android.util.SparseArray r2 = (android.util.SparseArray) r2
            java.lang.Object r4 = r5.f2684c
            android.util.SparseArray r4 = (android.util.SparseArray) r4
            int r11 = r2.size()
            r12 = 0
        L_0x0104:
            if (r12 >= r11) goto L_0x01d7
            java.lang.Object r13 = r2.valueAt(r12)
            android.view.View r13 = (android.view.View) r13
            if (r13 == 0) goto L_0x0148
            boolean r14 = r9.t(r13)
            if (r14 == 0) goto L_0x0148
            int r14 = r2.keyAt(r12)
            java.lang.Object r14 = r4.get(r14)
            android.view.View r14 = (android.view.View) r14
            if (r14 == 0) goto L_0x0148
            boolean r15 = r9.t(r14)
            if (r15 == 0) goto L_0x0148
            java.lang.Object r15 = r6.get(r13)
            X0.v r15 = (X0.v) r15
            java.lang.Object r16 = r7.get(r14)
            r8 = r16
            X0.v r8 = (X0.v) r8
            if (r15 == 0) goto L_0x0148
            if (r8 == 0) goto L_0x0148
            java.util.ArrayList r0 = r9.f6344k
            r0.add(r15)
            java.util.ArrayList r0 = r9.f6345l
            r0.add(r8)
            r6.remove(r13)
            r7.remove(r14)
        L_0x0148:
            int r12 = r12 + 1
            r0 = r17
            r8 = 1
            goto L_0x0104
        L_0x014e:
            r1 = r2
            java.lang.Object r0 = r1.f2686e
            u.e r0 = (u.e) r0
            java.lang.Object r2 = r5.f2686e
            u.e r2 = (u.e) r2
            int r4 = r0.f23408c
            r8 = 0
        L_0x015a:
            if (r8 >= r4) goto L_0x01d7
            java.lang.Object r11 = r0.j(r8)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x019c
            boolean r12 = r9.t(r11)
            if (r12 == 0) goto L_0x019c
            java.lang.Object r12 = r0.f(r8)
            java.lang.Object r12 = r2.get(r12)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x019c
            boolean r13 = r9.t(r12)
            if (r13 == 0) goto L_0x019c
            java.lang.Object r13 = r6.get(r11)
            X0.v r13 = (X0.v) r13
            java.lang.Object r14 = r7.get(r12)
            X0.v r14 = (X0.v) r14
            if (r13 == 0) goto L_0x019c
            if (r14 == 0) goto L_0x019c
            java.util.ArrayList r15 = r9.f6344k
            r15.add(r13)
            java.util.ArrayList r13 = r9.f6345l
            r13.add(r14)
            r6.remove(r11)
            r7.remove(r12)
        L_0x019c:
            int r8 = r8 + 1
            goto L_0x015a
        L_0x019f:
            r1 = r2
            int r0 = r6.f23408c
            r2 = 1
            int r0 = r0 - r2
        L_0x01a4:
            if (r0 < 0) goto L_0x01d7
            java.lang.Object r2 = r6.f(r0)
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L_0x01d4
            boolean r4 = r9.t(r2)
            if (r4 == 0) goto L_0x01d4
            java.lang.Object r2 = r7.remove(r2)
            X0.v r2 = (X0.v) r2
            if (r2 == 0) goto L_0x01d4
            android.view.View r4 = r2.f6367b
            boolean r4 = r9.t(r4)
            if (r4 == 0) goto L_0x01d4
            java.lang.Object r4 = r6.h(r0)
            X0.v r4 = (X0.v) r4
            java.util.ArrayList r8 = r9.f6344k
            r8.add(r4)
            java.util.ArrayList r4 = r9.f6345l
            r4.add(r2)
        L_0x01d4:
            int r0 = r0 + -1
            goto L_0x01a4
        L_0x01d7:
            int r10 = r10 + 1
            r0 = r17
            r2 = r1
            r1 = 0
            r8 = 1
            goto L_0x0087
        L_0x01e0:
            r0 = 0
        L_0x01e1:
            int r1 = r6.f23408c
            if (r0 >= r1) goto L_0x0201
            java.lang.Object r1 = r6.j(r0)
            X0.v r1 = (X0.v) r1
            android.view.View r2 = r1.f6367b
            boolean r2 = r9.t(r2)
            if (r2 == 0) goto L_0x01fe
            java.util.ArrayList r2 = r9.f6344k
            r2.add(r1)
            java.util.ArrayList r1 = r9.f6345l
            r2 = 0
            r1.add(r2)
        L_0x01fe:
            int r0 = r0 + 1
            goto L_0x01e1
        L_0x0201:
            r1 = 0
        L_0x0202:
            int r0 = r7.f23408c
            if (r1 >= r0) goto L_0x0224
            java.lang.Object r0 = r7.j(r1)
            X0.v r0 = (X0.v) r0
            android.view.View r2 = r0.f6367b
            boolean r2 = r9.t(r2)
            if (r2 == 0) goto L_0x0220
            java.util.ArrayList r2 = r9.f6345l
            r2.add(r0)
            java.util.ArrayList r0 = r9.f6344k
            r2 = 0
            r0.add(r2)
            goto L_0x0221
        L_0x0220:
            r2 = 0
        L_0x0221:
            int r1 = r1 + 1
            goto L_0x0202
        L_0x0224:
            u.e r0 = X0.n.o()
            int r1 = r0.f23408c
            android.view.WindowId r2 = r3.getWindowId()
            r4 = 1
            int r1 = r1 - r4
        L_0x0230:
            if (r1 < 0) goto L_0x0294
            java.lang.Object r4 = r0.f(r1)
            android.animation.Animator r4 = (android.animation.Animator) r4
            if (r4 == 0) goto L_0x0291
            java.lang.Object r5 = r0.get(r4)
            X0.j r5 = (X0.j) r5
            if (r5 == 0) goto L_0x0291
            android.view.View r6 = r5.f6321a
            if (r6 == 0) goto L_0x0291
            android.view.WindowId r7 = r5.f6324d
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L_0x0291
            r7 = 1
            X0.v r8 = r9.q(r6, r7)
            X0.v r10 = r9.m(r6, r7)
            if (r8 != 0) goto L_0x0268
            if (r10 != 0) goto L_0x0268
            I4.w r7 = r9.f6342h
            java.lang.Object r7 = r7.f2683b
            u.e r7 = (u.e) r7
            java.lang.Object r6 = r7.get(r6)
            r10 = r6
            X0.v r10 = (X0.v) r10
        L_0x0268:
            if (r8 != 0) goto L_0x026c
            if (r10 == 0) goto L_0x0291
        L_0x026c:
            X0.v r6 = r5.f6323c
            X0.n r5 = r5.f6325e
            boolean r6 = r5.s(r6, r10)
            if (r6 == 0) goto L_0x0291
            X0.n r5 = r5.n()
            r5.getClass()
            boolean r5 = r4.isRunning()
            if (r5 != 0) goto L_0x028e
            boolean r5 = r4.isStarted()
            if (r5 == 0) goto L_0x028a
            goto L_0x028e
        L_0x028a:
            r0.remove(r4)
            goto L_0x0291
        L_0x028e:
            r4.cancel()
        L_0x0291:
            int r1 = r1 + -1
            goto L_0x0230
        L_0x0294:
            I4.w r4 = r9.f6341g
            I4.w r5 = r9.f6342h
            java.util.ArrayList r6 = r9.f6344k
            java.util.ArrayList r7 = r9.f6345l
            r2 = r9
            r2.k(r3, r4, r5, r6, r7)
            r9.B()
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.q.onPreDraw():boolean");
    }

    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f6359b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = r.f6362c;
        ViewGroup viewGroup2 = this.f6359b;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) r.b().get(viewGroup2);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((n) it.next()).A(viewGroup2);
            }
        }
        this.f6358a.h(true);
    }

    public final void onViewAttachedToWindow(View view) {
    }
}
