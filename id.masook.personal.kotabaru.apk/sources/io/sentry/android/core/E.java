package io.sentry.android.core;

import B2.a;
import I4.C0095i;
import android.content.Context;
import io.sentry.A;
import io.sentry.A1;
import io.sentry.F;
import io.sentry.S1;
import io.sentry.o2;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.C1243f;
import io.sentry.protocol.m;
import io.sentry.util.d;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class E implements A {

    /* renamed from: a  reason: collision with root package name */
    public final Context f18267a;

    /* renamed from: b  reason: collision with root package name */
    public final D f18268b;

    /* renamed from: c  reason: collision with root package name */
    public final SentryAndroidOptions f18269c;

    /* renamed from: d  reason: collision with root package name */
    public final Future f18270d;

    public E(Context context, D d9, SentryAndroidOptions sentryAndroidOptions) {
        new ReentrantLock();
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18267a = applicationContext != null ? applicationContext : context;
        this.f18268b = d9;
        u0.y(sentryAndroidOptions, "The options object is required.");
        this.f18269c = sentryAndroidOptions;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f18270d = newSingleThreadExecutor.submit(new C0095i(this, sentryAndroidOptions, 6));
        newSingleThreadExecutor.shutdown();
    }

    public final o2 a(o2 o2Var, F f9) {
        boolean f10 = f(o2Var, f9);
        if (f10) {
            d(o2Var, f9);
        }
        e(o2Var, false, f10);
        return o2Var;
    }

    public final io.sentry.protocol.A b(io.sentry.protocol.A a3, F f9) {
        boolean f10 = f(a3, f9);
        if (f10) {
            d(a3, f9);
        }
        e(a3, false, f10);
        return a3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.M1 c(io.sentry.M1 r11, io.sentry.F r12) {
        /*
            r10 = this;
            boolean r0 = r10.f(r11, r12)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0068
            r10.d(r11, r12)
            V1.c r3 = r11.f18122s
            if (r3 == 0) goto L_0x0012
            java.util.ArrayList r3 = r3.f5900a
            goto L_0x0013
        L_0x0012:
            r3 = r1
        L_0x0013:
            if (r3 == 0) goto L_0x0068
            boolean r12 = com.google.android.gms.internal.measurement.A1.q(r12)
            V1.c r3 = r11.f18122s
            if (r3 == 0) goto L_0x0020
            java.util.ArrayList r3 = r3.f5900a
            goto L_0x0021
        L_0x0020:
            r3 = r1
        L_0x0021:
            java.util.Iterator r3 = r3.iterator()
        L_0x0025:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0068
            java.lang.Object r4 = r3.next()
            io.sentry.protocol.z r4 = (io.sentry.protocol.z) r4
            io.sentry.android.core.internal.util.d r5 = io.sentry.android.core.internal.util.d.f18506a
            r5.getClass()
            java.lang.Long r5 = r4.f19294a
            if (r5 == 0) goto L_0x0050
            long r5 = r5.longValue()
            android.os.Looper r7 = android.os.Looper.getMainLooper()
            java.lang.Thread r7 = r7.getThread()
            long r7 = r7.getId()
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 != 0) goto L_0x0050
            r5 = 1
            goto L_0x0051
        L_0x0050:
            r5 = 0
        L_0x0051:
            java.lang.Boolean r6 = r4.f19299f
            if (r6 != 0) goto L_0x005b
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            r4.f19299f = r6
        L_0x005b:
            if (r12 != 0) goto L_0x0025
            java.lang.Boolean r6 = r4.f19301h
            if (r6 != 0) goto L_0x0025
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r4.f19301h = r5
            goto L_0x0025
        L_0x0068:
            r10.e(r11, r2, r0)
            V1.c r12 = r11.f18123t
            if (r12 != 0) goto L_0x0070
            goto L_0x0072
        L_0x0070:
            java.util.ArrayList r1 = r12.f5900a
        L_0x0072:
            if (r1 == 0) goto L_0x00b4
            int r12 = r1.size()
            if (r12 <= r2) goto L_0x00b4
            int r12 = r1.size()
            int r12 = r12 - r2
            java.lang.Object r12 = r1.get(r12)
            io.sentry.protocol.s r12 = (io.sentry.protocol.s) r12
            java.lang.String r0 = r12.f19244c
            java.lang.String r2 = "java.lang"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00b4
            io.sentry.protocol.y r12 = r12.f19246e
            if (r12 == 0) goto L_0x00b4
            java.util.List r12 = r12.f19290a
            if (r12 == 0) goto L_0x00b4
            java.util.Iterator r12 = r12.iterator()
        L_0x009b:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x00b4
            java.lang.Object r0 = r12.next()
            io.sentry.protocol.x r0 = (io.sentry.protocol.x) r0
            java.lang.String r0 = r0.f19274e
            java.lang.String r2 = "com.android.internal.os.RuntimeInit$MethodAndArgsCaller"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x009b
            java.util.Collections.reverse(r1)
        L_0x00b4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.E.c(io.sentry.M1, io.sentry.F):io.sentry.M1");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: io.sentry.protocol.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: io.sentry.protocol.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: io.sentry.protocol.a} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(io.sentry.A1 r12, io.sentry.F r13) {
        /*
            r11 = this;
            io.sentry.protocol.c r0 = r12.f17964b
            io.sentry.protocol.a r1 = r0.d()
            if (r1 != 0) goto L_0x000d
            io.sentry.protocol.a r1 = new io.sentry.protocol.a
            r1.<init>()
        L_0x000d:
            F2.h r2 = io.sentry.android.core.C.f18262d
            android.content.Context r3 = r11.f18267a
            java.lang.Object r2 = r2.c(r3)
            java.lang.String r2 = (java.lang.String) r2
            r1.f19120e = r2
            io.sentry.android.core.performance.f r2 = io.sentry.android.core.performance.f.d()
            io.sentry.android.core.SentryAndroidOptions r4 = r11.f18269c
            io.sentry.android.core.performance.g r2 = r2.c(r4)
            boolean r5 = r2.b()
            r6 = 0
            if (r5 == 0) goto L_0x0059
            boolean r5 = r2.b()
            if (r5 == 0) goto L_0x003d
            io.sentry.X1 r5 = new io.sentry.X1
            long r7 = r2.f18594b
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 * r9
            r5.<init>(r7)
            goto L_0x003e
        L_0x003d:
            r5 = r6
        L_0x003e:
            if (r5 != 0) goto L_0x0042
            r2 = r6
            goto L_0x0057
        L_0x0042:
            long r7 = r5.f18183a
            double r7 = (double) r7
            r9 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r7 = r7 / r9
            java.lang.Double r2 = java.lang.Double.valueOf(r7)
            long r7 = r2.longValue()
            java.util.Date r2 = k4.u0.g(r7)
        L_0x0057:
            r1.f19117b = r2
        L_0x0059:
            boolean r13 = com.google.android.gms.internal.measurement.A1.q(r13)
            if (r13 != 0) goto L_0x0075
            java.lang.Boolean r13 = r1.f19125k
            if (r13 != 0) goto L_0x0075
            io.sentry.android.core.B r13 = io.sentry.android.core.B.f18256c
            java.lang.Boolean r13 = r13.f18258b
            if (r13 == 0) goto L_0x0075
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ 1
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r1.f19125k = r13
        L_0x0075:
            io.sentry.ILogger r13 = r4.getLogger()
            io.sentry.android.core.D r2 = r11.f18268b
            r2.getClass()     // Catch:{ all -> 0x0098 }
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0098 }
            r7 = 33
            r8 = 4096(0x1000, float:5.74E-42)
            if (r5 < r7) goto L_0x009a
            android.content.pm.PackageManager r5 = r3.getPackageManager()     // Catch:{ all -> 0x0098 }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ all -> 0x0098 }
            long r7 = (long) r8     // Catch:{ all -> 0x0098 }
            android.content.pm.PackageManager$PackageInfoFlags r7 = android.content.pm.PackageManager.PackageInfoFlags.of(r7)     // Catch:{ all -> 0x0098 }
            android.content.pm.PackageInfo r13 = r5.getPackageInfo(r3, r7)     // Catch:{ all -> 0x0098 }
            goto L_0x00af
        L_0x0098:
            r3 = move-exception
            goto L_0x00a7
        L_0x009a:
            android.content.pm.PackageManager r5 = r3.getPackageManager()     // Catch:{ all -> 0x0098 }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ all -> 0x0098 }
            android.content.pm.PackageInfo r13 = r5.getPackageInfo(r3, r8)     // Catch:{ all -> 0x0098 }
            goto L_0x00af
        L_0x00a7:
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r7 = "Error getting package info."
            r13.q(r5, r7, r3)
            r13 = r6
        L_0x00af:
            if (r13 == 0) goto L_0x0131
            java.lang.String r3 = io.sentry.android.core.C.d(r13, r2)
            java.lang.String r5 = r12.f17973l
            if (r5 != 0) goto L_0x00bb
            r12.f17973l = r3
        L_0x00bb:
            java.util.concurrent.Future r12 = r11.f18270d     // Catch:{ all -> 0x00c5 }
            java.lang.Object r12 = r12.get()     // Catch:{ all -> 0x00c5 }
            io.sentry.android.core.G r12 = (io.sentry.android.core.G) r12     // Catch:{ all -> 0x00c5 }
            r6 = r12
            goto L_0x00d1
        L_0x00c5:
            r12 = move-exception
            io.sentry.ILogger r3 = r4.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r5 = "Failed to retrieve device info"
            r3.q(r4, r5, r12)
        L_0x00d1:
            java.lang.String r12 = r13.packageName
            r1.f19116a = r12
            java.lang.String r12 = r13.versionName
            r1.f19121f = r12
            java.lang.String r12 = io.sentry.android.core.C.d(r13, r2)
            r1.f19122g = r12
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            java.lang.String[] r2 = r13.requestedPermissions
            int[] r13 = r13.requestedPermissionsFlags
            if (r2 == 0) goto L_0x0115
            int r3 = r2.length
            if (r3 <= 0) goto L_0x0115
            if (r13 == 0) goto L_0x0115
            int r3 = r13.length
            if (r3 <= 0) goto L_0x0115
            r3 = 0
        L_0x00f3:
            int r4 = r2.length
            if (r3 >= r4) goto L_0x0115
            r4 = r2[r3]
            r5 = 46
            int r5 = r4.lastIndexOf(r5)
            int r5 = r5 + 1
            java.lang.String r4 = r4.substring(r5)
            r5 = r13[r3]
            r7 = 2
            r5 = r5 & r7
            if (r5 != r7) goto L_0x010d
            java.lang.String r5 = "granted"
            goto L_0x010f
        L_0x010d:
            java.lang.String r5 = "not_granted"
        L_0x010f:
            r12.put(r4, r5)
            int r3 = r3 + 1
            goto L_0x00f3
        L_0x0115:
            r1.f19123h = r12
            if (r6 == 0) goto L_0x0131
            J1.C r12 = r6.f18282f     // Catch:{ all -> 0x0131 }
            if (r12 == 0) goto L_0x0131
            boolean r13 = r12.f2956a     // Catch:{ all -> 0x0131 }
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)     // Catch:{ all -> 0x0131 }
            r1.f19126l = r13     // Catch:{ all -> 0x0131 }
            java.lang.Object r12 = r12.f2957b     // Catch:{ all -> 0x0131 }
            java.lang.String[] r12 = (java.lang.String[]) r12     // Catch:{ all -> 0x0131 }
            if (r12 == 0) goto L_0x0131
            java.util.List r12 = java.util.Arrays.asList(r12)     // Catch:{ all -> 0x0131 }
            r1.f19127m = r12     // Catch:{ all -> 0x0131 }
        L_0x0131:
            r0.l(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.E.d(io.sentry.A1, io.sentry.F):void");
    }

    /* JADX WARNING: type inference failed for: r0v9, types: [io.sentry.protocol.E, java.lang.Object] */
    public final void e(A1 a12, boolean z9, boolean z10) {
        String str;
        io.sentry.protocol.E e9 = a12.f17971i;
        io.sentry.protocol.E e10 = e9;
        if (e9 == null) {
            ? obj = new Object();
            a12.f17971i = obj;
            e10 = obj;
        }
        if (e10.f19095b == null) {
            e10.f19095b = L.a(this.f18267a);
        }
        String str2 = e10.f19097d;
        SentryAndroidOptions sentryAndroidOptions = this.f18269c;
        if (str2 == null && sentryAndroidOptions.isSendDefaultPii()) {
            e10.f19097d = "{{auto}}";
        }
        C1240c cVar = a12.f17964b;
        C1243f e11 = cVar.e();
        Future future = this.f18270d;
        if (e11 == null) {
            try {
                cVar.n(((G) future.get()).a(z9, z10));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().q(S1.ERROR, "Failed to retrieve device info", th);
            }
            m f9 = cVar.f();
            try {
                cVar.p(((G) future.get()).f18283g);
            } catch (Throwable th2) {
                sentryAndroidOptions.getLogger().q(S1.ERROR, "Failed to retrieve os system", th2);
            }
            if (f9 != null) {
                String str3 = f9.f19208a;
                if (str3 == null || str3.isEmpty()) {
                    str = "os_1";
                } else {
                    str = "os_" + str3.trim().toLowerCase(Locale.ROOT);
                }
                cVar.j(f9, str);
            }
        }
        try {
            a aVar = ((G) future.get()).f18281e;
            if (aVar != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("isSideLoaded", String.valueOf(aVar.f395b));
                String str4 = aVar.f396c;
                if (str4 != null) {
                    hashMap.put("installerStore", str4);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    a12.b((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().q(S1.ERROR, "Error getting side loaded info.", th3);
        }
    }

    public final boolean f(A1 a12, F f9) {
        if (com.google.android.gms.internal.measurement.A1.E(f9)) {
            return true;
        }
        this.f18269c.getLogger().h(S1.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", a12.f17963a);
        return false;
    }
}
