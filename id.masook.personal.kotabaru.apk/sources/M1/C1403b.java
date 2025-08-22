package m1;

import androidx.work.impl.WorkDatabase;
import c1.G;
import d1.h;
import d1.n;
import d1.r;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: m1.b  reason: case insensitive filesystem */
public abstract class C1403b {
    static {
        G.c("EnqueueRunnable");
    }

    public static void a(n nVar) {
        boolean z9;
        nVar.getClass();
        HashSet hashSet = new HashSet();
        hashSet.addAll(nVar.f15623n);
        HashSet M8 = n.M(nVar);
        Iterator it = hashSet.iterator();
        while (true) {
            if (it.hasNext()) {
                if (M8.contains((String) it.next())) {
                    z9 = true;
                    break;
                }
            } else {
                hashSet.removeAll(nVar.f15623n);
                z9 = false;
                break;
            }
        }
        if (!z9) {
            r rVar = nVar.j;
            WorkDatabase workDatabase = rVar.f15635e;
            workDatabase.c();
            try {
                g.c(workDatabase, rVar.f15634d, nVar);
                boolean b9 = b(nVar);
                workDatabase.t();
                if (b9) {
                    h.b(rVar.f15634d, rVar.f15635e, rVar.f15637g);
                }
            } finally {
                workDatabase.g();
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + nVar + ")");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x019f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(d1.n r40) {
        /*
            r0 = r40
            r40.getClass()
            java.util.HashSet r1 = d1.n.M(r40)
            r2 = 0
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r1 = r1.toArray(r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            d1.r r3 = r0.j
            c1.b r4 = r3.f15634d
            c1.G r4 = r4.f9006d
            r4.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            if (r1 == 0) goto L_0x0026
            int r7 = r1.length
            if (r7 <= 0) goto L_0x0026
            r7 = 1
            goto L_0x0027
        L_0x0026:
            r7 = 0
        L_0x0027:
            c1.I r8 = c1.I.f8976c
            c1.I r9 = c1.I.f8979f
            c1.I r10 = c1.I.f8977d
            androidx.work.impl.WorkDatabase r11 = r3.f15635e
            if (r7 == 0) goto L_0x0068
            int r12 = r1.length
            r13 = 0
            r14 = 1
            r15 = 0
            r16 = 0
        L_0x0037:
            if (r13 >= r12) goto L_0x006c
            r2 = r1[r13]
            l1.r r17 = r11.A()
            r6 = r17
            g6.j r6 = (g6.C0994j) r6
            l1.q r2 = r6.getWorkSpec(r2)
            if (r2 != 0) goto L_0x0054
            c1.G r1 = c1.G.b()
            r1.getClass()
        L_0x0050:
            r1 = 1
            r2 = 0
            goto L_0x030e
        L_0x0054:
            c1.I r2 = r2.f20385b
            if (r2 != r8) goto L_0x005a
            r6 = 1
            goto L_0x005b
        L_0x005a:
            r6 = 0
        L_0x005b:
            r14 = r14 & r6
            if (r2 != r10) goto L_0x0061
            r16 = 1
            goto L_0x0064
        L_0x0061:
            if (r2 != r9) goto L_0x0064
            r15 = 1
        L_0x0064:
            int r13 = r13 + 1
            r2 = 0
            goto L_0x0037
        L_0x0068:
            r14 = 1
            r15 = 0
            r16 = 0
        L_0x006c:
            java.lang.String r2 = r0.f15620k
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            c1.I r12 = c1.I.f8974a
            if (r6 != 0) goto L_0x0182
            if (r7 != 0) goto L_0x0182
            l1.r r13 = r11.A()
            g6.j r13 = (g6.C0994j) r13
            java.util.List r13 = r13.getWorkSpecIdAndStatesForName(r2)
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            boolean r17 = r13.isEmpty()
            if (r17 != 0) goto L_0x0182
            r17 = r7
            r7 = 3
            r18 = r14
            r14 = 4
            r19 = r15
            int r15 = r0.f15621l
            if (r15 == r7) goto L_0x00ef
            if (r15 != r14) goto L_0x0099
            goto L_0x00ef
        L_0x0099:
            r7 = 2
            if (r15 != r7) goto L_0x00b5
            java.util.Iterator r7 = r13.iterator()
        L_0x00a0:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00b5
            java.lang.Object r8 = r7.next()
            l1.o r8 = (l1.o) r8
            c1.I r8 = r8.f20366b
            if (r8 == r12) goto L_0x0050
            c1.I r14 = c1.I.f8975b
            if (r8 != r14) goto L_0x00a0
            goto L_0x0050
        L_0x00b5:
            I4.h r7 = new I4.h
            r8 = 12
            r7.<init>(r11, r2, r3, r8)
            A6.f r8 = new A6.f
            r14 = 6
            r8.<init>(r7, r14)
            r11.s(r8)
            l1.r r7 = r11.A()
            java.util.Iterator r8 = r13.iterator()
        L_0x00cd:
            boolean r13 = r8.hasNext()
            if (r13 == 0) goto L_0x00e2
            java.lang.Object r13 = r8.next()
            l1.o r13 = (l1.o) r13
            java.lang.String r13 = r13.f20365a
            r14 = r7
            g6.j r14 = (g6.C0994j) r14
            r14.delete(r13)
            goto L_0x00cd
        L_0x00e2:
            r23 = r3
            r22 = r6
            r7 = r17
            r14 = r18
            r15 = r19
            r3 = 1
            goto L_0x0193
        L_0x00ef:
            l1.b r7 = r11.v()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r13 = r13.iterator()
        L_0x00fc:
            boolean r17 = r13.hasNext()
            if (r17 == 0) goto L_0x013b
            java.lang.Object r17 = r13.next()
            r21 = r13
            r13 = r17
            l1.o r13 = (l1.o) r13
            r22 = r6
            java.lang.String r6 = r13.f20365a
            r23 = r3
            r3 = r7
            io.sentry.j1 r3 = (io.sentry.C1219j1) r3
            boolean r3 = r3.hasDependents(r6)
            if (r3 != 0) goto L_0x0134
            c1.I r3 = r13.f20366b
            if (r3 != r8) goto L_0x0121
            r6 = 1
            goto L_0x0122
        L_0x0121:
            r6 = 0
        L_0x0122:
            r6 = r18 & r6
            if (r3 != r10) goto L_0x0129
            r16 = 1
            goto L_0x012d
        L_0x0129:
            if (r3 != r9) goto L_0x012d
            r19 = 1
        L_0x012d:
            java.lang.String r3 = r13.f20365a
            r14.add(r3)
            r18 = r6
        L_0x0134:
            r13 = r21
            r6 = r22
            r3 = r23
            goto L_0x00fc
        L_0x013b:
            r23 = r3
            r22 = r6
            r3 = 4
            if (r15 != r3) goto L_0x0170
            if (r19 != 0) goto L_0x0146
            if (r16 == 0) goto L_0x0170
        L_0x0146:
            l1.r r3 = r11.A()
            g6.j r3 = (g6.C0994j) r3
            java.util.List r6 = r3.getWorkSpecIdAndStatesForName(r2)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0156:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0168
            java.lang.Object r7 = r6.next()
            l1.o r7 = (l1.o) r7
            java.lang.String r7 = r7.f20365a
            r3.delete(r7)
            goto L_0x0156
        L_0x0168:
            java.util.List r14 = java.util.Collections.emptyList()
            r15 = 0
            r16 = 0
            goto L_0x0172
        L_0x0170:
            r15 = r19
        L_0x0172:
            java.lang.Object[] r1 = r14.toArray(r1)
            java.lang.String[] r1 = (java.lang.String[]) r1
            int r3 = r1.length
            if (r3 <= 0) goto L_0x017d
            r7 = 1
            goto L_0x017e
        L_0x017d:
            r7 = 0
        L_0x017e:
            r14 = r18
        L_0x0180:
            r3 = 0
            goto L_0x0193
        L_0x0182:
            r23 = r3
            r22 = r6
            r17 = r7
            r18 = r14
            r19 = r15
            r7 = r17
            r14 = r18
            r15 = r19
            goto L_0x0180
        L_0x0193:
            java.util.List r6 = r0.f15622m
            java.util.Iterator r6 = r6.iterator()
        L_0x0199:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x0309
            java.lang.Object r8 = r6.next()
            c1.L r8 = (c1.L) r8
            l1.q r13 = r8.f8995b
            if (r7 == 0) goto L_0x01be
            if (r14 != 0) goto L_0x01be
            if (r16 == 0) goto L_0x01b2
            r13.f20385b = r10
        L_0x01af:
            r17 = r3
            goto L_0x01c2
        L_0x01b2:
            if (r15 == 0) goto L_0x01b7
            r13.f20385b = r9
            goto L_0x01af
        L_0x01b7:
            r17 = r3
            c1.I r3 = c1.I.f8978e
            r13.f20385b = r3
            goto L_0x01c2
        L_0x01be:
            r17 = r3
            r13.f20396n = r4
        L_0x01c2:
            c1.I r3 = r13.f20385b
            if (r3 != r12) goto L_0x01c8
            r3 = 1
            goto L_0x01ca
        L_0x01c8:
            r3 = r17
        L_0x01ca:
            l1.r r17 = r11.A()
            r18 = r3
            r19 = r4
            r3 = r23
            java.util.List r4 = r3.f15637g
            java.lang.String r5 = "schedulers"
            kotlin.jvm.internal.k.f(r4, r5)
            java.lang.String r5 = "workSpec"
            kotlin.jvm.internal.k.f(r13, r5)
            c1.l r5 = r13.f20388e
            r23 = r3
            java.lang.String r3 = "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME"
            boolean r5 = r5.a(r3)
            r21 = r6
            c1.l r6 = r13.f20388e
            r38 = r9
            java.lang.String r9 = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME"
            boolean r6 = r6.a(r9)
            c1.l r9 = r13.f20388e
            r39 = r10
            java.lang.String r10 = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME"
            boolean r9 = r9.a(r10)
            if (r5 != 0) goto L_0x0246
            if (r6 == 0) goto L_0x0246
            if (r9 == 0) goto L_0x0246
            c1.i r5 = new c1.i
            r6 = 0
            r5.<init>(r6)
            c1.l r6 = r13.f20388e
            java.lang.String r9 = "data"
            kotlin.jvm.internal.k.f(r6, r9)
            java.util.HashMap r6 = r6.f9037a
            r5.b(r6)
            java.lang.String r6 = r13.f20386c
            java.util.LinkedHashMap r5 = r5.f9033a
            r5.put(r3, r6)
            c1.l r3 = new c1.l
            r3.<init>((java.util.LinkedHashMap) r5)
            c1.j r5 = c1.C0443l.f9035b
            r5.toByteArrayInternalV1(r3)
            r36 = 0
            r37 = 16777195(0xffffeb, float:2.3509858E-38)
            r25 = 0
            r26 = 0
            java.lang.String r27 = "androidx.work.multiprocess.RemoteListenableDelegatingWorker"
            r29 = 0
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r24 = r13
            r28 = r3
            l1.q r13 = l1.q.b(r24, r25, r26, r27, r28, r29, r30, r32, r33, r34, r36, r37)
        L_0x0246:
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 23
            if (r5 > r3) goto L_0x0255
            r5 = 26
            if (r3 >= r5) goto L_0x0255
            l1.q r13 = m1.g.e(r13)
            goto L_0x0286
        L_0x0255:
            r5 = 22
            if (r3 > r5) goto L_0x0286
            java.lang.String r3 = "androidx.work.impl.background.gcm.GcmScheduler"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ ClassNotFoundException -> 0x0285 }
            boolean r5 = r4.isEmpty()     // Catch:{ ClassNotFoundException -> 0x0285 }
            if (r5 == 0) goto L_0x0266
            goto L_0x0286
        L_0x0266:
            java.util.Iterator r4 = r4.iterator()     // Catch:{ ClassNotFoundException -> 0x0285 }
        L_0x026a:
            boolean r5 = r4.hasNext()     // Catch:{ ClassNotFoundException -> 0x0285 }
            if (r5 == 0) goto L_0x0286
            java.lang.Object r5 = r4.next()     // Catch:{ ClassNotFoundException -> 0x0285 }
            d1.e r5 = (d1.C0838e) r5     // Catch:{ ClassNotFoundException -> 0x0285 }
            java.lang.Class r5 = r5.getClass()     // Catch:{ ClassNotFoundException -> 0x0285 }
            boolean r5 = r3.isAssignableFrom(r5)     // Catch:{ ClassNotFoundException -> 0x0285 }
            if (r5 == 0) goto L_0x026a
            l1.q r13 = m1.g.e(r13)
            goto L_0x0286
        L_0x0285:
        L_0x0286:
            r3 = r17
            g6.j r3 = (g6.C0994j) r3
            r3.insertWorkSpec(r13)
            java.lang.String r3 = "id.toString()"
            java.util.UUID r4 = r8.f8994a
            if (r7 == 0) goto L_0x02b1
            int r5 = r1.length
            r6 = 0
        L_0x0295:
            if (r6 >= r5) goto L_0x02b1
            r9 = r1[r6]
            l1.a r10 = new l1.a
            java.lang.String r13 = r4.toString()
            kotlin.jvm.internal.k.e(r13, r3)
            r10.<init>(r13, r9)
            l1.b r9 = r11.v()
            io.sentry.j1 r9 = (io.sentry.C1219j1) r9
            r9.insertDependency(r10)
            int r6 = r6 + 1
            goto L_0x0295
        L_0x02b1:
            l1.v r5 = r11.B()
            java.lang.String r6 = r4.toString()
            kotlin.jvm.internal.k.e(r6, r3)
            g6.V r5 = (g6.V) r5
            java.util.LinkedHashSet r8 = r8.f8996c
            r5.getClass()
            java.lang.String r9 = "id"
            kotlin.jvm.internal.k.f(r6, r9)
            java.lang.String r9 = "tags"
            kotlin.jvm.internal.k.f(r8, r9)
            java.util.Iterator r8 = r8.iterator()
        L_0x02d1:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x02e6
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            l1.u r10 = new l1.u
            r10.<init>(r9, r6)
            r5.insert(r10)
            goto L_0x02d1
        L_0x02e6:
            if (r22 != 0) goto L_0x02fd
            l1.l r5 = r11.y()
            l1.k r6 = new l1.k
            java.lang.String r4 = r4.toString()
            kotlin.jvm.internal.k.e(r4, r3)
            r6.<init>(r2, r4)
            io.sentry.j1 r5 = (io.sentry.C1219j1) r5
            r5.insert(r6)
        L_0x02fd:
            r3 = r18
            r4 = r19
            r6 = r21
            r9 = r38
            r10 = r39
            goto L_0x0199
        L_0x0309:
            r17 = r3
            r2 = r17
            r1 = 1
        L_0x030e:
            r0.f15625p = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.C1403b.b(d1.n):boolean");
    }
}
