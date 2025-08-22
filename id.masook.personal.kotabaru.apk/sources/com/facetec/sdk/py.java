package com.facetec.sdk;

import com.facetec.sdk.pw;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class py implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    private static final Logger f12631c = Logger.getLogger(px.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final qx f12632a;

    /* renamed from: b  reason: collision with root package name */
    int f12633b = 16384;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f12634d;

    /* renamed from: e  reason: collision with root package name */
    private final ra f12635e;

    /* renamed from: i  reason: collision with root package name */
    private pw.a f12636i;
    private boolean j;

    public py(ra raVar, boolean z9) {
        this.f12635e = raVar;
        this.f12634d = z9;
        qx qxVar = new qx();
        this.f12632a = qxVar;
        this.f12636i = new pw.a(qxVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0085 A[Catch:{ all -> 0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00bd A[Catch:{ all -> 0x0020 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c5 A[Catch:{ all -> 0x0020 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a(boolean r18, int r19, java.util.List<com.facetec.sdk.pt> r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r19
            monitor-enter(r17)
            boolean r2 = r1.j     // Catch:{ all -> 0x0020 }
            if (r2 != 0) goto L_0x015b
            if (r2 != 0) goto L_0x0153
            com.facetec.sdk.pw$a r2 = r1.f12636i     // Catch:{ all -> 0x0020 }
            boolean r3 = r2.f12613d     // Catch:{ all -> 0x0020 }
            r4 = 0
            if (r3 == 0) goto L_0x002f
            int r3 = r2.f12610a     // Catch:{ all -> 0x0020 }
            int r5 = r2.f12612c     // Catch:{ all -> 0x0020 }
            r6 = 32
            r7 = 31
            if (r3 >= r5) goto L_0x0023
            r2.a(r3, r7, r6)     // Catch:{ all -> 0x0020 }
            goto L_0x0023
        L_0x0020:
            r0 = move-exception
            goto L_0x0163
        L_0x0023:
            r2.f12613d = r4     // Catch:{ all -> 0x0020 }
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2.f12610a = r3     // Catch:{ all -> 0x0020 }
            int r3 = r2.f12612c     // Catch:{ all -> 0x0020 }
            r2.a(r3, r7, r6)     // Catch:{ all -> 0x0020 }
        L_0x002f:
            int r3 = r20.size()     // Catch:{ all -> 0x0020 }
            r5 = 0
        L_0x0034:
            r6 = 1
            if (r5 >= r3) goto L_0x0104
            r7 = r20
            java.lang.Object r8 = r7.get(r5)     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.pt r8 = (com.facetec.sdk.pt) r8     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r9 = r8.f12582i     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r9 = r9.f()     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r10 = r8.f12581h     // Catch:{ all -> 0x0020 }
            java.util.Map<com.facetec.sdk.qz, java.lang.Integer> r11 = com.facetec.sdk.pw.f12598e     // Catch:{ all -> 0x0020 }
            java.lang.Object r11 = r11.get(r9)     // Catch:{ all -> 0x0020 }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ all -> 0x0020 }
            r12 = -1
            if (r11 == 0) goto L_0x0081
            int r11 = r11.intValue()     // Catch:{ all -> 0x0020 }
            int r13 = r11 + 1
            if (r13 <= r6) goto L_0x007e
            r14 = 8
            if (r13 >= r14) goto L_0x007e
            com.facetec.sdk.pt[] r14 = com.facetec.sdk.pw.f12597b     // Catch:{ all -> 0x0020 }
            r15 = r14[r11]     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r15 = r15.f12581h     // Catch:{ all -> 0x0020 }
            boolean r15 = com.facetec.sdk.or.e((java.lang.Object) r15, (java.lang.Object) r10)     // Catch:{ all -> 0x0020 }
            if (r15 == 0) goto L_0x006c
            r11 = r13
            goto L_0x0083
        L_0x006c:
            r14 = r14[r13]     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r14 = r14.f12581h     // Catch:{ all -> 0x0020 }
            boolean r14 = com.facetec.sdk.or.e((java.lang.Object) r14, (java.lang.Object) r10)     // Catch:{ all -> 0x0020 }
            if (r14 == 0) goto L_0x007e
            int r11 = r11 + 2
            r16 = r13
            r13 = r11
            r11 = r16
            goto L_0x0083
        L_0x007e:
            r11 = r13
        L_0x007f:
            r13 = -1
            goto L_0x0083
        L_0x0081:
            r11 = -1
            goto L_0x007f
        L_0x0083:
            if (r13 != r12) goto L_0x00bb
            int r14 = r2.f12617h     // Catch:{ all -> 0x0020 }
            int r14 = r14 + r6
            com.facetec.sdk.pt[] r6 = r2.j     // Catch:{ all -> 0x0020 }
            int r6 = r6.length     // Catch:{ all -> 0x0020 }
        L_0x008b:
            if (r14 >= r6) goto L_0x00bb
            com.facetec.sdk.pt[] r15 = r2.j     // Catch:{ all -> 0x0020 }
            r15 = r15[r14]     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r15 = r15.f12582i     // Catch:{ all -> 0x0020 }
            boolean r15 = com.facetec.sdk.or.e((java.lang.Object) r15, (java.lang.Object) r9)     // Catch:{ all -> 0x0020 }
            if (r15 == 0) goto L_0x00b8
            com.facetec.sdk.pt[] r15 = r2.j     // Catch:{ all -> 0x0020 }
            r15 = r15[r14]     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qz r15 = r15.f12581h     // Catch:{ all -> 0x0020 }
            boolean r15 = com.facetec.sdk.or.e((java.lang.Object) r15, (java.lang.Object) r10)     // Catch:{ all -> 0x0020 }
            if (r15 == 0) goto L_0x00ae
            int r6 = r2.f12617h     // Catch:{ all -> 0x0020 }
            int r14 = r14 - r6
            com.facetec.sdk.pt[] r6 = com.facetec.sdk.pw.f12597b     // Catch:{ all -> 0x0020 }
            int r6 = r6.length     // Catch:{ all -> 0x0020 }
            int r13 = r14 + r6
            goto L_0x00bb
        L_0x00ae:
            if (r11 != r12) goto L_0x00b8
            int r11 = r2.f12617h     // Catch:{ all -> 0x0020 }
            int r11 = r14 - r11
            com.facetec.sdk.pt[] r15 = com.facetec.sdk.pw.f12597b     // Catch:{ all -> 0x0020 }
            int r15 = r15.length     // Catch:{ all -> 0x0020 }
            int r11 = r11 + r15
        L_0x00b8:
            int r14 = r14 + 1
            goto L_0x008b
        L_0x00bb:
            if (r13 == r12) goto L_0x00c5
            r6 = 127(0x7f, float:1.78E-43)
            r8 = 128(0x80, float:1.794E-43)
            r2.a(r13, r6, r8)     // Catch:{ all -> 0x0020 }
            goto L_0x0100
        L_0x00c5:
            r6 = 64
            if (r11 != r12) goto L_0x00d8
            com.facetec.sdk.qx r11 = r2.f12611b     // Catch:{ all -> 0x0020 }
            r11.h((int) r6)     // Catch:{ all -> 0x0020 }
            r2.d(r9)     // Catch:{ all -> 0x0020 }
            r2.d(r10)     // Catch:{ all -> 0x0020 }
            r2.b((com.facetec.sdk.pt) r8)     // Catch:{ all -> 0x0020 }
            goto L_0x0100
        L_0x00d8:
            com.facetec.sdk.qz r12 = com.facetec.sdk.pt.f12579e     // Catch:{ all -> 0x0020 }
            int r13 = r12.i()     // Catch:{ all -> 0x0020 }
            boolean r12 = r9.c(r4, r12, r4, r13)     // Catch:{ all -> 0x0020 }
            if (r12 == 0) goto L_0x00f5
            com.facetec.sdk.qz r12 = com.facetec.sdk.pt.j     // Catch:{ all -> 0x0020 }
            boolean r9 = r12.equals(r9)     // Catch:{ all -> 0x0020 }
            if (r9 != 0) goto L_0x00f5
            r6 = 15
            r2.a(r11, r6, r4)     // Catch:{ all -> 0x0020 }
            r2.d(r10)     // Catch:{ all -> 0x0020 }
            goto L_0x0100
        L_0x00f5:
            r9 = 63
            r2.a(r11, r9, r6)     // Catch:{ all -> 0x0020 }
            r2.d(r10)     // Catch:{ all -> 0x0020 }
            r2.b((com.facetec.sdk.pt) r8)     // Catch:{ all -> 0x0020 }
        L_0x0100:
            int r5 = r5 + 1
            goto L_0x0034
        L_0x0104:
            com.facetec.sdk.qx r2 = r1.f12632a     // Catch:{ all -> 0x0020 }
            long r2 = r2.e()     // Catch:{ all -> 0x0020 }
            int r5 = r1.f12633b     // Catch:{ all -> 0x0020 }
            long r7 = (long) r5     // Catch:{ all -> 0x0020 }
            long r7 = java.lang.Math.min(r7, r2)     // Catch:{ all -> 0x0020 }
            int r5 = (int) r7     // Catch:{ all -> 0x0020 }
            long r7 = (long) r5     // Catch:{ all -> 0x0020 }
            r9 = 4
            int r10 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r10 != 0) goto L_0x011a
            r11 = 4
            goto L_0x011b
        L_0x011a:
            r11 = 0
        L_0x011b:
            if (r18 == 0) goto L_0x0120
            r11 = r11 | 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x0020 }
        L_0x0120:
            r1.c(r0, r5, r6, r11)     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.ra r5 = r1.f12635e     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qx r6 = r1.f12632a     // Catch:{ all -> 0x0020 }
            r5.d(r6, r7)     // Catch:{ all -> 0x0020 }
            if (r10 <= 0) goto L_0x0151
            long r2 = r2 - r7
        L_0x012d:
            r5 = 0
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x0151
            int r7 = r1.f12633b     // Catch:{ all -> 0x0020 }
            long r7 = (long) r7     // Catch:{ all -> 0x0020 }
            long r7 = java.lang.Math.min(r7, r2)     // Catch:{ all -> 0x0020 }
            int r8 = (int) r7     // Catch:{ all -> 0x0020 }
            long r10 = (long) r8     // Catch:{ all -> 0x0020 }
            long r2 = r2 - r10
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0143
            r5 = 4
            goto L_0x0144
        L_0x0143:
            r5 = 0
        L_0x0144:
            r6 = 9
            r1.c(r0, r8, r6, r5)     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.ra r5 = r1.f12635e     // Catch:{ all -> 0x0020 }
            com.facetec.sdk.qx r6 = r1.f12632a     // Catch:{ all -> 0x0020 }
            r5.d(r6, r10)     // Catch:{ all -> 0x0020 }
            goto L_0x012d
        L_0x0151:
            monitor-exit(r17)
            return
        L_0x0153:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0020 }
            java.lang.String r2 = "closed"
            r0.<init>(r2)     // Catch:{ all -> 0x0020 }
            throw r0     // Catch:{ all -> 0x0020 }
        L_0x015b:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0020 }
            java.lang.String r2 = "closed"
            r0.<init>(r2)     // Catch:{ all -> 0x0020 }
            throw r0     // Catch:{ all -> 0x0020 }
        L_0x0163:
            monitor-exit(r17)     // Catch:{ all -> 0x0020 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.py.a(boolean, int, java.util.List):void");
    }

    public final synchronized void b() {
        if (!this.j) {
            this.f12635e.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void c() {
        try {
            if (this.j) {
                throw new IOException("closed");
            } else if (this.f12634d) {
                Logger logger = f12631c;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(or.b(">> CONNECTION %s", px.f12629d.c()));
                }
                this.f12635e.d(px.f12629d.j());
                this.f12635e.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void close() {
        this.j = true;
        this.f12635e.close();
    }

    public final synchronized void d(qf qfVar) {
        try {
            if (!this.j) {
                int i6 = 0;
                c(0, Integer.bitCount(qfVar.f12838e) * 6, (byte) 4, (byte) 0);
                while (i6 < 10) {
                    if (qfVar.a(i6)) {
                        this.f12635e.j(i6 == 4 ? 3 : i6 == 7 ? 4 : i6);
                        this.f12635e.g(qfVar.c(i6));
                    }
                    i6++;
                }
                this.f12635e.flush();
            } else {
                throw new IOException("closed");
            }
        } finally {
        }
    }

    public final synchronized void e(qf qfVar) {
        try {
            if (!this.j) {
                int i6 = this.f12633b;
                if ((qfVar.f12838e & 32) != 0) {
                    i6 = qfVar.f12837c[5];
                }
                this.f12633b = i6;
                if (qfVar.b() != -1) {
                    pw.a aVar = this.f12636i;
                    int b9 = qfVar.b();
                    aVar.f12614e = b9;
                    int min = Math.min(b9, 16384);
                    int i9 = aVar.f12612c;
                    if (i9 != min) {
                        if (min < i9) {
                            aVar.f12610a = Math.min(aVar.f12610a, min);
                        }
                        aVar.f12613d = true;
                        aVar.f12612c = min;
                        int i10 = aVar.f12615f;
                        if (min < i10) {
                            if (min == 0) {
                                aVar.e();
                            } else {
                                aVar.b(i10 - min);
                            }
                        }
                    }
                }
                c(0, 0, (byte) 4, (byte) 1);
                this.f12635e.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(int i6, pv pvVar, byte[] bArr) {
        try {
            if (this.j) {
                throw new IOException("closed");
            } else if (pvVar.f12596h != -1) {
                c(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.f12635e.g(i6);
                this.f12635e.g(pvVar.f12596h);
                if (bArr.length > 0) {
                    this.f12635e.d(bArr);
                }
                this.f12635e.flush();
            } else {
                throw px.b("errorCode.httpCode == -1", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(boolean z9, int i6, int i9) {
        if (!this.j) {
            c(0, 8, (byte) 6, z9 ? (byte) 1 : 0);
            this.f12635e.g(i6);
            this.f12635e.g(i9);
            this.f12635e.flush();
        } else {
            throw new IOException("closed");
        }
    }

    private static void d(ra raVar, int i6) {
        raVar.h((i6 >>> 16) & 255);
        raVar.h((i6 >>> 8) & 255);
        raVar.h(i6 & 255);
    }

    public final synchronized void e(boolean z9, int i6, qx qxVar, int i9) {
        if (!this.j) {
            c(i6, i9, (byte) 0, z9 ? (byte) 1 : 0);
            if (i9 > 0) {
                this.f12635e.d(qxVar, (long) i9);
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void c(int i6, int i9, byte b9, byte b10) {
        Logger logger = f12631c;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(px.b(false, i6, i9, b9, b10));
        }
        int i10 = this.f12633b;
        if (i9 > i10) {
            throw px.b("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i10), Integer.valueOf(i9));
        } else if ((Integer.MIN_VALUE & i6) == 0) {
            d(this.f12635e, i9);
            this.f12635e.h((int) b9 & 255);
            this.f12635e.h((int) b10 & 255);
            this.f12635e.g(i6 & Integer.MAX_VALUE);
        } else {
            throw px.b("reserved bit set: %s", Integer.valueOf(i6));
        }
    }

    public final synchronized void a(int i6, pv pvVar) {
        if (this.j) {
            throw new IOException("closed");
        } else if (pvVar.f12596h != -1) {
            c(i6, 4, (byte) 3, (byte) 0);
            this.f12635e.g(pvVar.f12596h);
            this.f12635e.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void a(int i6, long j5) {
        if (this.j) {
            throw new IOException("closed");
        } else if (j5 == 0 || j5 > 2147483647L) {
            throw px.b("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j5));
        } else {
            c(i6, 4, (byte) 8, (byte) 0);
            this.f12635e.g((int) j5);
            this.f12635e.flush();
        }
    }
}
