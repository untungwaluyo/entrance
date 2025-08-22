package io.sentry;

import V2.n;
import b3.B;
import io.sentry.backpressure.b;
import io.sentry.cache.c;
import io.sentry.cache.e;
import io.sentry.clientreport.f;
import io.sentry.internal.debugmeta.a;
import io.sentry.protocol.r;
import io.sentry.transport.g;
import io.sentry.transport.h;
import io.sentry.util.d;
import io.sentry.util.j;
import java.io.File;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLSocketFactory;
import l1.C1393f;

public class m2 {
    static final S1 DEFAULT_DIAGNOSTIC_LEVEL = S1.DEBUG;
    private static final String DEFAULT_ENVIRONMENT = "production";
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    private boolean attachServerName;
    private boolean attachStacktrace;
    private boolean attachThreads;
    private b backpressureMonitor;
    private C1189b2 beforeBreadcrumb;
    private C1193c2 beforeEnvelopeCallback;
    private C1197d2 beforeSend;
    private C1197d2 beforeSendFeedback;
    private C1201e2 beforeSendReplay;
    private C1205f2 beforeSendTransaction;
    private final Set<String> bundleIds = new CopyOnWriteArraySet();
    private String cacheDirPath;
    private boolean captureOpenTelemetryEvents;
    f clientReportRecorder;
    private C1220k compositePerformanceCollector;
    private M connectionStatusProvider;
    private int connectionTimeoutMillis;
    private final List<String> contextTags;
    private N continuousProfiler;
    private C1209g2 cron;
    private final d dateProvider;
    private boolean debug;
    private a debugMetaLoader;
    private C1249r1 defaultScopeType;
    private final List<String> defaultTracePropagationTargets;
    private S1 diagnosticLevel;
    private String dist;
    private String distinctId;
    private String dsn;
    private String dsnHash;
    private boolean enableAppStartProfiling;
    private boolean enableAutoSessionTracking;
    private boolean enableBackpressureHandling;
    private boolean enableDeduplication;
    private boolean enableExternalConfiguration;
    private boolean enablePrettySerializationOutput;
    private boolean enableScopePersistence;
    private boolean enableScreenTracking;
    private boolean enableShutdownHook;
    private boolean enableSpotlight;
    private boolean enableTimeToFullDisplayTracing;
    private boolean enableUncaughtExceptionHandler;
    private boolean enableUserInteractionBreadcrumbs;
    private boolean enableUserInteractionTracing;
    private boolean enabled;
    private c envelopeDiskCache;
    private final d envelopeReader;
    private String environment;
    private final List<A> eventProcessors = new CopyOnWriteArrayList();
    private C1157a0 executorService;
    private final B experimental;
    private ILogger fatalLogger;
    private N1 feedbackOptions;
    private long flushTimeoutMillis = 15000;
    private boolean forceInit;
    private E fullyDisplayedReporter;
    private final List<io.sentry.android.core.internal.gestures.a> gestureTargetLocators;
    private Boolean globalHubMode;
    private Long idleTimeout;
    private List<D> ignoredCheckIns;
    private List<D> ignoredErrors = null;
    private final Set<Class<? extends Throwable>> ignoredExceptionsForType = new CopyOnWriteArraySet();
    private List<D> ignoredSpanOrigins;
    private List<D> ignoredTransactions;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private C1221k0 initPriority;
    private C1224l0 instrumenter;
    private final List<C1227m0> integrations = new CopyOnWriteArrayList();
    private volatile D2 internalTracesSampler;
    protected final io.sentry.util.a lock;
    private ILogger logger;
    private C1213h2 logs;
    private long maxAttachmentSize;
    private int maxBreadcrumbs;
    private int maxCacheItems;
    private int maxDepth;
    private int maxQueueSize;
    private k2 maxRequestBodySize;
    private int maxSpans;
    private long maxTraceFileSize;
    private io.sentry.internal.modules.a modulesLoader;
    private final List<W> observers;
    private Z1 openTelemetryMode;
    private final List<Q> optionsObservers;
    private final d parsedDsn = new d(new C1159a2(this, 0));
    private final List<S> performanceCollectors;
    private boolean printUncaughtStackTrace;
    private C1192c1 profileLifecycle;
    private Double profileSessionSampleRate;
    private Double profilesSampleRate;
    private i2 profilesSampler;
    private int profilingTracesHz;
    private String proguardUuid;
    private j2 proxy;
    private int readTimeoutMillis;
    private String release;
    private C1208g1 replayController;
    private Double sampleRate;
    private r sdkVersion;
    private boolean sendClientReports;
    private boolean sendDefaultPii;
    private boolean sendModules;
    private String sentryClientName;
    private final d serializer;
    private String serverName;
    private long sessionFlushTimeoutMillis = 15000;
    private q2 sessionReplay;
    private long sessionTrackingIntervalMillis;
    private long shutdownTimeoutMillis = 2000;
    private C1195d0 socketTagger;
    private C1203f0 spanFactory;
    private String spotlightConnectionUrl;
    private SSLSocketFactory sslSocketFactory;
    private boolean startProfilerOnAppStart;
    private final Map<String, String> tags;
    private io.sentry.util.thread.a threadChecker;
    private boolean traceOptionsRequests;
    private List<String> tracePropagationTargets;
    private boolean traceSampling;
    private Double tracesSampleRate;
    private l2 tracesSampler;
    private C1211h0 transactionProfiler;
    private C1215i0 transportFactory;
    private g transportGate;
    private C1218j0 versionDetector;
    private final List<Object> viewHierarchyExporters;

    /* JADX WARNING: type inference failed for: r6v28, types: [java.lang.Object, io.sentry.M] */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Object, io.sentry.h2] */
    /* JADX WARNING: type inference failed for: r6v36, types: [io.sentry.B, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v37, types: [io.sentry.q2, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v7, types: [io.sentry.N1, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x028c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m2(boolean r11) {
        /*
            r10 = this;
            r10.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r10.eventProcessors = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r10.ignoredExceptionsForType = r0
            r0 = 0
            r10.ignoredErrors = r0
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r10.integrations = r1
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            r10.bundleIds = r1
            io.sentry.util.d r1 = new io.sentry.util.d
            io.sentry.a2 r2 = new io.sentry.a2
            r3 = 0
            r2.<init>(r10, r3)
            r1.<init>(r2)
            r10.parsedDsn = r1
            r1 = 2000(0x7d0, double:9.88E-321)
            r10.shutdownTimeoutMillis = r1
            r1 = 15000(0x3a98, double:7.411E-320)
            r10.flushTimeoutMillis = r1
            r10.sessionFlushTimeoutMillis = r1
            io.sentry.J0 r1 = io.sentry.J0.f18096a
            r10.logger = r1
            r10.fatalLogger = r1
            io.sentry.S1 r2 = DEFAULT_DIAGNOSTIC_LEVEL
            r10.diagnosticLevel = r2
            io.sentry.util.d r2 = new io.sentry.util.d
            io.sentry.a2 r3 = new io.sentry.a2
            r4 = 1
            r3.<init>(r10, r4)
            r2.<init>(r3)
            r10.serializer = r2
            io.sentry.util.d r2 = new io.sentry.util.d
            io.sentry.a2 r3 = new io.sentry.a2
            r4 = 2
            r3.<init>(r10, r4)
            r2.<init>(r3)
            r10.envelopeReader = r2
            r2 = 100
            r10.maxDepth = r2
            r3 = 30
            r10.maxCacheItems = r3
            r10.maxQueueSize = r3
            r10.maxBreadcrumbs = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r10.inAppExcludes = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r10.inAppIncludes = r2
            io.sentry.T0 r2 = io.sentry.T0.f18154a
            r10.transportFactory = r2
            io.sentry.transport.j r2 = io.sentry.transport.j.f19436a
            r10.transportGate = r2
            r2 = 1
            r10.attachStacktrace = r2
            r10.enableAutoSessionTracking = r2
            r3 = 30000(0x7530, double:1.4822E-319)
            r10.sessionTrackingIntervalMillis = r3
            r10.attachServerName = r2
            r10.enableUncaughtExceptionHandler = r2
            r5 = 0
            r10.printUncaughtStackTrace = r5
            io.sentry.G0 r6 = io.sentry.G0.f18060d
            r10.executorService = r6
            r6 = 30000(0x7530, float:4.2039E-41)
            r10.connectionTimeoutMillis = r6
            r10.readTimeoutMillis = r6
            io.sentry.transport.h r6 = io.sentry.transport.h.f19434a
            r10.envelopeDiskCache = r6
            r10.sendDefaultPii = r5
            java.util.concurrent.CopyOnWriteArrayList r6 = new java.util.concurrent.CopyOnWriteArrayList
            r6.<init>()
            r10.observers = r6
            java.util.concurrent.CopyOnWriteArrayList r6 = new java.util.concurrent.CopyOnWriteArrayList
            r6.<init>()
            r10.optionsObservers = r6
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
            r10.tags = r6
            r6 = 20971520(0x1400000, double:1.03613076E-316)
            r10.maxAttachmentSize = r6
            r10.enableDeduplication = r2
            r6 = 1000(0x3e8, float:1.401E-42)
            r10.maxSpans = r6
            r10.enableShutdownHook = r2
            io.sentry.k2 r6 = io.sentry.k2.NONE
            r10.maxRequestBodySize = r6
            r10.traceSampling = r2
            r6 = 5242880(0x500000, double:2.590327E-317)
            r10.maxTraceFileSize = r6
            io.sentry.G0 r6 = io.sentry.G0.f18061e
            r10.transactionProfiler = r6
            io.sentry.G0 r6 = io.sentry.G0.f18057a
            r10.continuousProfiler = r6
            r10.tracePropagationTargets = r0
            java.lang.String r6 = ".*"
            java.util.List r6 = java.util.Collections.singletonList(r6)
            r10.defaultTracePropagationTargets = r6
            r6 = 3000(0xbb8, double:1.482E-320)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r10.idleTimeout = r6
            java.util.concurrent.CopyOnWriteArrayList r6 = new java.util.concurrent.CopyOnWriteArrayList
            r6.<init>()
            r10.contextTags = r6
            r10.sendClientReports = r2
            io.sentry.j1 r6 = new io.sentry.j1
            r6.<init>((io.sentry.m2) r10)
            r10.clientReportRecorder = r6
            io.sentry.internal.modules.e r6 = io.sentry.internal.modules.e.f19010a
            r10.modulesLoader = r6
            io.sentry.internal.debugmeta.b r6 = io.sentry.internal.debugmeta.b.f18993a
            r10.debugMetaLoader = r6
            r10.enableUserInteractionTracing = r5
            r10.enableUserInteractionBreadcrumbs = r2
            io.sentry.l0 r6 = io.sentry.C1224l0.SENTRY
            r10.instrumenter = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r10.gestureTargetLocators = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r10.viewHierarchyExporters = r6
            io.sentry.util.thread.b r6 = io.sentry.util.thread.b.f19472a
            r10.threadChecker = r6
            r10.traceOptionsRequests = r2
            io.sentry.util.d r6 = new io.sentry.util.d
            X0.l r7 = new X0.l
            r8 = 11
            r7.<init>(r8)
            r6.<init>(r7)
            r10.dateProvider = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r10.performanceCollectors = r6
            io.sentry.E0 r6 = io.sentry.E0.f18039a
            r10.compositePerformanceCollector = r6
            r10.enableTimeToFullDisplayTracing = r5
            io.sentry.E r6 = io.sentry.E.f18037b
            r10.fullyDisplayedReporter = r6
            io.sentry.F0 r6 = new io.sentry.F0
            r6.<init>()
            r10.connectionStatusProvider = r6
            r10.enabled = r2
            r10.enablePrettySerializationOutput = r2
            r10.sendModules = r2
            r10.enableSpotlight = r5
            r10.enableScopePersistence = r2
            r10.ignoredCheckIns = r0
            r10.ignoredSpanOrigins = r0
            r10.ignoredTransactions = r0
            io.sentry.backpressure.c r6 = io.sentry.backpressure.c.f18845a
            r10.backpressureMonitor = r6
            r10.enableBackpressureHandling = r2
            r10.enableAppStartProfiling = r5
            io.sentry.R0 r6 = io.sentry.R0.f18146b
            r10.spanFactory = r6
            r6 = 101(0x65, float:1.42E-43)
            r10.profilingTracesHz = r6
            r10.cron = r0
            io.sentry.G0 r6 = io.sentry.G0.f18059c
            r10.replayController = r6
            r10.enableScreenTracking = r2
            io.sentry.r1 r6 = io.sentry.C1249r1.ISOLATION
            r10.defaultScopeType = r6
            io.sentry.k0 r6 = io.sentry.C1221k0.MEDIUM
            r10.initPriority = r6
            r10.forceInit = r5
            r10.globalHubMode = r0
            io.sentry.util.a r0 = new io.sentry.util.a
            r0.<init>()
            r10.lock = r0
            io.sentry.Z1 r0 = io.sentry.Z1.AUTO
            r10.openTelemetryMode = r0
            r10.captureOpenTelemetryEvents = r5
            io.sentry.U0 r0 = io.sentry.U0.f18161a
            r10.versionDetector = r0
            io.sentry.c1 r0 = io.sentry.C1192c1.MANUAL
            r10.profileLifecycle = r0
            r10.startProfilerOnAppStart = r5
            io.sentry.h2 r0 = new io.sentry.h2
            r0.<init>()
            r0.f18966a = r5
            r10.logs = r0
            io.sentry.P0 r0 = io.sentry.P0.f18137a
            r10.socketTagger = r0
            io.sentry.protocol.r r0 = new io.sentry.protocol.r
            java.lang.String r6 = "sentry.java"
            java.lang.String r7 = "8.16.0"
            r0.<init>(r6, r7)
            r0.f19238b = r7
            io.sentry.B r6 = new io.sentry.B
            r6.<init>()
            r10.experimental = r6
            io.sentry.q2 r6 = new io.sentry.q2
            r6.<init>()
            java.util.concurrent.CopyOnWriteArraySet r8 = new java.util.concurrent.CopyOnWriteArraySet
            r8.<init>()
            r6.f19309c = r8
            java.util.concurrent.CopyOnWriteArraySet r9 = new java.util.concurrent.CopyOnWriteArraySet
            r9.<init>()
            r6.f19310d = r9
            io.sentry.p2 r9 = io.sentry.p2.MEDIUM
            r6.f19311e = r9
            r6.f19312f = r2
            r6.f19313g = r3
            r3 = 5000(0x1388, double:2.4703E-320)
            r6.f19314h = r3
            r3 = 3600000(0x36ee80, double:1.7786363E-317)
            r6.f19315i = r3
            r6.j = r2
            r6.f19317l = r5
            if (r11 != 0) goto L_0x0207
            java.util.concurrent.CopyOnWriteArraySet r3 = r6.f19309c
            java.lang.String r4 = "android.widget.TextView"
            r3.add(r4)
            java.util.concurrent.CopyOnWriteArraySet r3 = r6.f19310d
            r3.remove(r4)
            java.util.concurrent.CopyOnWriteArraySet r3 = r6.f19309c
            java.lang.String r4 = "android.widget.ImageView"
            r3.add(r4)
            java.util.concurrent.CopyOnWriteArraySet r3 = r6.f19310d
            r3.remove(r4)
            java.lang.String r3 = "android.webkit.WebView"
            r8.add(r3)
            java.lang.String r3 = "android.widget.VideoView"
            r8.add(r3)
            java.lang.String r3 = "androidx.media3.ui.PlayerView"
            r8.add(r3)
            java.lang.String r3 = "com.google.android.exoplayer2.ui.PlayerView"
            r8.add(r3)
            java.lang.String r3 = "com.google.android.exoplayer2.ui.StyledPlayerView"
            r8.add(r3)
            r6.f19316k = r0
        L_0x0207:
            r10.sessionReplay = r6
            io.sentry.N1 r3 = new io.sentry.N1
            r3.<init>()
            r3.f18129a = r5
            r3.f18130b = r2
            r3.f18131c = r5
            r3.f18132d = r2
            r3.f18133e = r2
            r3.f18134f = r2
            r10.feedbackOptions = r3
            if (r11 != 0) goto L_0x02a7
            boolean r11 = io.sentry.util.f.f19463a
            if (r11 != 0) goto L_0x0245
            java.lang.String r11 = "io.sentry.opentelemetry.OtelSpanFactory"
            boolean r2 = b3.C0403z.g(r11, r1)
            if (r2 == 0) goto L_0x0245
            java.lang.Class r11 = b3.C0403z.h(r11, r1)
            if (r11 == 0) goto L_0x0245
            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0245 }
            java.lang.reflect.Constructor r11 = r11.getDeclaredConstructor(r1)     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0245 }
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0245 }
            java.lang.Object r11 = r11.newInstance(r1)     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0245 }
            if (r11 == 0) goto L_0x0245
            boolean r1 = r11 instanceof io.sentry.C1203f0     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0245 }
            if (r1 == 0) goto L_0x0245
            io.sentry.f0 r11 = (io.sentry.C1203f0) r11     // Catch:{ IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException -> 0x0245 }
            goto L_0x024b
        L_0x0245:
            io.sentry.R0 r11 = new io.sentry.R0
            r1 = 1
            r11.<init>(r1)
        L_0x024b:
            r10.setSpanFactory(r11)
            io.sentry.j1 r11 = new io.sentry.j1
            r1 = 4
            r11.<init>((int) r1)
            r10.executorService = r11
            java.util.List<io.sentry.m0> r11 = r10.integrations
            io.sentry.UncaughtExceptionHandlerIntegration r1 = new io.sentry.UncaughtExceptionHandlerIntegration
            r1.<init>()
            r11.add(r1)
            java.util.List<io.sentry.m0> r11 = r10.integrations
            io.sentry.ShutdownHookIntegration r1 = new io.sentry.ShutdownHookIntegration
            r1.<init>()
            r11.add(r1)
            java.util.List<io.sentry.m0> r11 = r10.integrations
            io.sentry.SpotlightIntegration r1 = new io.sentry.SpotlightIntegration
            r1.<init>()
            r11.add(r1)
            java.util.List<io.sentry.A> r11 = r10.eventProcessors
            io.sentry.A0 r1 = new io.sentry.A0
            r1.<init>(r10)
            r11.add(r1)
            java.util.List<io.sentry.A> r11 = r10.eventProcessors
            io.sentry.n r1 = new io.sentry.n
            r1.<init>((io.sentry.m2) r10)
            r11.add(r1)
            boolean r11 = io.sentry.util.f.f19463a
            if (r11 != 0) goto L_0x0296
            java.util.List<io.sentry.A> r11 = r10.eventProcessors
            io.sentry.n r1 = new io.sentry.n
            r1.<init>()
            r11.add(r1)
        L_0x0296:
            java.lang.String r11 = "sentry.java/8.16.0"
            r10.setSentryClientName(r11)
            r10.setSdkVersion(r0)
            io.sentry.Q1 r11 = io.sentry.Q1.c()
            java.lang.String r0 = "maven:io.sentry:sentry"
            r11.a(r0, r7)
        L_0x02a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.m2.<init>(boolean):void");
    }

    public static /* synthetic */ C1265x a(m2 m2Var) {
        return new C1265x(m2Var.dsn);
    }

    public static m2 empty() {
        return new m2(true);
    }

    public void addBundleId(String str) {
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                this.bundleIds.add(trim);
            }
        }
    }

    public void addContextTag(String str) {
        this.contextTags.add(str);
    }

    public void addEventProcessor(A a3) {
        this.eventProcessors.add(a3);
    }

    public void addIgnoredCheckIn(String str) {
        if (this.ignoredCheckIns == null) {
            this.ignoredCheckIns = new ArrayList();
        }
        this.ignoredCheckIns.add(new D(str));
    }

    public void addIgnoredError(String str) {
        if (this.ignoredErrors == null) {
            this.ignoredErrors = new ArrayList();
        }
        this.ignoredErrors.add(new D(str));
    }

    public void addIgnoredExceptionForType(Class<? extends Throwable> cls) {
        this.ignoredExceptionsForType.add(cls);
    }

    public void addIgnoredSpanOrigin(String str) {
        if (this.ignoredSpanOrigins == null) {
            this.ignoredSpanOrigins = new ArrayList();
        }
        this.ignoredSpanOrigins.add(new D(str));
    }

    public void addIgnoredTransaction(String str) {
        if (this.ignoredTransactions == null) {
            this.ignoredTransactions = new ArrayList();
        }
        this.ignoredTransactions.add(new D(str));
    }

    public void addInAppExclude(String str) {
        this.inAppExcludes.add(str);
    }

    public void addInAppInclude(String str) {
        this.inAppIncludes.add(str);
    }

    public void addIntegration(C1227m0 m0Var) {
        this.integrations.add(m0Var);
    }

    public void addOptionsObserver(Q q5) {
        this.optionsObservers.add(q5);
    }

    public void addPerformanceCollector(S s3) {
        this.performanceCollectors.add(s3);
    }

    public void addScopeObserver(W w7) {
        this.observers.add(w7);
    }

    public boolean containsIgnoredExceptionForType(Throwable th) {
        return this.ignoredExceptionsForType.contains(th.getClass());
    }

    public e findPersistingScopeObserver() {
        for (W next : this.observers) {
            if (next instanceof e) {
                return (e) next;
            }
        }
        return null;
    }

    public b getBackpressureMonitor() {
        return this.backpressureMonitor;
    }

    public C1189b2 getBeforeBreadcrumb() {
        return null;
    }

    public C1193c2 getBeforeEnvelopeCallback() {
        return this.beforeEnvelopeCallback;
    }

    public C1197d2 getBeforeSend() {
        return null;
    }

    public C1197d2 getBeforeSendFeedback() {
        return null;
    }

    public C1201e2 getBeforeSendReplay() {
        return null;
    }

    public C1205f2 getBeforeSendTransaction() {
        return null;
    }

    public Set<String> getBundleIds() {
        return this.bundleIds;
    }

    public String getCacheDirPath() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (this.dsnHash != null) {
            return new File(this.cacheDirPath, this.dsnHash).getAbsolutePath();
        }
        return this.cacheDirPath;
    }

    public String getCacheDirPathWithoutDsn() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.cacheDirPath;
    }

    public f getClientReportRecorder() {
        return this.clientReportRecorder;
    }

    public C1220k getCompositePerformanceCollector() {
        return this.compositePerformanceCollector;
    }

    public M getConnectionStatusProvider() {
        return this.connectionStatusProvider;
    }

    public int getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }

    public List<String> getContextTags() {
        return this.contextTags;
    }

    public N getContinuousProfiler() {
        return this.continuousProfiler;
    }

    public C1209g2 getCron() {
        return this.cron;
    }

    public F1 getDateProvider() {
        return (F1) this.dateProvider.a();
    }

    public a getDebugMetaLoader() {
        return this.debugMetaLoader;
    }

    public C1249r1 getDefaultScopeType() {
        return this.defaultScopeType;
    }

    public S1 getDiagnosticLevel() {
        return this.diagnosticLevel;
    }

    public String getDist() {
        return this.dist;
    }

    public String getDistinctId() {
        return this.distinctId;
    }

    public String getDsn() {
        return this.dsn;
    }

    public c getEnvelopeDiskCache() {
        return this.envelopeDiskCache;
    }

    public O getEnvelopeReader() {
        return (O) this.envelopeReader.a();
    }

    public String getEnvironment() {
        String str = this.environment;
        if (str != null) {
            return str;
        }
        return DEFAULT_ENVIRONMENT;
    }

    public List<A> getEventProcessors() {
        return this.eventProcessors;
    }

    public C1157a0 getExecutorService() {
        return this.executorService;
    }

    public B getExperimental() {
        return this.experimental;
    }

    public ILogger getFatalLogger() {
        return this.fatalLogger;
    }

    public N1 getFeedbackOptions() {
        return this.feedbackOptions;
    }

    public long getFlushTimeoutMillis() {
        return this.flushTimeoutMillis;
    }

    public E getFullyDisplayedReporter() {
        return this.fullyDisplayedReporter;
    }

    public List<io.sentry.android.core.internal.gestures.a> getGestureTargetLocators() {
        return this.gestureTargetLocators;
    }

    public Long getIdleTimeout() {
        return this.idleTimeout;
    }

    public List<D> getIgnoredCheckIns() {
        return this.ignoredCheckIns;
    }

    public List<D> getIgnoredErrors() {
        return this.ignoredErrors;
    }

    public Set<Class<? extends Throwable>> getIgnoredExceptionsForType() {
        return this.ignoredExceptionsForType;
    }

    public List<D> getIgnoredSpanOrigins() {
        return this.ignoredSpanOrigins;
    }

    public List<D> getIgnoredTransactions() {
        return this.ignoredTransactions;
    }

    public List<String> getInAppExcludes() {
        return this.inAppExcludes;
    }

    public List<String> getInAppIncludes() {
        return this.inAppIncludes;
    }

    public C1221k0 getInitPriority() {
        return this.initPriority;
    }

    public C1224l0 getInstrumenter() {
        return this.instrumenter;
    }

    public List<C1227m0> getIntegrations() {
        return this.integrations;
    }

    public D2 getInternalTracesSampler() {
        if (this.internalTracesSampler == null) {
            C1245q a3 = this.lock.a();
            try {
                if (this.internalTracesSampler == null) {
                    this.internalTracesSampler = new D2(this);
                }
                a3.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return this.internalTracesSampler;
        throw th;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public C1213h2 getLogs() {
        return this.logs;
    }

    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    public int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public int getMaxCacheItems() {
        return this.maxCacheItems;
    }

    public int getMaxDepth() {
        return this.maxDepth;
    }

    public int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    public k2 getMaxRequestBodySize() {
        return this.maxRequestBodySize;
    }

    public int getMaxSpans() {
        return this.maxSpans;
    }

    public long getMaxTraceFileSize() {
        return this.maxTraceFileSize;
    }

    public io.sentry.internal.modules.a getModulesLoader() {
        return this.modulesLoader;
    }

    public Z1 getOpenTelemetryMode() {
        return this.openTelemetryMode;
    }

    public List<Q> getOptionsObservers() {
        return this.optionsObservers;
    }

    public String getOutboxPath() {
        String cacheDirPath2 = getCacheDirPath();
        if (cacheDirPath2 == null) {
            return null;
        }
        return new File(cacheDirPath2, "outbox").getAbsolutePath();
    }

    public List<S> getPerformanceCollectors() {
        return this.performanceCollectors;
    }

    public C1192c1 getProfileLifecycle() {
        return this.profileLifecycle;
    }

    public Double getProfileSessionSampleRate() {
        return this.profileSessionSampleRate;
    }

    public Double getProfilesSampleRate() {
        return this.profilesSampleRate;
    }

    public i2 getProfilesSampler() {
        return null;
    }

    public String getProfilingTracesDirPath() {
        String cacheDirPath2 = getCacheDirPath();
        if (cacheDirPath2 == null) {
            return null;
        }
        return new File(cacheDirPath2, "profiling_traces").getAbsolutePath();
    }

    public int getProfilingTracesHz() {
        return this.profilingTracesHz;
    }

    public String getProguardUuid() {
        return this.proguardUuid;
    }

    public j2 getProxy() {
        return this.proxy;
    }

    public int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public String getRelease() {
        return this.release;
    }

    public C1208g1 getReplayController() {
        return this.replayController;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public List<W> getScopeObservers() {
        return this.observers;
    }

    public r getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSentryClientName() {
        return this.sentryClientName;
    }

    public C1191c0 getSerializer() {
        return (C1191c0) this.serializer.a();
    }

    public String getServerName() {
        return this.serverName;
    }

    public long getSessionFlushTimeoutMillis() {
        return this.sessionFlushTimeoutMillis;
    }

    public q2 getSessionReplay() {
        return this.sessionReplay;
    }

    public long getSessionTrackingIntervalMillis() {
        return this.sessionTrackingIntervalMillis;
    }

    public long getShutdownTimeoutMillis() {
        return this.shutdownTimeoutMillis;
    }

    public C1195d0 getSocketTagger() {
        return this.socketTagger;
    }

    public C1203f0 getSpanFactory() {
        return this.spanFactory;
    }

    public String getSpotlightConnectionUrl() {
        return this.spotlightConnectionUrl;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public io.sentry.util.thread.a getThreadChecker() {
        return this.threadChecker;
    }

    public List<String> getTracePropagationTargets() {
        List<String> list = this.tracePropagationTargets;
        if (list == null) {
            return this.defaultTracePropagationTargets;
        }
        return list;
    }

    public Double getTracesSampleRate() {
        return this.tracesSampleRate;
    }

    public l2 getTracesSampler() {
        return null;
    }

    public C1211h0 getTransactionProfiler() {
        return this.transactionProfiler;
    }

    public C1215i0 getTransportFactory() {
        return this.transportFactory;
    }

    public g getTransportGate() {
        return this.transportGate;
    }

    public C1218j0 getVersionDetector() {
        return this.versionDetector;
    }

    public final List<Object> getViewHierarchyExporters() {
        return this.viewHierarchyExporters;
    }

    public boolean isAttachServerName() {
        return this.attachServerName;
    }

    public boolean isAttachStacktrace() {
        return this.attachStacktrace;
    }

    public boolean isAttachThreads() {
        return this.attachThreads;
    }

    public boolean isCaptureOpenTelemetryEvents() {
        return this.captureOpenTelemetryEvents;
    }

    public boolean isContinuousProfilingEnabled() {
        Double d9;
        if (this.profilesSampleRate != null || (d9 = this.profileSessionSampleRate) == null || d9.doubleValue() <= 0.0d) {
            return false;
        }
        return true;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isEnableAppStartProfiling() {
        if ((isProfilingEnabled() || isContinuousProfilingEnabled()) && this.enableAppStartProfiling) {
            return true;
        }
        return false;
    }

    public boolean isEnableAutoSessionTracking() {
        return this.enableAutoSessionTracking;
    }

    public boolean isEnableBackpressureHandling() {
        return this.enableBackpressureHandling;
    }

    public boolean isEnableDeduplication() {
        return this.enableDeduplication;
    }

    public boolean isEnableExternalConfiguration() {
        return this.enableExternalConfiguration;
    }

    public boolean isEnablePrettySerializationOutput() {
        return this.enablePrettySerializationOutput;
    }

    public boolean isEnableScopePersistence() {
        return this.enableScopePersistence;
    }

    public boolean isEnableScreenTracking() {
        return this.enableScreenTracking;
    }

    public boolean isEnableShutdownHook() {
        return this.enableShutdownHook;
    }

    public boolean isEnableSpotlight() {
        return this.enableSpotlight;
    }

    public boolean isEnableTimeToFullDisplayTracing() {
        return this.enableTimeToFullDisplayTracing;
    }

    public boolean isEnableUncaughtExceptionHandler() {
        return this.enableUncaughtExceptionHandler;
    }

    public boolean isEnableUserInteractionBreadcrumbs() {
        return this.enableUserInteractionBreadcrumbs;
    }

    public boolean isEnableUserInteractionTracing() {
        return this.enableUserInteractionTracing;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isForceInit() {
        return this.forceInit;
    }

    public Boolean isGlobalHubMode() {
        return this.globalHubMode;
    }

    public boolean isPrintUncaughtStackTrace() {
        return this.printUncaughtStackTrace;
    }

    public boolean isProfilingEnabled() {
        Double d9 = this.profilesSampleRate;
        if (d9 == null || d9.doubleValue() <= 0.0d) {
            return false;
        }
        return true;
    }

    public boolean isSendClientReports() {
        return this.sendClientReports;
    }

    public boolean isSendDefaultPii() {
        return this.sendDefaultPii;
    }

    public boolean isSendModules() {
        return this.sendModules;
    }

    public boolean isStartProfilerOnAppStart() {
        return this.startProfilerOnAppStart;
    }

    public boolean isTraceOptionsRequests() {
        return this.traceOptionsRequests;
    }

    public boolean isTraceSampling() {
        return this.traceSampling;
    }

    public boolean isTracingEnabled() {
        if (getTracesSampleRate() != null) {
            return true;
        }
        getTracesSampler();
        return false;
    }

    public void loadLazyFields() {
        getSerializer();
        retrieveParsedDsn();
        getEnvelopeReader();
        getDateProvider();
    }

    public void merge(C c9) {
        String str = c9.f17992a;
        if (str != null) {
            setDsn(str);
        }
        String str2 = c9.f17993b;
        if (str2 != null) {
            setEnvironment(str2);
        }
        String str3 = c9.f17994c;
        if (str3 != null) {
            setRelease(str3);
        }
        String str4 = c9.f17995d;
        if (str4 != null) {
            setDist(str4);
        }
        String str5 = c9.f17996e;
        if (str5 != null) {
            setServerName(str5);
        }
        j2 j2Var = c9.f18003m;
        if (j2Var != null) {
            setProxy(j2Var);
        }
        Boolean bool = c9.f17997f;
        if (bool != null) {
            setEnableUncaughtExceptionHandler(bool.booleanValue());
        }
        Boolean bool2 = c9.f18012v;
        if (bool2 != null) {
            setPrintUncaughtStackTrace(bool2.booleanValue());
        }
        Double d9 = c9.f18000i;
        if (d9 != null) {
            setTracesSampleRate(d9);
        }
        Double d10 = c9.j;
        if (d10 != null) {
            setProfilesSampleRate(d10);
        }
        Boolean bool3 = c9.f17998g;
        if (bool3 != null) {
            setDebug(bool3.booleanValue());
        }
        Boolean bool4 = c9.f17999h;
        if (bool4 != null) {
            setEnableDeduplication(bool4.booleanValue());
        }
        Boolean bool5 = c9.f18013w;
        if (bool5 != null) {
            setSendClientReports(bool5.booleanValue());
        }
        Boolean bool6 = c9.f17989J;
        if (bool6 != null) {
            setForceInit(bool6.booleanValue());
        }
        for (Map.Entry entry : new HashMap(c9.f18002l).entrySet()) {
            this.tags.put((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = new ArrayList(c9.f18005o).iterator();
        while (it.hasNext()) {
            addInAppInclude((String) it.next());
        }
        Iterator it2 = new ArrayList(c9.f18004n).iterator();
        while (it2.hasNext()) {
            addInAppExclude((String) it2.next());
        }
        Iterator it3 = new HashSet(c9.f18010t).iterator();
        while (it3.hasNext()) {
            addIgnoredExceptionForType((Class) it3.next());
        }
        if (c9.f18006p != null) {
            setTracePropagationTargets(new ArrayList(c9.f18006p));
        }
        Iterator it4 = new ArrayList(c9.f18007q).iterator();
        while (it4.hasNext()) {
            addContextTag((String) it4.next());
        }
        String str6 = c9.f18008r;
        if (str6 != null) {
            setProguardUuid(str6);
        }
        Long l5 = c9.f18009s;
        if (l5 != null) {
            setIdleTimeout(l5);
        }
        Iterator it5 = c9.x.iterator();
        while (it5.hasNext()) {
            addBundleId((String) it5.next());
        }
        Boolean bool7 = c9.f18014y;
        if (bool7 != null) {
            setEnabled(bool7.booleanValue());
        }
        Boolean bool8 = c9.f18015z;
        if (bool8 != null) {
            setEnablePrettySerializationOutput(bool8.booleanValue());
        }
        Boolean bool9 = c9.f17985F;
        if (bool9 != null) {
            setSendModules(bool9.booleanValue());
        }
        if (c9.f17983D != null) {
            setIgnoredCheckIns(new ArrayList(c9.f17983D));
        }
        if (c9.f17984E != null) {
            setIgnoredTransactions(new ArrayList(c9.f17984E));
        }
        if (c9.f18011u != null) {
            setIgnoredErrors(new ArrayList(c9.f18011u));
        }
        Boolean bool10 = c9.f17987H;
        if (bool10 != null) {
            setEnableBackpressureHandling(bool10.booleanValue());
        }
        k2 k2Var = c9.f18001k;
        if (k2Var != null) {
            setMaxRequestBodySize(k2Var);
        }
        Boolean bool11 = c9.f17986G;
        if (bool11 != null) {
            setSendDefaultPii(bool11.booleanValue());
        }
        Boolean bool12 = c9.f17990K;
        if (bool12 != null) {
            setCaptureOpenTelemetryEvents(bool12.booleanValue());
        }
        Boolean bool13 = c9.f17980A;
        if (bool13 != null) {
            setEnableSpotlight(bool13.booleanValue());
        }
        String str7 = c9.f17982C;
        if (str7 != null) {
            setSpotlightConnectionUrl(str7);
        }
        Boolean bool14 = c9.f17988I;
        if (bool14 != null) {
            setGlobalHubMode(bool14);
        }
        if (c9.f17991L != null) {
            if (getCron() == null) {
                setCron(c9.f17991L);
            } else {
                if (c9.f17991L.f18958a != null) {
                    getCron().f18958a = c9.f17991L.f18958a;
                }
                if (c9.f17991L.f18959b != null) {
                    getCron().f18959b = c9.f17991L.f18959b;
                }
                if (c9.f17991L.f18960c != null) {
                    getCron().f18960c = c9.f17991L.f18960c;
                }
                if (c9.f17991L.f18961d != null) {
                    getCron().f18961d = c9.f17991L.f18961d;
                }
                if (c9.f17991L.f18962e != null) {
                    getCron().f18962e = c9.f17991L.f18962e;
                }
            }
        }
        if (c9.f17981B != null) {
            getLogs().f18966a = c9.f17981B.booleanValue();
        }
    }

    public C1265x retrieveParsedDsn() {
        return (C1265x) this.parsedDsn.a();
    }

    public void setAttachServerName(boolean z9) {
        this.attachServerName = z9;
    }

    public void setAttachStacktrace(boolean z9) {
        this.attachStacktrace = z9;
    }

    public void setAttachThreads(boolean z9) {
        this.attachThreads = z9;
    }

    public void setBackpressureMonitor(b bVar) {
        this.backpressureMonitor = bVar;
    }

    public void setBeforeBreadcrumb(C1189b2 b2Var) {
    }

    public void setBeforeEnvelopeCallback(C1193c2 c2Var) {
        this.beforeEnvelopeCallback = c2Var;
    }

    public void setBeforeSend(C1197d2 d2Var) {
    }

    public void setBeforeSendFeedback(C1197d2 d2Var) {
    }

    public void setBeforeSendReplay(C1201e2 e2Var) {
    }

    public void setBeforeSendTransaction(C1205f2 f2Var) {
    }

    public void setCacheDirPath(String str) {
        this.cacheDirPath = str;
    }

    public void setCaptureOpenTelemetryEvents(boolean z9) {
        this.captureOpenTelemetryEvents = z9;
    }

    public void setCompositePerformanceCollector(C1220k kVar) {
        this.compositePerformanceCollector = kVar;
    }

    public void setConnectionStatusProvider(M m4) {
        this.connectionStatusProvider = m4;
    }

    public void setConnectionTimeoutMillis(int i6) {
        this.connectionTimeoutMillis = i6;
    }

    public void setContinuousProfiler(N n5) {
        if (this.continuousProfiler == G0.f18057a && n5 != null) {
            this.continuousProfiler = n5;
        }
    }

    public void setCron(C1209g2 g2Var) {
        this.cron = g2Var;
    }

    public void setDateProvider(F1 f12) {
        this.dateProvider.b(f12);
    }

    public void setDebug(boolean z9) {
        this.debug = z9;
    }

    public void setDebugMetaLoader(a aVar) {
        if (aVar == null) {
            aVar = io.sentry.internal.debugmeta.b.f18993a;
        }
        this.debugMetaLoader = aVar;
    }

    public void setDefaultScopeType(C1249r1 r1Var) {
        this.defaultScopeType = r1Var;
    }

    public void setDiagnosticLevel(S1 s12) {
        if (s12 == null) {
            s12 = DEFAULT_DIAGNOSTIC_LEVEL;
        }
        this.diagnosticLevel = s12;
    }

    public void setDist(String str) {
        this.dist = str;
    }

    public void setDistinctId(String str) {
        this.distinctId = str;
    }

    public void setDsn(String str) {
        this.dsn = str;
        d dVar = this.parsedDsn;
        C1245q a3 = dVar.f19462c.a();
        String str2 = null;
        try {
            dVar.f19460a = null;
            a3.close();
            String str3 = this.dsn;
            ILogger iLogger = this.logger;
            Charset charset = j.f19469a;
            if (str3 != null && !str3.isEmpty()) {
                try {
                    str2 = new StringBuilder(new BigInteger(1, MessageDigest.getInstance("SHA-1").digest(str3.getBytes(j.f19469a))).toString(16)).toString();
                } catch (NoSuchAlgorithmException e9) {
                    iLogger.q(S1.INFO, "SHA-1 isn't available to calculate the hash.", e9);
                } catch (Throwable th) {
                    iLogger.h(S1.INFO, "string: %s could not calculate its hash", th, str3);
                }
            }
            this.dsnHash = str2;
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public void setEnableAppStartProfiling(boolean z9) {
        this.enableAppStartProfiling = z9;
    }

    public void setEnableAutoSessionTracking(boolean z9) {
        this.enableAutoSessionTracking = z9;
    }

    public void setEnableBackpressureHandling(boolean z9) {
        this.enableBackpressureHandling = z9;
    }

    public void setEnableDeduplication(boolean z9) {
        this.enableDeduplication = z9;
    }

    public void setEnableExternalConfiguration(boolean z9) {
        this.enableExternalConfiguration = z9;
    }

    public void setEnablePrettySerializationOutput(boolean z9) {
        this.enablePrettySerializationOutput = z9;
    }

    public void setEnableScopePersistence(boolean z9) {
        this.enableScopePersistence = z9;
    }

    public void setEnableScreenTracking(boolean z9) {
        this.enableScreenTracking = z9;
    }

    public void setEnableShutdownHook(boolean z9) {
        this.enableShutdownHook = z9;
    }

    public void setEnableSpotlight(boolean z9) {
        this.enableSpotlight = z9;
    }

    public void setEnableTimeToFullDisplayTracing(boolean z9) {
        this.enableTimeToFullDisplayTracing = z9;
    }

    public void setEnableUncaughtExceptionHandler(boolean z9) {
        this.enableUncaughtExceptionHandler = z9;
    }

    public void setEnableUserInteractionBreadcrumbs(boolean z9) {
        this.enableUserInteractionBreadcrumbs = z9;
    }

    public void setEnableUserInteractionTracing(boolean z9) {
        this.enableUserInteractionTracing = z9;
    }

    public void setEnabled(boolean z9) {
        this.enabled = z9;
    }

    public void setEnvelopeDiskCache(c cVar) {
        if (cVar == null) {
            cVar = h.f19434a;
        }
        this.envelopeDiskCache = cVar;
    }

    public void setEnvelopeReader(O o5) {
        d dVar = this.envelopeReader;
        if (o5 == null) {
            o5 = H0.f18070a;
        }
        dVar.b(o5);
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    public void setExecutorService(C1157a0 a0Var) {
        if (a0Var != null) {
            this.executorService = a0Var;
        }
    }

    public void setFatalLogger(ILogger iLogger) {
        if (iLogger == null) {
            iLogger = J0.f18096a;
        }
        this.fatalLogger = iLogger;
    }

    public void setFeedbackOptions(N1 n1) {
        this.feedbackOptions = n1;
    }

    public void setFlushTimeoutMillis(long j) {
        this.flushTimeoutMillis = j;
    }

    public void setForceInit(boolean z9) {
        this.forceInit = z9;
    }

    public void setFullyDisplayedReporter(E e9) {
        this.fullyDisplayedReporter = e9;
    }

    public void setGestureTargetLocators(List<io.sentry.android.core.internal.gestures.a> list) {
        this.gestureTargetLocators.clear();
        this.gestureTargetLocators.addAll(list);
    }

    public void setGlobalHubMode(Boolean bool) {
        this.globalHubMode = bool;
    }

    public void setIdleTimeout(Long l5) {
        this.idleTimeout = l5;
    }

    public void setIgnoredCheckIns(List<String> list) {
        if (list == null) {
            this.ignoredCheckIns = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (!next.isEmpty()) {
                arrayList.add(new D(next));
            }
        }
        this.ignoredCheckIns = arrayList;
    }

    public void setIgnoredErrors(List<String> list) {
        if (list == null) {
            this.ignoredErrors = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (next != null && !next.isEmpty()) {
                arrayList.add(new D(next));
            }
        }
        this.ignoredErrors = arrayList;
    }

    public void setIgnoredSpanOrigins(List<String> list) {
        if (list == null) {
            this.ignoredSpanOrigins = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (next != null && !next.isEmpty()) {
                arrayList.add(new D(next));
            }
        }
        this.ignoredSpanOrigins = arrayList;
    }

    public void setIgnoredTransactions(List<String> list) {
        if (list == null) {
            this.ignoredTransactions = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (next != null && !next.isEmpty()) {
                arrayList.add(new D(next));
            }
        }
        this.ignoredTransactions = arrayList;
    }

    public void setInitPriority(C1221k0 k0Var) {
        this.initPriority = k0Var;
    }

    @Deprecated
    public void setInstrumenter(C1224l0 l0Var) {
        this.instrumenter = l0Var;
    }

    public void setLogger(ILogger iLogger) {
        ILogger iLogger2;
        if (iLogger == null) {
            iLogger2 = J0.f18096a;
        } else {
            iLogger2 = new n(this, iLogger, 27);
        }
        this.logger = iLogger2;
    }

    public void setLogs(C1213h2 h2Var) {
        this.logs = h2Var;
    }

    public void setMaxAttachmentSize(long j) {
        this.maxAttachmentSize = j;
    }

    public void setMaxBreadcrumbs(int i6) {
        this.maxBreadcrumbs = i6;
    }

    public void setMaxCacheItems(int i6) {
        this.maxCacheItems = i6;
    }

    public void setMaxDepth(int i6) {
        this.maxDepth = i6;
    }

    public void setMaxQueueSize(int i6) {
        if (i6 > 0) {
            this.maxQueueSize = i6;
        }
    }

    public void setMaxRequestBodySize(k2 k2Var) {
        this.maxRequestBodySize = k2Var;
    }

    public void setMaxSpans(int i6) {
        this.maxSpans = i6;
    }

    public void setMaxTraceFileSize(long j) {
        this.maxTraceFileSize = j;
    }

    public void setModulesLoader(io.sentry.internal.modules.a aVar) {
        if (aVar == null) {
            aVar = io.sentry.internal.modules.e.f19010a;
        }
        this.modulesLoader = aVar;
    }

    public void setOpenTelemetryMode(Z1 z12) {
        this.openTelemetryMode = z12;
    }

    public void setPrintUncaughtStackTrace(boolean z9) {
        this.printUncaughtStackTrace = z9;
    }

    public void setProfileLifecycle(C1192c1 c1Var) {
        this.profileLifecycle = c1Var;
        if (c1Var == C1192c1.TRACE && !isTracingEnabled()) {
            this.logger.h(S1.WARNING, "Profiling lifecycle is set to TRACE but tracing is disabled. Profiling will not be started automatically.", new Object[0]);
        }
    }

    public void setProfileSessionSampleRate(Double d9) {
        if (C1393f.p(d9, true)) {
            this.profileSessionSampleRate = d9;
            return;
        }
        throw new IllegalArgumentException("The value " + d9 + " is not valid. Use values between 0.0 and 1.0.");
    }

    public void setProfilesSampleRate(Double d9) {
        if (C1393f.p(d9, true)) {
            this.profilesSampleRate = d9;
            return;
        }
        throw new IllegalArgumentException("The value " + d9 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setProfilesSampler(i2 i2Var) {
    }

    public void setProfilingTracesHz(int i6) {
        this.profilingTracesHz = i6;
    }

    public void setProguardUuid(String str) {
        this.proguardUuid = str;
    }

    public void setProxy(j2 j2Var) {
        this.proxy = j2Var;
    }

    public void setReadTimeoutMillis(int i6) {
        this.readTimeoutMillis = i6;
    }

    public void setRelease(String str) {
        this.release = str;
    }

    public void setReplayController(C1208g1 g1Var) {
        if (g1Var == null) {
            g1Var = G0.f18059c;
        }
        this.replayController = g1Var;
    }

    public void setSampleRate(Double d9) {
        if (C1393f.p(d9, true)) {
            this.sampleRate = d9;
            return;
        }
        throw new IllegalArgumentException("The value " + d9 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setSdkVersion(r rVar) {
        r rVar2 = getSessionReplay().f19316k;
        r rVar3 = this.sdkVersion;
        if (!(rVar3 == null || rVar2 == null || !rVar3.equals(rVar2))) {
            getSessionReplay().f19316k = rVar;
        }
        this.sdkVersion = rVar;
    }

    public void setSendClientReports(boolean z9) {
        this.sendClientReports = z9;
        if (z9) {
            this.clientReportRecorder = new C1219j1(this);
        } else {
            this.clientReportRecorder = new B(23);
        }
    }

    public void setSendDefaultPii(boolean z9) {
        this.sendDefaultPii = z9;
    }

    public void setSendModules(boolean z9) {
        this.sendModules = z9;
    }

    public void setSentryClientName(String str) {
        this.sentryClientName = str;
    }

    public void setSerializer(C1191c0 c0Var) {
        d dVar = this.serializer;
        if (c0Var == null) {
            c0Var = O0.f18135a;
        }
        dVar.b(c0Var);
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public void setSessionFlushTimeoutMillis(long j) {
        this.sessionFlushTimeoutMillis = j;
    }

    public void setSessionReplay(q2 q2Var) {
        this.sessionReplay = q2Var;
    }

    public void setSessionTrackingIntervalMillis(long j) {
        this.sessionTrackingIntervalMillis = j;
    }

    public void setShutdownTimeoutMillis(long j) {
        this.shutdownTimeoutMillis = j;
    }

    public void setSocketTagger(C1195d0 d0Var) {
        if (d0Var == null) {
            d0Var = P0.f18137a;
        }
        this.socketTagger = d0Var;
    }

    public void setSpanFactory(C1203f0 f0Var) {
        this.spanFactory = f0Var;
    }

    public void setSpotlightConnectionUrl(String str) {
        this.spotlightConnectionUrl = str;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }

    public void setStartProfilerOnAppStart(boolean z9) {
        this.startProfilerOnAppStart = z9;
    }

    public void setTag(String str, String str2) {
        if (str != null) {
            if (str2 == null) {
                this.tags.remove(str);
            } else {
                this.tags.put(str, str2);
            }
        }
    }

    public void setThreadChecker(io.sentry.util.thread.a aVar) {
        this.threadChecker = aVar;
    }

    public void setTraceOptionsRequests(boolean z9) {
        this.traceOptionsRequests = z9;
    }

    public void setTracePropagationTargets(List<String> list) {
        if (list == null) {
            this.tracePropagationTargets = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (!next.isEmpty()) {
                arrayList.add(next);
            }
        }
        this.tracePropagationTargets = arrayList;
    }

    @Deprecated
    public void setTraceSampling(boolean z9) {
        this.traceSampling = z9;
    }

    public void setTracesSampleRate(Double d9) {
        if (C1393f.p(d9, true)) {
            this.tracesSampleRate = d9;
            return;
        }
        throw new IllegalArgumentException("The value " + d9 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setTracesSampler(l2 l2Var) {
    }

    public void setTransactionProfiler(C1211h0 h0Var) {
        if (this.transactionProfiler == G0.f18061e && h0Var != null) {
            this.transactionProfiler = h0Var;
        }
    }

    public void setTransportFactory(C1215i0 i0Var) {
        if (i0Var == null) {
            i0Var = T0.f18154a;
        }
        this.transportFactory = i0Var;
    }

    public void setTransportGate(g gVar) {
        if (gVar == null) {
            gVar = io.sentry.transport.j.f19436a;
        }
        this.transportGate = gVar;
    }

    public void setVersionDetector(C1218j0 j0Var) {
        this.versionDetector = j0Var;
    }

    public void setViewHierarchyExporters(List<Object> list) {
        this.viewHierarchyExporters.clear();
        this.viewHierarchyExporters.addAll(list);
    }
}
