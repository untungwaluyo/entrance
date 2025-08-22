package androidx.work.impl.workers;

import L7.d;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c1.C0439h;
import f8.C0966w;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.k;
import o1.C1481b;

public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* renamed from: g  reason: collision with root package name */
    public final WorkerParameters f7976g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "appContext");
        k.f(workerParameters, "workerParameters");
        this.f7976g = workerParameters;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object d(androidx.work.impl.workers.ConstraintTrackingWorker r4, c1.w r5, h1.n r6, l1.q r7, N7.c r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof o1.C1482c
            if (r0 == 0) goto L_0x0016
            r0 = r8
            o1.c r0 = (o1.C1482c) r0
            int r1 = r0.f21138f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f21138f = r1
            goto L_0x001b
        L_0x0016:
            o1.c r0 = new o1.c
            r0.<init>(r4, r8)
        L_0x001b:
            java.lang.Object r4 = r0.f21136d
            M7.a r8 = M7.a.f4149a
            int r1 = r0.f21138f
            r2 = 1
            if (r1 == 0) goto L_0x0032
            if (r1 != r2) goto L_0x002a
            com.bumptech.glide.c.p(r4)
            goto L_0x004d
        L_0x002a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0032:
            com.bumptech.glide.c.p(r4)
            o1.e r4 = new o1.e
            r1 = 0
            r4.<init>(r5, r6, r7, r1)
            r0.f21138f = r2
            k8.r r5 = new k8.r
            L7.i r6 = r0.getContext()
            r5.<init>(r0, r6)
            java.lang.Object r4 = Q2.e.A(r5, r2, r5, r4)
            if (r4 != r8) goto L_0x004d
            goto L_0x0053
        L_0x004d:
            java.lang.String r5 = "delegate: ListenableWork….cancel()\n        }\n    }"
            kotlin.jvm.internal.k.e(r4, r5)
            r8 = r4
        L_0x0053:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.d(androidx.work.impl.workers.ConstraintTrackingWorker, c1.w, h1.n, l1.q, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object e(androidx.work.impl.workers.ConstraintTrackingWorker r15, N7.c r16) {
        /*
            r7 = r15
            r0 = r16
            androidx.work.WorkerParameters r1 = r7.f7976g
            boolean r2 = r0 instanceof o1.f
            if (r2 == 0) goto L_0x0019
            r2 = r0
            o1.f r2 = (o1.f) r2
            int r3 = r2.f21154h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.f21154h = r3
        L_0x0017:
            r0 = r2
            goto L_0x001f
        L_0x0019:
            o1.f r2 = new o1.f
            r2.<init>(r15, r0)
            goto L_0x0017
        L_0x001f:
            java.lang.Object r2 = r0.f21152f
            M7.a r8 = M7.a.f4149a
            int r3 = r0.f21154h
            r9 = 1
            if (r3 == 0) goto L_0x003f
            if (r3 != r9) goto L_0x0037
            c1.w r1 = r0.f21151e
            androidx.work.impl.workers.ConstraintTrackingWorker r3 = r0.f21150d
            com.bumptech.glide.c.p(r2)     // Catch:{ CancellationException -> 0x0033 }
            goto L_0x00ea
        L_0x0033:
            r0 = move-exception
            r7 = r3
            goto L_0x00f1
        L_0x0037:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003f:
            com.bumptech.glide.c.p(r2)
            androidx.work.WorkerParameters r2 = r7.f9054b
            c1.l r3 = r2.f7951b
            r3.getClass()
            java.util.HashMap r3 = r3.f9037a
            java.lang.String r4 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"
            java.lang.Object r3 = r3.get(r4)
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L_0x0058
            java.lang.String r3 = (java.lang.String) r3
            goto L_0x0059
        L_0x0058:
            r3 = 0
        L_0x0059:
            if (r3 == 0) goto L_0x014d
            int r4 = r3.length()
            if (r4 != 0) goto L_0x0063
            goto L_0x014d
        L_0x0063:
            android.content.Context r4 = r7.f9053a
            d1.r r5 = d1.r.F(r4)
            androidx.work.impl.WorkDatabase r6 = r5.f15635e
            l1.r r6 = r6.A()
            java.util.UUID r10 = r2.f7950a
            java.lang.String r10 = r10.toString()
            java.lang.String r11 = "id.toString()"
            kotlin.jvm.internal.k.e(r10, r11)
            g6.j r6 = (g6.C0994j) r6
            l1.q r6 = r6.getWorkSpec(r10)
            if (r6 != 0) goto L_0x0089
            c1.s r8 = new c1.s
            r8.<init>()
            goto L_0x015b
        L_0x0089:
            h1.n r10 = new h1.n
            java.lang.String r11 = "workManagerImpl.trackers"
            D8.a r12 = r5.f15641l
            kotlin.jvm.internal.k.e(r12, r11)
            r10.<init>(r12)
            boolean r11 = r10.b(r6)
            if (r11 != 0) goto L_0x00ab
            int r0 = o1.k.f21166a
            c1.G r0 = c1.G.b()
            r0.getClass()
            c1.t r8 = new c1.t
            r8.<init>()
            goto L_0x015b
        L_0x00ab:
            int r11 = o1.k.f21166a
            c1.G r11 = c1.G.b()
            r11.getClass()
            c1.G r2 = r2.f7955f     // Catch:{ all -> 0x0139 }
            java.lang.String r11 = "applicationContext"
            kotlin.jvm.internal.k.e(r4, r11)     // Catch:{ all -> 0x0139 }
            c1.w r11 = r2.a(r4, r3, r1)     // Catch:{ all -> 0x0139 }
            I4.w r1 = r1.f7954e
            java.lang.Object r1 = r1.f2686e
            H2.m r1 = (H2.m) r1
            java.lang.String r2 = "workerParameters.taskExecutor.mainThreadExecutor"
            kotlin.jvm.internal.k.e(r1, r2)
            f8.r r12 = f8.C0966w.j(r1)     // Catch:{ CancellationException -> 0x00ef }
            o1.g r13 = new o1.g     // Catch:{ CancellationException -> 0x00ef }
            r14 = 0
            r1 = r13
            r2 = r15
            r3 = r11
            r4 = r10
            r5 = r6
            r6 = r14
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ CancellationException -> 0x00ef }
            r0.f21150d = r7     // Catch:{ CancellationException -> 0x00ef }
            r0.f21151e = r11     // Catch:{ CancellationException -> 0x00ef }
            r0.f21154h = r9     // Catch:{ CancellationException -> 0x00ef }
            java.lang.Object r2 = f8.C0966w.z(r12, r13, r0)     // Catch:{ CancellationException -> 0x00ef }
            if (r2 != r8) goto L_0x00e8
            goto L_0x015b
        L_0x00e8:
            r3 = r7
            r1 = r11
        L_0x00ea:
            c1.v r2 = (c1.v) r2     // Catch:{ CancellationException -> 0x0033 }
            r8 = r2
            goto L_0x015b
        L_0x00ef:
            r0 = move-exception
            r1 = r11
        L_0x00f1:
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f9055c
            int r2 = r2.get()
            r3 = -256(0xffffffffffffff00, float:NaN)
            if (r2 == r3) goto L_0x00fc
            goto L_0x0100
        L_0x00fc:
            boolean r2 = r0 instanceof o1.C1480a
            if (r2 == 0) goto L_0x012d
        L_0x0100:
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r2 >= r4) goto L_0x0109
            r2 = -512(0xfffffffffffffe00, float:NaN)
            goto L_0x011f
        L_0x0109:
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f9055c
            int r4 = r2.get()
            if (r4 == r3) goto L_0x0116
            int r2 = r2.get()
            goto L_0x011f
        L_0x0116:
            boolean r2 = r0 instanceof o1.C1480a
            if (r2 == 0) goto L_0x0125
            r2 = r0
            o1.a r2 = (o1.C1480a) r2
            int r2 = r2.f21133a
        L_0x011f:
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f9055c
            r1.compareAndSet(r3, r2)
            goto L_0x012d
        L_0x0125:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unreachable"
            r0.<init>(r1)
            throw r0
        L_0x012d:
            boolean r1 = r0 instanceof o1.C1480a
            if (r1 == 0) goto L_0x0138
            c1.t r0 = new c1.t
            r0.<init>()
            r8 = r0
            goto L_0x015b
        L_0x0138:
            throw r0
        L_0x0139:
            int r0 = o1.k.f21166a
            c1.G r0 = c1.G.b()
            r0.getClass()
            c1.b r0 = r5.f15634d
            r0.getClass()
            c1.s r8 = new c1.s
            r8.<init>()
            goto L_0x015b
        L_0x014d:
            int r0 = o1.k.f21166a
            c1.G r0 = c1.G.b()
            r0.getClass()
            c1.s r8 = new c1.s
            r8.<init>()
        L_0x015b:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.e(androidx.work.impl.workers.ConstraintTrackingWorker, N7.c):java.lang.Object");
    }

    public final Object c(C0439h hVar) {
        ExecutorService executorService = this.f9054b.f7952c;
        k.e(executorService, "backgroundExecutor");
        return C0966w.z(C0966w.j(executorService), new C1481b(this, (d) null), hVar);
    }
}
