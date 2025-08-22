package io.sentry.cache;

import C0.a;
import com.facebook.stetho.common.Utf8Charset;
import h4.h;
import io.sentry.C1191c0;
import io.sentry.C1219j1;
import io.sentry.C1245q;
import io.sentry.K1;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.util.d;
import io.sentry.v2;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;
import w.C1807a;

public class b implements c {

    /* renamed from: h  reason: collision with root package name */
    public static final Charset f18853h = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18854a;

    /* renamed from: b  reason: collision with root package name */
    public final d f18855b = new d(new a(this, 25));

    /* renamed from: c  reason: collision with root package name */
    public final File f18856c;

    /* renamed from: d  reason: collision with root package name */
    public final int f18857d;

    /* renamed from: e  reason: collision with root package name */
    public final CountDownLatch f18858e;

    /* renamed from: f  reason: collision with root package name */
    public final WeakHashMap f18859f;

    /* renamed from: g  reason: collision with root package name */
    public final io.sentry.util.a f18860g;

    /* JADX WARNING: type inference failed for: r4v3, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public b(m2 m2Var, String str, int i6) {
        u0.y(m2Var, "SentryOptions is required.");
        this.f18854a = m2Var;
        this.f18856c = new File(str);
        this.f18857d = i6;
        this.f18859f = new WeakHashMap();
        this.f18860g = new ReentrantLock();
        this.f18858e = new CountDownLatch(1);
    }

    public final File[] a() {
        File file = this.f18856c;
        if (!file.isDirectory() || !file.canWrite() || !file.canRead()) {
            this.f18854a.getLogger().h(S1.ERROR, "The directory for caching files is inaccessible.: %s", file.getAbsolutePath());
        } else {
            File[] listFiles = file.listFiles(new h(2));
            if (listFiles != null) {
                return listFiles;
            }
        }
        return new File[0];
    }

    public final File b(C1219j1 j1Var) {
        String str;
        C1245q a3 = this.f18860g.a();
        WeakHashMap weakHashMap = this.f18859f;
        try {
            if (weakHashMap.containsKey(j1Var)) {
                str = (String) weakHashMap.get(j1Var);
            } else {
                String concat = C1807a.m().concat(".envelope");
                weakHashMap.put(j1Var, concat);
                str = concat;
            }
            File file = new File(this.f18856c.getAbsolutePath(), str);
            a3.close();
            return file;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final C1219j1 c(File file) {
        BufferedInputStream bufferedInputStream;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            C1219j1 d9 = ((C1191c0) this.f18855b.a()).d(bufferedInputStream);
            bufferedInputStream.close();
            return d9;
        } catch (IOException e9) {
            this.f18854a.getLogger().q(S1.ERROR, "Failed to deserialize the envelope.", e9);
            return null;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x018d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(io.sentry.C1219j1 r23, io.sentry.F r24) {
        /*
            r22 = this;
            r1 = r22
            r2 = r23
            r3 = 0
            r4 = 1
            java.lang.String r0 = "Envelope is required."
            k4.u0.y(r2, r0)
            java.io.File[] r5 = r22.a()
            int r0 = r5.length
            io.sentry.m2 r6 = r1.f18854a
            io.sentry.util.d r8 = r1.f18855b
            int r9 = r1.f18857d
            if (r0 < r9) goto L_0x0237
            io.sentry.ILogger r10 = r6.getLogger()
            io.sentry.S1 r11 = io.sentry.S1.WARNING
            java.lang.String r12 = "Cache folder if full (respecting maxSize). Rotating files"
            java.lang.Object[] r13 = new java.lang.Object[r3]
            r10.h(r11, r12, r13)
            int r9 = r0 - r9
            int r9 = r9 + r4
            int r10 = r5.length
            if (r10 <= r4) goto L_0x0034
            S.a r10 = new S.a
            r11 = 6
            r10.<init>(r11)
            java.util.Arrays.sort(r5, r10)
        L_0x0034:
            java.lang.Object[] r0 = java.util.Arrays.copyOfRange(r5, r9, r0)
            r10 = r0
            java.io.File[] r10 = (java.io.File[]) r10
            r11 = 0
        L_0x003c:
            if (r11 >= r9) goto L_0x0237
            r12 = r5[r11]
            io.sentry.j1 r0 = r1.c(r12)
            java.lang.String r13 = "File can't be deleted: %s"
            if (r0 == 0) goto L_0x020b
            java.lang.Object r14 = r0.f19016c
            java.util.List r14 = (java.util.List) r14
            java.util.Iterator r15 = r14.iterator()
            boolean r15 = r15.hasNext()
            if (r15 != 0) goto L_0x0058
            goto L_0x020b
        L_0x0058:
            io.sentry.clientreport.f r15 = r6.getClientReportRecorder()
            io.sentry.clientreport.d r7 = io.sentry.clientreport.d.CACHE_OVERFLOW
            r15.k(r7, r0)
            java.util.Iterator r0 = r14.iterator()
        L_0x0065:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L_0x0087
            java.lang.Object r7 = r0.next()
            io.sentry.K1 r7 = (io.sentry.K1) r7
            if (r7 != 0) goto L_0x0075
            r14 = 0
            goto L_0x007f
        L_0x0075:
            io.sentry.L1 r14 = r7.f18105a
            io.sentry.R1 r14 = r14.f18113e
            io.sentry.R1 r15 = io.sentry.R1.Session
            boolean r14 = r14.equals(r15)
        L_0x007f:
            if (r14 != 0) goto L_0x0082
            goto L_0x0065
        L_0x0082:
            io.sentry.v2 r0 = r1.f(r7)
            goto L_0x0088
        L_0x0087:
            r0 = 0
        L_0x0088:
            if (r0 == 0) goto L_0x020b
            io.sentry.u2 r7 = r0.f19483g
            io.sentry.u2 r14 = io.sentry.u2.Ok
            boolean r7 = r7.equals(r14)
            java.lang.String r14 = r0.f19481e
            if (r7 != 0) goto L_0x0098
        L_0x0096:
            r7 = 0
            goto L_0x009b
        L_0x0098:
            if (r14 == 0) goto L_0x0096
            r7 = 1
        L_0x009b:
            if (r7 != 0) goto L_0x009f
            goto L_0x020b
        L_0x009f:
            java.lang.Boolean r0 = r0.f19482f
            if (r0 == 0) goto L_0x020b
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x00ab
            goto L_0x020b
        L_0x00ab:
            int r7 = r10.length
            r15 = 0
        L_0x00ad:
            if (r15 >= r7) goto L_0x020b
            r3 = r10[r15]
            io.sentry.j1 r4 = r1.c(r3)
            if (r4 == 0) goto L_0x00c7
            java.lang.Object r0 = r4.f19016c
            r16 = r0
            java.util.List r16 = (java.util.List) r16
            java.util.Iterator r0 = r16.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L_0x00d2
        L_0x00c7:
            r18 = r5
            r17 = r7
            r19 = r9
            r21 = r10
        L_0x00cf:
            r3 = 1
            goto L_0x01fe
        L_0x00d2:
            java.util.Iterator r0 = r16.iterator()
        L_0x00d6:
            boolean r17 = r0.hasNext()
            if (r17 == 0) goto L_0x0182
            java.lang.Object r17 = r0.next()
            r18 = r5
            r5 = r17
            io.sentry.K1 r5 = (io.sentry.K1) r5
            if (r5 != 0) goto L_0x00ee
            r17 = r7
            r19 = r9
            r7 = 0
            goto L_0x00fc
        L_0x00ee:
            r17 = r7
            io.sentry.L1 r7 = r5.f18105a
            io.sentry.R1 r7 = r7.f18113e
            r19 = r9
            io.sentry.R1 r9 = io.sentry.R1.Session
            boolean r7 = r7.equals(r9)
        L_0x00fc:
            if (r7 != 0) goto L_0x0105
        L_0x00fe:
            r7 = r17
            r5 = r18
            r9 = r19
            goto L_0x00d6
        L_0x0105:
            io.sentry.v2 r5 = r1.f(r5)
            if (r5 == 0) goto L_0x00fe
            io.sentry.u2 r7 = r5.f19483g
            io.sentry.u2 r9 = io.sentry.u2.Ok
            boolean r7 = r7.equals(r9)
            java.lang.String r9 = r5.f19481e
            if (r7 != 0) goto L_0x0119
        L_0x0117:
            r7 = 0
            goto L_0x011c
        L_0x0119:
            if (r9 == 0) goto L_0x0117
            r7 = 1
        L_0x011c:
            if (r7 != 0) goto L_0x011f
            goto L_0x00fe
        L_0x011f:
            java.lang.Boolean r7 = r5.f19482f
            if (r7 == 0) goto L_0x013e
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x013e
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r4 = 0
            r5[r4] = r14
            java.lang.String r4 = "Session %s has 2 times the init flag."
            r0.h(r3, r4, r5)
        L_0x013a:
            r21 = r10
            goto L_0x0211
        L_0x013e:
            if (r14 == 0) goto L_0x0176
            boolean r7 = r14.equals(r9)
            if (r7 == 0) goto L_0x0176
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r5.f19482f = r7
            java.lang.Object r7 = r8.a()     // Catch:{ IOException -> 0x015c }
            io.sentry.c0 r7 = (io.sentry.C1191c0) r7     // Catch:{ IOException -> 0x015c }
            io.sentry.K1 r5 = io.sentry.K1.d(r7, r5)     // Catch:{ IOException -> 0x015c }
            r0.remove()     // Catch:{ IOException -> 0x015a }
            r21 = r10
            goto L_0x018b
        L_0x015a:
            r0 = move-exception
            goto L_0x015e
        L_0x015c:
            r0 = move-exception
            r5 = 0
        L_0x015e:
            io.sentry.ILogger r7 = r6.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            r20 = r5
            r21 = r10
            r5 = 1
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r5 = 0
            r10[r5] = r14
            java.lang.String r5 = "Failed to create new envelope item for the session %s"
            r7.m(r9, r0, r5, r10)
            r5 = r20
            goto L_0x018b
        L_0x0176:
            r21 = r10
            r7 = r17
            r5 = r18
            r9 = r19
            r10 = r21
            goto L_0x00d6
        L_0x0182:
            r18 = r5
            r17 = r7
            r19 = r9
            r21 = r10
            r5 = 0
        L_0x018b:
            if (r5 == 0) goto L_0x00cf
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r16.iterator()
        L_0x0196:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x01a6
            java.lang.Object r9 = r7.next()
            io.sentry.K1 r9 = (io.sentry.K1) r9
            r0.add(r9)
            goto L_0x0196
        L_0x01a6:
            r0.add(r5)
            io.sentry.j1 r5 = new io.sentry.j1
            java.lang.Object r4 = r4.f19015b
            io.sentry.G1 r4 = (io.sentry.G1) r4
            r5.<init>((io.sentry.G1) r4, (java.util.List) r0)
            long r9 = r3.lastModified()
            boolean r0 = r3.delete()
            if (r0 != 0) goto L_0x01cf
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.WARNING
            java.lang.String r7 = r3.getAbsolutePath()
            r14 = 1
            java.lang.Object[] r15 = new java.lang.Object[r14]
            r14 = 0
            r15[r14] = r7
            r0.h(r4, r13, r15)
        L_0x01cf:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x01e4 }
            r4.<init>(r3)     // Catch:{ all -> 0x01e4 }
            java.lang.Object r0 = r8.a()     // Catch:{ all -> 0x01e6 }
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0     // Catch:{ all -> 0x01e6 }
            r0.b(r5, r4)     // Catch:{ all -> 0x01e6 }
            r3.setLastModified(r9)     // Catch:{ all -> 0x01e6 }
            r4.close()     // Catch:{ all -> 0x01e4 }
            goto L_0x0211
        L_0x01e4:
            r0 = move-exception
            goto L_0x01f2
        L_0x01e6:
            r0 = move-exception
            r3 = r0
            r4.close()     // Catch:{ all -> 0x01ec }
            goto L_0x01f1
        L_0x01ec:
            r0 = move-exception
            r4 = r0
            r3.addSuppressed(r4)     // Catch:{ all -> 0x01e4 }
        L_0x01f1:
            throw r3     // Catch:{ all -> 0x01e4 }
        L_0x01f2:
            io.sentry.ILogger r3 = r6.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r5 = "Failed to serialize the new envelope to the disk."
            r3.q(r4, r5, r0)
            goto L_0x0211
        L_0x01fe:
            int r15 = r15 + r3
            r7 = r17
            r5 = r18
            r9 = r19
            r10 = r21
            r3 = 0
            r4 = 1
            goto L_0x00ad
        L_0x020b:
            r18 = r5
            r19 = r9
            goto L_0x013a
        L_0x0211:
            boolean r0 = r12.delete()
            if (r0 != 0) goto L_0x022b
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.WARNING
            java.lang.String r4 = r12.getAbsolutePath()
            r5 = 1
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r9 = 0
            r7[r9] = r4
            r0.h(r3, r13, r7)
            goto L_0x022c
        L_0x022b:
            r5 = 1
        L_0x022c:
            int r11 = r11 + r5
            r5 = r18
            r9 = r19
            r10 = r21
            r3 = 0
            r4 = 1
            goto L_0x003c
        L_0x0237:
            java.io.File r0 = r1.f18856c
            java.lang.String r3 = r0.getAbsolutePath()
            java.io.File r4 = new java.io.File
            java.lang.String r5 = "session.json"
            r4.<init>(r3, r5)
            java.lang.String r3 = r0.getAbsolutePath()
            java.io.File r5 = new java.io.File
            java.lang.String r7 = "previous_session.json"
            r5.<init>(r3, r7)
            java.lang.Class<io.sentry.hints.h> r3 = io.sentry.hints.h.class
            r9 = r24
            boolean r3 = com.google.android.gms.internal.measurement.A1.o(r9, r3)
            if (r3 == 0) goto L_0x026d
            boolean r3 = r4.delete()
            if (r3 != 0) goto L_0x026d
            io.sentry.ILogger r3 = r6.getLogger()
            io.sentry.S1 r10 = io.sentry.S1.WARNING
            java.lang.String r11 = "Current envelope doesn't exist."
            r12 = 0
            java.lang.Object[] r13 = new java.lang.Object[r12]
            r3.h(r10, r11, r13)
        L_0x026d:
            java.lang.Object r3 = com.google.android.gms.internal.measurement.A1.m(r24)
            java.lang.Class<io.sentry.hints.a> r10 = io.sentry.hints.a.class
            boolean r3 = r10.isInstance(r3)
            java.lang.Class<io.sentry.v2> r10 = io.sentry.v2.class
            java.nio.charset.Charset r11 = f18853h
            if (r3 == 0) goto L_0x0330
            java.lang.Object r3 = com.google.android.gms.internal.measurement.A1.m(r24)
            boolean r12 = r3 instanceof io.sentry.hints.a
            if (r12 == 0) goto L_0x0330
            java.lang.String r0 = r0.getAbsolutePath()
            java.io.File r12 = new java.io.File
            r12.<init>(r0, r7)
            boolean r0 = r12.exists()
            if (r0 == 0) goto L_0x0322
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r7 = io.sentry.S1.WARNING
            java.lang.String r13 = "Previous session is not ended, we'd need to end it."
            r14 = 0
            java.lang.Object[] r15 = new java.lang.Object[r14]
            r0.h(r7, r13, r15)
            java.io.BufferedReader r13 = new java.io.BufferedReader     // Catch:{ all -> 0x02f7 }
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch:{ all -> 0x02f7 }
            java.io.FileInputStream r14 = new java.io.FileInputStream     // Catch:{ all -> 0x02f7 }
            r14.<init>(r12)     // Catch:{ all -> 0x02f7 }
            r0.<init>(r14, r11)     // Catch:{ all -> 0x02f7 }
            r13.<init>(r0)     // Catch:{ all -> 0x02f7 }
            java.lang.Object r0 = r8.a()     // Catch:{ all -> 0x02e4 }
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0     // Catch:{ all -> 0x02e4 }
            java.lang.Object r0 = r0.a(r13, r10)     // Catch:{ all -> 0x02e4 }
            io.sentry.v2 r0 = (io.sentry.v2) r0     // Catch:{ all -> 0x02e4 }
            if (r0 == 0) goto L_0x02f3
            io.sentry.hints.a r3 = (io.sentry.hints.a) r3     // Catch:{ all -> 0x02e4 }
            java.lang.Long r14 = r3.b()     // Catch:{ all -> 0x02e4 }
            if (r14 == 0) goto L_0x02f9
            long r14 = r14.longValue()     // Catch:{ all -> 0x02e4 }
            java.util.Date r14 = k4.u0.g(r14)     // Catch:{ all -> 0x02e4 }
            java.util.Date r15 = r0.f19477a     // Catch:{ all -> 0x02e4 }
            if (r15 != 0) goto L_0x02d5
            r15 = 0
            goto L_0x02db
        L_0x02d5:
            java.lang.Object r15 = r15.clone()     // Catch:{ all -> 0x02e4 }
            java.util.Date r15 = (java.util.Date) r15     // Catch:{ all -> 0x02e4 }
        L_0x02db:
            if (r15 == 0) goto L_0x02e7
            boolean r15 = r14.before(r15)     // Catch:{ all -> 0x02e4 }
            if (r15 == 0) goto L_0x02fa
            goto L_0x02e7
        L_0x02e4:
            r0 = move-exception
            r3 = r0
            goto L_0x030c
        L_0x02e7:
            io.sentry.ILogger r0 = r6.getLogger()     // Catch:{ all -> 0x02e4 }
            java.lang.String r3 = "Abnormal exit happened before previous session start, not ending the session."
            r12 = 0
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x02e4 }
            r0.h(r7, r3, r14)     // Catch:{ all -> 0x02e4 }
        L_0x02f3:
            r13.close()     // Catch:{ all -> 0x02f7 }
            goto L_0x0330
        L_0x02f7:
            r0 = move-exception
            goto L_0x0316
        L_0x02f9:
            r14 = 0
        L_0x02fa:
            java.lang.String r3 = r3.e()     // Catch:{ all -> 0x02e4 }
            io.sentry.u2 r7 = io.sentry.u2.Abnormal     // Catch:{ all -> 0x02e4 }
            r9 = 1
            r15 = 0
            r0.c(r7, r15, r9, r3)     // Catch:{ all -> 0x02e4 }
            r0.b(r14)     // Catch:{ all -> 0x02e4 }
            r1.h(r12, r0)     // Catch:{ all -> 0x02e4 }
            goto L_0x02f3
        L_0x030c:
            r13.close()     // Catch:{ all -> 0x0310 }
            goto L_0x0315
        L_0x0310:
            r0 = move-exception
            r7 = r0
            r3.addSuppressed(r7)     // Catch:{ all -> 0x02f7 }
        L_0x0315:
            throw r3     // Catch:{ all -> 0x02f7 }
        L_0x0316:
            io.sentry.ILogger r3 = r6.getLogger()
            io.sentry.S1 r7 = io.sentry.S1.ERROR
            java.lang.String r9 = "Error processing previous session."
            r3.q(r7, r9, r0)
            goto L_0x0330
        L_0x0322:
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.DEBUG
            java.lang.String r7 = "No previous session file to end."
            r9 = 0
            java.lang.Object[] r12 = new java.lang.Object[r9]
            r0.h(r3, r7, r12)
        L_0x0330:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r24)
            java.lang.Class<io.sentry.hints.i> r3 = io.sentry.hints.i.class
            boolean r0 = r3.isInstance(r0)
            java.lang.String r3 = "last_crash"
            if (r0 == 0) goto L_0x04a7
            boolean r0 = r4.exists()
            if (r0 == 0) goto L_0x0391
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r7 = io.sentry.S1.WARNING
            java.lang.String r9 = "Current session is not ended, we'd need to end it."
            r12 = 0
            java.lang.Object[] r13 = new java.lang.Object[r12]
            r0.h(r7, r9, r13)
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ all -> 0x037a }
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch:{ all -> 0x037a }
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ all -> 0x037a }
            r9.<init>(r4)     // Catch:{ all -> 0x037a }
            r0.<init>(r9, r11)     // Catch:{ all -> 0x037a }
            r7.<init>(r0)     // Catch:{ all -> 0x037a }
            java.lang.Object r0 = r8.a()     // Catch:{ all -> 0x0373 }
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0     // Catch:{ all -> 0x0373 }
            java.lang.Object r0 = r0.a(r7, r10)     // Catch:{ all -> 0x0373 }
            io.sentry.v2 r0 = (io.sentry.v2) r0     // Catch:{ all -> 0x0373 }
            if (r0 == 0) goto L_0x0376
            r1.h(r5, r0)     // Catch:{ all -> 0x0373 }
            goto L_0x0376
        L_0x0373:
            r0 = move-exception
            r5 = r0
            goto L_0x037c
        L_0x0376:
            r7.close()     // Catch:{ all -> 0x037a }
            goto L_0x0391
        L_0x037a:
            r0 = move-exception
            goto L_0x0386
        L_0x037c:
            r7.close()     // Catch:{ all -> 0x0380 }
            goto L_0x0385
        L_0x0380:
            r0 = move-exception
            r7 = r0
            r5.addSuppressed(r7)     // Catch:{ all -> 0x037a }
        L_0x0385:
            throw r5     // Catch:{ all -> 0x037a }
        L_0x0386:
            io.sentry.ILogger r5 = r6.getLogger()
            io.sentry.S1 r7 = io.sentry.S1.ERROR
            java.lang.String r9 = "Error processing session."
            r5.q(r7, r9, r0)
        L_0x0391:
            java.lang.Object r0 = r2.f19016c
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r5 = r0.iterator()
            boolean r5 = r5.hasNext()
            if (r5 == 0) goto L_0x0424
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            io.sentry.K1 r0 = (io.sentry.K1) r0
            io.sentry.R1 r5 = io.sentry.R1.Session
            io.sentry.L1 r7 = r0.f18105a
            io.sentry.R1 r7 = r7.f18113e
            boolean r5 = r5.equals(r7)
            io.sentry.L1 r7 = r0.f18105a
            if (r5 == 0) goto L_0x0410
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ all -> 0x03f8 }
            java.io.InputStreamReader r9 = new java.io.InputStreamReader     // Catch:{ all -> 0x03f8 }
            java.io.ByteArrayInputStream r12 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x03f8 }
            byte[] r0 = r0.f()     // Catch:{ all -> 0x03f8 }
            r12.<init>(r0)     // Catch:{ all -> 0x03f8 }
            r9.<init>(r12, r11)     // Catch:{ all -> 0x03f8 }
            r5.<init>(r9)     // Catch:{ all -> 0x03f8 }
            java.lang.Object r0 = r8.a()     // Catch:{ all -> 0x03ec }
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0     // Catch:{ all -> 0x03ec }
            java.lang.Object r0 = r0.a(r5, r10)     // Catch:{ all -> 0x03ec }
            io.sentry.v2 r0 = (io.sentry.v2) r0     // Catch:{ all -> 0x03ec }
            if (r0 != 0) goto L_0x03ef
            io.sentry.ILogger r0 = r6.getLogger()     // Catch:{ all -> 0x03ec }
            io.sentry.S1 r4 = io.sentry.S1.ERROR     // Catch:{ all -> 0x03ec }
            java.lang.String r9 = "Item of type %s returned null by the parser."
            io.sentry.R1 r7 = r7.f18113e     // Catch:{ all -> 0x03ec }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x03ec }
            r10 = 0
            r12[r10] = r7     // Catch:{ all -> 0x03ec }
            r0.h(r4, r9, r12)     // Catch:{ all -> 0x03ec }
            goto L_0x03f2
        L_0x03ec:
            r0 = move-exception
            r4 = r0
            goto L_0x03fa
        L_0x03ef:
            r1.h(r4, r0)     // Catch:{ all -> 0x03ec }
        L_0x03f2:
            r5.close()     // Catch:{ all -> 0x03f8 }
        L_0x03f5:
            r7 = 1
            r10 = 0
            goto L_0x0439
        L_0x03f8:
            r0 = move-exception
            goto L_0x0404
        L_0x03fa:
            r5.close()     // Catch:{ all -> 0x03fe }
            goto L_0x0403
        L_0x03fe:
            r0 = move-exception
            r5 = r0
            r4.addSuppressed(r5)     // Catch:{ all -> 0x03f8 }
        L_0x0403:
            throw r4     // Catch:{ all -> 0x03f8 }
        L_0x0404:
            io.sentry.ILogger r4 = r6.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r7 = "Item failed to process."
            r4.q(r5, r7, r0)
            goto L_0x03f5
        L_0x0410:
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.INFO
            io.sentry.R1 r5 = r7.f18113e
            r7 = 1
            java.lang.Object[] r9 = new java.lang.Object[r7]
            r10 = 0
            r9[r10] = r5
            java.lang.String r5 = "Current envelope has a different envelope type %s"
            r0.h(r4, r5, r9)
            goto L_0x0439
        L_0x0424:
            r7 = 1
            r10 = 0
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.INFO
            java.lang.String r4 = r4.getAbsolutePath()
            java.lang.Object[] r9 = new java.lang.Object[r7]
            r9[r10] = r4
            java.lang.String r4 = "Current envelope %s is empty"
            r0.h(r5, r4, r9)
        L_0x0439:
            java.io.File r0 = new java.io.File
            java.lang.String r4 = r6.getCacheDirPath()
            java.lang.String r5 = ".sentry-native/last_crash"
            r0.<init>(r4, r5)
            boolean r0 = r0.exists()
            if (r0 != 0) goto L_0x0481
            java.io.File r0 = new java.io.File
            java.lang.String r4 = r6.getCacheDirPath()
            r0.<init>(r4, r3)
            boolean r4 = r0.exists()
            if (r4 == 0) goto L_0x0481
            io.sentry.ILogger r4 = r6.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.INFO
            java.lang.String r7 = "Crash marker file exists, crashedLastRun will return true."
            r9 = 0
            java.lang.Object[] r10 = new java.lang.Object[r9]
            r4.h(r5, r7, r10)
            boolean r4 = r0.delete()
            if (r4 != 0) goto L_0x0481
            io.sentry.ILogger r4 = r6.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r0 = r0.getAbsolutePath()
            r7 = 1
            java.lang.Object[] r10 = new java.lang.Object[r7]
            r10[r9] = r0
            java.lang.String r0 = "Failed to delete the crash marker file. %s."
            r4.h(r5, r0, r10)
        L_0x0481:
            io.sentry.D1 r0 = io.sentry.D1.f18033c
            io.sentry.util.a r4 = r0.f18035b
            io.sentry.q r4 = r4.a()
            boolean r5 = r0.f18034a     // Catch:{ all -> 0x0491 }
            if (r5 != 0) goto L_0x0494
            r5 = 1
            r0.f18034a = r5     // Catch:{ all -> 0x0491 }
            goto L_0x0494
        L_0x0491:
            r0 = move-exception
            r2 = r0
            goto L_0x049d
        L_0x0494:
            r4.close()
            java.util.concurrent.CountDownLatch r0 = r1.f18858e
            r0.countDown()
            goto L_0x04a7
        L_0x049d:
            r4.close()     // Catch:{ all -> 0x04a1 }
            goto L_0x04a6
        L_0x04a1:
            r0 = move-exception
            r3 = r0
            r2.addSuppressed(r3)
        L_0x04a6:
            throw r2
        L_0x04a7:
            java.io.File r4 = r22.b(r23)
            boolean r0 = r4.exists()
            if (r0 == 0) goto L_0x04c7
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.WARNING
            java.lang.String r3 = r4.getAbsolutePath()
            r5 = 1
            java.lang.Object[] r4 = new java.lang.Object[r5]
            r7 = 0
            r4[r7] = r3
            java.lang.String r3 = "Not adding Envelope to offline storage because it already exists: %s"
            r0.h(r2, r3, r4)
            return
        L_0x04c7:
            r5 = 1
            r7 = 0
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.DEBUG
            java.lang.String r10 = r4.getAbsolutePath()
            java.lang.Object[] r12 = new java.lang.Object[r5]
            r12[r7] = r10
            java.lang.String r10 = "Adding Envelope to offline storage: %s"
            r0.h(r9, r10, r12)
            boolean r0 = r4.exists()
            if (r0 == 0) goto L_0x050c
            io.sentry.ILogger r0 = r6.getLogger()
            java.lang.String r10 = r4.getAbsolutePath()
            java.lang.Object[] r12 = new java.lang.Object[r5]
            r12[r7] = r10
            java.lang.String r10 = "Overwriting envelope to offline storage: %s"
            r0.h(r9, r10, r12)
            boolean r0 = r4.delete()
            if (r0 != 0) goto L_0x050c
            io.sentry.ILogger r0 = r6.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.String r10 = r4.getAbsolutePath()
            java.lang.Object[] r12 = new java.lang.Object[r5]
            r12[r7] = r10
            java.lang.String r5 = "Failed to delete: %s"
            r0.h(r9, r5, r12)
        L_0x050c:
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ all -> 0x051e }
            r5.<init>(r4)     // Catch:{ all -> 0x051e }
            java.lang.Object r0 = r8.a()     // Catch:{ all -> 0x0520 }
            io.sentry.c0 r0 = (io.sentry.C1191c0) r0     // Catch:{ all -> 0x0520 }
            r0.b(r2, r5)     // Catch:{ all -> 0x0520 }
            r5.close()     // Catch:{ all -> 0x051e }
            goto L_0x0541
        L_0x051e:
            r0 = move-exception
            goto L_0x052c
        L_0x0520:
            r0 = move-exception
            r2 = r0
            r5.close()     // Catch:{ all -> 0x0526 }
            goto L_0x052b
        L_0x0526:
            r0 = move-exception
            r5 = r0
            r2.addSuppressed(r5)     // Catch:{ all -> 0x051e }
        L_0x052b:
            throw r2     // Catch:{ all -> 0x051e }
        L_0x052c:
            io.sentry.ILogger r2 = r6.getLogger()
            io.sentry.S1 r5 = io.sentry.S1.ERROR
            java.lang.String r4 = r4.getAbsolutePath()
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r8 = 0
            r7[r8] = r4
            java.lang.String r4 = "Error writing Envelope %s to offline storage"
            r2.m(r5, r0, r4, r7)
        L_0x0541:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.A1.m(r24)
            java.lang.Class<io.sentry.G2> r2 = io.sentry.G2.class
            boolean r0 = r2.isInstance(r0)
            if (r0 == 0) goto L_0x058a
            java.io.File r0 = new java.io.File
            java.lang.String r2 = r6.getCacheDirPath()
            r0.<init>(r2, r3)
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x0571 }
            r2.<init>(r0)     // Catch:{ all -> 0x0571 }
            java.util.Date r0 = k4.u0.f()     // Catch:{ all -> 0x0573 }
            java.lang.String r0 = k4.u0.l(r0)     // Catch:{ all -> 0x0573 }
            byte[] r0 = r0.getBytes(r11)     // Catch:{ all -> 0x0573 }
            r2.write(r0)     // Catch:{ all -> 0x0573 }
            r2.flush()     // Catch:{ all -> 0x0573 }
            r2.close()     // Catch:{ all -> 0x0571 }
            goto L_0x058a
        L_0x0571:
            r0 = move-exception
            goto L_0x057f
        L_0x0573:
            r0 = move-exception
            r3 = r0
            r2.close()     // Catch:{ all -> 0x0579 }
            goto L_0x057e
        L_0x0579:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ all -> 0x0571 }
        L_0x057e:
            throw r3     // Catch:{ all -> 0x0571 }
        L_0x057f:
            io.sentry.ILogger r2 = r6.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r4 = "Error writing the crash marker file to the disk"
            r2.q(r3, r4, r0)
        L_0x058a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.cache.b.d(io.sentry.j1, io.sentry.F):void");
    }

    public final void e(C1219j1 j1Var) {
        u0.y(j1Var, "Envelope is required.");
        File b9 = b(j1Var);
        boolean exists = b9.exists();
        m2 m2Var = this.f18854a;
        if (exists) {
            m2Var.getLogger().h(S1.DEBUG, "Discarding envelope from cache: %s", b9.getAbsolutePath());
            if (!b9.delete()) {
                m2Var.getLogger().h(S1.ERROR, "Failed to delete envelope: %s", b9.getAbsolutePath());
                return;
            }
            return;
        }
        m2Var.getLogger().h(S1.DEBUG, "Envelope was not cached: %s", b9.getAbsolutePath());
    }

    public final v2 f(K1 k12) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(k12.f()), f18853h));
            v2 v2Var = (v2) ((C1191c0) this.f18855b.a()).a(bufferedReader, v2.class);
            bufferedReader.close();
            return v2Var;
        } catch (Throwable th) {
            this.f18854a.getLogger().q(S1.ERROR, "Failed to deserialize the session.", th);
            return null;
        }
        throw th;
    }

    public final boolean g() {
        m2 m2Var = this.f18854a;
        try {
            return this.f18858e.await(m2Var.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            m2Var.getLogger().h(S1.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    public final void h(File file, v2 v2Var) {
        FileOutputStream fileOutputStream;
        BufferedWriter bufferedWriter;
        boolean exists = file.exists();
        m2 m2Var = this.f18854a;
        String str = v2Var.f19481e;
        if (exists) {
            m2Var.getLogger().h(S1.DEBUG, "Overwriting session to offline storage: %s", str);
            if (!file.delete()) {
                m2Var.getLogger().h(S1.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f18853h));
            ((C1191c0) this.f18855b.a()).e(v2Var, bufferedWriter);
            bufferedWriter.close();
            fileOutputStream.close();
            return;
            throw th;
            throw th;
        } catch (Throwable th) {
            m2Var.getLogger().m(S1.ERROR, th, "Error writing Session to offline storage: %s", str);
        }
    }

    public final Iterator iterator() {
        BufferedInputStream bufferedInputStream;
        m2 m2Var = this.f18854a;
        File[] a3 = a();
        ArrayList arrayList = new ArrayList(a3.length);
        for (File file : a3) {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                arrayList.add(((C1191c0) this.f18855b.a()).d(bufferedInputStream));
                bufferedInputStream.close();
            } catch (FileNotFoundException unused) {
                m2Var.getLogger().h(S1.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e9) {
                m2Var.getLogger().q(S1.ERROR, "Error while reading cached envelope from file " + file.getAbsolutePath(), e9);
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return arrayList.iterator();
        throw th;
    }
}
