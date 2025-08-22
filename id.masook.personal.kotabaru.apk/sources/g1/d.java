package g1;

import A6.f;
import I4.w;
import O3.b;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import c1.C0433b;
import c1.G;
import c1.I;
import d1.C0838e;
import g6.C0994j;
import g6.C1006w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;
import l1.C1394g;
import l1.j;
import l1.q;
import m1.C1405d;

public final class d implements C0838e {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f16298f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16299a;

    /* renamed from: b  reason: collision with root package name */
    public final JobScheduler f16300b;

    /* renamed from: c  reason: collision with root package name */
    public final C0973c f16301c;

    /* renamed from: d  reason: collision with root package name */
    public final WorkDatabase f16302d;

    /* renamed from: e  reason: collision with root package name */
    public final C0433b f16303e;

    static {
        G.c("SystemJobScheduler");
    }

    public d(Context context, WorkDatabase workDatabase, C0433b bVar) {
        JobScheduler a3 = C0971a.a(context);
        C0973c cVar = new C0973c(context, bVar.f9006d, bVar.f9012k);
        this.f16299a = context;
        this.f16300b = a3;
        this.f16301c = cVar;
        this.f16302d = workDatabase;
        this.f16303e = bVar;
    }

    public static void a(JobScheduler jobScheduler, int i6) {
        try {
            jobScheduler.cancel(i6);
        } catch (Throwable unused) {
            G b9 = G.b();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", new Object[]{Integer.valueOf(i6)});
            b9.getClass();
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler, String str) {
        ArrayList f9 = f(context, jobScheduler);
        if (f9 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        Iterator it = f9.iterator();
        while (it.hasNext()) {
            JobInfo jobInfo = (JobInfo) it.next();
            j g5 = g(jobInfo);
            if (g5 != null && str.equals(g5.f20361a)) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static ArrayList f(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        int i6 = C0971a.f16294a;
        k.f(jobScheduler, "<this>");
        try {
            list = jobScheduler.getAllPendingJobs();
            k.e(list, "jobScheduler.allPendingJobs");
        } catch (Throwable unused) {
            G.b().getClass();
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo next : list) {
            if (componentName.equals(next.getService())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static j g(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void b(String str) {
        Context context = this.f16299a;
        JobScheduler jobScheduler = this.f16300b;
        ArrayList d9 = d(context, jobScheduler, str);
        if (d9 != null && !d9.isEmpty()) {
            Iterator it = d9.iterator();
            while (it.hasNext()) {
                a(jobScheduler, ((Integer) it.next()).intValue());
            }
            ((w) this.f16302d.x()).removeSystemIdInfo(str);
        }
    }

    public final void c(q... qVarArr) {
        int i6;
        ArrayList d9;
        int i9;
        WorkDatabase workDatabase = this.f16302d;
        C1006w wVar = new C1006w(workDatabase);
        int length = qVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            q qVar = qVarArr[i10];
            workDatabase.c();
            try {
                q workSpec = ((C0994j) workDatabase.A()).getWorkSpec(qVar.f20384a);
                if (workSpec == null) {
                    G.b().getClass();
                    workDatabase.t();
                } else if (workSpec.f20385b != I.f8974a) {
                    G.b().getClass();
                    workDatabase.t();
                } else {
                    j l5 = b.l(qVar);
                    C1394g l7 = ((w) workDatabase.x()).l(l5);
                    WorkDatabase workDatabase2 = (WorkDatabase) wVar.f16763a;
                    C0433b bVar = this.f16303e;
                    if (l7 != null) {
                        i6 = l7.f20359c;
                    } else {
                        bVar.getClass();
                        C1405d dVar = new C1405d(wVar, bVar.f9010h, 0);
                        workDatabase2.getClass();
                        Object s3 = workDatabase2.s(new f(dVar, 7));
                        k.e(s3, "workDatabase.runInTransa…d\n            }\n        )");
                        i6 = ((Number) s3).intValue();
                    }
                    if (l7 == null) {
                        ((w) workDatabase.x()).insertSystemIdInfo(new C1394g(l5.f20361a, l5.f20362b, i6));
                    }
                    h(qVar, i6);
                    if (Build.VERSION.SDK_INT == 23 && (d9 = d(this.f16299a, this.f16300b, qVar.f20384a)) != null) {
                        int indexOf = d9.indexOf(Integer.valueOf(i6));
                        if (indexOf >= 0) {
                            d9.remove(indexOf);
                        }
                        if (!d9.isEmpty()) {
                            i9 = ((Integer) d9.get(0)).intValue();
                        } else {
                            bVar.getClass();
                            C1405d dVar2 = new C1405d(wVar, bVar.f9010h, 0);
                            workDatabase2.getClass();
                            Object s9 = workDatabase2.s(new f(dVar2, 7));
                            k.e(s9, "workDatabase.runInTransa…d\n            }\n        )");
                            i9 = ((Number) s9).intValue();
                        }
                        h(qVar, i9);
                    }
                    workDatabase.t();
                }
                i10++;
            } finally {
                workDatabase.g();
            }
        }
    }

    public final boolean e() {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0088, code lost:
        if (r8 < 26) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008b, code lost:
        if (r8 >= 24) goto L_0x009b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(l1.q r17, int r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            g1.c r2 = r1.f16301c
            r2.getClass()
            c1.e r3 = r0.j
            android.os.PersistableBundle r4 = new android.os.PersistableBundle
            r4.<init>()
            java.lang.String r5 = "EXTRA_WORK_SPEC_ID"
            java.lang.String r6 = r0.f20384a
            r4.putString(r5, r6)
            java.lang.String r5 = "EXTRA_WORK_SPEC_GENERATION"
            int r6 = r0.f20402t
            r4.putInt(r5, r6)
            boolean r5 = r17.d()
            r4.putBoolean("EXTRA_IS_PERIODIC", r5)
            android.app.job.JobInfo$Builder r5 = new android.app.job.JobInfo$Builder
            android.content.ComponentName r6 = r2.f16295a
            r7 = r18
            r5.<init>(r7, r6)
            boolean r6 = r3.f9020c
            android.app.job.JobInfo$Builder r5 = r5.setRequiresCharging(r6)
            boolean r6 = r3.f9021d
            android.app.job.JobInfo$Builder r5 = r5.setRequiresDeviceIdle(r6)
            android.app.job.JobInfo$Builder r4 = r5.setExtras(r4)
            m1.f r5 = r3.f9019b
            android.net.NetworkRequest r5 = r5.f20521a
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 0
            r10 = 24
            r11 = 26
            r12 = 28
            r13 = 1
            if (r8 < r12) goto L_0x0059
            if (r5 == 0) goto L_0x0059
            java.lang.String r14 = "builder"
            kotlin.jvm.internal.k.f(r4, r14)
            r4.setRequiredNetwork(r5)
            goto L_0x009e
        L_0x0059:
            r5 = 30
            c1.x r14 = r3.f9018a
            if (r8 < r5) goto L_0x0076
            c1.x r5 = c1.x.f9062f
            if (r14 != r5) goto L_0x0076
            android.net.NetworkRequest$Builder r5 = new android.net.NetworkRequest$Builder
            r5.<init>()
            r14 = 25
            android.net.NetworkRequest$Builder r5 = r5.addCapability(r14)
            android.net.NetworkRequest r5 = r5.build()
            r4.setRequiredNetwork(r5)
            goto L_0x009e
        L_0x0076:
            int r5 = r14.ordinal()
            if (r5 == 0) goto L_0x009a
            if (r5 == r13) goto L_0x0098
            r15 = 2
            if (r5 == r15) goto L_0x009b
            r15 = 3
            if (r5 == r15) goto L_0x008b
            r15 = 4
            if (r5 == r15) goto L_0x0088
            goto L_0x008e
        L_0x0088:
            if (r8 < r11) goto L_0x008e
            goto L_0x009b
        L_0x008b:
            if (r8 < r10) goto L_0x008e
            goto L_0x009b
        L_0x008e:
            c1.G r5 = c1.G.b()
            r14.toString()
            r5.getClass()
        L_0x0098:
            r15 = 1
            goto L_0x009b
        L_0x009a:
            r15 = 0
        L_0x009b:
            r4.setRequiredNetworkType(r15)
        L_0x009e:
            if (r6 != 0) goto L_0x00ae
            c1.a r5 = c1.C0432a.f9001b
            c1.a r6 = r0.f20394l
            if (r6 != r5) goto L_0x00a8
            r5 = 0
            goto L_0x00a9
        L_0x00a8:
            r5 = 1
        L_0x00a9:
            long r14 = r0.f20395m
            r4.setBackoffCriteria(r14, r5)
        L_0x00ae:
            long r5 = r17.a()
            c1.G r14 = r2.f16296b
            r14.getClass()
            long r14 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r14
            r14 = 0
            long r5 = java.lang.Math.max(r5, r14)
            if (r8 > r12) goto L_0x00c8
            r4.setMinimumLatency(r5)
            goto L_0x00db
        L_0x00c8:
            int r12 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r12 <= 0) goto L_0x00d0
            r4.setMinimumLatency(r5)
            goto L_0x00db
        L_0x00d0:
            boolean r12 = r0.f20399q
            if (r12 != 0) goto L_0x00db
            boolean r2 = r2.f16297c
            if (r2 == 0) goto L_0x00db
            r4.setImportantWhileForeground(true)
        L_0x00db:
            if (r8 < r10) goto L_0x010e
            boolean r2 = r3.a()
            if (r2 == 0) goto L_0x010e
            java.util.Set r2 = r3.f9026i
            java.util.Iterator r2 = r2.iterator()
        L_0x00e9:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L_0x0104
            java.lang.Object r8 = r2.next()
            c1.d r8 = (c1.C0435d) r8
            boolean r10 = r8.f9017b
            com.google.android.gms.internal.measurement.C1.o()
            android.net.Uri r8 = r8.f9016a
            android.app.job.JobInfo$TriggerContentUri r8 = com.google.android.gms.internal.measurement.C1.c(r8, r10)
            r4.addTriggerContentUri(r8)
            goto L_0x00e9
        L_0x0104:
            long r13 = r3.f9024g
            r4.setTriggerContentUpdateDelay(r13)
            long r12 = r3.f9025h
            r4.setTriggerContentMaxDelay(r12)
        L_0x010e:
            r4.setPersisted(r9)
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r11) goto L_0x011f
            boolean r10 = r3.f9022e
            r4.setRequiresBatteryNotLow(r10)
            boolean r3 = r3.f9023f
            r4.setRequiresStorageNotLow(r3)
        L_0x011f:
            int r3 = r0.f20393k
            if (r3 <= 0) goto L_0x0127
            r3 = 1
        L_0x0124:
            r10 = 0
            goto L_0x0129
        L_0x0127:
            r3 = 0
            goto L_0x0124
        L_0x0129:
            int r12 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r12 <= 0) goto L_0x012f
            r13 = 1
            goto L_0x0130
        L_0x012f:
            r13 = 0
        L_0x0130:
            r5 = 31
            if (r2 < r5) goto L_0x013f
            boolean r6 = r0.f20399q
            if (r6 == 0) goto L_0x013f
            if (r3 != 0) goto L_0x013f
            if (r13 != 0) goto L_0x013f
            r4.setExpedited(true)
        L_0x013f:
            r3 = 35
            if (r2 < r3) goto L_0x014a
            java.lang.String r2 = r0.x
            if (r2 == 0) goto L_0x014a
            r4.setTraceTag(r2)
        L_0x014a:
            android.app.job.JobInfo r2 = r4.build()
            c1.G r3 = c1.G.b()
            r3.getClass()
            android.app.job.JobScheduler r3 = r1.f16300b     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            int r2 = r3.schedule(r2)     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            if (r2 != 0) goto L_0x0187
            c1.G r2 = c1.G.b()     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            r2.getClass()     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            boolean r2 = r0.f20399q     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            if (r2 == 0) goto L_0x0187
            c1.E r2 = r0.f20400r     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            c1.E r3 = c1.E.f8963a     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            if (r2 != r3) goto L_0x0187
            r0.f20399q = r9     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            c1.G r2 = c1.G.b()     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            r2.getClass()     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            r16.h(r17, r18)     // Catch:{ IllegalStateException -> 0x017b, all -> 0x017d }
            goto L_0x0187
        L_0x017b:
            r0 = move-exception
            goto L_0x0188
        L_0x017d:
            c1.G r2 = c1.G.b()
            r17.toString()
            r2.getClass()
        L_0x0187:
            return
        L_0x0188:
            int r2 = g1.C0971a.f16294a
            android.content.Context r2 = r1.f16299a
            java.lang.String r3 = "context"
            kotlin.jvm.internal.k.f(r2, r3)
            androidx.work.impl.WorkDatabase r3 = r1.f16302d
            java.lang.String r4 = "workDatabase"
            kotlin.jvm.internal.k.f(r3, r4)
            c1.b r4 = r1.f16303e
            java.lang.String r6 = "configuration"
            kotlin.jvm.internal.k.f(r4, r6)
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r5) goto L_0x01a6
            r5 = 150(0x96, float:2.1E-43)
            goto L_0x01a8
        L_0x01a6:
            r5 = 100
        L_0x01a8:
            l1.r r3 = r3.A()
            g6.j r3 = (g6.C0994j) r3
            java.util.List r3 = r3.getScheduledWork()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r3 = r3.size()
            r7 = 34
            java.lang.String r8 = "<faulty JobScheduler failed to getPendingJobs>"
            if (r6 < r7) goto L_0x0251
            android.app.job.JobScheduler r6 = g1.C0971a.a(r2)
            r7 = 0
            java.util.List r10 = r6.getAllPendingJobs()     // Catch:{ all -> 0x01cd }
            java.lang.String r11 = "jobScheduler.allPendingJobs"
            kotlin.jvm.internal.k.e(r10, r11)     // Catch:{ all -> 0x01cd }
            goto L_0x01d5
        L_0x01cd:
            c1.G r10 = c1.G.b()
            r10.getClass()
            r10 = r7
        L_0x01d5:
            if (r10 == 0) goto L_0x0271
            java.util.ArrayList r6 = f(r2, r6)
            if (r6 == 0) goto L_0x01e7
            int r8 = r10.size()
            int r6 = r6.size()
            int r8 = r8 - r6
            goto L_0x01e8
        L_0x01e7:
            r8 = 0
        L_0x01e8:
            if (r8 != 0) goto L_0x01ec
            r6 = r7
            goto L_0x01fd
        L_0x01ec:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r8)
            java.lang.String r8 = " of which are not owned by WorkManager"
            r6.append(r8)
            java.lang.String r6 = r6.toString()
        L_0x01fd:
            java.lang.String r8 = "jobscheduler"
            java.lang.Object r8 = r2.getSystemService(r8)
            java.lang.String r11 = "null cannot be cast to non-null type android.app.job.JobScheduler"
            kotlin.jvm.internal.k.d(r8, r11)
            android.app.job.JobScheduler r8 = (android.app.job.JobScheduler) r8
            java.util.ArrayList r2 = f(r2, r8)
            if (r2 == 0) goto L_0x0214
            int r9 = r2.size()
        L_0x0214:
            if (r9 != 0) goto L_0x0217
            goto L_0x0228
        L_0x0217:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r7 = " from WorkManager in the default namespace"
            r2.append(r7)
            java.lang.String r7 = r2.toString()
        L_0x0228:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r8 = r10.size()
            r2.append(r8)
            java.lang.String r8 = " jobs in \"androidx.work.systemjobscheduler\" namespace"
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            java.lang.String[] r2 = new java.lang.String[]{r2, r6, r7}
            java.util.ArrayList r6 = I7.m.g0(r2)
            r9 = 0
            r11 = 62
            java.lang.String r7 = ",\n"
            r8 = 0
            r10 = 0
            java.lang.String r8 = I7.n.b0(r6, r7, r8, r9, r10, r11)
            goto L_0x0271
        L_0x0251:
            android.app.job.JobScheduler r6 = g1.C0971a.a(r2)
            java.util.ArrayList r2 = f(r2, r6)
            if (r2 != 0) goto L_0x025c
            goto L_0x0271
        L_0x025c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r2 = r2.size()
            r6.append(r2)
            java.lang.String r2 = " jobs from WorkManager"
            r6.append(r2)
            java.lang.String r8 = r6.toString()
        L_0x0271:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "JobScheduler "
            r2.<init>(r6)
            r2.append(r5)
            java.lang.String r5 = " job limit exceeded.\nIn JobScheduler there are "
            r2.append(r5)
            r2.append(r8)
            java.lang.String r5 = ".\nThere are "
            r2.append(r5)
            r2.append(r3)
            java.lang.String r3 = " jobs tracked by WorkManager's database;\nthe Configuration limit is "
            r2.append(r3)
            int r3 = r4.j
            r4 = 46
            java.lang.String r2 = android.support.v4.media.session.h.o(r2, r3, r4)
            c1.G r3 = c1.G.b()
            r3.getClass()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>(r2, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.d.h(l1.q, int):void");
    }
}
