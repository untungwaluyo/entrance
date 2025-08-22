package io.sentry;

import D8.a;
import K5.e;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.internal.measurement.A1;
import io.sentry.hints.f;
import io.sentry.hints.g;
import java.io.File;
import java.nio.charset.Charset;
import k4.u0;
import l1.C1393f;

public final class W0 extends C1256u {

    /* renamed from: i  reason: collision with root package name */
    public static final Charset f18176i = Charset.forName(Utf8Charset.NAME);

    /* renamed from: e  reason: collision with root package name */
    public final C1255t1 f18177e;

    /* renamed from: f  reason: collision with root package name */
    public final O f18178f;

    /* renamed from: g  reason: collision with root package name */
    public final C1191c0 f18179g;

    /* renamed from: h  reason: collision with root package name */
    public final ILogger f18180h;

    public W0(C1255t1 t1Var, O o5, C1191c0 c0Var, ILogger iLogger, long j, int i6) {
        super(t1Var, iLogger, j, i6);
        u0.y(t1Var, "Scopes are required.");
        this.f18177e = t1Var;
        u0.y(o5, "Envelope reader is required.");
        this.f18178f = o5;
        u0.y(c0Var, "Serializer is required.");
        this.f18179g = c0Var;
        u0.y(iLogger, "Logger is required.");
        this.f18180h = iLogger;
    }

    public static /* synthetic */ void c(W0 w02, File file, g gVar) {
        ILogger iLogger = w02.f18180h;
        if (!gVar.a()) {
            try {
                if (!file.delete()) {
                    iLogger.h(S1.ERROR, "Failed to delete: %s", file.getAbsolutePath());
                }
            } catch (RuntimeException e9) {
                iLogger.m(S1.ERROR, e9, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
    }

    public final boolean a(String str) {
        if (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0067, code lost:
        if (r0 != null) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0069, code lost:
        c(r8, r9, (io.sentry.hints.g) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0095, code lost:
        if (r0 != null) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.io.File r9, io.sentry.F r10) {
        /*
            r8 = this;
            r0 = 0
            r1 = 1
            java.lang.Class<io.sentry.hints.g> r2 = io.sentry.hints.g.class
            java.lang.String r3 = r9.getName()
            boolean r3 = r8.a(r3)
            io.sentry.ILogger r4 = r8.f18180h
            if (r3 != 0) goto L_0x0020
            io.sentry.S1 r10 = io.sentry.S1.DEBUG
            java.lang.String r9 = r9.getAbsolutePath()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r9
            java.lang.String r9 = "File '%s' should be ignored."
            r4.h(r10, r9, r1)
            return
        L_0x0020:
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x0075 }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0075 }
            r5.<init>(r9)     // Catch:{ IOException -> 0x0075 }
            r3.<init>(r5)     // Catch:{ IOException -> 0x0075 }
            io.sentry.O r5 = r8.f18178f     // Catch:{ all -> 0x0042 }
            io.sentry.j1 r5 = r5.a(r3)     // Catch:{ all -> 0x0042 }
            if (r5 != 0) goto L_0x0044
            io.sentry.S1 r5 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0042 }
            java.lang.String r6 = "Stream from path %s resulted in a null envelope."
            java.lang.String r7 = r9.getAbsolutePath()     // Catch:{ all -> 0x0042 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x0042 }
            r1[r0] = r7     // Catch:{ all -> 0x0042 }
            r4.h(r5, r6, r1)     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0042:
            r0 = move-exception
            goto L_0x0077
        L_0x0044:
            r8.e(r5, r10)     // Catch:{ all -> 0x0042 }
            io.sentry.S1 r5 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0042 }
            java.lang.String r6 = "File '%s' is done."
            java.lang.String r7 = r9.getAbsolutePath()     // Catch:{ all -> 0x0042 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x0042 }
            r1[r0] = r7     // Catch:{ all -> 0x0042 }
            r4.h(r5, r6, r1)     // Catch:{ all -> 0x0042 }
        L_0x0056:
            r3.close()     // Catch:{ IOException -> 0x0075 }
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r10)
            java.lang.Object r10 = com.google.android.gms.internal.measurement.A1.m(r10)
            boolean r10 = r2.isInstance(r10)
            if (r10 == 0) goto L_0x006f
            if (r0 == 0) goto L_0x006f
        L_0x0069:
            io.sentry.hints.g r0 = (io.sentry.hints.g) r0
            c(r8, r9, r0)
            goto L_0x0098
        L_0x006f:
            K5.e.u(r2, r0, r4)
            goto L_0x0098
        L_0x0073:
            r0 = move-exception
            goto L_0x0099
        L_0x0075:
            r0 = move-exception
            goto L_0x0080
        L_0x0077:
            r3.close()     // Catch:{ all -> 0x007b }
            goto L_0x007f
        L_0x007b:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ IOException -> 0x0075 }
        L_0x007f:
            throw r0     // Catch:{ IOException -> 0x0075 }
        L_0x0080:
            io.sentry.S1 r1 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0073 }
            java.lang.String r3 = "Error processing envelope."
            r4.q(r1, r3, r0)     // Catch:{ all -> 0x0073 }
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r10)
            java.lang.Object r10 = com.google.android.gms.internal.measurement.A1.m(r10)
            boolean r10 = r2.isInstance(r10)
            if (r10 == 0) goto L_0x006f
            if (r0 == 0) goto L_0x006f
            goto L_0x0069
        L_0x0098:
            return
        L_0x0099:
            java.lang.Object r1 = com.google.android.gms.internal.measurement.A1.m(r10)
            java.lang.Object r10 = com.google.android.gms.internal.measurement.A1.m(r10)
            boolean r10 = r2.isInstance(r10)
            if (r10 == 0) goto L_0x00af
            if (r1 == 0) goto L_0x00af
            io.sentry.hints.g r1 = (io.sentry.hints.g) r1
            c(r8, r9, r1)
            goto L_0x00b2
        L_0x00af:
            K5.e.u(r2, r1, r4)
        L_0x00b2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.W0.b(java.io.File, io.sentry.F):void");
    }

    public final a d(C2 c22) {
        String str;
        ILogger iLogger = this.f18180h;
        if (!(c22 == null || (str = c22.f18027g) == null)) {
            try {
                Double valueOf = Double.valueOf(Double.parseDouble(str));
                if (!C1393f.p(valueOf, false)) {
                    iLogger.h(S1.ERROR, "Invalid sample rate parsed from TraceContext: %s", str);
                } else {
                    String str2 = c22.f18028h;
                    if (str2 != null) {
                        Double valueOf2 = Double.valueOf(Double.parseDouble(str2));
                        if (C1393f.p(valueOf2, false)) {
                            return new a(Boolean.TRUE, valueOf, valueOf2);
                        }
                    }
                    return C1393f.a(new a(Boolean.TRUE, valueOf));
                }
            } catch (Exception unused) {
                iLogger.h(S1.ERROR, "Unable to parse sample rate from TraceContext: %s", str);
            }
        }
        return new a(Boolean.TRUE, (Double) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:124:0x0294  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0282 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(io.sentry.C1219j1 r20, io.sentry.F r21) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            r3 = r21
            r6 = 0
            r7 = 1
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            java.lang.Object r8 = r2.f19016c
            java.util.List r8 = (java.util.List) r8
            boolean r9 = r8 instanceof java.util.Collection
            if (r9 == 0) goto L_0x0017
            int r9 = r8.size()
            goto L_0x0028
        L_0x0017:
            java.util.Iterator r9 = r8.iterator()
            r10 = 0
        L_0x001c:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x0027
            r9.next()
            int r10 = r10 + r7
            goto L_0x001c
        L_0x0027:
            r9 = r10
        L_0x0028:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r10 = new java.lang.Object[r7]
            r10[r6] = r9
            java.lang.String r9 = "Processing Envelope with %d item(s)"
            io.sentry.ILogger r11 = r1.f18180h
            r11.h(r0, r9, r10)
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
        L_0x003c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x02c1
            java.lang.Object r9 = r8.next()
            io.sentry.K1 r9 = (io.sentry.K1) r9
            int r10 = r0 + 1
            io.sentry.L1 r0 = r9.f18105a
            if (r0 != 0) goto L_0x0065
            io.sentry.S1 r0 = io.sentry.S1.ERROR
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r12 = new java.lang.Object[r7]
            r12[r6] = r9
            java.lang.String r9 = "Item %d has no header"
            r11.h(r0, r9, r12)
            r16 = r8
        L_0x005f:
            r2 = 0
            r4 = 1
            r6 = 2
            r12 = 3
            goto L_0x02b8
        L_0x0065:
            io.sentry.R1 r12 = io.sentry.R1.Event
            io.sentry.R1 r0 = r0.f18113e
            boolean r0 = r12.equals(r0)
            java.lang.String r12 = "Timed out waiting for event id submission: %s"
            java.lang.String r13 = "Item %d is being captured."
            java.lang.String r14 = "Item %d of has a different event id (%s) to the envelope header (%s)"
            java.lang.String r15 = "Item %d of type %s returned null by the parser."
            java.lang.Object r4 = r2.f19015b
            io.sentry.G1 r4 = (io.sentry.G1) r4
            io.sentry.L1 r7 = r9.f18105a
            java.lang.String r6 = "Item failed to process."
            io.sentry.c0 r5 = r1.f18179g
            java.nio.charset.Charset r2 = f18176i
            r16 = r8
            io.sentry.t1 r8 = r1.f18177e
            if (r0 == 0) goto L_0x0159
            r17 = r6
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ all -> 0x0110 }
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch:{ all -> 0x0110 }
            r18 = r12
            java.io.ByteArrayInputStream r12 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0110 }
            byte[] r9 = r9.f()     // Catch:{ all -> 0x0110 }
            r12.<init>(r9)     // Catch:{ all -> 0x0110 }
            r0.<init>(r12, r2)     // Catch:{ all -> 0x0110 }
            r6.<init>(r0)     // Catch:{ all -> 0x0110 }
            java.lang.Class<io.sentry.M1> r0 = io.sentry.M1.class
            java.lang.Object r0 = r5.a(r6, r0)     // Catch:{ all -> 0x0112 }
            io.sentry.M1 r0 = (io.sentry.M1) r0     // Catch:{ all -> 0x0112 }
            if (r0 != 0) goto L_0x00c1
            io.sentry.S1 r0 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0112 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0112 }
            io.sentry.R1 r4 = r7.f18113e     // Catch:{ all -> 0x0112 }
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0112 }
            r5 = 0
            r7[r5] = r2     // Catch:{ all -> 0x0112 }
            r2 = 1
            r7[r2] = r4     // Catch:{ all -> 0x0112 }
            r11.h(r0, r15, r7)     // Catch:{ all -> 0x0112 }
            goto L_0x0140
        L_0x00be:
            r2 = r0
            goto L_0x0147
        L_0x00c1:
            io.sentry.protocol.r r2 = r0.f17965c     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x00e6
            java.lang.String r2 = r2.f19237a     // Catch:{ all -> 0x0112 }
            java.lang.String r5 = "sentry.javascript"
            boolean r5 = r2.startsWith(r5)     // Catch:{ all -> 0x0112 }
            if (r5 != 0) goto L_0x00df
            java.lang.String r5 = "sentry.dart"
            boolean r5 = r2.startsWith(r5)     // Catch:{ all -> 0x0112 }
            if (r5 != 0) goto L_0x00df
            java.lang.String r5 = "sentry.dotnet"
            boolean r2 = r2.startsWith(r5)     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x00e6
        L_0x00df:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0112 }
            java.lang.String r5 = "sentry:isFromHybridSdk"
            r3.c(r2, r5)     // Catch:{ all -> 0x0112 }
        L_0x00e6:
            io.sentry.protocol.t r2 = r4.f18062a     // Catch:{ all -> 0x0112 }
            if (r2 == 0) goto L_0x0114
            io.sentry.protocol.t r5 = r0.f17963a     // Catch:{ all -> 0x0112 }
            boolean r2 = r2.equals(r5)     // Catch:{ all -> 0x0112 }
            if (r2 != 0) goto L_0x0114
            io.sentry.protocol.t r0 = r0.f17963a     // Catch:{ all -> 0x0112 }
            io.sentry.S1 r2 = io.sentry.S1.ERROR     // Catch:{ all -> 0x0112 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0112 }
            io.sentry.protocol.t r4 = r4.f18062a     // Catch:{ all -> 0x0112 }
            r7 = 3
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0112 }
            r7 = 0
            r8[r7] = r5     // Catch:{ all -> 0x0112 }
            r5 = 1
            r8[r5] = r4     // Catch:{ all -> 0x0112 }
            r4 = 2
            r8[r4] = r0     // Catch:{ all -> 0x0112 }
            r11.h(r2, r14, r8)     // Catch:{ all -> 0x0112 }
            r6.close()     // Catch:{ all -> 0x0110 }
            goto L_0x005f
        L_0x0110:
            r0 = move-exception
            goto L_0x0151
        L_0x0112:
            r0 = move-exception
            goto L_0x00be
        L_0x0114:
            r8.P(r0, r3)     // Catch:{ all -> 0x0112 }
            io.sentry.S1 r2 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0112 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0112 }
            r5 = 1
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0112 }
            r5 = 0
            r7[r5] = r4     // Catch:{ all -> 0x0112 }
            r11.h(r2, r13, r7)     // Catch:{ all -> 0x0112 }
            boolean r2 = r1.f(r3)     // Catch:{ all -> 0x0112 }
            if (r2 != 0) goto L_0x0140
            io.sentry.protocol.t r0 = r0.f17963a     // Catch:{ all -> 0x0112 }
            io.sentry.S1 r2 = io.sentry.S1.WARNING     // Catch:{ all -> 0x0112 }
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x0112 }
            r4 = 0
            r5[r4] = r0     // Catch:{ all -> 0x0112 }
            r0 = r18
            r11.h(r2, r0, r5)     // Catch:{ all -> 0x0112 }
            r6.close()     // Catch:{ all -> 0x0110 }
            goto L_0x02c1
        L_0x0140:
            r6.close()     // Catch:{ all -> 0x0110 }
        L_0x0143:
            r6 = 2
            r12 = 3
            goto L_0x0272
        L_0x0147:
            r6.close()     // Catch:{ all -> 0x014b }
            goto L_0x0150
        L_0x014b:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ all -> 0x0110 }
        L_0x0150:
            throw r2     // Catch:{ all -> 0x0110 }
        L_0x0151:
            io.sentry.S1 r2 = io.sentry.S1.ERROR
            r6 = r17
            r11.q(r2, r6, r0)
            goto L_0x0143
        L_0x0159:
            r0 = r12
            io.sentry.R1 r12 = io.sentry.R1.Transaction
            r17 = r6
            io.sentry.R1 r6 = r7.f18113e
            boolean r6 = r12.equals(r6)
            if (r6 == 0) goto L_0x0235
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ all -> 0x022b }
            java.io.InputStreamReader r12 = new java.io.InputStreamReader     // Catch:{ all -> 0x022b }
            r18 = r0
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x022b }
            byte[] r9 = r9.f()     // Catch:{ all -> 0x022b }
            r0.<init>(r9)     // Catch:{ all -> 0x022b }
            r12.<init>(r0, r2)     // Catch:{ all -> 0x022b }
            r6.<init>(r12)     // Catch:{ all -> 0x022b }
            java.lang.Class<io.sentry.protocol.A> r0 = io.sentry.protocol.A.class
            java.lang.Object r0 = r5.a(r6, r0)     // Catch:{ all -> 0x01d4 }
            io.sentry.protocol.A r0 = (io.sentry.protocol.A) r0     // Catch:{ all -> 0x01d4 }
            if (r0 != 0) goto L_0x01a1
            io.sentry.S1 r0 = io.sentry.S1.ERROR     // Catch:{ all -> 0x019c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x019c }
            io.sentry.R1 r4 = r7.f18113e     // Catch:{ all -> 0x019c }
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x019c }
            r5 = 0
            r7[r5] = r2     // Catch:{ all -> 0x019c }
            r2 = 1
            r7[r2] = r4     // Catch:{ all -> 0x019c }
            r11.h(r0, r15, r7)     // Catch:{ all -> 0x019c }
            r12 = 3
            goto L_0x021c
        L_0x019c:
            r0 = move-exception
            r2 = r0
            r12 = 3
            goto L_0x0221
        L_0x01a1:
            io.sentry.protocol.t r2 = r4.f18062a     // Catch:{ all -> 0x01d4 }
            if (r2 == 0) goto L_0x01d2
            io.sentry.protocol.t r5 = r0.f17963a     // Catch:{ all -> 0x01d4 }
            boolean r2 = r2.equals(r5)     // Catch:{ all -> 0x01d4 }
            if (r2 != 0) goto L_0x01d2
            io.sentry.protocol.t r0 = r0.f17963a     // Catch:{ all -> 0x01d4 }
            io.sentry.S1 r2 = io.sentry.S1.ERROR     // Catch:{ all -> 0x01d4 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x01d4 }
            io.sentry.protocol.t r4 = r4.f18062a     // Catch:{ all -> 0x01d4 }
            r12 = 3
            java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ all -> 0x01ed }
            r8 = 0
            r7[r8] = r5     // Catch:{ all -> 0x01ed }
            r5 = 1
            r7[r5] = r4     // Catch:{ all -> 0x01ed }
            r4 = 2
            r7[r4] = r0     // Catch:{ all -> 0x01ed }
            r11.h(r2, r14, r7)     // Catch:{ all -> 0x01ed }
            r6.close()     // Catch:{ all -> 0x01ce }
            r2 = 0
            r4 = 1
            r6 = 2
            goto L_0x02b8
        L_0x01ce:
            r0 = move-exception
            goto L_0x022d
        L_0x01d0:
            r2 = r0
            goto L_0x0221
        L_0x01d2:
            r12 = 3
            goto L_0x01d7
        L_0x01d4:
            r0 = move-exception
            r12 = 3
            goto L_0x01d0
        L_0x01d7:
            io.sentry.C2 r2 = r4.f18064c     // Catch:{ all -> 0x01ed }
            io.sentry.protocol.c r4 = r0.f17964b
            io.sentry.x2 r5 = r4.h()     // Catch:{ all -> 0x01ed }
            if (r5 == 0) goto L_0x01ef
            io.sentry.x2 r4 = r4.h()     // Catch:{ all -> 0x01ed }
            D8.a r5 = r1.d(r2)     // Catch:{ all -> 0x01ed }
            r4.a(r5)     // Catch:{ all -> 0x01ed }
            goto L_0x01ef
        L_0x01ed:
            r0 = move-exception
            goto L_0x01d0
        L_0x01ef:
            r4 = 0
            r8.M(r0, r2, r3, r4)     // Catch:{ all -> 0x01ed }
            io.sentry.S1 r2 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x01ed }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x01ed }
            r5 = 1
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x01ed }
            r5 = 0
            r7[r5] = r4     // Catch:{ all -> 0x01ed }
            r11.h(r2, r13, r7)     // Catch:{ all -> 0x01ed }
            boolean r2 = r1.f(r3)     // Catch:{ all -> 0x01ed }
            if (r2 != 0) goto L_0x021c
            io.sentry.protocol.t r0 = r0.f17963a     // Catch:{ all -> 0x01ed }
            io.sentry.S1 r2 = io.sentry.S1.WARNING     // Catch:{ all -> 0x01ed }
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x01ed }
            r4 = 0
            r5[r4] = r0     // Catch:{ all -> 0x01ed }
            r0 = r18
            r11.h(r2, r0, r5)     // Catch:{ all -> 0x01ed }
            r6.close()     // Catch:{ all -> 0x01ce }
            goto L_0x02c1
        L_0x021c:
            r6.close()     // Catch:{ all -> 0x01ce }
        L_0x021f:
            r6 = 2
            goto L_0x0272
        L_0x0221:
            r6.close()     // Catch:{ all -> 0x0225 }
            goto L_0x022a
        L_0x0225:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)     // Catch:{ all -> 0x01ce }
        L_0x022a:
            throw r2     // Catch:{ all -> 0x01ce }
        L_0x022b:
            r0 = move-exception
            r12 = 3
        L_0x022d:
            io.sentry.S1 r2 = io.sentry.S1.ERROR
            r4 = r17
            r11.q(r2, r4, r0)
            goto L_0x021f
        L_0x0235:
            r12 = 3
            io.sentry.j1 r0 = new io.sentry.j1
            io.sentry.protocol.t r2 = r4.f18062a
            io.sentry.protocol.r r4 = r4.f18063b
            r0.<init>((io.sentry.protocol.t) r2, (io.sentry.protocol.r) r4, (io.sentry.K1) r9)
            r8.E(r0, r3)
            io.sentry.S1 r0 = io.sentry.S1.DEBUG
            io.sentry.R1 r2 = r7.f18113e
            java.lang.String r4 = r2.getItemType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)
            r6 = 2
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r8 = 0
            r7[r8] = r4
            r4 = 1
            r7[r4] = r5
            java.lang.String r5 = "%s item %d is being captured."
            r11.h(r0, r5, r7)
            boolean r0 = r1.f(r3)
            if (r0 != 0) goto L_0x0272
            io.sentry.S1 r0 = io.sentry.S1.WARNING
            java.lang.String r2 = r2.getItemType()
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r3[r8] = r2
            java.lang.String r2 = "Timed out waiting for item type submission: %s"
            r11.h(r0, r2, r3)
            goto L_0x02c1
        L_0x0272:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r21)
            boolean r2 = r0 instanceof io.sentry.hints.j
            if (r2 == 0) goto L_0x0294
            io.sentry.hints.j r0 = (io.sentry.hints.j) r0
            boolean r0 = r0.c()
            if (r0 != 0) goto L_0x0294
            io.sentry.S1 r0 = io.sentry.S1.WARNING
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r2
            java.lang.String r2 = "Envelope had a failed capture at item %d. No more items will be sent."
            r11.h(r0, r2, r3)
            goto L_0x02c1
        L_0x0294:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r21)
            java.lang.Object r2 = com.google.android.gms.internal.measurement.A1.m(r21)
            java.lang.Class<io.sentry.android.core.I> r4 = io.sentry.android.core.I.class
            boolean r2 = r4.isInstance(r2)
            if (r2 == 0) goto L_0x02b6
            if (r0 == 0) goto L_0x02b6
            io.sentry.android.core.I r0 = (io.sentry.android.core.I) r0
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
            r4 = 1
            r2.<init>(r4)
            r0.f18288c = r2
            r2 = 0
            r0.f18286a = r2
            r0.f18287b = r2
            goto L_0x02b8
        L_0x02b6:
            r2 = 0
            r4 = 1
        L_0x02b8:
            r2 = r20
            r0 = r10
            r8 = r16
            r6 = 0
            r7 = 1
            goto L_0x003c
        L_0x02c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.W0.e(io.sentry.j1, io.sentry.F):void");
    }

    public final boolean f(F f9) {
        Object m4 = A1.m(f9);
        if (m4 instanceof f) {
            return ((f) m4).d();
        }
        e.u(f.class, m4, this.f18180h);
        return true;
    }
}
