package com.google.android.gms.internal.measurement;

import P2.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

public interface J extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(L l5);

    void getAppInstanceId(L l5);

    void getCachedAppInstanceId(L l5);

    void getConditionalUserProperties(String str, String str2, L l5);

    void getCurrentScreenClass(L l5);

    void getCurrentScreenName(L l5);

    void getGmpAppId(L l5);

    void getMaxUserProperties(String str, L l5);

    void getSessionId(L l5);

    void getTestFlag(L l5, int i6);

    void getUserProperties(String str, String str2, boolean z9, L l5);

    void initForTests(Map map);

    void initialize(a aVar, U u9, long j);

    void isDataCollectionEnabled(L l5);

    void logEvent(String str, String str2, Bundle bundle, boolean z9, boolean z10, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, L l5, long j);

    void logHealthData(int i6, String str, a aVar, a aVar2, a aVar3);

    void onActivityCreated(a aVar, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(W w7, Bundle bundle, long j);

    void onActivityDestroyed(a aVar, long j);

    void onActivityDestroyedByScionActivityInfo(W w7, long j);

    void onActivityPaused(a aVar, long j);

    void onActivityPausedByScionActivityInfo(W w7, long j);

    void onActivityResumed(a aVar, long j);

    void onActivityResumedByScionActivityInfo(W w7, long j);

    void onActivitySaveInstanceState(a aVar, L l5, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(W w7, L l5, long j);

    void onActivityStarted(a aVar, long j);

    void onActivityStartedByScionActivityInfo(W w7, long j);

    void onActivityStopped(a aVar, long j);

    void onActivityStoppedByScionActivityInfo(W w7, long j);

    void performAction(Bundle bundle, L l5, long j);

    void registerOnMeasurementEventListener(Q q5);

    void resetAnalyticsData(long j);

    void retrieveAndUploadBatches(N n5);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(a aVar, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(W w7, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z9);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(Q q5);

    void setInstanceIdProvider(T t2);

    void setMeasurementEnabled(boolean z9, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, a aVar, boolean z9, long j);

    void unregisterOnMeasurementEventListener(Q q5);
}
