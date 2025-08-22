package z;

import U.c;
import com.facebook.stetho.websocket.CloseCodes;
import g6.V;
import io.sentry.C1219j1;
import java.util.Arrays;

/* renamed from: z.c  reason: case insensitive filesystem */
public final class C1894c {

    /* renamed from: q  reason: collision with root package name */
    public static boolean f24562q = false;

    /* renamed from: a  reason: collision with root package name */
    public int f24563a = CloseCodes.NORMAL_CLOSURE;

    /* renamed from: b  reason: collision with root package name */
    public boolean f24564b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f24565c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final d f24566d;

    /* renamed from: e  reason: collision with root package name */
    public int f24567e = 32;

    /* renamed from: f  reason: collision with root package name */
    public int f24568f = 32;

    /* renamed from: g  reason: collision with root package name */
    public C1893b[] f24569g = new C1893b[32];

    /* renamed from: h  reason: collision with root package name */
    public boolean f24570h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean[] f24571i = new boolean[32];
    public int j = 1;

    /* renamed from: k  reason: collision with root package name */
    public int f24572k = 0;

    /* renamed from: l  reason: collision with root package name */
    public int f24573l = 32;

    /* renamed from: m  reason: collision with root package name */
    public final V f24574m;

    /* renamed from: n  reason: collision with root package name */
    public f[] f24575n = new f[CloseCodes.NORMAL_CLOSURE];

    /* renamed from: o  reason: collision with root package name */
    public int f24576o = 0;

    /* renamed from: p  reason: collision with root package name */
    public C1893b f24577p;

    /* JADX WARNING: type inference failed for: r2v2, types: [z.d, java.lang.Object, z.b] */
    public C1894c() {
        s();
        V v9 = new V(17, false);
        v9.f16482b = new c();
        v9.f16483c = new c();
        v9.f16484d = new f[32];
        this.f24574m = v9;
        ? bVar = new C1893b(v9);
        bVar.f24578f = new f[128];
        bVar.f24579g = new f[128];
        bVar.f24580h = 0;
        bVar.f24581i = new C1219j1((Object) bVar, 27);
        this.f24566d = bVar;
        this.f24577p = new C1893b(v9);
    }

    public static int n(Object obj) {
        f fVar = ((B.c) obj).f189i;
        if (fVar != null) {
            return (int) (fVar.f24587e + 0.5f);
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: z.f} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z.f a(int r6) {
        /*
            r5 = this;
            g6.V r0 = r5.f24574m
            java.lang.Object r0 = r0.f16483c
            U.c r0 = (U.c) r0
            int r1 = r0.f5515b
            r2 = 0
            if (r1 <= 0) goto L_0x0016
            int r1 = r1 + -1
            java.lang.Object[] r3 = r0.f5514a
            r4 = r3[r1]
            r3[r1] = r2
            r0.f5515b = r1
            r2 = r4
        L_0x0016:
            z.f r2 = (z.f) r2
            if (r2 != 0) goto L_0x0022
            z.f r2 = new z.f
            r2.<init>(r6)
            r2.f24593l = r6
            goto L_0x0027
        L_0x0022:
            r2.c()
            r2.f24593l = r6
        L_0x0027:
            int r6 = r5.f24576o
            int r0 = r5.f24563a
            if (r6 < r0) goto L_0x003b
            int r0 = r0 * 2
            r5.f24563a = r0
            z.f[] r6 = r5.f24575n
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            z.f[] r6 = (z.f[]) r6
            r5.f24575n = r6
        L_0x003b:
            z.f[] r6 = r5.f24575n
            int r0 = r5.f24576o
            int r1 = r0 + 1
            r5.f24576o = r1
            r6[r0] = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C1894c.a(int):z.f");
    }

    public final void b(f fVar, f fVar2, int i6, float f9, f fVar3, f fVar4, int i9, int i10) {
        C1893b l5 = l();
        if (fVar2 == fVar3) {
            l5.f24560d.g(fVar, 1.0f);
            l5.f24560d.g(fVar4, 1.0f);
            l5.f24560d.g(fVar2, -2.0f);
        } else if (f9 == 0.5f) {
            l5.f24560d.g(fVar, 1.0f);
            l5.f24560d.g(fVar2, -1.0f);
            l5.f24560d.g(fVar3, -1.0f);
            l5.f24560d.g(fVar4, 1.0f);
            if (i6 > 0 || i9 > 0) {
                l5.f24558b = (float) ((-i6) + i9);
            }
        } else if (f9 <= 0.0f) {
            l5.f24560d.g(fVar, -1.0f);
            l5.f24560d.g(fVar2, 1.0f);
            l5.f24558b = (float) i6;
        } else if (f9 >= 1.0f) {
            l5.f24560d.g(fVar4, -1.0f);
            l5.f24560d.g(fVar3, 1.0f);
            l5.f24558b = (float) (-i9);
        } else {
            float f10 = 1.0f - f9;
            l5.f24560d.g(fVar, f10 * 1.0f);
            l5.f24560d.g(fVar2, f10 * -1.0f);
            l5.f24560d.g(fVar3, -1.0f * f9);
            l5.f24560d.g(fVar4, 1.0f * f9);
            if (i6 > 0 || i9 > 0) {
                l5.f24558b = (((float) i9) * f9) + (((float) (-i6)) * f10);
            }
        }
        if (i10 != 8) {
            l5.a(this, i10);
        }
        c(l5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00d2, code lost:
        if (r4.f24592k <= 1) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00d6, code lost:
        r12 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e0, code lost:
        if (r4.f24592k <= 1) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00f7, code lost:
        if (r4.f24592k <= 1) goto L_0x00f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00fb, code lost:
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0105, code lost:
        if (r4.f24592k <= 1) goto L_0x00f9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:147:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(z.C1893b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r0.f24572k
            r3 = 1
            int r2 = r2 + r3
            int r4 = r0.f24573l
            if (r2 >= r4) goto L_0x0013
            int r2 = r0.j
            int r2 = r2 + r3
            int r4 = r0.f24568f
            if (r2 < r4) goto L_0x0016
        L_0x0013:
            r16.o()
        L_0x0016:
            boolean r2 = r1.f24561e
            if (r2 != 0) goto L_0x01c4
            z.b[] r2 = r0.f24569g
            int r2 = r2.length
            r5 = -1
            if (r2 != 0) goto L_0x0021
            goto L_0x007d
        L_0x0021:
            r2 = 0
        L_0x0022:
            if (r2 != 0) goto L_0x006d
            z.a r6 = r1.f24560d
            int r6 = r6.d()
            r7 = 0
        L_0x002b:
            java.util.ArrayList r8 = r1.f24559c
            if (r7 >= r6) goto L_0x0044
            z.a r9 = r1.f24560d
            z.f r9 = r9.e(r7)
            int r10 = r9.f24585c
            if (r10 != r5) goto L_0x003e
            boolean r10 = r9.f24588f
            if (r10 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r8.add(r9)
        L_0x0041:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x0044:
            int r6 = r8.size()
            if (r6 <= 0) goto L_0x006b
            r7 = 0
        L_0x004b:
            if (r7 >= r6) goto L_0x0067
            java.lang.Object r9 = r8.get(r7)
            z.f r9 = (z.f) r9
            boolean r10 = r9.f24588f
            if (r10 == 0) goto L_0x005b
            r1.h(r0, r9, r3)
            goto L_0x0064
        L_0x005b:
            z.b[] r10 = r0.f24569g
            int r9 = r9.f24585c
            r9 = r10[r9]
            r1.i(r0, r9, r3)
        L_0x0064:
            int r7 = r7 + 1
            goto L_0x004b
        L_0x0067:
            r8.clear()
            goto L_0x0022
        L_0x006b:
            r2 = 1
            goto L_0x0022
        L_0x006d:
            z.f r2 = r1.f24557a
            if (r2 == 0) goto L_0x007d
            z.a r2 = r1.f24560d
            int r2 = r2.d()
            if (r2 != 0) goto L_0x007d
            r1.f24561e = r3
            r0.f24564b = r3
        L_0x007d:
            boolean r2 = r17.e()
            if (r2 == 0) goto L_0x0084
            return
        L_0x0084:
            float r2 = r1.f24558b
            r6 = 0
            int r7 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x00ae
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r7
            r1.f24558b = r2
            z.a r2 = r1.f24560d
            int r7 = r2.f24555h
            r8 = 0
        L_0x0096:
            r9 = -1
            if (r7 == r9) goto L_0x00ae
            int r9 = r2.f24548a
            if (r8 >= r9) goto L_0x00ae
            float[] r9 = r2.f24554g
            r10 = r9[r7]
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r10 = r10 * r11
            r9[r7] = r10
            int[] r9 = r2.f24553f
            r7 = r9[r7]
            int r8 = r8 + 1
            goto L_0x0096
        L_0x00ae:
            z.a r2 = r1.f24560d
            int r2 = r2.d()
            r7 = 0
            r9 = r7
            r10 = r9
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
        L_0x00bc:
            if (r8 >= r2) goto L_0x0115
            z.a r15 = r1.f24560d
            float r15 = r15.f(r8)
            z.a r4 = r1.f24560d
            z.f r4 = r4.e(r8)
            int r5 = r4.f24593l
            if (r5 != r3) goto L_0x00ed
            if (r9 != 0) goto L_0x00da
            int r5 = r4.f24592k
            if (r5 > r3) goto L_0x00d6
        L_0x00d4:
            r12 = 1
            goto L_0x00d7
        L_0x00d6:
            r12 = 0
        L_0x00d7:
            r9 = r4
            r11 = r15
            goto L_0x0111
        L_0x00da:
            int r5 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x00e3
            int r5 = r4.f24592k
            if (r5 > r3) goto L_0x00d6
            goto L_0x00d4
        L_0x00e3:
            if (r12 != 0) goto L_0x0111
            int r5 = r4.f24592k
            if (r5 > r3) goto L_0x0111
            r9 = r4
            r11 = r15
            r12 = 1
            goto L_0x0111
        L_0x00ed:
            if (r9 != 0) goto L_0x0111
            int r5 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r5 >= 0) goto L_0x0111
            if (r10 != 0) goto L_0x00ff
            int r5 = r4.f24592k
            if (r5 > r3) goto L_0x00fb
        L_0x00f9:
            r14 = 1
            goto L_0x00fc
        L_0x00fb:
            r14 = 0
        L_0x00fc:
            r10 = r4
            r13 = r15
            goto L_0x0111
        L_0x00ff:
            int r5 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x0108
            int r5 = r4.f24592k
            if (r5 > r3) goto L_0x00fb
            goto L_0x00f9
        L_0x0108:
            if (r14 != 0) goto L_0x0111
            int r5 = r4.f24592k
            if (r5 > r3) goto L_0x0111
            r10 = r4
            r13 = r15
            r14 = 1
        L_0x0111:
            int r8 = r8 + 1
            r5 = -1
            goto L_0x00bc
        L_0x0115:
            if (r9 == 0) goto L_0x0118
            goto L_0x0119
        L_0x0118:
            r9 = r10
        L_0x0119:
            if (r9 != 0) goto L_0x011d
            r2 = 1
            goto L_0x0121
        L_0x011d:
            r1.g(r9)
            r2 = 0
        L_0x0121:
            z.a r4 = r1.f24560d
            int r4 = r4.d()
            if (r4 != 0) goto L_0x012b
            r1.f24561e = r3
        L_0x012b:
            if (r2 == 0) goto L_0x01b3
            int r2 = r0.j
            int r2 = r2 + r3
            int r4 = r0.f24568f
            if (r2 < r4) goto L_0x0137
            r16.o()
        L_0x0137:
            r2 = 3
            z.f r2 = r0.a(r2)
            int r4 = r0.f24565c
            int r4 = r4 + r3
            r0.f24565c = r4
            int r5 = r0.j
            int r5 = r5 + r3
            r0.j = r5
            r2.f24584b = r4
            g6.V r5 = r0.f24574m
            java.lang.Object r8 = r5.f16484d
            z.f[] r8 = (z.f[]) r8
            r8[r4] = r2
            r1.f24557a = r2
            int r4 = r0.f24572k
            r16.h(r17)
            int r8 = r0.f24572k
            int r4 = r4 + r3
            if (r8 != r4) goto L_0x01b3
            z.b r4 = r0.f24577p
            r4.getClass()
            r4.f24557a = r7
            z.a r8 = r4.f24560d
            r8.b()
            r8 = 0
        L_0x0169:
            z.a r9 = r1.f24560d
            int r9 = r9.d()
            if (r8 >= r9) goto L_0x0185
            z.a r9 = r1.f24560d
            z.f r9 = r9.e(r8)
            z.a r10 = r1.f24560d
            float r10 = r10.f(r8)
            z.a r11 = r4.f24560d
            r11.a(r9, r10, r3)
            int r8 = r8 + 1
            goto L_0x0169
        L_0x0185:
            z.b r4 = r0.f24577p
            r0.r(r4)
            int r4 = r2.f24585c
            r8 = -1
            if (r4 != r8) goto L_0x01b1
            z.f r4 = r1.f24557a
            if (r4 != r2) goto L_0x019c
            z.f r2 = r1.f(r7, r2)
            if (r2 == 0) goto L_0x019c
            r1.g(r2)
        L_0x019c:
            boolean r2 = r1.f24561e
            if (r2 != 0) goto L_0x01a5
            z.f r2 = r1.f24557a
            r2.e(r0, r1)
        L_0x01a5:
            java.lang.Object r2 = r5.f16482b
            U.c r2 = (U.c) r2
            r2.b(r1)
            int r2 = r0.f24572k
            int r2 = r2 - r3
            r0.f24572k = r2
        L_0x01b1:
            r4 = 1
            goto L_0x01b4
        L_0x01b3:
            r4 = 0
        L_0x01b4:
            z.f r2 = r1.f24557a
            if (r2 == 0) goto L_0x01c3
            int r2 = r2.f24593l
            if (r2 == r3) goto L_0x01c5
            float r2 = r1.f24558b
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x01c3
            goto L_0x01c5
        L_0x01c3:
            return
        L_0x01c4:
            r4 = 0
        L_0x01c5:
            if (r4 != 0) goto L_0x01ca
            r16.h(r17)
        L_0x01ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C1894c.c(z.b):void");
    }

    public final void d(f fVar, int i6) {
        int i9 = fVar.f24585c;
        if (i9 == -1) {
            fVar.d(this, (float) i6);
            for (int i10 = 0; i10 < this.f24565c + 1; i10++) {
                f fVar2 = ((f[]) this.f24574m.f16484d)[i10];
            }
        } else if (i9 != -1) {
            C1893b bVar = this.f24569g[i9];
            if (bVar.f24561e) {
                bVar.f24558b = (float) i6;
            } else if (bVar.f24560d.d() == 0) {
                bVar.f24561e = true;
                bVar.f24558b = (float) i6;
            } else {
                C1893b l5 = l();
                if (i6 < 0) {
                    l5.f24558b = (float) (i6 * -1);
                    l5.f24560d.g(fVar, 1.0f);
                } else {
                    l5.f24558b = (float) i6;
                    l5.f24560d.g(fVar, -1.0f);
                }
                c(l5);
            }
        } else {
            C1893b l7 = l();
            l7.f24557a = fVar;
            float f9 = (float) i6;
            fVar.f24587e = f9;
            l7.f24558b = f9;
            l7.f24561e = true;
            c(l7);
        }
    }

    public final void e(f fVar, f fVar2, int i6, int i9) {
        if (i9 == 8 && fVar2.f24588f && fVar.f24585c == -1) {
            fVar.d(this, fVar2.f24587e + ((float) i6));
            return;
        }
        C1893b l5 = l();
        boolean z9 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z9 = true;
            }
            l5.f24558b = (float) i6;
        }
        if (!z9) {
            l5.f24560d.g(fVar, -1.0f);
            l5.f24560d.g(fVar2, 1.0f);
        } else {
            l5.f24560d.g(fVar, 1.0f);
            l5.f24560d.g(fVar2, -1.0f);
        }
        if (i9 != 8) {
            l5.a(this, i9);
        }
        c(l5);
    }

    public final void f(f fVar, f fVar2, int i6, int i9) {
        C1893b l5 = l();
        f m4 = m();
        m4.f24586d = 0;
        l5.b(fVar, fVar2, m4, i6);
        if (i9 != 8) {
            l5.f24560d.g(j(i9), (float) ((int) (l5.f24560d.c(m4) * -1.0f)));
        }
        c(l5);
    }

    public final void g(f fVar, f fVar2, int i6, int i9) {
        C1893b l5 = l();
        f m4 = m();
        m4.f24586d = 0;
        l5.c(fVar, fVar2, m4, i6);
        if (i9 != 8) {
            l5.f24560d.g(j(i9), (float) ((int) (l5.f24560d.c(m4) * -1.0f)));
        }
        c(l5);
    }

    public final void h(C1893b bVar) {
        int i6;
        if (bVar.f24561e) {
            bVar.f24557a.d(this, bVar.f24558b);
        } else {
            C1893b[] bVarArr = this.f24569g;
            int i9 = this.f24572k;
            bVarArr[i9] = bVar;
            f fVar = bVar.f24557a;
            fVar.f24585c = i9;
            this.f24572k = i9 + 1;
            fVar.e(this, bVar);
        }
        if (this.f24564b) {
            int i10 = 0;
            while (i10 < this.f24572k) {
                if (this.f24569g[i10] == null) {
                    System.out.println("WTF");
                }
                C1893b bVar2 = this.f24569g[i10];
                if (bVar2 != null && bVar2.f24561e) {
                    bVar2.f24557a.d(this, bVar2.f24558b);
                    ((c) this.f24574m.f16482b).b(bVar2);
                    this.f24569g[i10] = null;
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (true) {
                        i6 = this.f24572k;
                        if (i11 >= i6) {
                            break;
                        }
                        C1893b[] bVarArr2 = this.f24569g;
                        int i13 = i11 - 1;
                        C1893b bVar3 = bVarArr2[i11];
                        bVarArr2[i13] = bVar3;
                        f fVar2 = bVar3.f24557a;
                        if (fVar2.f24585c == i11) {
                            fVar2.f24585c = i13;
                        }
                        i12 = i11;
                        i11++;
                    }
                    if (i12 < i6) {
                        this.f24569g[i12] = null;
                    }
                    this.f24572k = i6 - 1;
                    i10--;
                }
                i10++;
            }
            this.f24564b = false;
        }
    }

    public final void i() {
        for (int i6 = 0; i6 < this.f24572k; i6++) {
            C1893b bVar = this.f24569g[i6];
            bVar.f24557a.f24587e = bVar.f24558b;
        }
    }

    public final f j(int i6) {
        if (this.j + 1 >= this.f24568f) {
            o();
        }
        f a3 = a(4);
        int i9 = this.f24565c + 1;
        this.f24565c = i9;
        this.j++;
        a3.f24584b = i9;
        a3.f24586d = i6;
        ((f[]) this.f24574m.f16484d)[i9] = a3;
        d dVar = this.f24566d;
        dVar.f24581i.f19015b = a3;
        float[] fArr = a3.f24590h;
        Arrays.fill(fArr, 0.0f);
        fArr[a3.f24586d] = 1.0f;
        dVar.j(a3);
        return a3;
    }

    public final f k(Object obj) {
        f fVar = null;
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f24568f) {
            o();
        }
        if (obj instanceof B.c) {
            B.c cVar = (B.c) obj;
            fVar = cVar.f189i;
            if (fVar == null) {
                cVar.k();
                fVar = cVar.f189i;
            }
            int i6 = fVar.f24584b;
            V v9 = this.f24574m;
            if (i6 == -1 || i6 > this.f24565c || ((f[]) v9.f16484d)[i6] == null) {
                if (i6 != -1) {
                    fVar.c();
                }
                int i9 = this.f24565c + 1;
                this.f24565c = i9;
                this.j++;
                fVar.f24584b = i9;
                fVar.f24593l = 1;
                ((f[]) v9.f16484d)[i9] = fVar;
            }
        }
        return fVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: z.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z.C1893b l() {
        /*
            r6 = this;
            g6.V r0 = r6.f24574m
            java.lang.Object r1 = r0.f16482b
            U.c r1 = (U.c) r1
            int r2 = r1.f5515b
            r3 = 0
            if (r2 <= 0) goto L_0x0016
            int r2 = r2 + -1
            java.lang.Object[] r4 = r1.f5514a
            r5 = r4[r2]
            r4[r2] = r3
            r1.f5515b = r2
            goto L_0x0017
        L_0x0016:
            r5 = r3
        L_0x0017:
            z.b r5 = (z.C1893b) r5
            if (r5 != 0) goto L_0x0021
            z.b r5 = new z.b
            r5.<init>(r0)
            goto L_0x002e
        L_0x0021:
            r5.f24557a = r3
            z.a r0 = r5.f24560d
            r0.b()
            r0 = 0
            r5.f24558b = r0
            r0 = 0
            r5.f24561e = r0
        L_0x002e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C1894c.l():z.b");
    }

    public final f m() {
        if (this.j + 1 >= this.f24568f) {
            o();
        }
        f a3 = a(3);
        int i6 = this.f24565c + 1;
        this.f24565c = i6;
        this.j++;
        a3.f24584b = i6;
        ((f[]) this.f24574m.f16484d)[i6] = a3;
        return a3;
    }

    public final void o() {
        int i6 = this.f24567e * 2;
        this.f24567e = i6;
        this.f24569g = (C1893b[]) Arrays.copyOf(this.f24569g, i6);
        V v9 = this.f24574m;
        v9.f16484d = (f[]) Arrays.copyOf((f[]) v9.f16484d, this.f24567e);
        int i9 = this.f24567e;
        this.f24571i = new boolean[i9];
        this.f24568f = i9;
        this.f24573l = i9;
    }

    public final void p() {
        d dVar = this.f24566d;
        if (dVar.e()) {
            i();
        } else if (this.f24570h) {
            for (int i6 = 0; i6 < this.f24572k; i6++) {
                if (!this.f24569g[i6].f24561e) {
                    q(dVar);
                    return;
                }
            }
            i();
        } else {
            q(dVar);
        }
    }

    public final void q(d dVar) {
        int i6 = 0;
        while (true) {
            if (i6 >= this.f24572k) {
                break;
            }
            C1893b bVar = this.f24569g[i6];
            int i9 = 1;
            if (bVar.f24557a.f24593l != 1) {
                float f9 = 0.0f;
                if (bVar.f24558b < 0.0f) {
                    boolean z9 = false;
                    int i10 = 0;
                    while (!z9) {
                        i10 += i9;
                        float f10 = Float.MAX_VALUE;
                        int i11 = 0;
                        int i12 = -1;
                        int i13 = -1;
                        int i14 = 0;
                        while (i11 < this.f24572k) {
                            C1893b bVar2 = this.f24569g[i11];
                            if (bVar2.f24557a.f24593l != i9 && !bVar2.f24561e && bVar2.f24558b < f9) {
                                int d9 = bVar2.f24560d.d();
                                int i15 = 0;
                                while (i15 < d9) {
                                    f e9 = bVar2.f24560d.e(i15);
                                    float c9 = bVar2.f24560d.c(e9);
                                    if (c9 > f9) {
                                        for (int i16 = 0; i16 < 9; i16++) {
                                            float f11 = e9.f24589g[i16] / c9;
                                            if ((f11 < f10 && i16 == i14) || i16 > i14) {
                                                i14 = i16;
                                                i13 = e9.f24584b;
                                                i12 = i11;
                                                f10 = f11;
                                            }
                                        }
                                    }
                                    i15++;
                                    f9 = 0.0f;
                                }
                            }
                            i11++;
                            f9 = 0.0f;
                            i9 = 1;
                        }
                        if (i12 != -1) {
                            C1893b bVar3 = this.f24569g[i12];
                            bVar3.f24557a.f24585c = -1;
                            bVar3.g(((f[]) this.f24574m.f16484d)[i13]);
                            f fVar = bVar3.f24557a;
                            fVar.f24585c = i12;
                            fVar.e(this, bVar3);
                        } else {
                            z9 = true;
                        }
                        if (i10 > this.j / 2) {
                            z9 = true;
                        }
                        f9 = 0.0f;
                        i9 = 1;
                    }
                }
            }
            i6++;
        }
        r(dVar);
        i();
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0090 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(z.C1893b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = 0
        L_0x0006:
            int r4 = r0.j
            if (r3 >= r4) goto L_0x0011
            boolean[] r4 = r0.f24571i
            r4[r3] = r2
            int r3 = r3 + 1
            goto L_0x0006
        L_0x0011:
            r3 = 0
            r4 = 0
        L_0x0013:
            if (r3 != 0) goto L_0x00ae
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.j
            int r6 = r6 * 2
            if (r4 < r6) goto L_0x001e
            return
        L_0x001e:
            z.f r6 = r1.f24557a
            if (r6 == 0) goto L_0x0028
            boolean[] r7 = r0.f24571i
            int r6 = r6.f24584b
            r7[r6] = r5
        L_0x0028:
            boolean[] r6 = r0.f24571i
            z.f r6 = r1.d(r6)
            if (r6 == 0) goto L_0x003b
            boolean[] r7 = r0.f24571i
            int r8 = r6.f24584b
            boolean r9 = r7[r8]
            if (r9 == 0) goto L_0x0039
            return
        L_0x0039:
            r7[r8] = r5
        L_0x003b:
            if (r6 == 0) goto L_0x00aa
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = 0
            r10 = -1
        L_0x0043:
            int r11 = r0.f24572k
            if (r9 >= r11) goto L_0x0095
            z.b[] r11 = r0.f24569g
            r11 = r11[r9]
            z.f r12 = r11.f24557a
            int r12 = r12.f24593l
            if (r12 != r5) goto L_0x0052
            goto L_0x0090
        L_0x0052:
            boolean r12 = r11.f24561e
            if (r12 == 0) goto L_0x0057
            goto L_0x0090
        L_0x0057:
            z.a r12 = r11.f24560d
            int r13 = r12.f24555h
            r15 = -1
            if (r13 != r15) goto L_0x0060
        L_0x005e:
            r14 = 0
            goto L_0x0079
        L_0x0060:
            r2 = 0
        L_0x0061:
            if (r13 == r15) goto L_0x005e
            int r5 = r12.f24548a
            if (r2 >= r5) goto L_0x005e
            int[] r5 = r12.f24552e
            r5 = r5[r13]
            int r14 = r6.f24584b
            if (r5 != r14) goto L_0x0071
            r14 = 1
            goto L_0x0079
        L_0x0071:
            int[] r5 = r12.f24553f
            r13 = r5[r13]
            int r2 = r2 + 1
            r5 = 1
            goto L_0x0061
        L_0x0079:
            if (r14 == 0) goto L_0x0090
            z.a r2 = r11.f24560d
            float r2 = r2.c(r6)
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x0090
            float r5 = r11.f24558b
            float r5 = -r5
            float r5 = r5 / r2
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 >= 0) goto L_0x0090
            r8 = r5
            r10 = r9
        L_0x0090:
            int r9 = r9 + 1
            r2 = 0
            r5 = 1
            goto L_0x0043
        L_0x0095:
            if (r10 <= r7) goto L_0x00ab
            z.b[] r2 = r0.f24569g
            r2 = r2[r10]
            z.f r5 = r2.f24557a
            r5.f24585c = r7
            r2.g(r6)
            z.f r5 = r2.f24557a
            r5.f24585c = r10
            r5.e(r0, r2)
            goto L_0x00ab
        L_0x00aa:
            r3 = 1
        L_0x00ab:
            r2 = 0
            goto L_0x0013
        L_0x00ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C1894c.r(z.b):void");
    }

    public final void s() {
        for (int i6 = 0; i6 < this.f24572k; i6++) {
            C1893b bVar = this.f24569g[i6];
            if (bVar != null) {
                ((c) this.f24574m.f16482b).b(bVar);
            }
            this.f24569g[i6] = null;
        }
    }

    public final void t() {
        V v9;
        int i6 = 0;
        while (true) {
            v9 = this.f24574m;
            f[] fVarArr = (f[]) v9.f16484d;
            if (i6 >= fVarArr.length) {
                break;
            }
            f fVar = fVarArr[i6];
            if (fVar != null) {
                fVar.c();
            }
            i6++;
        }
        c cVar = (c) v9.f16483c;
        f[] fVarArr2 = this.f24575n;
        int i9 = this.f24576o;
        cVar.getClass();
        if (i9 > fVarArr2.length) {
            i9 = fVarArr2.length;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            f fVar2 = fVarArr2[i10];
            int i11 = cVar.f5515b;
            Object[] objArr = cVar.f5514a;
            if (i11 < objArr.length) {
                objArr[i11] = fVar2;
                cVar.f5515b = i11 + 1;
            }
        }
        this.f24576o = 0;
        Arrays.fill((f[]) v9.f16484d, (Object) null);
        this.f24565c = 0;
        d dVar = this.f24566d;
        dVar.f24580h = 0;
        dVar.f24558b = 0.0f;
        this.j = 1;
        for (int i12 = 0; i12 < this.f24572k; i12++) {
            C1893b bVar = this.f24569g[i12];
        }
        s();
        this.f24572k = 0;
        this.f24577p = new C1893b(v9);
    }
}
