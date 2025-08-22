package com.google.android.gms.internal.measurement;

import S3.a;
import S3.b;

public abstract class K1 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b f13266a = a.f5276a;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f13267b = new Object();

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0071, code lost:
        if ("com.google.android.gms".equals(r0.packageName) != false) goto L_0x0073;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(android.content.Context r5, android.net.Uri r6) {
        /*
            java.lang.String r0 = "com.google.android.gms.phenotype"
            java.lang.String r6 = r6.getAuthority()
            boolean r0 = r0.equals(r6)
            r1 = 0
            if (r0 != 0) goto L_0x0017
            java.lang.String r5 = java.lang.String.valueOf(r6)
            java.lang.String r6 = " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."
            r5.concat(r6)
            return r1
        L_0x0017:
            S3.b r6 = f13266a
            boolean r6 = r6.b()
            if (r6 == 0) goto L_0x002c
            S3.b r5 = f13266a
            java.lang.Object r5 = r5.a()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        L_0x002c:
            java.lang.Object r6 = f13267b
            monitor-enter(r6)
            S3.b r0 = f13266a     // Catch:{ all -> 0x0045 }
            boolean r0 = r0.b()     // Catch:{ all -> 0x0045 }
            if (r0 == 0) goto L_0x0047
            S3.b r5 = f13266a     // Catch:{ all -> 0x0045 }
            java.lang.Object r5 = r5.a()     // Catch:{ all -> 0x0045 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0045 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0045 }
            monitor-exit(r6)     // Catch:{ all -> 0x0045 }
            return r5
        L_0x0045:
            r5 = move-exception
            goto L_0x009d
        L_0x0047:
            java.lang.String r0 = "com.google.android.gms"
            java.lang.String r2 = r5.getPackageName()     // Catch:{ all -> 0x0045 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0045 }
            if (r0 != 0) goto L_0x0073
            android.content.pm.PackageManager r0 = r5.getPackageManager()     // Catch:{ all -> 0x0045 }
            java.lang.String r2 = "com.google.android.gms.phenotype"
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0045 }
            r4 = 29
            if (r3 >= r4) goto L_0x0061
            r3 = 0
            goto L_0x0063
        L_0x0061:
            r3 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x0063:
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r2, r3)     // Catch:{ all -> 0x0045 }
            if (r0 == 0) goto L_0x0084
            java.lang.String r2 = "com.google.android.gms"
            java.lang.String r0 = r0.packageName     // Catch:{ all -> 0x0045 }
            boolean r0 = r2.equals(r0)     // Catch:{ all -> 0x0045 }
            if (r0 == 0) goto L_0x0084
        L_0x0073:
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch:{ all -> 0x0045 }
            java.lang.String r0 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r0, r1)     // Catch:{ NameNotFoundException -> 0x0084 }
            int r5 = r5.flags     // Catch:{ all -> 0x0045 }
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L_0x0084
            r1 = 1
        L_0x0084:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0045 }
            S3.c r0 = new S3.c     // Catch:{ all -> 0x0045 }
            r0.<init>(r5)     // Catch:{ all -> 0x0045 }
            f13266a = r0     // Catch:{ all -> 0x0045 }
            monitor-exit(r6)     // Catch:{ all -> 0x0045 }
            S3.b r5 = f13266a
            java.lang.Object r5 = r5.a()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        L_0x009d:
            monitor-exit(r6)     // Catch:{ all -> 0x0045 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.K1.a(android.content.Context, android.net.Uri):boolean");
    }
}
