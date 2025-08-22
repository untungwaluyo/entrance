package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;

public abstract class F {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f13225a;

    /* renamed from: b  reason: collision with root package name */
    public static final Method f13226b;

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032  */
    static {
        /*
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 6
            java.lang.String r3 = "JobSchedulerCompat"
            r4 = 0
            r5 = 24
            if (r1 < r5) goto L_0x002b
            java.lang.Class<android.app.job.JobScheduler> r1 = android.app.job.JobScheduler.class
            java.lang.String r6 = "scheduleAsPackage"
            r7 = 4
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ NoSuchMethodException -> 0x0028 }
            java.lang.Class<android.app.job.JobInfo> r8 = android.app.job.JobInfo.class
            r7[r0] = r8     // Catch:{ NoSuchMethodException -> 0x0028 }
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9 = 1
            r7[r9] = r8     // Catch:{ NoSuchMethodException -> 0x0028 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ NoSuchMethodException -> 0x0028 }
            r10 = 2
            r7[r10] = r9     // Catch:{ NoSuchMethodException -> 0x0028 }
            r9 = 3
            r7[r9] = r8     // Catch:{ NoSuchMethodException -> 0x0028 }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r6, r7)     // Catch:{ NoSuchMethodException -> 0x0028 }
            goto L_0x002c
        L_0x0028:
            android.util.Log.isLoggable(r3, r2)
        L_0x002b:
            r1 = r4
        L_0x002c:
            f13225a = r1
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r5) goto L_0x0040
            java.lang.Class<android.os.UserHandle> r1 = android.os.UserHandle.class
            java.lang.String r5 = "myUserId"
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch:{ NoSuchMethodException -> 0x003d }
            java.lang.reflect.Method r4 = r1.getDeclaredMethod(r5, r0)     // Catch:{ NoSuchMethodException -> 0x003d }
            goto L_0x0040
        L_0x003d:
            android.util.Log.isLoggable(r3, r2)
        L_0x0040:
            f13226b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F.<clinit>():void");
    }
}
