package I4;

import B4.a;
import H7.r;
import X0.l;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Trace;
import b4.C0406b;
import b4.d;
import c1.C0445n;
import c1.q;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.EnhancedIntentService;
import f3.C0924a;
import f3.C0927d;
import f3.C0939p;
import g6.C0981a;
import g6.V;
import io.sentry.C1190c;
import io.sentry.C1207g0;
import io.sentry.C1222k1;
import io.sentry.C1228m1;
import io.sentry.C1237p1;
import io.sentry.C1248r0;
import io.sentry.android.core.C1176q;
import io.sentry.m2;
import io.sentry.protocol.t;
import io.sentry.t2;
import io.sentry.util.c;
import io.sentry.util.j;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import m1.n;
import m2.C1409d;
import p2.i;
import s2.C1715c;
import u.e;
import v2.C1793h;
import w2.C1825a;
import w2.f;
import w2.g;
import w2.h;
import x2.b;
import y.C1857i;
import y.C1858j;
import y.C1862n;

/* renamed from: I4.g  reason: case insensitive filesystem */
public final /* synthetic */ class C0093g implements C0927d, C0924a, d, a, C1858j, C1248r0, C1228m1, C1237p1, c, C1222k1, b, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2639a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2640b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2641c;

    public /* synthetic */ C0093g(C1176q qVar, Context context, l lVar) {
        this.f2639a = 11;
        this.f2640b = qVar;
        this.f2641c = context;
    }

    public Object E() {
        switch (this.f2639a) {
            case 17:
                h hVar = (h) ((C1793h) this.f2640b).f23650c;
                hVar.getClass();
                Iterable iterable = (Iterable) this.f2641c;
                if (!iterable.iterator().hasNext()) {
                    return null;
                }
                hVar.b().compileStatement("DELETE FROM events WHERE _id in " + h.p(iterable)).execute();
                return null;
            default:
                C1793h hVar2 = (C1793h) this.f2640b;
                hVar2.getClass();
                for (Map.Entry entry : ((HashMap) this.f2641c).entrySet()) {
                    ((h) hVar2.f23656i).n((long) ((Integer) entry.getValue()).intValue(), C1715c.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    public void a(V v9) {
        C1190c cVar = (C1190c) v9.f16484d;
        if (cVar.f18851e) {
            io.sentry.V v10 = (io.sentry.V) this.f2640b;
            V z9 = v10.z();
            t y8 = v10.y();
            cVar.b("sentry-trace_id", ((t) z9.f16482b).toString());
            m2 m2Var = (m2) this.f2641c;
            cVar.b("sentry-public_key", m2Var.retrieveParsedDsn().f19531b);
            cVar.b("sentry-release", m2Var.getRelease());
            cVar.b("sentry-environment", m2Var.getEnvironment());
            if (!t.f19249b.equals(y8)) {
                cVar.b("sentry-replay_id", y8.toString());
            }
            cVar.b("sentry-transaction", (String) null);
            if (cVar.f18851e) {
                cVar.f18849c = null;
            }
            cVar.b("sentry-sampled", (String) null);
            cVar.f18851e = false;
        }
    }

    /* JADX INFO: finally extract failed */
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        h hVar = (h) this.f2640b;
        C1825a aVar = hVar.f23901d;
        int i6 = aVar.f23886b;
        i iVar = (i) this.f2641c;
        ArrayList e9 = hVar.e(sQLiteDatabase, iVar, i6);
        for (C1409d dVar : C1409d.values()) {
            if (dVar != iVar.f22167c) {
                int size = aVar.f23886b - e9.size();
                if (size <= 0) {
                    break;
                }
                e9.addAll(hVar.e(sQLiteDatabase, iVar.b(dVar), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i9 = 0; i9 < e9.size(); i9++) {
            sb.append(((w2.b) e9.get(i9)).f23890a);
            if (i9 < e9.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), (String[]) null, (String) null, (String) null, (String) null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new g(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e9.listIterator();
        while (listIterator.hasNext()) {
            w2.b bVar = (w2.b) listIterator.next();
            if (hashMap.containsKey(Long.valueOf(bVar.f23890a))) {
                C0981a c9 = bVar.f23892c.c();
                long j5 = bVar.f23890a;
                for (g gVar : (Set) hashMap.get(Long.valueOf(j5))) {
                    c9.a(gVar.f23895a, gVar.f23896b);
                }
                listIterator.set(new w2.b(j5, bVar.f23891b, c9.b()));
            }
        }
        return e9;
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [V7.a, kotlin.jvm.internal.l] */
    public Object b(C1857i iVar) {
        switch (this.f2639a) {
            case 5:
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                q qVar = new q(atomicBoolean, 0);
                C0445n nVar = C0445n.f9039a;
                C1862n nVar2 = iVar.f24359c;
                if (nVar2 != null) {
                    nVar2.b(qVar, nVar);
                }
                ((Executor) this.f2640b).execute(new C0094h(atomicBoolean, iVar, (n) this.f2641c, 3));
                return "setForegroundAsync";
            default:
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                q qVar2 = new q(atomicBoolean2, 1);
                C0445n nVar3 = C0445n.f9039a;
                C1862n nVar4 = iVar.f24359c;
                if (nVar4 != null) {
                    nVar4.b(qVar2, nVar3);
                }
                ((ExecutorService) this.f2640b).execute(new C0094h(atomicBoolean2, iVar, (kotlin.jvm.internal.l) this.f2641c));
                return r.f2055a;
        }
    }

    public void c(io.sentry.V v9) {
        io.sentry.android.core.internal.gestures.f fVar = (io.sentry.android.core.internal.gestures.f) this.f2640b;
        fVar.getClass();
        v9.p(new p(fVar, v9, (C1207g0) this.f2641c, 5));
    }

    public void d(C1207g0 g0Var) {
        switch (this.f2639a) {
            case 8:
                t2 t2Var = (t2) this.f2640b;
                t2Var.getClass();
                if (g0Var == t2Var) {
                    ((io.sentry.V) this.f2641c).k();
                    return;
                }
                return;
            case 9:
                if (g0Var == ((C1207g0) this.f2640b)) {
                    ((io.sentry.V) this.f2641c).k();
                    return;
                }
                return;
            default:
                if (g0Var == ((io.sentry.android.core.internal.gestures.f) this.f2640b).f18471e) {
                    ((io.sentry.V) this.f2641c).k();
                    return;
                }
                return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:148:0x0615  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0657 A[SYNTHETIC, Splitter:B:158:0x0657] */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x06a7  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x06b6  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x06c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(io.sentry.m2 r23) {
        /*
            r22 = this;
            r1 = r22
            r2 = 24
            r11 = r23
            io.sentry.android.core.SentryAndroidOptions r11 = (io.sentry.android.core.SentryAndroidOptions) r11
            java.lang.String r0 = "timber.log.Timber"
            boolean r0 = b3.C0403z.d(r11, r0)
            java.lang.String r3 = "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks"
            boolean r3 = b3.C0403z.d(r11, r3)
            if (r3 == 0) goto L_0x0020
            java.lang.String r3 = "io.sentry.android.fragment.FragmentLifecycleIntegration"
            boolean r3 = b3.C0403z.d(r11, r3)
            if (r3 == 0) goto L_0x0020
            r12 = 1
            goto L_0x0021
        L_0x0020:
            r12 = 0
        L_0x0021:
            if (r0 == 0) goto L_0x002d
            java.lang.String r0 = "io.sentry.android.timber.SentryTimberIntegration"
            boolean r0 = b3.C0403z.d(r11, r0)
            if (r0 == 0) goto L_0x002d
            r13 = 1
            goto L_0x002e
        L_0x002d:
            r13 = 0
        L_0x002e:
            java.lang.String r0 = "io.sentry.android.replay.ReplayIntegration"
            boolean r10 = b3.C0403z.d(r11, r0)
            io.sentry.android.core.D r14 = new io.sentry.android.core.D
            java.lang.Object r0 = r1.f2640b
            io.sentry.android.core.q r0 = (io.sentry.android.core.C1176q) r0
            r14.<init>((io.sentry.ILogger) r0)
            b3.z r15 = new b3.z
            r15.<init>(r2)
            I2.g r9 = new I2.g
            r9.<init>(r11)
            java.lang.Object r3 = r1.f2641c
            r8 = r3
            android.content.Context r8 = (android.content.Context) r8
            io.sentry.util.d r3 = io.sentry.android.core.C.f18259a
            android.content.Context r3 = r8.getApplicationContext()
            if (r3 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r3 = r8
        L_0x0056:
            r11.setLogger(r0)
            io.sentry.android.core.q r6 = new io.sentry.android.core.q
            r7 = 2
            r6.<init>(r7)
            r11.setFatalLogger(r6)
            io.sentry.r1 r6 = io.sentry.C1249r1.CURRENT
            r11.setDefaultScopeType(r6)
            io.sentry.Z1 r6 = io.sentry.Z1.OFF
            r11.setOpenTelemetryMode(r6)
            io.sentry.android.core.U r6 = new io.sentry.android.core.U
            r6.<init>()
            r11.setDateProvider(r6)
            r6 = 4000(0xfa0, double:1.9763E-320)
            r11.setFlushTimeoutMillis(r6)
            io.sentry.android.core.internal.util.o r6 = new io.sentry.android.core.internal.util.o
            r6.<init>(r3, r0, r14)
            r11.setFrameMetricsCollector(r6)
            java.lang.String r0 = ""
            java.lang.String r6 = "io.sentry.traces.trace-propagation-targets"
            r11.getLogger()     // Catch:{ all -> 0x00e0 }
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x00e0 }
            r2 = 33
            if (r7 < r2) goto L_0x0097
            F2.h r2 = io.sentry.android.core.C.f18263e     // Catch:{ all -> 0x00e0 }
            java.lang.Object r2 = r2.c(r3)     // Catch:{ all -> 0x00e0 }
            android.content.pm.ApplicationInfo r2 = (android.content.pm.ApplicationInfo) r2     // Catch:{ all -> 0x00e0 }
            goto L_0x009f
        L_0x0097:
            F2.h r2 = io.sentry.android.core.C.f18264f     // Catch:{ all -> 0x00e0 }
            java.lang.Object r2 = r2.c(r3)     // Catch:{ all -> 0x00e0 }
            android.content.pm.ApplicationInfo r2 = (android.content.pm.ApplicationInfo) r2     // Catch:{ all -> 0x00e0 }
        L_0x009f:
            if (r2 == 0) goto L_0x00a4
            android.os.Bundle r2 = r2.metaData     // Catch:{ all -> 0x00e0 }
            goto L_0x00a5
        L_0x00a4:
            r2 = 0
        L_0x00a5:
            io.sentry.ILogger r7 = r11.getLogger()     // Catch:{ all -> 0x00e0 }
            if (r2 == 0) goto L_0x05db
            java.lang.String r5 = "io.sentry.debug"
            boolean r4 = r11.isDebug()     // Catch:{ all -> 0x00e0 }
            boolean r4 = io.sentry.android.core.C1179u.b(r2, r7, r5, r4)     // Catch:{ all -> 0x00e0 }
            r11.setDebug(r4)     // Catch:{ all -> 0x00e0 }
            boolean r4 = r11.isDebug()     // Catch:{ all -> 0x00e0 }
            if (r4 == 0) goto L_0x00eb
            java.lang.String r4 = "io.sentry.debug.level"
            io.sentry.S1 r5 = r11.getDiagnosticLevel()     // Catch:{ all -> 0x00e0 }
            java.lang.String r5 = r5.name()     // Catch:{ all -> 0x00e0 }
            java.util.Locale r1 = java.util.Locale.ROOT     // Catch:{ all -> 0x00e0 }
            java.lang.String r5 = r5.toLowerCase(r1)     // Catch:{ all -> 0x00e0 }
            java.lang.String r4 = io.sentry.android.core.C1179u.f(r2, r7, r4, r5)     // Catch:{ all -> 0x00e0 }
            if (r4 == 0) goto L_0x00eb
            java.lang.String r1 = r4.toUpperCase(r1)     // Catch:{ all -> 0x00e0 }
            io.sentry.S1 r1 = io.sentry.S1.valueOf(r1)     // Catch:{ all -> 0x00e0 }
            r11.setDiagnosticLevel(r1)     // Catch:{ all -> 0x00e0 }
            goto L_0x00eb
        L_0x00e0:
            r0 = move-exception
            r21 = r9
            r18 = r10
        L_0x00e5:
            r20 = r12
            r19 = r13
            goto L_0x05f2
        L_0x00eb:
            java.lang.String r1 = "io.sentry.anr.enable"
            boolean r4 = r11.isAnrEnabled()     // Catch:{ all -> 0x00e0 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x00e0 }
            r11.setAnrEnabled(r1)     // Catch:{ all -> 0x00e0 }
            java.lang.String r1 = "io.sentry.auto-session-tracking.enable"
            boolean r4 = r11.isEnableAutoSessionTracking()     // Catch:{ all -> 0x00e0 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x00e0 }
            r11.setEnableAutoSessionTracking(r1)     // Catch:{ all -> 0x00e0 }
            java.lang.Double r1 = r11.getSampleRate()     // Catch:{ all -> 0x00e0 }
            r4 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r1 != 0) goto L_0x011e
            java.lang.String r1 = "io.sentry.sample-rate"
            double r16 = io.sentry.android.core.C1179u.c(r2, r7, r1)     // Catch:{ all -> 0x00e0 }
            int r1 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x011e
            java.lang.Double r1 = java.lang.Double.valueOf(r16)     // Catch:{ all -> 0x00e0 }
            r11.setSampleRate(r1)     // Catch:{ all -> 0x00e0 }
        L_0x011e:
            java.lang.String r1 = "io.sentry.anr.report-debug"
            boolean r4 = r11.isAnrReportInDebug()     // Catch:{ all -> 0x00e0 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x00e0 }
            r11.setAnrReportInDebug(r1)     // Catch:{ all -> 0x00e0 }
            java.lang.String r1 = "io.sentry.anr.timeout-interval-millis"
            long r4 = r11.getAnrTimeoutIntervalMillis()     // Catch:{ all -> 0x00e0 }
            long r4 = io.sentry.android.core.C1179u.e(r2, r7, r1, r4)     // Catch:{ all -> 0x00e0 }
            r11.setAnrTimeoutIntervalMillis(r4)     // Catch:{ all -> 0x00e0 }
            java.lang.String r1 = "io.sentry.anr.attach-thread-dumps"
            boolean r4 = r11.isAttachAnrThreadDump()     // Catch:{ all -> 0x00e0 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x00e0 }
            r11.setAttachAnrThreadDump(r1)     // Catch:{ all -> 0x00e0 }
            java.lang.String r1 = "io.sentry.dsn"
            java.lang.String r4 = r11.getDsn()     // Catch:{ all -> 0x00e0 }
            java.lang.String r1 = io.sentry.android.core.C1179u.f(r2, r7, r1, r4)     // Catch:{ all -> 0x00e0 }
            java.lang.String r4 = "io.sentry.enabled"
            boolean r5 = r11.isEnabled()     // Catch:{ all -> 0x00e0 }
            boolean r4 = io.sentry.android.core.C1179u.b(r2, r7, r4, r5)     // Catch:{ all -> 0x00e0 }
            if (r4 == 0) goto L_0x0163
            if (r1 == 0) goto L_0x016c
            boolean r5 = r1.isEmpty()     // Catch:{ all -> 0x00e0 }
            if (r5 == 0) goto L_0x016c
        L_0x0163:
            r21 = r9
            r18 = r10
            r20 = r12
            r19 = r13
            goto L_0x019d
        L_0x016c:
            if (r1 != 0) goto L_0x0194
            io.sentry.ILogger r5 = r11.getLogger()     // Catch:{ all -> 0x00e0 }
            r18 = r10
            io.sentry.S1 r10 = io.sentry.S1.FATAL     // Catch:{ all -> 0x018f }
            r19 = r13
            java.lang.String r13 = "DSN is required. Use empty string to disable SDK."
            r21 = r9
            r20 = r12
            r12 = 0
            java.lang.Object[] r9 = new java.lang.Object[r12]     // Catch:{ all -> 0x0185 }
            r5.h(r10, r13, r9)     // Catch:{ all -> 0x0185 }
            goto L_0x01ab
        L_0x0185:
            r0 = move-exception
            goto L_0x05f2
        L_0x0188:
            r0 = move-exception
            r21 = r9
            r20 = r12
            goto L_0x05f2
        L_0x018f:
            r0 = move-exception
            r21 = r9
            goto L_0x00e5
        L_0x0194:
            r21 = r9
            r18 = r10
            r20 = r12
            r19 = r13
            goto L_0x01ab
        L_0x019d:
            io.sentry.ILogger r5 = r11.getLogger()     // Catch:{ all -> 0x0185 }
            io.sentry.S1 r9 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0185 }
            java.lang.String r10 = "Sentry enabled flag set to false or DSN is empty: disabling sentry-android"
            r12 = 0
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0185 }
            r5.h(r9, r10, r13)     // Catch:{ all -> 0x0185 }
        L_0x01ab:
            r11.setEnabled(r4)     // Catch:{ all -> 0x0185 }
            r11.setDsn(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.ndk.enable"
            boolean r4 = r11.isEnableNdk()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableNdk(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.ndk.scope-sync.enable"
            boolean r4 = r11.isEnableScopeSync()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableScopeSync(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.release"
            java.lang.String r4 = r11.getRelease()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = io.sentry.android.core.C1179u.f(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setRelease(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.environment"
            java.lang.String r4 = r11.getEnvironment()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = io.sentry.android.core.C1179u.f(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnvironment(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.session-tracking.timeout-interval-millis"
            long r4 = r11.getSessionTrackingIntervalMillis()     // Catch:{ all -> 0x0185 }
            long r4 = io.sentry.android.core.C1179u.e(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setSessionTrackingIntervalMillis(r4)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.max-breadcrumbs"
            int r4 = r11.getMaxBreadcrumbs()     // Catch:{ all -> 0x0185 }
            long r4 = (long) r4     // Catch:{ all -> 0x0185 }
            long r4 = io.sentry.android.core.C1179u.e(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            int r1 = (int) r4     // Catch:{ all -> 0x0185 }
            r11.setMaxBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.breadcrumbs.activity-lifecycle"
            boolean r4 = r11.isEnableActivityLifecycleBreadcrumbs()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableActivityLifecycleBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.breadcrumbs.app-lifecycle"
            boolean r4 = r11.isEnableAppLifecycleBreadcrumbs()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableAppLifecycleBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.breadcrumbs.system-events"
            boolean r4 = r11.isEnableSystemEventBreadcrumbs()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableSystemEventBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.breadcrumbs.app-components"
            boolean r4 = r11.isEnableAppComponentBreadcrumbs()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableAppComponentBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.breadcrumbs.user-interaction"
            boolean r4 = r11.isEnableUserInteractionBreadcrumbs()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableUserInteractionBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.breadcrumbs.network-events"
            boolean r4 = r11.isEnableNetworkEventBreadcrumbs()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableNetworkEventBreadcrumbs(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.uncaught-exception-handler.enable"
            boolean r4 = r11.isEnableUncaughtExceptionHandler()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableUncaughtExceptionHandler(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.attach-threads"
            boolean r4 = r11.isAttachThreads()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setAttachThreads(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.attach-screenshot"
            boolean r4 = r11.isAttachScreenshot()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setAttachScreenshot(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.attach-view-hierarchy"
            boolean r4 = r11.isAttachViewHierarchy()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setAttachViewHierarchy(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.send-client-reports"
            boolean r4 = r11.isSendClientReports()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setSendClientReports(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.auto-init"
            r4 = 1
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            if (r1 == 0) goto L_0x029e
            io.sentry.k0 r1 = io.sentry.C1221k0.LOW     // Catch:{ all -> 0x0185 }
            r11.setInitPriority(r1)     // Catch:{ all -> 0x0185 }
        L_0x029e:
            java.lang.String r1 = "io.sentry.force-init"
            boolean r4 = r11.isForceInit()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setForceInit(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.additional-context"
            boolean r4 = r11.isCollectAdditionalContext()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setCollectAdditionalContext(r1)     // Catch:{ all -> 0x0185 }
            java.lang.Double r1 = r11.getTracesSampleRate()     // Catch:{ all -> 0x0185 }
            if (r1 != 0) goto L_0x02d1
            java.lang.String r1 = "io.sentry.traces.sample-rate"
            double r4 = io.sentry.android.core.C1179u.c(r2, r7, r1)     // Catch:{ all -> 0x0185 }
            r9 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x02d1
            java.lang.Double r1 = java.lang.Double.valueOf(r4)     // Catch:{ all -> 0x0185 }
            r11.setTracesSampleRate(r1)     // Catch:{ all -> 0x0185 }
        L_0x02d1:
            java.lang.String r1 = "io.sentry.traces.trace-sampling"
            boolean r4 = r11.isTraceSampling()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setTraceSampling(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.traces.activity.enable"
            boolean r4 = r11.isEnableAutoActivityLifecycleTracing()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableAutoActivityLifecycleTracing(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.traces.activity.auto-finish.enable"
            boolean r4 = r11.isEnableActivityLifecycleTracingAutoFinish()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableActivityLifecycleTracingAutoFinish(r1)     // Catch:{ all -> 0x0185 }
            java.lang.Double r1 = r11.getProfilesSampleRate()     // Catch:{ all -> 0x0185 }
            if (r1 != 0) goto L_0x0311
            java.lang.String r1 = "io.sentry.traces.profiling.sample-rate"
            double r4 = io.sentry.android.core.C1179u.c(r2, r7, r1)     // Catch:{ all -> 0x0185 }
            r9 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x0311
            java.lang.Double r1 = java.lang.Double.valueOf(r4)     // Catch:{ all -> 0x0185 }
            r11.setProfilesSampleRate(r1)     // Catch:{ all -> 0x0185 }
        L_0x0311:
            java.lang.Double r1 = r11.getProfileSessionSampleRate()     // Catch:{ all -> 0x0185 }
            if (r1 != 0) goto L_0x032a
            java.lang.String r1 = "io.sentry.traces.profiling.session-sample-rate"
            double r4 = io.sentry.android.core.C1179u.c(r2, r7, r1)     // Catch:{ all -> 0x0185 }
            r9 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r1 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x032a
            java.lang.Double r1 = java.lang.Double.valueOf(r4)     // Catch:{ all -> 0x0185 }
            r11.setProfileSessionSampleRate(r1)     // Catch:{ all -> 0x0185 }
        L_0x032a:
            java.lang.String r1 = "io.sentry.traces.profiling.lifecycle"
            io.sentry.c1 r4 = r11.getProfileLifecycle()     // Catch:{ all -> 0x0185 }
            java.lang.String r4 = r4.name()     // Catch:{ all -> 0x0185 }
            java.util.Locale r5 = java.util.Locale.ROOT     // Catch:{ all -> 0x0185 }
            java.lang.String r4 = r4.toLowerCase(r5)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = io.sentry.android.core.C1179u.f(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            if (r1 == 0) goto L_0x034b
            java.lang.String r1 = r1.toUpperCase(r5)     // Catch:{ all -> 0x0185 }
            io.sentry.c1 r1 = io.sentry.C1192c1.valueOf(r1)     // Catch:{ all -> 0x0185 }
            r11.setProfileLifecycle(r1)     // Catch:{ all -> 0x0185 }
        L_0x034b:
            java.lang.String r1 = "io.sentry.traces.profiling.start-on-app-start"
            boolean r4 = r11.isStartProfilerOnAppStart()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setStartProfilerOnAppStart(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.traces.user-interaction.enable"
            boolean r4 = r11.isEnableUserInteractionTracing()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableUserInteractionTracing(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.traces.time-to-full-display.enable"
            boolean r4 = r11.isEnableTimeToFullDisplayTracing()     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableTimeToFullDisplayTracing(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.traces.idle-timeout"
            r4 = -1
            long r9 = io.sentry.android.core.C1179u.e(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x0385
            java.lang.Long r1 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x0185 }
            r11.setIdleTimeout(r1)     // Catch:{ all -> 0x0185 }
        L_0x0385:
            java.util.List r1 = io.sentry.android.core.C1179u.d(r2, r7, r6)     // Catch:{ all -> 0x0185 }
            boolean r4 = r2.containsKey(r6)     // Catch:{ all -> 0x0185 }
            if (r4 == 0) goto L_0x0399
            if (r1 != 0) goto L_0x0399
            java.util.List r1 = java.util.Collections.emptyList()     // Catch:{ all -> 0x0185 }
            r11.setTracePropagationTargets(r1)     // Catch:{ all -> 0x0185 }
            goto L_0x039e
        L_0x0399:
            if (r1 == 0) goto L_0x039e
            r11.setTracePropagationTargets(r1)     // Catch:{ all -> 0x0185 }
        L_0x039e:
            java.lang.String r1 = "io.sentry.traces.frames-tracking"
            r4 = 1
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setEnableFramesTracking(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.proguard-uuid"
            java.lang.String r4 = r11.getProguardUuid()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = io.sentry.android.core.C1179u.f(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r11.setProguardUuid(r1)     // Catch:{ all -> 0x0185 }
            io.sentry.protocol.r r1 = r11.getSdkVersion()     // Catch:{ all -> 0x0185 }
            if (r1 != 0) goto L_0x03c0
            io.sentry.protocol.r r1 = new io.sentry.protocol.r     // Catch:{ all -> 0x0185 }
            r1.<init>(r0, r0)     // Catch:{ all -> 0x0185 }
        L_0x03c0:
            java.lang.String r0 = "io.sentry.sdk.name"
            java.lang.String r4 = r1.f19237a     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = io.sentry.android.core.C1179u.g(r2, r7, r0, r4)     // Catch:{ all -> 0x0185 }
            java.lang.String r4 = "name is required."
            k4.u0.y(r0, r4)     // Catch:{ all -> 0x0185 }
            r1.f19237a = r0     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.sdk.version"
            java.lang.String r4 = r1.f19238b     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = io.sentry.android.core.C1179u.g(r2, r7, r0, r4)     // Catch:{ all -> 0x0185 }
            java.lang.String r4 = "version is required."
            k4.u0.y(r0, r4)     // Catch:{ all -> 0x0185 }
            r1.f19238b = r0     // Catch:{ all -> 0x0185 }
            r11.setSdkVersion(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.send-default-pii"
            boolean r1 = r11.isSendDefaultPii()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setSendDefaultPii(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.gradle-plugin-integrations"
            java.util.List r0 = io.sentry.android.core.C1179u.d(r2, r7, r0)     // Catch:{ all -> 0x0185 }
            if (r0 == 0) goto L_0x0418
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0185 }
        L_0x03fa:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0185 }
            if (r1 == 0) goto L_0x0418
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0185 }
            io.sentry.Q1 r4 = io.sentry.Q1.c()     // Catch:{ all -> 0x0185 }
            r4.getClass()     // Catch:{ all -> 0x0185 }
            java.lang.String r5 = "integration is required."
            k4.u0.y(r1, r5)     // Catch:{ all -> 0x0185 }
            java.util.concurrent.CopyOnWriteArraySet r4 = r4.f18144a     // Catch:{ all -> 0x0185 }
            r4.add(r1)     // Catch:{ all -> 0x0185 }
            goto L_0x03fa
        L_0x0418:
            java.lang.String r0 = "io.sentry.enable-root-check"
            boolean r1 = r11.isEnableRootCheck()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setEnableRootCheck(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.send-modules"
            boolean r1 = r11.isSendModules()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setSendModules(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.performance-v2.enable"
            boolean r1 = r11.isEnablePerformanceV2()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setEnablePerformanceV2(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.profiling.enable-app-start"
            boolean r1 = r11.isEnableAppStartProfiling()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setEnableAppStartProfiling(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.enable-scope-persistence"
            boolean r1 = r11.isEnableScopePersistence()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setEnableScopePersistence(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.traces.enable-auto-id-generation"
            boolean r1 = r11.isEnableAutoTraceIdGeneration()     // Catch:{ all -> 0x0185 }
            boolean r0 = io.sentry.android.core.C1179u.b(r2, r7, r0, r1)     // Catch:{ all -> 0x0185 }
            r11.setEnableAutoTraceIdGeneration(r0)     // Catch:{ all -> 0x0185 }
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.Double r0 = r0.f19307a     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = " is not valid. Use null to disable or values >= 0.0 and <= 1.0."
            java.lang.String r4 = "The value "
            if (r0 != 0) goto L_0x04a8
            java.lang.String r0 = "io.sentry.session-replay.session-sample-rate"
            double r5 = io.sentry.android.core.C1179u.c(r2, r7, r0)     // Catch:{ all -> 0x0185 }
            r9 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 == 0) goto L_0x04a8
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ all -> 0x0185 }
            r0.getClass()     // Catch:{ all -> 0x0185 }
            r6 = 1
            boolean r9 = l1.C1393f.p(r5, r6)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x0493
            r0.f19307a = r5     // Catch:{ all -> 0x0185 }
            goto L_0x04a8
        L_0x0493:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0185 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0185 }
            r2.<init>(r4)     // Catch:{ all -> 0x0185 }
            r2.append(r5)     // Catch:{ all -> 0x0185 }
            r2.append(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0185 }
            r0.<init>(r1)     // Catch:{ all -> 0x0185 }
            throw r0     // Catch:{ all -> 0x0185 }
        L_0x04a8:
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.Double r0 = r0.f19308b     // Catch:{ all -> 0x0185 }
            if (r0 != 0) goto L_0x04e6
            java.lang.String r0 = "io.sentry.session-replay.on-error-sample-rate"
            double r5 = io.sentry.android.core.C1179u.c(r2, r7, r0)     // Catch:{ all -> 0x0185 }
            r9 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 == 0) goto L_0x04e6
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ all -> 0x0185 }
            r0.getClass()     // Catch:{ all -> 0x0185 }
            r6 = 1
            boolean r9 = l1.C1393f.p(r5, r6)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x04d1
            r0.f19308b = r5     // Catch:{ all -> 0x0185 }
            goto L_0x04e6
        L_0x04d1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0185 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0185 }
            r2.<init>(r4)     // Catch:{ all -> 0x0185 }
            r2.append(r5)     // Catch:{ all -> 0x0185 }
            r2.append(r1)     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0185 }
            r0.<init>(r1)     // Catch:{ all -> 0x0185 }
            throw r0     // Catch:{ all -> 0x0185 }
        L_0x04e6:
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.session-replay.mask-all-text"
            r4 = 1
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            java.lang.String r4 = "android.widget.TextView"
            if (r1 == 0) goto L_0x0500
            java.util.concurrent.CopyOnWriteArraySet r1 = r0.f19309c     // Catch:{ all -> 0x0185 }
            r1.add(r4)     // Catch:{ all -> 0x0185 }
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f19310d     // Catch:{ all -> 0x0185 }
            r0.remove(r4)     // Catch:{ all -> 0x0185 }
            goto L_0x050a
        L_0x0500:
            java.util.concurrent.CopyOnWriteArraySet r1 = r0.f19310d     // Catch:{ all -> 0x0185 }
            r1.add(r4)     // Catch:{ all -> 0x0185 }
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f19309c     // Catch:{ all -> 0x0185 }
            r0.remove(r4)     // Catch:{ all -> 0x0185 }
        L_0x050a:
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.session-replay.mask-all-images"
            r4 = 1
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            java.lang.String r4 = "android.widget.ImageView"
            if (r1 == 0) goto L_0x0524
            java.util.concurrent.CopyOnWriteArraySet r1 = r0.f19309c     // Catch:{ all -> 0x0185 }
            r1.add(r4)     // Catch:{ all -> 0x0185 }
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f19310d     // Catch:{ all -> 0x0185 }
            r0.remove(r4)     // Catch:{ all -> 0x0185 }
            goto L_0x052e
        L_0x0524:
            java.util.concurrent.CopyOnWriteArraySet r1 = r0.f19310d     // Catch:{ all -> 0x0185 }
            r1.add(r4)     // Catch:{ all -> 0x0185 }
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f19309c     // Catch:{ all -> 0x0185 }
            r0.remove(r4)     // Catch:{ all -> 0x0185 }
        L_0x052e:
            io.sentry.q2 r0 = r11.getSessionReplay()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.session-replay.debug"
            r4 = 0
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f19317l = r1     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.ignored-errors"
            java.util.List r0 = io.sentry.android.core.C1179u.d(r2, r7, r0)     // Catch:{ all -> 0x0185 }
            r11.setIgnoredErrors(r0)     // Catch:{ all -> 0x0185 }
            java.lang.String r0 = "io.sentry.in-app-includes"
            java.util.List r0 = io.sentry.android.core.C1179u.d(r2, r7, r0)     // Catch:{ all -> 0x0185 }
            if (r0 == 0) goto L_0x0566
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x0185 }
            if (r1 != 0) goto L_0x0566
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0185 }
        L_0x0556:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0185 }
            if (r1 == 0) goto L_0x0566
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0185 }
            r11.addInAppInclude(r1)     // Catch:{ all -> 0x0185 }
            goto L_0x0556
        L_0x0566:
            java.lang.String r0 = "io.sentry.in-app-excludes"
            java.util.List r0 = io.sentry.android.core.C1179u.d(r2, r7, r0)     // Catch:{ all -> 0x0185 }
            if (r0 == 0) goto L_0x0588
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x0185 }
            if (r1 != 0) goto L_0x0588
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0185 }
        L_0x0578:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0185 }
            if (r1 == 0) goto L_0x0588
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0185 }
            r11.addInAppExclude(r1)     // Catch:{ all -> 0x0185 }
            goto L_0x0578
        L_0x0588:
            io.sentry.h2 r0 = r11.getLogs()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.logs.enabled"
            io.sentry.h2 r4 = r11.getLogs()     // Catch:{ all -> 0x0185 }
            boolean r4 = r4.f18966a     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18966a = r1     // Catch:{ all -> 0x0185 }
            io.sentry.N1 r0 = r11.getFeedbackOptions()     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.feedback.is-name-required"
            boolean r4 = r0.f18129a     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18129a = r1     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.feedback.show-name"
            boolean r4 = r0.f18130b     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18130b = r1     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.feedback.is-email-required"
            boolean r4 = r0.f18131c     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18131c = r1     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.feedback.show-email"
            boolean r4 = r0.f18132d     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18132d = r1     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.feedback.use-sentry-user"
            boolean r4 = r0.f18133e     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18133e = r1     // Catch:{ all -> 0x0185 }
            java.lang.String r1 = "io.sentry.feedback.show-branding"
            boolean r4 = r0.f18134f     // Catch:{ all -> 0x0185 }
            boolean r1 = io.sentry.android.core.C1179u.b(r2, r7, r1, r4)     // Catch:{ all -> 0x0185 }
            r0.f18134f = r1     // Catch:{ all -> 0x0185 }
            goto L_0x05e3
        L_0x05db:
            r21 = r9
            r18 = r10
            r20 = r12
            r19 = r13
        L_0x05e3:
            io.sentry.ILogger r0 = r11.getLogger()     // Catch:{ all -> 0x0185 }
            io.sentry.S1 r1 = io.sentry.S1.INFO     // Catch:{ all -> 0x0185 }
            java.lang.String r2 = "Retrieving configuration from AndroidManifest.xml"
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ all -> 0x0185 }
            r0.h(r1, r2, r4)     // Catch:{ all -> 0x0185 }
            goto L_0x05fd
        L_0x05f2:
            io.sentry.ILogger r1 = r11.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.ERROR
            java.lang.String r4 = "Failed to read configuration from android manifest metadata."
            r1.q(r2, r4, r0)
        L_0x05fd:
            java.io.File r0 = new java.io.File
            java.io.File r1 = r3.getCacheDir()
            java.lang.String r2 = "sentry"
            r0.<init>(r1, r2)
            java.lang.String r0 = r0.getAbsolutePath()
            r11.setCacheDirPath(r0)
            android.content.pm.PackageInfo r0 = io.sentry.android.core.C.c(r3, r14)
            if (r0 == 0) goto L_0x0651
            java.lang.String r1 = r11.getRelease()
            if (r1 != 0) goto L_0x0642
            java.lang.String r1 = io.sentry.android.core.C.d(r0, r14)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = r0.packageName
            r2.append(r4)
            java.lang.String r4 = "@"
            r2.append(r4)
            java.lang.String r4 = r0.versionName
            r2.append(r4)
            java.lang.String r4 = "+"
            r2.append(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r11.setRelease(r1)
        L_0x0642:
            java.lang.String r0 = r0.packageName
            if (r0 == 0) goto L_0x0651
            java.lang.String r1 = "android."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L_0x0651
            r11.addInAppInclude(r0)
        L_0x0651:
            java.lang.String r0 = r11.getDistinctId()
            if (r0 != 0) goto L_0x066b
            java.lang.String r0 = io.sentry.android.core.L.a(r3)     // Catch:{ RuntimeException -> 0x065f }
            r11.setDistinctId(r0)     // Catch:{ RuntimeException -> 0x065f }
            goto L_0x066b
        L_0x065f:
            r0 = move-exception
            io.sentry.ILogger r1 = r11.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.ERROR
            java.lang.String r3 = "Could not generate distinct Id."
            r1.q(r2, r3, r0)
        L_0x066b:
            r3 = r8
            r4 = r11
            r5 = r14
            r6 = r15
            r7 = r21
            r1 = r8
            r8 = r20
            r2 = r21
            r9 = r19
            r10 = r18
            io.sentry.android.core.C1173n.b(r3, r4, r5, r6, r7, r8, r9, r10)
            io.sentry.util.a r0 = io.sentry.android.core.T.f18362b     // Catch:{ all -> 0x0680 }
            goto L_0x068d
        L_0x0680:
            r0 = move-exception
            r3 = r0
            io.sentry.ILogger r0 = r11.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r5 = "Error in the 'OptionsConfiguration.configure' callback."
            r0.q(r4, r5, r3)
        L_0x068d:
            io.sentry.android.core.performance.f r0 = io.sentry.android.core.performance.f.d()
            boolean r3 = r11.isEnablePerformanceV2()
            r4 = 0
            if (r3 == 0) goto L_0x06ae
            int r3 = android.os.Build.VERSION.SDK_INT
            r6 = 24
            if (r3 < r6) goto L_0x06ae
            io.sentry.android.core.performance.g r3 = r0.f18582c
            long r6 = r3.f18595c
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 != 0) goto L_0x06ae
            long r6 = android.os.Process.getStartUptimeMillis()
            r3.c(r6)
        L_0x06ae:
            android.content.Context r3 = r1.getApplicationContext()
            boolean r3 = r3 instanceof android.app.Application
            if (r3 == 0) goto L_0x06bf
            android.content.Context r3 = r1.getApplicationContext()
            android.app.Application r3 = (android.app.Application) r3
            r0.f(r3)
        L_0x06bf:
            io.sentry.android.core.performance.g r0 = r0.f18583d
            long r6 = r0.f18595c
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x06cc
            long r3 = io.sentry.android.core.T.f18361a
            r0.c(r3)
        L_0x06cc:
            io.sentry.android.core.C1173n.a(r11, r1, r14, r15, r2)
            r5 = r19
            r4 = r20
            io.sentry.android.core.T.a(r11, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.C0093g.e(io.sentry.m2):void");
    }

    public void f(B4.b bVar) {
        ((a) this.f2640b).f(bVar);
        ((a) this.f2641c).f(bVar);
    }

    public Object g() {
        String str = (String) this.f2641c;
        ((t) this.f2640b).getClass();
        Charset charset = j.f19469a;
        if (str.equals("0000-0000")) {
            str = "00000000-0000-0000-0000-000000000000";
        }
        return str.replace("-", "");
    }

    public Object h(D8.a aVar) {
        String str;
        switch (this.f2639a) {
            case 2:
                Context context = (Context) aVar.a(Context.class);
                switch (((C4.g) this.f2641c).f579a) {
                    case 22:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo == null) {
                            str = "";
                            break;
                        } else {
                            str = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                    case 23:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null && Build.VERSION.SDK_INT >= 24) {
                            str = String.valueOf(applicationInfo2.minSdkVersion);
                            break;
                        } else {
                            str = "";
                            break;
                        }
                        break;
                    case 24:
                        int i6 = Build.VERSION.SDK_INT;
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                                if (i6 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                    if (i6 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                        str = "embedded";
                                        break;
                                    } else {
                                        str = "";
                                        break;
                                    }
                                } else {
                                    str = "auto";
                                    break;
                                }
                            } else {
                                str = "watch";
                                break;
                            }
                        } else {
                            str = "tv";
                            break;
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName == null) {
                            str = "";
                            break;
                        } else {
                            str = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        }
                }
                return new K4.a((String) this.f2640b, str);
            default:
                String str2 = (String) this.f2640b;
                C0406b bVar = (C0406b) this.f2641c;
                try {
                    Trace.beginSection(str2);
                    return bVar.f8854f.h(aVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
        return java.lang.Long.valueOf(((io.sentry.vendor.gson.stream.a) r0.f19534b).q0());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        return java.lang.Double.valueOf(((io.sentry.vendor.gson.stream.a) r0.f19534b).n0());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0018 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object i() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2641c
            io.sentry.x0 r0 = (io.sentry.C1266x0) r0
            java.lang.Object r1 = r3.f2640b
            Y1.e r1 = (Y1.e) r1
            r1.getClass()
            java.lang.Object r1 = r0.f19534b     // Catch:{ Exception -> 0x0018 }
            io.sentry.vendor.gson.stream.a r1 = (io.sentry.vendor.gson.stream.a) r1     // Catch:{ Exception -> 0x0018 }
            int r1 = r1.p0()     // Catch:{ Exception -> 0x0018 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0018 }
            goto L_0x0031
        L_0x0018:
            java.lang.Object r1 = r0.f19534b     // Catch:{ Exception -> 0x0025 }
            io.sentry.vendor.gson.stream.a r1 = (io.sentry.vendor.gson.stream.a) r1     // Catch:{ Exception -> 0x0025 }
            double r1 = r1.n0()     // Catch:{ Exception -> 0x0025 }
            java.lang.Double r0 = java.lang.Double.valueOf(r1)     // Catch:{ Exception -> 0x0025 }
            goto L_0x0031
        L_0x0025:
            java.lang.Object r0 = r0.f19534b
            io.sentry.vendor.gson.stream.a r0 = (io.sentry.vendor.gson.stream.a) r0
            long r0 = r0.q0()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L_0x0031:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.C0093g.i():java.lang.Object");
    }

    public Object p(C0939p pVar) {
        k kVar = (k) this.f2640b;
        String str = (String) this.f2641c;
        synchronized (kVar) {
            ((e) kVar.f2655b).remove(str);
        }
        return pVar;
    }

    public void u(C0939p pVar) {
        int i6 = EnhancedIntentService.f14319f;
        ((EnhancedIntentService) this.f2640b).a((Intent) this.f2641c);
    }

    public /* synthetic */ C0093g(Object obj, Object obj2, int i6) {
        this.f2639a = i6;
        this.f2640b = obj;
        this.f2641c = obj2;
    }

    public /* synthetic */ C0093g(ExecutorService executorService, V7.a aVar) {
        this.f2639a = 6;
        this.f2640b = executorService;
        this.f2641c = (kotlin.jvm.internal.l) aVar;
    }
}
