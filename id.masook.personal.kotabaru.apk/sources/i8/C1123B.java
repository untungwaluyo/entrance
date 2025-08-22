package i8;

import H7.r;
import L7.i;
import M7.a;
import c1.K;
import f8.C0949e;
import f8.C0952h;
import h8.d;
import j8.C1304b;
import j8.C1305c;
import j8.C1306d;
import j8.C1311i;
import j8.q;
import k8.u;
import kotlin.jvm.internal.k;

/* renamed from: i8.B  reason: case insensitive filesystem */
public class C1123B extends C1304b implements C1136g, C1137h, q {

    /* renamed from: d  reason: collision with root package name */
    public final int f17458d;

    /* renamed from: e  reason: collision with root package name */
    public Object[] f17459e;

    /* renamed from: f  reason: collision with root package name */
    public long f17460f;

    /* renamed from: g  reason: collision with root package name */
    public long f17461g;

    /* renamed from: h  reason: collision with root package name */
    public int f17462h;

    /* renamed from: i  reason: collision with root package name */
    public int f17463i;

    public C1123B(int i6) {
        this.f17458d = i6;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0092 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0093 A[EDGE_INSN: B:52:0x0093->B:38:0x0093 ?: BREAK  , SYNTHETIC] */
    public static void j(i8.C1123B r8, i8.C1137h r9, L7.d r10) {
        /*
            boolean r0 = r10 instanceof i8.C1122A
            if (r0 == 0) goto L_0x0013
            r0 = r10
            i8.A r0 = (i8.C1122A) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.j = r1
            goto L_0x0018
        L_0x0013:
            i8.A r0 = new i8.A
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f17456h
            M7.a r1 = M7.a.f4149a
            int r2 = r0.j
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L_0x005e
            r8 = 1
            if (r2 == r8) goto L_0x004f
            if (r2 == r4) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            f8.X r8 = r0.f17455g
            i8.D r9 = r0.f17454f
            i8.h r2 = r0.f17453e
            i8.B r5 = r0.f17452d
            com.bumptech.glide.c.p(r10)     // Catch:{ all -> 0x0038 }
        L_0x0034:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L_0x0077
        L_0x0038:
            r8 = move-exception
            goto L_0x00b5
        L_0x003b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0043:
            f8.X r8 = r0.f17455g
            i8.D r9 = r0.f17454f
            i8.h r2 = r0.f17453e
            i8.B r5 = r0.f17452d
            com.bumptech.glide.c.p(r10)     // Catch:{ all -> 0x0038 }
            goto L_0x007a
        L_0x004f:
            i8.D r9 = r0.f17454f
            i8.h r8 = r0.f17453e
            i8.B r2 = r0.f17452d
            com.bumptech.glide.c.p(r10)     // Catch:{ all -> 0x005b }
            r10 = r8
            r8 = r2
            goto L_0x006a
        L_0x005b:
            r8 = move-exception
            r5 = r2
            goto L_0x00b5
        L_0x005e:
            com.bumptech.glide.c.p(r10)
            j8.d r10 = r8.d()
            i8.D r10 = (i8.C1125D) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x006a:
            L7.i r2 = r0.f4370b     // Catch:{ all -> 0x00b2 }
            kotlin.jvm.internal.k.c(r2)     // Catch:{ all -> 0x00b2 }
            f8.s r5 = f8.C0962s.f16272b     // Catch:{ all -> 0x00b2 }
            L7.g r2 = r2.u(r5)     // Catch:{ all -> 0x00b2 }
            f8.X r2 = (f8.X) r2     // Catch:{ all -> 0x00b2 }
        L_0x0077:
            r5 = r8
            r8 = r2
            r2 = r10
        L_0x007a:
            java.lang.Object r10 = r5.r(r9)     // Catch:{ all -> 0x0038 }
            k8.u r6 = i8.C1124C.f17464a     // Catch:{ all -> 0x0038 }
            if (r10 != r6) goto L_0x0093
            r0.f17452d = r5     // Catch:{ all -> 0x0038 }
            r0.f17453e = r2     // Catch:{ all -> 0x0038 }
            r0.f17454f = r9     // Catch:{ all -> 0x0038 }
            r0.f17455g = r8     // Catch:{ all -> 0x0038 }
            r0.j = r4     // Catch:{ all -> 0x0038 }
            java.lang.Object r10 = r5.h(r9, r0)     // Catch:{ all -> 0x0038 }
            if (r10 != r1) goto L_0x007a
            return
        L_0x0093:
            if (r8 == 0) goto L_0x00a1
            boolean r6 = r8.b()     // Catch:{ all -> 0x0038 }
            if (r6 == 0) goto L_0x009c
            goto L_0x00a1
        L_0x009c:
            java.util.concurrent.CancellationException r8 = r8.t()     // Catch:{ all -> 0x0038 }
            throw r8     // Catch:{ all -> 0x0038 }
        L_0x00a1:
            r0.f17452d = r5     // Catch:{ all -> 0x0038 }
            r0.f17453e = r2     // Catch:{ all -> 0x0038 }
            r0.f17454f = r9     // Catch:{ all -> 0x0038 }
            r0.f17455g = r8     // Catch:{ all -> 0x0038 }
            r0.j = r3     // Catch:{ all -> 0x0038 }
            java.lang.Object r10 = r2.c(r10, r0)     // Catch:{ all -> 0x0038 }
            if (r10 != r1) goto L_0x0034
            return
        L_0x00b2:
            r10 = move-exception
            r5 = r8
            r8 = r10
        L_0x00b5:
            r5.g(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1123B.j(i8.B, i8.h, L7.d):void");
    }

    public final C1136g a(i iVar, int i6, d dVar) {
        if ((i6 == 0 || i6 == -3) && dVar == d.f17158a) {
            return this;
        }
        return new C1311i(this, iVar, i6, dVar, 0);
    }

    public final Object b(C1137h hVar, L7.d dVar) {
        j(this, hVar, dVar);
        return a.f4149a;
    }

    public final Object c(Object obj, L7.d dVar) {
        int i6;
        boolean z9;
        L7.d[] dVarArr = C1305c.f19736a;
        synchronized (this) {
            if (p(obj)) {
                dVarArr = m(dVarArr);
                z9 = true;
            } else {
                z9 = false;
            }
        }
        for (L7.d dVar2 : dVarArr) {
            if (dVar2 != null) {
                dVar2.h(r.f2055a);
            }
        }
        if (z9) {
            return r.f2055a;
        }
        Object k2 = k(dVar, obj);
        if (k2 == a.f4149a) {
            return k2;
        }
        return r.f2055a;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [i8.D, j8.d, java.lang.Object] */
    public final C1306d e() {
        ? obj = new Object();
        obj.f17467a = -1;
        return obj;
    }

    public final C1306d[] f() {
        return new C1125D[2];
    }

    public final Object h(C1125D d9, C1122A a3) {
        C0952h hVar = new C0952h(1, K.p(a3));
        hVar.u();
        synchronized (this) {
            if (q(d9) < 0) {
                d9.f17468b = hVar;
            } else {
                hVar.h(r.f2055a);
            }
        }
        Object t2 = hVar.t();
        if (t2 == a.f4149a) {
            return t2;
        }
        return r.f2055a;
    }

    public final void i() {
        if (this.f17458d != 0 || this.f17463i > 1) {
            Object[] objArr = this.f17459e;
            k.c(objArr);
            while (this.f17463i > 0) {
                long n5 = n();
                int i6 = this.f17462h;
                int i9 = this.f17463i;
                if (objArr[(objArr.length - 1) & ((int) ((n5 + ((long) (i6 + i9))) - 1))] == C1124C.f17464a) {
                    this.f17463i = i9 - 1;
                    C1124C.b(objArr, n() + ((long) (this.f17462h + this.f17463i)), (Object) null);
                } else {
                    return;
                }
            }
        }
    }

    public final Object k(L7.d dVar, Object obj) {
        C1155z zVar;
        C0952h hVar = new C0952h(1, K.p(dVar));
        hVar.u();
        L7.d[] dVarArr = C1305c.f19736a;
        synchronized (this) {
            try {
                if (p(obj)) {
                    hVar.h(r.f2055a);
                    dVarArr = m(dVarArr);
                    zVar = null;
                } else {
                    C1155z zVar2 = new C1155z(this, ((long) (this.f17462h + this.f17463i)) + n(), obj, hVar);
                    l(zVar2);
                    this.f17463i++;
                    if (this.f17458d == 0) {
                        dVarArr = m(dVarArr);
                    }
                    zVar = zVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zVar != null) {
            hVar.x(new C0949e(zVar, 2));
        }
        for (L7.d dVar2 : dVarArr) {
            if (dVar2 != null) {
                dVar2.h(r.f2055a);
            }
        }
        Object t2 = hVar.t();
        if (t2 == a.f4149a) {
            return t2;
        }
        return r.f2055a;
    }

    public final void l(Object obj) {
        int i6 = this.f17462h + this.f17463i;
        Object[] objArr = this.f17459e;
        if (objArr == null) {
            objArr = o((Object[]) null, 0, 2);
        } else if (i6 >= objArr.length) {
            objArr = o(objArr, i6, objArr.length * 2);
        }
        C1124C.b(objArr, n() + ((long) i6), obj);
    }

    /* JADX WARNING: type inference failed for: r12v6, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0041, code lost:
        r12 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0041, code lost:
        r12 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r4 = (i8.C1125D) r4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final L7.d[] m(L7.d[] r12) {
        /*
            r11 = this;
            int r0 = r12.length
            int r1 = r11.f19734b
            if (r1 == 0) goto L_0x0044
            j8.d[] r1 = r11.f19733a
            if (r1 == 0) goto L_0x0044
            int r2 = r1.length
            r3 = 0
        L_0x000b:
            if (r3 >= r2) goto L_0x0044
            r4 = r1[r3]
            if (r4 == 0) goto L_0x0041
            i8.D r4 = (i8.C1125D) r4
            f8.h r5 = r4.f17468b
            if (r5 != 0) goto L_0x0018
            goto L_0x0041
        L_0x0018:
            long r6 = r11.q(r4)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0041
            int r6 = r12.length
            if (r0 < r6) goto L_0x0036
            int r6 = r12.length
            r7 = 2
            int r6 = r6 * 2
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r6)
            java.lang.String r6 = "copyOf(...)"
            kotlin.jvm.internal.k.e(r12, r6)
        L_0x0036:
            r6 = r12
            L7.d[] r6 = (L7.d[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.f17468b = r0
            r0 = r7
        L_0x0041:
            int r3 = r3 + 1
            goto L_0x000b
        L_0x0044:
            L7.d[] r12 = (L7.d[]) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1123B.m(L7.d[]):L7.d[]");
    }

    public final long n() {
        return Math.min(this.f17461g, this.f17460f);
    }

    public final Object[] o(Object[] objArr, int i6, int i9) {
        if (i9 > 0) {
            Object[] objArr2 = new Object[i9];
            this.f17459e = objArr2;
            if (objArr == null) {
                return objArr2;
            }
            long n5 = n();
            for (int i10 = 0; i10 < i6; i10++) {
                long j = ((long) i10) + n5;
                C1124C.b(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
            return objArr2;
        }
        throw new IllegalStateException("Buffer size overflow");
    }

    public final boolean p(Object obj) {
        C1306d[] dVarArr;
        if (this.f19734b == 0) {
            return true;
        }
        int i6 = this.f17462h;
        int i9 = this.f17458d;
        if (i6 >= i9 && this.f17461g <= this.f17460f) {
            return false;
        }
        l(obj);
        int i10 = this.f17462h + 1;
        this.f17462h = i10;
        if (i10 > i9) {
            Object[] objArr = this.f17459e;
            k.c(objArr);
            C1124C.b(objArr, n(), (Object) null);
            this.f17462h--;
            long n5 = n() + 1;
            if (this.f17460f < n5) {
                this.f17460f = n5;
            }
            if (this.f17461g < n5) {
                if (!(this.f19734b == 0 || (dVarArr = this.f19733a) == null)) {
                    for (C1306d dVar : dVarArr) {
                        if (dVar != null) {
                            C1125D d9 = (C1125D) dVar;
                            long j = d9.f17467a;
                            if (j >= 0 && j < n5) {
                                d9.f17467a = n5;
                            }
                        }
                    }
                }
                this.f17461g = n5;
            }
        }
        long n9 = n() + ((long) this.f17462h);
        long j5 = this.f17460f;
        if (((int) (n9 - j5)) > 0) {
            s(j5 + 1, this.f17461g, n() + ((long) this.f17462h), n() + ((long) this.f17462h) + ((long) this.f17463i));
        }
        return true;
    }

    public final long q(C1125D d9) {
        long j = d9.f17467a;
        if (j < n() + ((long) this.f17462h)) {
            return j;
        }
        if (this.f17458d <= 0 && j <= n() && this.f17463i != 0) {
            return j;
        }
        return -1;
    }

    public final Object r(C1125D d9) {
        Object obj;
        L7.d[] dVarArr = C1305c.f19736a;
        synchronized (this) {
            try {
                long q5 = q(d9);
                if (q5 < 0) {
                    obj = C1124C.f17464a;
                } else {
                    long j = d9.f17467a;
                    Object[] objArr = this.f17459e;
                    k.c(objArr);
                    Object obj2 = objArr[((int) q5) & (objArr.length - 1)];
                    if (obj2 instanceof C1155z) {
                        obj2 = ((C1155z) obj2).f17566c;
                    }
                    d9.f17467a = q5 + 1;
                    Object obj3 = obj2;
                    dVarArr = t(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (L7.d dVar : dVarArr) {
            if (dVar != null) {
                dVar.h(r.f2055a);
            }
        }
        return obj;
    }

    public final void s(long j, long j5, long j9, long j10) {
        long min = Math.min(j5, j);
        for (long n5 = n(); n5 < min; n5++) {
            Object[] objArr = this.f17459e;
            k.c(objArr);
            C1124C.b(objArr, n5, (Object) null);
        }
        this.f17460f = j;
        this.f17461g = j5;
        this.f17462h = (int) (j9 - min);
        this.f17463i = (int) (j10 - j9);
    }

    public final L7.d[] t(long j) {
        int i6;
        long j5;
        long j9;
        L7.d[] dVarArr;
        long j10;
        long j11;
        C1306d[] dVarArr2;
        long j12 = this.f17461g;
        L7.d[] dVarArr3 = C1305c.f19736a;
        if (j > j12) {
            return dVarArr3;
        }
        long n5 = n();
        long j13 = ((long) this.f17462h) + n5;
        int i9 = this.f17458d;
        if (i9 == 0 && this.f17463i > 0) {
            j13++;
        }
        if (!(this.f19734b == 0 || (dVarArr2 = this.f19733a) == null)) {
            for (C1306d dVar : dVarArr2) {
                if (dVar != null) {
                    long j14 = ((C1125D) dVar).f17467a;
                    if (j14 >= 0 && j14 < j13) {
                        j13 = j14;
                    }
                }
            }
        }
        if (j13 <= this.f17461g) {
            return dVarArr3;
        }
        long n9 = n() + ((long) this.f17462h);
        if (this.f19734b > 0) {
            i6 = Math.min(this.f17463i, i9 - ((int) (n9 - j13)));
        } else {
            i6 = this.f17463i;
        }
        long j15 = ((long) this.f17463i) + n9;
        u uVar = C1124C.f17464a;
        if (i6 > 0) {
            L7.d[] dVarArr4 = new L7.d[i6];
            Object[] objArr = this.f17459e;
            k.c(objArr);
            long j16 = n9;
            int i10 = 0;
            while (true) {
                if (n9 >= j15) {
                    j9 = j13;
                    j5 = j15;
                    break;
                }
                j9 = j13;
                Object obj = objArr[((int) n9) & (objArr.length - 1)];
                if (obj != uVar) {
                    k.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    C1155z zVar = (C1155z) obj;
                    int i11 = i10 + 1;
                    j5 = j15;
                    dVarArr4[i10] = zVar.f17567d;
                    C1124C.b(objArr, n9, uVar);
                    C1124C.b(objArr, j16, zVar.f17566c);
                    j11 = 1;
                    j16++;
                    if (i11 >= i6) {
                        break;
                    }
                    i10 = i11;
                } else {
                    j5 = j15;
                    j11 = 1;
                }
                n9 += j11;
                j13 = j9;
                j15 = j5;
            }
            dVarArr = dVarArr4;
            n9 = j16;
        } else {
            j9 = j13;
            j5 = j15;
            dVarArr = dVarArr3;
        }
        int i12 = (int) (n9 - n5);
        if (this.f19734b == 0) {
            j10 = n9;
        } else {
            j10 = j9;
        }
        long max = Math.max(this.f17460f, n9 - ((long) Math.min(0, i12)));
        if (i9 == 0 && max < j5) {
            Object[] objArr2 = this.f17459e;
            k.c(objArr2);
            if (k.a(objArr2[((int) max) & (objArr2.length - 1)], uVar)) {
                n9++;
                max++;
            }
        }
        s(max, j10, n9, j5);
        i();
        if (dVarArr.length == 0) {
            return dVarArr;
        }
        return m(dVarArr);
    }
}
