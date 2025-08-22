package m1;

import I7.n;
import V3.b;
import android.net.NetworkRequest;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import c1.C0436e;
import c1.C0440i;
import c1.C0443l;
import c1.G;
import c1.I;
import d1.C0836c;
import d1.C0838e;
import d1.E;
import d1.r;
import g6.C0994j;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import l1.C1389b;
import l1.C1391d;
import l1.q;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f20522a = {13, 15, 14};

    public static final int a(WorkDatabase workDatabase, String str) {
        int i6;
        Long longValue = ((C1219j1) workDatabase.w()).getLongValue(str);
        int i9 = 0;
        if (longValue != null) {
            i6 = (int) longValue.longValue();
        } else {
            i6 = 0;
        }
        if (i6 != Integer.MAX_VALUE) {
            i9 = i6 + 1;
        }
        ((C1219j1) workDatabase.w()).insertPreference(new C1391d(str, Long.valueOf((long) i9)));
        return i6;
    }

    public static final void b(r rVar, String str) {
        E b9;
        WorkDatabase workDatabase = rVar.f15635e;
        k.e(workDatabase, "workManagerImpl.workDatabase");
        l1.r A9 = workDatabase.A();
        C1389b v9 = workDatabase.v();
        ArrayList H8 = b.H(str);
        while (!H8.isEmpty()) {
            String str2 = (String) n.j0(H8);
            C0994j jVar = (C0994j) A9;
            I state = jVar.getState(str2);
            if (!(state == I.f8976c || state == I.f8977d)) {
                jVar.setCancelledState(str2);
            }
            H8.addAll(((C1219j1) v9).getDependentWorkIds(str2));
        }
        C0836c cVar = rVar.f15638h;
        k.e(cVar, "workManagerImpl.processor");
        synchronized (cVar.f15597k) {
            G.b().getClass();
            cVar.f15596i.add(str);
            b9 = cVar.b(str);
        }
        C0836c.e(b9, 1);
        for (C0838e b10 : rVar.f15637g) {
            b10.b(str);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0068, code lost:
        r6 = ((g6.C0994j) r6.A()).countNonFinishedContentUriTriggerWorkers();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(androidx.work.impl.WorkDatabase r6, c1.C0433b r7, d1.n r8) {
        /*
            r0 = 0
            r1 = 1
            java.lang.String r2 = "workDatabase"
            kotlin.jvm.internal.k.f(r6, r2)
            java.lang.String r2 = "configuration"
            kotlin.jvm.internal.k.f(r7, r2)
            java.lang.String r2 = "continuation"
            kotlin.jvm.internal.k.f(r8, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 24
            if (r2 >= r3) goto L_0x0018
            return
        L_0x0018:
            d1.n[] r2 = new d1.n[r1]
            r2[r0] = r8
            java.util.ArrayList r8 = V3.b.H(r2)
            r2 = 0
        L_0x0021:
            boolean r3 = r8.isEmpty()
            if (r3 != 0) goto L_0x0065
            java.lang.Object r3 = I7.n.j0(r8)
            d1.n r3 = (d1.n) r3
            java.util.List r3 = r3.f15622m
            java.lang.String r4 = "current.work"
            kotlin.jvm.internal.k.e(r3, r4)
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x003c
            r4 = 0
            goto L_0x0063
        L_0x003c:
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
        L_0x0041:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x0063
            java.lang.Object r5 = r3.next()
            c1.L r5 = (c1.L) r5
            l1.q r5 = r5.f8995b
            c1.e r5 = r5.j
            boolean r5 = r5.a()
            if (r5 == 0) goto L_0x0041
            int r4 = r4 + r1
            if (r4 < 0) goto L_0x005b
            goto L_0x0041
        L_0x005b:
            java.lang.ArithmeticException r6 = new java.lang.ArithmeticException
            java.lang.String r7 = "Count overflow has happened."
            r6.<init>(r7)
            throw r6
        L_0x0063:
            int r2 = r2 + r4
            goto L_0x0021
        L_0x0065:
            if (r2 != 0) goto L_0x0068
            return
        L_0x0068:
            l1.r r6 = r6.A()
            g6.j r6 = (g6.C0994j) r6
            int r6 = r6.countNonFinishedContentUriTriggerWorkers()
            int r8 = r6 + r2
            int r7 = r7.f9011i
            if (r8 > r7) goto L_0x0079
            return
        L_0x0079:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = ";\nalready enqueued count: "
            r0.append(r7)
            r0.append(r6)
            java.lang.String r6 = ";\ncurrent enqueue operation count: "
            r0.append(r6)
            java.lang.String r6 = ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."
            java.lang.String r6 = A1.c.l(r0, r2, r6)
            r8.<init>(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.g.c(androidx.work.impl.WorkDatabase, c1.b, d1.n):void");
    }

    public static f d(int[] iArr, int[] iArr2) {
        boolean z9;
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int addCapability : iArr) {
            try {
                builder.addCapability(addCapability);
            } catch (IllegalArgumentException unused) {
                G b9 = G.b();
                int i6 = f.f20520b;
                int i9 = f.f20520b;
                b9.getClass();
            }
        }
        int[] iArr3 = f20522a;
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr3[i10];
            int length = iArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    i12 = -1;
                    break;
                } else if (i11 == iArr[i12]) {
                    break;
                } else {
                    i12++;
                }
            }
            if (i12 >= 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9) {
                try {
                    builder.removeCapability(i11);
                } catch (IllegalArgumentException unused2) {
                    G b10 = G.b();
                    int i13 = f.f20520b;
                    int i14 = f.f20520b;
                    b10.getClass();
                }
            }
        }
        for (int addTransportType : iArr2) {
            builder.addTransportType(addTransportType);
        }
        NetworkRequest build = builder.build();
        k.e(build, "networkRequest.build()");
        return new f(build);
    }

    public static final q e(q qVar) {
        C0436e eVar = qVar.j;
        Class<ConstraintTrackingWorker> cls = ConstraintTrackingWorker.class;
        String name = cls.getName();
        String str = qVar.f20386c;
        if (k.a(str, name) || (!eVar.f9022e && !eVar.f9023f)) {
            return qVar;
        }
        C0440i iVar = new C0440i(0);
        C0443l lVar = qVar.f20388e;
        k.f(lVar, "data");
        iVar.b(lVar.f9037a);
        LinkedHashMap linkedHashMap = iVar.f9033a;
        linkedHashMap.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
        C0443l lVar2 = new C0443l(linkedHashMap);
        C0443l.f9035b.toByteArrayInternalV1(lVar2);
        return q.b(qVar, (String) null, (I) null, cls.getName(), lVar2, 0, 0, 0, 0, 0, 0, 16777195);
    }
}
