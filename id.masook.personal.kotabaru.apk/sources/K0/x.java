package K0;

import I0.Z;
import I0.a0;
import I7.j;
import L7.i;
import R0.a;
import V7.p;
import com.google.android.gms.internal.measurement.A1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final class x implements a0, y {

    /* renamed from: a  reason: collision with root package name */
    public final i f3369a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3370b;

    /* renamed from: c  reason: collision with root package name */
    public final j f3371c = new j();

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f3372d = new AtomicBoolean(false);

    public x(i iVar, boolean z9) {
        this.f3369a = iVar;
        this.f3370b = z9;
    }

    public final Object a(Z z9, p pVar, N7.j jVar) {
        if (!this.f3372d.get()) {
            i iVar = jVar.f4370b;
            k.c(iVar);
            C0115a aVar = (C0115a) iVar.u(C0115a.f3274b);
            if (aVar != null && aVar.f3275a == this) {
                return g(z9, pVar, jVar);
            }
            A1.H(21, "Attempted to use connection on a different coroutine");
            throw null;
        }
        A1.H(21, "Connection is recycled");
        throw null;
    }

    public final Object b(N7.j jVar) {
        if (!this.f3372d.get()) {
            i iVar = jVar.f4370b;
            k.c(iVar);
            C0115a aVar = (C0115a) iVar.u(C0115a.f3274b);
            if (aVar != null && aVar.f3275a == this) {
                return Boolean.valueOf(!this.f3371c.isEmpty());
            }
            A1.H(21, "Attempted to use connection on a different coroutine");
            throw null;
        }
        A1.H(21, "Connection is recycled");
        throw null;
    }

    public final a c() {
        return this.f3369a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008a, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        android.support.v4.media.session.i.i(r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008e, code lost:
        throw r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(java.lang.String r7, V7.l r8, N7.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof K0.w
            if (r0 == 0) goto L_0x0013
            r0 = r9
            K0.w r0 = (K0.w) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.j = r1
            goto L_0x0018
        L_0x0013:
            K0.w r0 = new K0.w
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f3367h
            M7.a r1 = M7.a.f4149a
            int r2 = r0.j
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r4) goto L_0x0032
            K0.i r7 = r0.f3366g
            V7.l r8 = r0.f3365f
            java.lang.String r1 = r0.f3364e
            K0.x r0 = r0.f3363d
            com.bumptech.glide.c.p(r9)
            r9 = r7
            r7 = r1
            goto L_0x0070
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            com.bumptech.glide.c.p(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r6.f3372d
            boolean r9 = r9.get()
            r2 = 21
            if (r9 != 0) goto L_0x0099
            L7.i r9 = r0.f4370b
            kotlin.jvm.internal.k.c(r9)
            z4.d r5 = K0.C0115a.f3274b
            L7.g r9 = r9.u(r5)
            K0.a r9 = (K0.C0115a) r9
            if (r9 == 0) goto L_0x0093
            K0.x r9 = r9.f3275a
            if (r9 != r6) goto L_0x0093
            r0.f3363d = r6
            r0.f3364e = r7
            r0.f3365f = r8
            K0.i r9 = r6.f3369a
            r0.f3366g = r9
            r0.j = r4
            n8.a r2 = r9.f3302b
            java.lang.Object r0 = r2.b(r0)
            if (r0 != r1) goto L_0x006f
            return r1
        L_0x006f:
            r0 = r6
        L_0x0070:
            K0.q r1 = new K0.q     // Catch:{ all -> 0x0086 }
            K0.i r2 = r0.f3369a     // Catch:{ all -> 0x0086 }
            R0.c r7 = r2.C(r7)     // Catch:{ all -> 0x0086 }
            r1.<init>(r0, r7)     // Catch:{ all -> 0x0086 }
            java.lang.Object r7 = r8.invoke(r1)     // Catch:{ all -> 0x0088 }
            android.support.v4.media.session.i.i(r1, r3)     // Catch:{ all -> 0x0086 }
            r9.a(r3)
            return r7
        L_0x0086:
            r7 = move-exception
            goto L_0x008f
        L_0x0088:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x008a }
        L_0x008a:
            r8 = move-exception
            android.support.v4.media.session.i.i(r1, r7)     // Catch:{ all -> 0x0086 }
            throw r8     // Catch:{ all -> 0x0086 }
        L_0x008f:
            r9.a(r3)
            throw r7
        L_0x0093:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            com.google.android.gms.internal.measurement.A1.H(r2, r7)
            throw r3
        L_0x0099:
            java.lang.String r7 = "Connection is recycled"
            com.google.android.gms.internal.measurement.A1.H(r2, r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.x.d(java.lang.String, V7.l, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d A[SYNTHETIC, Splitter:B:21:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0082 A[Catch:{ all -> 0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(I0.Z r8, N7.c r9) {
        /*
            r7 = this;
            java.lang.String r0 = "SAVEPOINT '"
            boolean r1 = r9 instanceof K0.t
            if (r1 == 0) goto L_0x0015
            r1 = r9
            K0.t r1 = (K0.t) r1
            int r2 = r1.f3350i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.f3350i = r2
            goto L_0x001a
        L_0x0015:
            K0.t r1 = new K0.t
            r1.<init>(r7, r9)
        L_0x001a:
            java.lang.Object r9 = r1.f3348g
            M7.a r2 = M7.a.f4149a
            int r3 = r1.f3350i
            r4 = 1
            if (r3 == 0) goto L_0x0039
            if (r3 != r4) goto L_0x0031
            K0.i r8 = r1.f3347f
            I0.Z r2 = r1.f3346e
            K0.x r1 = r1.f3345d
            com.bumptech.glide.c.p(r9)
            r9 = r8
            r8 = r2
            goto L_0x0050
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            com.bumptech.glide.c.p(r9)
            r1.f3345d = r7
            r1.f3346e = r8
            K0.i r9 = r7.f3369a
            r1.f3347f = r9
            r1.f3350i = r4
            n8.a r3 = r9.f3302b
            java.lang.Object r1 = r3.b(r1)
            if (r1 != r2) goto L_0x004f
            return r2
        L_0x004f:
            r1 = r7
        L_0x0050:
            r2 = 0
            I7.j r3 = r1.f3371c     // Catch:{ all -> 0x006e }
            int r5 = r3.f2830c     // Catch:{ all -> 0x006e }
            boolean r6 = r3.isEmpty()     // Catch:{ all -> 0x006e }
            K0.i r1 = r1.f3369a
            if (r6 == 0) goto L_0x0082
            int r8 = r8.ordinal()     // Catch:{ all -> 0x006e }
            if (r8 == 0) goto L_0x007c
            if (r8 == r4) goto L_0x0076
            r0 = 2
            if (r8 != r0) goto L_0x0070
            java.lang.String r8 = "BEGIN EXCLUSIVE TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r1, r8)     // Catch:{ all -> 0x006e }
            goto L_0x0096
        L_0x006e:
            r8 = move-exception
            goto L_0x00a4
        L_0x0070:
            A1.a r8 = new A1.a     // Catch:{ all -> 0x006e }
            r8.<init>()     // Catch:{ all -> 0x006e }
            throw r8     // Catch:{ all -> 0x006e }
        L_0x0076:
            java.lang.String r8 = "BEGIN IMMEDIATE TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r1, r8)     // Catch:{ all -> 0x006e }
            goto L_0x0096
        L_0x007c:
            java.lang.String r8 = "BEGIN DEFERRED TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r1, r8)     // Catch:{ all -> 0x006e }
            goto L_0x0096
        L_0x0082:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x006e }
            r8.<init>(r0)     // Catch:{ all -> 0x006e }
            r8.append(r5)     // Catch:{ all -> 0x006e }
            r0 = 39
            r8.append(r0)     // Catch:{ all -> 0x006e }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x006e }
            com.google.android.gms.internal.measurement.A1.h(r1, r8)     // Catch:{ all -> 0x006e }
        L_0x0096:
            K0.s r8 = new K0.s     // Catch:{ all -> 0x006e }
            r8.<init>(r5)     // Catch:{ all -> 0x006e }
            r3.addLast(r8)     // Catch:{ all -> 0x006e }
            H7.r r8 = H7.r.f2055a     // Catch:{ all -> 0x006e }
            r9.a(r2)
            return r8
        L_0x00a4:
            r9.a(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.x.e(I0.Z, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005a A[Catch:{ all -> 0x0075 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b2 A[SYNTHETIC, Splitter:B:37:0x00b2] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(boolean r8, N7.c r9) {
        /*
            r7 = this;
            java.lang.String r0 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r1 = "RELEASE SAVEPOINT '"
            boolean r2 = r9 instanceof K0.u
            if (r2 == 0) goto L_0x0017
            r2 = r9
            K0.u r2 = (K0.u) r2
            int r3 = r2.f3356i
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f3356i = r3
            goto L_0x001c
        L_0x0017:
            K0.u r2 = new K0.u
            r2.<init>(r7, r9)
        L_0x001c:
            java.lang.Object r9 = r2.f3354g
            M7.a r3 = M7.a.f4149a
            int r4 = r2.f3356i
            r5 = 1
            if (r4 == 0) goto L_0x0039
            if (r4 != r5) goto L_0x0031
            boolean r8 = r2.f3353f
            K0.i r3 = r2.f3352e
            K0.x r2 = r2.f3351d
            com.bumptech.glide.c.p(r9)
            goto L_0x0051
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            com.bumptech.glide.c.p(r9)
            r2.f3351d = r7
            K0.i r9 = r7.f3369a
            r2.f3352e = r9
            r2.f3353f = r8
            r2.f3356i = r5
            n8.a r4 = r9.f3302b
            java.lang.Object r2 = r4.b(r2)
            if (r2 != r3) goto L_0x004f
            return r3
        L_0x004f:
            r2 = r7
            r3 = r9
        L_0x0051:
            r9 = 0
            I7.j r4 = r2.f3371c     // Catch:{ all -> 0x0075 }
            boolean r5 = r4.isEmpty()     // Catch:{ all -> 0x0075 }
            if (r5 != 0) goto L_0x00b2
            java.lang.Object r5 = I7.n.j0(r4)     // Catch:{ all -> 0x0075 }
            K0.s r5 = (K0.s) r5     // Catch:{ all -> 0x0075 }
            K0.i r2 = r2.f3369a
            r6 = 39
            if (r8 == 0) goto L_0x008c
            r5.getClass()     // Catch:{ all -> 0x0075 }
            boolean r8 = r4.isEmpty()     // Catch:{ all -> 0x0075 }
            if (r8 == 0) goto L_0x0077
            java.lang.String r8 = "END TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r2, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x00ac
        L_0x0075:
            r8 = move-exception
            goto L_0x00ba
        L_0x0077:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r8.<init>(r1)     // Catch:{ all -> 0x0075 }
            int r0 = r5.f3344a     // Catch:{ all -> 0x0075 }
            r8.append(r0)     // Catch:{ all -> 0x0075 }
            r8.append(r6)     // Catch:{ all -> 0x0075 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0075 }
            com.google.android.gms.internal.measurement.A1.h(r2, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x00ac
        L_0x008c:
            boolean r8 = r4.isEmpty()     // Catch:{ all -> 0x0075 }
            if (r8 == 0) goto L_0x0098
            java.lang.String r8 = "ROLLBACK TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r2, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x00ac
        L_0x0098:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r8.<init>(r0)     // Catch:{ all -> 0x0075 }
            int r0 = r5.f3344a     // Catch:{ all -> 0x0075 }
            r8.append(r0)     // Catch:{ all -> 0x0075 }
            r8.append(r6)     // Catch:{ all -> 0x0075 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0075 }
            com.google.android.gms.internal.measurement.A1.h(r2, r8)     // Catch:{ all -> 0x0075 }
        L_0x00ac:
            H7.r r8 = H7.r.f2055a     // Catch:{ all -> 0x0075 }
            r3.a(r9)
            return r8
        L_0x00b2:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = "Not in a transaction"
            r8.<init>(r0)     // Catch:{ all -> 0x0075 }
            throw r8     // Catch:{ all -> 0x0075 }
        L_0x00ba:
            r3.a(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.x.f(boolean, N7.c):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: V7.p} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00aa A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(I0.Z r10, V7.p r11, N7.c r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof K0.v
            if (r0 == 0) goto L_0x0013
            r0 = r12
            K0.v r0 = (K0.v) r0
            int r1 = r0.f3362i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f3362i = r1
            goto L_0x0018
        L_0x0013:
            K0.v r0 = new K0.v
            r0.<init>(r9, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f3360g
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3362i
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L_0x0070
            if (r2 == r7) goto L_0x0063
            if (r2 == r6) goto L_0x0054
            if (r2 == r5) goto L_0x004e
            r10 = 4
            if (r2 == r10) goto L_0x0048
            if (r2 == r4) goto L_0x0038
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0038:
            java.lang.Object r10 = r0.f3358e
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            java.lang.Object r11 = r0.f3357d
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            com.bumptech.glide.c.p(r12)     // Catch:{ SQLException -> 0x0045 }
            goto L_0x00ca
        L_0x0045:
            r12 = move-exception
            goto L_0x00c5
        L_0x0048:
            java.lang.Object r10 = r0.f3357d
            com.bumptech.glide.c.p(r12)
            return r10
        L_0x004e:
            java.lang.Object r10 = r0.f3357d
            com.bumptech.glide.c.p(r12)
            goto L_0x00ac
        L_0x0054:
            int r10 = r0.f3359f
            java.lang.Object r11 = r0.f3357d
            K0.x r11 = (K0.x) r11
            com.bumptech.glide.c.p(r12)     // Catch:{ all -> 0x005e }
            goto L_0x009d
        L_0x005e:
            r10 = move-exception
            r8 = r11
            r11 = r10
            r10 = r8
            goto L_0x00ae
        L_0x0063:
            java.lang.Object r10 = r0.f3358e
            r11 = r10
            V7.p r11 = (V7.p) r11
            java.lang.Object r10 = r0.f3357d
            K0.x r10 = (K0.x) r10
            com.bumptech.glide.c.p(r12)
            goto L_0x0085
        L_0x0070:
            com.bumptech.glide.c.p(r12)
            if (r10 != 0) goto L_0x0077
            I0.Z r10 = I0.Z.f2256a
        L_0x0077:
            r0.f3357d = r9
            r0.f3358e = r11
            r0.f3362i = r7
            java.lang.Object r10 = r9.e(r10, r0)
            if (r10 != r1) goto L_0x0084
            return r1
        L_0x0084:
            r10 = r9
        L_0x0085:
            K0.r r12 = new K0.r     // Catch:{ all -> 0x00ad }
            r2 = 0
            r12.<init>(r10, r2)     // Catch:{ all -> 0x00ad }
            r0.f3357d = r10     // Catch:{ all -> 0x00ad }
            r2 = 0
            r0.f3358e = r2     // Catch:{ all -> 0x00ad }
            r0.f3359f = r7     // Catch:{ all -> 0x00ad }
            r0.f3362i = r6     // Catch:{ all -> 0x00ad }
            java.lang.Object r12 = r11.invoke(r12, r0)     // Catch:{ all -> 0x00ad }
            if (r12 != r1) goto L_0x009b
            return r1
        L_0x009b:
            r11 = r10
            r10 = 1
        L_0x009d:
            if (r10 == 0) goto L_0x00a0
            r3 = 1
        L_0x00a0:
            r0.f3357d = r12
            r0.f3362i = r5
            java.lang.Object r10 = r11.f(r3, r0)
            if (r10 != r1) goto L_0x00ab
            return r1
        L_0x00ab:
            r10 = r12
        L_0x00ac:
            return r10
        L_0x00ad:
            r11 = move-exception
        L_0x00ae:
            throw r11     // Catch:{ all -> 0x00af }
        L_0x00af:
            r12 = move-exception
            r0.f3357d = r11     // Catch:{ SQLException -> 0x00c3 }
            r0.f3358e = r12     // Catch:{ SQLException -> 0x00c3 }
            r0.f3362i = r4     // Catch:{ SQLException -> 0x00c3 }
            java.lang.Object r10 = r10.f(r3, r0)     // Catch:{ SQLException -> 0x00c3 }
            if (r10 != r1) goto L_0x00bd
            return r1
        L_0x00bd:
            r10 = r12
            goto L_0x00ca
        L_0x00bf:
            r8 = r12
            r12 = r10
            r10 = r8
            goto L_0x00c5
        L_0x00c3:
            r10 = move-exception
            goto L_0x00bf
        L_0x00c5:
            if (r11 == 0) goto L_0x00cb
            android.support.v4.media.session.i.a(r11, r12)
        L_0x00ca:
            throw r10
        L_0x00cb:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.x.g(I0.Z, V7.p, N7.c):java.lang.Object");
    }
}
