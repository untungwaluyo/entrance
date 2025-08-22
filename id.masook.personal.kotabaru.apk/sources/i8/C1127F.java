package i8;

import H7.r;
import L7.i;
import h8.d;
import j8.C1304b;
import j8.C1305c;
import j8.C1306d;
import j8.C1311i;
import j8.q;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.u;

/* renamed from: i8.F  reason: case insensitive filesystem */
public final class C1127F extends C1304b implements C1154y, C1136g, q {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17476e = AtomicReferenceFieldUpdater.newUpdater(C1127F.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d  reason: collision with root package name */
    public int f17477d;

    public C1127F(Object obj) {
        this._state$volatile = obj;
    }

    public final C1136g a(i iVar, int i6, d dVar) {
        if ((((i6 < 0 || i6 >= 2) && i6 != -2) || dVar != d.f17159b) && ((i6 != 0 && i6 != -3) || dVar != d.f17158a)) {
            return new C1311i(this, iVar, i6, dVar, 0);
        }
        return this;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0086 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009e A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a0 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b3 A[Catch:{ all -> 0x003e }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c4 A[Catch:{ all -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c5 A[Catch:{ all -> 0x003e }] */
    public final java.lang.Object b(i8.C1137h r17, L7.d r18) {
        /*
            r16 = this;
            r0 = r18
            boolean r1 = r0 instanceof i8.C1126E
            if (r1 == 0) goto L_0x0017
            r1 = r0
            i8.E r1 = (i8.C1126E) r1
            int r2 = r1.f17475k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.f17475k = r2
            r2 = r16
            goto L_0x001e
        L_0x0017:
            i8.E r1 = new i8.E
            r2 = r16
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.f17474i
            M7.a r3 = M7.a.f4149a
            int r4 = r1.f17475k
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L_0x0061
            if (r4 == r8) goto L_0x0057
            if (r4 == r7) goto L_0x0049
            if (r4 != r6) goto L_0x0041
            java.lang.Object r4 = r1.f17473h
            f8.X r9 = r1.f17472g
            i8.G r10 = r1.f17471f
            i8.h r11 = r1.f17470e
            i8.F r12 = r1.f17469d
            com.bumptech.glide.c.p(r0)     // Catch:{ all -> 0x003e }
            r0 = r4
            goto L_0x007e
        L_0x003e:
            r0 = move-exception
            goto L_0x00fb
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0049:
            java.lang.Object r4 = r1.f17473h
            f8.X r9 = r1.f17472g
            i8.G r10 = r1.f17471f
            i8.h r11 = r1.f17470e
            i8.F r12 = r1.f17469d
            com.bumptech.glide.c.p(r0)     // Catch:{ all -> 0x003e }
            goto L_0x00b4
        L_0x0057:
            i8.G r10 = r1.f17471f
            i8.h r4 = r1.f17470e
            i8.F r12 = r1.f17469d
            com.bumptech.glide.c.p(r0)     // Catch:{ all -> 0x003e }
            goto L_0x006e
        L_0x0061:
            com.bumptech.glide.c.p(r0)
            j8.d r0 = r16.d()
            i8.G r0 = (i8.C1128G) r0
            r4 = r17
            r10 = r0
            r12 = r2
        L_0x006e:
            L7.i r0 = r1.f4370b     // Catch:{ all -> 0x003e }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ all -> 0x003e }
            f8.s r9 = f8.C0962s.f16272b     // Catch:{ all -> 0x003e }
            L7.g r0 = r0.u(r9)     // Catch:{ all -> 0x003e }
            f8.X r0 = (f8.X) r0     // Catch:{ all -> 0x003e }
            r9 = r0
            r11 = r4
            r0 = 0
        L_0x007e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f17476e     // Catch:{ all -> 0x003e }
            java.lang.Object r4 = r4.get(r12)     // Catch:{ all -> 0x003e }
            if (r9 == 0) goto L_0x0092
            boolean r13 = r9.b()     // Catch:{ all -> 0x003e }
            if (r13 == 0) goto L_0x008d
            goto L_0x0092
        L_0x008d:
            java.util.concurrent.CancellationException r0 = r9.t()     // Catch:{ all -> 0x003e }
            throw r0     // Catch:{ all -> 0x003e }
        L_0x0092:
            if (r0 == 0) goto L_0x009a
            boolean r13 = r0.equals(r4)     // Catch:{ all -> 0x003e }
            if (r13 != 0) goto L_0x00b5
        L_0x009a:
            k8.u r0 = j8.C1305c.f19737b     // Catch:{ all -> 0x003e }
            if (r4 != r0) goto L_0x00a0
            r0 = 0
            goto L_0x00a1
        L_0x00a0:
            r0 = r4
        L_0x00a1:
            r1.f17469d = r12     // Catch:{ all -> 0x003e }
            r1.f17470e = r11     // Catch:{ all -> 0x003e }
            r1.f17471f = r10     // Catch:{ all -> 0x003e }
            r1.f17472g = r9     // Catch:{ all -> 0x003e }
            r1.f17473h = r4     // Catch:{ all -> 0x003e }
            r1.f17475k = r7     // Catch:{ all -> 0x003e }
            java.lang.Object r0 = r11.c(r0, r1)     // Catch:{ all -> 0x003e }
            if (r0 != r3) goto L_0x00b4
            return r3
        L_0x00b4:
            r0 = r4
        L_0x00b5:
            java.util.concurrent.atomic.AtomicReference r4 = r10.f17478a     // Catch:{ all -> 0x003e }
            k8.u r13 = i8.C1124C.f17465b     // Catch:{ all -> 0x003e }
            java.lang.Object r4 = r4.getAndSet(r13)     // Catch:{ all -> 0x003e }
            kotlin.jvm.internal.k.c(r4)     // Catch:{ all -> 0x003e }
            k8.u r14 = i8.C1124C.f17466c     // Catch:{ all -> 0x003e }
            if (r4 != r14) goto L_0x00c5
            goto L_0x007e
        L_0x00c5:
            r1.f17469d = r12     // Catch:{ all -> 0x003e }
            r1.f17470e = r11     // Catch:{ all -> 0x003e }
            r1.f17471f = r10     // Catch:{ all -> 0x003e }
            r1.f17472g = r9     // Catch:{ all -> 0x003e }
            r1.f17473h = r0     // Catch:{ all -> 0x003e }
            r1.f17475k = r6     // Catch:{ all -> 0x003e }
            f8.h r4 = new f8.h     // Catch:{ all -> 0x003e }
            L7.d r14 = c1.K.p(r1)     // Catch:{ all -> 0x003e }
            r4.<init>(r8, r14)     // Catch:{ all -> 0x003e }
            r4.u()     // Catch:{ all -> 0x003e }
            java.util.concurrent.atomic.AtomicReference r14 = r10.f17478a     // Catch:{ all -> 0x003e }
        L_0x00df:
            boolean r15 = r14.compareAndSet(r13, r4)     // Catch:{ all -> 0x003e }
            H7.r r5 = H7.r.f2055a     // Catch:{ all -> 0x003e }
            if (r15 == 0) goto L_0x00e8
            goto L_0x00f1
        L_0x00e8:
            java.lang.Object r15 = r14.get()     // Catch:{ all -> 0x003e }
            if (r15 == r13) goto L_0x00df
            r4.h(r5)     // Catch:{ all -> 0x003e }
        L_0x00f1:
            java.lang.Object r4 = r4.t()     // Catch:{ all -> 0x003e }
            if (r4 != r3) goto L_0x00f8
            r5 = r4
        L_0x00f8:
            if (r5 != r3) goto L_0x007e
            return r3
        L_0x00fb:
            r12.g(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1127F.b(i8.h, L7.d):java.lang.Object");
    }

    public final Object c(Object obj, L7.d dVar) {
        if (obj == null) {
            obj = C1305c.f19737b;
        }
        i((Object) null, obj);
        return r.f2055a;
    }

    public final C1306d e() {
        return new C1128G();
    }

    public final C1306d[] f() {
        return new C1128G[2];
    }

    public final Object h() {
        u uVar = C1305c.f19737b;
        Object obj = f17476e.get(this);
        if (obj == uVar) {
            return null;
        }
        return obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        r11 = (i8.C1128G[]) r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002f, code lost:
        if (r11 == null) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0031, code lost:
        r0 = r11.length;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0033, code lost:
        if (r3 >= r0) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0035, code lost:
        r4 = r11[r3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0037, code lost:
        if (r4 == null) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0039, code lost:
        r4 = r4.f17478a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x003b, code lost:
        r5 = r4.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003f, code lost:
        if (r5 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0042, code lost:
        r6 = i8.C1124C.f17466c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0044, code lost:
        if (r5 != r6) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0047, code lost:
        r7 = i8.C1124C.f17465b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0049, code lost:
        if (r5 != r7) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x004f, code lost:
        if (r4.compareAndSet(r5, r6) == false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0056, code lost:
        if (r4.get() == r5) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x005d, code lost:
        if (r4.compareAndSet(r5, r7) == false) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x005f, code lost:
        ((f8.C0952h) r5).h(H7.r.f2055a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x006b, code lost:
        if (r4.get() == r5) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x006e, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0071, code lost:
        monitor-enter(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r11 = r9.f17477d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0074, code lost:
        if (r11 != r10) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0076, code lost:
        r9.f17477d = r10 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0079, code lost:
        monitor-exit(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x007a, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r10 = r9.f19733a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x007f, code lost:
        monitor-exit(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0080, code lost:
        r8 = r11;
        r11 = r10;
        r10 = r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f17476e     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r0.get(r9)     // Catch:{ all -> 0x0012 }
            r2 = 0
            if (r10 == 0) goto L_0x0015
            boolean r10 = kotlin.jvm.internal.k.a(r1, r10)     // Catch:{ all -> 0x0012 }
            if (r10 != 0) goto L_0x0015
            monitor-exit(r9)
            return r2
        L_0x0012:
            r10 = move-exception
            goto L_0x008c
        L_0x0015:
            boolean r10 = kotlin.jvm.internal.k.a(r1, r11)     // Catch:{ all -> 0x0012 }
            r1 = 1
            if (r10 == 0) goto L_0x001e
            monitor-exit(r9)
            return r1
        L_0x001e:
            r0.set(r9, r11)     // Catch:{ all -> 0x0012 }
            int r10 = r9.f17477d     // Catch:{ all -> 0x0012 }
            r11 = r10 & 1
            if (r11 != 0) goto L_0x0086
            int r10 = r10 + r1
            r9.f17477d = r10     // Catch:{ all -> 0x0012 }
            j8.d[] r11 = r9.f19733a     // Catch:{ all -> 0x0012 }
            monitor-exit(r9)
        L_0x002d:
            i8.G[] r11 = (i8.C1128G[]) r11
            if (r11 == 0) goto L_0x0071
            int r0 = r11.length
            r3 = 0
        L_0x0033:
            if (r3 >= r0) goto L_0x0071
            r4 = r11[r3]
            if (r4 == 0) goto L_0x006e
            java.util.concurrent.atomic.AtomicReference r4 = r4.f17478a
        L_0x003b:
            java.lang.Object r5 = r4.get()
            if (r5 != 0) goto L_0x0042
            goto L_0x006e
        L_0x0042:
            k8.u r6 = i8.C1124C.f17466c
            if (r5 != r6) goto L_0x0047
            goto L_0x006e
        L_0x0047:
            k8.u r7 = i8.C1124C.f17465b
            if (r5 != r7) goto L_0x0059
        L_0x004b:
            boolean r7 = r4.compareAndSet(r5, r6)
            if (r7 == 0) goto L_0x0052
            goto L_0x006e
        L_0x0052:
            java.lang.Object r7 = r4.get()
            if (r7 == r5) goto L_0x004b
            goto L_0x003b
        L_0x0059:
            boolean r6 = r4.compareAndSet(r5, r7)
            if (r6 == 0) goto L_0x0067
            f8.h r5 = (f8.C0952h) r5
            H7.r r4 = H7.r.f2055a
            r5.h(r4)
            goto L_0x006e
        L_0x0067:
            java.lang.Object r6 = r4.get()
            if (r6 == r5) goto L_0x0059
            goto L_0x003b
        L_0x006e:
            int r3 = r3 + 1
            goto L_0x0033
        L_0x0071:
            monitor-enter(r9)
            int r11 = r9.f17477d     // Catch:{ all -> 0x007b }
            if (r11 != r10) goto L_0x007d
            int r10 = r10 + r1
            r9.f17477d = r10     // Catch:{ all -> 0x007b }
            monitor-exit(r9)
            return r1
        L_0x007b:
            r10 = move-exception
            goto L_0x0084
        L_0x007d:
            j8.d[] r10 = r9.f19733a     // Catch:{ all -> 0x007b }
            monitor-exit(r9)
            r8 = r11
            r11 = r10
            r10 = r8
            goto L_0x002d
        L_0x0084:
            monitor-exit(r9)
            throw r10
        L_0x0086:
            int r10 = r10 + 2
            r9.f17477d = r10     // Catch:{ all -> 0x0012 }
            monitor-exit(r9)
            return r1
        L_0x008c:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1127F.i(java.lang.Object, java.lang.Object):boolean");
    }
}
