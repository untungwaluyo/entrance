package com.google.android.gms.measurement;

import I2.D;
import Z2.a;
import Z2.b;
import Z2.c;
import android.os.Bundle;
import b3.C0389s0;
import b3.F0;
import b3.S0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Deprecated
public class AppMeasurement {

    /* renamed from: b  reason: collision with root package name */
    public static volatile AppMeasurement f13753b;

    /* renamed from: a  reason: collision with root package name */
    public final c f13754a;

    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;
    }

    public AppMeasurement(C0389s0 s0Var) {
        this.f13754a = new a(s0Var);
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.measurement.AppMeasurement getInstance(android.content.Context r13) {
        /*
            r0 = 1
            r1 = 0
            r2 = 2
            com.google.android.gms.measurement.AppMeasurement r3 = f13753b
            if (r3 != 0) goto L_0x005a
            java.lang.Class<com.google.android.gms.measurement.AppMeasurement> r3 = com.google.android.gms.measurement.AppMeasurement.class
            monitor-enter(r3)
            com.google.android.gms.measurement.AppMeasurement r4 = f13753b     // Catch:{ all -> 0x002e }
            if (r4 != 0) goto L_0x0056
            r4 = 0
            java.lang.Class<com.google.firebase.analytics.FirebaseAnalytics> r5 = com.google.firebase.analytics.FirebaseAnalytics.class
            java.lang.String r6 = "getScionFrontendApiImplementation"
            java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch:{  }
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r7[r1] = r8     // Catch:{  }
            java.lang.Class<android.os.Bundle> r8 = android.os.Bundle.class
            r7[r0] = r8     // Catch:{  }
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r6, r7)     // Catch:{  }
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{  }
            r2[r1] = r13     // Catch:{  }
            r2[r0] = r4     // Catch:{  }
            java.lang.Object r0 = r5.invoke(r4, r2)     // Catch:{  }
            b3.S0 r0 = (b3.S0) r0     // Catch:{  }
            goto L_0x0034
        L_0x002e:
            r13 = move-exception
            goto L_0x0058
        L_0x0030:
            r0 = r4
            goto L_0x0034
        L_0x0032:
            goto L_0x0030
        L_0x0034:
            if (r0 == 0) goto L_0x003e
            com.google.android.gms.measurement.AppMeasurement r13 = new com.google.android.gms.measurement.AppMeasurement     // Catch:{ all -> 0x002e }
            r13.<init>((b3.S0) r0)     // Catch:{ all -> 0x002e }
            f13753b = r13     // Catch:{ all -> 0x002e }
            goto L_0x0056
        L_0x003e:
            com.google.android.gms.internal.measurement.U r0 = new com.google.android.gms.internal.measurement.U     // Catch:{ all -> 0x002e }
            r8 = 0
            r10 = 1
            r11 = 0
            r12 = 0
            r6 = 0
            r5 = r0
            r5.<init>(r6, r8, r10, r11, r12)     // Catch:{ all -> 0x002e }
            b3.s0 r13 = b3.C0389s0.r(r13, r0, r4)     // Catch:{ all -> 0x002e }
            com.google.android.gms.measurement.AppMeasurement r0 = new com.google.android.gms.measurement.AppMeasurement     // Catch:{ all -> 0x002e }
            r0.<init>((b3.C0389s0) r13)     // Catch:{ all -> 0x002e }
            f13753b = r0     // Catch:{ all -> 0x002e }
        L_0x0056:
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            goto L_0x005a
        L_0x0058:
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            throw r13
        L_0x005a:
            com.google.android.gms.measurement.AppMeasurement r13 = f13753b
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.AppMeasurement.getInstance(android.content.Context):com.google.android.gms.measurement.AppMeasurement");
    }

    public void beginAdUnitExposure(String str) {
        this.f13754a.n(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f13754a.d(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.f13754a.k(str);
    }

    public long generateEventId() {
        return this.f13754a.c();
    }

    public String getAppInstanceId() {
        return this.f13754a.j();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty, java.lang.Object] */
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        int i6;
        List<Bundle> g5 = this.f13754a.g(str, str2);
        if (g5 == null) {
            i6 = 0;
        } else {
            i6 = g5.size();
        }
        ArrayList arrayList = new ArrayList(i6);
        for (Bundle bundle : g5) {
            ? obj = new Object();
            D.g(bundle);
            Class<String> cls = String.class;
            obj.mAppId = (String) F0.e(bundle, "app_id", cls, (Object) null);
            obj.mOrigin = (String) F0.e(bundle, "origin", cls, (Object) null);
            obj.mName = (String) F0.e(bundle, "name", cls, (Object) null);
            obj.mValue = F0.e(bundle, "value", Object.class, (Object) null);
            obj.mTriggerEventName = (String) F0.e(bundle, "trigger_event_name", cls, (Object) null);
            Class<Long> cls2 = Long.class;
            obj.mTriggerTimeout = ((Long) F0.e(bundle, "trigger_timeout", cls2, 0L)).longValue();
            obj.mTimedOutEventName = (String) F0.e(bundle, "timed_out_event_name", cls, (Object) null);
            Class<Bundle> cls3 = Bundle.class;
            obj.mTimedOutEventParams = (Bundle) F0.e(bundle, "timed_out_event_params", cls3, (Object) null);
            obj.mTriggeredEventName = (String) F0.e(bundle, "triggered_event_name", cls, (Object) null);
            obj.mTriggeredEventParams = (Bundle) F0.e(bundle, "triggered_event_params", cls3, (Object) null);
            obj.mTimeToLive = ((Long) F0.e(bundle, "time_to_live", cls2, 0L)).longValue();
            obj.mExpiredEventName = (String) F0.e(bundle, "expired_event_name", cls, (Object) null);
            obj.mExpiredEventParams = (Bundle) F0.e(bundle, "expired_event_params", cls3, (Object) null);
            obj.mActive = ((Boolean) F0.e(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            obj.mCreationTimestamp = ((Long) F0.e(bundle, "creation_timestamp", cls2, 0L)).longValue();
            obj.mTriggeredTimestamp = ((Long) F0.e(bundle, "triggered_timestamp", cls2, 0L)).longValue();
            arrayList.add(obj);
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.f13754a.f();
    }

    public String getCurrentScreenName() {
        return this.f13754a.e();
    }

    public String getGmpAppId() {
        return this.f13754a.l();
    }

    public int getMaxUserProperties(String str) {
        return this.f13754a.i(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z9) {
        return this.f13754a.m(str, str2, z9);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f13754a.b(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        D.g(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            F0.c(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        this.f13754a.h(bundle);
    }

    public AppMeasurement(S0 s02) {
        this.f13754a = new b(s02);
    }
}
