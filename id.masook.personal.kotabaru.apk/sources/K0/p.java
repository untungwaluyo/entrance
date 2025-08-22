package K0;

import H0.C0024w;
import I7.n;
import J7.c;
import V3.b;
import V7.a;
import V7.l;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;
import n8.h;
import n8.i;
import n8.j;
import v.C1781a;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final int f3331a;

    /* renamed from: b  reason: collision with root package name */
    public final a f3332b;

    /* renamed from: c  reason: collision with root package name */
    public final ReentrantLock f3333c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public int f3334d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3335e;

    /* renamed from: f  reason: collision with root package name */
    public final i[] f3336f;

    /* renamed from: g  reason: collision with root package name */
    public final i f3337g;

    /* renamed from: h  reason: collision with root package name */
    public final C0024w f3338h;

    /* JADX WARNING: type inference failed for: r5v4, types: [n8.h, n8.i] */
    public p(int i6, a aVar) {
        this.f3331a = i6;
        this.f3332b = aVar;
        this.f3336f = new i[i6];
        int i9 = j.f20974a;
        boolean z9 = false;
        this.f3337g = new h(i6, 0);
        C0024w wVar = new C0024w(3);
        if (!(i6 >= 1 ? true : z9)) {
            C1781a.c("capacity must be >= 1");
            throw null;
        } else if (i6 <= 1073741824) {
            i6 = Integer.bitCount(i6) != 1 ? Integer.highestOneBit(i6 - 1) << 1 : i6;
            wVar.f1838d = i6 - 1;
            wVar.f1839e = new Object[i6];
            this.f3338h = wVar;
        } else {
            C1781a.c("capacity must be <= 2^30");
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x008f A[Catch:{ all -> 0x00d2, all -> 0x00d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00da A[Catch:{ all -> 0x00d2, all -> 0x00d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(N7.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof K0.m
            if (r0 == 0) goto L_0x0013
            r0 = r8
            K0.m r0 = (K0.m) r0
            int r1 = r0.f3320g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f3320g = r1
            goto L_0x0018
        L_0x0013:
            K0.m r0 = new K0.m
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f3318e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3320g
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            K0.p r0 = r0.f3317d
            com.bumptech.glide.c.p(r8)
            goto L_0x0083
        L_0x0029:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0031:
            com.bumptech.glide.c.p(r8)
            r0.f3317d = r7
            r0.f3320g = r3
            n8.i r8 = r7.f3337g
            r8.getClass()
        L_0x003d:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = n8.h.f20971g
            int r2 = r2.getAndDecrement(r8)
            int r4 = r8.f20972a
            if (r2 > r4) goto L_0x003d
            H7.r r5 = H7.r.f2055a
            if (r2 <= 0) goto L_0x004c
            goto L_0x007f
        L_0x004c:
            L7.d r0 = c1.K.p(r0)
            f8.h r0 = f8.C0966w.m(r0)
            boolean r2 = r8.c(r0)     // Catch:{ all -> 0x0071 }
            if (r2 != 0) goto L_0x0074
        L_0x005a:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = n8.h.f20971g     // Catch:{ all -> 0x0071 }
            int r2 = r2.getAndDecrement(r8)     // Catch:{ all -> 0x0071 }
            if (r2 > r4) goto L_0x005a
            if (r2 <= 0) goto L_0x006a
            f8.g r8 = r8.f20973b     // Catch:{ all -> 0x0071 }
            r0.q(r5, r8)     // Catch:{ all -> 0x0071 }
            goto L_0x0074
        L_0x006a:
            boolean r2 = r8.c(r0)     // Catch:{ all -> 0x0071 }
            if (r2 == 0) goto L_0x005a
            goto L_0x0074
        L_0x0071:
            r8 = move-exception
            goto L_0x00ec
        L_0x0074:
            java.lang.Object r8 = r0.t()
            if (r8 != r1) goto L_0x007b
            goto L_0x007c
        L_0x007b:
            r8 = r5
        L_0x007c:
            if (r8 != r1) goto L_0x007f
            r5 = r8
        L_0x007f:
            if (r5 != r1) goto L_0x0082
            return r1
        L_0x0082:
            r0 = r7
        L_0x0083:
            java.util.concurrent.locks.ReentrantLock r8 = r0.f3333c     // Catch:{ all -> 0x00d0 }
            H0.w r1 = r0.f3338h
            r8.lock()     // Catch:{ all -> 0x00d0 }
            boolean r2 = r0.f3335e     // Catch:{ all -> 0x00d2 }
            r4 = 0
            if (r2 != 0) goto L_0x00da
            int r2 = r1.f1836b     // Catch:{ all -> 0x00d2 }
            int r5 = r1.f1837c     // Catch:{ all -> 0x00d2 }
            if (r2 != r5) goto L_0x00b6
            int r2 = r0.f3334d     // Catch:{ all -> 0x00d2 }
            int r5 = r0.f3331a     // Catch:{ all -> 0x00d2 }
            if (r2 < r5) goto L_0x009c
            goto L_0x00b6
        L_0x009c:
            K0.i r2 = new K0.i     // Catch:{ all -> 0x00d2 }
            V7.a r5 = r0.f3332b     // Catch:{ all -> 0x00d2 }
            java.lang.Object r5 = r5.invoke()     // Catch:{ all -> 0x00d2 }
            R0.a r5 = (R0.a) r5     // Catch:{ all -> 0x00d2 }
            r2.<init>(r5)     // Catch:{ all -> 0x00d2 }
            int r5 = r0.f3334d     // Catch:{ all -> 0x00d2 }
            int r6 = r5 + 1
            r0.f3334d = r6     // Catch:{ all -> 0x00d2 }
            K0.i[] r6 = r0.f3336f     // Catch:{ all -> 0x00d2 }
            r6[r5] = r2     // Catch:{ all -> 0x00d2 }
            r1.a(r2)     // Catch:{ all -> 0x00d2 }
        L_0x00b6:
            int r2 = r1.f1836b     // Catch:{ all -> 0x00d2 }
            int r5 = r1.f1837c     // Catch:{ all -> 0x00d2 }
            if (r2 == r5) goto L_0x00d4
            java.lang.Object r5 = r1.f1839e     // Catch:{ all -> 0x00d2 }
            java.lang.Object[] r5 = (java.lang.Object[]) r5     // Catch:{ all -> 0x00d2 }
            r6 = r5[r2]     // Catch:{ all -> 0x00d2 }
            r5[r2] = r4     // Catch:{ all -> 0x00d2 }
            int r2 = r2 + r3
            int r3 = r1.f1838d     // Catch:{ all -> 0x00d2 }
            r2 = r2 & r3
            r1.f1836b = r2     // Catch:{ all -> 0x00d2 }
            K0.i r6 = (K0.i) r6     // Catch:{ all -> 0x00d2 }
            r8.unlock()     // Catch:{ all -> 0x00d0 }
            return r6
        L_0x00d0:
            r8 = move-exception
            goto L_0x00e6
        L_0x00d2:
            r1 = move-exception
            goto L_0x00e2
        L_0x00d4:
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException     // Catch:{ all -> 0x00d2 }
            r1.<init>()     // Catch:{ all -> 0x00d2 }
            throw r1     // Catch:{ all -> 0x00d2 }
        L_0x00da:
            java.lang.String r1 = "Connection pool is closed"
            r2 = 21
            com.google.android.gms.internal.measurement.A1.H(r2, r1)     // Catch:{ all -> 0x00d2 }
            throw r4     // Catch:{ all -> 0x00d2 }
        L_0x00e2:
            r8.unlock()     // Catch:{ all -> 0x00d0 }
            throw r1     // Catch:{ all -> 0x00d0 }
        L_0x00e6:
            n8.i r0 = r0.f3337g
            r0.d()
            throw r8
        L_0x00ec:
            r0.B()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.p.a(N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r12v7, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: Incorrect type for immutable var: ssa=K0.d, code=V7.a, for r11v0, types: [K0.d] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0075 A[Catch:{ all -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007b A[Catch:{ all -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(long r9, V7.a r11, N7.c r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof K0.n
            if (r0 == 0) goto L_0x0013
            r0 = r12
            K0.n r0 = (K0.n) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.j = r1
            goto L_0x0018
        L_0x0013:
            K0.n r0 = new K0.n
            r0.<init>(r8, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f3325h
            M7.a r1 = M7.a.f4149a
            int r2 = r0.j
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            long r9 = r0.f3324g
            kotlin.jvm.internal.t r11 = r0.f3323f
            V7.a r2 = r0.f3322e
            V7.a r2 = (V7.a) r2
            K0.p r5 = r0.f3321d
            com.bumptech.glide.c.p(r12)     // Catch:{ all -> 0x0032 }
            goto L_0x0060
        L_0x0032:
            r12 = move-exception
            goto L_0x006c
        L_0x0034:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003c:
            com.bumptech.glide.c.p(r12)
            r5 = r8
        L_0x0040:
            kotlin.jvm.internal.t r12 = new kotlin.jvm.internal.t
            r12.<init>()
            K0.o r2 = new K0.o     // Catch:{ all -> 0x006a }
            r2.<init>(r12, r5, r4)     // Catch:{ all -> 0x006a }
            r0.f3321d = r5     // Catch:{ all -> 0x006a }
            r6 = r11
            V7.a r6 = (V7.a) r6     // Catch:{ all -> 0x006a }
            r0.f3322e = r6     // Catch:{ all -> 0x006a }
            r0.f3323f = r12     // Catch:{ all -> 0x006a }
            r0.f3324g = r9     // Catch:{ all -> 0x006a }
            r0.j = r3     // Catch:{ all -> 0x006a }
            java.lang.Object r2 = f8.C0966w.A(r9, r2, r0)     // Catch:{ all -> 0x006a }
            if (r2 != r1) goto L_0x005e
            return r1
        L_0x005e:
            r2 = r11
            r11 = r12
        L_0x0060:
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r4
            goto L_0x0071
        L_0x0065:
            r7 = r2
            r2 = r11
            r11 = r12
            r12 = r7
            goto L_0x006c
        L_0x006a:
            r2 = move-exception
            goto L_0x0065
        L_0x006c:
            r7 = r12
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r7
        L_0x0071:
            boolean r6 = r0 instanceof f8.n0     // Catch:{ all -> 0x0079 }
            if (r6 == 0) goto L_0x007b
            r11.invoke()     // Catch:{ all -> 0x0079 }
            goto L_0x0082
        L_0x0079:
            r9 = move-exception
            goto L_0x0085
        L_0x007b:
            if (r0 != 0) goto L_0x0084
            java.lang.Object r12 = r12.f20330a     // Catch:{ all -> 0x0079 }
            if (r12 == 0) goto L_0x0082
            return r12
        L_0x0082:
            r0 = r2
            goto L_0x0040
        L_0x0084:
            throw r0     // Catch:{ all -> 0x0079 }
        L_0x0085:
            java.lang.Object r10 = r12.f20330a
            K0.i r10 = (K0.i) r10
            if (r10 == 0) goto L_0x008e
            r5.e(r10)
        L_0x008e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.p.b(long, K0.d, N7.c):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f3333c;
        reentrantLock.lock();
        try {
            this.f3335e = true;
            for (i iVar : this.f3336f) {
                if (iVar != null) {
                    iVar.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(StringBuilder sb) {
        String str;
        C0024w wVar = this.f3338h;
        ReentrantLock reentrantLock = this.f3333c;
        reentrantLock.lock();
        try {
            c g5 = b.g();
            int i6 = (wVar.f1837c - wVar.f1836b) & wVar.f1838d;
            int i9 = 0;
            while (i9 < i6) {
                if (i9 >= 0) {
                    int i10 = wVar.f1837c;
                    int i11 = wVar.f1836b;
                    int i12 = wVar.f1838d;
                    if (i9 < ((i10 - i11) & i12)) {
                        Object obj = ((Object[]) wVar.f1839e)[(i11 + i9) & i12];
                        k.c(obj);
                        g5.add(obj);
                        i9++;
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            c c9 = b.c(g5);
            sb.append(9 + toString() + " (");
            sb.append("capacity=" + this.f3331a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            i iVar = this.f3337g;
            iVar.getClass();
            sb2.append(Math.max(h.f20971g.get(iVar), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + c9.a() + ")[" + n.b0(c9, (String) null, (String) null, (String) null, (l) null, 63) + "], ");
            sb.append(")");
            sb.append(10);
            int i13 = 0;
            for (i iVar2 : this.f3336f) {
                i13++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i13);
                sb3.append("] - ");
                if (iVar2 != null) {
                    str = iVar2.f3301a.toString();
                } else {
                    str = null;
                }
                sb3.append(str);
                sb.append(sb3.toString());
                sb.append(10);
                if (iVar2 != null) {
                    iVar2.c(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final void e(i iVar) {
        k.f(iVar, "connection");
        ReentrantLock reentrantLock = this.f3333c;
        reentrantLock.lock();
        try {
            this.f3338h.a(iVar);
            reentrantLock.unlock();
            this.f3337g.d();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
