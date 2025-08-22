package b3;

import android.content.Context;
import io.sentry.android.core.AnrV2Integration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.transport.d;
import java.util.Objects;

/* renamed from: b3.b1  reason: case insensitive filesystem */
public final class C0340b1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8467a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final long f8468b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f8469c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f8470d;

    public C0340b1(C0343c1 c1Var, Y0 y02, long j) {
        this.f8469c = y02;
        this.f8468b = j;
        Objects.requireNonNull(c1Var);
        this.f8470d = c1Var;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: io.sentry.android.core.x} */
    /* JADX WARNING: type inference failed for: r7v2, types: [io.sentry.protocol.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v10, types: [java.lang.Object, io.sentry.protocol.l] */
    /* JADX WARNING: type inference failed for: r7v7, types: [java.lang.Object, io.sentry.android.core.internal.threaddump.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.app.ApplicationExitInfo r22, boolean r23) {
        /*
            r21 = this;
            r1 = 1
            r2 = r21
            java.lang.Object r0 = r2.f8470d
            r3 = r0
            io.sentry.android.core.SentryAndroidOptions r3 = (io.sentry.android.core.SentryAndroidOptions) r3
            long r12 = r22.getTimestamp()
            int r0 = r22.getImportance()
            r4 = 100
            r14 = 0
            if (r0 == r4) goto L_0x0017
            r11 = 1
            goto L_0x0018
        L_0x0017:
            r11 = 0
        L_0x0018:
            java.io.InputStream r4 = r22.getTraceInputStream()     // Catch:{ all -> 0x002c }
            if (r4 != 0) goto L_0x0033
            I4.w r0 = new I4.w     // Catch:{ all -> 0x002f }
            io.sentry.android.core.x r5 = io.sentry.android.core.C1182x.NO_DUMP     // Catch:{ all -> 0x002f }
            r0.<init>((io.sentry.android.core.C1182x) r5)     // Catch:{ all -> 0x002f }
            if (r4 == 0) goto L_0x0100
            r4.close()     // Catch:{ all -> 0x002c }
            goto L_0x0100
        L_0x002c:
            r0 = move-exception
            goto L_0x00ee
        L_0x002f:
            r0 = move-exception
            r5 = r0
            goto L_0x00e2
        L_0x0033:
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x002f }
            r5.<init>()     // Catch:{ all -> 0x002f }
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r0]     // Catch:{ all -> 0x0047 }
        L_0x003c:
            int r7 = r4.read(r6, r14, r0)     // Catch:{ all -> 0x0047 }
            r8 = -1
            if (r7 == r8) goto L_0x004b
            r5.write(r6, r14, r7)     // Catch:{ all -> 0x0047 }
            goto L_0x003c
        L_0x0047:
            r0 = move-exception
            r6 = r0
            goto L_0x00d8
        L_0x004b:
            byte[] r6 = r5.toByteArray()     // Catch:{ all -> 0x0047 }
            r5.close()     // Catch:{ all -> 0x002f }
            r4.close()     // Catch:{ all -> 0x002c }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ all -> 0x00a5 }
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch:{ all -> 0x00a5 }
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x00a5 }
            r5.<init>(r6)     // Catch:{ all -> 0x00a5 }
            r0.<init>(r5)     // Catch:{ all -> 0x00a5 }
            r4.<init>(r0)     // Catch:{ all -> 0x00a5 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x00a7 }
            r0.<init>()     // Catch:{ all -> 0x00a7 }
        L_0x0069:
            java.lang.String r5 = r4.readLine()     // Catch:{ all -> 0x00a7 }
            if (r5 == 0) goto L_0x007a
            io.sentry.android.core.internal.threaddump.a r7 = new io.sentry.android.core.internal.threaddump.a     // Catch:{ all -> 0x00a7 }
            r7.<init>()     // Catch:{ all -> 0x00a7 }
            r7.f18481a = r5     // Catch:{ all -> 0x00a7 }
            r0.add(r7)     // Catch:{ all -> 0x00a7 }
            goto L_0x0069
        L_0x007a:
            E.g r5 = new E.g     // Catch:{ all -> 0x00a7 }
            r5.<init>(r0)     // Catch:{ all -> 0x00a7 }
            io.sentry.android.core.internal.threaddump.b r0 = new io.sentry.android.core.internal.threaddump.b     // Catch:{ all -> 0x00a7 }
            r0.<init>(r3, r11)     // Catch:{ all -> 0x00a7 }
            r0.d(r5)     // Catch:{ all -> 0x00a7 }
            java.util.ArrayList r5 = r0.f18497e     // Catch:{ all -> 0x00a7 }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x00a7 }
            java.util.HashMap r0 = r0.f18496d     // Catch:{ all -> 0x00a7 }
            java.util.Collection r0 = r0.values()     // Catch:{ all -> 0x00a7 }
            r7.<init>(r0)     // Catch:{ all -> 0x00a7 }
            boolean r0 = r5.isEmpty()     // Catch:{ all -> 0x00a7 }
            if (r0 == 0) goto L_0x00aa
            I4.w r0 = new I4.w     // Catch:{ all -> 0x00a7 }
            io.sentry.android.core.x r5 = io.sentry.android.core.C1182x.NO_DUMP     // Catch:{ all -> 0x00a7 }
            r0.<init>((io.sentry.android.core.C1182x) r5)     // Catch:{ all -> 0x00a7 }
        L_0x00a1:
            r4.close()     // Catch:{ all -> 0x00a5 }
            goto L_0x0100
        L_0x00a5:
            r0 = move-exception
            goto L_0x00c5
        L_0x00a7:
            r0 = move-exception
            r5 = r0
            goto L_0x00bb
        L_0x00aa:
            I4.w r0 = new I4.w     // Catch:{ all -> 0x00a7 }
            io.sentry.android.core.x r16 = io.sentry.android.core.C1182x.DUMP     // Catch:{ all -> 0x00a7 }
            r20 = 24
            r15 = r0
            r17 = r6
            r18 = r5
            r19 = r7
            r15.<init>(r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00a7 }
            goto L_0x00a1
        L_0x00bb:
            r4.close()     // Catch:{ all -> 0x00bf }
            goto L_0x00c4
        L_0x00bf:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch:{ all -> 0x00a5 }
        L_0x00c4:
            throw r5     // Catch:{ all -> 0x00a5 }
        L_0x00c5:
            io.sentry.ILogger r4 = r3.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.WARNING
            java.lang.String r7 = "Failed to parse ANR thread dump"
            r4.q(r5, r7, r0)
            I4.w r0 = new I4.w
            io.sentry.android.core.x r4 = io.sentry.android.core.C1182x.ERROR
            r0.<init>((io.sentry.android.core.C1182x) r4, (byte[]) r6)
            goto L_0x0100
        L_0x00d8:
            r5.close()     // Catch:{ all -> 0x00dc }
            goto L_0x00e1
        L_0x00dc:
            r0 = move-exception
            r5 = r0
            r6.addSuppressed(r5)     // Catch:{ all -> 0x002f }
        L_0x00e1:
            throw r6     // Catch:{ all -> 0x002f }
        L_0x00e2:
            if (r4 == 0) goto L_0x00ed
            r4.close()     // Catch:{ all -> 0x00e8 }
            goto L_0x00ed
        L_0x00e8:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch:{ all -> 0x002c }
        L_0x00ed:
            throw r5     // Catch:{ all -> 0x002c }
        L_0x00ee:
            io.sentry.ILogger r4 = r3.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.WARNING
            java.lang.String r6 = "Failed to read ANR thread dump"
            r4.q(r5, r6, r0)
            I4.w r0 = new I4.w
            io.sentry.android.core.x r4 = io.sentry.android.core.C1182x.NO_DUMP
            r0.<init>((io.sentry.android.core.C1182x) r4)
        L_0x0100:
            io.sentry.android.core.x r4 = io.sentry.android.core.C1182x.NO_DUMP
            java.lang.Object r5 = r0.f2683b
            r15 = r5
            io.sentry.android.core.x r15 = (io.sentry.android.core.C1182x) r15
            if (r15 != r4) goto L_0x011d
            io.sentry.ILogger r0 = r3.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.WARNING
            java.lang.String r4 = r22.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r14] = r4
            java.lang.String r4 = "Not reporting ANR event as there was no thread dump for the ANR %s"
            r0.h(r3, r4, r1)
            return
        L_0x011d:
            io.sentry.android.core.w r16 = new io.sentry.android.core.w
            long r5 = r3.getFlushTimeoutMillis()
            io.sentry.ILogger r7 = r3.getLogger()
            r4 = r16
            r8 = r12
            r10 = r23
            r4.<init>(r5, r7, r8, r10, r11)
            io.sentry.F r4 = com.google.android.gms.internal.measurement.A1.e(r16)
            io.sentry.M1 r5 = new io.sentry.M1
            r5.<init>()
            io.sentry.android.core.x r6 = io.sentry.android.core.C1182x.ERROR
            if (r15 != r6) goto L_0x0148
            io.sentry.protocol.l r6 = new io.sentry.protocol.l
            r6.<init>()
            java.lang.String r7 = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub."
            r6.f19204a = r7
            r5.f18120q = r6
            goto L_0x016b
        L_0x0148:
            io.sentry.android.core.x r6 = io.sentry.android.core.C1182x.DUMP
            if (r15 != r6) goto L_0x016b
            java.lang.Object r6 = r0.f2685d
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            V1.c r7 = new V1.c
            r7.<init>((java.util.List) r6)
            r5.f18122s = r7
            java.lang.Object r6 = r0.f2686e
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            if (r6 == 0) goto L_0x016b
            io.sentry.protocol.d r7 = new io.sentry.protocol.d
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r6)
            r7.f19135b = r8
            r5.f17975n = r7
        L_0x016b:
            io.sentry.S1 r6 = io.sentry.S1.FATAL
            r5.f18124u = r6
            java.util.Date r6 = k4.u0.g(r12)
            r5.f18119p = r6
            boolean r6 = r3.isAttachAnrThreadDump()
            if (r6 == 0) goto L_0x0188
            java.lang.Object r0 = r0.f2684c
            byte[] r0 = (byte[]) r0
            if (r0 == 0) goto L_0x0188
            io.sentry.a r6 = new io.sentry.a
            r6.<init>((byte[]) r0)
            r4.f18050f = r6
        L_0x0188:
            io.sentry.t1 r0 = io.sentry.C1255t1.f19396a
            io.sentry.protocol.t r0 = r0.P(r5, r4)
            io.sentry.protocol.t r4 = io.sentry.protocol.t.f19249b
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x01ad
            boolean r0 = r16.d()
            if (r0 != 0) goto L_0x01ad
            io.sentry.ILogger r0 = r3.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.WARNING
            io.sentry.protocol.t r4 = r5.f17963a
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r14] = r4
            java.lang.String r4 = "Timed out waiting to flush ANR event to disk. Event: %s"
            r0.h(r3, r4, r1)
        L_0x01ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0340b1.a(android.app.ApplicationExitInfo, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00d7 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r15 = this;
            long r0 = r15.f8468b
            r2 = 0
            java.lang.Object r3 = r15.f8470d
            java.lang.Object r4 = r15.f8469c
            r5 = 1
            r6 = 0
            int r7 = r15.f8467a
            switch(r7) {
                case 0: goto L_0x017a;
                default: goto L_0x000e;
            }
        L_0x000e:
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r7 = "activity"
            java.lang.Object r4 = r4.getSystemService(r7)
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4
            java.util.List r4 = r4.getHistoricalProcessExitReasons((java.lang.String) null, 0, 0)
            int r7 = r4.size()
            io.sentry.android.core.SentryAndroidOptions r3 = (io.sentry.android.core.SentryAndroidOptions) r3
            if (r7 != 0) goto L_0x0033
            io.sentry.ILogger r0 = r3.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.DEBUG
            java.lang.String r2 = "No records in historical exit reasons."
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r0.h(r1, r2, r3)
            goto L_0x0179
        L_0x0033:
            io.sentry.cache.c r7 = r3.getEnvelopeDiskCache()
            boolean r8 = r7 instanceof io.sentry.cache.b
            if (r8 == 0) goto L_0x005b
            boolean r8 = r3.isEnableAutoSessionTracking()
            if (r8 == 0) goto L_0x005b
            io.sentry.cache.b r7 = (io.sentry.cache.b) r7
            boolean r8 = r7.g()
            if (r8 != 0) goto L_0x005b
            io.sentry.ILogger r8 = r3.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.WARNING
            java.lang.String r10 = "Timed out waiting to flush previous session to its own file."
            java.lang.Object[] r11 = new java.lang.Object[r6]
            r8.h(r9, r10, r11)
            java.util.concurrent.CountDownLatch r7 = r7.f18858e
            r7.countDown()
        L_0x005b:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r4)
            int r4 = io.sentry.android.core.cache.a.j
            java.lang.String r4 = r3.getCacheDirPath()
            java.lang.String r8 = "Cache dir path should be set for getting ANRs reported"
            k4.u0.y(r4, r8)
            java.io.File r8 = new java.io.File
            java.lang.String r9 = "last_anr_report"
            r8.<init>(r4, r9)
            boolean r4 = r8.exists()     // Catch:{ all -> 0x0098 }
            if (r4 == 0) goto L_0x009a
            boolean r4 = r8.canRead()     // Catch:{ all -> 0x0098 }
            if (r4 == 0) goto L_0x009a
            java.lang.String r4 = com.bumptech.glide.d.z(r8)     // Catch:{ all -> 0x0098 }
            java.lang.String r8 = "null"
            boolean r8 = r4.equals(r8)     // Catch:{ all -> 0x0098 }
            if (r8 == 0) goto L_0x008b
            goto L_0x00b9
        L_0x008b:
            java.lang.String r4 = r4.trim()     // Catch:{ all -> 0x0098 }
            long r8 = java.lang.Long.parseLong(r4)     // Catch:{ all -> 0x0098 }
            java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x0098 }
            goto L_0x00ba
        L_0x0098:
            r4 = move-exception
            goto L_0x00ae
        L_0x009a:
            io.sentry.ILogger r4 = r3.getLogger()     // Catch:{ all -> 0x0098 }
            io.sentry.S1 r9 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0098 }
            java.lang.String r10 = "Last ANR marker does not exist. %s."
            java.lang.String r8 = r8.getAbsolutePath()     // Catch:{ all -> 0x0098 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0098 }
            r11[r6] = r8     // Catch:{ all -> 0x0098 }
            r4.h(r9, r10, r11)     // Catch:{ all -> 0x0098 }
            goto L_0x00b9
        L_0x00ae:
            io.sentry.ILogger r8 = r3.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.String r10 = "Error reading last ANR marker"
            r8.q(r9, r10, r4)
        L_0x00b9:
            r4 = r2
        L_0x00ba:
            java.util.Iterator r8 = r7.iterator()
        L_0x00be:
            boolean r9 = r8.hasNext()
            r10 = 6
            if (r9 == 0) goto L_0x00d7
            java.lang.Object r9 = r8.next()
            android.app.ApplicationExitInfo r9 = V.t0.e(r9)
            int r11 = r9.getReason()
            if (r11 != r10) goto L_0x00be
            r7.remove(r9)
            r2 = r9
        L_0x00d7:
            if (r2 != 0) goto L_0x00e8
            io.sentry.ILogger r0 = r3.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.DEBUG
            java.lang.String r2 = "No ANRs have been found in the historical exit reasons list."
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r0.h(r1, r2, r3)
            goto L_0x0179
        L_0x00e8:
            long r8 = r2.getTimestamp()
            int r11 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r11 >= 0) goto L_0x00ff
            io.sentry.ILogger r0 = r3.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.DEBUG
            java.lang.String r2 = "Latest ANR happened too long ago, returning early."
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r0.h(r1, r2, r3)
            goto L_0x0179
        L_0x00ff:
            if (r4 == 0) goto L_0x011b
            long r8 = r2.getTimestamp()
            long r11 = r4.longValue()
            int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r13 > 0) goto L_0x011b
            io.sentry.ILogger r0 = r3.getLogger()
            io.sentry.S1 r1 = io.sentry.S1.DEBUG
            java.lang.String r2 = "Latest ANR has already been reported, returning early."
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r0.h(r1, r2, r3)
            goto L_0x0179
        L_0x011b:
            boolean r8 = r3.isReportHistoricalAnrs()
            if (r8 == 0) goto L_0x0176
            java.util.Collections.reverse(r7)
            java.util.Iterator r7 = r7.iterator()
        L_0x0128:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0176
            java.lang.Object r8 = r7.next()
            android.app.ApplicationExitInfo r8 = V.t0.e(r8)
            int r9 = r8.getReason()
            if (r9 != r10) goto L_0x0128
            long r11 = r8.getTimestamp()
            int r9 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r9 >= 0) goto L_0x0154
            io.sentry.ILogger r9 = r3.getLogger()
            io.sentry.S1 r11 = io.sentry.S1.DEBUG
            java.lang.String r12 = "ANR happened too long ago %s."
            java.lang.Object[] r13 = new java.lang.Object[r5]
            r13[r6] = r8
            r9.h(r11, r12, r13)
            goto L_0x0128
        L_0x0154:
            if (r4 == 0) goto L_0x0172
            long r11 = r8.getTimestamp()
            long r13 = r4.longValue()
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 > 0) goto L_0x0172
            io.sentry.ILogger r9 = r3.getLogger()
            io.sentry.S1 r11 = io.sentry.S1.DEBUG
            java.lang.String r12 = "ANR has already been reported %s."
            java.lang.Object[] r13 = new java.lang.Object[r5]
            r13[r6] = r8
            r9.h(r11, r12, r13)
            goto L_0x0128
        L_0x0172:
            r15.a(r8, r6)
            goto L_0x0128
        L_0x0176:
            r15.a(r2, r5)
        L_0x0179:
            return
        L_0x017a:
            b3.Y0 r4 = (b3.Y0) r4
            b3.c1 r3 = (b3.C0343c1) r3
            r3.q(r4, r6, r0)
            r3.f8479f = r2
            java.lang.Object r0 = r3.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            U3.a r1 = new U3.a
            r1.<init>((b3.C0376n1) r0, (b3.Y0) r2)
            r0.A(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0340b1.run():void");
    }

    public C0340b1(Context context, SentryAndroidOptions sentryAndroidOptions, d dVar) {
        this.f8469c = context;
        this.f8470d = sentryAndroidOptions;
        dVar.getClass();
        this.f8468b = System.currentTimeMillis() - AnrV2Integration.f18243d;
    }
}
