package B;

import C.b;
import C.c;
import C.f;
import g6.V;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import z.C1894c;

public final class e extends d {

    /* renamed from: A0  reason: collision with root package name */
    public int f253A0;

    /* renamed from: B0  reason: collision with root package name */
    public b[] f254B0;

    /* renamed from: C0  reason: collision with root package name */
    public b[] f255C0;

    /* renamed from: D0  reason: collision with root package name */
    public int f256D0;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f257E0;

    /* renamed from: F0  reason: collision with root package name */
    public boolean f258F0;

    /* renamed from: G0  reason: collision with root package name */
    public WeakReference f259G0;

    /* renamed from: H0  reason: collision with root package name */
    public WeakReference f260H0;

    /* renamed from: I0  reason: collision with root package name */
    public WeakReference f261I0;

    /* renamed from: J0  reason: collision with root package name */
    public WeakReference f262J0;

    /* renamed from: K0  reason: collision with root package name */
    public final HashSet f263K0;

    /* renamed from: L0  reason: collision with root package name */
    public final b f264L0;

    /* renamed from: q0  reason: collision with root package name */
    public ArrayList f265q0 = new ArrayList();

    /* renamed from: r0  reason: collision with root package name */
    public final c f266r0 = new c(this);

    /* renamed from: s0  reason: collision with root package name */
    public final f f267s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f268t0;

    /* renamed from: u0  reason: collision with root package name */
    public E.f f269u0;
    public boolean v0;

    /* renamed from: w0  reason: collision with root package name */
    public final C1894c f270w0;

    /* renamed from: x0  reason: collision with root package name */
    public int f271x0;

    /* renamed from: y0  reason: collision with root package name */
    public int f272y0;
    public int z0;

    /* JADX WARNING: type inference failed for: r0v5, types: [C.b, java.lang.Object] */
    public e() {
        f fVar = new f();
        fVar.f469b = true;
        fVar.f470c = true;
        fVar.f473f = new ArrayList();
        new ArrayList();
        fVar.f475h = null;
        fVar.f476i = new Object();
        fVar.f474g = new ArrayList();
        fVar.f471d = this;
        fVar.f472e = this;
        this.f267s0 = fVar;
        this.f269u0 = null;
        this.v0 = false;
        this.f270w0 = new C1894c();
        this.z0 = 0;
        this.f253A0 = 0;
        this.f254B0 = new b[4];
        this.f255C0 = new b[4];
        this.f256D0 = 257;
        this.f257E0 = false;
        this.f258F0 = false;
        this.f259G0 = null;
        this.f260H0 = null;
        this.f261I0 = null;
        this.f262J0 = null;
        this.f263K0 = new HashSet();
        this.f264L0 = new Object();
    }

    public static void V(d dVar, E.f fVar, b bVar) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i6;
        int i9;
        if (fVar != null) {
            if (dVar.g0 == 8 || (dVar instanceof h) || (dVar instanceof a)) {
                bVar.f456e = 0;
                bVar.f457f = 0;
                return;
            }
            int[] iArr = dVar.f243p0;
            bVar.f452a = iArr[0];
            bVar.f453b = iArr[1];
            bVar.f454c = dVar.q();
            bVar.f455d = dVar.k();
            bVar.f460i = false;
            bVar.j = 0;
            if (bVar.f452a == 3) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (bVar.f453b == 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z9 || dVar.f211W <= 0.0f) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z10 || dVar.f211W <= 0.0f) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z9 && dVar.t(0) && dVar.f245r == 0 && !z11) {
                bVar.f452a = 2;
                if (z10 && dVar.f246s == 0) {
                    bVar.f452a = 1;
                }
                z9 = false;
            }
            if (z10 && dVar.t(1) && dVar.f246s == 0 && !z12) {
                bVar.f453b = 2;
                if (z9 && dVar.f245r == 0) {
                    bVar.f453b = 1;
                }
                z10 = false;
            }
            if (dVar.A()) {
                bVar.f452a = 1;
                z9 = false;
            }
            if (dVar.B()) {
                bVar.f453b = 1;
                z10 = false;
            }
            int[] iArr2 = dVar.f247t;
            if (z11) {
                if (iArr2[0] == 4) {
                    bVar.f452a = 1;
                } else if (!z10) {
                    if (bVar.f453b == 1) {
                        i9 = bVar.f455d;
                    } else {
                        bVar.f452a = 2;
                        fVar.b(dVar, bVar);
                        i9 = bVar.f457f;
                    }
                    bVar.f452a = 1;
                    bVar.f454c = (int) (dVar.f211W * ((float) i9));
                }
            }
            if (z12) {
                if (iArr2[1] == 4) {
                    bVar.f453b = 1;
                } else if (!z9) {
                    if (bVar.f452a == 1) {
                        i6 = bVar.f454c;
                    } else {
                        bVar.f453b = 2;
                        fVar.b(dVar, bVar);
                        i6 = bVar.f456e;
                    }
                    bVar.f453b = 1;
                    if (dVar.f212X == -1) {
                        bVar.f455d = (int) (((float) i6) / dVar.f211W);
                    } else {
                        bVar.f455d = (int) (dVar.f211W * ((float) i6));
                    }
                }
            }
            fVar.b(dVar, bVar);
            dVar.O(bVar.f456e);
            dVar.L(bVar.f457f);
            dVar.f194E = bVar.f459h;
            dVar.I(bVar.f458g);
            bVar.j = 0;
        }
    }

    public final void C() {
        this.f270w0.t();
        this.f271x0 = 0;
        this.f272y0 = 0;
        this.f265q0.clear();
        super.C();
    }

    public final void F(V v9) {
        super.F(v9);
        int size = this.f265q0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((d) this.f265q0.get(i6)).F(v9);
        }
    }

    public final void P(boolean z9, boolean z10) {
        super.P(z9, z10);
        int size = this.f265q0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((d) this.f265q0.get(i6)).P(z9, z10);
        }
    }

    public final void R(d dVar, int i6) {
        if (i6 == 0) {
            int i9 = this.z0 + 1;
            b[] bVarArr = this.f255C0;
            if (i9 >= bVarArr.length) {
                this.f255C0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f255C0;
            int i10 = this.z0;
            bVarArr2[i10] = new b(dVar, 0, this.v0);
            this.z0 = i10 + 1;
        } else if (i6 == 1) {
            int i11 = this.f253A0 + 1;
            b[] bVarArr3 = this.f254B0;
            if (i11 >= bVarArr3.length) {
                this.f254B0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f254B0;
            int i12 = this.f253A0;
            bVarArr4[i12] = new b(dVar, 1, this.v0);
            this.f253A0 = i12 + 1;
        }
    }

    public final void S(C1894c cVar) {
        int i6;
        boolean W8 = W(64);
        b(cVar, W8);
        int size = this.f265q0.size();
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) this.f265q0.get(i9);
            boolean[] zArr = dVar.f207S;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof a) {
                z9 = true;
            }
        }
        if (z9) {
            for (int i10 = 0; i10 < size; i10++) {
                d dVar2 = (d) this.f265q0.get(i10);
                if (dVar2 instanceof a) {
                    a aVar = (a) dVar2;
                    for (int i11 = 0; i11 < aVar.f329r0; i11++) {
                        d dVar3 = aVar.f328q0[i11];
                        if (aVar.f163t0 || dVar3.c()) {
                            int i12 = aVar.f162s0;
                            if (i12 == 0 || i12 == 1) {
                                dVar3.f207S[0] = true;
                            } else if (i12 == 2 || i12 == 3) {
                                dVar3.f207S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f263K0;
        hashSet.clear();
        for (int i13 = 0; i13 < size; i13++) {
            d dVar4 = (d) this.f265q0.get(i13);
            dVar4.getClass();
            boolean z10 = dVar4 instanceof g;
            if (z10 || (dVar4 instanceof h)) {
                if (z10) {
                    hashSet.add(dVar4);
                } else {
                    dVar4.b(cVar, W8);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                g gVar = (g) ((d) it.next());
                int i14 = 0;
                while (true) {
                    if (i14 < gVar.f329r0) {
                        if (hashSet.contains(gVar.f328q0[i14])) {
                            gVar.b(cVar, W8);
                            hashSet.remove(gVar);
                            break;
                        }
                        i14++;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).b(cVar, W8);
                }
                hashSet.clear();
            }
        }
        if (C1894c.f24562q) {
            HashSet hashSet2 = new HashSet();
            for (int i15 = 0; i15 < size; i15++) {
                d dVar5 = (d) this.f265q0.get(i15);
                dVar5.getClass();
                if (!(dVar5 instanceof g) && !(dVar5 instanceof h)) {
                    hashSet2.add(dVar5);
                }
            }
            if (this.f243p0[0] == 2) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            a(this, cVar, hashSet2, i6, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                d dVar6 = (d) it3.next();
                j.b(this, cVar, dVar6);
                dVar6.b(cVar, W8);
            }
        } else {
            for (int i16 = 0; i16 < size; i16++) {
                d dVar7 = (d) this.f265q0.get(i16);
                if (dVar7 instanceof e) {
                    int[] iArr = dVar7.f243p0;
                    int i17 = iArr[0];
                    int i18 = iArr[1];
                    if (i17 == 2) {
                        dVar7.M(1);
                    }
                    if (i18 == 2) {
                        dVar7.N(1);
                    }
                    dVar7.b(cVar, W8);
                    if (i17 == 2) {
                        dVar7.M(i17);
                    }
                    if (i18 == 2) {
                        dVar7.N(i18);
                    }
                } else {
                    j.b(this, cVar, dVar7);
                    if (!(dVar7 instanceof g) && !(dVar7 instanceof h)) {
                        dVar7.b(cVar, W8);
                    }
                }
            }
        }
        if (this.z0 > 0) {
            j.a(this, cVar, (ArrayList) null, 0);
        }
        if (this.f253A0 > 0) {
            j.a(this, cVar, (ArrayList) null, 1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x010c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean T(int r14, boolean r15) {
        /*
            r13 = this;
            C.f r0 = r13.f267s0
            java.lang.Object r1 = r0.f471d
            B.e r1 = (B.e) r1
            r2 = 0
            int r3 = r1.j(r2)
            r4 = 1
            int r5 = r1.j(r4)
            int r6 = r1.r()
            int r7 = r1.s()
            java.io.Serializable r8 = r0.f473f
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            if (r15 == 0) goto L_0x0073
            r9 = 2
            if (r3 == r9) goto L_0x0023
            if (r5 != r9) goto L_0x0073
        L_0x0023:
            java.util.Iterator r10 = r8.iterator()
        L_0x0027:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x003e
            java.lang.Object r11 = r10.next()
            C.p r11 = (C.p) r11
            int r12 = r11.f506f
            if (r12 != r14) goto L_0x0027
            boolean r11 = r11.k()
            if (r11 != 0) goto L_0x0027
            r15 = 0
        L_0x003e:
            if (r14 != 0) goto L_0x005a
            if (r15 == 0) goto L_0x0073
            if (r3 != r9) goto L_0x0073
            r1.M(r4)
            int r15 = r0.d(r1, r2)
            r1.O(r15)
            C.l r15 = r1.f221d
            C.h r15 = r15.f505e
            int r9 = r1.q()
            r15.d(r9)
            goto L_0x0073
        L_0x005a:
            if (r15 == 0) goto L_0x0073
            if (r5 != r9) goto L_0x0073
            r1.N(r4)
            int r15 = r0.d(r1, r4)
            r1.L(r15)
            C.n r15 = r1.f223e
            C.h r15 = r15.f505e
            int r9 = r1.k()
            r15.d(r9)
        L_0x0073:
            int[] r15 = r1.f243p0
            r9 = 4
            if (r14 != 0) goto L_0x0094
            r15 = r15[r2]
            if (r15 == r4) goto L_0x007e
            if (r15 != r9) goto L_0x009b
        L_0x007e:
            int r15 = r1.q()
            int r15 = r15 + r6
            C.l r7 = r1.f221d
            C.g r7 = r7.f509i
            r7.d(r15)
            C.l r7 = r1.f221d
            C.h r7 = r7.f505e
            int r15 = r15 - r6
            r7.d(r15)
        L_0x0092:
            r15 = 1
            goto L_0x00b2
        L_0x0094:
            r15 = r15[r4]
            if (r15 == r4) goto L_0x009d
            if (r15 != r9) goto L_0x009b
            goto L_0x009d
        L_0x009b:
            r15 = 0
            goto L_0x00b2
        L_0x009d:
            int r15 = r1.k()
            int r15 = r15 + r7
            C.n r6 = r1.f223e
            C.g r6 = r6.f509i
            r6.d(r15)
            C.n r6 = r1.f223e
            C.h r6 = r6.f505e
            int r15 = r15 - r7
            r6.d(r15)
            goto L_0x0092
        L_0x00b2:
            r0.g()
            java.util.Iterator r0 = r8.iterator()
        L_0x00b9:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x00d7
            java.lang.Object r6 = r0.next()
            C.p r6 = (C.p) r6
            int r7 = r6.f506f
            if (r7 == r14) goto L_0x00ca
            goto L_0x00b9
        L_0x00ca:
            B.d r7 = r6.f502b
            if (r7 != r1) goto L_0x00d3
            boolean r7 = r6.f507g
            if (r7 != 0) goto L_0x00d3
            goto L_0x00b9
        L_0x00d3:
            r6.e()
            goto L_0x00b9
        L_0x00d7:
            java.util.Iterator r0 = r8.iterator()
        L_0x00db:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x010c
            java.lang.Object r6 = r0.next()
            C.p r6 = (C.p) r6
            int r7 = r6.f506f
            if (r7 == r14) goto L_0x00ec
            goto L_0x00db
        L_0x00ec:
            if (r15 != 0) goto L_0x00f3
            B.d r7 = r6.f502b
            if (r7 != r1) goto L_0x00f3
            goto L_0x00db
        L_0x00f3:
            C.g r7 = r6.f508h
            boolean r7 = r7.j
            if (r7 != 0) goto L_0x00fa
            goto L_0x010d
        L_0x00fa:
            C.g r7 = r6.f509i
            boolean r7 = r7.j
            if (r7 != 0) goto L_0x0101
            goto L_0x010d
        L_0x0101:
            boolean r7 = r6 instanceof C.d
            if (r7 != 0) goto L_0x00db
            C.h r6 = r6.f505e
            boolean r6 = r6.j
            if (r6 != 0) goto L_0x00db
            goto L_0x010d
        L_0x010c:
            r2 = 1
        L_0x010d:
            r1.M(r3)
            r1.N(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: B.e.T(int, boolean):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v2, resolved type: int[]} */
    /* JADX WARNING: type inference failed for: r6v5, types: [boolean] */
    /* JADX WARNING: type inference failed for: r6v12 */
    /* JADX WARNING: type inference failed for: r6v13 */
    /* JADX WARNING: type inference failed for: r5v52, types: [C.b, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02a5, code lost:
        r27 = r0;
        r26 = r3;
        r25 = r7;
        r28 = r8;
        r8 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x0611, code lost:
        r5 = r21;
        r4 = r25;
        r3 = r27;
        r2 = r28;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x05dd  */
    /* JADX WARNING: Removed duplicated region for block: B:358:0x061c  */
    /* JADX WARNING: Removed duplicated region for block: B:364:0x0635  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x063b  */
    /* JADX WARNING: Removed duplicated region for block: B:372:0x0651  */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x066a  */
    /* JADX WARNING: Removed duplicated region for block: B:381:0x066c  */
    /* JADX WARNING: Removed duplicated region for block: B:391:0x068a  */
    /* JADX WARNING: Removed duplicated region for block: B:392:0x068c  */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x0696  */
    /* JADX WARNING: Removed duplicated region for block: B:401:0x06b3  */
    /* JADX WARNING: Removed duplicated region for block: B:433:0x071b A[SYNTHETIC, Splitter:B:433:0x071b] */
    /* JADX WARNING: Removed duplicated region for block: B:440:0x0741 A[SYNTHETIC, Splitter:B:440:0x0741] */
    /* JADX WARNING: Removed duplicated region for block: B:457:0x0774 A[Catch:{ Exception -> 0x0799 }] */
    /* JADX WARNING: Removed duplicated region for block: B:474:0x079d A[Catch:{ Exception -> 0x0791 }] */
    /* JADX WARNING: Removed duplicated region for block: B:482:0x07c2  */
    /* JADX WARNING: Removed duplicated region for block: B:491:0x07ff  */
    /* JADX WARNING: Removed duplicated region for block: B:502:0x0826 A[LOOP:34: B:501:0x0824->B:502:0x0826, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:514:0x088c  */
    /* JADX WARNING: Removed duplicated region for block: B:515:0x0898  */
    /* JADX WARNING: Removed duplicated region for block: B:518:0x08ab  */
    /* JADX WARNING: Removed duplicated region for block: B:519:0x08b4  */
    /* JADX WARNING: Removed duplicated region for block: B:521:0x08b8  */
    /* JADX WARNING: Removed duplicated region for block: B:534:0x08ef  */
    /* JADX WARNING: Removed duplicated region for block: B:536:0x08f3  */
    /* JADX WARNING: Removed duplicated region for block: B:540:0x0900  */
    /* JADX WARNING: Removed duplicated region for block: B:632:0x08f4 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void U() {
        /*
            r31 = this;
            r1 = r31
            r2 = 0
            r1.f213Y = r2
            r1.f214Z = r2
            r1.f257E0 = r2
            r1.f258F0 = r2
            java.util.ArrayList r0 = r1.f265q0
            int r3 = r0.size()
            int r0 = r31.q()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r31.k()
            int r4 = java.lang.Math.max(r2, r4)
            int[] r5 = r1.f243p0
            r6 = 1
            r7 = r5[r6]
            r8 = r5[r2]
            int r9 = r1.f268t0
            B.c r10 = r1.f199J
            B.c r11 = r1.f198I
            if (r9 != 0) goto L_0x0256
            int r9 = r1.f256D0
            boolean r9 = B.j.c(r9, r6)
            if (r9 == 0) goto L_0x0256
            E.f r9 = r1.f269u0
            r14 = r5[r2]
            r15 = r5[r6]
            r31.E()
            java.util.ArrayList r12 = r1.f265q0
            int r13 = r12.size()
        L_0x0047:
            if (r2 >= r13) goto L_0x0055
            java.lang.Object r18 = r12.get(r2)
            B.d r18 = (B.d) r18
            r18.E()
            int r2 = r2 + 1
            goto L_0x0047
        L_0x0055:
            boolean r2 = r1.v0
            if (r14 != r6) goto L_0x0062
            int r14 = r31.q()
            r6 = 0
            r1.J(r6, r14)
            goto L_0x0068
        L_0x0062:
            r6 = 0
            r11.l(r6)
            r1.f213Y = r6
        L_0x0068:
            r6 = 0
            r14 = 0
            r19 = 0
        L_0x006c:
            r20 = 1056964608(0x3f000000, float:0.5)
            if (r6 >= r13) goto L_0x00d7
            java.lang.Object r21 = r12.get(r6)
            r22 = r11
            r11 = r21
            B.d r11 = (B.d) r11
            r21 = r4
            boolean r4 = r11 instanceof B.h
            if (r4 == 0) goto L_0x00be
            B.h r11 = (B.h) r11
            int r4 = r11.f327u0
            r23 = r5
            r5 = 1
            if (r4 != r5) goto L_0x00ce
            int r4 = r11.f324r0
            r5 = -1
            if (r4 == r5) goto L_0x0092
            r11.R(r4)
            goto L_0x00bc
        L_0x0092:
            int r4 = r11.f325s0
            if (r4 == r5) goto L_0x00a7
            boolean r4 = r31.A()
            if (r4 == 0) goto L_0x00a7
            int r4 = r31.q()
            int r5 = r11.f325s0
            int r4 = r4 - r5
            r11.R(r4)
            goto L_0x00bc
        L_0x00a7:
            boolean r4 = r31.A()
            if (r4 == 0) goto L_0x00bc
            float r4 = r11.f323q0
            int r5 = r31.q()
            float r5 = (float) r5
            float r4 = r4 * r5
            float r4 = r4 + r20
            int r4 = (int) r4
            r11.R(r4)
        L_0x00bc:
            r14 = 1
            goto L_0x00ce
        L_0x00be:
            r23 = r5
            boolean r4 = r11 instanceof B.a
            if (r4 == 0) goto L_0x00ce
            B.a r11 = (B.a) r11
            int r4 = r11.U()
            if (r4 != 0) goto L_0x00ce
            r19 = 1
        L_0x00ce:
            int r6 = r6 + 1
            r4 = r21
            r11 = r22
            r5 = r23
            goto L_0x006c
        L_0x00d7:
            r21 = r4
            r23 = r5
            r22 = r11
            if (r14 == 0) goto L_0x00fc
            r4 = 0
        L_0x00e0:
            if (r4 >= r13) goto L_0x00fc
            java.lang.Object r5 = r12.get(r4)
            B.d r5 = (B.d) r5
            boolean r6 = r5 instanceof B.h
            if (r6 == 0) goto L_0x00f8
            B.h r5 = (B.h) r5
            int r6 = r5.f327u0
            r11 = 1
            if (r6 != r11) goto L_0x00f8
            r6 = 0
            C.i.c(r6, r5, r9, r2)
            goto L_0x00f9
        L_0x00f8:
            r6 = 0
        L_0x00f9:
            int r4 = r4 + 1
            goto L_0x00e0
        L_0x00fc:
            r6 = 0
            C.i.c(r6, r1, r9, r2)
            if (r19 == 0) goto L_0x0126
            r4 = 0
        L_0x0103:
            if (r4 >= r13) goto L_0x0126
            java.lang.Object r5 = r12.get(r4)
            B.d r5 = (B.d) r5
            boolean r6 = r5 instanceof B.a
            if (r6 == 0) goto L_0x0122
            B.a r5 = (B.a) r5
            int r6 = r5.U()
            if (r6 != 0) goto L_0x0122
            boolean r6 = r5.T()
            if (r6 == 0) goto L_0x0122
            r6 = 1
            C.i.c(r6, r5, r9, r2)
            goto L_0x0123
        L_0x0122:
            r6 = 1
        L_0x0123:
            int r4 = r4 + 1
            goto L_0x0103
        L_0x0126:
            r6 = 1
            if (r15 != r6) goto L_0x0132
            int r4 = r31.k()
            r5 = 0
            r1.K(r5, r4)
            goto L_0x0138
        L_0x0132:
            r5 = 0
            r10.l(r5)
            r1.f214Z = r5
        L_0x0138:
            r4 = 0
            r5 = 0
            r6 = 0
        L_0x013b:
            if (r4 >= r13) goto L_0x0193
            java.lang.Object r11 = r12.get(r4)
            B.d r11 = (B.d) r11
            boolean r14 = r11 instanceof B.h
            if (r14 == 0) goto L_0x0182
            B.h r11 = (B.h) r11
            int r14 = r11.f327u0
            if (r14 != 0) goto L_0x0190
            int r5 = r11.f324r0
            r14 = -1
            if (r5 == r14) goto L_0x0156
            r11.R(r5)
            goto L_0x0180
        L_0x0156:
            int r5 = r11.f325s0
            if (r5 == r14) goto L_0x016b
            boolean r5 = r31.B()
            if (r5 == 0) goto L_0x016b
            int r5 = r31.k()
            int r14 = r11.f325s0
            int r5 = r5 - r14
            r11.R(r5)
            goto L_0x0180
        L_0x016b:
            boolean r5 = r31.B()
            if (r5 == 0) goto L_0x0180
            float r5 = r11.f323q0
            int r14 = r31.k()
            float r14 = (float) r14
            float r5 = r5 * r14
            float r5 = r5 + r20
            int r5 = (int) r5
            r11.R(r5)
        L_0x0180:
            r5 = 1
            goto L_0x0190
        L_0x0182:
            boolean r14 = r11 instanceof B.a
            if (r14 == 0) goto L_0x0190
            B.a r11 = (B.a) r11
            int r11 = r11.U()
            r14 = 1
            if (r11 != r14) goto L_0x0190
            r6 = 1
        L_0x0190:
            int r4 = r4 + 1
            goto L_0x013b
        L_0x0193:
            if (r5 == 0) goto L_0x01af
            r4 = 0
        L_0x0196:
            if (r4 >= r13) goto L_0x01af
            java.lang.Object r5 = r12.get(r4)
            B.d r5 = (B.d) r5
            boolean r11 = r5 instanceof B.h
            if (r11 == 0) goto L_0x01ac
            B.h r5 = (B.h) r5
            int r11 = r5.f327u0
            if (r11 != 0) goto L_0x01ac
            r11 = 1
            C.i.i(r11, r5, r9)
        L_0x01ac:
            int r4 = r4 + 1
            goto L_0x0196
        L_0x01af:
            r4 = 0
            C.i.i(r4, r1, r9)
            if (r6 == 0) goto L_0x01d7
            r4 = 0
        L_0x01b6:
            if (r4 >= r13) goto L_0x01d7
            java.lang.Object r5 = r12.get(r4)
            B.d r5 = (B.d) r5
            boolean r6 = r5 instanceof B.a
            if (r6 == 0) goto L_0x01d4
            B.a r5 = (B.a) r5
            int r6 = r5.U()
            r11 = 1
            if (r6 != r11) goto L_0x01d4
            boolean r6 = r5.T()
            if (r6 == 0) goto L_0x01d4
            C.i.i(r11, r5, r9)
        L_0x01d4:
            int r4 = r4 + 1
            goto L_0x01b6
        L_0x01d7:
            r4 = 0
        L_0x01d8:
            if (r4 >= r13) goto L_0x0210
            java.lang.Object r5 = r12.get(r4)
            B.d r5 = (B.d) r5
            boolean r6 = r5.z()
            if (r6 == 0) goto L_0x020d
            boolean r6 = C.i.a(r5)
            if (r6 == 0) goto L_0x020d
            C.b r6 = C.i.f489a
            V(r5, r9, r6)
            boolean r6 = r5 instanceof B.h
            if (r6 == 0) goto L_0x0206
            r6 = r5
            B.h r6 = (B.h) r6
            int r6 = r6.f327u0
            if (r6 != 0) goto L_0x0201
            r6 = 0
            C.i.i(r6, r5, r9)
            goto L_0x020d
        L_0x0201:
            r6 = 0
            C.i.c(r6, r5, r9, r2)
            goto L_0x020d
        L_0x0206:
            r6 = 0
            C.i.c(r6, r5, r9, r2)
            C.i.i(r6, r5, r9)
        L_0x020d:
            int r4 = r4 + 1
            goto L_0x01d8
        L_0x0210:
            r2 = 0
        L_0x0211:
            if (r2 >= r3) goto L_0x025c
            java.util.ArrayList r4 = r1.f265q0
            java.lang.Object r4 = r4.get(r2)
            B.d r4 = (B.d) r4
            boolean r5 = r4.z()
            if (r5 == 0) goto L_0x0253
            boolean r5 = r4 instanceof B.h
            if (r5 != 0) goto L_0x0253
            boolean r5 = r4 instanceof B.a
            if (r5 != 0) goto L_0x0253
            boolean r5 = r4 instanceof B.g
            if (r5 != 0) goto L_0x0253
            boolean r5 = r4.f195F
            if (r5 != 0) goto L_0x0253
            r5 = 0
            int r6 = r4.j(r5)
            r5 = 1
            int r9 = r4.j(r5)
            r11 = 3
            if (r6 != r11) goto L_0x0249
            int r6 = r4.f245r
            if (r6 == r5) goto L_0x0249
            if (r9 != r11) goto L_0x0249
            int r6 = r4.f246s
            if (r6 == r5) goto L_0x0249
            goto L_0x0253
        L_0x0249:
            C.b r5 = new C.b
            r5.<init>()
            E.f r6 = r1.f269u0
            V(r4, r6, r5)
        L_0x0253:
            int r2 = r2 + 1
            goto L_0x0211
        L_0x0256:
            r21 = r4
            r23 = r5
            r22 = r11
        L_0x025c:
            z.c r2 = r1.f270w0
            r5 = 2
            if (r3 <= r5) goto L_0x0266
            if (r8 == r5) goto L_0x0275
            if (r7 != r5) goto L_0x0266
            goto L_0x0275
        L_0x0266:
            r26 = r3
            r4 = r7
            r24 = r10
            r5 = r21
            r3 = r0
            r30 = r8
            r8 = r2
            r2 = r30
            goto L_0x0658
        L_0x0275:
            int r9 = r1.f256D0
            r11 = 1024(0x400, float:1.435E-42)
            boolean r9 = B.j.c(r9, r11)
            if (r9 == 0) goto L_0x0266
            E.f r9 = r1.f269u0
            java.util.ArrayList r11 = r1.f265q0
            int r12 = r11.size()
            r13 = 0
        L_0x0288:
            if (r13 >= r12) goto L_0x02bb
            java.lang.Object r14 = r11.get(r13)
            B.d r14 = (B.d) r14
            r15 = 0
            r6 = r23[r15]
            r18 = 1
            r5 = r23[r18]
            int[] r4 = r14.f243p0
            r24 = r10
            r10 = r4[r15]
            r4 = r4[r18]
            boolean r4 = C.i.h(r6, r5, r10, r4)
            if (r4 != 0) goto L_0x02b0
        L_0x02a5:
            r27 = r0
            r26 = r3
            r25 = r7
            r28 = r8
            r8 = r2
            goto L_0x0611
        L_0x02b0:
            boolean r4 = r14 instanceof B.g
            if (r4 == 0) goto L_0x02b5
            goto L_0x02a5
        L_0x02b5:
            int r13 = r13 + 1
            r10 = r24
            r5 = 2
            goto L_0x0288
        L_0x02bb:
            r24 = r10
            r4 = 0
            r5 = 0
            r6 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x02c4:
            if (r4 >= r12) goto L_0x03a5
            java.lang.Object r25 = r11.get(r4)
            r26 = r3
            r3 = r25
            B.d r3 = (B.d) r3
            r25 = r7
            r17 = 0
            r7 = r23[r17]
            r27 = r0
            r18 = 1
            r0 = r23[r18]
            r28 = r8
            int[] r8 = r3.f243p0
            r29 = r2
            r2 = r8[r17]
            r8 = r8[r18]
            boolean r0 = C.i.h(r7, r0, r2, r8)
            if (r0 != 0) goto L_0x02f1
            C.b r0 = r1.f264L0
            V(r3, r9, r0)
        L_0x02f1:
            boolean r0 = r3 instanceof B.h
            if (r0 == 0) goto L_0x0315
            r2 = r3
            B.h r2 = (B.h) r2
            int r7 = r2.f327u0
            if (r7 != 0) goto L_0x0306
            if (r10 != 0) goto L_0x0303
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x0303:
            r10.add(r2)
        L_0x0306:
            int r7 = r2.f327u0
            r8 = 1
            if (r7 != r8) goto L_0x0315
            if (r5 != 0) goto L_0x0312
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0312:
            r5.add(r2)
        L_0x0315:
            boolean r2 = r3 instanceof B.i
            if (r2 == 0) goto L_0x0359
            boolean r2 = r3 instanceof B.a
            if (r2 == 0) goto L_0x0342
            r2 = r3
            B.a r2 = (B.a) r2
            int r7 = r2.U()
            if (r7 != 0) goto L_0x0330
            if (r6 != 0) goto L_0x032d
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x032d:
            r6.add(r2)
        L_0x0330:
            int r7 = r2.U()
            r8 = 1
            if (r7 != r8) goto L_0x0359
            if (r13 != 0) goto L_0x033e
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
        L_0x033e:
            r13.add(r2)
            goto L_0x0359
        L_0x0342:
            r2 = r3
            B.i r2 = (B.i) r2
            if (r6 != 0) goto L_0x034c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x034c:
            r6.add(r2)
            if (r13 != 0) goto L_0x0356
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
        L_0x0356:
            r13.add(r2)
        L_0x0359:
            B.c r2 = r3.f198I
            B.c r2 = r2.f186f
            if (r2 != 0) goto L_0x0375
            B.c r2 = r3.f200K
            B.c r2 = r2.f186f
            if (r2 != 0) goto L_0x0375
            if (r0 != 0) goto L_0x0375
            boolean r2 = r3 instanceof B.a
            if (r2 != 0) goto L_0x0375
            if (r14 != 0) goto L_0x0372
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
        L_0x0372:
            r14.add(r3)
        L_0x0375:
            B.c r2 = r3.f199J
            B.c r2 = r2.f186f
            if (r2 != 0) goto L_0x0397
            B.c r2 = r3.f201L
            B.c r2 = r2.f186f
            if (r2 != 0) goto L_0x0397
            B.c r2 = r3.f202M
            B.c r2 = r2.f186f
            if (r2 != 0) goto L_0x0397
            if (r0 != 0) goto L_0x0397
            boolean r0 = r3 instanceof B.a
            if (r0 != 0) goto L_0x0397
            if (r15 != 0) goto L_0x0394
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
        L_0x0394:
            r15.add(r3)
        L_0x0397:
            int r4 = r4 + 1
            r7 = r25
            r3 = r26
            r0 = r27
            r8 = r28
            r2 = r29
            goto L_0x02c4
        L_0x03a5:
            r27 = r0
            r29 = r2
            r26 = r3
            r25 = r7
            r28 = r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r5 == 0) goto L_0x03cc
            java.util.Iterator r2 = r5.iterator()
        L_0x03ba:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x03cc
            java.lang.Object r3 = r2.next()
            B.h r3 = (B.h) r3
            r4 = 0
            r5 = 0
            C.i.b(r3, r4, r0, r5)
            goto L_0x03ba
        L_0x03cc:
            r4 = 0
            r5 = 0
            if (r6 == 0) goto L_0x03ed
            java.util.Iterator r2 = r6.iterator()
        L_0x03d4:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x03ed
            java.lang.Object r3 = r2.next()
            B.i r3 = (B.i) r3
            C.o r6 = C.i.b(r3, r4, r0, r5)
            r3.R(r4, r6, r0)
            r6.a(r0)
            r4 = 0
            r5 = 0
            goto L_0x03d4
        L_0x03ed:
            r2 = 2
            B.c r3 = r1.i(r2)
            java.util.HashSet r2 = r3.f181a
            if (r2 == 0) goto L_0x040e
            java.util.Iterator r2 = r2.iterator()
        L_0x03fa:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x040e
            java.lang.Object r3 = r2.next()
            B.c r3 = (B.c) r3
            B.d r3 = r3.f184d
            r4 = 0
            r5 = 0
            C.i.b(r3, r4, r0, r5)
            goto L_0x03fa
        L_0x040e:
            r2 = 4
            B.c r2 = r1.i(r2)
            java.util.HashSet r2 = r2.f181a
            if (r2 == 0) goto L_0x042f
            java.util.Iterator r2 = r2.iterator()
        L_0x041b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x042f
            java.lang.Object r3 = r2.next()
            B.c r3 = (B.c) r3
            B.d r3 = r3.f184d
            r4 = 0
            r5 = 0
            C.i.b(r3, r4, r0, r5)
            goto L_0x041b
        L_0x042f:
            r2 = 7
            B.c r3 = r1.i(r2)
            java.util.HashSet r3 = r3.f181a
            if (r3 == 0) goto L_0x0450
            java.util.Iterator r3 = r3.iterator()
        L_0x043c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0450
            java.lang.Object r4 = r3.next()
            B.c r4 = (B.c) r4
            B.d r4 = r4.f184d
            r5 = 0
            r6 = 0
            C.i.b(r4, r5, r0, r6)
            goto L_0x043c
        L_0x0450:
            r5 = 0
            r6 = 0
            if (r14 == 0) goto L_0x0468
            java.util.Iterator r3 = r14.iterator()
        L_0x0458:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0468
            java.lang.Object r4 = r3.next()
            B.d r4 = (B.d) r4
            C.i.b(r4, r5, r0, r6)
            goto L_0x0458
        L_0x0468:
            if (r10 == 0) goto L_0x047f
            java.util.Iterator r3 = r10.iterator()
        L_0x046e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x047f
            java.lang.Object r4 = r3.next()
            B.h r4 = (B.h) r4
            r5 = 1
            C.i.b(r4, r5, r0, r6)
            goto L_0x046e
        L_0x047f:
            r5 = 1
            if (r13 == 0) goto L_0x049f
            java.util.Iterator r3 = r13.iterator()
        L_0x0486:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x049f
            java.lang.Object r4 = r3.next()
            B.i r4 = (B.i) r4
            C.o r7 = C.i.b(r4, r5, r0, r6)
            r4.R(r5, r7, r0)
            r7.a(r0)
            r5 = 1
            r6 = 0
            goto L_0x0486
        L_0x049f:
            r3 = 3
            B.c r4 = r1.i(r3)
            java.util.HashSet r3 = r4.f181a
            if (r3 == 0) goto L_0x04c0
            java.util.Iterator r3 = r3.iterator()
        L_0x04ac:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04c0
            java.lang.Object r4 = r3.next()
            B.c r4 = (B.c) r4
            B.d r4 = r4.f184d
            r5 = 1
            r6 = 0
            C.i.b(r4, r5, r0, r6)
            goto L_0x04ac
        L_0x04c0:
            r3 = 6
            B.c r3 = r1.i(r3)
            java.util.HashSet r3 = r3.f181a
            if (r3 == 0) goto L_0x04e1
            java.util.Iterator r3 = r3.iterator()
        L_0x04cd:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04e1
            java.lang.Object r4 = r3.next()
            B.c r4 = (B.c) r4
            B.d r4 = r4.f184d
            r5 = 1
            r6 = 0
            C.i.b(r4, r5, r0, r6)
            goto L_0x04cd
        L_0x04e1:
            r3 = 5
            B.c r4 = r1.i(r3)
            java.util.HashSet r3 = r4.f181a
            if (r3 == 0) goto L_0x0502
            java.util.Iterator r3 = r3.iterator()
        L_0x04ee:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0502
            java.lang.Object r4 = r3.next()
            B.c r4 = (B.c) r4
            B.d r4 = r4.f184d
            r5 = 1
            r6 = 0
            C.i.b(r4, r5, r0, r6)
            goto L_0x04ee
        L_0x0502:
            B.c r2 = r1.i(r2)
            java.util.HashSet r2 = r2.f181a
            if (r2 == 0) goto L_0x0522
            java.util.Iterator r2 = r2.iterator()
        L_0x050e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0522
            java.lang.Object r3 = r2.next()
            B.c r3 = (B.c) r3
            B.d r3 = r3.f184d
            r4 = 1
            r5 = 0
            C.i.b(r3, r4, r0, r5)
            goto L_0x050e
        L_0x0522:
            r4 = 1
            r5 = 0
            if (r15 == 0) goto L_0x053a
            java.util.Iterator r2 = r15.iterator()
        L_0x052a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x053a
            java.lang.Object r3 = r2.next()
            B.d r3 = (B.d) r3
            C.i.b(r3, r4, r0, r5)
            goto L_0x052a
        L_0x053a:
            r2 = 0
        L_0x053b:
            if (r2 >= r12) goto L_0x0591
            java.lang.Object r3 = r11.get(r2)
            B.d r3 = (B.d) r3
            int[] r4 = r3.f243p0
            r5 = 0
            r6 = r4[r5]
            r5 = 3
            if (r6 != r5) goto L_0x058e
            r6 = 1
            r4 = r4[r6]
            if (r4 != r5) goto L_0x058e
            int r4 = r3.f239n0
            int r6 = r0.size()
            r7 = 0
        L_0x0557:
            if (r7 >= r6) goto L_0x0567
            java.lang.Object r8 = r0.get(r7)
            C.o r8 = (C.o) r8
            int r9 = r8.f497b
            if (r4 != r9) goto L_0x0564
            goto L_0x0568
        L_0x0564:
            int r7 = r7 + 1
            goto L_0x0557
        L_0x0567:
            r8 = 0
        L_0x0568:
            int r3 = r3.f241o0
            int r4 = r0.size()
            r6 = 0
        L_0x056f:
            if (r6 >= r4) goto L_0x057f
            java.lang.Object r7 = r0.get(r6)
            C.o r7 = (C.o) r7
            int r9 = r7.f497b
            if (r3 != r9) goto L_0x057c
            goto L_0x0580
        L_0x057c:
            int r6 = r6 + 1
            goto L_0x056f
        L_0x057f:
            r7 = 0
        L_0x0580:
            if (r8 == 0) goto L_0x058e
            if (r7 == 0) goto L_0x058e
            r3 = 0
            r8.c(r3, r7)
            r3 = 2
            r7.f498c = r3
            r0.remove(r8)
        L_0x058e:
            int r2 = r2 + 1
            goto L_0x053b
        L_0x0591:
            int r2 = r0.size()
            r3 = 1
            if (r2 > r3) goto L_0x059c
            r8 = r29
            goto L_0x0611
        L_0x059c:
            r2 = 0
            r3 = r23[r2]
            r2 = 2
            if (r3 != r2) goto L_0x05d4
            java.util.Iterator r2 = r0.iterator()
            r3 = 0
            r4 = 0
        L_0x05a8:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x05c8
            java.lang.Object r5 = r2.next()
            C.o r5 = (C.o) r5
            int r6 = r5.f498c
            r7 = 1
            if (r6 != r7) goto L_0x05ba
            goto L_0x05a8
        L_0x05ba:
            r8 = r29
            r6 = 0
            int r9 = r5.b(r8, r6)
            if (r9 <= r3) goto L_0x05c5
            r4 = r5
            r3 = r9
        L_0x05c5:
            r29 = r8
            goto L_0x05a8
        L_0x05c8:
            r8 = r29
            r7 = 1
            if (r4 == 0) goto L_0x05d7
            r1.M(r7)
            r1.O(r3)
            goto L_0x05d8
        L_0x05d4:
            r8 = r29
            r7 = 1
        L_0x05d7:
            r4 = 0
        L_0x05d8:
            r2 = r23[r7]
            r3 = 2
            if (r2 != r3) goto L_0x0608
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r3 = 0
        L_0x05e3:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x05fe
            java.lang.Object r5 = r0.next()
            C.o r5 = (C.o) r5
            int r6 = r5.f498c
            if (r6 != 0) goto L_0x05f4
            goto L_0x05e3
        L_0x05f4:
            r6 = 1
            int r7 = r5.b(r8, r6)
            if (r7 <= r2) goto L_0x05e3
            r3 = r5
            r2 = r7
            goto L_0x05e3
        L_0x05fe:
            r6 = 1
            if (r3 == 0) goto L_0x0608
            r1.N(r6)
            r1.L(r2)
            goto L_0x0609
        L_0x0608:
            r3 = 0
        L_0x0609:
            if (r4 != 0) goto L_0x060d
            if (r3 == 0) goto L_0x0611
        L_0x060d:
            r2 = r28
            r3 = 2
            goto L_0x061a
        L_0x0611:
            r5 = r21
            r4 = r25
            r3 = r27
            r2 = r28
            goto L_0x0658
        L_0x061a:
            if (r2 != r3) goto L_0x0635
            int r0 = r31.q()
            r3 = r27
            if (r3 >= r0) goto L_0x062d
            if (r3 <= 0) goto L_0x062d
            r1.O(r3)
            r4 = 1
            r1.f257E0 = r4
            goto L_0x0637
        L_0x062d:
            int r0 = r31.q()
        L_0x0631:
            r4 = r25
            r3 = 2
            goto L_0x0639
        L_0x0635:
            r3 = r27
        L_0x0637:
            r0 = r3
            goto L_0x0631
        L_0x0639:
            if (r4 != r3) goto L_0x0651
            int r3 = r31.k()
            r5 = r21
            if (r5 >= r3) goto L_0x064c
            if (r5 <= 0) goto L_0x064c
            r1.L(r5)
            r3 = 1
            r1.f258F0 = r3
            goto L_0x0653
        L_0x064c:
            int r3 = r31.k()
            goto L_0x0654
        L_0x0651:
            r5 = r21
        L_0x0653:
            r3 = r5
        L_0x0654:
            r5 = r3
            r3 = r0
            r0 = 1
            goto L_0x0659
        L_0x0658:
            r0 = 0
        L_0x0659:
            r6 = 64
            boolean r7 = r1.W(r6)
            if (r7 != 0) goto L_0x066c
            r7 = 128(0x80, float:1.794E-43)
            boolean r7 = r1.W(r7)
            if (r7 == 0) goto L_0x066a
            goto L_0x066c
        L_0x066a:
            r7 = 0
            goto L_0x066d
        L_0x066c:
            r7 = 1
        L_0x066d:
            r8.getClass()
            r9 = 0
            r8.f24570h = r9
            int r10 = r1.f256D0
            if (r10 == 0) goto L_0x067d
            if (r7 == 0) goto L_0x067d
            r7 = 1
            r8.f24570h = r7
            goto L_0x067e
        L_0x067d:
            r7 = 1
        L_0x067e:
            java.util.ArrayList r10 = r1.f265q0
            r11 = r23[r9]
            r12 = 2
            if (r11 == r12) goto L_0x068c
            r11 = r23[r7]
            if (r11 != r12) goto L_0x068a
            goto L_0x068c
        L_0x068a:
            r7 = 0
            goto L_0x068d
        L_0x068c:
            r7 = 1
        L_0x068d:
            r1.z0 = r9
            r1.f253A0 = r9
            r11 = r26
            r9 = 0
        L_0x0694:
            if (r9 >= r11) goto L_0x06aa
            java.util.ArrayList r12 = r1.f265q0
            java.lang.Object r12 = r12.get(r9)
            B.d r12 = (B.d) r12
            boolean r13 = r12 instanceof B.e
            if (r13 == 0) goto L_0x06a7
            B.e r12 = (B.e) r12
            r12.U()
        L_0x06a7:
            int r9 = r9 + 1
            goto L_0x0694
        L_0x06aa:
            boolean r9 = r1.W(r6)
            r12 = r0
            r0 = 0
            r13 = 1
        L_0x06b1:
            if (r13 == 0) goto L_0x08fa
            r14 = 1
            int r15 = r0 + 1
            r8.t()     // Catch:{ Exception -> 0x06d2 }
            r14 = 0
            r1.z0 = r14     // Catch:{ Exception -> 0x06d2 }
            r1.f253A0 = r14     // Catch:{ Exception -> 0x06d2 }
            r1.g(r8)     // Catch:{ Exception -> 0x06d2 }
            r0 = 0
        L_0x06c2:
            if (r0 >= r11) goto L_0x06d9
            java.util.ArrayList r14 = r1.f265q0     // Catch:{ Exception -> 0x06d2 }
            java.lang.Object r14 = r14.get(r0)     // Catch:{ Exception -> 0x06d2 }
            B.d r14 = (B.d) r14     // Catch:{ Exception -> 0x06d2 }
            r14.g(r8)     // Catch:{ Exception -> 0x06d2 }
            int r0 = r0 + 1
            goto L_0x06c2
        L_0x06d2:
            r0 = move-exception
            r21 = r12
            r6 = 0
        L_0x06d6:
            r14 = 5
            goto L_0x07a8
        L_0x06d9:
            r1.S(r8)     // Catch:{ Exception -> 0x06d2 }
            java.lang.ref.WeakReference r0 = r1.f259G0     // Catch:{ Exception -> 0x07a4 }
            if (r0 == 0) goto L_0x0715
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0711 }
            if (r0 == 0) goto L_0x0715
            java.lang.ref.WeakReference r0 = r1.f259G0     // Catch:{ Exception -> 0x0711 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0711 }
            B.c r0 = (B.c) r0     // Catch:{ Exception -> 0x0711 }
            r14 = r24
            z.f r13 = r8.k(r14)     // Catch:{ Exception -> 0x070b }
            z.c r6 = r1.f270w0     // Catch:{ Exception -> 0x070b }
            z.f r0 = r6.k(r0)     // Catch:{ Exception -> 0x070b }
            r21 = r12
            r24 = r14
            r12 = 5
            r14 = 0
            r6.f(r0, r13, r14, r12)     // Catch:{ Exception -> 0x0707 }
            r6 = 0
            r1.f259G0 = r6     // Catch:{ Exception -> 0x0707 }
            goto L_0x0717
        L_0x0707:
            r0 = move-exception
        L_0x0708:
            r6 = 0
            r13 = 1
            goto L_0x06d6
        L_0x070b:
            r0 = move-exception
            r21 = r12
            r24 = r14
            goto L_0x0708
        L_0x0711:
            r0 = move-exception
            r21 = r12
            goto L_0x0708
        L_0x0715:
            r21 = r12
        L_0x0717:
            java.lang.ref.WeakReference r0 = r1.f261I0     // Catch:{ Exception -> 0x0799 }
            if (r0 == 0) goto L_0x073d
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0707 }
            if (r0 == 0) goto L_0x073d
            java.lang.ref.WeakReference r0 = r1.f261I0     // Catch:{ Exception -> 0x0707 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0707 }
            B.c r0 = (B.c) r0     // Catch:{ Exception -> 0x0707 }
            B.c r6 = r1.f201L     // Catch:{ Exception -> 0x0707 }
            z.f r6 = r8.k(r6)     // Catch:{ Exception -> 0x0707 }
            z.c r12 = r1.f270w0     // Catch:{ Exception -> 0x0707 }
            z.f r0 = r12.k(r0)     // Catch:{ Exception -> 0x0707 }
            r13 = 0
            r14 = 5
            r12.f(r6, r0, r13, r14)     // Catch:{ Exception -> 0x0707 }
            r6 = 0
            r1.f261I0 = r6     // Catch:{ Exception -> 0x0707 }
        L_0x073d:
            java.lang.ref.WeakReference r0 = r1.f260H0     // Catch:{ Exception -> 0x0799 }
            if (r0 == 0) goto L_0x076a
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0707 }
            if (r0 == 0) goto L_0x076a
            java.lang.ref.WeakReference r0 = r1.f260H0     // Catch:{ Exception -> 0x0707 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0707 }
            B.c r0 = (B.c) r0     // Catch:{ Exception -> 0x0707 }
            r6 = r22
            z.f r12 = r8.k(r6)     // Catch:{ Exception -> 0x0766 }
            z.c r13 = r1.f270w0     // Catch:{ Exception -> 0x0766 }
            z.f r0 = r13.k(r0)     // Catch:{ Exception -> 0x0766 }
            r22 = r6
            r6 = 5
            r14 = 0
            r13.f(r0, r12, r14, r6)     // Catch:{ Exception -> 0x0707 }
            r6 = 0
            r1.f260H0 = r6     // Catch:{ Exception -> 0x0707 }
            goto L_0x076a
        L_0x0766:
            r0 = move-exception
            r22 = r6
            goto L_0x0708
        L_0x076a:
            java.lang.ref.WeakReference r0 = r1.f262J0     // Catch:{ Exception -> 0x0799 }
            if (r0 == 0) goto L_0x079d
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0799 }
            if (r0 == 0) goto L_0x079d
            java.lang.ref.WeakReference r0 = r1.f262J0     // Catch:{ Exception -> 0x0799 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0799 }
            B.c r0 = (B.c) r0     // Catch:{ Exception -> 0x0799 }
            B.c r6 = r1.f200K     // Catch:{ Exception -> 0x0799 }
            z.f r6 = r8.k(r6)     // Catch:{ Exception -> 0x0799 }
            z.c r12 = r1.f270w0     // Catch:{ Exception -> 0x0797 }
            z.f r0 = r12.k(r0)     // Catch:{ Exception -> 0x0797 }
            r13 = 0
            r14 = 5
            r12.f(r6, r0, r13, r14)     // Catch:{ Exception -> 0x0794 }
            r6 = 0
            r1.f262J0 = r6     // Catch:{ Exception -> 0x0791 }
            goto L_0x079f
        L_0x0791:
            r0 = move-exception
        L_0x0792:
            r13 = 1
            goto L_0x07a8
        L_0x0794:
            r0 = move-exception
            r6 = 0
            goto L_0x0792
        L_0x0797:
            r0 = move-exception
            goto L_0x079a
        L_0x0799:
            r0 = move-exception
        L_0x079a:
            r6 = 0
            r14 = 5
            goto L_0x0792
        L_0x079d:
            r6 = 0
            r14 = 5
        L_0x079f:
            r8.p()     // Catch:{ Exception -> 0x0791 }
            r13 = 1
            goto L_0x07be
        L_0x07a4:
            r0 = move-exception
            r21 = r12
            goto L_0x079a
        L_0x07a8:
            r0.printStackTrace()
            java.io.PrintStream r12 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r14 = "EXCEPTION : "
            r6.<init>(r14)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r12.println(r0)
        L_0x07be:
            boolean[] r0 = B.j.f330a
            if (r13 == 0) goto L_0x07ff
            r6 = 0
            r12 = 2
            r0[r12] = r6
            r6 = 64
            boolean r12 = r1.W(r6)
            r1.Q(r8, r12)
            java.util.ArrayList r13 = r1.f265q0
            int r13 = r13.size()
            r14 = 0
            r16 = 0
        L_0x07d8:
            if (r14 >= r13) goto L_0x07fd
            java.util.ArrayList r6 = r1.f265q0
            java.lang.Object r6 = r6.get(r14)
            B.d r6 = (B.d) r6
            r6.Q(r8, r12)
            r26 = r12
            int r12 = r6.f227h
            r27 = r13
            r13 = -1
            if (r12 != r13) goto L_0x07f2
            int r6 = r6.f229i
            if (r6 == r13) goto L_0x07f4
        L_0x07f2:
            r16 = 1
        L_0x07f4:
            int r14 = r14 + 1
            r12 = r26
            r13 = r27
            r6 = 64
            goto L_0x07d8
        L_0x07fd:
            r13 = -1
            goto L_0x0816
        L_0x07ff:
            r13 = -1
            r1.Q(r8, r9)
            r6 = 0
        L_0x0804:
            if (r6 >= r11) goto L_0x0814
            java.util.ArrayList r12 = r1.f265q0
            java.lang.Object r12 = r12.get(r6)
            B.d r12 = (B.d) r12
            r12.Q(r8, r9)
            int r6 = r6 + 1
            goto L_0x0804
        L_0x0814:
            r16 = 0
        L_0x0816:
            r6 = 8
            if (r7 == 0) goto L_0x087c
            if (r15 >= r6) goto L_0x087c
            r12 = 2
            boolean r0 = r0[r12]
            if (r0 == 0) goto L_0x087c
            r0 = 0
            r12 = 0
            r14 = 0
        L_0x0824:
            if (r0 >= r11) goto L_0x084b
            java.util.ArrayList r13 = r1.f265q0
            java.lang.Object r13 = r13.get(r0)
            B.d r13 = (B.d) r13
            int r6 = r13.f213Y
            int r27 = r13.q()
            int r6 = r27 + r6
            int r12 = java.lang.Math.max(r12, r6)
            int r6 = r13.f214Z
            int r13 = r13.k()
            int r13 = r13 + r6
            int r14 = java.lang.Math.max(r14, r13)
            int r0 = r0 + 1
            r6 = 8
            r13 = -1
            goto L_0x0824
        L_0x084b:
            int r0 = r1.f218b0
            int r0 = java.lang.Math.max(r0, r12)
            int r6 = r1.f220c0
            int r6 = java.lang.Math.max(r6, r14)
            r12 = 2
            if (r2 != r12) goto L_0x086a
            int r13 = r31.q()
            if (r13 >= r0) goto L_0x086a
            r1.O(r0)
            r13 = 0
            r23[r13] = r12
            r16 = 1
            r21 = 1
        L_0x086a:
            if (r4 != r12) goto L_0x087c
            int r0 = r31.k()
            if (r0 >= r6) goto L_0x087c
            r1.L(r6)
            r6 = 1
            r23[r6] = r12
            r16 = 1
            r21 = 1
        L_0x087c:
            int r0 = r1.f218b0
            int r6 = r31.q()
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r31.q()
            if (r0 <= r6) goto L_0x0898
            r1.O(r0)
            r6 = 1
            r12 = 0
            r23[r12] = r6
            r16 = 1
            r18 = 1
            goto L_0x089b
        L_0x0898:
            r6 = 1
            r18 = r21
        L_0x089b:
            int r0 = r1.f220c0
            int r12 = r31.k()
            int r0 = java.lang.Math.max(r0, r12)
            int r12 = r31.k()
            if (r0 <= r12) goto L_0x08b4
            r1.L(r0)
            r23[r6] = r6
            r0 = 1
            r16 = 1
            goto L_0x08b6
        L_0x08b4:
            r0 = r18
        L_0x08b6:
            if (r0 != 0) goto L_0x08ef
            r12 = 0
            r13 = r23[r12]
            r14 = 2
            if (r13 != r14) goto L_0x08d0
            if (r3 <= 0) goto L_0x08d0
            int r13 = r31.q()
            if (r13 <= r3) goto L_0x08d0
            r1.f257E0 = r6
            r23[r12] = r6
            r1.O(r3)
            r0 = 1
            r16 = 1
        L_0x08d0:
            r12 = r23[r6]
            r13 = 2
            if (r12 != r13) goto L_0x08e9
            if (r5 <= 0) goto L_0x08e9
            int r12 = r31.k()
            if (r12 <= r5) goto L_0x08e9
            r1.f258F0 = r6
            r23[r6] = r6
            r1.L(r5)
            r0 = 8
            r6 = 1
            r12 = 1
            goto L_0x08f1
        L_0x08e9:
            r12 = r0
            r6 = r16
            r0 = 8
            goto L_0x08f1
        L_0x08ef:
            r13 = 2
            goto L_0x08e9
        L_0x08f1:
            if (r15 <= r0) goto L_0x08f4
            r6 = 0
        L_0x08f4:
            r13 = r6
            r0 = r15
            r6 = 64
            goto L_0x06b1
        L_0x08fa:
            r21 = r12
            r1.f265q0 = r10
            if (r21 == 0) goto L_0x0906
            r3 = 0
            r23[r3] = r2
            r2 = 1
            r23[r2] = r4
        L_0x0906:
            g6.V r0 = r8.f24574m
            r1.F(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.e.U():void");
    }

    public final boolean W(int i6) {
        if ((this.f256D0 & i6) == i6) {
            return true;
        }
        return false;
    }

    public final void n(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f209U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f210V);
        sb.append("\n");
        Iterator it = this.f265q0.iterator();
        while (it.hasNext()) {
            ((d) it.next()).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
