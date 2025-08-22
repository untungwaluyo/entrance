package d0;

import C.c;
import E2.e;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0322v;
import com.google.android.gms.internal.measurement.J1;
import g6.X;
import id.masook.personal.kotabaru.R;
import java.lang.ref.ReferenceQueue;
import s0.C1709q;

public abstract class g extends J1 {

    /* renamed from: q  reason: collision with root package name */
    public static final boolean f15539q = true;

    /* renamed from: r  reason: collision with root package name */
    public static final ReferenceQueue f15540r = new ReferenceQueue();

    /* renamed from: s  reason: collision with root package name */
    public static final C0830d f15541s = new C0830d(0);

    /* renamed from: f  reason: collision with root package name */
    public final e f15542f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f15543g;

    /* renamed from: h  reason: collision with root package name */
    public final h[] f15544h;

    /* renamed from: i  reason: collision with root package name */
    public final View f15545i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public final Choreographer f15546k;

    /* renamed from: l  reason: collision with root package name */
    public final e f15547l;

    /* renamed from: m  reason: collision with root package name */
    public final Handler f15548m;

    /* renamed from: n  reason: collision with root package name */
    public X f15549n;

    /* renamed from: o  reason: collision with root package name */
    public Object f15550o;

    /* renamed from: p  reason: collision with root package name */
    public f f15551p;

    public g(Object obj, View view, int i6) {
        if (obj == null) {
            this.f15542f = new e((Object) this, 22);
            this.f15543g = false;
            this.f15544h = new h[i6];
            this.f15545i = view;
            if (Looper.myLooper() == null) {
                throw new IllegalStateException("DataBinding must be created in view's UI Thread");
            } else if (f15539q) {
                this.f15546k = Choreographer.getInstance();
                this.f15547l = new e(this, 0);
            } else {
                this.f15547l = null;
                this.f15548m = new Handler(Looper.myLooper());
            }
        } else {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006d, code lost:
        if (r2 == null) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0094, code lost:
        if (r2 == null) goto L_0x0096;
     */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01ea A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:128:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void B(android.view.View r21, java.lang.Object[] r22, C.c r23, android.util.SparseIntArray r24, boolean r25) {
        /*
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            if (r0 == 0) goto L_0x0014
            r5 = 2131231091(0x7f080173, float:1.8078253E38)
            java.lang.Object r5 = r0.getTag(r5)
            d0.g r5 = (d0.g) r5
            goto L_0x0015
        L_0x0014:
            r5 = 0
        L_0x0015:
            if (r5 == 0) goto L_0x0018
            return
        L_0x0018:
            java.lang.Object r5 = r21.getTag()
            boolean r6 = r5 instanceof java.lang.String
            if (r6 == 0) goto L_0x0023
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x0024
        L_0x0023:
            r5 = 0
        L_0x0024:
            r6 = 48
            r8 = 1
            java.lang.String r9 = "layout"
            r10 = -1
            if (r25 == 0) goto L_0x0070
            if (r5 == 0) goto L_0x0070
            boolean r11 = r5.startsWith(r9)
            if (r11 == 0) goto L_0x0070
            r11 = 95
            int r11 = r5.lastIndexOf(r11)
            if (r11 <= 0) goto L_0x0099
            int r11 = r11 + r8
            int r12 = r5.length()
            if (r12 != r11) goto L_0x0044
            goto L_0x0099
        L_0x0044:
            r13 = r11
        L_0x0045:
            if (r13 >= r12) goto L_0x0055
            char r14 = r5.charAt(r13)
            boolean r14 = java.lang.Character.isDigit(r14)
            if (r14 != 0) goto L_0x0052
            goto L_0x0099
        L_0x0052:
            int r13 = r13 + 1
            goto L_0x0045
        L_0x0055:
            int r12 = r5.length()
            r13 = 0
        L_0x005a:
            if (r11 >= r12) goto L_0x0067
            int r13 = r13 * 10
            char r14 = r5.charAt(r11)
            int r14 = r14 - r6
            int r13 = r13 + r14
            int r11 = r11 + 1
            goto L_0x005a
        L_0x0067:
            r5 = r1[r13]
            if (r5 != 0) goto L_0x006d
            r1[r13] = r0
        L_0x006d:
            if (r2 != 0) goto L_0x0097
            goto L_0x0096
        L_0x0070:
            if (r5 == 0) goto L_0x0099
            java.lang.String r11 = "binding_"
            boolean r11 = r5.startsWith(r11)
            if (r11 == 0) goto L_0x0099
            int r11 = r5.length()
            r12 = 8
            r13 = 0
        L_0x0081:
            if (r12 >= r11) goto L_0x008e
            int r13 = r13 * 10
            char r14 = r5.charAt(r12)
            int r14 = r14 - r6
            int r13 = r13 + r14
            int r12 = r12 + 1
            goto L_0x0081
        L_0x008e:
            r5 = r1[r13]
            if (r5 != 0) goto L_0x0094
            r1[r13] = r0
        L_0x0094:
            if (r2 != 0) goto L_0x0097
        L_0x0096:
            r13 = -1
        L_0x0097:
            r5 = 1
            goto L_0x009b
        L_0x0099:
            r5 = 0
            r13 = -1
        L_0x009b:
            if (r5 != 0) goto L_0x00b1
            int r5 = r21.getId()
            if (r5 <= 0) goto L_0x00b1
            if (r3 == 0) goto L_0x00b1
            int r5 = r3.get(r5, r10)
            if (r5 < 0) goto L_0x00b1
            r11 = r1[r5]
            if (r11 != 0) goto L_0x00b1
            r1[r5] = r0
        L_0x00b1:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x01f6
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r5 = r0.getChildCount()
            r11 = 0
            r12 = 0
        L_0x00bd:
            if (r11 >= r5) goto L_0x01f6
            android.view.View r14 = r0.getChildAt(r11)
            if (r13 < 0) goto L_0x01dd
            java.lang.Object r15 = r14.getTag()
            boolean r15 = r15 instanceof java.lang.String
            if (r15 == 0) goto L_0x01dd
            java.lang.Object r15 = r14.getTag()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r4 = "_0"
            boolean r4 = r15.endsWith(r4)
            if (r4 == 0) goto L_0x01dd
            boolean r4 = r15.startsWith(r9)
            if (r4 == 0) goto L_0x01dd
            r4 = 47
            int r16 = r15.indexOf(r4)
            if (r16 <= 0) goto L_0x01dd
            int r4 = r15.indexOf(r4)
            int r4 = r4 + r8
            int r16 = r15.length()
            int r10 = r16 + -2
            java.lang.CharSequence r4 = r15.subSequence(r4, r10)
            java.lang.Object r10 = r2.f463b
            java.lang.String[][] r10 = (java.lang.String[][]) r10
            r10 = r10[r13]
            int r15 = r10.length
            r6 = r12
        L_0x0100:
            if (r6 >= r15) goto L_0x010e
            r7 = r10[r6]
            boolean r7 = android.text.TextUtils.equals(r4, r7)
            if (r7 == 0) goto L_0x010b
            goto L_0x010f
        L_0x010b:
            int r6 = r6 + 1
            goto L_0x0100
        L_0x010e:
            r6 = -1
        L_0x010f:
            if (r6 < 0) goto L_0x01dd
            int r12 = r6 + 1
            java.lang.Object r4 = r2.f464c
            int[][] r4 = (int[][]) r4
            r4 = r4[r13]
            r4 = r4[r6]
            java.lang.Object r7 = r2.f465d
            int[][] r7 = (int[][]) r7
            r7 = r7[r13]
            r6 = r7[r6]
            android.view.View r7 = r0.getChildAt(r11)
            java.lang.Object r7 = r7.getTag()
            java.lang.String r7 = (java.lang.String) r7
            int r10 = r7.length()
            int r10 = r10 - r8
            r15 = 0
            java.lang.String r10 = r7.substring(r15, r10)
            int r15 = r10.length()
            int r8 = r0.getChildCount()
            int r17 = r11 + 1
            r21 = r5
            r5 = r17
            r17 = r9
            r9 = r11
        L_0x0148:
            if (r5 >= r8) goto L_0x01ae
            android.view.View r18 = r0.getChildAt(r5)
            r25 = r8
            java.lang.Object r8 = r18.getTag()
            boolean r8 = r8 instanceof java.lang.String
            if (r8 == 0) goto L_0x015f
            java.lang.Object r8 = r18.getTag()
            java.lang.String r8 = (java.lang.String) r8
            goto L_0x0160
        L_0x015f:
            r8 = 0
        L_0x0160:
            if (r8 == 0) goto L_0x01a1
            boolean r18 = r8.startsWith(r10)
            if (r18 == 0) goto L_0x01a1
            r18 = r10
            int r10 = r8.length()
            r19 = r12
            int r12 = r7.length()
            if (r10 != r12) goto L_0x0185
            int r10 = r8.length()
            r12 = 1
            int r10 = r10 - r12
            char r10 = r8.charAt(r10)
            r12 = 48
            if (r10 != r12) goto L_0x0187
            goto L_0x01b0
        L_0x0185:
            r12 = 48
        L_0x0187:
            int r10 = r8.length()
            if (r10 != r15) goto L_0x018e
            goto L_0x01a5
        L_0x018e:
            r12 = r15
        L_0x018f:
            if (r12 >= r10) goto L_0x019f
            char r20 = r8.charAt(r12)
            boolean r20 = java.lang.Character.isDigit(r20)
            if (r20 != 0) goto L_0x019c
            goto L_0x01a5
        L_0x019c:
            int r12 = r12 + 1
            goto L_0x018f
        L_0x019f:
            r9 = r5
            goto L_0x01a5
        L_0x01a1:
            r18 = r10
            r19 = r12
        L_0x01a5:
            int r5 = r5 + 1
            r8 = r25
            r10 = r18
            r12 = r19
            goto L_0x0148
        L_0x01ae:
            r19 = r12
        L_0x01b0:
            if (r9 != r11) goto L_0x01c0
            androidx.databinding.DataBinderMapperImpl r5 = d0.C0829c.f15534a
            d0.g r5 = r5.b(r14, r6)
            r1[r4] = r5
        L_0x01ba:
            r12 = r19
            r4 = 48
            r15 = 1
            goto L_0x01e4
        L_0x01c0:
            int r9 = r9 - r11
            int r5 = r9 + 1
            android.view.View[] r7 = new android.view.View[r5]
            r15 = 0
        L_0x01c6:
            if (r15 >= r5) goto L_0x01d3
            int r8 = r11 + r15
            android.view.View r8 = r0.getChildAt(r8)
            r7[r15] = r8
            int r15 = r15 + 1
            goto L_0x01c6
        L_0x01d3:
            androidx.databinding.DataBinderMapperImpl r5 = d0.C0829c.f15534a
            d0.g r5 = r5.c(r7, r6)
            r1[r4] = r5
            int r11 = r11 + r9
            goto L_0x01ba
        L_0x01dd:
            r21 = r5
            r17 = r9
            r4 = 48
            r15 = 0
        L_0x01e4:
            r5 = 0
            if (r15 != 0) goto L_0x01ea
            B(r14, r1, r2, r3, r5)
        L_0x01ea:
            r6 = 1
            int r11 = r11 + r6
            r5 = r21
            r9 = r17
            r6 = 48
            r8 = 1
            r10 = -1
            goto L_0x00bd
        L_0x01f6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.g.B(android.view.View, java.lang.Object[], C.c, android.util.SparseIntArray, boolean):void");
    }

    public static Object[] C(View view, int i6, c cVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i6];
        B(view, objArr, cVar, sparseIntArray, true);
        return objArr;
    }

    public static g z(LayoutInflater layoutInflater, int i6, ViewGroup viewGroup, boolean z9, Object obj) {
        if (obj == null) {
            return C0829c.b(layoutInflater, i6, viewGroup, z9);
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    public abstract void A();

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.lifecycle.v, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002b, code lost:
        if (f15539q == false) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        r2.f15546k.postFrameCallback(r2.f15547l);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        r2.f15548m.post(r2.f15542f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D() {
        /*
            r2 = this;
            g6.X r0 = r2.f15549n
            if (r0 == 0) goto L_0x0008
            r0.D()
            goto L_0x003c
        L_0x0008:
            java.lang.Object r0 = r2.f15550o
            if (r0 == 0) goto L_0x001c
            androidx.lifecycle.x r0 = r0.h()
            androidx.lifecycle.o r0 = r0.f7642d
            androidx.lifecycle.o r1 = androidx.lifecycle.C0316o.f7629d
            int r0 = r0.compareTo(r1)
            if (r0 < 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            return
        L_0x001c:
            monitor-enter(r2)
            boolean r0 = r2.f15543g     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x0025
            monitor-exit(r2)     // Catch:{ all -> 0x0023 }
            return
        L_0x0023:
            r0 = move-exception
            goto L_0x003d
        L_0x0025:
            r0 = 1
            r2.f15543g = r0     // Catch:{ all -> 0x0023 }
            monitor-exit(r2)     // Catch:{ all -> 0x0023 }
            boolean r0 = f15539q
            if (r0 == 0) goto L_0x0035
            android.view.Choreographer r0 = r2.f15546k
            d0.e r1 = r2.f15547l
            r0.postFrameCallback(r1)
            goto L_0x003c
        L_0x0035:
            android.os.Handler r0 = r2.f15548m
            E2.e r1 = r2.f15542f
            r0.post(r1)
        L_0x003c:
            return
        L_0x003d:
            monitor-exit(r2)     // Catch:{ all -> 0x0023 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.g.D():void");
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.lifecycle.v, java.lang.Object] */
    public final void E(C0322v vVar) {
        boolean z9 = vVar instanceof C1709q;
        ? r02 = this.f15550o;
        if (r02 != vVar) {
            if (r02 != 0) {
                r02.h().f(this.f15551p);
            }
            this.f15550o = vVar;
            if (this.f15551p == null) {
                this.f15551p = new f(this);
            }
            vVar.h().a(this.f15551p);
            for (h hVar : this.f15544h) {
            }
        }
    }

    public final void F(View view) {
        view.setTag(R.id.dataBinding, this);
    }

    public abstract void v();

    public final void w() {
        if (this.j) {
            D();
        } else if (y()) {
            this.j = true;
            v();
            this.j = false;
        }
    }

    public final void x() {
        X x = this.f15549n;
        if (x == null) {
            w();
        } else {
            x.x();
        }
    }

    public abstract boolean y();
}
