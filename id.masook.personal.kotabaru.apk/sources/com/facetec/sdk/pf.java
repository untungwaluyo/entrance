package com.facetec.sdk;

import android.support.v4.media.session.h;
import com.facetec.sdk.ob;
import com.facetec.sdk.oo;
import java.net.ProtocolException;

public final class pf implements ob {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: b  reason: collision with root package name */
    private static char[] f12469b = {25479, 25383, 25385, 25385, 25413, 25423, 25380, 25381, 25384, 25416, 25410, 25380, 25396, 25393, 25390, 25387, 25555, 25486, 25489, 25488, 25481, 25483, 25491, 25478, 25532, 25481, 25483, 25531, 25529, 25480, 25486, 25480, 25484};

    /* renamed from: c  reason: collision with root package name */
    private final boolean f12470c;

    public static final class a extends re {

        /* renamed from: a  reason: collision with root package name */
        public static int f12471a;

        /* renamed from: d  reason: collision with root package name */
        public static int f12472d;

        /* renamed from: c  reason: collision with root package name */
        long f12473c;

        public a(ro roVar) {
            super(roVar);
        }

        public static int c() {
            int i6 = f12472d;
            int i9 = i6 % 9254849;
            f12472d = i6 + 1;
            if (i9 != 0) {
                return f12471a;
            }
            int priority = Thread.currentThread().getPriority();
            f12471a = priority;
            return priority;
        }

        public final void d(qx qxVar, long j) {
            super.d(qxVar, j);
            this.f12473c += j;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r7, byte r8, int r9) {
        /*
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r9 = r9 * 5
            int r9 = r9 + 114
            byte[] r0 = $$a
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r3 = r9
            r5 = 0
            r9 = r8
            goto L_0x002a
        L_0x0015:
            r3 = 0
        L_0x0016:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            int r8 = r8 + 1
            if (r5 != r7) goto L_0x0025
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L_0x0025:
            byte r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x002a:
            int r8 = r8 + r3
            r3 = r5
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pf.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
    }

    public pf(boolean z9) {
        this.f12470c = z9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(boolean r26, java.lang.String r27, int[] r28, java.lang.Object[] r29) {
        /*
            r0 = r27
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x000d
            java.lang.String r4 = "ISO-8859-1"
            byte[] r0 = r0.getBytes(r4)
        L_0x000d:
            byte[] r0 = (byte[]) r0
            com.facetec.sdk.hd r4 = new com.facetec.sdk.hd
            r4.<init>()
            r5 = r28[r2]
            r6 = r28[r3]
            r7 = r28[r1]
            r8 = 3
            r8 = r28[r8]
            char[] r9 = f12469b
            java.lang.String r10 = ""
            r11 = 48
            if (r9 == 0) goto L_0x009d
            int r13 = r9.length
            char[] r14 = new char[r13]
            r15 = 0
        L_0x0029:
            if (r15 >= r13) goto L_0x009b
            char r16 = r9[r15]
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0079 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0079 }
            r1[r2] = r16     // Catch:{ all -> 0x0079 }
            r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0079 }
            if (r16 != 0) goto L_0x007c
            int r16 = android.text.TextUtils.indexOf(r10, r11)     // Catch:{ all -> 0x0079 }
            int r17 = 30 - r16
            int r11 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0079 }
            int r11 = r11 + 16304
            char r11 = (char) r11     // Catch:{ all -> 0x0079 }
            r18 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x0079 }
            int r12 = 1100 - r12
            r24 = r9
            byte r9 = (byte) r2     // Catch:{ all -> 0x0079 }
            int r2 = r9 + -1
            byte r2 = (byte) r2     // Catch:{ all -> 0x0079 }
            r25 = r13
            int r13 = r2 + 1
            byte r13 = (byte) r13     // Catch:{ all -> 0x0079 }
            java.lang.String r22 = $$c(r9, r2, r13)     // Catch:{ all -> 0x0079 }
            java.lang.Class[] r2 = new java.lang.Class[r3]     // Catch:{ all -> 0x0079 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0079 }
            r13 = 0
            r2[r13] = r9     // Catch:{ all -> 0x0079 }
            r20 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r21 = 0
            r18 = r11
            r19 = r12
            r23 = r2
            java.lang.Object r16 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
            goto L_0x0080
        L_0x0079:
            r0 = move-exception
            goto L_0x01c4
        L_0x007c:
            r24 = r9
            r25 = r13
        L_0x0080:
            r2 = r16
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0079 }
            r9 = 0
            java.lang.Object r1 = r2.invoke(r9, r1)     // Catch:{ all -> 0x0079 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0079 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0079 }
            r14[r15] = r1
            int r15 = r15 + r3
            r9 = r24
            r13 = r25
            r1 = 2
            r2 = 0
            r11 = 48
            goto L_0x0029
        L_0x009b:
            r9 = r14
            goto L_0x009f
        L_0x009d:
            r24 = r9
        L_0x009f:
            char[] r1 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r9, r5, r1, r2, r6)
            if (r0 == 0) goto L_0x01cd
            char[] r5 = new char[r6]
            r4.f11799a = r2
            r2 = 0
        L_0x00ac:
            int r9 = r4.f11799a
            if (r9 >= r6) goto L_0x01cc
            byte r11 = r0[r9]
            r12 = 0
            if (r11 != r3) goto L_0x0110
            char r11 = r1[r9]
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0079 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0079 }
            r14[r3] = r2     // Catch:{ all -> 0x0079 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0079 }
            r11 = 0
            r14[r11] = r2     // Catch:{ all -> 0x0079 }
            r2 = 1156791717(0x44f33da5, float:1945.9264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0079 }
            if (r2 != 0) goto L_0x0100
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0079 }
            int r2 = r2 >> 16
            int r17 = r2 + 24
            float r2 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0079 }
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            int r2 = r2 + -1
            char r2 = (char) r2     // Catch:{ all -> 0x0079 }
            int r11 = android.os.Process.getGidForName(r10)     // Catch:{ all -> 0x0079 }
            int r19 = r11 + 49
            java.lang.String r22 = "s"
            r11 = 2
            java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x0079 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0079 }
            r13 = 0
            r12[r13] = r11     // Catch:{ all -> 0x0079 }
            r12[r3] = r11     // Catch:{ all -> 0x0079 }
            r20 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r21 = 0
            r18 = r2
            r23 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
        L_0x0100:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0079 }
            r11 = 0
            java.lang.Object r2 = r2.invoke(r11, r14)     // Catch:{ all -> 0x0079 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0079 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0079 }
            r5[r9] = r2
            goto L_0x016a
        L_0x0110:
            char r11 = r1[r9]
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0079 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0079 }
            r14[r3] = r2     // Catch:{ all -> 0x0079 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0079 }
            r11 = 0
            r14[r11] = r2     // Catch:{ all -> 0x0079 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0079 }
            if (r2 != 0) goto L_0x015b
            float r2 = android.graphics.PointF.length(r12, r12)     // Catch:{ all -> 0x0079 }
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            int r17 = r2 + 24
            int r2 = android.graphics.Color.alpha(r11)     // Catch:{ all -> 0x0079 }
            char r2 = (char) r2     // Catch:{ all -> 0x0079 }
            float r11 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0079 }
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            r12 = 48
            int r19 = r11 + 48
            java.lang.String r22 = "q"
            r11 = 2
            java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x0079 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0079 }
            r13 = 0
            r12[r13] = r11     // Catch:{ all -> 0x0079 }
            r12[r3] = r11     // Catch:{ all -> 0x0079 }
            r20 = 196969229(0xbbd830d, float:7.2997335E-32)
            r21 = 0
            r18 = r2
            r23 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
        L_0x015b:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0079 }
            r11 = 0
            java.lang.Object r2 = r2.invoke(r11, r14)     // Catch:{ all -> 0x0079 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0079 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0079 }
            r5[r9] = r2
        L_0x016a:
            int r2 = r4.f11799a
            char r2 = r5[r2]
            r9 = 2
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0079 }
            r11[r3] = r4     // Catch:{ all -> 0x0079 }
            r9 = 0
            r11[r9] = r4     // Catch:{ all -> 0x0079 }
            r12 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0079 }
            if (r12 != 0) goto L_0x01bb
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0079 }
            int r12 = r12 >> 16
            int r17 = r12 + 24
            int r12 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0079 }
            int r12 = r12 + 20
            int r12 = r12 >> 6
            char r12 = (char) r12     // Catch:{ all -> 0x0079 }
            r13 = 48
            char r14 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x0079 }
            int r14 = 665 - r14
            byte r15 = (byte) r9     // Catch:{ all -> 0x0079 }
            int r13 = r15 + -1
            byte r13 = (byte) r13     // Catch:{ all -> 0x0079 }
            int r3 = -r13
            byte r3 = (byte) r3     // Catch:{ all -> 0x0079 }
            java.lang.String r22 = $$c(r15, r13, r3)     // Catch:{ all -> 0x0079 }
            r3 = 2
            java.lang.Class[] r13 = new java.lang.Class[r3]     // Catch:{ all -> 0x0079 }
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            r13[r9] = r3     // Catch:{ all -> 0x0079 }
            r9 = 1
            r13[r9] = r3     // Catch:{ all -> 0x0079 }
            r20 = 1187926963(0x46ce53b3, float:26409.85)
            r21 = 0
            r18 = r12
            r19 = r14
            r23 = r13
            java.lang.Object r12 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
        L_0x01bb:
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0079 }
            r3 = 0
            r12.invoke(r3, r11)     // Catch:{ all -> 0x0079 }
            r3 = 1
            goto L_0x00ac
        L_0x01c4:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01cb
            throw r1
        L_0x01cb:
            throw r0
        L_0x01cc:
            r1 = r5
        L_0x01cd:
            if (r8 <= 0) goto L_0x01de
            char[] r0 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            int r3 = r6 - r8
            java.lang.System.arraycopy(r0, r2, r1, r3, r8)
            java.lang.System.arraycopy(r0, r8, r1, r2, r3)
            goto L_0x01df
        L_0x01de:
            r2 = 0
        L_0x01df:
            if (r26 == 0) goto L_0x01f4
            char[] r0 = new char[r6]
        L_0x01e3:
            r4.f11799a = r2
            int r2 = r4.f11799a
            if (r2 >= r6) goto L_0x01f3
            int r3 = r6 - r2
            r5 = 1
            int r3 = r3 - r5
            char r3 = r1[r3]
            r0[r2] = r3
            int r2 = r2 + r5
            goto L_0x01e3
        L_0x01f3:
            r1 = r0
        L_0x01f4:
            if (r7 <= 0) goto L_0x0209
            r0 = 0
        L_0x01f7:
            r4.f11799a = r0
            int r0 = r4.f11799a
            if (r0 >= r6) goto L_0x0209
            char r2 = r1[r0]
            r3 = 2
            r5 = r28[r3]
            int r2 = r2 - r5
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x01f7
        L_0x0209:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r29[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pf.a(boolean, java.lang.String, int[], java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{122, -87, -41, -31};
        $$b = 122;
    }

    /* JADX INFO: finally extract failed */
    public final oo b(ob.b bVar) {
        oo.e eVar;
        oo ooVar;
        pj pjVar = (pj) bVar;
        pg pgVar = pjVar.f12502d;
        pi b9 = pjVar.b();
        pc pcVar = pjVar.f12500a;
        on c9 = pjVar.c();
        try {
            Object[] objArr = new Object[1];
            a(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 96, 0}, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            a(false, "\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{16, 17, 0, 0}, objArr2);
            long longValue = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
            pjVar.g();
            pjVar.i();
            pgVar.e(c9);
            pjVar.g();
            pjVar.i();
            if (!pn.e(c9.d()) || c9.b() == null) {
                eVar = null;
            } else {
                if ("100-continue".equalsIgnoreCase(c9.e("Expect"))) {
                    pgVar.a();
                    pjVar.g();
                    pjVar.i();
                    eVar = pgVar.a(true);
                } else {
                    eVar = null;
                }
                if (eVar == null) {
                    pjVar.g();
                    pjVar.i();
                    ra a3 = rl.a((ro) new a(pgVar.c(c9, c9.b().b())));
                    c9.b().d(a3);
                    a3.close();
                    pjVar.g();
                    pjVar.i();
                } else if (!pcVar.e()) {
                    b9.d();
                }
            }
            pgVar.c();
            if (eVar == null) {
                pjVar.g();
                pjVar.i();
                eVar = pgVar.a(false);
            }
            oo.e a7 = eVar.d(c9).c(b9.b().c()).a(longValue);
            Object[] objArr3 = new Object[1];
            a(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 96, 0}, objArr3);
            Class<?> cls2 = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            a(false, "\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{16, 17, 0, 0}, objArr4);
            oo c10 = a7.e(((Long) cls2.getMethod((String) objArr4[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue()).c();
            int b10 = c10.b();
            if (b10 == 100) {
                oo.e a9 = pgVar.a(false).d(c9).c(b9.b().c()).a(longValue);
                Object[] objArr5 = new Object[1];
                a(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 96, 0}, objArr5);
                Class<?> cls3 = Class.forName((String) objArr5[0]);
                Object[] objArr6 = new Object[1];
                a(false, "\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{16, 17, 0, 0}, objArr6);
                c10 = a9.e(((Long) cls3.getMethod((String) objArr6[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue()).c();
                b10 = c10.b();
            }
            pjVar.g();
            pjVar.i();
            if (!this.f12470c || b10 != 101) {
                ooVar = c10.j().a(pgVar.a(c10)).c();
            } else {
                ooVar = c10.j().a(or.f12341e).c();
            }
            if ("close".equalsIgnoreCase(ooVar.d().e("Connection")) || "close".equalsIgnoreCase(ooVar.e("Connection"))) {
                b9.d();
            }
            if ((b10 != 204 && b10 != 205) || ooVar.c().b() <= 0) {
                return ooVar;
            }
            StringBuilder r7 = h.r(b10, "HTTP ", " had non-zero Content-Length: ");
            r7.append(ooVar.c().b());
            throw new ProtocolException(r7.toString());
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
