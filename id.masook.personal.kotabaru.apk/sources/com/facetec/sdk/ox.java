package com.facetec.sdk;

import android.content.Context;
import android.os.SystemClock;
import com.facetec.sdk.bu;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

public final class ox implements Closeable, Flushable {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private int f12378a;

    /* renamed from: b  reason: collision with root package name */
    private long f12379b;

    /* renamed from: c  reason: collision with root package name */
    private ra f12380c;

    /* renamed from: d  reason: collision with root package name */
    private long f12381d;

    /* renamed from: e  reason: collision with root package name */
    private qe f12382e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12383f;

    /* renamed from: g  reason: collision with root package name */
    private int f12384g;

    /* renamed from: h  reason: collision with root package name */
    private LinkedHashMap<String, d> f12385h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f12386i;
    private boolean j;

    /* renamed from: n  reason: collision with root package name */
    private final Executor f12387n;

    /* renamed from: o  reason: collision with root package name */
    private final Runnable f12388o;

    public final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: f  reason: collision with root package name */
        private static int f12389f = 0;

        /* renamed from: g  reason: collision with root package name */
        private static int f12390g = 1;

        /* renamed from: h  reason: collision with root package name */
        public static int f12391h;
        public static int j;

        /* renamed from: a  reason: collision with root package name */
        final String f12392a;

        /* renamed from: b  reason: collision with root package name */
        final File[] f12393b;

        /* renamed from: c  reason: collision with root package name */
        final File[] f12394c;

        /* renamed from: d  reason: collision with root package name */
        final long[] f12395d;

        /* renamed from: e  reason: collision with root package name */
        boolean f12396e;

        /* renamed from: i  reason: collision with root package name */
        e f12397i;

        static {
            init$0();
        }

        public static int c() {
            int i6 = f12391h;
            int i9 = i6 % 7755096;
            f12391h = i6 + 1;
            if (i9 != 0) {
                return j;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            j = uptimeMillis;
            return uptimeMillis;
        }

        public static void d(long j5, long j9) {
            Object obj;
            int i6 = -2 - ((f12389f + 30) ^ -1);
            f12390g = i6 % 128;
            Class<bu.a> cls = bu.a.class;
            if (i6 % 2 == 0) {
                obj = cls.getField("a").get((Object) null);
                int i9 = 29 / 0;
            } else {
                obj = cls.getField("a").get((Object) null);
            }
            int i10 = f12390g;
            int i11 = i10 & 29;
            int i12 = -(-((29 ^ i10) | i11));
            f12389f = (((i11 | i12) << 1) - (i12 ^ i11)) % 128;
            try {
                Object[] objArr = new Object[2];
                objArr[1] = obj;
                objArr[0] = null;
                byte[] bArr = $$a;
                byte b9 = bArr[9];
                byte b10 = (byte) (-b9);
                Object[] objArr2 = new Object[1];
                k(b10, (byte) (b10 - 1), (byte) (-b9), objArr2);
                Class<?> cls2 = Class.forName((String) objArr2[0]);
                byte b11 = bArr[9];
                byte b12 = (byte) (-b11);
                Object[] objArr3 = new Object[1];
                k((byte) (b11 + 1), b12, (byte) (b12 - 1), objArr3);
                Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                method.setAccessible(true);
                method.invoke((Object) null, objArr);
                int i13 = f12389f;
                f12390g = ((((i13 | 36) << 1) - (i13 ^ 36)) - 1) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        public static void init$0() {
            $$a = new byte[]{63, 102, -25, 77, 9, -5, -66, 53, -8, -1, -1, 12, -18, -5, -56, 66, -18, 4, -64, Framer.STDOUT_FRAME_PREFIX, 16};
            $$b = 221;
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void k(byte r6, byte r7, byte r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 17
                int r8 = 20 - r8
                int r7 = r7 * 2
                int r7 = 99 - r7
                int r6 = r6 * 17
                int r6 = r6 + 1
                byte[] r0 = $$a
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L_0x0017
                r3 = r0
                r4 = 0
                r0 = r8
                goto L_0x0030
            L_0x0017:
                r3 = 0
            L_0x0018:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L_0x0029
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L_0x0029:
                byte r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L_0x0030:
                int r7 = r7 + r8
                int r7 = r7 + 3
                r8 = r0
                r0 = r3
                r3 = r4
                goto L_0x0018
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ox.d.k(byte, byte, byte, java.lang.Object[]):void");
        }
    }

    public final class e {

        /* renamed from: d  reason: collision with root package name */
        public static int f12398d;

        /* renamed from: e  reason: collision with root package name */
        public static int f12399e;

        /* renamed from: a  reason: collision with root package name */
        boolean f12400a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ox f12401b;

        /* renamed from: c  reason: collision with root package name */
        final d f12402c;

        public static int d() {
            int i6 = f12399e;
            int i9 = i6 % 9111277;
            f12399e = i6 + 1;
            if (i9 != 0) {
                return f12398d;
            }
            int maxMemory = (int) Runtime.getRuntime().maxMemory();
            f12398d = maxMemory;
            return maxMemory;
        }
    }

    static {
        init$0();
        Pattern.compile("[a-z0-9_-]{1,120}");
    }

    private synchronized void a() {
        if (e()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private boolean c() {
        int i6 = this.f12384g;
        if (i6 < 2000 || i6 < this.f12385h.size()) {
            return false;
        }
        return true;
    }

    private void d() {
        while (this.f12381d > this.f12379b) {
            e(this.f12385h.values().iterator().next());
        }
        this.f12383f = false;
    }

    private synchronized void e(e eVar) {
        try {
            d dVar = eVar.f12402c;
            if (dVar.f12397i == eVar) {
                for (int i6 = 0; i6 < this.f12378a; i6++) {
                    this.f12382e.e(dVar.f12393b[i6]);
                }
                this.f12384g++;
                dVar.f12397i = null;
                if (dVar.f12396e) {
                    dVar.f12396e = true;
                    this.f12380c.c("CLEAN").h(32);
                    this.f12380c.c(dVar.f12392a);
                    ra raVar = this.f12380c;
                    for (long m4 : dVar.f12395d) {
                        raVar.h(32).m(m4);
                    }
                    this.f12380c.h(10);
                } else {
                    this.f12385h.remove(dVar.f12392a);
                    this.f12380c.c("REMOVE").h(32);
                    this.f12380c.c(dVar.f12392a);
                    this.f12380c.h(10);
                }
                this.f12380c.flush();
                if (this.f12381d > this.f12379b || c()) {
                    this.f12387n.execute(this.f12388o);
                }
            } else {
                throw new IllegalStateException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void init$0() {
        $$a = new byte[]{68, -56, 111, -20, -19, -5, 56, -63, -2, -9, -9, -22, 8, -5, 46, -76, 8, -14, 54, -72, -16, 77, -71};
        $$b = 38;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void k(int r7, byte r8, int r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 2
            int r9 = 4 - r9
            int r7 = r7 * 2
            int r7 = r7 + 20
            byte[] r0 = $$a
            int r8 = r8 * 4
            int r8 = r8 + 99
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0018
            r5 = 0
            r3 = r0
            r0 = r9
            r9 = r7
            goto L_0x002f
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0028:
            byte r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L_0x002f:
            int r8 = -r8
            int r9 = r9 + r8
            int r8 = r9 + -7
            int r9 = r0 + 1
            r0 = r3
            r3 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ox.k(int, byte, int, java.lang.Object[]):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0050, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005d, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void close() {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.j     // Catch:{ all -> 0x005e }
            r1 = 1
            if (r0 == 0) goto L_0x0072
            boolean r0 = r8.f12386i     // Catch:{ all -> 0x005e }
            if (r0 == 0) goto L_0x000b
            goto L_0x0072
        L_0x000b:
            java.util.LinkedHashMap<java.lang.String, com.facetec.sdk.ox$d> r0 = r8.f12385h     // Catch:{ all -> 0x005e }
            java.util.Collection r0 = r0.values()     // Catch:{ all -> 0x005e }
            java.util.LinkedHashMap<java.lang.String, com.facetec.sdk.ox$d> r2 = r8.f12385h     // Catch:{ all -> 0x005e }
            int r2 = r2.size()     // Catch:{ all -> 0x005e }
            r3 = 0
            byte r4 = (byte) r3     // Catch:{ all -> 0x005e }
            byte r5 = (byte) r4     // Catch:{ all -> 0x005e }
            byte r6 = (byte) r5     // Catch:{ all -> 0x005e }
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x005e }
            k(r4, r5, r6, r7)     // Catch:{ all -> 0x005e }
            r4 = r7[r3]     // Catch:{ all -> 0x005e }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x005e }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x005e }
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r4, r2)     // Catch:{ all -> 0x005e }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x005e }
            java.lang.Object[] r0 = r0.toArray(r2)     // Catch:{ all -> 0x005e }
            com.facetec.sdk.ox$d[] r0 = (com.facetec.sdk.ox.d[]) r0     // Catch:{ all -> 0x005e }
            int r2 = r0.length     // Catch:{ all -> 0x005e }
        L_0x0035:
            if (r3 >= r2) goto L_0x0063
            r4 = r0[r3]     // Catch:{ all -> 0x005e }
            com.facetec.sdk.ox$e r4 = r4.f12397i     // Catch:{ all -> 0x005e }
            if (r4 == 0) goto L_0x0060
            com.facetec.sdk.ox r5 = r4.f12401b     // Catch:{ all -> 0x005e }
            monitor-enter(r5)     // Catch:{ all -> 0x005e }
            boolean r6 = r4.f12400a     // Catch:{ all -> 0x0050 }
            if (r6 != 0) goto L_0x0056
            com.facetec.sdk.ox$d r6 = r4.f12402c     // Catch:{ all -> 0x0050 }
            com.facetec.sdk.ox$e r6 = r6.f12397i     // Catch:{ all -> 0x0050 }
            if (r6 != r4) goto L_0x0052
            com.facetec.sdk.ox r6 = r4.f12401b     // Catch:{ all -> 0x0050 }
            r6.e((com.facetec.sdk.ox.e) r4)     // Catch:{ all -> 0x0050 }
            goto L_0x0052
        L_0x0050:
            r0 = move-exception
            goto L_0x005c
        L_0x0052:
            r4.f12400a = r1     // Catch:{ all -> 0x0050 }
            monitor-exit(r5)     // Catch:{ all -> 0x0050 }
            goto L_0x0060
        L_0x0056:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0050 }
            r0.<init>()     // Catch:{ all -> 0x0050 }
            throw r0     // Catch:{ all -> 0x0050 }
        L_0x005c:
            monitor-exit(r5)     // Catch:{ all -> 0x005e }
            throw r0     // Catch:{ all -> 0x005e }
        L_0x005e:
            r0 = move-exception
            goto L_0x0076
        L_0x0060:
            int r3 = r3 + 1
            goto L_0x0035
        L_0x0063:
            r8.d()     // Catch:{ all -> 0x005e }
            com.facetec.sdk.ra r0 = r8.f12380c     // Catch:{ all -> 0x005e }
            r0.close()     // Catch:{ all -> 0x005e }
            r0 = 0
            r8.f12380c = r0     // Catch:{ all -> 0x005e }
            r8.f12386i = r1     // Catch:{ all -> 0x005e }
            monitor-exit(r8)
            return
        L_0x0072:
            r8.f12386i = r1     // Catch:{ all -> 0x005e }
            monitor-exit(r8)
            return
        L_0x0076:
            monitor-exit(r8)     // Catch:{ all -> 0x005e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ox.close():void");
    }

    public final synchronized void flush() {
        if (this.j) {
            a();
            d();
            this.f12380c.flush();
        }
    }

    private boolean e(d dVar) {
        e eVar = dVar.f12397i;
        if (eVar != null && eVar.f12402c.f12397i == eVar) {
            int i6 = 0;
            while (true) {
                ox oxVar = eVar.f12401b;
                if (i6 >= oxVar.f12378a) {
                    break;
                }
                try {
                    oxVar.f12382e.e(eVar.f12402c.f12393b[i6]);
                } catch (IOException unused) {
                }
                i6++;
            }
            eVar.f12402c.f12397i = null;
        }
        for (int i9 = 0; i9 < this.f12378a; i9++) {
            this.f12382e.e(dVar.f12394c[i9]);
            long j5 = this.f12381d;
            long[] jArr = dVar.f12395d;
            this.f12381d = j5 - jArr[i9];
            jArr[i9] = 0;
        }
        this.f12384g++;
        this.f12380c.c("REMOVE").h(32).c(dVar.f12392a).h(10);
        this.f12385h.remove(dVar.f12392a);
        if (c()) {
            this.f12387n.execute(this.f12388o);
        }
        return true;
    }

    private synchronized boolean e() {
        return this.f12386i;
    }
}
