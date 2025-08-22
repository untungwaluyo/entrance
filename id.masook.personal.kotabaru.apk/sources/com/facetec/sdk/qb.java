package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.pw;
import java.io.Closeable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

final class qb implements Closeable {

    /* renamed from: d  reason: collision with root package name */
    static final Logger f12728d = Logger.getLogger(px.class.getName());

    /* renamed from: a  reason: collision with root package name */
    final boolean f12729a;

    /* renamed from: b  reason: collision with root package name */
    private pw.c f12730b;

    /* renamed from: c  reason: collision with root package name */
    private final b f12731c;

    /* renamed from: e  reason: collision with root package name */
    final qy f12732e;

    public static final class b implements rq {

        /* renamed from: g  reason: collision with root package name */
        public static int f12733g;

        /* renamed from: i  reason: collision with root package name */
        public static int f12734i;

        /* renamed from: a  reason: collision with root package name */
        byte f12735a;

        /* renamed from: b  reason: collision with root package name */
        int f12736b;

        /* renamed from: c  reason: collision with root package name */
        short f12737c;

        /* renamed from: d  reason: collision with root package name */
        int f12738d;

        /* renamed from: e  reason: collision with root package name */
        int f12739e;

        /* renamed from: f  reason: collision with root package name */
        private final qy f12740f;

        public b(qy qyVar) {
            this.f12740f = qyVar;
        }

        public static int e() {
            int i6 = f12733g;
            int i9 = i6 % 7171014;
            f12733g = i6 + 1;
            if (i9 != 0) {
                return f12734i;
            }
            int myTid = Process.myTid();
            f12734i = myTid;
            return myTid;
        }

        public final long a(qx qxVar, long j) {
            int i6;
            int g5;
            do {
                int i9 = this.f12736b;
                if (i9 == 0) {
                    this.f12740f.g((long) this.f12737c);
                    this.f12737c = 0;
                    if ((this.f12735a & 4) != 0) {
                        return -1;
                    }
                    i6 = this.f12738d;
                    int b9 = qb.b(this.f12740f);
                    this.f12736b = b9;
                    this.f12739e = b9;
                    byte f9 = (byte) this.f12740f.f();
                    this.f12735a = (byte) this.f12740f.f();
                    Logger logger = qb.f12728d;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(px.b(true, this.f12738d, this.f12739e, f9, this.f12735a));
                    }
                    g5 = this.f12740f.g() & Integer.MAX_VALUE;
                    this.f12738d = g5;
                    if (f9 != 9) {
                        throw px.a("%s != TYPE_CONTINUATION", Byte.valueOf(f9));
                    }
                } else {
                    long a3 = this.f12740f.a(qxVar, Math.min(j, (long) i9));
                    if (a3 == -1) {
                        return -1;
                    }
                    this.f12736b = (int) (((long) this.f12736b) - a3);
                    return a3;
                }
            } while (g5 == i6);
            throw px.a("TYPE_CONTINUATION streamId changed", new Object[0]);
        }

        public final void close() {
        }

        public final rn d() {
            return this.f12740f.d();
        }
    }

    public interface c {
        void b(int i6, List<pt> list);

        void b(boolean z9, int i6, qy qyVar, int i9);

        void c(int i6, pv pvVar);

        void c(int i6, qz qzVar);

        void c(qf qfVar);

        void c(boolean z9, int i6, int i9);

        void d(int i6, long j);

        void e(boolean z9, int i6, List<pt> list);
    }

    public qb(qy qyVar, boolean z9) {
        this.f12732e = qyVar;
        this.f12729a = z9;
        b bVar = new b(qyVar);
        this.f12731c = bVar;
        this.f12730b = new pw.c(bVar, (byte) 0);
    }

    public static int b(qy qyVar) {
        return (qyVar.f() & 255) | ((qyVar.f() & 255) << 16) | ((qyVar.f() & 255) << 8);
    }

    private List<pt> e(int i6, short s3, byte b9, int i9) {
        b bVar = this.f12731c;
        bVar.f12736b = i6;
        bVar.f12739e = i6;
        bVar.f12737c = s3;
        bVar.f12735a = b9;
        bVar.f12738d = i9;
        this.f12730b.a();
        return this.f12730b.b();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(boolean r12, com.facetec.sdk.qb.c r13) {
        /*
            r11 = this;
            r0 = 8
            r1 = 0
            r2 = 1
            com.facetec.sdk.qy r3 = r11.f12732e     // Catch:{ IOException -> 0x02ad }
            r4 = 9
            r3.d(r4)     // Catch:{ IOException -> 0x02ad }
            com.facetec.sdk.qy r3 = r11.f12732e
            int r3 = b(r3)
            if (r3 < 0) goto L_0x029e
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r3 > r4) goto L_0x029e
            com.facetec.sdk.qy r5 = r11.f12732e
            byte r5 = r5.f()
            byte r5 = (byte) r5
            r6 = 4
            if (r12 == 0) goto L_0x0033
            if (r5 != r6) goto L_0x0024
            goto L_0x0033
        L_0x0024:
            java.lang.Byte r12 = java.lang.Byte.valueOf(r5)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "Expected a SETTINGS frame but was %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0033:
            com.facetec.sdk.qy r12 = r11.f12732e
            byte r12 = r12.f()
            byte r12 = (byte) r12
            com.facetec.sdk.qy r7 = r11.f12732e
            int r7 = r7.g()
            r8 = 2147483647(0x7fffffff, float:NaN)
            r7 = r7 & r8
            java.util.logging.Logger r9 = f12728d
            java.util.logging.Level r10 = java.util.logging.Level.FINE
            boolean r10 = r9.isLoggable(r10)
            if (r10 == 0) goto L_0x0055
            java.lang.String r10 = com.facetec.sdk.px.b(r2, r7, r3, r5, r12)
            r9.fine(r10)
        L_0x0055:
            r9 = 5
            switch(r5) {
                case 0: goto L_0x0263;
                case 1: goto L_0x0230;
                case 2: goto L_0x020f;
                case 3: goto L_0x01d3;
                case 4: goto L_0x0143;
                case 5: goto L_0x0116;
                case 6: goto L_0x00e5;
                case 7: goto L_0x0097;
                case 8: goto L_0x0061;
                default: goto L_0x0059;
            }
        L_0x0059:
            com.facetec.sdk.qy r12 = r11.f12732e
            long r0 = (long) r3
            r12.g(r0)
            goto L_0x028b
        L_0x0061:
            if (r3 != r6) goto L_0x0088
            com.facetec.sdk.qy r12 = r11.f12732e
            int r12 = r12.g()
            long r3 = (long) r12
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r3 = r3 & r5
            r5 = 0
            int r12 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r12 == 0) goto L_0x0079
            r13.d(r7, r3)
            goto L_0x028b
        L_0x0079:
            java.lang.Long r12 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "windowSizeIncrement was 0"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0088:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_WINDOW_UPDATE length !=4: %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0097:
            if (r3 < r0) goto L_0x00d6
            if (r7 != 0) goto L_0x00cd
            com.facetec.sdk.qy r12 = r11.f12732e
            int r12 = r12.g()
            com.facetec.sdk.qy r4 = r11.f12732e
            int r4 = r4.g()
            int r3 = r3 - r0
            com.facetec.sdk.pv r0 = com.facetec.sdk.pv.b(r4)
            if (r0 == 0) goto L_0x00be
            com.facetec.sdk.qz r0 = com.facetec.sdk.qz.f12941d
            if (r3 <= 0) goto L_0x00b9
            com.facetec.sdk.qy r0 = r11.f12732e
            long r3 = (long) r3
            com.facetec.sdk.qz r0 = r0.c((long) r3)
        L_0x00b9:
            r13.c((int) r12, (com.facetec.sdk.qz) r0)
            goto L_0x028b
        L_0x00be:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_GOAWAY unexpected error code: %d"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x00cd:
            java.lang.String r12 = "TYPE_GOAWAY streamId != 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x00d6:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_GOAWAY length < 8: %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x00e5:
            if (r3 != r0) goto L_0x0107
            if (r7 != 0) goto L_0x00fe
            com.facetec.sdk.qy r0 = r11.f12732e
            int r0 = r0.g()
            com.facetec.sdk.qy r3 = r11.f12732e
            int r3 = r3.g()
            r12 = r12 & r2
            if (r12 == 0) goto L_0x00f9
            r1 = 1
        L_0x00f9:
            r13.c(r1, r0, r3)
            goto L_0x028b
        L_0x00fe:
            java.lang.String r12 = "TYPE_PING streamId != 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0107:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_PING length != 8: %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0116:
            if (r7 == 0) goto L_0x013a
            r0 = r0 & r12
            if (r0 == 0) goto L_0x0124
            com.facetec.sdk.qy r0 = r11.f12732e
            byte r0 = r0.f()
            r0 = r0 & 255(0xff, float:3.57E-43)
            short r1 = (short) r0
        L_0x0124:
            com.facetec.sdk.qy r0 = r11.f12732e
            int r0 = r0.g()
            r0 = r0 & r8
            int r3 = r3 + -4
            int r3 = a(r3, r12, r1)
            java.util.List r12 = r11.e(r3, r1, r12, r7)
            r13.b(r0, r12)
            goto L_0x028b
        L_0x013a:
            java.lang.String r12 = "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0143:
            if (r7 != 0) goto L_0x01ca
            r12 = r12 & r2
            if (r12 == 0) goto L_0x0155
            if (r3 != 0) goto L_0x014c
            goto L_0x028b
        L_0x014c:
            java.lang.String r12 = "FRAME_SIZE_ERROR ack frame should be empty!"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0155:
            int r12 = r3 % 6
            if (r12 != 0) goto L_0x01bb
            com.facetec.sdk.qf r12 = new com.facetec.sdk.qf
            r12.<init>()
            r0 = 0
        L_0x015f:
            if (r0 >= r3) goto L_0x01b6
            com.facetec.sdk.qy r5 = r11.f12732e
            short r5 = r5.i()
            r7 = 65535(0xffff, float:9.1834E-41)
            r5 = r5 & r7
            com.facetec.sdk.qy r7 = r11.f12732e
            int r7 = r7.g()
            r8 = 2
            if (r5 == r8) goto L_0x01a2
            r8 = 3
            if (r5 == r8) goto L_0x01a0
            if (r5 == r6) goto L_0x0193
            if (r5 == r9) goto L_0x017c
            goto L_0x01b0
        L_0x017c:
            if (r7 < r4) goto L_0x0184
            r8 = 16777215(0xffffff, float:2.3509886E-38)
            if (r7 > r8) goto L_0x0184
            goto L_0x01b0
        L_0x0184:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0193:
            if (r7 < 0) goto L_0x0197
            r5 = 7
            goto L_0x01b0
        L_0x0197:
            java.lang.String r12 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x01a0:
            r5 = 4
            goto L_0x01b0
        L_0x01a2:
            if (r7 == 0) goto L_0x01b0
            if (r7 != r2) goto L_0x01a7
            goto L_0x01b0
        L_0x01a7:
            java.lang.String r12 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x01b0:
            r12.e(r5, r7)
            int r0 = r0 + 6
            goto L_0x015f
        L_0x01b6:
            r13.c(r12)
            goto L_0x028b
        L_0x01bb:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_SETTINGS length %% 6 != 0: %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x01ca:
            java.lang.String r12 = "TYPE_SETTINGS streamId != 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x01d3:
            if (r3 != r6) goto L_0x0200
            if (r7 == 0) goto L_0x01f7
            com.facetec.sdk.qy r12 = r11.f12732e
            int r12 = r12.g()
            com.facetec.sdk.pv r0 = com.facetec.sdk.pv.b(r12)
            if (r0 == 0) goto L_0x01e8
            r13.c((int) r7, (com.facetec.sdk.pv) r0)
            goto L_0x028b
        L_0x01e8:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_RST_STREAM unexpected error code: %d"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x01f7:
            java.lang.String r12 = "TYPE_RST_STREAM streamId == 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0200:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_RST_STREAM length: %d != 4"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x020f:
            if (r3 != r9) goto L_0x0221
            if (r7 == 0) goto L_0x0218
            r11.e()
            goto L_0x028b
        L_0x0218:
            java.lang.String r12 = "TYPE_PRIORITY streamId == 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0221:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "TYPE_PRIORITY length: %d != 5"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0230:
            if (r7 == 0) goto L_0x025a
            r4 = r12 & 1
            if (r4 == 0) goto L_0x0238
            r4 = 1
            goto L_0x0239
        L_0x0238:
            r4 = 0
        L_0x0239:
            r0 = r0 & r12
            if (r0 == 0) goto L_0x0245
            com.facetec.sdk.qy r0 = r11.f12732e
            byte r0 = r0.f()
            r0 = r0 & 255(0xff, float:3.57E-43)
            short r1 = (short) r0
        L_0x0245:
            r0 = r12 & 32
            if (r0 == 0) goto L_0x024e
            r11.e()
            int r3 = r3 + -5
        L_0x024e:
            int r0 = a(r3, r12, r1)
            java.util.List r12 = r11.e(r0, r1, r12, r7)
            r13.e(r4, r7, r12)
            goto L_0x028b
        L_0x025a:
            java.lang.String r12 = "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0263:
            if (r7 == 0) goto L_0x0295
            r4 = r12 & 1
            if (r4 == 0) goto L_0x026b
            r4 = 1
            goto L_0x026c
        L_0x026b:
            r4 = 0
        L_0x026c:
            r5 = r12 & 32
            if (r5 != 0) goto L_0x028c
            r0 = r0 & r12
            if (r0 == 0) goto L_0x027c
            com.facetec.sdk.qy r0 = r11.f12732e
            byte r0 = r0.f()
            r0 = r0 & 255(0xff, float:3.57E-43)
            short r1 = (short) r0
        L_0x027c:
            int r12 = a(r3, r12, r1)
            com.facetec.sdk.qy r0 = r11.f12732e
            r13.b(r4, r7, r0, r12)
            com.facetec.sdk.qy r12 = r11.f12732e
            long r0 = (long) r1
            r12.g(r0)
        L_0x028b:
            return r2
        L_0x028c:
            java.lang.String r12 = "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x0295:
            java.lang.String r12 = "PROTOCOL_ERROR: TYPE_DATA streamId == 0"
            java.lang.Object[] r13 = new java.lang.Object[r1]
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x029e:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r13 = new java.lang.Object[r2]
            r13[r1] = r12
            java.lang.String r12 = "FRAME_SIZE_ERROR: %s"
            java.io.IOException r12 = com.facetec.sdk.px.a(r12, r13)
            throw r12
        L_0x02ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qb.a(boolean, com.facetec.sdk.qb$c):boolean");
    }

    public final void close() {
        this.f12732e.close();
    }

    private void e() {
        this.f12732e.g();
        this.f12732e.f();
    }

    private static int a(int i6, byte b9, short s3) {
        if ((b9 & 8) != 0) {
            i6--;
        }
        if (s3 <= i6) {
            return (short) (i6 - s3);
        }
        throw px.a("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s3), Integer.valueOf(i6));
    }
}
