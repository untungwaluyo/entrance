package io.sentry;

import io.sentry.hints.g;
import java.io.File;
import k4.u0;

/* renamed from: io.sentry.z  reason: case insensitive filesystem */
public final class C1271z extends C1256u {

    /* renamed from: e  reason: collision with root package name */
    public final C1255t1 f19568e;

    /* renamed from: f  reason: collision with root package name */
    public final C1191c0 f19569f;

    /* renamed from: g  reason: collision with root package name */
    public final ILogger f19570g;

    public C1271z(C1255t1 t1Var, C1191c0 c0Var, ILogger iLogger, long j, int i6) {
        super(t1Var, iLogger, j, i6);
        u0.y(t1Var, "Scopes are required.");
        this.f19568e = t1Var;
        u0.y(c0Var, "Serializer is required.");
        this.f19569f = c0Var;
        u0.y(iLogger, "Logger is required.");
        this.f19570g = iLogger;
    }

    public static void c(C1271z zVar, File file, g gVar) {
        zVar.getClass();
        boolean a3 = gVar.a();
        ILogger iLogger = zVar.f19570g;
        if (!a3) {
            try {
                if (!file.delete()) {
                    iLogger.h(S1.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
                }
            } catch (Throwable th) {
                iLogger.m(S1.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
            }
            iLogger.h(S1.DEBUG, "Deleted file %s.", file.getAbsolutePath());
            return;
        }
        iLogger.h(S1.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
    }

    public final boolean a(String str) {
        return str.endsWith(".envelope");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b3, code lost:
        if (r0 != null) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b5, code lost:
        c(r9, r10, (io.sentry.hints.g) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0116, code lost:
        if (r0 != null) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0138, code lost:
        if (r0 != null) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0159, code lost:
        if (r0 != null) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.io.File r10, io.sentry.F r11) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Class<io.sentry.hints.g> r2 = io.sentry.hints.g.class
            boolean r3 = r10.isFile()
            io.sentry.ILogger r4 = r9.f19570g
            if (r3 != 0) goto L_0x001c
            io.sentry.S1 r11 = io.sentry.S1.DEBUG
            java.lang.String r10 = r10.getAbsolutePath()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r10
            java.lang.String r10 = "'%s' is not a file."
            r4.h(r11, r10, r0)
            return
        L_0x001c:
            java.lang.String r3 = r10.getName()
            java.lang.String r5 = ".envelope"
            boolean r3 = r3.endsWith(r5)
            if (r3 != 0) goto L_0x0038
            io.sentry.S1 r11 = io.sentry.S1.DEBUG
            java.lang.String r10 = r10.getAbsolutePath()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r10
            java.lang.String r10 = "File '%s' doesn't match extension expected."
            r4.h(r11, r10, r0)
            return
        L_0x0038:
            java.io.File r3 = r10.getParentFile()
            boolean r3 = r3.canWrite()
            if (r3 != 0) goto L_0x0052
            io.sentry.S1 r11 = io.sentry.S1.WARNING
            java.lang.String r10 = r10.getAbsolutePath()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r10
            java.lang.String r10 = "File '%s' cannot be deleted so it will not be processed."
            r4.h(r11, r10, r0)
            return
        L_0x0052:
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
            r5.<init>(r10)     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
            r3.<init>(r5)     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
            io.sentry.c0 r5 = r9.f19569f     // Catch:{ all -> 0x0074 }
            io.sentry.j1 r5 = r5.d(r3)     // Catch:{ all -> 0x0074 }
            if (r5 != 0) goto L_0x0076
            io.sentry.S1 r5 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0074 }
            java.lang.String r6 = "Failed to deserialize cached envelope %s"
            java.lang.String r7 = r10.getAbsolutePath()     // Catch:{ all -> 0x0074 }
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ all -> 0x0074 }
            r8[r1] = r7     // Catch:{ all -> 0x0074 }
            r4.h(r5, r6, r8)     // Catch:{ all -> 0x0074 }
            goto L_0x007b
        L_0x0074:
            r5 = move-exception
            goto L_0x00c8
        L_0x0076:
            io.sentry.t1 r6 = r9.f19568e     // Catch:{ all -> 0x0074 }
            r6.E(r5, r11)     // Catch:{ all -> 0x0074 }
        L_0x007b:
            java.lang.Class<io.sentry.hints.f> r5 = io.sentry.hints.f.class
            java.lang.Object r6 = com.google.android.gms.internal.measurement.A1.m(r11)     // Catch:{ all -> 0x0074 }
            java.lang.Object r7 = com.google.android.gms.internal.measurement.A1.m(r11)     // Catch:{ all -> 0x0074 }
            boolean r7 = r5.isInstance(r7)     // Catch:{ all -> 0x0074 }
            if (r7 == 0) goto L_0x009f
            if (r6 == 0) goto L_0x009f
            io.sentry.hints.f r6 = (io.sentry.hints.f) r6     // Catch:{ all -> 0x0074 }
            boolean r5 = r6.d()     // Catch:{ all -> 0x0074 }
            if (r5 != 0) goto L_0x00a2
            io.sentry.S1 r5 = io.sentry.S1.WARNING     // Catch:{ all -> 0x0074 }
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch:{ all -> 0x0074 }
            java.lang.String r7 = "Timed out waiting for envelope submission."
            r4.h(r5, r7, r6)     // Catch:{ all -> 0x0074 }
            goto L_0x00a2
        L_0x009f:
            K5.e.u(r5, r6, r4)     // Catch:{ all -> 0x0074 }
        L_0x00a2:
            r3.close()     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r11)
            java.lang.Object r11 = com.google.android.gms.internal.measurement.A1.m(r11)
            boolean r11 = r2.isInstance(r11)
            if (r11 == 0) goto L_0x00bc
            if (r0 == 0) goto L_0x00bc
        L_0x00b5:
            io.sentry.hints.g r0 = (io.sentry.hints.g) r0
            c(r9, r10, r0)
            goto L_0x015d
        L_0x00bc:
            K5.e.u(r2, r0, r4)
            goto L_0x015d
        L_0x00c1:
            r3 = move-exception
            goto L_0x00d1
        L_0x00c3:
            r3 = move-exception
            goto L_0x011b
        L_0x00c5:
            r3 = move-exception
            goto L_0x013c
        L_0x00c8:
            r3.close()     // Catch:{ all -> 0x00cc }
            goto L_0x00d0
        L_0x00cc:
            r3 = move-exception
            r5.addSuppressed(r3)     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
        L_0x00d0:
            throw r5     // Catch:{ FileNotFoundException -> 0x00c5, IOException -> 0x00c3, all -> 0x00c1 }
        L_0x00d1:
            io.sentry.S1 r5 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0119 }
            java.lang.String r6 = "Failed to capture cached envelope %s"
            java.lang.String r7 = r10.getAbsolutePath()     // Catch:{ all -> 0x0119 }
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ all -> 0x0119 }
            r8[r1] = r7     // Catch:{ all -> 0x0119 }
            r4.m(r5, r3, r6, r8)     // Catch:{ all -> 0x0119 }
            java.lang.Object r5 = com.google.android.gms.internal.measurement.A1.m(r11)     // Catch:{ all -> 0x0119 }
            java.lang.Object r6 = com.google.android.gms.internal.measurement.A1.m(r11)     // Catch:{ all -> 0x0119 }
            boolean r6 = r2.isInstance(r6)     // Catch:{ all -> 0x0119 }
            if (r6 == 0) goto L_0x0105
            if (r5 == 0) goto L_0x0105
            io.sentry.hints.g r5 = (io.sentry.hints.g) r5     // Catch:{ all -> 0x0119 }
            r5.e(r1)     // Catch:{ all -> 0x0119 }
            io.sentry.S1 r5 = io.sentry.S1.INFO     // Catch:{ all -> 0x0119 }
            java.lang.String r6 = r10.getAbsolutePath()     // Catch:{ all -> 0x0119 }
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ all -> 0x0119 }
            r0[r1] = r6     // Catch:{ all -> 0x0119 }
            java.lang.String r1 = "File '%s' won't retry."
            r4.m(r5, r3, r1, r0)     // Catch:{ all -> 0x0119 }
            goto L_0x0108
        L_0x0105:
            K5.e.u(r2, r5, r4)     // Catch:{ all -> 0x0119 }
        L_0x0108:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r11)
            java.lang.Object r11 = com.google.android.gms.internal.measurement.A1.m(r11)
            boolean r11 = r2.isInstance(r11)
            if (r11 == 0) goto L_0x00bc
            if (r0 == 0) goto L_0x00bc
            goto L_0x00b5
        L_0x0119:
            r0 = move-exception
            goto L_0x015e
        L_0x011b:
            io.sentry.S1 r5 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0119 }
            java.lang.String r6 = "I/O on file '%s' failed."
            java.lang.String r7 = r10.getAbsolutePath()     // Catch:{ all -> 0x0119 }
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ all -> 0x0119 }
            r0[r1] = r7     // Catch:{ all -> 0x0119 }
            r4.m(r5, r3, r6, r0)     // Catch:{ all -> 0x0119 }
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r11)
            java.lang.Object r11 = com.google.android.gms.internal.measurement.A1.m(r11)
            boolean r11 = r2.isInstance(r11)
            if (r11 == 0) goto L_0x00bc
            if (r0 == 0) goto L_0x00bc
            goto L_0x00b5
        L_0x013c:
            io.sentry.S1 r5 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0119 }
            java.lang.String r6 = "File '%s' cannot be found."
            java.lang.String r7 = r10.getAbsolutePath()     // Catch:{ all -> 0x0119 }
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ all -> 0x0119 }
            r0[r1] = r7     // Catch:{ all -> 0x0119 }
            r4.m(r5, r3, r6, r0)     // Catch:{ all -> 0x0119 }
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r11)
            java.lang.Object r11 = com.google.android.gms.internal.measurement.A1.m(r11)
            boolean r11 = r2.isInstance(r11)
            if (r11 == 0) goto L_0x00bc
            if (r0 == 0) goto L_0x00bc
            goto L_0x00b5
        L_0x015d:
            return
        L_0x015e:
            java.lang.Object r1 = com.google.android.gms.internal.measurement.A1.m(r11)
            java.lang.Object r11 = com.google.android.gms.internal.measurement.A1.m(r11)
            boolean r11 = r2.isInstance(r11)
            if (r11 == 0) goto L_0x0174
            if (r1 == 0) goto L_0x0174
            io.sentry.hints.g r1 = (io.sentry.hints.g) r1
            c(r9, r10, r1)
            goto L_0x0177
        L_0x0174:
            K5.e.u(r2, r1, r4)
        L_0x0177:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1271z.b(java.io.File, io.sentry.F):void");
    }
}
