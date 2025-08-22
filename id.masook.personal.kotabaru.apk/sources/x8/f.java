package x8;

import I7.m;
import I8.C0109i;
import java.util.Arrays;
import k8.u;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final C0109i f24229a;

    /* renamed from: b  reason: collision with root package name */
    public int f24230b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public boolean f24231c;

    /* renamed from: d  reason: collision with root package name */
    public int f24232d = 4096;

    /* renamed from: e  reason: collision with root package name */
    public C1848d[] f24233e = new C1848d[8];

    /* renamed from: f  reason: collision with root package name */
    public int f24234f = 7;

    /* renamed from: g  reason: collision with root package name */
    public int f24235g;

    /* renamed from: h  reason: collision with root package name */
    public int f24236h;

    public f(C0109i iVar) {
        this.f24229a = iVar;
    }

    public final void a(int i6) {
        int i9;
        if (i6 > 0) {
            int length = this.f24233e.length - 1;
            int i10 = 0;
            while (true) {
                i9 = this.f24234f;
                if (length < i9 || i6 <= 0) {
                    C1848d[] dVarArr = this.f24233e;
                    int i11 = i9 + 1;
                    System.arraycopy(dVarArr, i11, dVarArr, i11 + i10, this.f24235g);
                    C1848d[] dVarArr2 = this.f24233e;
                    int i12 = this.f24234f + 1;
                    Arrays.fill(dVarArr2, i12, i12 + i10, (Object) null);
                    this.f24234f += i10;
                } else {
                    C1848d dVar = this.f24233e[length];
                    k.c(dVar);
                    i6 -= dVar.f24221c;
                    int i13 = this.f24236h;
                    C1848d dVar2 = this.f24233e[length];
                    k.c(dVar2);
                    this.f24236h = i13 - dVar2.f24221c;
                    this.f24235g--;
                    i10++;
                    length--;
                }
            }
            C1848d[] dVarArr3 = this.f24233e;
            int i112 = i9 + 1;
            System.arraycopy(dVarArr3, i112, dVarArr3, i112 + i10, this.f24235g);
            C1848d[] dVarArr22 = this.f24233e;
            int i122 = this.f24234f + 1;
            Arrays.fill(dVarArr22, i122, i122 + i10, (Object) null);
            this.f24234f += i10;
        }
    }

    public final void b(C1848d dVar) {
        int i6 = this.f24232d;
        int i9 = dVar.f24221c;
        if (i9 > i6) {
            C1848d[] dVarArr = this.f24233e;
            m.e0(dVarArr, (u) null, 0, dVarArr.length);
            this.f24234f = this.f24233e.length - 1;
            this.f24235g = 0;
            this.f24236h = 0;
            return;
        }
        a((this.f24236h + i9) - i6);
        int i10 = this.f24235g + 1;
        C1848d[] dVarArr2 = this.f24233e;
        if (i10 > dVarArr2.length) {
            C1848d[] dVarArr3 = new C1848d[(dVarArr2.length * 2)];
            System.arraycopy(dVarArr2, 0, dVarArr3, dVarArr2.length, dVarArr2.length);
            this.f24234f = this.f24233e.length - 1;
            this.f24233e = dVarArr3;
        }
        int i11 = this.f24234f;
        this.f24234f = i11 - 1;
        this.f24233e[i11] = dVar;
        this.f24235g++;
        this.f24236h += i9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r2v5, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(I8.l r13) {
        /*
            r12 = this;
            r0 = 8
            java.lang.String r1 = "data"
            kotlin.jvm.internal.k.f(r13, r1)
            I8.i r1 = r12.f24229a
            int[] r2 = x8.A.f24196a
            int r2 = r13.d()
            r3 = 0
            r4 = 0
            r7 = r4
            r6 = 0
        L_0x0014:
            if (r6 >= r2) goto L_0x0027
            byte r9 = r13.i(r6)
            byte[] r10 = r8.C1681c.f22883a
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte[] r10 = x8.A.f24197b
            byte r9 = r10[r9]
            long r9 = (long) r9
            long r7 = r7 + r9
            int r6 = r6 + 1
            goto L_0x0014
        L_0x0027:
            r2 = 7
            long r9 = (long) r2
            long r7 = r7 + r9
            r2 = 3
            long r6 = r7 >> r2
            int r2 = (int) r6
            int r6 = r13.d()
            r7 = 127(0x7f, float:1.78E-43)
            if (r2 >= r6) goto L_0x0088
            I8.i r2 = new I8.i
            r2.<init>()
            int[] r6 = x8.A.f24196a
            int r6 = r13.d()
            r8 = r4
            r4 = 0
        L_0x0043:
            if (r3 >= r6) goto L_0x0067
            byte r5 = r13.i(r3)
            byte[] r10 = r8.C1681c.f22883a
            r5 = r5 & 255(0xff, float:3.57E-43)
            int[] r10 = x8.A.f24196a
            r10 = r10[r5]
            byte[] r11 = x8.A.f24197b
            byte r5 = r11[r5]
            long r8 = r8 << r5
            long r10 = (long) r10
            long r8 = r8 | r10
            int r4 = r4 + r5
        L_0x0059:
            if (r4 < r0) goto L_0x0064
            int r4 = r4 + -8
            long r10 = r8 >> r4
            int r5 = (int) r10
            r2.H0(r5)
            goto L_0x0059
        L_0x0064:
            int r3 = r3 + 1
            goto L_0x0043
        L_0x0067:
            if (r4 <= 0) goto L_0x0075
            int r0 = r0 - r4
            long r5 = r8 << r0
            r8 = 255(0xff, double:1.26E-321)
            long r3 = r8 >>> r4
            long r3 = r3 | r5
            int r13 = (int) r3
            r2.H0(r13)
        L_0x0075:
            long r3 = r2.f2893b
            I8.l r13 = r2.t0(r3)
            int r0 = r13.d()
            r2 = 128(0x80, float:1.794E-43)
            r12.e(r0, r7, r2)
            r1.F0(r13)
            goto L_0x0092
        L_0x0088:
            int r0 = r13.d()
            r12.e(r0, r7, r3)
            r1.F0(r13)
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.f.c(I8.l):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(java.util.ArrayList r14) {
        /*
            r13 = this;
            boolean r0 = r13.f24231c
            r1 = 0
            if (r0 == 0) goto L_0x001e
            int r0 = r13.f24230b
            int r2 = r13.f24232d
            r3 = 32
            r4 = 31
            if (r0 >= r2) goto L_0x0012
            r13.e(r0, r4, r3)
        L_0x0012:
            r13.f24231c = r1
            r0 = 2147483647(0x7fffffff, float:NaN)
            r13.f24230b = r0
            int r0 = r13.f24232d
            r13.e(r0, r4, r3)
        L_0x001e:
            int r0 = r14.size()
            r2 = 0
        L_0x0023:
            if (r2 >= r0) goto L_0x00fd
            java.lang.Object r3 = r14.get(r2)
            x8.d r3 = (x8.C1848d) r3
            I8.l r4 = r3.f24219a
            I8.l r4 = r4.q()
            java.util.Map r5 = x8.g.f24238b
            java.lang.Object r5 = r5.get(r4)
            java.lang.Integer r5 = (java.lang.Integer) r5
            r6 = -1
            I8.l r7 = r3.f24220b
            if (r5 == 0) goto L_0x006c
            int r5 = r5.intValue()
            int r8 = r5 + 1
            r9 = 2
            if (r9 > r8) goto L_0x0069
            r9 = 8
            if (r8 >= r9) goto L_0x0069
            x8.d[] r9 = x8.g.f24237a
            r10 = r9[r5]
            I8.l r10 = r10.f24220b
            boolean r10 = kotlin.jvm.internal.k.a(r10, r7)
            if (r10 == 0) goto L_0x0059
            r5 = r8
            goto L_0x006e
        L_0x0059:
            r9 = r9[r8]
            I8.l r9 = r9.f24220b
            boolean r9 = kotlin.jvm.internal.k.a(r9, r7)
            if (r9 == 0) goto L_0x0069
            int r5 = r5 + 2
            r12 = r8
            r8 = r5
            r5 = r12
            goto L_0x006e
        L_0x0069:
            r5 = r8
        L_0x006a:
            r8 = -1
            goto L_0x006e
        L_0x006c:
            r5 = -1
            goto L_0x006a
        L_0x006e:
            if (r8 != r6) goto L_0x00ac
            int r9 = r13.f24234f
            int r9 = r9 + 1
            x8.d[] r10 = r13.f24233e
            int r10 = r10.length
        L_0x0077:
            if (r9 >= r10) goto L_0x00ac
            x8.d[] r11 = r13.f24233e
            r11 = r11[r9]
            kotlin.jvm.internal.k.c(r11)
            I8.l r11 = r11.f24219a
            boolean r11 = kotlin.jvm.internal.k.a(r11, r4)
            if (r11 == 0) goto L_0x00a9
            x8.d[] r11 = r13.f24233e
            r11 = r11[r9]
            kotlin.jvm.internal.k.c(r11)
            I8.l r11 = r11.f24220b
            boolean r11 = kotlin.jvm.internal.k.a(r11, r7)
            if (r11 == 0) goto L_0x009f
            int r8 = r13.f24234f
            int r9 = r9 - r8
            x8.d[] r8 = x8.g.f24237a
            int r8 = r8.length
            int r8 = r8 + r9
            goto L_0x00ac
        L_0x009f:
            if (r5 != r6) goto L_0x00a9
            int r5 = r13.f24234f
            int r5 = r9 - r5
            x8.d[] r11 = x8.g.f24237a
            int r11 = r11.length
            int r5 = r5 + r11
        L_0x00a9:
            int r9 = r9 + 1
            goto L_0x0077
        L_0x00ac:
            if (r8 == r6) goto L_0x00b6
            r3 = 127(0x7f, float:1.78E-43)
            r4 = 128(0x80, float:1.794E-43)
            r13.e(r8, r3, r4)
            goto L_0x00f9
        L_0x00b6:
            r8 = 64
            if (r5 != r6) goto L_0x00c9
            I8.i r5 = r13.f24229a
            r5.H0(r8)
            r13.c(r4)
            r13.c(r7)
            r13.b(r3)
            goto L_0x00f9
        L_0x00c9:
            I8.l r6 = x8.C1848d.f24213d
            r4.getClass()
            java.lang.String r9 = "prefix"
            kotlin.jvm.internal.k.f(r6, r9)
            int r9 = r6.d()
            boolean r6 = r4.l(r1, r6, r9)
            if (r6 == 0) goto L_0x00ee
            I8.l r6 = x8.C1848d.f24218i
            boolean r4 = kotlin.jvm.internal.k.a(r6, r4)
            if (r4 != 0) goto L_0x00ee
            r3 = 15
            r13.e(r5, r3, r1)
            r13.c(r7)
            goto L_0x00f9
        L_0x00ee:
            r4 = 63
            r13.e(r5, r4, r8)
            r13.c(r7)
            r13.b(r3)
        L_0x00f9:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.f.d(java.util.ArrayList):void");
    }

    public final void e(int i6, int i9, int i10) {
        C0109i iVar = this.f24229a;
        if (i6 < i9) {
            iVar.H0(i6 | i10);
            return;
        }
        iVar.H0(i10 | i9);
        int i11 = i6 - i9;
        while (i11 >= 128) {
            iVar.H0(128 | (i11 & 127));
            i11 >>>= 7;
        }
        iVar.H0(i11);
    }
}
