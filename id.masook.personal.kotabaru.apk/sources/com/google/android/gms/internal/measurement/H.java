package com.google.android.gms.internal.measurement;

import S2.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;

public final class H extends a implements J {
    public final void beginAdUnitExposure(String str, long j) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeLong(j);
        P(g5, 23);
    }

    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        C0636y.b(g5, bundle);
        P(g5, 9);
    }

    public final void endAdUnitExposure(String str, long j) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeLong(j);
        P(g5, 24);
    }

    public final void generateEventId(L l5) {
        Parcel g5 = g();
        C0636y.c(g5, l5);
        P(g5, 22);
    }

    public final void getCachedAppInstanceId(L l5) {
        Parcel g5 = g();
        C0636y.c(g5, l5);
        P(g5, 19);
    }

    public final void getConditionalUserProperties(String str, String str2, L l5) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        C0636y.c(g5, l5);
        P(g5, 10);
    }

    public final void getCurrentScreenClass(L l5) {
        Parcel g5 = g();
        C0636y.c(g5, l5);
        P(g5, 17);
    }

    public final void getCurrentScreenName(L l5) {
        Parcel g5 = g();
        C0636y.c(g5, l5);
        P(g5, 16);
    }

    public final void getGmpAppId(L l5) {
        Parcel g5 = g();
        C0636y.c(g5, l5);
        P(g5, 21);
    }

    public final void getMaxUserProperties(String str, L l5) {
        Parcel g5 = g();
        g5.writeString(str);
        C0636y.c(g5, l5);
        P(g5, 6);
    }

    public final void getUserProperties(String str, String str2, boolean z9, L l5) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        ClassLoader classLoader = C0636y.f13726a;
        g5.writeInt(z9 ? 1 : 0);
        C0636y.c(g5, l5);
        P(g5, 5);
    }

    public final void initialize(P2.a aVar, U u9, long j) {
        Parcel g5 = g();
        C0636y.c(g5, aVar);
        C0636y.b(g5, u9);
        g5.writeLong(j);
        P(g5, 1);
    }

    public final void logEvent(String str, String str2, Bundle bundle, boolean z9, boolean z10, long j) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        C0636y.b(g5, bundle);
        g5.writeInt(1);
        g5.writeInt(1);
        g5.writeLong(j);
        P(g5, 2);
    }

    public final void logHealthData(int i6, String str, P2.a aVar, P2.a aVar2, P2.a aVar3) {
        Parcel g5 = g();
        g5.writeInt(5);
        g5.writeString("Error with data collection. Data lost.");
        C0636y.c(g5, aVar);
        C0636y.c(g5, aVar2);
        C0636y.c(g5, aVar3);
        P(g5, 33);
    }

    public final void onActivityCreatedByScionActivityInfo(W w7, Bundle bundle, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        C0636y.b(g5, bundle);
        g5.writeLong(j);
        P(g5, 53);
    }

    public final void onActivityDestroyedByScionActivityInfo(W w7, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        g5.writeLong(j);
        P(g5, 54);
    }

    public final void onActivityPausedByScionActivityInfo(W w7, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        g5.writeLong(j);
        P(g5, 55);
    }

    public final void onActivityResumedByScionActivityInfo(W w7, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        g5.writeLong(j);
        P(g5, 56);
    }

    public final void onActivitySaveInstanceStateByScionActivityInfo(W w7, L l5, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        C0636y.c(g5, l5);
        g5.writeLong(j);
        P(g5, 57);
    }

    public final void onActivityStartedByScionActivityInfo(W w7, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        g5.writeLong(j);
        P(g5, 51);
    }

    public final void onActivityStoppedByScionActivityInfo(W w7, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        g5.writeLong(j);
        P(g5, 52);
    }

    public final void registerOnMeasurementEventListener(Q q5) {
        Parcel g5 = g();
        C0636y.c(g5, q5);
        P(g5, 35);
    }

    public final void retrieveAndUploadBatches(N n5) {
        Parcel g5 = g();
        C0636y.c(g5, n5);
        P(g5, 58);
    }

    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel g5 = g();
        C0636y.b(g5, bundle);
        g5.writeLong(j);
        P(g5, 8);
    }

    public final void setCurrentScreenByScionActivityInfo(W w7, String str, String str2, long j) {
        Parcel g5 = g();
        C0636y.b(g5, w7);
        g5.writeString(str);
        g5.writeString(str2);
        g5.writeLong(j);
        P(g5, 50);
    }

    public final void setDataCollectionEnabled(boolean z9) {
        throw null;
    }

    public final void setSgtmDebugInfo(Intent intent) {
        Parcel g5 = g();
        C0636y.b(g5, intent);
        P(g5, 48);
    }

    public final void setUserProperty(String str, String str2, P2.a aVar, boolean z9, long j) {
        Parcel g5 = g();
        g5.writeString("fcm");
        g5.writeString("_ln");
        C0636y.c(g5, aVar);
        g5.writeInt(1);
        g5.writeLong(j);
        P(g5, 4);
    }
}
