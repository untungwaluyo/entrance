package com.facetec.sdk;

import com.facebook.stetho.server.http.HttpHeaders;
import com.facetec.sdk.ob;
import com.facetec.sdk.od;
import com.facetec.sdk.oo;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class pz implements pg {

    /* renamed from: c  reason: collision with root package name */
    private static final List<String> f12637c = or.e((T[]) new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});

    /* renamed from: e  reason: collision with root package name */
    private static final List<String> f12638e = or.e((T[]) new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});

    /* renamed from: a  reason: collision with root package name */
    final pi f12639a;

    /* renamed from: b  reason: collision with root package name */
    private final qc f12640b;

    /* renamed from: d  reason: collision with root package name */
    private final ob.b f12641d;

    /* renamed from: f  reason: collision with root package name */
    private qa f12642f;
    private final oh j;

    public pz(of ofVar, ob.b bVar, pi piVar, qc qcVar) {
        this.f12641d = bVar;
        this.f12639a = piVar;
        this.f12640b = qcVar;
        List<oh> n5 = ofVar.n();
        oh ohVar = oh.H2_PRIOR_KNOWLEDGE;
        this.j = !n5.contains(ohVar) ? oh.HTTP_2 : ohVar;
    }

    public final void a() {
        this.f12640b.b();
    }

    public final void b() {
        qa qaVar = this.f12642f;
        if (qaVar != null) {
            qaVar.c(pv.CANCEL);
        }
    }

    public final ro c(on onVar, long j5) {
        return this.f12642f.c();
    }

    public final void e(on onVar) {
        boolean z9;
        if (this.f12642f == null) {
            if (onVar.b() != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            od a3 = onVar.a();
            ArrayList arrayList = new ArrayList(a3.a() + 4);
            arrayList.add(new pt(pt.f12576b, onVar.d()));
            arrayList.add(new pt(pt.f12577c, pp.e(onVar.e())));
            String e9 = onVar.e("Host");
            if (e9 != null) {
                arrayList.add(new pt(pt.j, e9));
            }
            arrayList.add(new pt(pt.f12578d, onVar.e().c()));
            int a7 = a3.a();
            for (int i6 = 0; i6 < a7; i6++) {
                qz b9 = qz.b(a3.d(i6).toLowerCase(Locale.US));
                if (!f12637c.contains(b9.b())) {
                    arrayList.add(new pt(b9, a3.c(i6)));
                }
            }
            qa a9 = this.f12640b.a(arrayList, z9);
            this.f12642f = a9;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            a9.f12708i.d((long) this.f12641d.a(), timeUnit);
            this.f12642f.f12707h.d((long) this.f12641d.d(), timeUnit);
        }
    }

    public final oo.e a(boolean z9) {
        od d9 = this.f12642f.d();
        oh ohVar = this.j;
        od.d dVar = new od.d();
        int a3 = d9.a();
        pq pqVar = null;
        for (int i6 = 0; i6 < a3; i6++) {
            String d10 = d9.d(i6);
            String c9 = d9.c(i6);
            if (d10.equals(":status")) {
                pqVar = pq.c("HTTP/1.1 ".concat(String.valueOf(c9)));
            } else if (!f12638e.contains(d10)) {
                op.f12332d.a(dVar, d10, c9);
            }
        }
        if (pqVar != null) {
            oo.e d11 = new oo.e().e(ohVar).c(pqVar.f12534a).c(pqVar.f12536e).d(dVar.c());
            if (!z9 || op.f12332d.e(d11) != 100) {
                return d11;
            }
            return null;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    public final void c() {
        this.f12642f.c().close();
    }

    public class c extends rf {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final byte[] $$d = null;
        private static final int $$e = 0;
        private static final int $$f = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: f  reason: collision with root package name */
        private static byte[] f12643f = {Framer.ENTER_FRAME_PREFIX, 54, 56, -40, 55, 62, -55, 54, -27, 24, -60, 55, -55, 59, -38, 52, -24, 24, -61, 46, -60, 55, -55, 59, -38, 52, -24, 27, -54, -32, 22, 48, -52, 60, -62, -63, 35, 44, 59, -38, 52, -24, -33, 114, -51, -120, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, 52, -60, -53, -53, 38, 55, -36, 34, -49, -64, 58, -55, 52, -37, -3, 1, 48, -52, -49, -53, 38, 55, -116, 1, 59, -38, 52, -56, -4, 10, -50, 62, 53, -60, 51, -11, 117, 51, -49, -115, 17, -56, -56, 61, 54, 48, -61, -56, 58, -64, -49, 51, -53, -53, 38, 55, -57, -2, 10, -50, 62, 53, -60, 51, -11, 117, 51, -49, -115, 5, 61, 52, -53, -120, 31, 48, 54, -39, Framer.STDOUT_FRAME_PREFIX, 48, -52, -49, -53, 38, 55, -116, 1, 48, -52, -49, -53, 38, 55, -116, 1, 59, -38, 52, -56, -4, 10, -50, 62, 53, -60, 51, -11, 117, 51, -49, -115};

        /* renamed from: g  reason: collision with root package name */
        private static int f12644g = -846024156;

        /* renamed from: h  reason: collision with root package name */
        private static int f12645h = 1836899117;

        /* renamed from: i  reason: collision with root package name */
        private static int f12646i = 1171865570;
        private static short[] j;

        /* renamed from: n  reason: collision with root package name */
        private static int f12647n = 1;

        /* renamed from: o  reason: collision with root package name */
        private static int f12648o = 0;

        /* renamed from: c  reason: collision with root package name */
        private boolean f12650c = false;

        /* renamed from: d  reason: collision with root package name */
        private long f12651d = 0;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$g(short r6, short r7, short r8) {
            /*
                int r7 = 76 - r7
                int r8 = r8 * 3
                int r0 = r8 + 1
                int r6 = r6 + 4
                byte[] r1 = $$c
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L_0x0014
                r3 = r1
                r4 = 0
                r1 = r7
                r7 = r6
                goto L_0x002c
            L_0x0014:
                r3 = 0
            L_0x0015:
                int r6 = r6 + 1
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r8) goto L_0x0022
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L_0x0022:
                int r3 = r3 + 1
                byte r4 = r1[r6]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L_0x002c:
                int r6 = r6 + r1
                r1 = r3
                r3 = r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L_0x0015
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pz.c.$$g(short, short, short):java.lang.String");
        }

        static {
            init$2();
            init$1();
            init$0();
        }

        public c(rq rqVar) {
            super(rqVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
            r2 = new java.lang.Object[2];
            r2[1] = r11;
            r2[0] = r7;
            r7 = $$d;
            r3 = (byte) (-r7[9]);
            r4 = (byte) r3;
            r6 = new java.lang.Object[1];
            k(r3, r4, (byte) (r4 - 1), r6);
            r3 = java.lang.Class.forName((java.lang.String) r6[0]);
            r7 = r7[9];
            r11 = (byte) (r7 + 1);
            r5 = new java.lang.Object[1];
            k(r11, (byte) r11, (byte) (-r7), r5);
            r7 = r3.getMethod((java.lang.String) r5[0], new java.lang.Class[]{android.content.Context.class, r0});
            r7.setAccessible(true);
            r7.invoke((java.lang.Object) null, r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0092, code lost:
            r7 = f12648o;
            f12647n = ((r7 & 21) + (r7 | 21)) % 128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x009d, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x009e, code lost:
            r7 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x009f, code lost:
            r8 = r7.getCause();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x00a3, code lost:
            if (r8 != null) goto L_0x00a5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a5, code lost:
            throw r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a6, code lost:
            throw r7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0015, code lost:
            if (r7 == null) goto L_0x001a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
            if (r7 == null) goto L_0x001a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0033, code lost:
            r0 = com.facetec.sdk.bu.a.class;
            r11 = r0.getField("h").get((java.lang.Object) null);
            r2 = f12648o;
            f12647n = (-2 - ((((r2 | 8) << 1) - (r2 ^ 8)) ^ -1)) % 128;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static void c(android.content.Context r7, long r8, long r10) {
            /*
                r8 = 0
                r9 = 2
                r10 = 1
                int r11 = f12647n
                r0 = r11 | 3
                int r0 = r0 << r10
                r1 = r11 ^ 3
                int r0 = r0 - r1
                int r1 = r0 % 128
                f12648o = r1
                int r0 = r0 % r9
                if (r0 == 0) goto L_0x0018
                r0 = 68
                int r0 = r0 / r8
                if (r7 != 0) goto L_0x0033
                goto L_0x001a
            L_0x0018:
                if (r7 != 0) goto L_0x0033
            L_0x001a:
                r7 = r11 & -16
                int r0 = ~r11
                r0 = r0 & 15
                r7 = r7 | r0
                r11 = r11 & 15
                int r11 = r11 << r10
                r0 = r7 ^ r11
                r7 = r7 & r11
                int r7 = r7 << r10
                int r0 = r0 + r7
                int r7 = r0 % 128
                f12648o = r7
                int r0 = r0 % r9
                if (r0 == 0) goto L_0x0032
                r7 = 43
                int r7 = r7 / r8
            L_0x0032:
                return
            L_0x0033:
                java.lang.String r11 = "h"
                java.lang.Class<com.facetec.sdk.bu$a> r0 = com.facetec.sdk.bu.a.class
                java.lang.reflect.Field r11 = r0.getField(r11)
                r1 = 0
                java.lang.Object r11 = r11.get(r1)
                int r2 = f12648o
                r3 = r2 | 8
                int r3 = r3 << r10
                r2 = r2 ^ 8
                int r3 = r3 - r2
                r2 = r3 ^ -1
                int r2 = -2 - r2
                int r2 = r2 % 128
                f12647n = r2
                java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x009e }
                r2[r10] = r11     // Catch:{ all -> 0x009e }
                r2[r8] = r7     // Catch:{ all -> 0x009e }
                byte[] r7 = $$d     // Catch:{ all -> 0x009e }
                r11 = 9
                byte r3 = r7[r11]     // Catch:{ all -> 0x009e }
                int r3 = -r3
                byte r3 = (byte) r3     // Catch:{ all -> 0x009e }
                byte r4 = (byte) r3     // Catch:{ all -> 0x009e }
                int r5 = r4 + -1
                byte r5 = (byte) r5     // Catch:{ all -> 0x009e }
                java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x009e }
                k(r3, r4, r5, r6)     // Catch:{ all -> 0x009e }
                r3 = r6[r8]     // Catch:{ all -> 0x009e }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x009e }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x009e }
                byte r7 = r7[r11]     // Catch:{ all -> 0x009e }
                int r11 = r7 + 1
                byte r11 = (byte) r11     // Catch:{ all -> 0x009e }
                byte r4 = (byte) r11     // Catch:{ all -> 0x009e }
                int r7 = -r7
                byte r7 = (byte) r7     // Catch:{ all -> 0x009e }
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x009e }
                k(r11, r4, r7, r5)     // Catch:{ all -> 0x009e }
                r7 = r5[r8]     // Catch:{ all -> 0x009e }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x009e }
                java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x009e }
                java.lang.Class<android.content.Context> r11 = android.content.Context.class
                r9[r8] = r11     // Catch:{ all -> 0x009e }
                r9[r10] = r0     // Catch:{ all -> 0x009e }
                java.lang.reflect.Method r7 = r3.getMethod(r7, r9)     // Catch:{ all -> 0x009e }
                r7.setAccessible(r10)     // Catch:{ all -> 0x009e }
                r7.invoke(r1, r2)     // Catch:{ all -> 0x009e }
                int r7 = f12648o
                r8 = r7 & 21
                r7 = r7 | 21
                int r8 = r8 + r7
                int r8 = r8 % 128
                f12647n = r8
                return
            L_0x009e:
                r7 = move-exception
                java.lang.Throwable r8 = r7.getCause()
                if (r8 == 0) goto L_0x00a6
                throw r8
            L_0x00a6:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pz.c.c(android.content.Context, long, long):void");
        }

        private void e(IOException iOException) {
            int i6 = f12647n + 117;
            f12648o = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            } else if (!this.f12650c) {
                this.f12650c = true;
                pz pzVar = pz.this;
                pzVar.f12639a.b(false, (pg) pzVar, iOException);
                f12648o = (f12647n + 95) % 128;
            }
        }

        public static void init$0() {
            $$a = new byte[]{Framer.EXIT_FRAME_PREFIX, -25, 66, 30};
            $$b = 192;
        }

        public static void init$1() {
            $$d = new byte[]{89, -68, -34, -6, 9, -5, -66, 53, -8, -1, -1, 12, -18, -5, -56, 66, -18, 4, -64, Framer.STDOUT_FRAME_PREFIX, 16};
            $$e = 134;
        }

        public static void init$2() {
            $$c = new byte[]{1, -64, 20, -86};
            $$f = 228;
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void k(int r6, byte r7, short r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 17
                int r6 = 21 - r6
                int r8 = r8 * 2
                int r8 = 99 - r8
                int r7 = r7 * 17
                int r0 = r7 + 1
                byte[] r1 = $$d
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L_0x0018
                r3 = r1
                r4 = 0
                r1 = r8
                r8 = r6
                goto L_0x002f
            L_0x0018:
                r3 = 0
            L_0x0019:
                byte r4 = (byte) r8
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L_0x0028
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L_0x0028:
                byte r3 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r3
                r3 = r1
                r1 = r5
            L_0x002f:
                int r1 = r1 + r6
                int r6 = r1 + 3
                int r8 = r8 + 1
                r1 = r3
                r3 = r4
                r5 = r8
                r8 = r6
                r6 = r5
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pz.c.k(int, byte, short, java.lang.Object[]):void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:48:0x0208  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void l(byte r28, int r29, short r30, int r31, int r32, java.lang.Object[] r33) {
            /*
                r2 = 2
                r3 = 0
                r4 = 1
                com.facetec.sdk.hh r5 = new com.facetec.sdk.hh
                r5.<init>()
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                int r7 = f12646i
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x005e }
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x005e }
                r8[r4] = r7     // Catch:{ all -> 0x005e }
                java.lang.Integer r7 = java.lang.Integer.valueOf(r31)     // Catch:{ all -> 0x005e }
                r8[r3] = r7     // Catch:{ all -> 0x005e }
                r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x005e }
                java.lang.String r10 = ""
                if (r9 != 0) goto L_0x0061
                int r9 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x005e }
                int r11 = r9 + 24
                int r9 = android.text.TextUtils.indexOf(r10, r10)     // Catch:{ all -> 0x005e }
                r12 = 61914(0xf1da, float:8.676E-41)
                int r12 = r12 - r9
                char r12 = (char) r12     // Catch:{ all -> 0x005e }
                int r9 = android.view.KeyEvent.keyCodeFromString(r10)     // Catch:{ all -> 0x005e }
                int r13 = r9 + 411
                byte[] r9 = $$c     // Catch:{ all -> 0x005e }
                byte r9 = r9[r3]     // Catch:{ all -> 0x005e }
                int r14 = -r9
                byte r14 = (byte) r14     // Catch:{ all -> 0x005e }
                byte r9 = (byte) r9     // Catch:{ all -> 0x005e }
                int r15 = r9 + -1
                byte r15 = (byte) r15     // Catch:{ all -> 0x005e }
                java.lang.String r16 = $$g(r14, r9, r15)     // Catch:{ all -> 0x005e }
                java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x005e }
                java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005e }
                r9[r3] = r14     // Catch:{ all -> 0x005e }
                r9[r4] = r14     // Catch:{ all -> 0x005e }
                r14 = 1172566895(0x45e3f36f, float:7294.429)
                r15 = 0
                r17 = r9
                java.lang.Object r9 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x005e }
                goto L_0x0061
            L_0x005e:
                r0 = move-exception
                goto L_0x0336
            L_0x0061:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x005e }
                r11 = 0
                java.lang.Object r8 = r9.invoke(r11, r8)     // Catch:{ all -> 0x005e }
                java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x005e }
                int r8 = r8.intValue()     // Catch:{ all -> 0x005e }
                r9 = -1
                if (r8 != r9) goto L_0x007b
                int r12 = $10
                int r12 = r12 + 61
                int r12 = r12 % 128
                $11 = r12
                r12 = 1
                goto L_0x007c
            L_0x007b:
                r12 = 0
            L_0x007c:
                if (r12 == 0) goto L_0x01e5
                byte[] r8 = f12643f
                if (r8 == 0) goto L_0x015d
                int r9 = r8.length
                byte[] r1 = new byte[r9]
                int r17 = $10
                int r0 = r17 + 57
                int r0 = r0 % 128
                $11 = r0
                r0 = 0
            L_0x008e:
                if (r0 >= r9) goto L_0x015c
                int r17 = $10
                int r14 = r17 + 1
                int r15 = r14 % 128
                $11 = r15
                int r14 = r14 % r2
                r15 = 977406282(0x3a42094a, float:7.401897E-4)
                if (r14 != 0) goto L_0x0103
                byte r14 = r8[r0]
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x005e }
                java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x005e }
                r7[r3] = r14     // Catch:{ all -> 0x005e }
                java.lang.Object r14 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x005e }
                if (r14 != 0) goto L_0x00ed
                double r14 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)     // Catch:{ all -> 0x005e }
                r18 = 0
                r2 = 0
                int r20 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
                int r21 = 23 - r20
                float r14 = android.util.TypedValue.complexToFraction(r3, r2, r2)     // Catch:{ all -> 0x005e }
                int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
                int r2 = r2 + 19788
                char r2 = (char) r2     // Catch:{ all -> 0x005e }
                int r14 = android.os.Process.myTid()     // Catch:{ all -> 0x005e }
                int r14 = r14 >> 22
                int r14 = 808 - r14
                byte[] r15 = $$c     // Catch:{ all -> 0x005e }
                byte r15 = r15[r3]     // Catch:{ all -> 0x005e }
                int r15 = -r15
                byte r15 = (byte) r15     // Catch:{ all -> 0x005e }
                int r13 = r15 + 1
                byte r13 = (byte) r13     // Catch:{ all -> 0x005e }
                byte r11 = (byte) r13     // Catch:{ all -> 0x005e }
                java.lang.String r26 = $$g(r15, r13, r11)     // Catch:{ all -> 0x005e }
                java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x005e }
                java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005e }
                r11[r3] = r13     // Catch:{ all -> 0x005e }
                r24 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                r25 = 0
                r22 = r2
                r23 = r14
                r27 = r11
                java.lang.Object r14 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x005e }
            L_0x00ed:
                java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x005e }
                r2 = 0
                java.lang.Object r7 = r14.invoke(r2, r7)     // Catch:{ all -> 0x005e }
                java.lang.Byte r7 = (java.lang.Byte) r7     // Catch:{ all -> 0x005e }
                byte r2 = r7.byteValue()     // Catch:{ all -> 0x005e }
                r1[r0] = r2
                int r0 = r0 << r4
            L_0x00fd:
                r2 = 2
                r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                r11 = 0
                goto L_0x008e
            L_0x0103:
                byte r2 = r8[r0]
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x005e }
                java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x005e }
                r7[r3] = r2     // Catch:{ all -> 0x005e }
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x005e }
                if (r2 != 0) goto L_0x014b
                int r2 = android.text.TextUtils.getCapsMode(r10, r3, r3)     // Catch:{ all -> 0x005e }
                int r20 = 23 - r2
                r2 = 48
                int r11 = android.text.TextUtils.indexOf(r10, r2)     // Catch:{ all -> 0x005e }
                int r11 = r11 + 19789
                char r11 = (char) r11     // Catch:{ all -> 0x005e }
                int r13 = android.text.TextUtils.indexOf(r10, r2, r3)     // Catch:{ all -> 0x005e }
                int r2 = 807 - r13
                byte[] r13 = $$c     // Catch:{ all -> 0x005e }
                byte r13 = r13[r3]     // Catch:{ all -> 0x005e }
                int r13 = -r13
                byte r13 = (byte) r13     // Catch:{ all -> 0x005e }
                int r14 = r13 + 1
                byte r14 = (byte) r14     // Catch:{ all -> 0x005e }
                byte r15 = (byte) r14     // Catch:{ all -> 0x005e }
                java.lang.String r25 = $$g(r13, r14, r15)     // Catch:{ all -> 0x005e }
                java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x005e }
                java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005e }
                r13[r3] = r14     // Catch:{ all -> 0x005e }
                r23 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                r24 = 0
                r21 = r11
                r22 = r2
                r26 = r13
                java.lang.Object r2 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x005e }
            L_0x014b:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x005e }
                r11 = 0
                java.lang.Object r2 = r2.invoke(r11, r7)     // Catch:{ all -> 0x005e }
                java.lang.Byte r2 = (java.lang.Byte) r2     // Catch:{ all -> 0x005e }
                byte r2 = r2.byteValue()     // Catch:{ all -> 0x005e }
                r1[r0] = r2
                int r0 = r0 + r4
                goto L_0x00fd
            L_0x015c:
                r8 = r1
            L_0x015d:
                if (r8 == 0) goto L_0x01eb
                int r0 = $11
                int r0 = r0 + 93
                int r0 = r0 % 128
                $10 = r0
                byte[] r0 = f12643f
                int r1 = f12645h
                r2 = 2
                java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x005e }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x005e }
                r7[r4] = r1     // Catch:{ all -> 0x005e }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r32)     // Catch:{ all -> 0x005e }
                r7[r3] = r1     // Catch:{ all -> 0x005e }
                r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x005e }
                if (r1 != 0) goto L_0x01c6
                long r1 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x005e }
                r8 = -1
                int r11 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                int r20 = 25 - r11
                long r1 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x005e }
                r11 = 61915(0xf1db, float:8.6761E-41)
                int r13 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                int r11 = r11 - r13
                char r1 = (char) r11     // Catch:{ all -> 0x005e }
                int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x005e }
                int r2 = r2 >> 16
                int r2 = r2 + 411
                byte[] r8 = $$c     // Catch:{ all -> 0x005e }
                byte r8 = r8[r3]     // Catch:{ all -> 0x005e }
                int r9 = -r8
                byte r9 = (byte) r9     // Catch:{ all -> 0x005e }
                byte r8 = (byte) r8     // Catch:{ all -> 0x005e }
                int r11 = r8 + -1
                byte r11 = (byte) r11     // Catch:{ all -> 0x005e }
                java.lang.String r25 = $$g(r9, r8, r11)     // Catch:{ all -> 0x005e }
                r8 = 2
                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x005e }
                java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005e }
                r9[r3] = r8     // Catch:{ all -> 0x005e }
                r9[r4] = r8     // Catch:{ all -> 0x005e }
                r23 = 1172566895(0x45e3f36f, float:7294.429)
                r24 = 0
                r21 = r1
                r22 = r2
                r26 = r9
                java.lang.Object r1 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x005e }
            L_0x01c6:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x005e }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r7)     // Catch:{ all -> 0x005e }
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x005e }
                int r1 = r1.intValue()     // Catch:{ all -> 0x005e }
                byte r0 = r0[r1]
                long r0 = (long) r0
                r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                long r0 = r0 ^ r7
                int r1 = (int) r0
                byte r0 = (byte) r1
                int r1 = f12646i
                long r1 = (long) r1
                long r1 = r1 ^ r7
                int r2 = (int) r1
                int r0 = r0 + r2
                byte r8 = (byte) r0
            L_0x01e5:
                r13 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                goto L_0x0206
            L_0x01eb:
                short[] r0 = j
                int r1 = f12645h
                long r1 = (long) r1
                r13 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                long r1 = r1 ^ r13
                int r2 = (int) r1
                int r2 = r32 + r2
                short r0 = r0[r2]
                long r0 = (long) r0
                long r0 = r0 ^ r13
                int r1 = (int) r0
                short r0 = (short) r1
                int r1 = f12646i
                long r1 = (long) r1
                long r1 = r1 ^ r13
                int r2 = (int) r1
                int r0 = r0 + r2
                short r8 = (short) r0
            L_0x0206:
                if (r8 <= 0) goto L_0x032f
                int r0 = r32 + r8
                r1 = 2
                int r0 = r0 - r1
                int r1 = f12645h
                long r1 = (long) r1
                long r1 = r1 ^ r13
                int r2 = (int) r1
                int r0 = r0 + r2
                r1 = r12 ^ 1
                if (r1 == r4) goto L_0x0218
                r1 = 1
                goto L_0x0219
            L_0x0218:
                r1 = 0
            L_0x0219:
                int r0 = r0 + r1
                r5.f11806a = r0
                int r0 = f12644g
                r1 = 4
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x005e }
                r1 = 3
                r2[r1] = r6     // Catch:{ all -> 0x005e }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x005e }
                r1 = 2
                r2[r1] = r0     // Catch:{ all -> 0x005e }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r29)     // Catch:{ all -> 0x005e }
                r2[r4] = r0     // Catch:{ all -> 0x005e }
                r2[r3] = r5     // Catch:{ all -> 0x005e }
                r0 = 737241846(0x2bf16af6, float:1.7153768E-12)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x005e }
                if (r0 != 0) goto L_0x028a
                int r0 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x005e }
                int r0 = r0 >> 16
                int r20 = 24 - r0
                r0 = 48
                int r0 = android.text.TextUtils.indexOf(r10, r0, r3, r3)     // Catch:{ all -> 0x005e }
                r1 = -1
                int r9 = -1 - r0
                char r0 = (char) r9     // Catch:{ all -> 0x005e }
                long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x005e }
                r11 = 0
                int r1 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                int r1 = r1 + 1177
                byte[] r7 = $$c     // Catch:{ all -> 0x005e }
                byte r7 = r7[r3]     // Catch:{ all -> 0x005e }
                int r7 = -r7
                byte r7 = (byte) r7     // Catch:{ all -> 0x005e }
                r9 = 3
                int r10 = r7 + 3
                byte r9 = (byte) r10     // Catch:{ all -> 0x005e }
                r10 = 2
                int r11 = r9 + -2
                byte r10 = (byte) r11     // Catch:{ all -> 0x005e }
                java.lang.String r25 = $$g(r7, r9, r10)     // Catch:{ all -> 0x005e }
                r7 = 4
                java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x005e }
                java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                r7[r3] = r9     // Catch:{ all -> 0x005e }
                java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005e }
                r7[r4] = r10     // Catch:{ all -> 0x005e }
                r11 = 2
                r7[r11] = r10     // Catch:{ all -> 0x005e }
                r10 = 3
                r7[r10] = r9     // Catch:{ all -> 0x005e }
                r23 = -76927272(0xfffffffffb6a2ed8, float:-1.2159476E36)
                r24 = 0
                r21 = r0
                r22 = r1
                r26 = r7
                java.lang.Object r0 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x005e }
            L_0x028a:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x005e }
                r1 = 0
                java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ all -> 0x005e }
                java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
                char r1 = r5.f11809e
                r0.append(r1)
                char r0 = r5.f11809e
                r5.f11808d = r0
                byte[] r0 = f12643f
                if (r0 == 0) goto L_0x02d1
                int r1 = r0.length
                byte[] r2 = new byte[r1]
                r7 = 0
            L_0x02a4:
                if (r7 >= r1) goto L_0x02d0
                int r9 = $10
                int r9 = r9 + 77
                int r10 = r9 % 128
                $11 = r10
                r10 = 2
                int r9 = r9 % r10
                if (r9 != 0) goto L_0x02c1
                byte r9 = r0[r7]
                long r11 = (long) r9
                r13 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                long r11 = r11 / r13
                int r9 = (int) r11
                byte r9 = (byte) r9
                r2[r7] = r9
                int r7 = r7 % r4
                goto L_0x02a4
            L_0x02c1:
                r13 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                byte r9 = r0[r7]
                long r11 = (long) r9
                long r11 = r11 ^ r13
                int r9 = (int) r11
                byte r9 = (byte) r9
                r2[r7] = r9
                int r7 = r7 + r4
                goto L_0x02a4
            L_0x02d0:
                r0 = r2
            L_0x02d1:
                if (r0 == 0) goto L_0x02d5
                r0 = 1
                goto L_0x02d6
            L_0x02d5:
                r0 = 0
            L_0x02d6:
                r5.f11807c = r4
            L_0x02d8:
                int r1 = r5.f11807c
                if (r1 >= r8) goto L_0x032f
                if (r0 == 0) goto L_0x0302
                byte[] r1 = f12643f
                int r2 = r5.f11806a
                int r7 = r2 + -1
                r5.f11806a = r7
                byte r1 = r1[r2]
                long r1 = (long) r1
                r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                long r1 = r1 ^ r9
                int r2 = (int) r1
                byte r1 = (byte) r2
                char r2 = r5.f11808d
                int r1 = r1 + r30
                byte r1 = (byte) r1
                r1 = r1 ^ r28
                int r2 = r2 + r1
                char r1 = (char) r2
                r5.f11809e = r1
                r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                goto L_0x0320
            L_0x0302:
                short[] r1 = j
                int r2 = r5.f11806a
                int r7 = r2 + -1
                r5.f11806a = r7
                short r1 = r1[r2]
                long r1 = (long) r1
                r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                long r1 = r1 ^ r9
                int r2 = (int) r1
                short r1 = (short) r2
                char r2 = r5.f11808d
                int r1 = r1 + r30
                short r1 = (short) r1
                r1 = r1 ^ r28
                int r2 = r2 + r1
                char r1 = (char) r2
                r5.f11809e = r1
            L_0x0320:
                char r1 = r5.f11809e
                r6.append(r1)
                char r1 = r5.f11809e
                r5.f11808d = r1
                int r1 = r5.f11807c
                int r1 = r1 + r4
                r5.f11807c = r1
                goto L_0x02d8
            L_0x032f:
                java.lang.String r0 = r6.toString()
                r33[r3] = r0
                return
            L_0x0336:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x033d
                throw r1
            L_0x033d:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pz.c.l(byte, int, short, int, int, java.lang.Object[]):void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void m(short r7, int r8, int r9, java.lang.Object[] r10) {
            /*
                int r9 = r9 * 3
                int r9 = 99 - r9
                int r7 = r7 * 4
                int r7 = 1 - r7
                byte[] r0 = $$a
                int r8 = r8 * 3
                int r8 = 4 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L_0x0018
                r3 = r0
                r4 = 0
                r0 = r9
                r9 = r8
                goto L_0x002f
            L_0x0018:
                r3 = 0
            L_0x0019:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L_0x0028
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L_0x0028:
                byte r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r3
                r3 = r0
                r0 = r6
            L_0x002f:
                int r8 = -r8
                int r8 = r8 + r0
                int r9 = r9 + 1
                r0 = r3
                r3 = r4
                r6 = r9
                r9 = r8
                r8 = r6
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pz.c.m(short, int, int, java.lang.Object[]):void");
        }

        public final long a(qx qxVar, long j5) {
            f12647n = (f12648o + 93) % 128;
            try {
                long a3 = c().a(qxVar, j5);
                if (a3 > 0) {
                    int i6 = f12647n + 71;
                    f12648o = i6 % 128;
                    if (i6 % 2 != 0) {
                        this.f12651d /= a3;
                    } else {
                        this.f12651d += a3;
                    }
                }
                return a3;
            } catch (IOException e9) {
                e(e9);
                throw e9;
            }
        }

        public void close() {
            int i6 = f12648o + 1;
            f12647n = i6 % 128;
            if (i6 % 2 != 0) {
                super.close();
                e((IOException) null);
                f12647n = (f12648o + 33) % 128;
                return;
            }
            super.close();
            e((IOException) null);
            throw null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:57:0x082d A[Catch:{ all -> 0x08f2, Exception -> 0x08f0 }] */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x08fd A[SYNTHETIC, Splitter:B:70:0x08fd] */
        /* JADX WARNING: Removed duplicated region for block: B:88:0x0c4f  */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x0c51  */
        /* JADX WARNING: Removed duplicated region for block: B:92:0x0c57 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x0c58  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] e(int r30, int r31) {
            /*
                r1 = r30
                r2 = r31
                java.lang.String r3 = ""
                int r4 = ~r1
                com.facetec.sdk.fa.AnonymousClass4.c()
                r5 = 0
                r9 = -1
                r12 = 48
                r10 = 16
                r11 = 0
                r14 = 1
                int r0 = android.text.TextUtils.indexOf(r3, r12)     // Catch:{ Exception -> 0x0398 }
                int r0 = -1 - r0
                byte r0 = (byte) r0     // Catch:{ Exception -> 0x0398 }
                int r7 = android.text.TextUtils.lastIndexOf(r3, r12, r11)     // Catch:{ Exception -> 0x0398 }
                int r8 = r7 * 868
                r16 = -539742252(0xffffffffdfd42fd4, float:-3.0579345E19)
                r17 = r8 ^ r16
                r8 = r8 & r16
                int r8 = r8 << r14
                int r17 = r17 + r8
                int r8 = ~r7     // Catch:{ Exception -> 0x0398 }
                int r15 = ~r1     // Catch:{ Exception -> 0x0398 }
                r16 = r8 ^ r15
                r8 = r8 & r15
                r8 = r16 | r8
                int r8 = ~r8     // Catch:{ Exception -> 0x0398 }
                r16 = -2008314494(0xffffffff884b8d82, float:-6.125443E-34)
                r13 = r16 | r4
                int r13 = ~r13     // Catch:{ Exception -> 0x0398 }
                r18 = r8 ^ r13
                r8 = r8 & r13
                r8 = r18 | r8
                int r8 = r8 * -867
                int r8 = -r8
                int r8 = -r8
                r13 = r17 & r8
                r8 = r17 | r8
                int r13 = r13 + r8
                int r8 = ~r7     // Catch:{ Exception -> 0x0398 }
                r17 = -2008314494(0xffffffff884b8d82, float:-6.125443E-34)
                r18 = r8 ^ r17
                r19 = r8 & r17
                r9 = r18 | r19
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                r12 = r8 | r1
                int r12 = ~r12     // Catch:{ Exception -> 0x0398 }
                r18 = r9 ^ r12
                r9 = r9 & r12
                r9 = r18 | r9
                r12 = r16 | r1
                int r12 = ~r12     // Catch:{ Exception -> 0x0398 }
                r18 = r9 ^ r12
                r9 = r9 & r12
                r9 = r18 | r9
                int r9 = r9 * -1734
                r12 = r13 | r9
                int r12 = r12 << r14
                r9 = r9 ^ r13
                int r12 = r12 - r9
                r9 = r8 ^ r17
                r13 = r8 & r17
                r9 = r9 | r13
                r13 = r9 ^ r4
                r9 = r9 & r4
                r9 = r9 | r13
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                r13 = 2008314493(0x77b4727d, float:7.319809E33)
                r8 = r8 | r13
                r13 = r8 ^ r1
                r8 = r8 & r1
                r8 = r8 | r13
                int r8 = ~r8     // Catch:{ Exception -> 0x0398 }
                r13 = r9 ^ r8
                r8 = r8 & r9
                r8 = r8 | r13
                r9 = r16 ^ r7
                r7 = r16 & r7
                r7 = r7 | r9
                r9 = r7 ^ r1
                r7 = r7 & r1
                r7 = r7 | r9
                int r7 = ~r7     // Catch:{ Exception -> 0x0398 }
                r9 = r8 ^ r7
                r7 = r7 & r8
                r7 = r7 | r9
                int r7 = r7 * 867
                int r17 = r7 + r12
                double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r11)     // Catch:{ Exception -> 0x0398 }
                int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                short r7 = (short) r9     // Catch:{ Exception -> 0x0398 }
                int r8 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x0398 }
                int r8 = r8 >> r10
                int r8 = -r8
                r9 = r8 & -44
                r8 = r8 | -44
                int r19 = r9 + r8
                int r8 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x0398 }
                int r8 = r8 >> r10
                int r8 = -r8
                int r8 = -r8
                r9 = -681960676(0xffffffffd75a1b1c, float:-2.39809969E14)
                r12 = r8 ^ r9
                r8 = r8 & r9
                int r8 = r8 << r14
                int r20 = r12 + r8
                java.lang.Object[] r8 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x0398 }
                r16 = r0
                r18 = r7
                r21 = r8
                l(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x0398 }
                r0 = r8[r11]     // Catch:{ Exception -> 0x0398 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0398 }
                r7 = 48
                int r8 = android.text.TextUtils.indexOf(r3, r7, r11)     // Catch:{ Exception -> 0x0398 }
                r7 = -1
                int r9 = -1 - r8
                byte r7 = (byte) r9     // Catch:{ Exception -> 0x0398 }
                int r8 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x0398 }
                int r8 = r8 >> r10
                int r8 = -r8
                int r8 = -r8
                r9 = 2008314506(0x77b4728a, float:7.319817E33)
                r12 = r8 | r9
                int r12 = r12 << r14
                r8 = r8 ^ r9
                int r17 = r12 - r8
                int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ Exception -> 0x0398 }
                int r8 = r8 >> r10
                short r8 = (short) r8     // Catch:{ Exception -> 0x0398 }
                double r12 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r11)     // Catch:{ Exception -> 0x0398 }
                int r9 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
                int r9 = -r9
                int r9 = -r9
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                int r19 = -45 - r9
                r9 = 0
                float r12 = android.graphics.PointF.length(r9, r9)     // Catch:{ Exception -> 0x0398 }
                r13 = -681960657(0xffffffffd75a1b2f, float:-2.39810288E14)
                int r12 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
                int r9 = -r12
                r12 = r9 ^ r13
                r9 = r9 & r13
                int r9 = r9 << r14
                int r20 = r12 + r9
                java.lang.Object[] r9 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x0398 }
                r16 = r7
                r18 = r8
                r21 = r9
                l(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x0398 }
                r7 = r9[r11]     // Catch:{ Exception -> 0x0398 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0398 }
                java.lang.String[] r0 = new java.lang.String[]{r0, r7}     // Catch:{ Exception -> 0x0398 }
                int r7 = f12648o
                int r7 = r7 + 117
                int r7 = r7 % 128
                f12647n = r7
                r7 = 2
                r8 = 0
            L_0x011c:
                if (r8 >= r7) goto L_0x0307
                int r7 = f12647n
                r9 = r7 & 23
                r7 = r7 | 23
                int r9 = r9 + r7
                int r9 = r9 % 128
                f12648o = r9
                r7 = r0[r8]     // Catch:{ Exception -> 0x0398 }
                r9 = 48
                int r12 = android.text.TextUtils.indexOf(r3, r9)     // Catch:{ Exception -> 0x0398 }
                int r9 = -r12
                int r9 = -r9
                r12 = r9 ^ 1
                r9 = r9 & r14
                int r9 = r9 << r14
                int r12 = r12 + r9
                byte r9 = (byte) r12     // Catch:{ Exception -> 0x0398 }
                r12 = 0
                int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r12)     // Catch:{ Exception -> 0x0398 }
                int r6 = com.facetec.sdk.or.AnonymousClass2.d()     // Catch:{ Exception -> 0x0398 }
                int r12 = r5 * -563
                r13 = 826317316(0x31409a04, float:2.8027225E-9)
                r16 = r12 & r13
                r12 = r12 | r13
                int r16 = r16 + r12
                int r12 = ~r5     // Catch:{ Exception -> 0x0398 }
                int r13 = ~r6     // Catch:{ Exception -> 0x0398 }
                r17 = -2008314485(0xffffffff884b8d8b, float:-6.1254473E-34)
                r18 = r17 ^ r13
                r13 = r17 & r13
                r13 = r18 | r13
                int r13 = ~r13     // Catch:{ Exception -> 0x0398 }
                r17 = r12 ^ r13
                r12 = r12 & r13
                r12 = r17 | r12
                r13 = 2008314484(0x77b47274, float:7.319803E33)
                r17 = r6 ^ r13
                r18 = r6 & r13
                r10 = r17 | r18
                int r10 = ~r10     // Catch:{ Exception -> 0x0398 }
                r17 = r12 ^ r10
                r10 = r10 & r12
                r10 = r17 | r10
                int r10 = r10 * -564
                int r10 = ~r10     // Catch:{ Exception -> 0x0398 }
                int r16 = r16 - r10
                int r16 = r16 + -1
                int r10 = ~r5     // Catch:{ Exception -> 0x0398 }
                r12 = r10 ^ r13
                r17 = r10 & r13
                r12 = r12 | r17
                r12 = r12 | r6
                int r12 = ~r12     // Catch:{ Exception -> 0x0398 }
                int r12 = r12 * 1128
                int r12 = -r12
                int r12 = -r12
                int r12 = ~r12     // Catch:{ Exception -> 0x0398 }
                int r16 = r16 - r12
                int r16 = r16 + -1
                int r6 = ~r6     // Catch:{ Exception -> 0x0398 }
                r12 = r10 ^ r6
                r6 = r6 & r10
                r6 = r6 | r12
                int r6 = ~r6     // Catch:{ Exception -> 0x0398 }
                r10 = r5 ^ r13
                r5 = r5 & r13
                r5 = r5 | r10
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                r10 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r10
                int r5 = r5 * 564
                int r5 = -r5
                int r5 = -r5
                r6 = r16 & r5
                r5 = r16 | r5
                int r17 = r6 + r5
                r5 = 48
                int r6 = android.text.TextUtils.lastIndexOf(r3, r5, r11, r11)     // Catch:{ Exception -> 0x0398 }
                int r5 = -r6
                int r6 = r5 * 530
                int r6 = -r6
                int r6 = -r6
                r10 = r6 ^ 1058(0x422, float:1.483E-42)
                r6 = r6 & 1058(0x422, float:1.483E-42)
                int r6 = r6 << r14
                int r10 = r10 + r6
                int r10 = r10 + -530
                r6 = r15 ^ r5
                r12 = r15 & r5
                r6 = r6 | r12
                int r6 = ~r6     // Catch:{ Exception -> 0x0398 }
                int r12 = ~r5     // Catch:{ Exception -> 0x0398 }
                r12 = r12 | r5
                int r12 = ~r12     // Catch:{ Exception -> 0x0398 }
                r13 = r6 ^ r12
                r6 = r6 & r12
                r6 = r6 | r13
                int r6 = r6 * 529
                r12 = r10 ^ r6
                r6 = r6 & r10
                int r6 = r6 << r14
                int r12 = r12 + r6
                r6 = r5 ^ r1
                r5 = r5 & r1
                r5 = r5 | r6
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                int r5 = r5 * 529
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                int r12 = r12 - r5
                int r12 = r12 - r14
                short r5 = (short) r12     // Catch:{ Exception -> 0x0398 }
                int r6 = android.text.TextUtils.getOffsetAfter(r3, r11)     // Catch:{ Exception -> 0x0398 }
                int r6 = -r6
                r10 = r6 ^ -44
                r6 = r6 & -44
                int r6 = r6 << r14
                int r19 = r10 + r6
                int r6 = android.text.TextUtils.getCapsMode(r3, r11, r11)     // Catch:{ Exception -> 0x0398 }
                int r6 = -r6
                int r10 = r6 * 236
                r12 = -919086231(0xffffffffc937db69, float:-753078.56)
                int r10 = r10 - r12
                int r12 = ~r6     // Catch:{ Exception -> 0x0398 }
                r13 = r12 ^ r15
                r16 = r12 & r15
                r13 = r13 | r16
                int r13 = ~r13     // Catch:{ Exception -> 0x0398 }
                r16 = -681960639(0xffffffffd75a1b41, float:-2.39810589E14)
                r13 = r13 | r16
                int r13 = r13 * -235
                int r13 = r13 + r10
                r10 = r12 ^ r1
                r18 = r12 & r1
                r10 = r10 | r18
                int r10 = ~r10     // Catch:{ Exception -> 0x0398 }
                r18 = r10 ^ r16
                r10 = r10 & r16
                r10 = r18 | r10
                int r10 = r10 * -470
                int r10 = r10 + r13
                r13 = 681960638(0x28a5e4be, float:1.8417881E-14)
                r18 = r13 ^ r6
                r6 = r6 & r13
                r6 = r18 | r6
                int r6 = ~r6     // Catch:{ Exception -> 0x0398 }
                r13 = r12 ^ r16
                r12 = r12 & r16
                r12 = r12 | r13
                r12 = r12 | r1
                int r12 = ~r12     // Catch:{ Exception -> 0x0398 }
                r13 = r6 ^ r12
                r6 = r6 & r12
                r6 = r6 | r13
                int r6 = r6 * 235
                int r6 = ~r6     // Catch:{ Exception -> 0x0398 }
                int r10 = r10 - r6
                int r20 = r10 + -1
                java.lang.Object[] r6 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x0398 }
                r16 = r9
                r18 = r5
                r21 = r6
                l(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x0398 }
                r5 = r6[r11]     // Catch:{ Exception -> 0x0398 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0398 }
                java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ Exception -> 0x0398 }
                java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ Exception -> 0x0398 }
                java.lang.reflect.Method r6 = r5.getMethod(r7, r6)     // Catch:{ Exception -> 0x0398 }
                r7 = 0
                java.lang.Object r5 = r6.invoke(r5, r7)     // Catch:{ Exception -> 0x0398 }
                java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x0398 }
                boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x0398 }
                if (r5 != 0) goto L_0x0256
                r5 = r8 | 1
                int r5 = r5 << r14
                r6 = r8 ^ 1
                int r8 = r5 - r6
                r5 = 0
                r7 = 2
                r10 = 16
                goto L_0x011c
            L_0x0256:
                r0 = r1 & 1
                int r0 = ~r0     // Catch:{ Exception -> 0x0398 }
                r5 = r1 | 1
                r0 = r0 & r5
                r5 = 4
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x0398 }
                int[] r5 = new int[r14]     // Catch:{ Exception -> 0x0398 }
                r6[r11] = r5     // Catch:{ Exception -> 0x0398 }
                int[] r5 = new int[r14]     // Catch:{ Exception -> 0x0398 }
                r7 = 2
                r6[r7] = r5     // Catch:{ Exception -> 0x0398 }
                int[] r7 = new int[r14]     // Catch:{ Exception -> 0x0398 }
                r8 = 3
                r6[r8] = r7     // Catch:{ Exception -> 0x0398 }
                int[] r7 = (int[]) r7     // Catch:{ Exception -> 0x0398 }
                r7[r11] = r1     // Catch:{ Exception -> 0x0398 }
                int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x0398 }
                r5[r11] = r0     // Catch:{ Exception -> 0x0398 }
                r5 = 0
                r6[r14] = r5     // Catch:{ Exception -> 0x0398 }
                int r0 = android.os.Process.myPid()     // Catch:{ Exception -> 0x0398 }
                int r5 = ~r0     // Catch:{ Exception -> 0x0398 }
                r7 = -245661334(0xfffffffff15b816a, float:-1.0869387E30)
                r5 = r5 | r7
                int r5 = r5 * 1444
                r7 = -619394533(0xffffffffdb14ca1b, float:-4.1880514E16)
                int r5 = r5 + r7
                r7 = 765540900(0x2da13a24, float:1.83294E-11)
                r7 = r7 | r0
                int r7 = ~r7     // Catch:{ Exception -> 0x0398 }
                r8 = -799375030(0xffffffffd05a814a, float:-1.46636247E10)
                r7 = r7 | r8
                r8 = 587547825(0x230544b1, float:7.2244904E-18)
                r0 = r0 | r8
                int r0 = ~r0     // Catch:{ Exception -> 0x0398 }
                r0 = r0 | r7
                r7 = -1444(0xfffffffffffffa5c, float:NaN)
                r8 = 1273823290(0x4bed003a, float:3.106418E7)
                int r0 = android.support.v4.media.session.h.k(r0, r7, r5, r8)     // Catch:{ Exception -> 0x0398 }
                r5 = r0 ^ 16
                r7 = 16
                r0 = r0 & r7
                int r0 = r0 << r14
                int r5 = r5 + r0
                int r0 = com.facetec.sdk.or.AnonymousClass2.d()     // Catch:{ Exception -> 0x0398 }
                int r7 = r5 * 592
                int r8 = r2 * -590
                int r8 = ~r8     // Catch:{ Exception -> 0x0398 }
                int r7 = r7 - r8
                int r7 = r7 - r14
                int r8 = ~r5     // Catch:{ Exception -> 0x0398 }
                r9 = r8 ^ r2
                r10 = r8 & r2
                r9 = r9 | r10
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                int r9 = r9 * -1182
                r10 = r7 ^ r9
                r7 = r7 & r9
                int r7 = r7 << r14
                int r10 = r10 + r7
                int r7 = ~r2     // Catch:{ Exception -> 0x0398 }
                r9 = r8 ^ r7
                r12 = r8 & r7
                r9 = r9 | r12
                int r12 = ~r0     // Catch:{ Exception -> 0x0398 }
                r13 = r9 ^ r12
                r9 = r9 & r12
                r9 = r9 | r13
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                r5 = r5 | r2
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                r12 = r9 ^ r5
                r5 = r5 & r9
                r5 = r5 | r12
                int r5 = r5 * -591
                r9 = r10 | r5
                int r9 = r9 << r14
                r5 = r5 ^ r10
                int r9 = r9 - r5
                r5 = r0 ^ r8
                r0 = r0 & r8
                r0 = r0 | r5
                r5 = r0 ^ r7
                r0 = r0 & r7
                r0 = r0 | r5
                int r0 = r0 * 591
                int r0 = -r0
                int r0 = -r0
                r5 = r9 ^ r0
                r0 = r0 & r9
                int r0 = r0 << r14
                int r5 = r5 + r0
                int r0 = r5 << 13
                int r7 = ~r0     // Catch:{ Exception -> 0x0398 }
                r7 = r7 & r5
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                r0 = r0 & r5
                r0 = r0 | r7
                int r5 = r0 >>> 17
                int r7 = ~r5     // Catch:{ Exception -> 0x0398 }
                r7 = r7 & r0
                int r0 = ~r0     // Catch:{ Exception -> 0x0398 }
                r0 = r0 & r5
                r0 = r0 | r7
                int r5 = r0 << 5
                r7 = r0 & r5
                int r7 = ~r7     // Catch:{ Exception -> 0x0398 }
                r0 = r0 | r5
                r0 = r0 & r7
                r5 = r6[r11]     // Catch:{ Exception -> 0x0398 }
                int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x0398 }
                r5[r11] = r0     // Catch:{ Exception -> 0x0398 }
            L_0x0304:
                r5 = 2
                goto L_0x0405
            L_0x0307:
                r5 = 4
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x0398 }
                int[] r0 = new int[r14]     // Catch:{ Exception -> 0x0398 }
                r6[r11] = r0     // Catch:{ Exception -> 0x0398 }
                int[] r0 = new int[r14]     // Catch:{ Exception -> 0x0398 }
                r5 = 2
                r6[r5] = r0     // Catch:{ Exception -> 0x0398 }
                int[] r5 = new int[r14]     // Catch:{ Exception -> 0x0398 }
                r7 = 3
                r6[r7] = r5     // Catch:{ Exception -> 0x0398 }
                int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x0398 }
                r5[r11] = r1     // Catch:{ Exception -> 0x0398 }
                int[] r0 = (int[]) r0     // Catch:{ Exception -> 0x0398 }
                r0[r11] = r1     // Catch:{ Exception -> 0x0398 }
                r5 = 0
                r6[r14] = r5     // Catch:{ Exception -> 0x0398 }
                int r0 = android.os.Process.myUid()     // Catch:{ Exception -> 0x0398 }
                int r0 = ~r0     // Catch:{ Exception -> 0x0398 }
                r5 = 749043157(0x2ca57dd5, float:4.7035522E-12)
                r5 = r5 | r0
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                r7 = 604045568(0x24010100, float:2.7973263E-17)
                r5 = r5 | r7
                int r5 = r5 * -828
                r7 = 724088769(0x2b28b7c1, float:5.99406E-13)
                int r5 = r5 + r7
                r7 = 749043157(0x2ca57dd5, float:4.7035522E-12)
                r0 = r0 | r7
                r7 = -828(0xfffffffffffffcc4, float:NaN)
                r8 = -1732444200(0xffffffff98bcffd8, float:-4.8855197E-24)
                int r0 = android.support.v4.media.session.h.k(r0, r7, r5, r8)     // Catch:{ Exception -> 0x0398 }
                int r5 = r0 << 1
                int r5 = r5 - r0
                int r0 = r5 * -344
                int r7 = r2 * -344
                int r7 = r7 + r0
                int r0 = ~r5     // Catch:{ Exception -> 0x0398 }
                int r8 = ~r2     // Catch:{ Exception -> 0x0398 }
                r9 = r0 | r8
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                r10 = r0 ^ r1
                r12 = r0 & r1
                r10 = r10 | r12
                int r10 = ~r10     // Catch:{ Exception -> 0x0398 }
                r12 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r12
                int r9 = r9 * 345
                int r9 = -r9
                int r9 = -r9
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                int r7 = r7 - r9
                int r7 = r7 - r14
                int r9 = ~r5     // Catch:{ Exception -> 0x0398 }
                r10 = r9 ^ r15
                r9 = r9 & r15
                r9 = r9 | r10
                int r9 = ~r9     // Catch:{ Exception -> 0x0398 }
                r5 = r5 | r8
                int r5 = ~r5     // Catch:{ Exception -> 0x0398 }
                r8 = r9 ^ r5
                r5 = r5 & r9
                r5 = r5 | r8
                int r5 = r5 * 345
                int r5 = r5 + r7
                int r7 = ~r2     // Catch:{ Exception -> 0x0398 }
                r8 = r0 ^ r7
                r0 = r0 & r7
                r0 = r0 | r8
                r7 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r7
                int r0 = ~r0     // Catch:{ Exception -> 0x0398 }
                int r0 = r0 * 345
                int r0 = -r0
                int r0 = -r0
                r7 = r5 & r0
                r0 = r0 | r5
                int r7 = r7 + r0
                int r0 = r7 << 13
                r0 = r0 ^ r7
                int r5 = r0 >>> 17
                r0 = r0 ^ r5
                int r5 = r0 << 5
                int r7 = ~r5     // Catch:{ Exception -> 0x0398 }
                r7 = r7 & r0
                int r0 = ~r0     // Catch:{ Exception -> 0x0398 }
                r0 = r0 & r5
                r0 = r0 | r7
                r5 = r6[r11]     // Catch:{ Exception -> 0x0398 }
                int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x0398 }
                r5[r11] = r0     // Catch:{ Exception -> 0x0398 }
                goto L_0x0304
            L_0x0398:
                r0 = r1 ^ 2
                r5 = 4
                java.lang.Object[] r6 = new java.lang.Object[r5]
                int[] r5 = new int[r14]
                r6[r11] = r5
                int[] r5 = new int[r14]
                r7 = 2
                r6[r7] = r5
                int[] r7 = new int[r14]
                r8 = 3
                r6[r8] = r7
                int[] r7 = (int[]) r7
                r7[r11] = r1
                int[] r5 = (int[]) r5
                r5[r11] = r0
                r5 = 0
                r6[r14] = r5
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                long r7 = r0.getId()
                int r0 = (int) r7
                int r5 = ~r0
                r7 = 539394922(0x2026836a, float:1.4104228E-19)
                r5 = r5 | r7
                int r5 = r5 * 1324
                r7 = -1038449657(0xffffffffc21a8407, float:-38.628933)
                int r5 = r5 + r7
                r7 = 540982123(0x203ebb6b, float:1.6155637E-19)
                r7 = r7 | r0
                int r7 = ~r7
                r8 = 812106602(0x3067c36a, float:8.431501E-10)
                r0 = r0 | r8
                int r0 = ~r0
                r0 = r0 | r7
                r7 = -1324(0xfffffffffffffad4, float:NaN)
                r8 = 1197232790(0x475c5296, float:56402.586)
                int r0 = android.support.v4.media.session.h.k(r0, r7, r5, r8)
                r5 = r0 & 16
                r7 = 16
                r0 = r0 | r7
                int r5 = r5 + r0
                r0 = r2 & r5
                r5 = r5 | r2
                int r0 = r0 + r5
                int r5 = r0 << 13
                r7 = r0 & r5
                int r7 = ~r7
                r0 = r0 | r5
                r0 = r0 & r7
                int r5 = r0 >>> 17
                int r7 = ~r5
                r7 = r7 & r0
                int r0 = ~r0
                r0 = r0 & r5
                r0 = r0 | r7
                int r5 = r0 << 5
                r7 = r0 & r5
                int r7 = ~r7
                r0 = r0 | r5
                r0 = r0 & r7
                r5 = r6[r11]
                int[] r5 = (int[]) r5
                r5[r11] = r0
                goto L_0x0304
            L_0x0405:
                r0 = r6[r5]
                int[] r0 = (int[]) r0
                r0 = r0[r11]
                if (r1 == r0) goto L_0x0419
                int r0 = f12648o
                r1 = r0 & 125(0x7d, float:1.75E-43)
                r0 = r0 | 125(0x7d, float:1.75E-43)
                int r1 = r1 + r0
                int r1 = r1 % 128
                f12647n = r1
                return r6
            L_0x0419:
                r0 = 784632420(0x2ec48a64, float:8.937631E-11)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x045a }
                if (r0 != 0) goto L_0x045d
                int r0 = android.text.TextUtils.getCapsMode(r3, r11, r11)     // Catch:{ all -> 0x045a }
                int r23 = r0 + 24
                int r0 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x045a }
                r5 = 16
                int r0 = r0 >> r5
                r5 = 44502(0xadd6, float:6.236E-41)
                int r5 = r5 - r0
                char r0 = (char) r5     // Catch:{ all -> 0x045a }
                int r5 = android.view.Gravity.getAbsoluteGravity(r11, r11)     // Catch:{ all -> 0x045a }
                int r5 = r5 + 1662
                byte r6 = (byte) r11     // Catch:{ all -> 0x045a }
                byte r7 = (byte) r6     // Catch:{ all -> 0x045a }
                byte r8 = (byte) r7     // Catch:{ all -> 0x045a }
                java.lang.Object[] r9 = new java.lang.Object[r14]     // Catch:{ all -> 0x045a }
                m(r6, r7, r8, r9)     // Catch:{ all -> 0x045a }
                r6 = r9[r11]     // Catch:{ all -> 0x045a }
                r28 = r6
                java.lang.String r28 = (java.lang.String) r28     // Catch:{ all -> 0x045a }
                java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ all -> 0x045a }
                r26 = -27275702(0xfffffffffe5fce4a, float:-7.437224E37)
                r27 = 0
                r24 = r0
                r25 = r5
                r29 = r6
                java.lang.Object r0 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x045a }
                goto L_0x045d
            L_0x045a:
                r0 = move-exception
                goto L_0x0ce8
            L_0x045d:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x045a }
                r5 = 0
                java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x045a }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x045a }
                long r5 = r0.longValue()     // Catch:{ all -> 0x045a }
                r0 = -530769185(0xffffffffe05d1adf, float:-6.3729167E19)
                long r7 = (long) r0
                r0 = 100511130(0x5fdad9a, float:2.3855777E-35)
                int r0 = android.support.v4.media.session.h.i(r0)
                r9 = -500(0xfffffffffffffe0c, float:NaN)
                long r9 = (long) r9
                long r12 = r9 * r7
                long r9 = r9 * r5
                long r9 = r9 + r12
                r12 = 501(0x1f5, float:7.02E-43)
                long r12 = (long) r12
                r17 = r12
                r15 = -1
                long r11 = (long) r15
                long r19 = r5 ^ r11
                long r23 = r19 | r7
                long r23 = r23 ^ r11
                long r7 = r7 ^ r11
                long r25 = r7 | r5
                long r14 = (long) r0
                long r25 = r25 | r14
                long r25 = r25 ^ r11
                long r23 = r23 | r25
                long r23 = r23 * r17
                long r23 = r23 + r9
                r0 = 1002(0x3ea, float:1.404E-42)
                long r9 = (long) r0
                long r19 = r7 | r19
                long r19 = r19 ^ r11
                long r9 = r9 * r19
                long r9 = r9 + r23
                long r14 = r14 ^ r11
                long r7 = r7 | r14
                long r5 = r5 | r7
                long r5 = r5 ^ r11
                long r5 = r5 * r17
                long r5 = r5 + r9
                r0 = -721105482(0xffffffffd504cdb6, float:-9.126191E12)
                long r7 = (long) r0
                long r5 = r5 + r7
                r0 = 32
                long r7 = r5 >> r0
                int r0 = (int) r7
                int r7 = android.support.v4.media.session.h.h()
                r8 = -1957183021(0xffffffff8b57c1d3, float:-4.155331E-32)
                r9 = r8 | r7
                int r9 = ~r9
                r10 = 1610618412(0x6000162c, float:3.691845E19)
                r9 = r9 | r10
                int r9 = r9 * 336
                r10 = 501358106(0x1de21e1a, float:5.9852826E-21)
                int r9 = r9 + r10
                r10 = -519956610(0xffffffffe102177e, float:-1.499856E20)
                r11 = r10 | r7
                int r11 = ~r11
                r12 = 173392001(0xa55c081, float:1.0291783E-32)
                r11 = r11 | r12
                int r11 = r11 * -168
                int r11 = r11 + r9
                int r7 = ~r7
                r7 = r7 | r10
                int r7 = ~r7
                r7 = r7 | r8
                int r7 = r7 * 168
                int r7 = r7 + r11
                r0 = r0 & r7
                int r6 = (int) r5
                r5 = 1097768858(0x416e9f9a, float:14.913965)
                int r5 = android.support.v4.media.session.h.i(r5)
                r7 = -895473183(0xffffffffcaa029e1, float:-5248240.5)
                r7 = r7 | r5
                int r7 = ~r7
                r8 = -541753228(0xffffffffdfb58074, float:-2.6157162E19)
                r7 = r7 | r8
                int r7 = r7 * 672
                r9 = 367081461(0x15e137f5, float:9.096506E-26)
                int r7 = r7 + r9
                int r9 = ~r5
                r10 = 895473182(0x355fd61e, float:8.3385555E-7)
                r10 = r10 | r9
                int r10 = ~r10
                r5 = r5 | r8
                int r5 = ~r5
                r5 = r5 | r10
                int r5 = r5 * -672
                int r5 = r5 + r7
                r7 = 541753227(0x204a7f8b, float:1.7152266E-19)
                r7 = r7 | r9
                int r7 = ~r7
                r8 = 353730580(0x15158014, float:3.0191346E-26)
                r7 = r7 | r8
                int r7 = r7 * 672
                int r7 = r7 + r5
                r5 = r6 & r7
                r6 = r0 ^ r5
                r0 = r0 & r5
                r0 = r0 | r6
                r5 = 407(0x197, float:5.7E-43)
                r6 = 1
                if (r0 != r6) goto L_0x05ce
                int r0 = ~r1
                r7 = r1 ^ 10
                r8 = 4
                java.lang.Object[] r9 = new java.lang.Object[r8]
                int[] r8 = new int[r6]
                r10 = 0
                r9[r10] = r8
                int[] r11 = new int[r6]
                r12 = 2
                r9[r12] = r11
                int[] r12 = new int[r6]
                r13 = 3
                r9[r13] = r12
                int[] r12 = (int[]) r12
                r12[r10] = r1
                int[] r11 = (int[]) r11
                r11[r10] = r7
                r7 = 0
                r9[r6] = r7
                r6 = 280470554(0x10b7a41a, float:7.243361E-29)
                r6 = r6 | r1
                int r6 = ~r6
                r7 = 793270945(0x2f485aa1, float:1.8222092E-10)
                r7 = r7 | r6
                int r7 = r7 * -814
                r10 = -847744138(0xffffffffcd787376, float:-2.60519776E8)
                int r7 = r7 + r10
                r10 = -1072618172(0xffffffffc0112544, float:-2.2678995)
                r10 = r10 | r4
                int r10 = ~r10
                r11 = 1123328(0x112400, float:1.574118E-39)
                r10 = r10 | r11
                r6 = r6 | r10
                int r6 = r6 * 407
                int r6 = r6 + r7
                r7 = -280470555(0xffffffffef485be5, float:-6.2008096E28)
                r7 = r7 | r1
                int r7 = ~r7
                r7 = r7 | r11
                r10 = 1072618171(0x3feedabb, float:1.8660501)
                r10 = r10 | r1
                int r10 = ~r10
                r7 = r7 | r10
                r10 = 16
                int r6 = android.support.v4.media.session.h.k(r7, r5, r6, r10)
                int r7 = r6 * -518
                int r10 = r2 * -518
                int r10 = -r10
                int r10 = -r10
                int r10 = ~r10
                int r7 = r7 - r10
                r10 = 1
                int r7 = r7 - r10
                int r10 = ~r6
                r11 = r10 ^ r4
                r12 = r10 & r4
                r11 = r11 | r12
                int r11 = ~r11
                r12 = r2 ^ r11
                r11 = r11 & r2
                r11 = r11 | r12
                int r11 = r11 * 519
                int r11 = -r11
                int r11 = -r11
                r12 = r7 | r11
                r13 = 1
                int r12 = r12 << r13
                r7 = r7 ^ r11
                int r12 = r12 - r7
                r7 = r10 ^ r0
                r0 = r0 & r10
                r0 = r0 | r7
                r7 = r0 ^ r2
                r0 = r0 & r2
                r0 = r0 | r7
                int r0 = ~r0
                r7 = r6 ^ r2
                r10 = r6 & r2
                r7 = r7 | r10
                r10 = r7 ^ r1
                r7 = r7 & r1
                r7 = r7 | r10
                int r7 = ~r7
                r10 = r0 ^ r7
                r0 = r0 & r7
                r0 = r0 | r10
                int r0 = r0 * -519
                r7 = r12 ^ r0
                r0 = r0 & r12
                r10 = 1
                int r0 = r0 << r10
                int r7 = r7 + r0
                r0 = r2 ^ r1
                r10 = r2 & r1
                r0 = r0 | r10
                int r0 = ~r0
                r10 = r6 ^ r0
                r0 = r0 & r6
                r0 = r0 | r10
                int r0 = r0 * 519
                int r0 = -r0
                int r0 = -r0
                r6 = r7 & r0
                r0 = r0 | r7
                int r6 = r6 + r0
                int r0 = r6 << 13
                int r7 = ~r0
                r7 = r7 & r6
                int r6 = ~r6
                r0 = r0 & r6
                r0 = r0 | r7
                int r6 = r0 >>> 17
                r7 = r0 & r6
                int r7 = ~r7
                r0 = r0 | r6
                r0 = r0 & r7
                int r6 = r0 << 5
                r0 = r0 ^ r6
                int[] r8 = (int[]) r8
                r6 = 0
                r8[r6] = r0
            L_0x05cb:
                r7 = 2
                goto L_0x065c
            L_0x05ce:
                r6 = 0
                r7 = 4
                java.lang.Object[] r9 = new java.lang.Object[r7]
                r7 = 1
                int[] r0 = new int[r7]
                r9[r6] = r0
                int[] r0 = new int[r7]
                r8 = 2
                r9[r8] = r0
                int[] r8 = new int[r7]
                r10 = 3
                r9[r10] = r8
                int[] r8 = (int[]) r8
                r8[r6] = r1
                int[] r0 = (int[]) r0
                r0[r6] = r1
                r6 = 0
                r9[r7] = r6
                r0 = -1036785849(0xffffffffc233e747, float:-44.975857)
                r0 = r0 | r1
                int r0 = ~r0
                r6 = 281542680(0x10c80018, float:7.8886235E-29)
                r0 = r0 | r6
                int r0 = r0 * 1504
                r6 = 1737616677(0x6791ed25, float:1.3782354E24)
                int r0 = r0 + r6
                r6 = -755243169(0xffffffffd2fbe75f, float:-5.40959277E11)
                r6 = r6 | r1
                int r6 = ~r6
                r7 = -1504(0xfffffffffffffa20, float:NaN)
                r8 = 1377043632(0x521404b0, float:1.58933451E11)
                int r0 = android.support.v4.media.session.h.k(r6, r7, r0, r8)
                int r6 = com.facetec.sdk.fh.a.AnonymousClass4.e()
                int r7 = r0 * 367
                int r8 = r2 * 367
                int r8 = ~r8
                int r7 = r7 - r8
                r8 = 1
                int r7 = r7 - r8
                r10 = r0 | r2
                int r10 = r10 * -366
                r11 = r7 ^ r10
                r7 = r7 & r10
                int r7 = r7 << r8
                int r11 = r11 + r7
                int r7 = ~r2
                r8 = r7 | r6
                int r8 = ~r8
                r10 = r0 ^ r8
                r8 = r8 & r0
                r8 = r8 | r10
                int r8 = r8 * -366
                int r8 = ~r8
                int r11 = r11 - r8
                r8 = 1
                int r11 = r11 - r8
                int r8 = ~r0
                r8 = r8 | r2
                int r8 = ~r8
                r0 = r0 | r7
                r7 = r0 ^ r6
                r0 = r0 & r6
                r0 = r0 | r7
                int r0 = ~r0
                r0 = r0 | r8
                int r0 = r0 * 366
                int r0 = -r0
                int r0 = -r0
                r6 = r11 & r0
                r0 = r0 | r11
                int r6 = r6 + r0
                int r0 = r6 << 13
                int r7 = ~r0
                r7 = r7 & r6
                int r6 = ~r6
                r0 = r0 & r6
                r0 = r0 | r7
                int r6 = r0 >>> 17
                int r7 = ~r6
                r7 = r7 & r0
                int r0 = ~r0
                r0 = r0 & r6
                r0 = r0 | r7
                int r6 = r0 << 5
                r7 = r0 & r6
                int r7 = ~r7
                r0 = r0 | r6
                r0 = r0 & r7
                r6 = 0
                r7 = r9[r6]
                int[] r7 = (int[]) r7
                r7[r6] = r0
                goto L_0x05cb
            L_0x065c:
                r0 = r9[r7]
                int[] r0 = (int[]) r0
                r0 = r0[r6]
                if (r1 == r0) goto L_0x0672
                int r0 = f12647n
                r1 = r0 ^ 107(0x6b, float:1.5E-43)
                r0 = r0 & 107(0x6b, float:1.5E-43)
                r2 = 1
                int r0 = r0 << r2
                int r1 = r1 + r0
                int r1 = r1 % 128
                f12648o = r1
                return r9
            L_0x0672:
                java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x077d }
                int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x077d }
                r7 = 16
                int r6 = r6 >> r7
                byte r6 = (byte) r6     // Catch:{ Exception -> 0x077d }
                int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ Exception -> 0x077d }
                int r7 = r7 >> 24
                int r7 = -r7
                r8 = 2008314434(0x77b47242, float:7.3197723E33)
                r9 = r7 | r8
                r10 = 1
                int r9 = r9 << r10
                r7 = r7 ^ r8
                int r24 = r9 - r7
                r7 = 0
                r8 = 0
                float r9 = android.util.TypedValue.complexToFraction(r8, r7, r7)     // Catch:{ Exception -> 0x077d }
                int r8 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                short r7 = (short) r8     // Catch:{ Exception -> 0x077d }
                r8 = 48
                int r9 = android.text.TextUtils.indexOf(r3, r8)     // Catch:{ Exception -> 0x077d }
                int r8 = r9 * 483
                r10 = r8 ^ -10406(0xffffffffffffd75a, float:NaN)
                r8 = r8 & -10406(0xffffffffffffd75a, float:NaN)
                r11 = 1
                int r8 = r8 << r11
                int r10 = r10 + r8
                int r8 = ~r9     // Catch:{ Exception -> 0x077d }
                r11 = r8 ^ 42
                r12 = r8 & 42
                r11 = r11 | r12
                int r11 = ~r11     // Catch:{ Exception -> 0x077d }
                r8 = r8 | r4
                int r8 = ~r8     // Catch:{ Exception -> 0x077d }
                r12 = r11 ^ r8
                r8 = r8 & r11
                r8 = r8 | r12
                int r8 = r8 * -241
                int r8 = -r8
                int r8 = -r8
                r11 = r10 & r8
                r8 = r8 | r10
                int r11 = r11 + r8
                r8 = r9 | -43
                int r8 = r8 * -482
                int r8 = -r8
                int r8 = -r8
                int r8 = ~r8     // Catch:{ Exception -> 0x077d }
                int r11 = r11 - r8
                r8 = 1
                int r11 = r11 - r8
                r8 = 42
                r10 = r8 ^ r9
                r8 = r8 & r9
                r8 = r8 | r10
                int r8 = ~r8     // Catch:{ Exception -> 0x077d }
                int r9 = ~r9     // Catch:{ Exception -> 0x077d }
                int r10 = ~r1     // Catch:{ Exception -> 0x077d }
                r12 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r12
                r10 = r9 ^ -43
                r9 = r9 & -43
                r9 = r9 | r10
                int r9 = ~r9     // Catch:{ Exception -> 0x077d }
                r8 = r8 | r9
                int r8 = r8 * 241
                int r26 = r8 + r11
                int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ Exception -> 0x077d }
                int r8 = r8 >> 8
                r9 = -681960623(0xffffffffd75a1b51, float:-2.39810858E14)
                r10 = r8 & r9
                r8 = r8 | r9
                int r27 = r10 + r8
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x077d }
                r23 = r6
                r25 = r7
                r28 = r9
                l(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x077d }
                r6 = 0
                r7 = r9[r6]     // Catch:{ Exception -> 0x077d }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x077d }
                r0.<init>(r7)     // Catch:{ Exception -> 0x077d }
                boolean r6 = r0.canRead()     // Catch:{ Exception -> 0x077d }
                if (r6 != 0) goto L_0x070a
                com.facetec.sdk.on.f()
            L_0x0707:
                r6 = 0
                goto L_0x0786
            L_0x070a:
                java.io.FileReader r6 = new java.io.FileReader     // Catch:{ Exception -> 0x077d }
                r6.<init>(r0)     // Catch:{ Exception -> 0x077d }
                java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ Exception -> 0x077d }
                r7.<init>(r6)     // Catch:{ Exception -> 0x077d }
                java.lang.String r0 = r7.readLine()     // Catch:{ all -> 0x0775 }
                int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0775 }
                r9 = 16
                int r8 = r8 >> r9
                byte r8 = (byte) r8     // Catch:{ all -> 0x0775 }
                r9 = 0
                int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)     // Catch:{ all -> 0x0775 }
                int r10 = -r10
                r11 = 2008314497(0x77b47281, float:7.3198113E33)
                r12 = r10 ^ r11
                r10 = r10 & r11
                r11 = 1
                int r10 = r10 << r11
                int r24 = r12 + r10
                float r10 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0775 }
                r11 = 0
                int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
                short r10 = (short) r10     // Catch:{ all -> 0x0775 }
                int r11 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0775 }
                r12 = 16
                int r11 = r11 >> r12
                int r11 = ~r11     // Catch:{ all -> 0x0775 }
                int r26 = -45 - r11
                int r11 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x0775 }
                int r9 = -r11
                r11 = -681960583(0xffffffffd75a1b79, float:-2.39811529E14)
                r12 = r9 & r11
                r9 = r9 | r11
                int r27 = r12 + r9
                r9 = 1
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0775 }
                r23 = r8
                r25 = r10
                r28 = r11
                l(r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x0775 }
                r8 = 0
                r9 = r11[r8]     // Catch:{ all -> 0x0775 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0775 }
                boolean r8 = r0.equals(r9)     // Catch:{ all -> 0x0775 }
                if (r8 != 0) goto L_0x076e
                r6.close()     // Catch:{ Exception -> 0x077d }
                r7.close()     // Catch:{ Exception -> 0x077d }
                r6 = r0
                goto L_0x0786
            L_0x076e:
                r6.close()     // Catch:{ Exception -> 0x077d }
                r7.close()     // Catch:{ Exception -> 0x077d }
                goto L_0x077d
            L_0x0775:
                r0 = move-exception
                r6.close()     // Catch:{ Exception -> 0x077d }
                r7.close()     // Catch:{ Exception -> 0x077d }
                throw r0     // Catch:{ Exception -> 0x077d }
            L_0x077d:
                int r0 = f12648o
                int r0 = r0 + 31
                int r0 = r0 % 128
                f12647n = r0
                goto L_0x0707
            L_0x0786:
                java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x08f0 }
                r7 = 0
                int r8 = android.graphics.Color.alpha(r7)     // Catch:{ Exception -> 0x08f0 }
                byte r7 = (byte) r8     // Catch:{ Exception -> 0x08f0 }
                long r8 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x08f0 }
                r10 = -1
                int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                int r8 = -r12
                int r8 = ~r8     // Catch:{ Exception -> 0x08f0 }
                r9 = 2008314434(0x77b47242, float:7.3197723E33)
                int r24 = r9 - r8
                int r8 = android.os.Process.getGidForName(r3)     // Catch:{ Exception -> 0x08f0 }
                int r8 = -r8
                r9 = -1
                int r8 = r8 + r9
                short r8 = (short) r8     // Catch:{ Exception -> 0x08f0 }
                long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x08f0 }
                r11 = 0
                int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                int r9 = -r14
                r10 = r9 | -43
                r11 = 1
                int r10 = r10 << r11
                r9 = r9 ^ -43
                int r26 = r10 - r9
                r9 = 0
                int r10 = android.text.TextUtils.indexOf(r3, r3, r9, r9)     // Catch:{ Exception -> 0x08f0 }
                int r9 = r10 * 615
                r11 = 1430007828(0x553c3014, float:1.29321675E13)
                int r9 = r9 + r11
                int r11 = ~r10     // Catch:{ Exception -> 0x08f0 }
                r12 = -681960580(0xffffffffd75a1b7c, float:-2.39811579E14)
                r14 = r11 ^ r12
                r15 = r11 & r12
                r14 = r14 | r15
                int r14 = ~r14     // Catch:{ Exception -> 0x08f0 }
                r15 = r1 ^ r14
                r14 = r14 & r1
                r14 = r14 | r15
                r15 = 681960579(0x28a5e483, float:1.8417781E-14)
                r17 = r15 ^ r10
                r15 = r15 & r10
                r15 = r17 | r15
                int r15 = ~r15     // Catch:{ Exception -> 0x08f0 }
                r14 = r14 | r15
                int r14 = r14 * 614
                int r14 = r14 + r9
                int r9 = ~r1     // Catch:{ Exception -> 0x08f0 }
                r11 = r11 | r9
                int r11 = ~r11     // Catch:{ Exception -> 0x08f0 }
                int r15 = ~r10     // Catch:{ Exception -> 0x08f0 }
                r13 = r15 | r12
                int r13 = ~r13     // Catch:{ Exception -> 0x08f0 }
                r18 = r11 ^ r13
                r11 = r11 & r13
                r11 = r18 | r11
                r13 = r9 | r12
                int r13 = ~r13     // Catch:{ Exception -> 0x08f0 }
                r18 = r11 ^ r13
                r11 = r11 & r13
                r11 = r18 | r11
                int r11 = r11 * -1228
                int r11 = r11 + r14
                r13 = 681960579(0x28a5e483, float:1.8417781E-14)
                r14 = r15 ^ r13
                r13 = r13 & r15
                r13 = r13 | r14
                r14 = r13 ^ r9
                r9 = r9 & r13
                r9 = r9 | r14
                int r9 = ~r9     // Catch:{ Exception -> 0x08f0 }
                r13 = r4 ^ r10
                r10 = r10 & r4
                r10 = r10 | r13
                r13 = r10 ^ r12
                r10 = r10 & r12
                r10 = r10 | r13
                int r10 = ~r10     // Catch:{ Exception -> 0x08f0 }
                r9 = r9 | r10
                int r9 = r9 * 614
                int r9 = -r9
                int r9 = -r9
                r10 = r11 ^ r9
                r9 = r9 & r11
                r11 = 1
                int r9 = r9 << r11
                int r27 = r10 + r9
                java.lang.Object[] r9 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x08f0 }
                r23 = r7
                r25 = r8
                r28 = r9
                l(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x08f0 }
                r7 = 0
                r8 = r9[r7]     // Catch:{ Exception -> 0x08f0 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x08f0 }
                r0.<init>(r8)     // Catch:{ Exception -> 0x08f0 }
                boolean r7 = r0.canRead()     // Catch:{ Exception -> 0x08f0 }
                if (r7 == 0) goto L_0x08fa
                java.io.FileReader r7 = new java.io.FileReader     // Catch:{ Exception -> 0x08f0 }
                r7.<init>(r0)     // Catch:{ Exception -> 0x08f0 }
                java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch:{ Exception -> 0x08f0 }
                r8.<init>(r7)     // Catch:{ Exception -> 0x08f0 }
                java.lang.String r0 = r8.readLine()     // Catch:{ all -> 0x08f2 }
                r9 = 0
                int r10 = android.view.Gravity.getAbsoluteGravity(r9, r9)     // Catch:{ all -> 0x08f2 }
                byte r10 = (byte) r10     // Catch:{ all -> 0x08f2 }
                r11 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r3, r11, r9)     // Catch:{ all -> 0x08f2 }
                int r3 = -r3
                r11 = 2008314435(0x77b47243, float:7.319773E33)
                r12 = r3 & r11
                r3 = r3 | r11
                int r24 = r12 + r3
                int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x08f2 }
                r11 = 16
                int r3 = r3 >> r11
                short r3 = (short) r3     // Catch:{ all -> 0x08f2 }
                int r11 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x08f2 }
                int r9 = -r11
                int r9 = ~r9     // Catch:{ all -> 0x08f2 }
                int r26 = -45 - r9
                int r9 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x08f2 }
                int r9 = r9 >> 24
                int r9 = -r9
                int r11 = com.facetec.sdk.fm.b.d.e()     // Catch:{ all -> 0x08f2 }
                int r12 = r9 * 55
                r14 = -44665289(0xfffffffffd567637, float:-1.7816787E37)
                r15 = r12 ^ r14
                r12 = r12 & r14
                r13 = 1
                int r12 = r12 << r13
                int r15 = r15 + r12
                int r12 = ~r9     // Catch:{ all -> 0x08f2 }
                r14 = -681960549(0xffffffffd75a1b9b, float:-2.39812099E14)
                r17 = r12 ^ r14
                r12 = r12 & r14
                r12 = r17 | r12
                int r12 = ~r12     // Catch:{ all -> 0x08f2 }
                int r13 = ~r11     // Catch:{ all -> 0x08f2 }
                r18 = r13 ^ r14
                r13 = r13 & r14
                r13 = r18 | r13
                int r13 = ~r13     // Catch:{ all -> 0x08f2 }
                r14 = r12 ^ r13
                r12 = r12 & r13
                r12 = r12 | r14
                int r12 = r12 * -108
                r13 = r15 & r12
                r12 = r12 | r15
                int r12 = r12 + r13
                int r13 = ~r9     // Catch:{ all -> 0x08f2 }
                r14 = r13 ^ r11
                r13 = r13 & r11
                r13 = r13 | r14
                int r13 = ~r13     // Catch:{ all -> 0x08f2 }
                r14 = 681960548(0x28a5e464, float:1.8417729E-14)
                r15 = r14 ^ r9
                r14 = r14 & r9
                r14 = r14 | r15
                int r14 = ~r14     // Catch:{ all -> 0x08f2 }
                r15 = r13 ^ r14
                r13 = r13 & r14
                r13 = r13 | r15
                int r14 = ~r11     // Catch:{ all -> 0x08f2 }
                r15 = r14 ^ r9
                r14 = r14 & r9
                r14 = r14 | r15
                int r14 = ~r14     // Catch:{ all -> 0x08f2 }
                r15 = r13 ^ r14
                r13 = r13 & r14
                r13 = r13 | r15
                int r13 = r13 * 54
                int r13 = -r13
                int r14 = -r13
                r13 = r12 | r14
                r15 = 1
                int r17 = r13 << 1
                r12 = r12 ^ r14
                int r17 = r17 - r12
                r12 = 681960548(0x28a5e464, float:1.8417729E-14)
                r9 = r9 | r12
                int r9 = ~r9     // Catch:{ all -> 0x08f2 }
                r12 = r11 ^ r9
                r9 = r9 & r11
                r9 = r9 | r12
                int r9 = r9 * 54
                int r9 = -r9
                int r9 = -r9
                r11 = r17 & r9
                r9 = r17 | r9
                int r27 = r11 + r9
                r9 = 1
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x08f2 }
                r23 = r10
                r25 = r3
                r28 = r11
                l(r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x08f2 }
                r3 = 0
                r9 = r11[r3]     // Catch:{ all -> 0x08f2 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x08f2 }
                boolean r0 = r0.equals(r9)     // Catch:{ all -> 0x08f2 }
                r7.close()     // Catch:{ Exception -> 0x08f0 }
                r8.close()     // Catch:{ Exception -> 0x08f0 }
                int r3 = f12648o
                int r3 = r3 + 47
                int r3 = r3 % 128
                f12647n = r3
                goto L_0x08fb
            L_0x08f0:
                goto L_0x08fa
            L_0x08f2:
                r0 = move-exception
                r7.close()     // Catch:{ Exception -> 0x08f0 }
                r8.close()     // Catch:{ Exception -> 0x08f0 }
                throw r0     // Catch:{ Exception -> 0x08f0 }
            L_0x08fa:
                r0 = 0
            L_0x08fb:
                if (r0 == 0) goto L_0x0c5a
                java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x0ba0 }
                r3 = 0
                int r7 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ Exception -> 0x0ba0 }
                int r3 = r7 * -813
                r8 = -1744830464(0xffffffff98000000, float:-1.6543612E-24)
                int r3 = r3 + r8
                r8 = -16777217(0xfffffffffeffffff, float:-1.7014117E38)
                r9 = r8 ^ r7
                r10 = r8 & r7
                r9 = r9 | r10
                int r9 = ~r9     // Catch:{ Exception -> 0x0ba0 }
                r10 = r7 ^ r1
                r11 = r7 & r1
                r10 = r10 | r11
                int r10 = ~r10     // Catch:{ Exception -> 0x0ba0 }
                r11 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r11
                int r9 = r9 * -814
                int r9 = -r9
                int r9 = -r9
                r11 = r3 ^ r9
                r3 = r3 & r9
                r9 = 1
                int r3 = r3 << r9
                int r11 = r11 + r3
                r3 = r8 ^ r4
                r8 = r8 & r4
                r3 = r3 | r8
                int r3 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                int r7 = ~r7     // Catch:{ Exception -> 0x0ba0 }
                r8 = 16777216(0x1000000, float:2.3509887E-38)
                r9 = r7 ^ r8
                r12 = r7 & r8
                r9 = r9 | r12
                int r9 = ~r9     // Catch:{ Exception -> 0x0ba0 }
                r3 = r3 | r9
                r9 = r3 ^ r10
                r3 = r3 & r10
                r3 = r3 | r9
                int r3 = r3 * 407
                int r3 = r3 + r11
                r9 = r7 | r8
                int r9 = ~r9     // Catch:{ Exception -> 0x0ba0 }
                r10 = r7 ^ r1
                r7 = r7 & r1
                r7 = r7 | r10
                int r7 = ~r7     // Catch:{ Exception -> 0x0ba0 }
                r10 = r9 ^ r7
                r7 = r7 & r9
                r7 = r7 | r10
                r8 = r8 | r1
                int r8 = ~r8     // Catch:{ Exception -> 0x0ba0 }
                r9 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r9
                int r7 = r7 * 407
                int r5 = -r7
                int r5 = -r5
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                int r3 = r3 - r5
                r5 = 1
                int r3 = r3 - r5
                byte r7 = (byte) r3     // Catch:{ Exception -> 0x0ba0 }
                r3 = 0
                int r8 = android.os.Process.getThreadPriority(r3)     // Catch:{ Exception -> 0x0ba0 }
                int r3 = r8 * -657
                int r3 = -r3
                int r3 = -r3
                r9 = 13180(0x337c, float:1.8469E-41)
                r10 = r9 | r3
                int r10 = r10 << r5
                r3 = r3 ^ r9
                int r10 = r10 - r3
                r3 = -21
                r5 = r3 ^ r8
                r3 = r3 & r8
                r3 = r3 | r5
                int r3 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                int r5 = ~r8     // Catch:{ Exception -> 0x0ba0 }
                r9 = r5 ^ 20
                r5 = r5 & 20
                r5 = r5 | r9
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                r3 = r3 | r5
                r5 = r1 ^ 20
                r9 = r1 & 20
                r5 = r5 | r9
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                r9 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r9
                int r3 = r3 * -658
                int r3 = -r3
                int r3 = -r3
                r5 = r10 ^ r3
                r3 = r3 & r10
                r9 = 1
                int r3 = r3 << r9
                int r5 = r5 + r3
                int r3 = ~r8     // Catch:{ Exception -> 0x0ba0 }
                r8 = r3 ^ 20
                r3 = r3 & 20
                r3 = r3 | r8
                int r8 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                int r8 = r8 * 658
                int r8 = -r8
                int r8 = -r8
                int r8 = ~r8     // Catch:{ Exception -> 0x0ba0 }
                int r5 = r5 - r8
                r8 = 1
                int r5 = r5 - r8
                int r3 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                r8 = r1 | 20
                int r8 = ~r8     // Catch:{ Exception -> 0x0ba0 }
                r9 = r3 ^ r8
                r3 = r3 & r8
                r3 = r3 | r9
                int r3 = r3 * 658
                int r3 = r3 + r5
                int r3 = r3 >> 6
                int r5 = r3 * -244
                r8 = 124111724(0x765cb6c, float:1.7287826E-34)
                r9 = r5 | r8
                r10 = 1
                int r9 = r9 << r10
                r5 = r5 ^ r8
                int r9 = r9 - r5
                r5 = -2008314435(0xffffffff884b8dbd, float:-6.1254703E-34)
                r8 = r5 ^ r4
                r10 = r5 & r4
                r8 = r8 | r10
                int r8 = ~r8     // Catch:{ Exception -> 0x0ba0 }
                r10 = -2008314435(0xffffffff884b8dbd, float:-6.1254703E-34)
                r11 = r10 ^ r3
                r12 = r10 & r3
                r11 = r11 | r12
                int r11 = ~r11     // Catch:{ Exception -> 0x0ba0 }
                r8 = r8 | r11
                int r8 = r8 * -245
                int r8 = r8 + r9
                r9 = r5 ^ r1
                r5 = r5 & r1
                r5 = r5 | r9
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                int r5 = r5 * -245
                r9 = r8 ^ r5
                r5 = r5 & r8
                r8 = 1
                int r5 = r5 << r8
                int r9 = r9 + r5
                r5 = r10 ^ r1
                r8 = r10 & r1
                r5 = r5 | r8
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                r8 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r8
                int r3 = r3 * 245
                int r8 = r3 + r9
                int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x0ba0 }
                r5 = 16
                int r3 = r3 >> r5
                short r9 = (short) r3     // Catch:{ Exception -> 0x0ba0 }
                int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x0ba0 }
                int r3 = r3 >> r5
                int r5 = com.facetec.sdk.gd.AnonymousClass20.c()     // Catch:{ Exception -> 0x0ba0 }
                int r10 = r3 * -1975
                r11 = 43516(0xa9fc, float:6.0979E-41)
                int r10 = r10 - r11
                int r11 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                r11 = r11 | -44
                int r11 = ~r11     // Catch:{ Exception -> 0x0ba0 }
                r12 = r5 ^ r11
                r11 = r11 & r5
                r11 = r11 | r12
                int r11 = r11 * 988
                int r11 = r11 + r10
                r10 = 43
                r12 = r10 ^ r3
                r14 = r10 & r3
                r12 = r12 | r14
                int r12 = ~r12     // Catch:{ Exception -> 0x0ba0 }
                int r14 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                r15 = r14 ^ r3
                r17 = r14 & r3
                r15 = r15 | r17
                int r15 = ~r15     // Catch:{ Exception -> 0x0ba0 }
                r17 = r12 ^ r15
                r12 = r12 & r15
                r12 = r17 | r12
                int r12 = r12 * -1976
                r15 = r11 | r12
                r13 = 1
                int r15 = r15 << r13
                r11 = r11 ^ r12
                int r15 = r15 - r11
                int r3 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                r11 = r3 ^ -44
                r3 = r3 & -44
                r3 = r3 | r11
                int r3 = ~r3     // Catch:{ Exception -> 0x0ba0 }
                r11 = r10 ^ r5
                r5 = r5 & r10
                r5 = r5 | r11
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                r10 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r10
                r5 = r14 | -44
                int r5 = ~r5     // Catch:{ Exception -> 0x0ba0 }
                r10 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r10
                int r3 = r3 * 988
                int r3 = -r3
                int r3 = -r3
                r5 = r15 | r3
                r10 = 1
                int r5 = r5 << r10
                r3 = r3 ^ r15
                int r3 = r5 - r3
                r5 = 0
                double r11 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)     // Catch:{ Exception -> 0x0ba0 }
                r5 = -681960548(0xffffffffd75a1b9c, float:-2.39812116E14)
                r13 = 0
                int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                int r11 = -r15
                int r11 = -r11
                r12 = r11 ^ r5
                r5 = r5 & r11
                int r5 = r5 << r10
                int r11 = r12 + r5
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0ba0 }
                r10 = r3
                r12 = r5
                l(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x0ba0 }
                r3 = 0
                r5 = r5[r3]     // Catch:{ Exception -> 0x0ba0 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0ba0 }
                r0.<init>(r5)     // Catch:{ Exception -> 0x0ba0 }
                boolean r3 = r0.canRead()     // Catch:{ Exception -> 0x0ba0 }
                r5 = 1
                if (r3 == r5) goto L_0x0a70
            L_0x0a6d:
                r0 = 0
                goto L_0x0bab
            L_0x0a70:
                java.io.FileReader r3 = new java.io.FileReader     // Catch:{ Exception -> 0x0ba0 }
                r3.<init>(r0)     // Catch:{ Exception -> 0x0ba0 }
                java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0ba0 }
                r5.<init>(r3)     // Catch:{ Exception -> 0x0ba0 }
                java.lang.String r0 = r5.readLine()     // Catch:{ all -> 0x0ba3 }
                r7 = 0
                int r9 = android.widget.ExpandableListView.getPackedPositionType(r7)     // Catch:{ all -> 0x0ba3 }
                byte r7 = (byte) r9     // Catch:{ all -> 0x0ba3 }
                r8 = 0
                r9 = 0
                float r10 = android.util.TypedValue.complexToFraction(r9, r8, r8)     // Catch:{ all -> 0x0ba3 }
                r9 = 2008314436(0x77b47244, float:7.3197736E33)
                r11 = 1845645668(0x6e025164, float:1.0082862E28)
                r12 = -2008314437(0xffffffff884b8dbb, float:-6.1254694E-34)
                r14 = -2008314437(0xffffffff884b8dbb, float:-6.1254694E-34)
                r15 = -2008314437(0xffffffff884b8dbb, float:-6.1254694E-34)
                int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                int r8 = -r8
                int r10 = r8 * -183
                r17 = r10 ^ r11
                r10 = r10 & r11
                r11 = 1
                int r10 = r10 << r11
                int r17 = r17 + r10
                int r10 = ~r8     // Catch:{ all -> 0x0ba3 }
                int r11 = ~r1     // Catch:{ all -> 0x0ba3 }
                r18 = r10 ^ r11
                r10 = r10 & r11
                r10 = r18 | r10
                r18 = r10 ^ r9
                r10 = r10 & r9
                r10 = r18 | r10
                int r10 = ~r10     // Catch:{ all -> 0x0ba3 }
                r18 = r12 ^ r11
                r12 = r12 & r11
                r12 = r18 | r12
                r12 = r12 | r8
                int r12 = ~r12     // Catch:{ all -> 0x0ba3 }
                r18 = r10 ^ r12
                r10 = r10 & r12
                r10 = r18 | r10
                int r10 = r10 * -184
                r12 = r17 ^ r10
                r10 = r17 & r10
                r13 = 1
                int r10 = r10 << r13
                int r12 = r12 + r10
                int r10 = ~r8     // Catch:{ all -> 0x0ba3 }
                r17 = r10 ^ r14
                r14 = r14 & r10
                r14 = r17 | r14
                int r14 = ~r14     // Catch:{ all -> 0x0ba3 }
                r10 = r10 | r11
                int r10 = ~r10     // Catch:{ all -> 0x0ba3 }
                r17 = r14 ^ r10
                r10 = r10 & r14
                r10 = r17 | r10
                r14 = r15 ^ r11
                r11 = r11 & r15
                r11 = r11 | r14
                int r11 = ~r11     // Catch:{ all -> 0x0ba3 }
                r14 = r10 ^ r11
                r10 = r10 & r11
                r10 = r10 | r14
                int r10 = r10 * 184
                int r10 = -r10
                int r10 = -r10
                r11 = r12 & r10
                r10 = r10 | r12
                int r11 = r11 + r10
                r10 = r8 ^ r9
                r8 = r8 & r9
                r8 = r8 | r10
                int r8 = r8 * 184
                int r8 = ~r8     // Catch:{ all -> 0x0ba3 }
                int r11 = r11 - r8
                r8 = 1
                int r18 = r11 + -1
                int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0ba3 }
                r9 = 16
                int r8 = r8 >> r9
                short r8 = (short) r8     // Catch:{ all -> 0x0ba3 }
                long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0ba3 }
                r11 = -1
                int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                int r9 = -r14
                int r10 = com.facetec.sdk.gd.AnonymousClass33.a()     // Catch:{ all -> 0x0ba3 }
                int r11 = r9 * 141
                r12 = r11 | 5977(0x1759, float:8.376E-42)
                r13 = 1
                int r12 = r12 << r13
                r11 = r11 ^ 5977(0x1759, float:8.376E-42)
                int r12 = r12 - r11
                int r11 = ~r9     // Catch:{ all -> 0x0ba3 }
                r14 = r11 ^ -43
                r15 = r11 & -43
                r14 = r14 | r15
                int r14 = ~r14     // Catch:{ all -> 0x0ba3 }
                int r15 = ~r9     // Catch:{ all -> 0x0ba3 }
                r17 = r15 ^ r10
                r15 = r15 & r10
                r15 = r17 | r15
                int r15 = ~r15     // Catch:{ all -> 0x0ba3 }
                r17 = r14 ^ r15
                r14 = r14 & r15
                r14 = r17 | r14
                int r14 = r14 * -280
                int r14 = -r14
                int r14 = -r14
                int r14 = ~r14     // Catch:{ all -> 0x0ba3 }
                int r12 = r12 - r14
                r13 = 1
                int r12 = r12 - r13
                r14 = r11 ^ r10
                r15 = r11 & r10
                r14 = r14 | r15
                int r14 = ~r14     // Catch:{ all -> 0x0ba3 }
                r15 = 42
                r17 = r15 ^ r10
                r19 = r15 & r10
                r13 = r17 | r19
                int r13 = ~r13     // Catch:{ all -> 0x0ba3 }
                r17 = r14 ^ r13
                r13 = r13 & r14
                r13 = r17 | r13
                int r13 = r13 * 140
                r14 = r12 ^ r13
                r12 = r12 & r13
                r13 = 1
                int r12 = r12 << r13
                int r14 = r14 + r12
                r12 = r11 ^ 42
                r17 = r11 & 42
                r12 = r12 | r17
                r17 = r12 ^ r10
                r12 = r12 & r10
                r12 = r17 | r12
                int r12 = ~r12     // Catch:{ all -> 0x0ba3 }
                int r10 = ~r10     // Catch:{ all -> 0x0ba3 }
                r17 = r11 ^ r10
                r11 = r11 & r10
                r11 = r17 | r11
                r17 = r11 ^ -43
                r11 = r11 & -43
                r11 = r17 | r11
                int r11 = ~r11     // Catch:{ all -> 0x0ba3 }
                r11 = r11 | r12
                r12 = r15 ^ r10
                r10 = r10 & r15
                r10 = r10 | r12
                r12 = r10 ^ r9
                r9 = r9 & r10
                r9 = r9 | r12
                int r9 = ~r9     // Catch:{ all -> 0x0ba3 }
                r9 = r9 | r11
                int r9 = r9 * 140
                int r9 = -r9
                int r9 = -r9
                int r9 = ~r9     // Catch:{ all -> 0x0ba3 }
                int r14 = r14 - r9
                r9 = 1
                int r20 = r14 + -1
                r10 = 0
                int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r10)     // Catch:{ all -> 0x0ba3 }
                int r10 = -r10
                int r10 = -r10
                r11 = -681960549(0xffffffffd75a1b9b, float:-2.39812099E14)
                r12 = r10 ^ r11
                r10 = r10 & r11
                int r10 = r10 << r9
                int r21 = r12 + r10
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0ba3 }
                r17 = r7
                r19 = r8
                r22 = r10
                l(r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0ba3 }
                r7 = 0
                r8 = r10[r7]     // Catch:{ all -> 0x0ba3 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0ba3 }
                boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x0ba3 }
                r3.close()     // Catch:{ Exception -> 0x0ba0 }
                r5.close()     // Catch:{ Exception -> 0x0ba0 }
                goto L_0x0bab
            L_0x0ba0:
                goto L_0x0a6d
            L_0x0ba3:
                r0 = move-exception
                r3.close()     // Catch:{ Exception -> 0x0ba0 }
                r5.close()     // Catch:{ Exception -> 0x0ba0 }
                throw r0     // Catch:{ Exception -> 0x0ba0 }
            L_0x0bab:
                if (r0 == 0) goto L_0x0c5a
                if (r6 == 0) goto L_0x0c5a
                r0 = r1 & -21
                r3 = r4 & 20
                r0 = r0 | r3
                r3 = 4
                java.lang.Object[] r3 = new java.lang.Object[r3]
                r4 = 1
                int[] r5 = new int[r4]
                r7 = 0
                r3[r7] = r5
                int[] r5 = new int[r4]
                r8 = 2
                r3[r8] = r5
                int[] r8 = new int[r4]
                r9 = 3
                r3[r9] = r8
                int[] r8 = (int[]) r8
                r8[r7] = r1
                int[] r5 = (int[]) r5
                r5[r7] = r0
                r3[r4] = r6
                int r0 = android.support.v4.media.session.h.h()
                r4 = -215603362(0xfffffffff326275e, float:-1.3164059E31)
                r4 = r4 | r0
                int r4 = ~r4
                r5 = 202463361(0xc115881, float:1.1197027E-31)
                r4 = r4 | r5
                int r4 = r4 * -283
                r5 = -1479322256(0xffffffffa7d35570, float:-5.8656896E-15)
                int r4 = r4 + r5
                r5 = -13140001(0xffffffffff377fdf, float:-2.4391267E38)
                r0 = r0 | r5
                int r0 = ~r0
                int r0 = r0 * 283
                int r0 = r0 + r4
                r4 = r0 & 16
                r5 = 16
                r0 = r0 | r5
                int r4 = r4 + r0
                int r0 = r4 * 284
                int r5 = r2 * -282
                int r5 = r5 + r0
                int r0 = ~r4
                r6 = r0 ^ r2
                r0 = r0 & r2
                r0 = r0 | r6
                int r0 = ~r0
                int r6 = ~r4
                r7 = r6 ^ r1
                r8 = r6 & r1
                r7 = r7 | r8
                int r7 = ~r7
                r8 = r0 ^ r7
                r0 = r0 & r7
                r0 = r0 | r8
                int r0 = r0 * -283
                int r0 = r0 + r5
                int r2 = ~r2
                r4 = r4 | r2
                int r4 = ~r4
                int r4 = r4 * 283
                int r4 = -r4
                int r4 = -r4
                r5 = r0 | r4
                r7 = 1
                int r5 = r5 << r7
                r0 = r0 ^ r4
                int r5 = r5 - r0
                r0 = r6 ^ r2
                r2 = r2 & r6
                r0 = r0 | r2
                r2 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r2
                int r0 = ~r0
                int r0 = r0 * 283
                int r0 = ~r0
                int r5 = r5 - r0
                r1 = 1
                int r5 = r5 - r1
                int r0 = r5 << 13
                r1 = r5 & r0
                int r1 = ~r1
                r0 = r0 | r5
                r0 = r0 & r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 0
                r2 = r3[r1]
                int[] r2 = (int[]) r2
                r2[r1] = r0
                int r0 = f12648o
                int r0 = r0 + 115
                int r1 = r0 % 128
                f12647n = r1
                r1 = 2
                int r0 = r0 % r1
                if (r0 != 0) goto L_0x0c51
                r15 = 2
                goto L_0x0c53
            L_0x0c51:
                r15 = 41
            L_0x0c53:
                r0 = 41
                if (r15 != r0) goto L_0x0c58
                return r3
            L_0x0c58:
                r1 = 0
                throw r1
            L_0x0c5a:
                r3 = 4
                java.lang.Object[] r0 = new java.lang.Object[r3]
                r3 = 1
                int[] r5 = new int[r3]
                r6 = 0
                r0[r6] = r5
                int[] r5 = new int[r3]
                r7 = 2
                r0[r7] = r5
                int[] r7 = new int[r3]
                r8 = 3
                r0[r8] = r7
                int[] r7 = (int[]) r7
                r7[r6] = r1
                int[] r5 = (int[]) r5
                r5[r6] = r1
                r5 = 0
                r0[r3] = r5
                long r5 = android.os.SystemClock.uptimeMillis()
                int r3 = (int) r5
                r5 = 209864752(0xc824830, float:2.0073118E-31)
                r6 = r3 | r5
                int r6 = r6 * -859
                r7 = -1538565058(0xffffffffa44b5c3e, float:-4.409674E-17)
                int r6 = r6 + r7
                int r7 = ~r3
                r5 = r5 | r7
                int r5 = ~r5
                r8 = -67108897(0xfffffffffbffffdf, float:-2.6584508E36)
                r3 = r3 | r8
                int r3 = ~r3
                r3 = r3 | r5
                int r3 = r3 * 859
                int r3 = r3 + r6
                r5 = -1143223974(0xffffffffbbdbc95a, float:-0.0067073526)
                r5 = r5 | r7
                int r5 = ~r5
                r6 = 1076115077(0x40243685, float:2.5658276)
                r5 = r5 | r6
                int r5 = r5 * 859
                int r5 = r5 + r3
                int r3 = r5 * -215
                int r3 = -r3
                int r3 = -r3
                int r6 = r3 << 1
                int r6 = r6 - r3
                int r1 = ~r1
                int r1 = r1 * 216
                r3 = r6 & r1
                r1 = r1 | r6
                int r3 = r3 + r1
                int r1 = ~r5
                r6 = r1 ^ r4
                r1 = r1 & r4
                r1 = r1 | r6
                int r1 = r1 * -216
                r6 = r3 | r1
                r7 = 1
                int r6 = r6 << r7
                r1 = r1 ^ r3
                int r6 = r6 - r1
                int r1 = ~r4
                r1 = r1 | r5
                int r1 = r1 * 216
                r3 = r6 ^ r1
                r1 = r1 & r6
                int r1 = r1 << r7
                int r3 = r3 + r1
                int r1 = -r3
                int r1 = -r1
                r3 = r2 ^ r1
                r1 = r1 & r2
                int r1 = r1 << r7
                int r3 = r3 + r1
                int r1 = r3 << 13
                r2 = r3 & r1
                int r2 = ~r2
                r1 = r1 | r3
                r1 = r1 & r2
                int r2 = r1 >>> 17
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                int r2 = r1 << 5
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = 0
                r3 = r0[r2]
                int[] r3 = (int[]) r3
                r3[r2] = r1
                return r0
            L_0x0ce8:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x0cef
                throw r1
            L_0x0cef:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pz.c.e(int, int):java.lang.Object[]");
        }
    }

    public final ok a(oo ooVar) {
        pi piVar = this.f12639a;
        nz nzVar = piVar.f12485d;
        no noVar = piVar.f12483b;
        return new pl(ooVar.e(HttpHeaders.CONTENT_TYPE), pm.d(ooVar), rl.c((rq) new c(this.f12642f.f12705f)));
    }
}
