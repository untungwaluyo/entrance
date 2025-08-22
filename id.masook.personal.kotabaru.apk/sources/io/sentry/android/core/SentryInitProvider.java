package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import io.sentry.C1267x1;

public final class SentryInitProvider extends H {
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (!SentryInitProvider.class.getName().equals(providerInfo.authority)) {
            super.attachInfo(context, providerInfo);
            return;
        }
        throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
    }

    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [java.lang.Object, io.sentry.G0] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onCreate() {
        /*
            r10 = this;
            io.sentry.android.core.q r0 = new io.sentry.android.core.q
            r1 = 3
            r0.<init>(r1)
            android.content.Context r1 = r10.getContext()
            r2 = 0
            if (r1 != 0) goto L_0x0017
            io.sentry.S1 r1 = io.sentry.S1.FATAL
            java.lang.String r3 = "App. Context from ContentProvider is null"
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r0.h(r1, r3, r4)
            return r2
        L_0x0017:
            r3 = 1
            io.sentry.util.d r4 = io.sentry.android.core.C.f18259a     // Catch:{ all -> 0x0040 }
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0040 }
            r5 = 33
            if (r4 < r5) goto L_0x0029
            F2.h r4 = io.sentry.android.core.C.f18263e     // Catch:{ all -> 0x0040 }
            java.lang.Object r4 = r4.c(r1)     // Catch:{ all -> 0x0040 }
            android.content.pm.ApplicationInfo r4 = (android.content.pm.ApplicationInfo) r4     // Catch:{ all -> 0x0040 }
            goto L_0x0031
        L_0x0029:
            F2.h r4 = io.sentry.android.core.C.f18264f     // Catch:{ all -> 0x0040 }
            java.lang.Object r4 = r4.c(r1)     // Catch:{ all -> 0x0040 }
            android.content.pm.ApplicationInfo r4 = (android.content.pm.ApplicationInfo) r4     // Catch:{ all -> 0x0040 }
        L_0x0031:
            if (r4 == 0) goto L_0x0036
            android.os.Bundle r4 = r4.metaData     // Catch:{ all -> 0x0040 }
            goto L_0x0037
        L_0x0036:
            r4 = 0
        L_0x0037:
            if (r4 == 0) goto L_0x0048
            java.lang.String r5 = "io.sentry.auto-init"
            boolean r4 = io.sentry.android.core.C1179u.b(r4, r0, r5, r3)     // Catch:{ all -> 0x0040 }
            goto L_0x0049
        L_0x0040:
            r4 = move-exception
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r6 = "Failed to read auto-init from android manifest metadata."
            r0.q(r5, r6, r4)
        L_0x0048:
            r4 = 1
        L_0x0049:
            if (r4 == 0) goto L_0x0144
            io.sentry.util.d r4 = io.sentry.android.core.C.f18259a
            java.lang.String r4 = r1.getPackageName()
            java.lang.String r5 = ".test"
            boolean r4 = r4.endsWith(r5)
            if (r4 == 0) goto L_0x0092
            java.lang.String r4 = "activity"
            java.lang.Object r4 = r1.getSystemService(r4)     // Catch:{ all -> 0x0091 }
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch:{ all -> 0x0091 }
            java.util.List r4 = r4.getAppTasks()     // Catch:{ all -> 0x0091 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x0091 }
        L_0x0069:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x0091 }
            if (r5 == 0) goto L_0x0092
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x0091 }
            android.app.ActivityManager$AppTask r5 = (android.app.ActivityManager.AppTask) r5     // Catch:{ all -> 0x0091 }
            android.app.ActivityManager$RecentTaskInfo r5 = r5.getTaskInfo()     // Catch:{ all -> 0x0091 }
            android.content.Intent r5 = r5.baseIntent     // Catch:{ all -> 0x0091 }
            android.content.ComponentName r5 = r5.getComponent()     // Catch:{ all -> 0x0091 }
            if (r5 == 0) goto L_0x0069
            java.lang.String r5 = r5.getClassName()     // Catch:{ all -> 0x0091 }
            java.lang.String r6 = "androidx.compose.ui.tooling.PreviewActivity"
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x0091 }
            if (r5 == 0) goto L_0x0069
            r4 = 1
            goto L_0x0093
        L_0x0091:
        L_0x0092:
            r4 = 0
        L_0x0093:
            if (r4 != 0) goto L_0x0144
            X0.l r4 = new X0.l
            r5 = 13
            r4.<init>(r5)
            java.lang.String r5 = "Failed to initialize Sentry's SDK"
            java.lang.String r6 = "Fatal error during SentryAndroid.init(...)"
            io.sentry.util.a r7 = io.sentry.android.core.T.f18362b     // Catch:{ IllegalAccessException -> 0x0116, InstantiationException -> 0x0114, NoSuchMethodException -> 0x0112, InvocationTargetException -> 0x0110 }
            io.sentry.q r7 = r7.a()     // Catch:{ IllegalAccessException -> 0x0116, InstantiationException -> 0x0114, NoSuchMethodException -> 0x0112, InvocationTargetException -> 0x0110 }
            io.sentry.G0 r8 = new io.sentry.G0     // Catch:{ all -> 0x00e8 }
            r8.<init>()     // Catch:{ all -> 0x00e8 }
            I4.g r9 = new I4.g     // Catch:{ all -> 0x00e8 }
            r9.<init>((io.sentry.android.core.C1176q) r0, (android.content.Context) r1, (X0.l) r4)     // Catch:{ all -> 0x00e8 }
            io.sentry.C1267x1.c(r8, r9)     // Catch:{ all -> 0x00e8 }
            io.sentry.X r1 = io.sentry.C1267x1.b()     // Catch:{ all -> 0x00e8 }
            io.sentry.util.d r4 = io.sentry.android.core.C.f18259a     // Catch:{ all -> 0x00e8 }
            java.lang.Object r4 = r4.a()     // Catch:{ all -> 0x00e8 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x00e8 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x00e8 }
            if (r4 == 0) goto L_0x00f5
            io.sentry.m2 r4 = r1.h()     // Catch:{ all -> 0x00e8 }
            boolean r4 = r4.isEnableAutoSessionTracking()     // Catch:{ all -> 0x00e8 }
            if (r4 == 0) goto L_0x00ea
            java.util.concurrent.atomic.AtomicBoolean r4 = new java.util.concurrent.atomic.AtomicBoolean     // Catch:{ all -> 0x00e8 }
            r4.<init>(r2)     // Catch:{ all -> 0x00e8 }
            C0.a r2 = new C0.a     // Catch:{ all -> 0x00e8 }
            r8 = 21
            r2.<init>(r4, r8)     // Catch:{ all -> 0x00e8 }
            r1.H(r2)     // Catch:{ all -> 0x00e8 }
            boolean r2 = r4.get()     // Catch:{ all -> 0x00e8 }
            if (r2 != 0) goto L_0x00ea
            r1.e()     // Catch:{ all -> 0x00e8 }
            goto L_0x00ea
        L_0x00e8:
            r1 = move-exception
            goto L_0x0107
        L_0x00ea:
            io.sentry.m2 r1 = r1.h()     // Catch:{ all -> 0x00e8 }
            io.sentry.g1 r1 = r1.getReplayController()     // Catch:{ all -> 0x00e8 }
            r1.n()     // Catch:{ all -> 0x00e8 }
        L_0x00f5:
            r7.close()     // Catch:{ IllegalAccessException -> 0x0116, InstantiationException -> 0x0114, NoSuchMethodException -> 0x0112, InvocationTargetException -> 0x0110 }
            io.sentry.Q1 r0 = io.sentry.Q1.c()
            r0.getClass()
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f18144a
            java.lang.String r1 = "AutoInit"
            r0.add(r1)
            goto L_0x0144
        L_0x0107:
            r7.close()     // Catch:{ all -> 0x010b }
            goto L_0x010f
        L_0x010b:
            r2 = move-exception
            r1.addSuppressed(r2)     // Catch:{ IllegalAccessException -> 0x0116, InstantiationException -> 0x0114, NoSuchMethodException -> 0x0112, InvocationTargetException -> 0x0110 }
        L_0x010f:
            throw r1     // Catch:{ IllegalAccessException -> 0x0116, InstantiationException -> 0x0114, NoSuchMethodException -> 0x0112, InvocationTargetException -> 0x0110 }
        L_0x0110:
            r1 = move-exception
            goto L_0x0118
        L_0x0112:
            r1 = move-exception
            goto L_0x0123
        L_0x0114:
            r1 = move-exception
            goto L_0x012e
        L_0x0116:
            r1 = move-exception
            goto L_0x0139
        L_0x0118:
            io.sentry.S1 r2 = io.sentry.S1.FATAL
            r0.q(r2, r6, r1)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5, r1)
            throw r0
        L_0x0123:
            io.sentry.S1 r2 = io.sentry.S1.FATAL
            r0.q(r2, r6, r1)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5, r1)
            throw r0
        L_0x012e:
            io.sentry.S1 r2 = io.sentry.S1.FATAL
            r0.q(r2, r6, r1)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5, r1)
            throw r0
        L_0x0139:
            io.sentry.S1 r2 = io.sentry.S1.FATAL
            r0.q(r2, r6, r1)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5, r1)
            throw r0
        L_0x0144:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.SentryInitProvider.onCreate():boolean");
    }

    public final void shutdown() {
        C1267x1.a();
    }
}
