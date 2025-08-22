package d1;

import A1.c;
import I4.w;
import I7.n;
import V3.b;
import V7.l;
import android.content.Context;
import android.support.v4.media.session.h;
import androidx.work.impl.WorkDatabase;
import c1.C0433b;
import c1.C0443l;
import c1.G;
import c1.I;
import c1.s;
import c1.v;
import f8.C0966w;
import f8.Z;
import g6.C0994j;
import io.sentry.C1219j1;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import l1.C1389b;
import l1.q;
import l1.r;
import n4.C1444b;

public final class E {

    /* renamed from: a  reason: collision with root package name */
    public final q f15565a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f15566b;

    /* renamed from: c  reason: collision with root package name */
    public final String f15567c;

    /* renamed from: d  reason: collision with root package name */
    public final w f15568d;

    /* renamed from: e  reason: collision with root package name */
    public final C0433b f15569e;

    /* renamed from: f  reason: collision with root package name */
    public final G f15570f;

    /* renamed from: g  reason: collision with root package name */
    public final C0836c f15571g;

    /* renamed from: h  reason: collision with root package name */
    public final WorkDatabase f15572h;

    /* renamed from: i  reason: collision with root package name */
    public final r f15573i;
    public final C1389b j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f15574k;

    /* renamed from: l  reason: collision with root package name */
    public final String f15575l;

    /* renamed from: m  reason: collision with root package name */
    public final Z f15576m = C0966w.c();

    public E(C1444b bVar) {
        q qVar = (q) bVar.f20839e;
        this.f15565a = qVar;
        this.f15566b = (Context) bVar.f20841g;
        String str = qVar.f20384a;
        this.f15567c = str;
        this.f15568d = (w) bVar.f20836b;
        C0433b bVar2 = (C0433b) bVar.f20835a;
        this.f15569e = bVar2;
        this.f15570f = bVar2.f9006d;
        this.f15571g = (C0836c) bVar.f20837c;
        WorkDatabase workDatabase = (WorkDatabase) bVar.f20838d;
        this.f15572h = workDatabase;
        this.f15573i = workDatabase.A();
        this.j = workDatabase.v();
        ArrayList arrayList = (ArrayList) bVar.f20840f;
        this.f15574k = arrayList;
        this.f15575l = c.n(h.s("Work [ id=", str, ", tags={ "), n.b0(arrayList, ",", (String) null, (String) null, (l) null, 62), " } ]");
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [androidx.work.WorkerParameters, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(d1.E r19, N7.c r20) {
        /*
            r1 = r19
            r0 = r20
            r3 = 2
            r4 = 3
            r5 = 1
            r6 = 0
            boolean r7 = r0 instanceof d1.C0832B
            if (r7 == 0) goto L_0x001b
            r7 = r0
            d1.B r7 = (d1.C0832B) r7
            int r8 = r7.f15557g
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r8 & r9
            if (r10 == 0) goto L_0x001b
            int r8 = r8 - r9
            r7.f15557g = r8
            goto L_0x0020
        L_0x001b:
            d1.B r7 = new d1.B
            r7.<init>(r1, r0)
        L_0x0020:
            java.lang.Object r0 = r7.f15555e
            M7.a r8 = M7.a.f4149a
            int r9 = r7.f15557g
            if (r9 == 0) goto L_0x003c
            if (r9 != r5) goto L_0x0034
            d1.E r1 = r7.f15554d
            com.bumptech.glide.c.p(r0)     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            goto L_0x01f9
        L_0x0031:
            r0 = move-exception
            goto L_0x0217
        L_0x0034:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003c:
            com.bumptech.glide.c.p(r0)
            c1.b r9 = r1.f15569e
            c1.G r0 = r9.f9013l
            r0.getClass()
            boolean r10 = B8.g.k()
            l1.q r11 = r1.f15565a
            java.lang.String r12 = r11.x
            if (r10 == 0) goto L_0x00a3
            if (r12 == 0) goto L_0x00a3
            int r0 = r11.hashCode()
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 29
            if (r14 < r15) goto L_0x0064
            java.lang.String r3 = B8.g.y(r12)
            W0.a.a(r0, r3)
            goto L_0x00a3
        L_0x0064:
            java.lang.String r14 = B8.g.y(r12)
            java.lang.String r15 = "asyncTraceBegin"
            java.lang.reflect.Method r16 = B8.g.f444c     // Catch:{ Exception -> 0x0085 }
            if (r16 != 0) goto L_0x0087
            java.lang.Class<android.os.Trace> r2 = android.os.Trace.class
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ Exception -> 0x0085 }
            java.lang.Class r17 = java.lang.Long.TYPE     // Catch:{ Exception -> 0x0085 }
            r13[r6] = r17     // Catch:{ Exception -> 0x0085 }
            java.lang.Class<java.lang.String> r17 = java.lang.String.class
            r13[r5] = r17     // Catch:{ Exception -> 0x0085 }
            java.lang.Class r17 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0085 }
            r13[r3] = r17     // Catch:{ Exception -> 0x0085 }
            java.lang.reflect.Method r2 = r2.getMethod(r15, r13)     // Catch:{ Exception -> 0x0085 }
            B8.g.f444c = r2     // Catch:{ Exception -> 0x0085 }
            goto L_0x0087
        L_0x0085:
            r0 = move-exception
            goto L_0x00a0
        L_0x0087:
            java.lang.reflect.Method r2 = B8.g.f444c     // Catch:{ Exception -> 0x0085 }
            long r17 = B8.g.f442a     // Catch:{ Exception -> 0x0085 }
            java.lang.Long r13 = java.lang.Long.valueOf(r17)     // Catch:{ Exception -> 0x0085 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ Exception -> 0x0085 }
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0085 }
            r4[r6] = r13     // Catch:{ Exception -> 0x0085 }
            r4[r5] = r14     // Catch:{ Exception -> 0x0085 }
            r4[r3] = r0     // Catch:{ Exception -> 0x0085 }
            r3 = 0
            r2.invoke(r3, r4)     // Catch:{ Exception -> 0x0085 }
            goto L_0x00a3
        L_0x00a0:
            B8.g.j(r0)
        L_0x00a3:
            d1.u r0 = new d1.u
            r0.<init>(r1, r6)
            androidx.work.impl.WorkDatabase r2 = r1.f15572h
            A6.f r3 = new A6.f
            r4 = 7
            r3.<init>(r0, r4)
            java.lang.Object r0 = r2.s(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            java.lang.String r3 = "shouldExit"
            kotlin.jvm.internal.k.e(r0, r3)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00c8
            d1.x r8 = new d1.x
            r8.<init>()
            goto L_0x0231
        L_0x00c8:
            boolean r0 = r11.d()
            java.lang.String r3 = r1.f15567c
            if (r0 == 0) goto L_0x00d4
            c1.l r0 = r11.f20388e
            goto L_0x015e
        L_0x00d4:
            c1.G r0 = r9.f9008f
            r0.getClass()
            java.lang.String r0 = r11.f20387d
            java.lang.String r4 = "className"
            kotlin.jvm.internal.k.f(r0, r4)
            int r4 = c1.p.f9044a
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x00fa }
            java.lang.Class[] r4 = new java.lang.Class[r6]     // Catch:{ Exception -> 0x00fa }
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r4)     // Catch:{ Exception -> 0x00fa }
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x00fa }
            java.lang.Object r0 = r0.newInstance(r4)     // Catch:{ Exception -> 0x00fa }
            java.lang.String r4 = "null cannot be cast to non-null type androidx.work.InputMerger"
            kotlin.jvm.internal.k.d(r0, r4)     // Catch:{ Exception -> 0x00fa }
            androidx.work.OverwritingInputMerger r0 = (androidx.work.OverwritingInputMerger) r0     // Catch:{ Exception -> 0x00fa }
            goto L_0x0102
        L_0x00fa:
            c1.G r0 = c1.G.b()
            r0.getClass()
            r0 = 0
        L_0x0102:
            if (r0 != 0) goto L_0x0114
            int r0 = d1.F.f15577a
            c1.G r0 = c1.G.b()
            r0.getClass()
            d1.v r8 = new d1.v
            r8.<init>()
            goto L_0x0231
        L_0x0114:
            c1.l r0 = r11.f20388e
            java.util.List r0 = V3.b.F(r0)
            l1.r r4 = r1.f15573i
            g6.j r4 = (g6.C0994j) r4
            java.util.List r4 = r4.getInputsFromPrerequisites(r3)
            java.util.ArrayList r0 = I7.n.g0(r0, r4)
            c1.i r4 = new c1.i
            r4.<init>(r6)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0134:
            boolean r13 = r0.hasNext()
            if (r13 == 0) goto L_0x014f
            java.lang.Object r13 = r0.next()
            c1.l r13 = (c1.C0443l) r13
            java.util.HashMap r13 = r13.f9037a
            java.util.Map r13 = java.util.Collections.unmodifiableMap(r13)
            java.lang.String r14 = "unmodifiableMap(values)"
            kotlin.jvm.internal.k.e(r13, r14)
            r6.putAll(r13)
            goto L_0x0134
        L_0x014f:
            r4.b(r6)
            c1.l r0 = new c1.l
            java.util.LinkedHashMap r4 = r4.f9033a
            r0.<init>((java.util.LinkedHashMap) r4)
            c1.j r4 = c1.C0443l.f9035b
            r4.toByteArrayInternalV1(r0)
        L_0x015e:
            androidx.work.WorkerParameters r4 = new androidx.work.WorkerParameters
            java.util.UUID r3 = java.util.UUID.fromString(r3)
            m1.p r6 = new m1.p
            m1.o r6 = new m1.o
            d1.c r13 = r1.f15571g
            I4.w r14 = r1.f15568d
            r6.<init>(r2, r13, r14)
            r4.<init>()
            r4.f7950a = r3
            r4.f7951b = r0
            java.util.HashSet r0 = new java.util.HashSet
            java.util.ArrayList r3 = r1.f15574k
            r0.<init>(r3)
            java.util.concurrent.ExecutorService r0 = r9.f9003a
            r4.f7952c = r0
            f8.r r0 = r9.f9004b
            r4.f7953d = r0
            r4.f7954e = r14
            c1.G r0 = r9.f9007e
            r4.f7955f = r0
            android.content.Context r3 = r1.f15566b     // Catch:{ all -> 0x0223 }
            java.lang.String r9 = r11.f20386c     // Catch:{ all -> 0x0223 }
            c1.w r0 = r0.a(r3, r9, r4)     // Catch:{ all -> 0x0223 }
            r0.f9056d = r5
            L7.i r3 = r7.f4370b
            kotlin.jvm.internal.k.c(r3)
            f8.s r4 = f8.C0962s.f16272b
            L7.g r3 = r3.u(r4)
            kotlin.jvm.internal.k.c(r3)
            f8.X r3 = (f8.X) r3
            d1.C r4 = new d1.C
            r4.<init>(r0, r10, r12, r1)
            r3.d(r4)
            d1.u r4 = new d1.u
            r4.<init>(r1, r5)
            A6.f r9 = new A6.f
            r10 = 7
            r9.<init>(r4, r10)
            java.lang.Object r2 = r2.s(r9)
            java.lang.String r4 = "workDatabase.runInTransa…e\n            }\n        )"
            kotlin.jvm.internal.k.e(r2, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x01cf
            d1.x r8 = new d1.x
            r8.<init>()
            goto L_0x0231
        L_0x01cf:
            boolean r2 = r3.isCancelled()
            if (r2 == 0) goto L_0x01db
            d1.x r8 = new d1.x
            r8.<init>()
            goto L_0x0231
        L_0x01db:
            java.lang.String r2 = "workTaskExecutor.getMainThreadExecutor()"
            java.lang.Object r3 = r14.f2686e
            H2.m r3 = (H2.m) r3
            kotlin.jvm.internal.k.e(r3, r2)
            f8.r r2 = f8.C0966w.j(r3)
            d1.D r3 = new d1.D     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            r4 = 0
            r3.<init>(r1, r0, r6, r4)     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            r7.f15554d = r1     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            r7.f15557g = r5     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            java.lang.Object r0 = f8.C0966w.z(r2, r3, r7)     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            if (r0 != r8) goto L_0x01f9
            goto L_0x0231
        L_0x01f9:
            c1.v r0 = (c1.v) r0     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            d1.w r8 = new d1.w     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            java.lang.String r2 = "result"
            kotlin.jvm.internal.k.e(r0, r2)     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            r8.<init>(r0)     // Catch:{ CancellationException -> 0x0031, all -> 0x0206 }
            goto L_0x0231
        L_0x0206:
            int r0 = d1.F.f15577a
            c1.G r0 = c1.G.b()
            java.lang.String r1 = r1.f15575l
            r0.getClass()
            d1.v r8 = new d1.v
            r8.<init>()
            goto L_0x0231
        L_0x0217:
            int r2 = d1.F.f15577a
            c1.G r2 = c1.G.b()
            java.lang.String r1 = r1.f15575l
            r2.getClass()
            throw r0
        L_0x0223:
            int r0 = d1.F.f15577a
            c1.G r0 = c1.G.b()
            r0.getClass()
            d1.v r8 = new d1.v
            r8.<init>()
        L_0x0231:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.E.a(d1.E, N7.c):java.lang.Object");
    }

    public final void b(int i6) {
        I i9 = I.f8974a;
        C0994j jVar = (C0994j) this.f15573i;
        String str = this.f15567c;
        jVar.setState(i9, str);
        this.f15570f.getClass();
        jVar.setLastEnqueueTime(str, System.currentTimeMillis());
        jVar.resetWorkSpecNextScheduleTimeOverride(str, this.f15565a.f20404v);
        jVar.markWorkSpecScheduled(str, -1);
        jVar.setStopReason(str, i6);
    }

    public final void c() {
        this.f15570f.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0994j jVar = (C0994j) this.f15573i;
        String str = this.f15567c;
        jVar.setLastEnqueueTime(str, currentTimeMillis);
        jVar.setState(I.f8974a, str);
        jVar.resetWorkSpecRunAttemptCount(str);
        jVar.resetWorkSpecNextScheduleTimeOverride(str, this.f15565a.f20404v);
        jVar.incrementPeriodCount(str);
        jVar.markWorkSpecScheduled(str, -1);
    }

    public final void d(v vVar) {
        k.f(vVar, "result");
        String str = this.f15567c;
        ArrayList H8 = b.H(str);
        while (true) {
            boolean isEmpty = H8.isEmpty();
            r rVar = this.f15573i;
            if (!isEmpty) {
                String str2 = (String) n.j0(H8);
                C0994j jVar = (C0994j) rVar;
                if (jVar.getState(str2) != I.f8979f) {
                    jVar.setState(I.f8977d, str2);
                }
                H8.addAll(((C1219j1) this.j).getDependentWorkIds(str2));
            } else {
                C0443l lVar = ((s) vVar).f9051a;
                k.e(lVar, "failure.outputData");
                C0994j jVar2 = (C0994j) rVar;
                jVar2.resetWorkSpecNextScheduleTimeOverride(str, this.f15565a.f20404v);
                jVar2.setOutput(str, lVar);
                return;
            }
        }
    }
}
