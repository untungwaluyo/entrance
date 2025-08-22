package io.sentry;

import A3.u;
import I4.C0093g;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.internal.measurement.J1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.b;
import io.sentry.cache.c;
import io.sentry.internal.modules.e;
import io.sentry.protocol.E;
import io.sentry.transport.h;
import io.sentry.util.a;
import io.sentry.util.f;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: io.sentry.x1  reason: case insensitive filesystem */
public abstract class C1267x1 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile Y f19535a = M0.f18118a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile X f19536b = K0.f18102b;

    /* renamed from: c  reason: collision with root package name */
    public static final C1231n1 f19537c = new C1231n1(m2.empty());

    /* renamed from: d  reason: collision with root package name */
    public static volatile boolean f19538d = false;

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f19539e = Charset.forName(Utf8Charset.NAME);

    /* renamed from: f  reason: collision with root package name */
    public static final long f19540f = System.currentTimeMillis();

    /* renamed from: g  reason: collision with root package name */
    public static final a f19541g = new ReentrantLock();

    public static void a() {
        C1245q a3 = f19541g.a();
        try {
            X b9 = b();
            f19536b = K0.f18102b;
            f19535a.close();
            b9.f(false);
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static X b() {
        if (f19538d) {
            return f19536b;
        }
        X x = f19535a.get();
        if (x != null && !x.J()) {
            return x;
        }
        X O9 = f19536b.O("getCurrentScopes");
        f19535a.a(O9);
        return O9;
    }

    /* JADX WARNING: type inference failed for: r3v29, types: [java.lang.Object, io.sentry.ILogger] */
    /* JADX WARNING: type inference failed for: r10v33, types: [java.lang.Object, io.sentry.ILogger] */
    public static void c(G0 g0, C0093g gVar) {
        boolean z9;
        m2 newInstance = SentryAndroidOptions.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        try {
            gVar.e(newInstance);
        } catch (Throwable th) {
            newInstance.getLogger().q(S1.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        C1245q a3 = f19541g.a();
        try {
            if (!newInstance.getClass().getName().equals("io.sentry.android.core.SentryAndroidOptions")) {
                if (f.f19463a) {
                    throw new IllegalArgumentException("You are running Android. Please, use SentryAndroid.init. ".concat(newInstance.getClass().getName()));
                }
            }
            if (f(newInstance)) {
                Boolean isGlobalHubMode = newInstance.isGlobalHubMode();
                if (isGlobalHubMode != null) {
                    z9 = isGlobalHubMode.booleanValue();
                } else {
                    z9 = true;
                }
                newInstance.getLogger().h(S1.INFO, "GlobalHubMode: '%s'", String.valueOf(z9));
                f19538d = z9;
                if (newInstance.getFatalLogger() instanceof J0) {
                    newInstance.setFatalLogger(new Object());
                }
                if (J1.s(f19537c.f19043k, newInstance, b().isEnabled())) {
                    if (b().isEnabled()) {
                        newInstance.getLogger().h(S1.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
                    }
                    try {
                        newInstance.getExecutorService().submit(new C1264w1(newInstance, 0));
                    } catch (RejectedExecutionException e9) {
                        newInstance.getLogger().q(S1.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e9);
                    }
                    b().f(true);
                    C1231n1 n1Var = f19537c;
                    n1Var.f19043k = newInstance;
                    B2 b22 = n1Var.f19040g;
                    n1Var.f19040g = C1231n1.H(newInstance.getMaxBreadcrumbs());
                    for (C1198e c9 : b22.f17978a) {
                        n1Var.c(c9, (F) null);
                    }
                    f19536b = new C1252s1(new C1231n1(newInstance), new C1231n1(newInstance), n1Var);
                    if (newInstance.isDebug() && (newInstance.getLogger() instanceof J0)) {
                        newInstance.setLogger(new Object());
                    }
                    e(newInstance);
                    f19535a.a(f19536b);
                    d(newInstance);
                    n1Var.f19052t = new C1(newInstance);
                    if (newInstance.getExecutorService().isClosed()) {
                        newInstance.setExecutorService(new C1219j1(4));
                    }
                    for (C1227m0 next : newInstance.getIntegrations()) {
                        try {
                            next.o(newInstance);
                        } catch (Throwable th2) {
                            ILogger logger = newInstance.getLogger();
                            S1 s12 = S1.WARNING;
                            logger.q(s12, "Failed to register the integration " + next.getClass().getName(), th2);
                        }
                    }
                    try {
                        newInstance.getExecutorService().submit(new C1264w1(newInstance, 2));
                    } catch (Throwable th3) {
                        newInstance.getLogger().q(S1.DEBUG, "Failed to notify options observers.", th3);
                    }
                    try {
                        newInstance.getExecutorService().submit(new Y0(newInstance));
                    } catch (Throwable th4) {
                        newInstance.getLogger().q(S1.DEBUG, "Failed to finalize previous session.", th4);
                    }
                    try {
                        newInstance.getExecutorService().submit(new C1264w1(newInstance, 1));
                    } catch (Throwable th5) {
                        newInstance.getLogger().q(S1.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th5);
                    }
                    ILogger logger2 = newInstance.getLogger();
                    S1 s13 = S1.DEBUG;
                    logger2.h(s13, "Using openTelemetryMode %s", newInstance.getOpenTelemetryMode());
                    newInstance.getLogger().h(s13, "Using span factory %s", newInstance.getSpanFactory().getClass().getName());
                    newInstance.getLogger().h(s13, "Using scopes storage %s", f19535a.getClass().getName());
                } else {
                    newInstance.getLogger().h(S1.WARNING, "This init call has been ignored due to priority being too low.", new Object[0]);
                }
            }
            a3.close();
            return;
        } catch (Throwable th6) {
            th.addSuppressed(th6);
        }
        throw th;
    }

    public static void d(m2 m2Var) {
        c cVar;
        ILogger logger = m2Var.getLogger();
        S1 s12 = S1.INFO;
        logger.h(s12, "Initializing SDK with DSN: '%s'", m2Var.getDsn());
        String outboxPath = m2Var.getOutboxPath();
        if (outboxPath != null) {
            new File(outboxPath).mkdirs();
        } else {
            logger.h(s12, "No outbox dir path is defined in options.", new Object[0]);
        }
        String cacheDirPath = m2Var.getCacheDirPath();
        if (cacheDirPath != null) {
            new File(cacheDirPath).mkdirs();
            if (m2Var.getEnvelopeDiskCache() instanceof h) {
                Charset charset = b.f18853h;
                String cacheDirPath2 = m2Var.getCacheDirPath();
                int maxCacheItems = m2Var.getMaxCacheItems();
                if (cacheDirPath2 == null) {
                    m2Var.getLogger().h(S1.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
                    cVar = h.f19434a;
                } else {
                    cVar = new b(m2Var, cacheDirPath2, maxCacheItems);
                }
                m2Var.setEnvelopeDiskCache(cVar);
            }
        }
        String profilingTracesDirPath = m2Var.getProfilingTracesDirPath();
        if ((m2Var.isProfilingEnabled() || m2Var.isContinuousProfilingEnabled()) && profilingTracesDirPath != null) {
            File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                m2Var.getExecutorService().submit(new u((Object) file, 24));
            } catch (RejectedExecutionException e9) {
                m2Var.getLogger().q(S1.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e9);
            }
        }
        io.sentry.internal.modules.a modulesLoader = m2Var.getModulesLoader();
        if (!m2Var.isSendModules()) {
            m2Var.setModulesLoader(e.f19010a);
        } else if (modulesLoader instanceof e) {
            m2Var.setModulesLoader(new io.sentry.internal.modules.f(Arrays.asList(new io.sentry.internal.modules.a[]{new io.sentry.internal.modules.c(m2Var.getLogger()), new io.sentry.internal.modules.f(m2Var.getLogger())}), m2Var.getLogger()));
        }
        if (m2Var.getDebugMetaLoader() instanceof io.sentry.internal.debugmeta.b) {
            m2Var.setDebugMetaLoader(new io.sentry.internal.debugmeta.c(m2Var.getLogger()));
        }
        List<Properties> b9 = m2Var.getDebugMetaLoader().b();
        if (b9 != null) {
            if (m2Var.getBundleIds().isEmpty()) {
                for (Properties property : b9) {
                    String property2 = property.getProperty("io.sentry.bundle-ids");
                    m2Var.getLogger().h(S1.DEBUG, "Bundle IDs found: %s", property2);
                    if (property2 != null) {
                        for (String addBundleId : property2.split(",", -1)) {
                            m2Var.addBundleId(addBundleId);
                        }
                    }
                }
            }
            if (m2Var.getProguardUuid() == null) {
                Iterator it = b9.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String property3 = ((Properties) it.next()).getProperty("io.sentry.ProguardUuids");
                        if (property3 != null) {
                            m2Var.getLogger().h(S1.DEBUG, "Proguard UUID found: %s", property3);
                            m2Var.setProguardUuid(property3);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        if (m2Var.getThreadChecker() instanceof io.sentry.util.thread.b) {
            m2Var.setThreadChecker(io.sentry.util.thread.c.f19474b);
        }
        if (m2Var.getPerformanceCollectors().isEmpty()) {
            m2Var.addPerformanceCollector(new C1230n0());
        }
        if (m2Var.isEnableBackpressureHandling() && !f.f19463a) {
            if (m2Var.getBackpressureMonitor() instanceof io.sentry.backpressure.c) {
                m2Var.setBackpressureMonitor(new io.sentry.backpressure.a(m2Var));
            }
            m2Var.getBackpressureMonitor().start();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: io.sentry.Y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: io.sentry.Y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: io.sentry.Y} */
    /* JADX WARNING: type inference failed for: r0v16, types: [io.sentry.Y, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(io.sentry.m2 r7) {
        /*
            boolean r0 = io.sentry.util.f.f19463a
            io.sentry.J0 r1 = io.sentry.J0.f18096a
            r2 = 0
            if (r0 == 0) goto L_0x0008
            goto L_0x0064
        L_0x0008:
            io.sentry.Z1 r3 = r7.getOpenTelemetryMode()
            io.sentry.Z1 r4 = io.sentry.Z1.AUTO
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0064
            java.lang.String r3 = "io.sentry.opentelemetry.agent.AgentMarker"
            boolean r3 = b3.C0403z.g(r3, r1)
            if (r3 == 0) goto L_0x002f
            io.sentry.ILogger r3 = r7.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.DEBUG
            java.lang.String r5 = "openTelemetryMode has been inferred from AUTO to AGENT"
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r3.h(r4, r5, r6)
            io.sentry.Z1 r3 = io.sentry.Z1.AGENT
            r7.setOpenTelemetryMode(r3)
            goto L_0x0064
        L_0x002f:
            java.lang.String r3 = "io.sentry.opentelemetry.agent.AgentlessMarker"
            boolean r3 = b3.C0403z.g(r3, r1)
            if (r3 == 0) goto L_0x004a
            io.sentry.ILogger r3 = r7.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.DEBUG
            java.lang.String r5 = "openTelemetryMode has been inferred from AUTO to AGENTLESS"
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r3.h(r4, r5, r6)
            io.sentry.Z1 r3 = io.sentry.Z1.AGENTLESS
            r7.setOpenTelemetryMode(r3)
            goto L_0x0064
        L_0x004a:
            java.lang.String r3 = "io.sentry.opentelemetry.agent.AgentlessSpringMarker"
            boolean r3 = b3.C0403z.g(r3, r1)
            if (r3 == 0) goto L_0x0064
            io.sentry.ILogger r3 = r7.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.DEBUG
            java.lang.String r5 = "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING"
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r3.h(r4, r5, r6)
            io.sentry.Z1 r3 = io.sentry.Z1.AGENTLESS_SPRING
            r7.setOpenTelemetryMode(r3)
        L_0x0064:
            io.sentry.Z1 r3 = io.sentry.Z1.OFF
            io.sentry.Z1 r4 = r7.getOpenTelemetryMode()
            if (r3 != r4) goto L_0x0075
            io.sentry.R0 r4 = new io.sentry.R0
            r5 = 1
            r4.<init>(r5)
            r7.setSpanFactory(r4)
        L_0x0075:
            io.sentry.Y r4 = f19535a
            r4.close()
            io.sentry.Z1 r4 = r7.getOpenTelemetryMode()
            if (r3 != r4) goto L_0x0088
            io.sentry.r r0 = new io.sentry.r
            r0.<init>()
            f19535a = r0
            goto L_0x00b4
        L_0x0088:
            if (r0 != 0) goto L_0x00ad
            java.lang.String r0 = "io.sentry.opentelemetry.OtelContextScopesStorage"
            boolean r3 = b3.C0403z.g(r0, r1)
            if (r3 == 0) goto L_0x00ad
            java.lang.Class r0 = b3.C0403z.h(r0, r1)
            if (r0 == 0) goto L_0x00ad
            java.lang.Class[] r1 = new java.lang.Class[r2]     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x00ad }
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r1)     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x00ad }
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x00ad }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x00ad }
            if (r0 == 0) goto L_0x00ad
            boolean r1 = r0 instanceof io.sentry.Y     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x00ad }
            if (r1 == 0) goto L_0x00ad
            io.sentry.Y r0 = (io.sentry.Y) r0     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x00ad }
            goto L_0x00b2
        L_0x00ad:
            io.sentry.r r0 = new io.sentry.r
            r0.<init>()
        L_0x00b2:
            f19535a = r0
        L_0x00b4:
            boolean r0 = io.sentry.util.f.f19463a
            if (r0 != 0) goto L_0x0135
            io.sentry.Z1 r0 = r7.getOpenTelemetryMode()
            io.sentry.Z1 r1 = io.sentry.Z1.OFF
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00c9
            java.util.List r0 = java.util.Collections.emptyList()
            goto L_0x0121
        L_0x00c9:
            java.util.concurrent.ConcurrentHashMap r1 = io.sentry.util.i.f19468a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            io.sentry.Z1 r2 = io.sentry.Z1.AGENT
            if (r2 == r0) goto L_0x00d8
            io.sentry.Z1 r3 = io.sentry.Z1.AGENTLESS_SPRING
            if (r3 != r0) goto L_0x0114
        L_0x00d8:
            java.lang.String r3 = "auto.http.spring_jakarta.webmvc"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring.webmvc"
            r1.add(r3)
            java.lang.String r3 = "auto.spring_jakarta.webflux"
            r1.add(r3)
            java.lang.String r3 = "auto.spring.webflux"
            r1.add(r3)
            java.lang.String r3 = "auto.db.jdbc"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring_jakarta.webclient"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring.webclient"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring_jakarta.restclient"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring.restclient"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring_jakarta.resttemplate"
            r1.add(r3)
            java.lang.String r3 = "auto.http.spring.resttemplate"
            r1.add(r3)
            java.lang.String r3 = "auto.http.openfeign"
            r1.add(r3)
        L_0x0114:
            if (r2 != r0) goto L_0x0120
            java.lang.String r0 = "auto.graphql.graphql"
            r1.add(r0)
            java.lang.String r0 = "auto.graphql.graphql22"
            r1.add(r0)
        L_0x0120:
            r0 = r1
        L_0x0121:
            java.util.Iterator r0 = r0.iterator()
        L_0x0125:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0135
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r7.addIgnoredSpanOrigin(r1)
            goto L_0x0125
        L_0x0135:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1267x1.e(io.sentry.m2):void");
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, io.sentry.G0] */
    /* JADX WARNING: type inference failed for: r9v5, types: [io.sentry.g2, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v2, types: [io.sentry.j2, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0250 A[LOOP:4: B:99:0x024a->B:101:0x0250, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0274 A[LOOP:5: B:103:0x026e->B:105:0x0274, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0288 A[SYNTHETIC, Splitter:B:108:0x0288] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x02a3  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x02d7  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x02e2  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x02eb  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x035a A[SYNTHETIC, Splitter:B:137:0x035a] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0369 A[SYNTHETIC, Splitter:B:143:0x0369] */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x037d A[SYNTHETIC, Splitter:B:149:0x037d] */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x038c A[SYNTHETIC, Splitter:B:155:0x038c] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x011d A[SYNTHETIC, Splitter:B:50:0x011d] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012d A[SYNTHETIC, Splitter:B:56:0x012d] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x017d A[LOOP:0: B:64:0x0177->B:66:0x017d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01d3 A[LOOP:1: B:73:0x01cd->B:75:0x01d3, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01ef A[LOOP:2: B:77:0x01e9->B:79:0x01ef, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0219  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(io.sentry.m2 r12) {
        /*
            r0 = 2
            r1 = 8
            r2 = 1
            r3 = 0
            boolean r4 = r12.isEnableExternalConfiguration()
            if (r4 == 0) goto L_0x03c0
            java.lang.String r4 = "sentry.properties"
            io.sentry.G0 r5 = new io.sentry.G0
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            io.sentry.config.d r7 = new io.sentry.config.d
            java.lang.String r8 = "sentry."
            java.util.Properties r9 = java.lang.System.getProperties()
            r7.<init>(r8, r9)
            r6.add(r7)
            io.sentry.config.b r7 = new io.sentry.config.b
            r7.<init>()
            r6.add(r7)
            java.lang.String r7 = "sentry.properties.file"
            java.lang.String r7 = java.lang.System.getProperty(r7)
            if (r7 == 0) goto L_0x0048
            io.sentry.j1 r8 = new io.sentry.j1
            r8.<init>(r1, r7, r5, r3)
            java.util.Properties r7 = r8.H()
            if (r7 == 0) goto L_0x0048
            io.sentry.config.d r8 = new io.sentry.config.d
            r8.<init>(r7)
            r6.add(r8)
        L_0x0048:
            java.lang.String r7 = "SENTRY_PROPERTIES_FILE"
            java.lang.String r7 = java.lang.System.getenv(r7)
            if (r7 == 0) goto L_0x0063
            io.sentry.j1 r8 = new io.sentry.j1
            r8.<init>(r1, r7, r5, r3)
            java.util.Properties r7 = r8.H()
            if (r7 == 0) goto L_0x0063
            io.sentry.config.d r8 = new io.sentry.config.d
            r8.<init>(r7)
            r6.add(r8)
        L_0x0063:
            java.lang.Class<K5.e> r7 = K5.e.class
            java.lang.ClassLoader r7 = r7.getClassLoader()
            java.lang.ClassLoader r7 = android.support.v4.media.session.i.h(r7)
            r8 = 0
            java.io.InputStream r7 = r7.getResourceAsStream(r4)     // Catch:{ IOException -> 0x0088 }
            if (r7 == 0) goto L_0x009f
            java.io.BufferedInputStream r9 = new java.io.BufferedInputStream     // Catch:{ all -> 0x008a }
            r9.<init>(r7)     // Catch:{ all -> 0x008a }
            java.util.Properties r10 = new java.util.Properties     // Catch:{ all -> 0x008c }
            r10.<init>()     // Catch:{ all -> 0x008c }
            r10.load(r9)     // Catch:{ all -> 0x008c }
            r9.close()     // Catch:{ all -> 0x008a }
            r7.close()     // Catch:{ IOException -> 0x0088 }
            goto L_0x00b2
        L_0x0088:
            r7 = move-exception
            goto L_0x00a6
        L_0x008a:
            r9 = move-exception
            goto L_0x0096
        L_0x008c:
            r10 = move-exception
            r9.close()     // Catch:{ all -> 0x0091 }
            goto L_0x0095
        L_0x0091:
            r9 = move-exception
            r10.addSuppressed(r9)     // Catch:{ all -> 0x008a }
        L_0x0095:
            throw r10     // Catch:{ all -> 0x008a }
        L_0x0096:
            r7.close()     // Catch:{ all -> 0x009a }
            goto L_0x009e
        L_0x009a:
            r7 = move-exception
            r9.addSuppressed(r7)     // Catch:{ IOException -> 0x0088 }
        L_0x009e:
            throw r9     // Catch:{ IOException -> 0x0088 }
        L_0x009f:
            if (r7 == 0) goto L_0x00a4
            r7.close()     // Catch:{ IOException -> 0x0088 }
        L_0x00a4:
            r10 = r8
            goto L_0x00b2
        L_0x00a6:
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.String r10 = "Failed to load Sentry configuration from classpath resource: %s"
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r3] = r4
            r5.m(r9, r7, r10, r11)
            goto L_0x00a4
        L_0x00b2:
            if (r10 == 0) goto L_0x00bc
            io.sentry.config.d r7 = new io.sentry.config.d
            r7.<init>(r10)
            r6.add(r7)
        L_0x00bc:
            io.sentry.j1 r7 = new io.sentry.j1
            r7.<init>(r1, r4, r5, r3)
            java.util.Properties r1 = r7.H()
            if (r1 == 0) goto L_0x00cf
            io.sentry.config.d r4 = new io.sentry.config.d
            r4.<init>(r1)
            r6.add(r4)
        L_0x00cf:
            io.sentry.config.a r1 = new io.sentry.config.a
            r1.<init>(r6)
            io.sentry.ILogger r4 = r12.getLogger()
            io.sentry.C r5 = new io.sentry.C
            r5.<init>()
            java.lang.String r6 = "dsn"
            java.lang.String r6 = r1.a(r6)
            r5.f17992a = r6
            java.lang.String r6 = "environment"
            java.lang.String r6 = r1.a(r6)
            r5.f17993b = r6
            java.lang.String r6 = "release"
            java.lang.String r6 = r1.a(r6)
            r5.f17994c = r6
            java.lang.String r6 = "dist"
            java.lang.String r6 = r1.a(r6)
            r5.f17995d = r6
            java.lang.String r6 = "servername"
            java.lang.String r6 = r1.a(r6)
            r5.f17996e = r6
            java.lang.String r6 = "uncaught.handler.enabled"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17997f = r6
            java.lang.String r6 = "uncaught.handler.print-stacktrace"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f18012v = r6
            java.lang.String r6 = "traces-sample-rate"
            java.lang.String r6 = r1.a(r6)
            if (r6 == 0) goto L_0x0122
            java.lang.Double r6 = java.lang.Double.valueOf(r6)     // Catch:{ NumberFormatException -> 0x0122 }
            goto L_0x0123
        L_0x0122:
            r6 = r8
        L_0x0123:
            r5.f18000i = r6
            java.lang.String r6 = "profiles-sample-rate"
            java.lang.String r6 = r1.a(r6)
            if (r6 == 0) goto L_0x0132
            java.lang.Double r6 = java.lang.Double.valueOf(r6)     // Catch:{ NumberFormatException -> 0x0132 }
            goto L_0x0133
        L_0x0132:
            r6 = r8
        L_0x0133:
            r5.j = r6
            java.lang.String r6 = "debug"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17998g = r6
            java.lang.String r6 = "enable-deduplication"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17999h = r6
            java.lang.String r6 = "send-client-reports"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f18013w = r6
            java.lang.String r6 = "force-init"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17989J = r6
            java.lang.String r6 = "max-request-body-size"
            java.lang.String r6 = r1.a(r6)
            if (r6 == 0) goto L_0x0169
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toUpperCase(r7)
            io.sentry.k2 r6 = io.sentry.k2.valueOf(r6)
            r5.f18001k = r6
        L_0x0169:
            java.util.Map r6 = r1.b()
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0177:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0195
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            java.util.concurrent.ConcurrentHashMap r10 = r5.f18002l
            r10.put(r9, r7)
            goto L_0x0177
        L_0x0195:
            java.lang.String r6 = "proxy.host"
            java.lang.String r6 = r1.a(r6)
            java.lang.String r7 = "proxy.user"
            java.lang.String r7 = r1.a(r7)
            java.lang.String r9 = "proxy.pass"
            java.lang.String r9 = r1.a(r9)
            java.lang.String r10 = "proxy.port"
            java.lang.String r10 = r1.a(r10)
            if (r10 == 0) goto L_0x01b0
            goto L_0x01b2
        L_0x01b0:
            java.lang.String r10 = "80"
        L_0x01b2:
            if (r6 == 0) goto L_0x01c3
            io.sentry.j2 r11 = new io.sentry.j2
            r11.<init>()
            r11.f19017a = r6
            r11.f19018b = r10
            r11.f19019c = r7
            r11.f19020d = r9
            r5.f18003m = r11
        L_0x01c3:
            java.lang.String r6 = "in-app-includes"
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x01cd:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x01df
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.concurrent.CopyOnWriteArrayList r9 = r5.f18005o
            r9.add(r7)
            goto L_0x01cd
        L_0x01df:
            java.lang.String r6 = "in-app-excludes"
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x01e9:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x01fb
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.concurrent.CopyOnWriteArrayList r9 = r5.f18004n
            r9.add(r7)
            goto L_0x01e9
        L_0x01fb:
            java.lang.String r6 = "trace-propagation-targets"
            java.lang.String r7 = r1.a(r6)
            if (r7 == 0) goto L_0x0208
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r6)
            goto L_0x0209
        L_0x0208:
            r6 = r8
        L_0x0209:
            if (r6 != 0) goto L_0x0217
            java.lang.String r7 = "tracing-origins"
            java.lang.String r9 = r1.a(r7)
            if (r9 == 0) goto L_0x0217
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r7)
        L_0x0217:
            if (r6 == 0) goto L_0x0240
            java.util.Iterator r6 = r6.iterator()
        L_0x021d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0240
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.concurrent.CopyOnWriteArrayList r9 = r5.f18006p
            if (r9 != 0) goto L_0x0234
            java.util.concurrent.CopyOnWriteArrayList r9 = new java.util.concurrent.CopyOnWriteArrayList
            r9.<init>()
            r5.f18006p = r9
        L_0x0234:
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L_0x021d
            java.util.concurrent.CopyOnWriteArrayList r9 = r5.f18006p
            r9.add(r7)
            goto L_0x021d
        L_0x0240:
            java.lang.String r6 = "context-tags"
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x024a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x025c
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.concurrent.CopyOnWriteArrayList r9 = r5.f18007q
            r9.add(r7)
            goto L_0x024a
        L_0x025c:
            java.lang.String r6 = "proguard-uuid"
            java.lang.String r6 = r1.a(r6)
            r5.f18008r = r6
            java.lang.String r6 = "bundle-ids"
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x026e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0280
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.util.concurrent.CopyOnWriteArraySet r9 = r5.x
            r9.add(r7)
            goto L_0x026e
        L_0x0280:
            java.lang.String r6 = "idle-timeout"
            java.lang.String r6 = r1.a(r6)
            if (r6 == 0) goto L_0x028d
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ NumberFormatException -> 0x028d }
            goto L_0x028e
        L_0x028d:
            r6 = r8
        L_0x028e:
            r5.f18009s = r6
            java.lang.String r6 = "ignored-errors"
            java.lang.String r6 = r1.a(r6)
            java.lang.String r7 = ","
            if (r6 == 0) goto L_0x02a3
            java.lang.String[] r6 = r6.split(r7)
            java.util.List r6 = java.util.Arrays.asList(r6)
            goto L_0x02a4
        L_0x02a3:
            r6 = r8
        L_0x02a4:
            r5.f18011u = r6
            java.lang.String r6 = "enabled"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f18014y = r6
            java.lang.String r6 = "enable-pretty-serialization-output"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f18015z = r6
            java.lang.String r6 = "send-modules"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17985F = r6
            java.lang.String r6 = "send-default-pii"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17986G = r6
            java.lang.String r6 = "ignored-checkins"
            java.lang.String r6 = r1.a(r6)
            if (r6 == 0) goto L_0x02d7
            java.lang.String[] r6 = r6.split(r7)
            java.util.List r6 = java.util.Arrays.asList(r6)
            goto L_0x02d8
        L_0x02d7:
            r6 = r8
        L_0x02d8:
            r5.f17983D = r6
            java.lang.String r6 = "ignored-transactions"
            java.lang.String r6 = r1.a(r6)
            if (r6 == 0) goto L_0x02eb
            java.lang.String[] r6 = r6.split(r7)
            java.util.List r6 = java.util.Arrays.asList(r6)
            goto L_0x02ec
        L_0x02eb:
            r6 = r8
        L_0x02ec:
            r5.f17984E = r6
            java.lang.String r6 = "enable-backpressure-handling"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17987H = r6
            java.lang.String r6 = "global-hub-mode"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17988I = r6
            java.lang.String r6 = "capture-open-telemetry-events"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17990K = r6
            java.lang.String r6 = "logs.enabled"
            java.lang.Boolean r6 = r1.c(r6)
            r5.f17981B = r6
            java.lang.String r6 = "ignored-exceptions-for-type"
            java.util.List r6 = android.support.v4.media.session.h.b(r1, r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x0318:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0352
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class r9 = java.lang.Class.forName(r7)     // Catch:{ ClassNotFoundException -> 0x0344 }
            java.lang.Class<java.lang.Throwable> r10 = java.lang.Throwable.class
            boolean r10 = r10.isAssignableFrom(r9)     // Catch:{ ClassNotFoundException -> 0x0344 }
            if (r10 == 0) goto L_0x0336
            java.util.concurrent.CopyOnWriteArraySet r10 = r5.f18010t     // Catch:{ ClassNotFoundException -> 0x0344 }
            r10.add(r9)     // Catch:{ ClassNotFoundException -> 0x0344 }
            goto L_0x0318
        L_0x0336:
            io.sentry.S1 r9 = io.sentry.S1.WARNING     // Catch:{ ClassNotFoundException -> 0x0344 }
            java.lang.String r10 = "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable"
            java.lang.Object[] r11 = new java.lang.Object[r0]     // Catch:{ ClassNotFoundException -> 0x0344 }
            r11[r3] = r7     // Catch:{ ClassNotFoundException -> 0x0344 }
            r11[r2] = r7     // Catch:{ ClassNotFoundException -> 0x0344 }
            r4.h(r9, r10, r11)     // Catch:{ ClassNotFoundException -> 0x0344 }
            goto L_0x0318
        L_0x0344:
            io.sentry.S1 r9 = io.sentry.S1.WARNING
            java.lang.String r10 = "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found"
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r3] = r7
            r11[r2] = r7
            r4.h(r9, r10, r11)
            goto L_0x0318
        L_0x0352:
            java.lang.String r0 = "cron.default-checkin-margin"
            java.lang.String r0 = r1.a(r0)
            if (r0 == 0) goto L_0x0360
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ NumberFormatException -> 0x035f }
            goto L_0x0361
        L_0x035f:
        L_0x0360:
            r0 = r8
        L_0x0361:
            java.lang.String r4 = "cron.default-max-runtime"
            java.lang.String r4 = r1.a(r4)
            if (r4 == 0) goto L_0x036e
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ NumberFormatException -> 0x036e }
            goto L_0x036f
        L_0x036e:
            r4 = r8
        L_0x036f:
            java.lang.String r6 = "cron.default-timezone"
            java.lang.String r6 = r1.a(r6)
            java.lang.String r7 = "cron.default-failure-issue-threshold"
            java.lang.String r7 = r1.a(r7)
            if (r7 == 0) goto L_0x0383
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ NumberFormatException -> 0x0382 }
            goto L_0x0384
        L_0x0382:
        L_0x0383:
            r7 = r8
        L_0x0384:
            java.lang.String r9 = "cron.default-recovery-threshold"
            java.lang.String r9 = r1.a(r9)
            if (r9 == 0) goto L_0x0392
            java.lang.Long r8 = java.lang.Long.valueOf(r9)     // Catch:{ NumberFormatException -> 0x0391 }
            goto L_0x0392
        L_0x0391:
        L_0x0392:
            if (r0 != 0) goto L_0x039c
            if (r4 != 0) goto L_0x039c
            if (r6 != 0) goto L_0x039c
            if (r7 != 0) goto L_0x039c
            if (r8 == 0) goto L_0x03ad
        L_0x039c:
            io.sentry.g2 r9 = new io.sentry.g2
            r9.<init>()
            r9.f18958a = r0
            r9.f18959b = r4
            r9.f18960c = r6
            r9.f18961d = r7
            r9.f18962e = r8
            r5.f17991L = r9
        L_0x03ad:
            java.lang.String r0 = "enable-spotlight"
            java.lang.Boolean r0 = r1.c(r0)
            r5.f17980A = r0
            java.lang.String r0 = "spotlight-connection-url"
            java.lang.String r0 = r1.a(r0)
            r5.f17982C = r0
            r12.merge(r5)
        L_0x03c0:
            java.lang.String r0 = r12.getDsn()
            boolean r1 = r12.isEnabled()
            if (r1 == 0) goto L_0x03e1
            if (r0 == 0) goto L_0x03d3
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x03d3
            goto L_0x03e1
        L_0x03d3:
            if (r0 == 0) goto L_0x03d9
            r12.retrieveParsedDsn()
            return r2
        L_0x03d9:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK."
            r12.<init>(r0)
            throw r12
        L_0x03e1:
            a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1267x1.f(io.sentry.m2):boolean");
    }

    public static void g(E e9) {
        b().a(e9);
    }
}
