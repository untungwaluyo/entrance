package m1;

import I4.w;
import V.t0;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import c1.G;
import c1.I;
import d1.h;
import d1.r;
import g1.C0971a;
import g1.d;
import g6.C0994j;
import i.C1096w;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import l1.C1391d;
import l1.j;
import l1.n;
import l1.q;

/* renamed from: m1.c  reason: case insensitive filesystem */
public final class C1404c implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public static final long f20507e = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a  reason: collision with root package name */
    public final Context f20508a;

    /* renamed from: b  reason: collision with root package name */
    public final r f20509b;

    /* renamed from: c  reason: collision with root package name */
    public final C1096w f20510c;

    /* renamed from: d  reason: collision with root package name */
    public int f20511d = 0;

    static {
        G.c("ForceStopRunnable");
    }

    public C1404c(Context context, r rVar) {
        this.f20508a = context.getApplicationContext();
        this.f20509b = rVar;
        this.f20510c = rVar.f15639i;
    }

    public static void b(Context context) {
        int i6;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31) {
            i6 = 167772160;
        } else {
            i6 = 134217728;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i6);
        long currentTimeMillis = System.currentTimeMillis() + f20507e;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    public final void a() {
        boolean z9;
        boolean z10;
        int i6;
        int i9;
        C1096w wVar = this.f20510c;
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f20508a;
        r rVar = this.f20509b;
        if (i10 >= 23) {
            WorkDatabase workDatabase = rVar.f15635e;
            int i11 = d.f16298f;
            JobScheduler a3 = C0971a.a(context);
            ArrayList f9 = d.f(context, a3);
            List workSpecIds = ((w) workDatabase.x()).getWorkSpecIds();
            if (f9 != null) {
                i9 = f9.size();
            } else {
                i9 = 0;
            }
            HashSet hashSet = new HashSet(i9);
            if (f9 != null && !f9.isEmpty()) {
                Iterator it = f9.iterator();
                while (it.hasNext()) {
                    JobInfo jobInfo = (JobInfo) it.next();
                    j g5 = d.g(jobInfo);
                    if (g5 != null) {
                        hashSet.add(g5.f20361a);
                    } else {
                        d.a(a3, jobInfo.getId());
                    }
                }
            }
            ArrayList arrayList = (ArrayList) workSpecIds;
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!hashSet.contains((String) it2.next())) {
                        G.b().getClass();
                        z9 = true;
                        break;
                    }
                } else {
                    z9 = false;
                    break;
                }
            }
            if (z9) {
                workDatabase.c();
                try {
                    l1.r A9 = workDatabase.A();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((C0994j) A9).markWorkSpecScheduled((String) it3.next(), -1);
                    }
                    workDatabase.t();
                    workDatabase.g();
                } catch (Throwable th) {
                    workDatabase.g();
                    throw th;
                }
            }
        } else {
            z9 = false;
        }
        WorkDatabase workDatabase2 = rVar.f15635e;
        l1.r A10 = workDatabase2.A();
        n z11 = workDatabase2.z();
        workDatabase2.c();
        try {
            C0994j jVar = (C0994j) A10;
            List runningWork = jVar.getRunningWork();
            boolean isEmpty = ((ArrayList) runningWork).isEmpty();
            if (!isEmpty) {
                Iterator it4 = ((ArrayList) runningWork).iterator();
                while (it4.hasNext()) {
                    I i12 = I.f8974a;
                    String str = ((q) it4.next()).f20384a;
                    jVar.setState(i12, str);
                    jVar.setStopReason(str, -512);
                    jVar.markWorkSpecScheduled(str, -1);
                }
            }
            ((w) z11).deleteAll();
            workDatabase2.t();
            workDatabase2.g();
            if (!isEmpty || z9) {
                z10 = true;
            } else {
                z10 = false;
            }
            Long longValue = ((C1219j1) ((WorkDatabase) rVar.f15639i.f17359b).w()).getLongValue("reschedule_needed");
            long j = 0;
            if (longValue == null || longValue.longValue() != 1) {
                try {
                    int i13 = Build.VERSION.SDK_INT;
                    if (i13 >= 31) {
                        i6 = 570425344;
                    } else {
                        i6 = 536870912;
                    }
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(context, ForceStopRunnable$BroadcastReceiver.class));
                    intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i6);
                    if (i13 >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List o5 = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons((String) null, 0, 0);
                        if (o5 != null && !o5.isEmpty()) {
                            Long longValue2 = ((C1219j1) ((WorkDatabase) wVar.f17359b).w()).getLongValue("last_force_stop_ms");
                            if (longValue2 != null) {
                                j = longValue2.longValue();
                            }
                            int i14 = 0;
                            while (i14 < o5.size()) {
                                ApplicationExitInfo e9 = t0.e(o5.get(i14));
                                if (e9.getReason() != 10 || e9.getTimestamp() < j) {
                                    i14++;
                                } else {
                                    G.b().getClass();
                                    rVar.I();
                                    rVar.f15634d.f9006d.getClass();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    wVar.getClass();
                                    ((C1219j1) ((WorkDatabase) wVar.f17359b).w()).insertPreference(new C1391d("last_force_stop_ms", Long.valueOf(currentTimeMillis)));
                                    return;
                                }
                            }
                        }
                    } else if (broadcast == null) {
                        b(context);
                        G.b().getClass();
                        rVar.I();
                        rVar.f15634d.f9006d.getClass();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        wVar.getClass();
                        ((C1219j1) ((WorkDatabase) wVar.f17359b).w()).insertPreference(new C1391d("last_force_stop_ms", Long.valueOf(currentTimeMillis2)));
                        return;
                    }
                    if (z10) {
                        G.b().getClass();
                        h.b(rVar.f15634d, rVar.f15635e, rVar.f15637g);
                    }
                } catch (IllegalArgumentException | SecurityException unused) {
                    G.b().getClass();
                }
            } else {
                G.b().getClass();
                rVar.I();
                C1096w wVar2 = rVar.f15639i;
                wVar2.getClass();
                ((C1219j1) ((WorkDatabase) wVar2.f17359b).w()).insertPreference(new C1391d("reschedule_needed", 0L));
            }
        } catch (Throwable th2) {
            workDatabase2.g();
            throw th2;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:11|12|13|14|15|16|42|17|18) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002b */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002b A[LOOP:0: B:11:0x002b->B:41:0x002b, LOOP_START, SYNTHETIC, Splitter:B:11:0x002b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r7 = this;
            d1.r r0 = r7.f20509b
            c1.b r1 = r0.f15634d     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            r2 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x003c }
            r3 = 1
            android.content.Context r4 = r7.f20508a
            if (r2 == 0) goto L_0x001a
            c1.G r1 = c1.G.b()     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            r1 = 1
            goto L_0x0025
        L_0x001a:
            boolean r1 = m1.i.a(r4, r1)     // Catch:{ all -> 0x003c }
            c1.G r2 = c1.G.b()     // Catch:{ all -> 0x003c }
            r2.getClass()     // Catch:{ all -> 0x003c }
        L_0x0025:
            if (r1 != 0) goto L_0x002b
            r0.H()
            return
        L_0x002b:
            com.google.android.gms.internal.measurement.C0540e2.t(r4)     // Catch:{ SQLiteException -> 0x0084 }
            c1.G r1 = c1.G.b()     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            r7.a()     // Catch:{ SQLiteAccessPermException -> 0x004c, SQLiteCantOpenDatabaseException -> 0x004a, SQLiteConstraintException -> 0x0048, SQLiteDatabaseCorruptException -> 0x0046, SQLiteDatabaseLockedException -> 0x0044, SQLiteDiskIOException -> 0x0042, SQLiteFullException -> 0x0040, SQLiteTableLockedException -> 0x003e }
            r0.H()
            return
        L_0x003c:
            r1 = move-exception
            goto L_0x0099
        L_0x003e:
            r1 = move-exception
            goto L_0x004d
        L_0x0040:
            r1 = move-exception
            goto L_0x004d
        L_0x0042:
            r1 = move-exception
            goto L_0x004d
        L_0x0044:
            r1 = move-exception
            goto L_0x004d
        L_0x0046:
            r1 = move-exception
            goto L_0x004d
        L_0x0048:
            r1 = move-exception
            goto L_0x004d
        L_0x004a:
            r1 = move-exception
            goto L_0x004d
        L_0x004c:
            r1 = move-exception
        L_0x004d:
            int r2 = r7.f20511d     // Catch:{ all -> 0x003c }
            int r2 = r2 + r3
            r7.f20511d = r2     // Catch:{ all -> 0x003c }
            r5 = 3
            if (r2 < r5) goto L_0x0072
            boolean r2 = com.bumptech.glide.d.t(r4)     // Catch:{ all -> 0x003c }
            if (r2 == 0) goto L_0x005e
            java.lang.String r2 = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store."
            goto L_0x0060
        L_0x005e:
            java.lang.String r2 = "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot"
        L_0x0060:
            c1.G r3 = c1.G.b()     // Catch:{ all -> 0x003c }
            r3.getClass()     // Catch:{ all -> 0x003c }
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ all -> 0x003c }
            r3.<init>(r2, r1)     // Catch:{ all -> 0x003c }
            c1.b r1 = r0.f15634d     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            throw r3     // Catch:{ all -> 0x003c }
        L_0x0072:
            c1.G r1 = c1.G.b()     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            int r1 = r7.f20511d     // Catch:{ all -> 0x003c }
            long r1 = (long) r1
            r5 = 300(0x12c, double:1.48E-321)
            long r1 = r1 * r5
            java.lang.Thread.sleep(r1)     // Catch:{ InterruptedException -> 0x002b }
            goto L_0x002b
        L_0x0084:
            r1 = move-exception
            java.lang.String r2 = "Unexpected SQLite exception during migrations"
            c1.G r3 = c1.G.b()     // Catch:{ all -> 0x003c }
            r3.getClass()     // Catch:{ all -> 0x003c }
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ all -> 0x003c }
            r3.<init>(r2, r1)     // Catch:{ all -> 0x003c }
            c1.b r1 = r0.f15634d     // Catch:{ all -> 0x003c }
            r1.getClass()     // Catch:{ all -> 0x003c }
            throw r3     // Catch:{ all -> 0x003c }
        L_0x0099:
            r0.H()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.C1404c.run():void");
    }
}
