package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import b3.C0403z;
import io.sentry.A2;
import io.sentry.C1227m0;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.android.core.internal.gestures.b;
import io.sentry.android.core.internal.gestures.g;
import java.io.Closeable;

public final class UserInteractionIntegration implements C1227m0, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final Application f18363a;

    /* renamed from: b  reason: collision with root package name */
    public C1255t1 f18364b;

    /* renamed from: c  reason: collision with root package name */
    public SentryAndroidOptions f18365c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f18366d = C0403z.d(this.f18365c, "androidx.core.view.GestureDetectorCompat");

    /* renamed from: e  reason: collision with root package name */
    public final boolean f18367e = C0403z.d(this.f18365c, "androidx.lifecycle.Lifecycle");

    public UserInteractionIntegration(Application application, C0403z zVar) {
        this.f18363a = application;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: android.view.Window$Callback} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: android.view.Window$Callback} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: android.view.Window$Callback} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.app.Activity r6) {
        /*
            r5 = this;
            android.view.Window r0 = r6.getWindow()
            if (r0 != 0) goto L_0x0019
            io.sentry.android.core.SentryAndroidOptions r6 = r5.f18365c
            if (r6 == 0) goto L_0x0018
            io.sentry.ILogger r6 = r6.getLogger()
            io.sentry.S1 r0 = io.sentry.S1.INFO
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Window was null in startTracking"
            r6.h(r0, r2, r1)
        L_0x0018:
            return
        L_0x0019:
            io.sentry.t1 r1 = r5.f18364b
            if (r1 == 0) goto L_0x0044
            io.sentry.android.core.SentryAndroidOptions r1 = r5.f18365c
            if (r1 == 0) goto L_0x0044
            android.view.Window$Callback r1 = r0.getCallback()
            if (r1 != 0) goto L_0x002c
            io.sentry.android.core.internal.gestures.b r1 = new io.sentry.android.core.internal.gestures.b
            r1.<init>()
        L_0x002c:
            boolean r2 = r1 instanceof io.sentry.android.core.internal.gestures.g
            if (r2 == 0) goto L_0x0031
            return
        L_0x0031:
            io.sentry.android.core.internal.gestures.f r2 = new io.sentry.android.core.internal.gestures.f
            io.sentry.t1 r3 = r5.f18364b
            io.sentry.android.core.SentryAndroidOptions r4 = r5.f18365c
            r2.<init>(r6, r3, r4)
            io.sentry.android.core.internal.gestures.g r3 = new io.sentry.android.core.internal.gestures.g
            io.sentry.android.core.SentryAndroidOptions r4 = r5.f18365c
            r3.<init>(r1, r6, r2, r4)
            r0.setCallback(r3)
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.UserInteractionIntegration.a(android.app.Activity):void");
    }

    public final void close() {
        this.f18363a.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f18365c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().h(S1.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(io.sentry.m2 r8) {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            io.sentry.t1 r2 = io.sentry.C1255t1.f19396a
            boolean r3 = r8 instanceof io.sentry.android.core.SentryAndroidOptions
            r4 = 0
            if (r3 == 0) goto L_0x000d
            r3 = r8
            io.sentry.android.core.SentryAndroidOptions r3 = (io.sentry.android.core.SentryAndroidOptions) r3
            goto L_0x000e
        L_0x000d:
            r3 = r4
        L_0x000e:
            java.lang.String r5 = "SentryAndroidOptions is required"
            k4.u0.y(r3, r5)
            r7.f18365c = r3
            r7.f18364b = r2
            boolean r2 = r3.isEnableUserInteractionBreadcrumbs()
            if (r2 != 0) goto L_0x0028
            io.sentry.android.core.SentryAndroidOptions r2 = r7.f18365c
            boolean r2 = r2.isEnableUserInteractionTracing()
            if (r2 == 0) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            r2 = 0
            goto L_0x0029
        L_0x0028:
            r2 = 1
        L_0x0029:
            io.sentry.android.core.SentryAndroidOptions r3 = r7.f18365c
            io.sentry.ILogger r3 = r3.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.DEBUG
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r6
            java.lang.String r6 = "UserInteractionIntegration enabled: %s"
            r3.h(r5, r6, r0)
            if (r2 == 0) goto L_0x0090
            boolean r0 = r7.f18366d
            if (r0 == 0) goto L_0x0083
            android.app.Application r8 = r7.f18363a
            r8.registerActivityLifecycleCallbacks(r7)
            io.sentry.android.core.SentryAndroidOptions r8 = r7.f18365c
            io.sentry.ILogger r8 = r8.getLogger()
            java.lang.String r0 = "UserInteractionIntegration installed."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r8.h(r5, r0, r1)
            java.lang.String r8 = "UserInteraction"
            com.google.android.gms.internal.measurement.C0540e2.d(r8)
            boolean r8 = r7.f18367e
            if (r8 == 0) goto L_0x0090
            io.sentry.android.core.D r8 = io.sentry.android.core.D.f18265b
            java.lang.Object r8 = r8.f18266a
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8
            if (r8 == 0) goto L_0x006e
            java.lang.Object r8 = r8.get()
            r4 = r8
            android.app.Activity r4 = (android.app.Activity) r4
        L_0x006e:
            boolean r8 = r4 instanceof androidx.lifecycle.C0322v
            if (r8 == 0) goto L_0x0090
            r8 = r4
            androidx.lifecycle.v r8 = (androidx.lifecycle.C0322v) r8
            androidx.lifecycle.x r8 = r8.h()
            androidx.lifecycle.o r8 = r8.f7642d
            androidx.lifecycle.o r0 = androidx.lifecycle.C0316o.f7630e
            if (r8 != r0) goto L_0x0090
            r7.a(r4)
            goto L_0x0090
        L_0x0083:
            io.sentry.ILogger r8 = r8.getLogger()
            io.sentry.S1 r0 = io.sentry.S1.INFO
            java.lang.String r2 = "androidx.core is not available, UserInteractionIntegration won't be installed"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r8.h(r0, r2, r1)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.UserInteractionIntegration.o(io.sentry.m2):void");
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityPaused(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f18365c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().h(S1.INFO, "Window was null in stopTracking", new Object[0]);
                return;
            }
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof g) {
            g gVar = (g) callback;
            gVar.f18475c.e(A2.CANCELLED);
            Window.Callback callback2 = gVar.f18474b;
            if (callback2 instanceof b) {
                window.setCallback((Window.Callback) null);
            } else {
                window.setCallback(callback2);
            }
        }
    }

    public final void onActivityResumed(Activity activity) {
        a(activity);
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }
}
