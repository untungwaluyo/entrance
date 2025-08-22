package io.sentry.android.core;

import io.sentry.Q1;
import io.sentry.android.core.internal.util.o;
import io.sentry.m2;
import io.sentry.protocol.r;

public final class SentryAndroidOptions extends m2 {
    private boolean anrEnabled = true;
    private boolean anrReportInDebug = false;
    private long anrTimeoutIntervalMillis = 5000;
    private boolean attachAnrThreadDump = false;
    private boolean attachScreenshot;
    private boolean attachViewHierarchy;
    private V beforeScreenshotCaptureCallback;
    private V beforeViewHierarchyCaptureCallback;
    private boolean collectAdditionalContext = true;
    private K debugImagesLoader = C1176q.f18599c;
    private boolean enableActivityLifecycleBreadcrumbs = true;
    private boolean enableActivityLifecycleTracingAutoFinish = true;
    private boolean enableAppComponentBreadcrumbs = true;
    private boolean enableAppLifecycleBreadcrumbs = true;
    private boolean enableAutoActivityLifecycleTracing = true;
    private boolean enableAutoTraceIdGeneration = true;
    private boolean enableFramesTracking = true;
    private boolean enableNdk = true;
    private boolean enableNetworkEventBreadcrumbs = true;
    private boolean enablePerformanceV2 = true;
    private boolean enableRootCheck = true;
    private boolean enableScopeSync = true;
    private boolean enableSystemEventBreadcrumbs = true;
    private o frameMetricsCollector;
    private String nativeSdkName = null;
    private N ndkHandlerStrategy = N.SENTRY_HANDLER_STRATEGY_DEFAULT;
    private boolean reportHistoricalAnrs = false;
    private final long startupCrashDurationThresholdMillis = 2000;
    private long startupCrashFlushTimeoutMillis = 5000;

    public SentryAndroidOptions() {
        super(false);
        setSentryClientName("sentry.java.android/8.16.0");
        setSdkVersion(createSdkVersion());
        setAttachServerName(false);
    }

    private r createSdkVersion() {
        r sdkVersion = getSdkVersion();
        if (sdkVersion == null) {
            sdkVersion = new r("sentry.java.android", "8.16.0");
        } else {
            sdkVersion.f19237a = "sentry.java.android";
            sdkVersion.f19238b = "8.16.0";
        }
        Q1.c().a("maven:io.sentry:sentry-android-core", "8.16.0");
        return sdkVersion;
    }

    public void enableAllAutoBreadcrumbs(boolean z9) {
        this.enableActivityLifecycleBreadcrumbs = z9;
        this.enableAppComponentBreadcrumbs = z9;
        this.enableSystemEventBreadcrumbs = z9;
        this.enableAppLifecycleBreadcrumbs = z9;
        this.enableNetworkEventBreadcrumbs = z9;
        setEnableUserInteractionBreadcrumbs(z9);
    }

    public long getAnrTimeoutIntervalMillis() {
        return this.anrTimeoutIntervalMillis;
    }

    public V getBeforeScreenshotCaptureCallback() {
        return null;
    }

    public V getBeforeViewHierarchyCaptureCallback() {
        return null;
    }

    public K getDebugImagesLoader() {
        return this.debugImagesLoader;
    }

    public o getFrameMetricsCollector() {
        return this.frameMetricsCollector;
    }

    public String getNativeSdkName() {
        return this.nativeSdkName;
    }

    public int getNdkHandlerStrategy() {
        return this.ndkHandlerStrategy.getValue();
    }

    public long getStartupCrashDurationThresholdMillis() {
        return 2000;
    }

    public long getStartupCrashFlushTimeoutMillis() {
        return this.startupCrashFlushTimeoutMillis;
    }

    public boolean isAnrEnabled() {
        return this.anrEnabled;
    }

    public boolean isAnrReportInDebug() {
        return this.anrReportInDebug;
    }

    public boolean isAttachAnrThreadDump() {
        return this.attachAnrThreadDump;
    }

    public boolean isAttachScreenshot() {
        return this.attachScreenshot;
    }

    public boolean isAttachViewHierarchy() {
        return this.attachViewHierarchy;
    }

    public boolean isCollectAdditionalContext() {
        return this.collectAdditionalContext;
    }

    public boolean isEnableActivityLifecycleBreadcrumbs() {
        return this.enableActivityLifecycleBreadcrumbs;
    }

    public boolean isEnableActivityLifecycleTracingAutoFinish() {
        return this.enableActivityLifecycleTracingAutoFinish;
    }

    public boolean isEnableAppComponentBreadcrumbs() {
        return this.enableAppComponentBreadcrumbs;
    }

    public boolean isEnableAppLifecycleBreadcrumbs() {
        return this.enableAppLifecycleBreadcrumbs;
    }

    public boolean isEnableAutoActivityLifecycleTracing() {
        return this.enableAutoActivityLifecycleTracing;
    }

    public boolean isEnableAutoTraceIdGeneration() {
        return this.enableAutoTraceIdGeneration;
    }

    public boolean isEnableFramesTracking() {
        return this.enableFramesTracking;
    }

    public boolean isEnableNdk() {
        return this.enableNdk;
    }

    public boolean isEnableNetworkEventBreadcrumbs() {
        return this.enableNetworkEventBreadcrumbs;
    }

    public boolean isEnablePerformanceV2() {
        return this.enablePerformanceV2;
    }

    public boolean isEnableRootCheck() {
        return this.enableRootCheck;
    }

    public boolean isEnableScopeSync() {
        return this.enableScopeSync;
    }

    public boolean isEnableSystemEventBreadcrumbs() {
        return this.enableSystemEventBreadcrumbs;
    }

    public boolean isReportHistoricalAnrs() {
        return this.reportHistoricalAnrs;
    }

    public void setAnrEnabled(boolean z9) {
        this.anrEnabled = z9;
    }

    public void setAnrReportInDebug(boolean z9) {
        this.anrReportInDebug = z9;
    }

    public void setAnrTimeoutIntervalMillis(long j) {
        this.anrTimeoutIntervalMillis = j;
    }

    public void setAttachAnrThreadDump(boolean z9) {
        this.attachAnrThreadDump = z9;
    }

    public void setAttachScreenshot(boolean z9) {
        this.attachScreenshot = z9;
    }

    public void setAttachViewHierarchy(boolean z9) {
        this.attachViewHierarchy = z9;
    }

    public void setBeforeScreenshotCaptureCallback(V v9) {
    }

    public void setBeforeViewHierarchyCaptureCallback(V v9) {
    }

    public void setCollectAdditionalContext(boolean z9) {
        this.collectAdditionalContext = z9;
    }

    public void setDebugImagesLoader(K k2) {
        if (k2 == null) {
            k2 = C1176q.f18599c;
        }
        this.debugImagesLoader = k2;
    }

    public void setEnableActivityLifecycleBreadcrumbs(boolean z9) {
        this.enableActivityLifecycleBreadcrumbs = z9;
    }

    public void setEnableActivityLifecycleTracingAutoFinish(boolean z9) {
        this.enableActivityLifecycleTracingAutoFinish = z9;
    }

    public void setEnableAppComponentBreadcrumbs(boolean z9) {
        this.enableAppComponentBreadcrumbs = z9;
    }

    public void setEnableAppLifecycleBreadcrumbs(boolean z9) {
        this.enableAppLifecycleBreadcrumbs = z9;
    }

    public void setEnableAutoActivityLifecycleTracing(boolean z9) {
        this.enableAutoActivityLifecycleTracing = z9;
    }

    public void setEnableAutoTraceIdGeneration(boolean z9) {
        this.enableAutoTraceIdGeneration = z9;
    }

    public void setEnableFramesTracking(boolean z9) {
        this.enableFramesTracking = z9;
    }

    public void setEnableNdk(boolean z9) {
        this.enableNdk = z9;
    }

    public void setEnableNetworkEventBreadcrumbs(boolean z9) {
        this.enableNetworkEventBreadcrumbs = z9;
    }

    public void setEnablePerformanceV2(boolean z9) {
        this.enablePerformanceV2 = z9;
    }

    public void setEnableRootCheck(boolean z9) {
        this.enableRootCheck = z9;
    }

    public void setEnableScopeSync(boolean z9) {
        this.enableScopeSync = z9;
    }

    public void setEnableSystemEventBreadcrumbs(boolean z9) {
        this.enableSystemEventBreadcrumbs = z9;
    }

    public void setFrameMetricsCollector(o oVar) {
        this.frameMetricsCollector = oVar;
    }

    public void setNativeHandlerStrategy(N n5) {
        this.ndkHandlerStrategy = n5;
    }

    public void setNativeSdkName(String str) {
        this.nativeSdkName = str;
    }

    public void setReportHistoricalAnrs(boolean z9) {
        this.reportHistoricalAnrs = z9;
    }

    public void setStartupCrashFlushTimeoutMillis(long j) {
        this.startupCrashFlushTimeoutMillis = j;
    }
}
