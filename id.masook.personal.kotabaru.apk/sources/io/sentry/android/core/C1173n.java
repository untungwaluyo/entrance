package io.sentry.android.core;

import I2.C0075g;
import android.app.Application;
import android.content.Context;
import b3.C0403z;
import h0.C1015a;
import io.sentry.C1211h0;
import io.sentry.C1219j1;
import io.sentry.C1229n;
import io.sentry.C1235p;
import io.sentry.C1245q;
import io.sentry.C1261v1;
import io.sentry.E0;
import io.sentry.F0;
import io.sentry.G0;
import io.sentry.N;
import io.sentry.P0;
import io.sentry.S1;
import io.sentry.U0;
import io.sentry.android.core.cache.a;
import io.sentry.android.core.internal.util.o;
import io.sentry.android.core.performance.f;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.cache.d;
import io.sentry.cache.e;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.internal.debugmeta.b;
import io.sentry.transport.h;
import io.sentry.transport.j;
import java.util.ArrayList;
import k4.u0;
import y1.C1868e;

/* renamed from: io.sentry.android.core.n  reason: case insensitive filesystem */
public abstract class C1173n {
    public static void a(SentryAndroidOptions sentryAndroidOptions, Context context, D d9, C0403z zVar, C0075g gVar) {
        Throwable th;
        SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
        Context context2 = context;
        D d10 = d9;
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof h)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new a(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof F0) {
            sentryAndroidOptions.setConnectionStatusProvider(new io.sentry.android.core.internal.util.a(context, sentryAndroidOptions.getLogger(), d10));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new e(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new d(sentryAndroidOptions));
        }
        sentryAndroidOptions.addEventProcessor(new C1229n(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new E(context, d10, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new Q(sentryAndroidOptions, gVar));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, d10));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C1180v(context, d10, sentryAndroidOptions));
        if (sentryAndroidOptions.getTransportGate() instanceof j) {
            sentryAndroidOptions.setTransportGate(new D(sentryAndroidOptions));
        }
        f d11 = f.d();
        C1245q a3 = f.f18579q.a();
        try {
            C1211h0 b9 = d11.b();
            N a7 = d11.a();
            d11.h();
            d11.g();
            a3.close();
            if (sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.getProfilesSampleRate() != null) {
                sentryAndroidOptions.setContinuousProfiler(G0.f18057a);
                if (a7 != null) {
                    ((C1167h) a7).f(true);
                }
                if (b9 != null) {
                    sentryAndroidOptions.setTransactionProfiler(b9);
                } else {
                    o frameMetricsCollector = sentryAndroidOptions.getFrameMetricsCollector();
                    u0.y(frameMetricsCollector, "options.getFrameMetricsCollector is required");
                    sentryAndroidOptions.setTransactionProfiler(new r(context, d9, frameMetricsCollector, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService()));
                }
            } else {
                sentryAndroidOptions.setTransactionProfiler(G0.f18061e);
                if (b9 != null) {
                    ((r) b9).close();
                }
                if (a7 != null) {
                    sentryAndroidOptions.setContinuousProfiler(a7);
                } else {
                    o frameMetricsCollector2 = sentryAndroidOptions.getFrameMetricsCollector();
                    u0.y(frameMetricsCollector2, "options.getFrameMetricsCollector is required");
                    sentryAndroidOptions.setContinuousProfiler(new C1167h(d9, frameMetricsCollector2, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService()));
                }
            }
            if (sentryAndroidOptions.getModulesLoader() instanceof io.sentry.internal.modules.e) {
                sentryAndroidOptions.setModulesLoader(new io.sentry.internal.modules.f(context, sentryAndroidOptions.getLogger()));
            }
            if (sentryAndroidOptions.getDebugMetaLoader() instanceof b) {
                sentryAndroidOptions.setDebugMetaLoader(new C1219j1(context, sentryAndroidOptions.getLogger()));
            }
            if (sentryAndroidOptions.getVersionDetector() instanceof U0) {
                sentryAndroidOptions.setVersionDetector(new C1868e(sentryAndroidOptions, 29));
            }
            boolean d12 = C0403z.d(sentryAndroidOptions, "androidx.core.view.ScrollingView");
            boolean d13 = C0403z.d(sentryAndroidOptions, "androidx.compose.ui.node.Owner");
            if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(new io.sentry.android.core.internal.gestures.a(d12));
                if (d13 && C0403z.d(sentryAndroidOptions, "io.sentry.compose.gestures.ComposeGestureTargetLocator")) {
                    arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
                }
                sentryAndroidOptions.setGestureTargetLocators(arrayList);
            }
            if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && d13 && C0403z.d(sentryAndroidOptions, "io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter")) {
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
                sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
            }
            if (sentryAndroidOptions.getThreadChecker() instanceof io.sentry.util.thread.b) {
                sentryAndroidOptions.setThreadChecker(io.sentry.android.core.internal.util.d.d());
            }
            if (sentryAndroidOptions.getSocketTagger() instanceof P0) {
                sentryAndroidOptions.setSocketTagger(C1176q.f18598b);
            }
            if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
                sentryAndroidOptions.addPerformanceCollector(new C1171l());
                sentryAndroidOptions.addPerformanceCollector(new C1168i(sentryAndroidOptions.getLogger()));
                if (sentryAndroidOptions.isEnablePerformanceV2()) {
                    o frameMetricsCollector3 = sentryAndroidOptions.getFrameMetricsCollector();
                    u0.y(frameMetricsCollector3, "options.getFrameMetricsCollector is required");
                    sentryAndroidOptions.addPerformanceCollector(new X(sentryAndroidOptions, frameMetricsCollector3));
                }
            }
            if (sentryAndroidOptions.getCompositePerformanceCollector() instanceof E0) {
                sentryAndroidOptions.setCompositePerformanceCollector(new C1235p(sentryAndroidOptions));
                return;
            }
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public static void b(Context context, SentryAndroidOptions sentryAndroidOptions, D d9, C0403z zVar, C0075g gVar, boolean z9, boolean z10, boolean z11) {
        io.sentry.util.d dVar = new io.sentry.util.d(new C1172m(sentryAndroidOptions));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C1261v1((Object) new C1172m(sentryAndroidOptions)), dVar));
        sentryAndroidOptions.addIntegration(new NdkIntegration(C0403z.h("io.sentry.android.ndk.SentryNdk", sentryAndroidOptions.getLogger())));
        sentryAndroidOptions.addIntegration(EnvelopeFileObserverIntegration.b());
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C1015a((Object) new C1172m(sentryAndroidOptions)), dVar));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        sentryAndroidOptions.addIntegration(C1179u.a(context, d9));
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, d9, gVar));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application, zVar));
            if (z9) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().h(S1.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z10) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, sentryAndroidOptions.getLogger(), d9));
        if (z11) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context);
            replayIntegration.n0(new io.sentry.android.replay.b());
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
    }
}
