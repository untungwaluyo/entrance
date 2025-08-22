package i8;

import L7.j;
import h8.d;
import j8.C1311i;
import j8.q;
import k8.u;

/* renamed from: i8.C  reason: case insensitive filesystem */
public abstract class C1124C {

    /* renamed from: a  reason: collision with root package name */
    public static final u f17464a = new u("NO_VALUE", 0);

    /* renamed from: b  reason: collision with root package name */
    public static final u f17465b = new u("NONE", 0);

    /* renamed from: c  reason: collision with root package name */
    public static final u f17466c = new u("PENDING", 0);

    /* JADX WARNING: type inference failed for: r0v2, types: [N7.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(i8.C1129H r4, M4.H r5, java.lang.Throwable r6, N7.c r7) {
        /*
            boolean r0 = r7 instanceof i8.C1140k
            if (r0 == 0) goto L_0x0013
            r0 = r7
            i8.k r0 = (i8.C1140k) r0
            int r1 = r0.f17508f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17508f = r1
            goto L_0x0018
        L_0x0013:
            i8.k r0 = new i8.k
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f17507e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17508f
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Throwable r6 = r0.f17506d
            com.bumptech.glide.c.p(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x0041
        L_0x0029:
            r4 = move-exception
            goto L_0x0044
        L_0x002b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0033:
            com.bumptech.glide.c.p(r7)
            r0.f17506d = r6     // Catch:{ all -> 0x0029 }
            r0.f17508f = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r4 = r5.a(r4, r6, r0)     // Catch:{ all -> 0x0029 }
            if (r4 != r1) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            H7.r r1 = H7.r.f2055a
        L_0x0043:
            return r1
        L_0x0044:
            if (r6 == 0) goto L_0x004b
            if (r6 == r4) goto L_0x004b
            android.support.v4.media.session.i.a(r4, r6)
        L_0x004b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1124C.a(i8.H, M4.H, java.lang.Throwable, N7.c):java.lang.Object");
    }

    public static final void b(Object[] objArr, long j, Object obj) {
        objArr[(objArr.length - 1) & ((int) j)] = obj;
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v2, types: [N7.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable c(i8.C1136g r5, i8.C1137h r6, N7.c r7) {
        /*
            boolean r0 = r7 instanceof i8.C1145p
            if (r0 == 0) goto L_0x0013
            r0 = r7
            i8.p r0 = (i8.C1145p) r0
            int r1 = r0.f17529f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17529f = r1
            goto L_0x0018
        L_0x0013:
            i8.p r0 = new i8.p
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f17528e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17529f
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.jvm.internal.t r5 = r0.f17527d
            com.bumptech.glide.c.p(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x004d
        L_0x0029:
            r6 = move-exception
            r1 = r6
            goto L_0x0052
        L_0x002c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0034:
            com.bumptech.glide.c.p(r7)
            kotlin.jvm.internal.t r7 = new kotlin.jvm.internal.t
            r7.<init>()
            I0.p r2 = new I0.p     // Catch:{ all -> 0x004f }
            r4 = 3
            r2.<init>(r6, r7, r4)     // Catch:{ all -> 0x004f }
            r0.f17527d = r7     // Catch:{ all -> 0x004f }
            r0.f17529f = r3     // Catch:{ all -> 0x004f }
            java.lang.Object r5 = r5.b(r2, r0)     // Catch:{ all -> 0x004f }
            if (r5 != r1) goto L_0x004d
            goto L_0x0084
        L_0x004d:
            r1 = 0
            goto L_0x0084
        L_0x004f:
            r5 = move-exception
            r1 = r5
            r5 = r7
        L_0x0052:
            java.lang.Object r5 = r5.f20330a
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto L_0x005e
            boolean r6 = r5.equals(r1)
            if (r6 != 0) goto L_0x0081
        L_0x005e:
            L7.i r6 = r0.f4370b
            kotlin.jvm.internal.k.c(r6)
            f8.s r7 = f8.C0962s.f16272b
            L7.g r6 = r6.u(r7)
            f8.X r6 = (f8.X) r6
            if (r6 == 0) goto L_0x0082
            boolean r7 = r6.isCancelled()
            if (r7 != 0) goto L_0x0074
            goto L_0x0082
        L_0x0074:
            java.util.concurrent.CancellationException r6 = r6.t()
            if (r6 == 0) goto L_0x0082
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0081
            goto L_0x0082
        L_0x0081:
            throw r1
        L_0x0082:
            if (r5 != 0) goto L_0x0085
        L_0x0084:
            return r1
        L_0x0085:
            boolean r6 = r1 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L_0x008d
            android.support.v4.media.session.i.a(r5, r1)
            throw r5
        L_0x008d:
            android.support.v4.media.session.i.a(r1, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1124C.c(i8.g, i8.h, N7.c):java.io.Serializable");
    }

    public static final C1136g d(C1136g gVar) {
        d dVar = d.f17159b;
        boolean z9 = gVar instanceof q;
        j jVar = j.f3822a;
        if (z9) {
            return ((q) gVar).a(jVar, 0, dVar);
        }
        return new C1311i(gVar, jVar, 0, dVar, 0);
    }

    public static final C1136g e(C1136g gVar) {
        if (gVar instanceof C1154y) {
            return gVar;
        }
        if (!(gVar instanceof C1135f)) {
            return new C1135f(gVar);
        }
        ((C1135f) gVar).getClass();
        return gVar;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [N7.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ab, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ac, code lost:
        if (r10 != false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00b0, code lost:
        if ((r8 instanceof java.util.concurrent.CancellationException) != false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00b2, code lost:
        r3 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00b5, code lost:
        if (r3 == null) goto L_0x00b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00b7, code lost:
        r3 = new java.util.concurrent.CancellationException("Channel was consumed, consumer had failed");
        r3.initCause(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c1, code lost:
        r9.a(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c4, code lost:
        throw r11;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0067 A[Catch:{ all -> 0x00ab }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0068 A[Catch:{ all -> 0x00ab }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0074 A[Catch:{ all -> 0x00ab }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object f(i8.C1137h r8, h8.y r9, boolean r10, N7.c r11) {
        /*
            boolean r0 = r11 instanceof i8.C1138i
            if (r0 == 0) goto L_0x0013
            r0 = r11
            i8.i r0 = (i8.C1138i) r0
            int r1 = r0.f17503i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17503i = r1
            goto L_0x0018
        L_0x0013:
            i8.i r0 = new i8.i
            r0.<init>(r11)
        L_0x0018:
            java.lang.Object r11 = r0.f17502h
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17503i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x004c
            if (r2 == r5) goto L_0x0040
            if (r2 != r4) goto L_0x0038
            boolean r10 = r0.f17501g
            h8.e r8 = r0.f17500f
            h8.y r9 = r0.f17499e
            i8.h r2 = r0.f17498d
            com.bumptech.glide.c.p(r11)     // Catch:{ all -> 0x0035 }
        L_0x0032:
            r11 = r8
            r8 = r2
            goto L_0x0057
        L_0x0035:
            r8 = move-exception
            goto L_0x00aa
        L_0x0038:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0040:
            boolean r10 = r0.f17501g
            h8.e r8 = r0.f17500f
            h8.y r9 = r0.f17499e
            i8.h r2 = r0.f17498d
            com.bumptech.glide.c.p(r11)     // Catch:{ all -> 0x0035 }
            goto L_0x006c
        L_0x004c:
            com.bumptech.glide.c.p(r11)
            boolean r11 = r8 instanceof i8.C1129H
            if (r11 != 0) goto L_0x00c5
            h8.e r11 = r9.iterator()     // Catch:{ all -> 0x0035 }
        L_0x0057:
            r0.f17498d = r8     // Catch:{ all -> 0x0035 }
            r0.f17499e = r9     // Catch:{ all -> 0x0035 }
            r0.f17500f = r11     // Catch:{ all -> 0x0035 }
            r0.f17501g = r10     // Catch:{ all -> 0x0035 }
            r0.f17503i = r5     // Catch:{ all -> 0x0035 }
            java.lang.Object r2 = r11.b(r0)     // Catch:{ all -> 0x0035 }
            if (r2 != r1) goto L_0x0068
            return r1
        L_0x0068:
            r7 = r2
            r2 = r8
            r8 = r11
            r11 = r7
        L_0x006c:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ all -> 0x0035 }
            boolean r11 = r11.booleanValue()     // Catch:{ all -> 0x0035 }
            if (r11 == 0) goto L_0x00a2
            java.lang.Object r11 = r8.f17162a     // Catch:{ all -> 0x0035 }
            k8.u r6 = h8.k.f17197p     // Catch:{ all -> 0x0035 }
            if (r11 == r6) goto L_0x009a
            r8.f17162a = r6     // Catch:{ all -> 0x0035 }
            k8.u r6 = h8.k.f17193l     // Catch:{ all -> 0x0035 }
            if (r11 == r6) goto L_0x0091
            r0.f17498d = r2     // Catch:{ all -> 0x0035 }
            r0.f17499e = r9     // Catch:{ all -> 0x0035 }
            r0.f17500f = r8     // Catch:{ all -> 0x0035 }
            r0.f17501g = r10     // Catch:{ all -> 0x0035 }
            r0.f17503i = r4     // Catch:{ all -> 0x0035 }
            java.lang.Object r11 = r2.c(r11, r0)     // Catch:{ all -> 0x0035 }
            if (r11 != r1) goto L_0x0032
            return r1
        L_0x0091:
            h8.i r8 = r8.f17164c     // Catch:{ all -> 0x0035 }
            java.lang.Throwable r8 = r8.t()     // Catch:{ all -> 0x0035 }
            int r11 = k8.t.f20307a     // Catch:{ all -> 0x0035 }
            throw r8     // Catch:{ all -> 0x0035 }
        L_0x009a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0035 }
            java.lang.String r11 = "`hasNext()` has not been invoked"
            r8.<init>(r11)     // Catch:{ all -> 0x0035 }
            throw r8     // Catch:{ all -> 0x0035 }
        L_0x00a2:
            if (r10 == 0) goto L_0x00a7
            r9.a(r3)
        L_0x00a7:
            H7.r r8 = H7.r.f2055a
            return r8
        L_0x00aa:
            throw r8     // Catch:{ all -> 0x00ab }
        L_0x00ab:
            r11 = move-exception
            if (r10 == 0) goto L_0x00c4
            boolean r10 = r8 instanceof java.util.concurrent.CancellationException
            if (r10 == 0) goto L_0x00b5
            r3 = r8
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L_0x00b5:
            if (r3 != 0) goto L_0x00c1
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r10 = "Channel was consumed, consumer had failed"
            r3.<init>(r10)
            r3.initCause(r8)
        L_0x00c1:
            r9.a(r3)
        L_0x00c4:
            throw r11
        L_0x00c5:
            i8.H r8 = (i8.C1129H) r8
            java.lang.Throwable r8 = r8.f17479a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1124C.f(i8.h, h8.y, boolean, N7.c):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r7v4, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v2, types: [N7.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object g(i8.C1136g r6, N7.c r7) {
        /*
            boolean r0 = r7 instanceof i8.C1152w
            if (r0 == 0) goto L_0x0013
            r0 = r7
            i8.w r0 = (i8.C1152w) r0
            int r1 = r0.f17558g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17558g = r1
            goto L_0x0018
        L_0x0013:
            i8.w r0 = new i8.w
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f17557f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17558g
            k8.u r3 = j8.C1305c.f19737b
            r4 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            M4.F r6 = r0.f17556e
            kotlin.jvm.internal.t r1 = r0.f17555d
            com.bumptech.glide.c.p(r7)     // Catch:{ a -> 0x002d }
            goto L_0x0066
        L_0x002d:
            r7 = move-exception
            goto L_0x005a
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            com.bumptech.glide.c.p(r7)
            kotlin.jvm.internal.t r7 = new kotlin.jvm.internal.t
            r7.<init>()
            r7.f20330a = r3
            M4.F r2 = new M4.F
            r5 = 2
            r2.<init>(r7, r5)
            r0.f17555d = r7     // Catch:{ a -> 0x0056 }
            r0.f17556e = r2     // Catch:{ a -> 0x0056 }
            r0.f17558g = r4     // Catch:{ a -> 0x0056 }
            java.lang.Object r6 = r6.b(r2, r0)     // Catch:{ a -> 0x0056 }
            if (r6 != r1) goto L_0x0054
            goto L_0x006a
        L_0x0054:
            r1 = r7
            goto L_0x0066
        L_0x0056:
            r6 = move-exception
            r1 = r7
            r7 = r6
            r6 = r2
        L_0x005a:
            i8.h r2 = r7.f19732a
            if (r2 != r6) goto L_0x0073
            L7.i r6 = r0.f4370b
            kotlin.jvm.internal.k.c(r6)
            f8.C0966w.h(r6)
        L_0x0066:
            java.lang.Object r1 = r1.f20330a
            if (r1 == r3) goto L_0x006b
        L_0x006a:
            return r1
        L_0x006b:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L_0x0073:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1124C.g(i8.g, N7.c):java.lang.Object");
    }
}
