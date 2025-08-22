package io.sentry.android.core;

import android.content.Context;
import g6.C1006w;
import io.sentry.A;
import io.sentry.B0;
import io.sentry.F;
import io.sentry.cache.e;
import io.sentry.hints.a;
import io.sentry.hints.b;
import io.sentry.m2;
import io.sentry.o2;
import io.sentry.util.d;

/* renamed from: io.sentry.android.core.v  reason: case insensitive filesystem */
public final class C1180v implements A {

    /* renamed from: a  reason: collision with root package name */
    public final Context f18618a;

    /* renamed from: b  reason: collision with root package name */
    public final SentryAndroidOptions f18619b;

    /* renamed from: c  reason: collision with root package name */
    public final D f18620c;

    /* renamed from: d  reason: collision with root package name */
    public final C1006w f18621d;

    /* renamed from: e  reason: collision with root package name */
    public final e f18622e;

    public C1180v(Context context, D d9, SentryAndroidOptions sentryAndroidOptions) {
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18618a = applicationContext != null ? applicationContext : context;
        this.f18619b = sentryAndroidOptions;
        this.f18620c = d9;
        this.f18622e = sentryAndroidOptions.findPersistingScopeObserver();
        this.f18621d = new C1006w((Object) new B0(sentryAndroidOptions));
    }

    public static boolean d(b bVar) {
        if (bVar instanceof a) {
            return "anr_background".equals(((a) bVar).e());
        }
        return false;
    }

    public final o2 a(o2 o2Var, F f9) {
        return o2Var;
    }

    public final io.sentry.protocol.A b(io.sentry.protocol.A a3, F f9) {
        return a3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v44, resolved type: io.sentry.protocol.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v47, resolved type: io.sentry.protocol.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v86, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v90, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v169, resolved type: io.sentry.protocol.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v170, resolved type: io.sentry.protocol.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v173, resolved type: io.sentry.protocol.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v174, resolved type: io.sentry.protocol.d} */
    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, io.sentry.protocol.k] */
    /* JADX WARNING: type inference failed for: r0v73, types: [io.sentry.protocol.E, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r13v10, types: [io.sentry.protocol.f, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v27, types: [io.sentry.protocol.z, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v162, types: [io.sentry.protocol.y, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x044a  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x045f  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x049d  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x04a6  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x04b6  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x04d6  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x04e8  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x050a  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x0513  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x051b  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x0552 A[Catch:{ all -> 0x0567 }] */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x0581  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x05c6  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x05d2 A[SYNTHETIC, Splitter:B:265:0x05d2] */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x05fd A[Catch:{ all -> 0x063a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.M1 c(io.sentry.M1 r26, io.sentry.F r27) {
        /*
            r25 = this;
            r1 = r25
            r2 = r26
            r3 = 1
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r27)
            boolean r4 = r0 instanceof io.sentry.hints.b
            r5 = 0
            io.sentry.android.core.SentryAndroidOptions r6 = r1.f18619b
            if (r4 != 0) goto L_0x001e
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.WARNING
            java.lang.String r4 = "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping."
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r0.h(r3, r4, r5)
            return r2
        L_0x001e:
            io.sentry.protocol.k r4 = new io.sentry.protocol.k
            r4.<init>()
            r7 = r0
            io.sentry.hints.b r7 = (io.sentry.hints.b) r7
            boolean r8 = r7.a()
            if (r8 != 0) goto L_0x0031
            java.lang.String r8 = "HistoricalAppExitInfo"
            r4.f19194a = r8
            goto L_0x0035
        L_0x0031:
            java.lang.String r8 = "AppExitInfo"
            r4.f19194a = r8
        L_0x0035:
            r8 = r0
            io.sentry.hints.b r8 = (io.sentry.hints.b) r8
            boolean r0 = d(r8)
            if (r0 == 0) goto L_0x0041
            java.lang.String r0 = "Background ANR"
            goto L_0x0043
        L_0x0041:
            java.lang.String r0 = "ANR"
        L_0x0043:
            io.sentry.android.core.ApplicationNotResponding r9 = new io.sentry.android.core.ApplicationNotResponding
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r9.<init>(r0, r10)
            V1.c r0 = r2.f18122s
            if (r0 == 0) goto L_0x0053
            java.util.ArrayList r0 = r0.f5900a
            goto L_0x0054
        L_0x0053:
            r0 = 0
        L_0x0054:
            if (r0 == 0) goto L_0x0073
            java.util.Iterator r0 = r0.iterator()
        L_0x005a:
            boolean r11 = r0.hasNext()
            if (r11 == 0) goto L_0x0073
            java.lang.Object r11 = r0.next()
            io.sentry.protocol.z r11 = (io.sentry.protocol.z) r11
            java.lang.String r12 = r11.f19296c
            if (r12 == 0) goto L_0x005a
            java.lang.String r13 = "main"
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x005a
            goto L_0x0074
        L_0x0073:
            r11 = 0
        L_0x0074:
            if (r11 != 0) goto L_0x0082
            io.sentry.protocol.z r11 = new io.sentry.protocol.z
            r11.<init>()
            io.sentry.protocol.y r0 = new io.sentry.protocol.y
            r0.<init>()
            r11.f19302i = r0
        L_0x0082:
            g6.w r0 = r1.f18621d
            r0.getClass()
            io.sentry.protocol.y r0 = r11.f19302i
            if (r0 != 0) goto L_0x0091
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r5)
            goto L_0x00a2
        L_0x0091:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r3)
            java.lang.Long r11 = r11.f19294a
            java.util.List r0 = r0.f19290a
            io.sentry.protocol.s r0 = g6.C1006w.j(r9, r4, r11, r0, r3)
            r12.add(r0)
            r0 = r12
        L_0x00a2:
            V1.c r4 = new V1.c
            r4.<init>((java.util.List) r0)
            r2.f18123t = r4
            java.lang.String r0 = r2.f17970h
            if (r0 != 0) goto L_0x00b1
            java.lang.String r0 = "java"
            r2.f17970h = r0
        L_0x00b1:
            io.sentry.protocol.c r4 = r2.f17964b
            io.sentry.protocol.m r0 = r4.f()
            android.content.Context r9 = r1.f18618a
            io.sentry.android.core.G r11 = io.sentry.android.core.G.c(r9, r6)
            io.sentry.protocol.m r11 = r11.f18283g
            r4.p(r11)
            if (r0 == 0) goto L_0x00ec
            java.lang.String r11 = r0.f19208a
            if (r11 == 0) goto L_0x00e7
            boolean r12 = r11.isEmpty()
            if (r12 != 0) goto L_0x00e7
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "os_"
            r12.<init>(r13)
            java.lang.String r11 = r11.trim()
            java.util.Locale r13 = java.util.Locale.ROOT
            java.lang.String r11 = r11.toLowerCase(r13)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            goto L_0x00e9
        L_0x00e7:
            java.lang.String r11 = "os_1"
        L_0x00e9:
            r4.j(r0, r11)
        L_0x00ec:
            io.sentry.protocol.f r0 = r4.e()
            java.lang.String r11 = "Error getting installationId."
            io.sentry.android.core.D r12 = r1.f18620c
            if (r0 != 0) goto L_0x01a9
            io.sentry.protocol.f r13 = new io.sentry.protocol.f
            r13.<init>()
            java.lang.String r0 = android.os.Build.MANUFACTURER
            r13.f19147b = r0
            java.lang.String r0 = android.os.Build.BRAND
            r13.f19148c = r0
            io.sentry.ILogger r0 = r6.getLogger()
            java.lang.String r0 = io.sentry.android.core.C.a(r0)
            r13.f19149d = r0
            java.lang.String r0 = android.os.Build.MODEL
            r13.f19150e = r0
            java.lang.String r0 = android.os.Build.ID
            r13.f19151f = r0
            java.lang.String[] r0 = android.os.Build.SUPPORTED_ABIS
            r13.f19152g = r0
            io.sentry.ILogger r0 = r6.getLogger()
            android.app.ActivityManager$MemoryInfo r0 = io.sentry.android.core.C.b(r9, r0)
            if (r0 == 0) goto L_0x012b
            long r14 = r0.totalMem
            java.lang.Long r0 = java.lang.Long.valueOf(r14)
            r13.f19157m = r0
        L_0x012b:
            java.lang.Boolean r0 = r12.b()
            r13.f19156l = r0
            io.sentry.ILogger r14 = r6.getLogger()
            android.content.res.Resources r0 = r9.getResources()     // Catch:{ all -> 0x013e }
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch:{ all -> 0x013e }
            goto L_0x0147
        L_0x013e:
            r0 = move-exception
            io.sentry.S1 r15 = io.sentry.S1.ERROR
            java.lang.String r10 = "Error getting DisplayMetrics."
            r14.q(r15, r10, r0)
            r0 = 0
        L_0x0147:
            if (r0 == 0) goto L_0x0169
            int r10 = r0.widthPixels
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r13.f19165u = r10
            int r10 = r0.heightPixels
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r13.f19166v = r10
            float r10 = r0.density
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r13.f19167w = r10
            int r0 = r0.densityDpi
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r13.x = r0
        L_0x0169:
            java.lang.String r0 = r13.f19137A
            if (r0 != 0) goto L_0x0180
            java.lang.String r0 = io.sentry.android.core.L.a(r9)     // Catch:{ all -> 0x0172 }
            goto L_0x017e
        L_0x0172:
            r0 = move-exception
            r10 = r0
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r14 = io.sentry.S1.ERROR
            r0.q(r14, r11, r10)
            r0 = 0
        L_0x017e:
            r13.f19137A = r0
        L_0x0180:
            io.sentry.android.core.internal.util.e r0 = io.sentry.android.core.internal.util.e.f18508c
            java.util.ArrayList r0 = r0.a()
            boolean r10 = r0.isEmpty()
            if (r10 != 0) goto L_0x01a6
            java.lang.Object r10 = java.util.Collections.max(r0)
            java.lang.Integer r10 = (java.lang.Integer) r10
            double r14 = r10.doubleValue()
            java.lang.Double r10 = java.lang.Double.valueOf(r14)
            r13.f19142F = r10
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r13.f19141E = r0
        L_0x01a6:
            r4.n(r13)
        L_0x01a9:
            boolean r0 = r7.a()
            if (r0 != 0) goto L_0x01bd
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            java.lang.String r4 = "The event is Backfillable, but should not be enriched, skipping."
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r0.h(r3, r4, r5)
            return r2
        L_0x01bd:
            io.sentry.protocol.n r0 = r2.f17966d
            if (r0 != 0) goto L_0x01cd
            java.lang.String r0 = "request.json"
            java.lang.Class<io.sentry.protocol.n> r7 = io.sentry.protocol.n.class
            java.lang.Object r0 = r1.e(r6, r0, r7)
            io.sentry.protocol.n r0 = (io.sentry.protocol.n) r0
            r2.f17966d = r0
        L_0x01cd:
            io.sentry.protocol.E r0 = r2.f17971i
            if (r0 != 0) goto L_0x01dd
            java.lang.String r0 = "user.json"
            java.lang.Class<io.sentry.protocol.E> r7 = io.sentry.protocol.E.class
            java.lang.Object r0 = r1.e(r6, r0, r7)
            io.sentry.protocol.E r0 = (io.sentry.protocol.E) r0
            r2.f17971i = r0
        L_0x01dd:
            java.lang.String r7 = "tags.json"
            java.lang.Class<java.util.Map> r10 = java.util.Map.class
            java.lang.Object r0 = r1.e(r6, r7, r10)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L_0x01ea
            goto L_0x022b
        L_0x01ea:
            java.util.AbstractMap r13 = r2.f17967e
            if (r13 != 0) goto L_0x01fb
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r13)
            r2.f17967e = r0
            goto L_0x022b
        L_0x01fb:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0203:
            boolean r13 = r0.hasNext()
            if (r13 == 0) goto L_0x022b
            java.lang.Object r13 = r0.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.util.AbstractMap r14 = r2.f17967e
            java.lang.Object r15 = r13.getKey()
            boolean r14 = r14.containsKey(r15)
            if (r14 != 0) goto L_0x0203
            java.lang.Object r14 = r13.getKey()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r13 = r13.getValue()
            java.lang.String r13 = (java.lang.String) r13
            r2.b(r14, r13)
            goto L_0x0203
        L_0x022b:
            java.lang.String r0 = "breadcrumbs.json"
            java.lang.Class<java.util.List> r13 = java.util.List.class
            java.lang.Object r0 = r1.e(r6, r0, r13)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x0238
            goto L_0x0247
        L_0x0238:
            java.util.List r14 = r2.f17974m
            if (r14 != 0) goto L_0x0244
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r0)
            r2.f17974m = r14
            goto L_0x0247
        L_0x0244:
            r14.addAll(r0)
        L_0x0247:
            java.lang.String r0 = "extras.json"
            java.lang.Object r0 = r1.e(r6, r0, r10)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L_0x0252
            goto L_0x0294
        L_0x0252:
            java.util.AbstractMap r14 = r2.f17976o
            if (r14 != 0) goto L_0x0263
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r14)
            r2.f17976o = r0
            goto L_0x0294
        L_0x0263:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x026b:
            boolean r14 = r0.hasNext()
            if (r14 == 0) goto L_0x0294
            java.lang.Object r14 = r0.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.util.AbstractMap r15 = r2.f17976o
            java.lang.Object r5 = r14.getKey()
            boolean r5 = r15.containsKey(r5)
            if (r5 != 0) goto L_0x0292
            java.util.AbstractMap r5 = r2.f17976o
            java.lang.Object r15 = r14.getKey()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r14 = r14.getValue()
            r5.put(r15, r14)
        L_0x0292:
            r5 = 0
            goto L_0x026b
        L_0x0294:
            java.lang.String r0 = "contexts.json"
            java.lang.Class<io.sentry.protocol.c> r5 = io.sentry.protocol.C1240c.class
            java.lang.Object r0 = r1.e(r6, r0, r5)
            io.sentry.protocol.c r0 = (io.sentry.protocol.C1240c) r0
            if (r0 != 0) goto L_0x02a1
            goto L_0x02e6
        L_0x02a1:
            io.sentry.protocol.c r5 = new io.sentry.protocol.c
            r5.<init>(r0)
            java.util.concurrent.ConcurrentHashMap r0 = r5.f19132a
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x02b0:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x02e6
            java.lang.Object r5 = r0.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r14 = r5.getValue()
            java.lang.String r15 = "trace"
            java.lang.Object r3 = r5.getKey()
            boolean r3 = r15.equals(r3)
            if (r3 == 0) goto L_0x02d2
            boolean r3 = r14 instanceof io.sentry.x2
            if (r3 == 0) goto L_0x02d2
        L_0x02d0:
            r3 = 1
            goto L_0x02b0
        L_0x02d2:
            java.lang.Object r3 = r5.getKey()
            boolean r3 = r4.a(r3)
            if (r3 != 0) goto L_0x02d0
            java.lang.Object r3 = r5.getKey()
            java.lang.String r3 = (java.lang.String) r3
            r4.j(r14, r3)
            goto L_0x02d0
        L_0x02e6:
            java.lang.String r0 = "transaction.json"
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r0 = r1.e(r6, r0, r3)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r5 = r2.f18125v
            if (r5 != 0) goto L_0x02f6
            r2.f18125v = r0
        L_0x02f6:
            java.lang.String r0 = "fingerprint.json"
            java.lang.Object r0 = r1.e(r6, r0, r13)
            java.util.List r0 = (java.util.List) r0
            java.util.List r5 = r2.f18126w
            if (r5 != 0) goto L_0x030d
            if (r0 == 0) goto L_0x030a
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r0)
            goto L_0x030b
        L_0x030a:
            r5 = 0
        L_0x030b:
            r2.f18126w = r5
        L_0x030d:
            boolean r0 = d(r8)
            java.util.List r5 = r2.f18126w
            if (r5 != 0) goto L_0x0331
            if (r0 == 0) goto L_0x031a
            java.lang.String r0 = "background-anr"
            goto L_0x031c
        L_0x031a:
            java.lang.String r0 = "foreground-anr"
        L_0x031c:
            java.lang.String r5 = "{{ default }}"
            java.lang.String[] r0 = new java.lang.String[]{r5, r0}
            java.util.List r0 = java.util.Arrays.asList(r0)
            if (r0 == 0) goto L_0x032e
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r0)
            goto L_0x032f
        L_0x032e:
            r5 = 0
        L_0x032f:
            r2.f18126w = r5
        L_0x0331:
            java.lang.String r0 = "level.json"
            java.lang.Class<io.sentry.S1> r5 = io.sentry.S1.class
            java.lang.Object r0 = r1.e(r6, r0, r5)
            io.sentry.S1 r0 = (io.sentry.S1) r0
            io.sentry.S1 r5 = r2.f18124u
            if (r5 != 0) goto L_0x0341
            r2.f18124u = r0
        L_0x0341:
            java.lang.String r0 = "trace.json"
            java.lang.Class<io.sentry.x2> r5 = io.sentry.x2.class
            java.lang.Object r0 = r1.e(r6, r0, r5)
            io.sentry.x2 r0 = (io.sentry.x2) r0
            io.sentry.x2 r5 = r4.h()
            if (r5 != 0) goto L_0x035e
            if (r0 == 0) goto L_0x035e
            io.sentry.z2 r5 = r0.f19543b
            if (r5 == 0) goto L_0x035e
            io.sentry.protocol.t r5 = r0.f19542a
            if (r5 == 0) goto L_0x035e
            r4.t(r0)
        L_0x035e:
            java.lang.String r0 = "replay.json"
            java.lang.Object r5 = r1.e(r6, r0, r3)
            java.lang.String r5 = (java.lang.String) r5
            java.io.File r13 = new java.io.File
            java.lang.String r14 = r6.getCacheDirPath()
            java.lang.String r15 = "replay_"
            java.lang.String r1 = A1.c.j(r15, r5)
            r13.<init>(r14, r1)
            boolean r1 = r13.exists()
            java.lang.String r13 = ".options-cache"
            if (r1 != 0) goto L_0x0427
            java.lang.String r1 = "replay-error-sample-rate.json"
            java.lang.Object r1 = io.sentry.cache.a.c(r6, r13, r1, r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x038b
            r16 = r11
            goto L_0x0438
        L_0x038b:
            double r16 = java.lang.Double.parseDouble(r1)     // Catch:{ all -> 0x03b5 }
            io.sentry.util.g r1 = io.sentry.util.h.a()     // Catch:{ all -> 0x03b5 }
            double r18 = r1.c()     // Catch:{ all -> 0x03b5 }
            int r1 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r1 >= 0) goto L_0x03b9
            io.sentry.ILogger r0 = r6.getLogger()     // Catch:{ all -> 0x03b5 }
            io.sentry.S1 r1 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x03b5 }
            java.lang.String r5 = "Not capturing replay for ANR %s due to not being sampled."
            io.sentry.protocol.t r14 = r2.f17963a     // Catch:{ all -> 0x03b5 }
            r16 = r11
            r15 = 1
            java.lang.Object[] r11 = new java.lang.Object[r15]     // Catch:{ all -> 0x03b2 }
            r15 = 0
            r11[r15] = r14     // Catch:{ all -> 0x03b2 }
            r0.h(r1, r5, r11)     // Catch:{ all -> 0x03b2 }
            goto L_0x0438
        L_0x03b2:
            r0 = move-exception
            goto L_0x041b
        L_0x03b5:
            r0 = move-exception
            r16 = r11
            goto L_0x041b
        L_0x03b9:
            r16 = r11
            java.io.File r1 = new java.io.File
            java.lang.String r5 = r6.getCacheDirPath()
            r1.<init>(r5)
            java.io.File[] r1 = r1.listFiles()
            if (r1 == 0) goto L_0x0419
            int r5 = r1.length
            r17 = -9223372036854775808
            r11 = 0
            r14 = 0
        L_0x03cf:
            if (r14 >= r5) goto L_0x0417
            r19 = r1[r14]
            boolean r20 = r19.isDirectory()
            if (r20 == 0) goto L_0x0410
            r20 = r1
            java.lang.String r1 = r19.getName()
            boolean r1 = r1.startsWith(r15)
            if (r1 == 0) goto L_0x040e
            long r21 = r19.lastModified()
            int r1 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r1 <= 0) goto L_0x040e
            long r21 = r19.lastModified()
            java.util.Date r1 = r2.f18119p
            java.lang.Object r1 = r1.clone()
            java.util.Date r1 = (java.util.Date) r1
            long r23 = r1.getTime()
            int r1 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r1 > 0) goto L_0x040e
            long r17 = r19.lastModified()
            java.lang.String r1 = r19.getName()
            r11 = 7
            java.lang.String r11 = r1.substring(r11)
        L_0x040e:
            r1 = 1
            goto L_0x0413
        L_0x0410:
            r20 = r1
            goto L_0x040e
        L_0x0413:
            int r14 = r14 + r1
            r1 = r20
            goto L_0x03cf
        L_0x0417:
            r5 = r11
            goto L_0x0429
        L_0x0419:
            r5 = 0
            goto L_0x0429
        L_0x041b:
            io.sentry.ILogger r1 = r6.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r11 = "Error parsing replay sample rate."
            r1.q(r5, r11, r0)
            goto L_0x0438
        L_0x0427:
            r16 = r11
        L_0x0429:
            if (r5 != 0) goto L_0x042c
            goto L_0x0438
        L_0x042c:
            java.nio.charset.Charset r1 = io.sentry.cache.e.f18862c
            java.lang.String r1 = ".scope-cache"
            io.sentry.cache.a.d(r6, r5, r1, r0)
            java.lang.String r0 = "replay_id"
            r4.j(r5, r0)
        L_0x0438:
            java.lang.String r0 = r2.f17968f
            java.lang.String r1 = "release.json"
            if (r0 != 0) goto L_0x0446
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r1, r3)
            java.lang.String r0 = (java.lang.String) r0
            r2.f17968f = r0
        L_0x0446:
            java.lang.String r0 = r2.f17969g
            if (r0 != 0) goto L_0x045b
            java.lang.String r0 = "environment.json"
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r0, r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0455
            goto L_0x0459
        L_0x0455:
            java.lang.String r0 = r6.getEnvironment()
        L_0x0459:
            r2.f17969g = r0
        L_0x045b:
            java.lang.String r0 = r2.f17973l
            if (r0 != 0) goto L_0x0469
            java.lang.String r0 = "dist.json"
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r0, r3)
            java.lang.String r0 = (java.lang.String) r0
            r2.f17973l = r0
        L_0x0469:
            java.lang.String r0 = r2.f17973l
            java.lang.String r5 = "Failed to parse release from scope cache: %s"
            r11 = 43
            if (r0 != 0) goto L_0x0485
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r1, r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0485
            int r14 = r0.indexOf(r11)     // Catch:{ all -> 0x0488 }
            r15 = 1
            int r14 = r14 + r15
            java.lang.String r14 = r0.substring(r14)     // Catch:{ all -> 0x0489 }
            r2.f17973l = r14     // Catch:{ all -> 0x0489 }
        L_0x0485:
            r18 = r7
            goto L_0x0499
        L_0x0488:
            r15 = 1
        L_0x0489:
            io.sentry.ILogger r14 = r6.getLogger()
            io.sentry.S1 r11 = io.sentry.S1.WARNING
            r18 = r7
            java.lang.Object[] r7 = new java.lang.Object[r15]
            r15 = 0
            r7[r15] = r0
            r14.h(r11, r5, r7)
        L_0x0499:
            io.sentry.protocol.d r0 = r2.f17975n
            if (r0 != 0) goto L_0x04a2
            io.sentry.protocol.d r0 = new io.sentry.protocol.d
            r0.<init>()
        L_0x04a2:
            java.util.List r7 = r0.f19135b
            if (r7 != 0) goto L_0x04b2
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r7)
            r0.f19135b = r11
        L_0x04b2:
            java.util.List r7 = r0.f19135b
            if (r7 == 0) goto L_0x04d2
            java.lang.String r11 = "proguard-uuid.json"
            java.lang.Object r11 = io.sentry.cache.a.c(r6, r13, r11, r3)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L_0x04d0
            io.sentry.protocol.DebugImage r14 = new io.sentry.protocol.DebugImage
            r14.<init>()
            java.lang.String r15 = "proguard"
            r14.setType(r15)
            r14.setUuid(r11)
            r7.add(r14)
        L_0x04d0:
            r2.f17975n = r0
        L_0x04d2:
            io.sentry.protocol.r r0 = r2.f17965c
            if (r0 != 0) goto L_0x04e2
            java.lang.String r0 = "sdk-version.json"
            java.lang.Class<io.sentry.protocol.r> r7 = io.sentry.protocol.r.class
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r0, r7)
            io.sentry.protocol.r r0 = (io.sentry.protocol.r) r0
            r2.f17965c = r0
        L_0x04e2:
            io.sentry.protocol.a r0 = r4.d()
            if (r0 != 0) goto L_0x04ed
            io.sentry.protocol.a r0 = new io.sentry.protocol.a
            r0.<init>()
        L_0x04ed:
            r7 = r0
            F2.h r0 = io.sentry.android.core.C.f18262d
            java.lang.Object r0 = r0.c(r9)
            java.lang.String r0 = (java.lang.String) r0
            r7.f19120e = r0
            boolean r0 = d(r8)
            r8 = 1
            r0 = r0 ^ r8
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.f19125k = r0
            android.content.pm.PackageInfo r0 = io.sentry.android.core.C.c(r9, r12)
            if (r0 == 0) goto L_0x050e
            java.lang.String r0 = r0.packageName
            r7.f19116a = r0
        L_0x050e:
            java.lang.String r0 = r2.f17968f
            if (r0 == 0) goto L_0x0513
            goto L_0x0519
        L_0x0513:
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r1, r3)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0519:
            if (r0 == 0) goto L_0x054a
            r1 = 64
            int r1 = r0.indexOf(r1)     // Catch:{ all -> 0x053b }
            r3 = 1
            int r1 = r1 + r3
            r8 = 43
            int r11 = r0.indexOf(r8)     // Catch:{ all -> 0x053b }
            java.lang.String r1 = r0.substring(r1, r11)     // Catch:{ all -> 0x053b }
            int r8 = r0.indexOf(r8)     // Catch:{ all -> 0x053b }
            int r8 = r8 + r3
            java.lang.String r3 = r0.substring(r8)     // Catch:{ all -> 0x053b }
            r7.f19121f = r1     // Catch:{ all -> 0x053b }
            r7.f19122g = r3     // Catch:{ all -> 0x053b }
            goto L_0x054a
        L_0x053b:
            io.sentry.ILogger r1 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.WARNING
            r8 = 1
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r11 = 0
            r8[r11] = r0
            r1.h(r3, r5, r8)
        L_0x054a:
            io.sentry.android.core.G r0 = io.sentry.android.core.G.c(r9, r6)     // Catch:{ all -> 0x0567 }
            J1.C r0 = r0.f18282f     // Catch:{ all -> 0x0567 }
            if (r0 == 0) goto L_0x0573
            boolean r1 = r0.f2956a     // Catch:{ all -> 0x0567 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0567 }
            r7.f19126l = r1     // Catch:{ all -> 0x0567 }
            java.lang.Object r0 = r0.f2957b     // Catch:{ all -> 0x0567 }
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch:{ all -> 0x0567 }
            if (r0 == 0) goto L_0x0573
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch:{ all -> 0x0567 }
            r7.f19127m = r0     // Catch:{ all -> 0x0567 }
            goto L_0x0573
        L_0x0567:
            r0 = move-exception
            io.sentry.ILogger r1 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r5 = "Error getting split apks info."
            r1.q(r3, r5, r0)
        L_0x0573:
            r4.l(r7)
            r1 = r18
            java.lang.Object r0 = io.sentry.cache.a.c(r6, r13, r1, r10)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L_0x0581
            goto L_0x05c2
        L_0x0581:
            java.util.AbstractMap r1 = r2.f17967e
            if (r1 != 0) goto L_0x0592
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r1)
            r2.f17967e = r0
            goto L_0x05c2
        L_0x0592:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x059a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x05c2
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.util.AbstractMap r3 = r2.f17967e
            java.lang.Object r4 = r1.getKey()
            boolean r3 = r3.containsKey(r4)
            if (r3 != 0) goto L_0x059a
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r2.b(r3, r1)
            goto L_0x059a
        L_0x05c2:
            io.sentry.protocol.E r0 = r2.f17971i
            if (r0 != 0) goto L_0x05cd
            io.sentry.protocol.E r0 = new io.sentry.protocol.E
            r0.<init>()
            r2.f17971i = r0
        L_0x05cd:
            r1 = r0
            java.lang.String r0 = r1.f19095b
            if (r0 != 0) goto L_0x05e7
            java.lang.String r10 = io.sentry.android.core.L.a(r9)     // Catch:{ all -> 0x05d7 }
            goto L_0x05e5
        L_0x05d7:
            r0 = move-exception
            r3 = r0
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            r5 = r16
            r0.q(r4, r5, r3)
            r10 = 0
        L_0x05e5:
            r1.f19095b = r10
        L_0x05e7:
            java.lang.String r0 = r1.f19097d
            if (r0 != 0) goto L_0x05f5
            boolean r0 = r6.isSendDefaultPii()
            if (r0 == 0) goto L_0x05f5
            java.lang.String r0 = "{{auto}}"
            r1.f19097d = r0
        L_0x05f5:
            io.sentry.android.core.G r0 = io.sentry.android.core.G.c(r9, r6)     // Catch:{ all -> 0x063a }
            B2.a r0 = r0.f18281e     // Catch:{ all -> 0x063a }
            if (r0 == 0) goto L_0x0646
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x063a }
            r1.<init>()     // Catch:{ all -> 0x063a }
            boolean r3 = r0.f395b     // Catch:{ all -> 0x063a }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x063a }
            java.lang.String r4 = "isSideLoaded"
            r1.put(r4, r3)     // Catch:{ all -> 0x063a }
            java.lang.String r0 = r0.f396c     // Catch:{ all -> 0x063a }
            if (r0 == 0) goto L_0x0616
            java.lang.String r3 = "installerStore"
            r1.put(r3, r0)     // Catch:{ all -> 0x063a }
        L_0x0616:
            java.util.Set r0 = r1.entrySet()     // Catch:{ all -> 0x063a }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x063a }
        L_0x061e:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x063a }
            if (r1 == 0) goto L_0x0646
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x063a }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x063a }
            java.lang.Object r3 = r1.getKey()     // Catch:{ all -> 0x063a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x063a }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x063a }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x063a }
            r2.b(r3, r1)     // Catch:{ all -> 0x063a }
            goto L_0x061e
        L_0x063a:
            r0 = move-exception
            io.sentry.ILogger r1 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r4 = "Error getting side loaded info."
            r1.q(r3, r4, r0)
        L_0x0646:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C1180v.c(io.sentry.M1, io.sentry.F):io.sentry.M1");
    }

    public final Object e(m2 m2Var, String str, Class cls) {
        e eVar = this.f18622e;
        if (eVar == null) {
            return null;
        }
        return eVar.i(m2Var, str, cls);
    }
}
