package io.sentry.android.ndk;

import io.sentry.Q1;
import io.sentry.android.core.N;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.c;
import io.sentry.ndk.NdkOptions;
import io.sentry.ndk.a;
import io.sentry.protocol.r;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import k4.u0;

public final class SentryNdk {
    private static final CountDownLatch loadLibraryLatch = new CountDownLatch(1);

    static {
        new Thread(new c(1), "SentryNdkLoadLibs").start();
    }

    private SentryNdk() {
    }

    public static void close() {
        try {
            if (loadLibraryLatch.await(2000, TimeUnit.MILLISECONDS)) {
                io.sentry.ndk.SentryNdk.close();
                return;
            }
            throw new IllegalStateException("Timeout waiting for Sentry NDK library to load");
        } catch (InterruptedException e9) {
            throw new IllegalStateException("Thread interrupted while waiting for NDK libs to be loaded", e9);
        }
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [io.sentry.android.core.K, java.lang.Object] */
    public static void init(SentryAndroidOptions sentryAndroidOptions) {
        r sdkVersion = sentryAndroidOptions.getSdkVersion();
        int i6 = c.f18635a;
        if (sdkVersion != null) {
            Q1.c().a("maven:io.sentry:sentry-android-ndk", "8.16.0");
        }
        try {
            if (loadLibraryLatch.await(2000, TimeUnit.MILLISECONDS)) {
                String dsn = sentryAndroidOptions.getDsn();
                u0.y(dsn, "DSN is required for sentry-ndk");
                boolean isDebug = sentryAndroidOptions.isDebug();
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                u0.y(outboxPath, "outbox path is required for sentry-ndk");
                NdkOptions ndkOptions = new NdkOptions(dsn, isDebug, outboxPath, sentryAndroidOptions.getRelease(), sentryAndroidOptions.getEnvironment(), sentryAndroidOptions.getDist(), sentryAndroidOptions.getMaxBreadcrumbs(), sentryAndroidOptions.getNativeSdkName());
                int ndkHandlerStrategy = sentryAndroidOptions.getNdkHandlerStrategy();
                if (ndkHandlerStrategy == N.SENTRY_HANDLER_STRATEGY_DEFAULT.getValue()) {
                    ndkOptions.setNdkHandlerStrategy(a.SENTRY_HANDLER_STRATEGY_DEFAULT);
                } else if (ndkHandlerStrategy == N.SENTRY_HANDLER_STRATEGY_CHAIN_AT_START.getValue()) {
                    ndkOptions.setNdkHandlerStrategy(a.SENTRY_HANDLER_STRATEGY_CHAIN_AT_START);
                }
                Double tracesSampleRate = sentryAndroidOptions.getTracesSampleRate();
                if (tracesSampleRate == null) {
                    ndkOptions.setTracesSampleRate(0.0f);
                } else {
                    ndkOptions.setTracesSampleRate(tracesSampleRate.floatValue());
                }
                io.sentry.ndk.SentryNdk.init(ndkOptions);
                if (sentryAndroidOptions.isEnableScopeSync()) {
                    sentryAndroidOptions.addScopeObserver(new b(sentryAndroidOptions));
                }
                sentryAndroidOptions.setDebugImagesLoader(new Object());
                return;
            }
            throw new IllegalStateException("Timeout waiting for Sentry NDK library to load");
        } catch (InterruptedException e9) {
            throw new IllegalStateException("Thread interrupted while waiting for NDK libs to be loaded", e9);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0() {
        try {
            io.sentry.ndk.SentryNdk.loadNativeLibraries();
        } catch (Throwable unused) {
        }
        loadLibraryLatch.countDown();
    }
}
