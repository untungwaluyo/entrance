package K0;

import A6.f;
import O2.a;
import e8.C0879a;
import e8.C0881c;
import io.sentry.internal.debugmeta.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final class h implements C0116b {

    /* renamed from: a  reason: collision with root package name */
    public final p f3296a;

    /* renamed from: b  reason: collision with root package name */
    public final p f3297b;

    /* renamed from: c  reason: collision with root package name */
    public final ThreadLocal f3298c = new ThreadLocal();

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f3299d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    public final long f3300e;

    public h(c cVar) {
        int i6 = C0879a.f15903d;
        this.f3300e = a.m(30, C0881c.SECONDS);
        p pVar = new p(1, new f(cVar, 10));
        this.f3296a = pVar;
        this.f3297b = pVar;
    }

    public final void close() {
        if (this.f3299d.compareAndSet(false, true)) {
            this.f3296a.c();
            this.f3297b.c();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v30, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: K0.p} */
    /* JADX WARNING: type inference failed for: r6v7, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:96|97|(2:99|100)|101|102) */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01c1, code lost:
        throw r3;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:101:0x01b5 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x0183 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x013d A[Catch:{ all -> 0x018b }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0174 A[Catch:{ all -> 0x018a }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object z(boolean r17, V7.p r18, N7.c r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            r3 = r19
            boolean r4 = r3 instanceof K0.e
            if (r4 == 0) goto L_0x001b
            r4 = r3
            K0.e r4 = (K0.e) r4
            int r5 = r4.f3289m
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.f3289m = r5
            goto L_0x0020
        L_0x001b:
            K0.e r4 = new K0.e
            r4.<init>(r1, r3)
        L_0x0020:
            java.lang.Object r3 = r4.f3287k
            M7.a r5 = M7.a.f4149a
            int r6 = r4.f3289m
            java.lang.String r7 = "ROLLBACK TRANSACTION"
            java.lang.String r8 = "<this>"
            r9 = 1
            r11 = 0
            r12 = 4
            r13 = 3
            r14 = 2
            if (r6 == 0) goto L_0x0077
            if (r6 == r9) goto L_0x0073
            if (r6 == r14) goto L_0x0073
            if (r6 == r13) goto L_0x0055
            if (r6 != r12) goto L_0x004d
            java.lang.Object r0 = r4.f3282e
            r2 = r0
            kotlin.jvm.internal.t r2 = (kotlin.jvm.internal.t) r2
            java.lang.Object r0 = r4.f3281d
            r4 = r0
            K0.p r4 = (K0.p) r4
            com.bumptech.glide.c.p(r3)     // Catch:{ all -> 0x0048 }
            goto L_0x016e
        L_0x0048:
            r0 = move-exception
            r13 = r2
            r2 = r0
            goto L_0x019d
        L_0x004d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0055:
            boolean r0 = r4.j
            kotlin.jvm.internal.t r2 = r4.f3286i
            L7.i r6 = r4.f3285h
            kotlin.jvm.internal.t r13 = r4.f3284g
            K0.p r14 = r4.f3283f
            java.lang.Object r15 = r4.f3282e
            V7.p r15 = (V7.p) r15
            java.lang.Object r10 = r4.f3281d
            K0.h r10 = (K0.h) r10
            com.bumptech.glide.c.p(r3)     // Catch:{ all -> 0x006e }
            r9 = r6
            r6 = r14
            goto L_0x0114
        L_0x006e:
            r0 = move-exception
            r2 = r0
            r4 = r14
            goto L_0x019d
        L_0x0073:
            com.bumptech.glide.c.p(r3)
            goto L_0x00df
        L_0x0077:
            com.bumptech.glide.c.p(r3)
            java.util.concurrent.atomic.AtomicBoolean r3 = r1.f3299d
            boolean r3 = r3.get()
            if (r3 != 0) goto L_0x01c2
            java.lang.ThreadLocal r3 = r1.f3298c
            java.lang.Object r6 = r3.get()
            K0.x r6 = (K0.x) r6
            z4.d r10 = K0.C0115a.f3274b
            L7.i r15 = r4.f4370b
            if (r6 != 0) goto L_0x009f
            kotlin.jvm.internal.k.c(r15)
            L7.g r6 = r15.u(r10)
            K0.a r6 = (K0.C0115a) r6
            if (r6 == 0) goto L_0x009e
            K0.x r6 = r6.f3275a
            goto L_0x009f
        L_0x009e:
            r6 = r11
        L_0x009f:
            if (r6 == 0) goto L_0x00e0
            if (r0 != 0) goto L_0x00ae
            boolean r0 = r6.f3370b
            if (r0 != 0) goto L_0x00a8
            goto L_0x00ae
        L_0x00a8:
            java.lang.String r0 = "Cannot upgrade connection from reader to writer"
            com.google.android.gms.internal.measurement.A1.H(r9, r0)
            throw r11
        L_0x00ae:
            kotlin.jvm.internal.k.c(r15)
            L7.g r0 = r15.u(r10)
            if (r0 != 0) goto L_0x00d6
            K0.a r0 = new K0.a
            r0.<init>(r6)
            kotlin.jvm.internal.k.f(r3, r8)
            k8.w r7 = new k8.w
            r7.<init>(r6, r3)
            L7.i r0 = Q2.e.w(r0, r7)
            K0.f r3 = new K0.f
            r3.<init>(r2, r6, r11)
            r4.f3289m = r9
            java.lang.Object r3 = f8.C0966w.z(r0, r3, r4)
            if (r3 != r5) goto L_0x00df
            return r5
        L_0x00d6:
            r4.f3289m = r14
            java.lang.Object r3 = r2.invoke(r6, r4)
            if (r3 != r5) goto L_0x00df
            return r5
        L_0x00df:
            return r3
        L_0x00e0:
            if (r0 == 0) goto L_0x00e5
            K0.p r3 = r1.f3296a
            goto L_0x00e7
        L_0x00e5:
            K0.p r3 = r1.f3297b
        L_0x00e7:
            kotlin.jvm.internal.t r6 = new kotlin.jvm.internal.t
            r6.<init>()
            kotlin.jvm.internal.k.c(r15)     // Catch:{ all -> 0x019b }
            long r9 = r1.f3300e     // Catch:{ all -> 0x019b }
            K0.d r14 = new K0.d     // Catch:{ all -> 0x019b }
            r14.<init>(r1, r0)     // Catch:{ all -> 0x019b }
            r4.f3281d = r1     // Catch:{ all -> 0x019b }
            r4.f3282e = r2     // Catch:{ all -> 0x019b }
            r4.f3283f = r3     // Catch:{ all -> 0x019b }
            r4.f3284g = r6     // Catch:{ all -> 0x019b }
            r4.f3285h = r15     // Catch:{ all -> 0x019b }
            r4.f3286i = r6     // Catch:{ all -> 0x019b }
            r4.j = r0     // Catch:{ all -> 0x019b }
            r4.f3289m = r13     // Catch:{ all -> 0x019b }
            java.lang.Object r9 = r3.b(r9, r14, r4)     // Catch:{ all -> 0x019b }
            if (r9 != r5) goto L_0x010d
            return r5
        L_0x010d:
            r10 = r1
            r13 = r6
            r6 = r3
            r3 = r9
            r9 = r15
            r15 = r2
            r2 = r13
        L_0x0114:
            K0.i r3 = (K0.i) r3     // Catch:{ all -> 0x018b }
            r3.getClass()     // Catch:{ all -> 0x018b }
            java.lang.String r14 = "context"
            kotlin.jvm.internal.k.f(r9, r14)     // Catch:{ all -> 0x018b }
            r3.f3303c = r9     // Catch:{ all -> 0x018b }
            java.lang.Throwable r9 = new java.lang.Throwable     // Catch:{ all -> 0x018b }
            r9.<init>()     // Catch:{ all -> 0x018b }
            r3.f3304d = r9     // Catch:{ all -> 0x018b }
            K0.p r9 = r10.f3296a     // Catch:{ all -> 0x018b }
            K0.p r14 = r10.f3297b     // Catch:{ all -> 0x018b }
            if (r9 == r14) goto L_0x0131
            if (r0 == 0) goto L_0x0131
            r0 = 1
            goto L_0x0132
        L_0x0131:
            r0 = 0
        L_0x0132:
            K0.x r9 = new K0.x     // Catch:{ all -> 0x018b }
            r9.<init>(r3, r0)     // Catch:{ all -> 0x018b }
            r2.f20330a = r9     // Catch:{ all -> 0x018b }
            java.lang.Object r0 = r13.f20330a     // Catch:{ all -> 0x018b }
            if (r0 == 0) goto L_0x018f
            K0.x r0 = (K0.x) r0     // Catch:{ all -> 0x018b }
            K0.a r2 = new K0.a     // Catch:{ all -> 0x018b }
            r2.<init>(r0)     // Catch:{ all -> 0x018b }
            java.lang.ThreadLocal r3 = r10.f3298c     // Catch:{ all -> 0x018b }
            kotlin.jvm.internal.k.f(r3, r8)     // Catch:{ all -> 0x018b }
            k8.w r8 = new k8.w     // Catch:{ all -> 0x018b }
            r8.<init>(r0, r3)     // Catch:{ all -> 0x018b }
            L7.i r0 = Q2.e.w(r2, r8)     // Catch:{ all -> 0x018b }
            K0.g r2 = new K0.g     // Catch:{ all -> 0x018b }
            r2.<init>(r15, r13, r11)     // Catch:{ all -> 0x018b }
            r4.f3281d = r6     // Catch:{ all -> 0x018b }
            r4.f3282e = r13     // Catch:{ all -> 0x018b }
            r4.f3283f = r11     // Catch:{ all -> 0x018b }
            r4.f3284g = r11     // Catch:{ all -> 0x018b }
            r4.f3285h = r11     // Catch:{ all -> 0x018b }
            r4.f3286i = r11     // Catch:{ all -> 0x018b }
            r4.f3289m = r12     // Catch:{ all -> 0x018b }
            java.lang.Object r3 = f8.C0966w.z(r0, r2, r4)     // Catch:{ all -> 0x018b }
            if (r3 != r5) goto L_0x016c
            return r5
        L_0x016c:
            r4 = r6
            r2 = r13
        L_0x016e:
            java.lang.Object r0 = r2.f20330a     // Catch:{ all -> 0x018a }
            K0.x r0 = (K0.x) r0     // Catch:{ all -> 0x018a }
            if (r0 == 0) goto L_0x018a
            K0.i r2 = r0.f3369a     // Catch:{ all -> 0x018a }
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f3372d     // Catch:{ all -> 0x018a }
            r5 = 1
            r6 = 0
            boolean r0 = r0.compareAndSet(r6, r5)     // Catch:{ all -> 0x018a }
            if (r0 == 0) goto L_0x0183
            com.google.android.gms.internal.measurement.A1.h(r2, r7)     // Catch:{ SQLException -> 0x0183 }
        L_0x0183:
            r2.f3303c = r11     // Catch:{ all -> 0x018a }
            r2.f3304d = r11     // Catch:{ all -> 0x018a }
            r4.e(r2)     // Catch:{ all -> 0x018a }
        L_0x018a:
            return r3
        L_0x018b:
            r0 = move-exception
            r2 = r0
            r4 = r6
            goto L_0x019d
        L_0x018f:
            java.lang.String r0 = "Required value was null."
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x018b }
            r2.<init>(r0)     // Catch:{ all -> 0x018b }
            throw r2     // Catch:{ all -> 0x018b }
        L_0x0197:
            r2 = r0
            r4 = r3
            r13 = r6
            goto L_0x019d
        L_0x019b:
            r0 = move-exception
            goto L_0x0197
        L_0x019d:
            throw r2     // Catch:{ all -> 0x019e }
        L_0x019e:
            r0 = move-exception
            r3 = r0
            java.lang.Object r0 = r13.f20330a     // Catch:{ all -> 0x01bd }
            K0.x r0 = (K0.x) r0     // Catch:{ all -> 0x01bd }
            if (r0 == 0) goto L_0x01c1
            java.util.concurrent.atomic.AtomicBoolean r5 = r0.f3372d     // Catch:{ all -> 0x01bd }
            r6 = 1
            r8 = 0
            boolean r5 = r5.compareAndSet(r8, r6)     // Catch:{ all -> 0x01bd }
            K0.i r0 = r0.f3369a
            if (r5 == 0) goto L_0x01b5
            com.google.android.gms.internal.measurement.A1.h(r0, r7)     // Catch:{ SQLException -> 0x01b5 }
        L_0x01b5:
            r0.f3303c = r11     // Catch:{ all -> 0x01bd }
            r0.f3304d = r11     // Catch:{ all -> 0x01bd }
            r4.e(r0)     // Catch:{ all -> 0x01bd }
            goto L_0x01c1
        L_0x01bd:
            r0 = move-exception
            android.support.v4.media.session.i.a(r2, r0)
        L_0x01c1:
            throw r3
        L_0x01c2:
            r0 = 21
            java.lang.String r2 = "Connection pool is closed"
            com.google.android.gms.internal.measurement.A1.H(r0, r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.h.z(boolean, V7.p, N7.c):java.lang.Object");
    }

    public h(c cVar, String str, int i6) {
        k.f(str, "fileName");
        int i9 = C0879a.f15903d;
        this.f3300e = a.m(30, C0881c.SECONDS);
        if (i6 > 0) {
            this.f3296a = new p(i6, new c(cVar, str, 0));
            this.f3297b = new p(1, new c(cVar, str, 1));
            return;
        }
        throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
    }
}
