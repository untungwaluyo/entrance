package com.facetec.sdk;

import android.support.v4.media.session.h;
import android.text.TextUtils;
import android.util.TypedValue;
import com.facetec.sdk.pt;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;

public final class qa {

    /* renamed from: m  reason: collision with root package name */
    static final /* synthetic */ boolean f12699m = true;

    /* renamed from: a  reason: collision with root package name */
    long f12700a = 0;

    /* renamed from: b  reason: collision with root package name */
    final qc f12701b;

    /* renamed from: c  reason: collision with root package name */
    final int f12702c;

    /* renamed from: d  reason: collision with root package name */
    long f12703d;
    /* access modifiers changed from: package-private */

    /* renamed from: e  reason: collision with root package name */
    public final Deque<od> f12704e;

    /* renamed from: f  reason: collision with root package name */
    final c f12705f;

    /* renamed from: g  reason: collision with root package name */
    final a f12706g;

    /* renamed from: h  reason: collision with root package name */
    final b f12707h;

    /* renamed from: i  reason: collision with root package name */
    final b f12708i;
    boolean j;

    /* renamed from: n  reason: collision with root package name */
    pv f12709n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public pt.a f12710o;

    public class b extends qw {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: b  reason: collision with root package name */
        private static int f12716b = 11144152;

        /* renamed from: d  reason: collision with root package name */
        private static char[] f12717d = {2918, 2943, 2898, 2986, 2916, 2922, 2913, 2957, 2903, 2925, 2924, 2915, 2923, 2921, 2956, 2919};

        /* renamed from: g  reason: collision with root package name */
        private static boolean f12718g = true;

        /* renamed from: h  reason: collision with root package name */
        private static boolean f12719h = true;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$c(byte r6, int r7, short r8) {
            /*
                int r6 = r6 * 7
                int r6 = 73 - r6
                int r8 = r8 * 4
                int r0 = 1 - r8
                byte[] r1 = $$a
                int r7 = r7 * 4
                int r7 = r7 + 4
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L_0x001a
                r6 = r8
                r3 = r1
                r4 = 0
                r1 = r7
                goto L_0x002f
            L_0x001a:
                r3 = 0
            L_0x001b:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r8) goto L_0x0026
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L_0x0026:
                byte r4 = r1[r7]
                int r3 = r3 + 1
                r5 = r1
                r1 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L_0x002f:
                int r6 = r6 + r7
                int r7 = r1 + 1
                r1 = r3
                r3 = r4
                goto L_0x001b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qa.b.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
        }

        public b() {
        }

        public static void init$0() {
            $$a = new byte[]{28, 7, -17, -46};
            $$b = 81;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void k(java.lang.String r23, int[] r24, int r25, java.lang.String r26, java.lang.Object[] r27) {
            /*
                r0 = r24
                r1 = r26
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x000e
                java.lang.String r5 = "ISO-8859-1"
                byte[] r1 = r1.getBytes(r5)
            L_0x000e:
                byte[] r1 = (byte[]) r1
                if (r23 == 0) goto L_0x0017
                char[] r5 = r23.toCharArray()
                goto L_0x0019
            L_0x0017:
                r5 = r23
            L_0x0019:
                char[] r5 = (char[]) r5
                com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
                r6.<init>()
                char[] r7 = f12717d
                r8 = 0
                r9 = 0
                if (r7 == 0) goto L_0x0092
                int r12 = r7.length
                char[] r13 = new char[r12]
                r14 = 0
            L_0x002b:
                if (r14 >= r12) goto L_0x0091
                char r15 = r7[r14]
                java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x007a }
                java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x007a }
                r2[r3] = r15     // Catch:{ all -> 0x007a }
                r15 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
                java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x007a }
                if (r15 != 0) goto L_0x007d
                int r15 = android.widget.ExpandableListView.getPackedPositionType(r9)     // Catch:{ all -> 0x007a }
                int r16 = 23 - r15
                float r15 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x007a }
                int r15 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
                int r15 = r15 + 7054
                char r15 = (char) r15     // Catch:{ all -> 0x007a }
                int r17 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x007a }
                int r9 = r17 >> 16
                int r9 = 1710 - r9
                int r10 = $$b     // Catch:{ all -> 0x007a }
                r10 = r10 & 7
                byte r10 = (byte) r10     // Catch:{ all -> 0x007a }
                int r8 = r10 + -1
                byte r8 = (byte) r8     // Catch:{ all -> 0x007a }
                byte r11 = (byte) r8     // Catch:{ all -> 0x007a }
                java.lang.String r21 = $$c(r10, r8, r11)     // Catch:{ all -> 0x007a }
                java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch:{ all -> 0x007a }
                java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007a }
                r8[r3] = r10     // Catch:{ all -> 0x007a }
                r19 = 327672258(0x1387e1c2, float:3.4301405E-27)
                r20 = 0
                r17 = r15
                r18 = r9
                r22 = r8
                java.lang.Object r15 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x007a }
                goto L_0x007d
            L_0x007a:
                r0 = move-exception
                goto L_0x01df
            L_0x007d:
                java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x007a }
                r8 = 0
                java.lang.Object r2 = r15.invoke(r8, r2)     // Catch:{ all -> 0x007a }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x007a }
                char r2 = r2.charValue()     // Catch:{ all -> 0x007a }
                r13[r14] = r2
                int r14 = r14 + r4
                r8 = 0
                r9 = 0
                goto L_0x002b
            L_0x0091:
                r7 = r13
            L_0x0092:
                int r2 = f12716b
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x007a }
                java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x007a }
                r8[r3] = r2     // Catch:{ all -> 0x007a }
                r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x007a }
                java.lang.String r9 = ""
                if (r2 != 0) goto L_0x00d8
                float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x007a }
                r10 = 0
                int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                int r16 = 25 - r2
                long r10 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x007a }
                r12 = 0
                int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                int r2 = 10666 - r2
                char r2 = (char) r2     // Catch:{ all -> 0x007a }
                int r10 = android.os.Process.getGidForName(r9)     // Catch:{ all -> 0x007a }
                int r10 = r10 + 238
                java.lang.String r21 = "D"
                java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x007a }
                java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007a }
                r11[r3] = r12     // Catch:{ all -> 0x007a }
                r19 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
                r20 = 0
                r17 = r2
                r18 = r10
                r22 = r11
                java.lang.Object r2 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x007a }
            L_0x00d8:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x007a }
                r10 = 0
                java.lang.Object r2 = r2.invoke(r10, r8)     // Catch:{ all -> 0x007a }
                java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x007a }
                int r2 = r2.intValue()     // Catch:{ all -> 0x007a }
                boolean r8 = f12719h
                r10 = 2077780618(0x7bd86a8a, float:2.247394E36)
                java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
                if (r8 == 0) goto L_0x0151
                int r0 = r1.length
                r6.f11812c = r0
                char[] r0 = new char[r0]
                r6.f11811a = r3
            L_0x00f5:
                int r5 = r6.f11811a
                int r8 = r6.f11812c
                if (r5 >= r8) goto L_0x0149
                int r8 = r8 - r4
                int r8 = r8 - r5
                byte r8 = r1[r8]
                int r8 = r8 + r25
                char r8 = r7[r8]
                int r8 = r8 - r2
                char r8 = (char) r8
                r0[r5] = r8
                r5 = 2
                java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x007a }
                r8[r4] = r6     // Catch:{ all -> 0x007a }
                r8[r3] = r6     // Catch:{ all -> 0x007a }
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x007a }
                if (r5 != 0) goto L_0x0142
                int r5 = android.view.KeyEvent.keyCodeFromString(r9)     // Catch:{ all -> 0x007a }
                int r16 = 24 - r5
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x007a }
                char r5 = (char) r5     // Catch:{ all -> 0x007a }
                int r12 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x007a }
                int r12 = r12 + 1489
                byte r13 = (byte) r3     // Catch:{ all -> 0x007a }
                byte r14 = (byte) r13     // Catch:{ all -> 0x007a }
                byte r15 = (byte) r14     // Catch:{ all -> 0x007a }
                java.lang.String r21 = $$c(r13, r14, r15)     // Catch:{ all -> 0x007a }
                r13 = 2
                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x007a }
                r14[r3] = r11     // Catch:{ all -> 0x007a }
                r14[r4] = r11     // Catch:{ all -> 0x007a }
                r19 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r20 = 0
                r17 = r5
                r18 = r12
                r22 = r14
                java.lang.Object r5 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x007a }
            L_0x0142:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x007a }
                r12 = 0
                r5.invoke(r12, r8)     // Catch:{ all -> 0x007a }
                goto L_0x00f5
            L_0x0149:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                r27[r3] = r1
                return
            L_0x0151:
                boolean r1 = f12718g
                if (r1 == 0) goto L_0x01ba
                int r0 = r5.length
                r6.f11812c = r0
                char[] r0 = new char[r0]
                r6.f11811a = r3
            L_0x015c:
                int r1 = r6.f11811a
                int r8 = r6.f11812c
                if (r1 >= r8) goto L_0x01b2
                int r8 = r8 - r4
                int r8 = r8 - r1
                char r8 = r5[r8]
                int r8 = r8 - r25
                char r8 = r7[r8]
                int r8 = r8 - r2
                char r8 = (char) r8
                r0[r1] = r8
                r1 = 2
                java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x007a }
                r8[r4] = r6     // Catch:{ all -> 0x007a }
                r8[r3] = r6     // Catch:{ all -> 0x007a }
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x007a }
                if (r1 != 0) goto L_0x01aa
                int r1 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x007a }
                int r16 = 24 - r1
                int r1 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x007a }
                char r1 = (char) r1     // Catch:{ all -> 0x007a }
                int r12 = android.text.TextUtils.getOffsetAfter(r9, r3)     // Catch:{ all -> 0x007a }
                int r12 = 1489 - r12
                byte r13 = (byte) r3     // Catch:{ all -> 0x007a }
                byte r14 = (byte) r13     // Catch:{ all -> 0x007a }
                byte r15 = (byte) r14     // Catch:{ all -> 0x007a }
                java.lang.String r21 = $$c(r13, r14, r15)     // Catch:{ all -> 0x007a }
                r13 = 2
                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x007a }
                r14[r3] = r11     // Catch:{ all -> 0x007a }
                r14[r4] = r11     // Catch:{ all -> 0x007a }
                r19 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r20 = 0
                r17 = r1
                r18 = r12
                r22 = r14
                java.lang.Object r1 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x007a }
                goto L_0x01ab
            L_0x01aa:
                r13 = 2
            L_0x01ab:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x007a }
                r12 = 0
                r1.invoke(r12, r8)     // Catch:{ all -> 0x007a }
                goto L_0x015c
            L_0x01b2:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                r27[r3] = r1
                return
            L_0x01ba:
                int r1 = r0.length
                r6.f11812c = r1
                char[] r1 = new char[r1]
                r6.f11811a = r3
            L_0x01c1:
                int r5 = r6.f11811a
                int r8 = r6.f11812c
                if (r5 >= r8) goto L_0x01d7
                int r8 = r8 - r4
                int r8 = r8 - r5
                r8 = r0[r8]
                int r8 = r8 - r25
                char r8 = r7[r8]
                int r8 = r8 - r2
                char r8 = (char) r8
                r1[r5] = r8
                int r5 = r5 + r4
                r6.f11811a = r5
                goto L_0x01c1
            L_0x01d7:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r27[r3] = r0
                return
            L_0x01df:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x01e6
                throw r1
            L_0x01e6:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qa.b.k(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
        }

        public final IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public final void d() {
            qa.this.c(pv.CANCEL);
            qc qcVar = qa.this.f12701b;
            synchronized (qcVar) {
                try {
                    long j = qcVar.f12752i;
                    long j5 = qcVar.f12750g;
                    if (j >= j5) {
                        qcVar.f12750g = j5 + 1;
                        Object[] objArr = new Object[1];
                        k((String) null, (int[]) null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "", objArr);
                        Class<?> cls = Class.forName((String) objArr[0]);
                        Object[] objArr2 = new Object[1];
                        k((String) null, (int[]) null, 126 - TextUtils.indexOf("", '0'), "", objArr2);
                        qcVar.f12753k = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() + 1000000000;
                        try {
                            qcVar.f12749f.execute(new oq("OkHttp %s ping", qcVar.f12746c) {

                                /* renamed from: b  reason: collision with root package name */
                                public static int f12770b;

                                /* renamed from: c  reason: collision with root package name */
                                public static int f12771c;

                                public static int c() {
                                    int i6 = f12770b;
                                    int i9 = i6 % 9318290;
                                    f12770b = i6 + 1;
                                    if (i9 != 0) {
                                        return f12771c;
                                    }
                                    int h5 = h.h();
                                    f12771c = h5;
                                    return h5;
                                }

                                public final void b() {
                                    qc.this.a(false, 2, 0);
                                }
                            });
                        } catch (RejectedExecutionException unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void e() {
            if (a()) {
                throw b((IOException) null);
            }
        }
    }

    public final class c implements rq {

        /* renamed from: g  reason: collision with root package name */
        static /* synthetic */ boolean f12721g = true;

        /* renamed from: a  reason: collision with root package name */
        final long f12722a;

        /* renamed from: b  reason: collision with root package name */
        final qx f12723b = new qx();

        /* renamed from: c  reason: collision with root package name */
        final qx f12724c = new qx();

        /* renamed from: d  reason: collision with root package name */
        boolean f12725d;

        /* renamed from: e  reason: collision with root package name */
        boolean f12726e;

        public c(long j) {
            this.f12722a = j;
        }

        /* JADX INFO: finally extract failed */
        public final long a(qx qxVar, long j) {
            pv pvVar;
            long j5;
            pt.a aVar;
            Object obj;
            long j9 = j;
            if (j9 >= 0) {
                while (true) {
                    synchronized (qa.this) {
                        try {
                            qa.this.f12708i.b();
                            qa qaVar = qa.this;
                            pvVar = qaVar.f12709n;
                            if (pvVar == null) {
                                pvVar = null;
                            }
                            if (!this.f12726e) {
                                if (!qaVar.f12704e.isEmpty() && qa.this.f12710o != null) {
                                    obj = qa.this.f12704e.removeFirst();
                                    qx qxVar2 = qxVar;
                                    aVar = qa.this.f12710o;
                                } else if (this.f12723b.e() > 0) {
                                    qx qxVar3 = this.f12723b;
                                    j5 = qxVar3.a(qxVar, Math.min(j9, qxVar3.e()));
                                    qa qaVar2 = qa.this;
                                    long j10 = qaVar2.f12700a + j5;
                                    qaVar2.f12700a = j10;
                                    if (pvVar == null && j10 >= ((long) (qaVar2.f12701b.f12756n.e() / 2))) {
                                        qa qaVar3 = qa.this;
                                        qaVar3.f12701b.c(qaVar3.f12702c, qaVar3.f12700a);
                                        qa.this.f12700a = 0;
                                    }
                                    obj = null;
                                    aVar = null;
                                    qa.this.f12708i.e();
                                    if (obj == null || aVar == null) {
                                    }
                                } else {
                                    qx qxVar4 = qxVar;
                                    if (this.f12725d || pvVar != null) {
                                        obj = null;
                                        aVar = null;
                                    } else {
                                        qa.this.f();
                                        qa.this.f12708i.e();
                                    }
                                }
                                j5 = -1;
                                qa.this.f12708i.e();
                                if (obj == null) {
                                    break;
                                }
                                break;
                            }
                            throw new IOException("stream closed");
                        } catch (Throwable th) {
                            qa.this.f12708i.e();
                            throw th;
                        } finally {
                        }
                    }
                }
                if (j5 != -1) {
                    b(j5);
                    return j5;
                } else if (pvVar == null) {
                    return -1;
                } else {
                    throw new qg(pvVar);
                }
            } else {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
        }

        public final void b(long j) {
            if (f12721g || !Thread.holdsLock(qa.this)) {
                qa.this.f12701b.e(j);
                return;
            }
            throw new AssertionError();
        }

        public final void close() {
            long e9;
            pt.a aVar;
            ArrayList arrayList;
            synchronized (qa.this) {
                try {
                    this.f12726e = true;
                    e9 = this.f12723b.e();
                    this.f12723b.p();
                    if (qa.this.f12704e.isEmpty() || qa.this.f12710o == null) {
                        arrayList = null;
                        aVar = null;
                    } else {
                        arrayList = new ArrayList(qa.this.f12704e);
                        qa.this.f12704e.clear();
                        aVar = qa.this.f12710o;
                    }
                    qa.this.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (e9 > 0) {
                b(e9);
            }
            qa.this.i();
            if (aVar != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }

        public final rn d() {
            return qa.this.f12708i;
        }
    }

    public qa(int i6, qc qcVar, boolean z9, boolean z10, od odVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f12704e = arrayDeque;
        this.f12708i = new b();
        this.f12707h = new b();
        this.f12709n = null;
        if (qcVar != null) {
            this.f12702c = i6;
            this.f12701b = qcVar;
            this.f12703d = (long) qcVar.f12755m.e();
            c cVar = new c((long) qcVar.f12756n.e());
            this.f12705f = cVar;
            a aVar = new a();
            this.f12706g = aVar;
            cVar.f12725d = z10;
            aVar.f12713b = z9;
            if (odVar != null) {
                arrayDeque.add(odVar);
            }
            if (a() && odVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!a() && odVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    public final boolean a() {
        boolean z9;
        if ((this.f12702c & 1) == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (this.f12701b.f12745b == z9) {
            return true;
        }
        return false;
    }

    public final int b() {
        return this.f12702c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0026, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean e() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.facetec.sdk.pv r0 = r3.f12709n     // Catch:{ all -> 0x0013 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r3)
            return r1
        L_0x0008:
            com.facetec.sdk.qa$c r0 = r3.f12705f     // Catch:{ all -> 0x0013 }
            boolean r2 = r0.f12725d     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            boolean r0 = r0.f12726e     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0025
            goto L_0x0015
        L_0x0013:
            r0 = move-exception
            goto L_0x0028
        L_0x0015:
            com.facetec.sdk.qa$a r0 = r3.f12706g     // Catch:{ all -> 0x0013 }
            boolean r2 = r0.f12713b     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x001f
            boolean r0 = r0.f12712a     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0025
        L_0x001f:
            boolean r0 = r3.j     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0025
            monitor-exit(r3)
            return r1
        L_0x0025:
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x0028:
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qa.e():boolean");
    }

    public final void f() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final void h() {
        a aVar = this.f12706g;
        if (aVar.f12712a) {
            throw new IOException("stream closed");
        } else if (aVar.f12713b) {
            throw new IOException("stream finished");
        } else if (this.f12709n != null) {
            throw new qg(this.f12709n);
        }
    }

    public final void i() {
        boolean z9;
        boolean e9;
        if (f12699m || !Thread.holdsLock(this)) {
            synchronized (this) {
                try {
                    c cVar = this.f12705f;
                    if (!cVar.f12725d && cVar.f12726e) {
                        a aVar = this.f12706g;
                        if (!aVar.f12713b) {
                            if (aVar.f12712a) {
                            }
                        }
                        z9 = true;
                        e9 = e();
                    }
                    z9 = false;
                    e9 = e();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z9) {
                e(pv.CANCEL);
            } else if (!e9) {
                this.f12701b.b(this.f12702c);
            }
        } else {
            throw new AssertionError();
        }
    }

    public final void j() {
        boolean e9;
        if (f12699m || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f12705f.f12725d = true;
                e9 = e();
                notifyAll();
            }
            if (!e9) {
                this.f12701b.b(this.f12702c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    public final synchronized void b(pv pvVar) {
        if (this.f12709n == null) {
            this.f12709n = pvVar;
            notifyAll();
        }
    }

    public final ro c() {
        synchronized (this) {
            try {
                if (!this.j) {
                    if (!a()) {
                        throw new IllegalStateException("reply before requesting the sink");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f12706g;
    }

    /* JADX INFO: finally extract failed */
    public final synchronized od d() {
        this.f12708i.b();
        while (this.f12704e.isEmpty() && this.f12709n == null) {
            try {
                f();
            } catch (Throwable th) {
                this.f12708i.e();
                throw th;
            }
        }
        this.f12708i.e();
        if (!this.f12704e.isEmpty()) {
        } else {
            throw new qg(this.f12709n);
        }
        return this.f12704e.removeFirst();
    }

    public final class a implements ro {

        /* renamed from: d  reason: collision with root package name */
        private static /* synthetic */ boolean f12711d = true;

        /* renamed from: a  reason: collision with root package name */
        boolean f12712a;

        /* renamed from: b  reason: collision with root package name */
        boolean f12713b;

        /* renamed from: c  reason: collision with root package name */
        private final qx f12714c = new qx();

        public a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r1.f12707h.e();
            r11.f12715e.h();
            r9 = java.lang.Math.min(r11.f12715e.f12703d, r11.f12714c.e());
            r1 = r11.f12715e;
            r1.f12703d -= r9;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void c(boolean r12) {
            /*
                r11 = this;
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                monitor-enter(r0)
                com.facetec.sdk.qa r1 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qa$b r1 = r1.f12707h     // Catch:{ all -> 0x0079 }
                r1.b()     // Catch:{ all -> 0x0079 }
            L_0x000a:
                com.facetec.sdk.qa r1 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0024 }
                long r2 = r1.f12703d     // Catch:{ all -> 0x0024 }
                r4 = 0
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 > 0) goto L_0x0026
                boolean r2 = r11.f12713b     // Catch:{ all -> 0x0024 }
                if (r2 != 0) goto L_0x0026
                boolean r2 = r11.f12712a     // Catch:{ all -> 0x0024 }
                if (r2 != 0) goto L_0x0026
                com.facetec.sdk.pv r2 = r1.f12709n     // Catch:{ all -> 0x0024 }
                if (r2 != 0) goto L_0x0026
                r1.f()     // Catch:{ all -> 0x0024 }
                goto L_0x000a
            L_0x0024:
                r12 = move-exception
                goto L_0x007b
            L_0x0026:
                com.facetec.sdk.qa$b r1 = r1.f12707h     // Catch:{ all -> 0x0079 }
                r1.e()     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qa r1 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0079 }
                r1.h()     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qa r1 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0079 }
                long r1 = r1.f12703d     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qx r3 = r11.f12714c     // Catch:{ all -> 0x0079 }
                long r3 = r3.e()     // Catch:{ all -> 0x0079 }
                long r9 = java.lang.Math.min(r1, r3)     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qa r1 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0079 }
                long r2 = r1.f12703d     // Catch:{ all -> 0x0079 }
                long r2 = r2 - r9
                r1.f12703d = r2     // Catch:{ all -> 0x0079 }
                monitor-exit(r0)     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qa$b r0 = r1.f12707h
                r0.b()
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0060 }
                com.facetec.sdk.qc r5 = r0.f12701b     // Catch:{ all -> 0x0060 }
                int r6 = r0.f12702c     // Catch:{ all -> 0x0060 }
                if (r12 == 0) goto L_0x0062
                com.facetec.sdk.qx r12 = r11.f12714c     // Catch:{ all -> 0x0060 }
                long r0 = r12.e()     // Catch:{ all -> 0x0060 }
                int r12 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r12 != 0) goto L_0x0062
                r12 = 1
                r7 = 1
                goto L_0x0064
            L_0x0060:
                r12 = move-exception
                goto L_0x0071
            L_0x0062:
                r12 = 0
                r7 = 0
            L_0x0064:
                com.facetec.sdk.qx r8 = r11.f12714c     // Catch:{ all -> 0x0060 }
                r5.e(r6, r7, r8, r9)     // Catch:{ all -> 0x0060 }
                com.facetec.sdk.qa r12 = com.facetec.sdk.qa.this
                com.facetec.sdk.qa$b r12 = r12.f12707h
                r12.e()
                return
            L_0x0071:
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                com.facetec.sdk.qa$b r0 = r0.f12707h
                r0.e()
                throw r12
            L_0x0079:
                r12 = move-exception
                goto L_0x0083
            L_0x007b:
                com.facetec.sdk.qa r1 = com.facetec.sdk.qa.this     // Catch:{ all -> 0x0079 }
                com.facetec.sdk.qa$b r1 = r1.f12707h     // Catch:{ all -> 0x0079 }
                r1.e()     // Catch:{ all -> 0x0079 }
                throw r12     // Catch:{ all -> 0x0079 }
            L_0x0083:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qa.a.c(boolean):void");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
            if (r8.f12715e.f12706g.f12713b != false) goto L_0x004f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0032, code lost:
            if (r8.f12714c.e() <= 0) goto L_0x0042;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x003c, code lost:
            if (r8.f12714c.e() <= 0) goto L_0x004f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x003e, code lost:
            c(true);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0042, code lost:
            r0 = r8.f12715e;
            r0.f12701b.e(r0.f12702c, true, (com.facetec.sdk.qx) null, 0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004f, code lost:
            r0 = r8.f12715e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0051, code lost:
            monitor-enter(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
            r8.f12712a = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0054, code lost:
            monitor-exit(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0055, code lost:
            r8.f12715e.f12701b.b();
            r8.f12715e.i();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0061, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void close() {
            /*
                r8 = this;
                boolean r0 = f12711d
                if (r0 != 0) goto L_0x0013
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                boolean r0 = java.lang.Thread.holdsLock(r0)
                if (r0 != 0) goto L_0x000d
                goto L_0x0013
            L_0x000d:
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>()
                throw r0
            L_0x0013:
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                monitor-enter(r0)
                boolean r1 = r8.f12712a     // Catch:{ all -> 0x001c }
                if (r1 == 0) goto L_0x001e
                monitor-exit(r0)     // Catch:{ all -> 0x001c }
                return
            L_0x001c:
                r1 = move-exception
                goto L_0x0065
            L_0x001e:
                monitor-exit(r0)
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                com.facetec.sdk.qa$a r0 = r0.f12706g
                boolean r0 = r0.f12713b
                r1 = 1
                if (r0 != 0) goto L_0x004f
                com.facetec.sdk.qx r0 = r8.f12714c
                long r2 = r0.e()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x0042
            L_0x0034:
                com.facetec.sdk.qx r0 = r8.f12714c
                long r2 = r0.e()
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x004f
                r8.c(r1)
                goto L_0x0034
            L_0x0042:
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                com.facetec.sdk.qc r2 = r0.f12701b
                int r3 = r0.f12702c
                r5 = 0
                r6 = 0
                r4 = 1
                r2.e(r3, r4, r5, r6)
            L_0x004f:
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                monitor-enter(r0)
                r8.f12712a = r1     // Catch:{ all -> 0x0062 }
                monitor-exit(r0)     // Catch:{ all -> 0x0062 }
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                com.facetec.sdk.qc r0 = r0.f12701b
                r0.b()
                com.facetec.sdk.qa r0 = com.facetec.sdk.qa.this
                r0.i()
                return
            L_0x0062:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            L_0x0065:
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qa.a.close():void");
        }

        public final void d(qx qxVar, long j) {
            if (f12711d || !Thread.holdsLock(qa.this)) {
                this.f12714c.d(qxVar, j);
                while (this.f12714c.e() >= 16384) {
                    c(false);
                }
                return;
            }
            throw new AssertionError();
        }

        public final void flush() {
            if (f12711d || !Thread.holdsLock(qa.this)) {
                synchronized (qa.this) {
                    qa.this.h();
                }
                while (this.f12714c.e() > 0) {
                    c(false);
                    qa.this.f12701b.b();
                }
                return;
            }
            throw new AssertionError();
        }

        public final rn d() {
            return qa.this.f12707h;
        }
    }

    public final void e(pv pvVar) {
        if (d(pvVar)) {
            this.f12701b.b(this.f12702c, pvVar);
        }
    }

    public final void c(pv pvVar) {
        if (d(pvVar)) {
            this.f12701b.d(this.f12702c, pvVar);
        }
    }

    public final void e(long j5) {
        this.f12703d += j5;
        if (j5 > 0) {
            notifyAll();
        }
    }

    private boolean d(pv pvVar) {
        if (f12699m || !Thread.holdsLock(this)) {
            synchronized (this) {
                try {
                    if (this.f12709n != null) {
                        return false;
                    }
                    if (this.f12705f.f12725d && this.f12706g.f12713b) {
                        return false;
                    }
                    this.f12709n = pvVar;
                    notifyAll();
                    this.f12701b.b(this.f12702c);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            throw new AssertionError();
        }
    }
}
