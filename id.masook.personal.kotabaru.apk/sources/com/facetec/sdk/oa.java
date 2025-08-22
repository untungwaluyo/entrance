package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public final class oa extends om {

    /* renamed from: c  reason: collision with root package name */
    private static final og f12119c = og.e("application/x-www-form-urlencoded");

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f12120d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f12121e;

    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: d  reason: collision with root package name */
        private static int f12122d = 0;

        /* renamed from: e  reason: collision with root package name */
        private static long f12123e = -1323829230442901954L;

        /* renamed from: i  reason: collision with root package name */
        private static int f12124i = 1;

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f12125a;

        /* renamed from: b  reason: collision with root package name */
        private final Charset f12126b;

        /* renamed from: c  reason: collision with root package name */
        private final List<String> f12127c;

        /* JADX WARNING: Removed duplicated region for block: B:7:0x0028  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(byte r6, short r7, byte r8) {
            /*
                int r7 = r7 * 2
                int r0 = 1 - r7
                int r6 = r6 * 3
                int r6 = 4 - r6
                int r8 = r8 * 2
                int r8 = r8 + 118
                byte[] r1 = $$c
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                r3 = -1
                if (r1 != 0) goto L_0x001b
                r8 = r6
                r3 = r1
                r4 = -1
                r1 = r7
                goto L_0x0030
            L_0x001b:
                int r3 = r3 + 1
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r7) goto L_0x0028
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L_0x0028:
                byte r4 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L_0x0030:
                int r6 = r6 + r1
                int r8 = r8 + 1
                r1 = r3
                r3 = r4
                r5 = r8
                r8 = r6
                r6 = r5
                goto L_0x001b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oa.b.$$e(byte, short, byte):java.lang.String");
        }

        static {
            init$1();
            init$0();
        }

        public b() {
            this((byte) 0);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:38:0x03e3, code lost:
            if (r0.contains(((java.lang.reflect.Field) r3).get((java.lang.Object) null)) != false) goto L_0x03e5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:0x06d7, code lost:
            if ((r0 | (r1 & ((((~(r3 | -1477905943)) | 1379834943) * 160) + ((((~(r3 | 1379834943)) | -1514118720) * -160) - 613344523)))) == 1) goto L_0x06d9;
         */
        /* JADX WARNING: Removed duplicated region for block: B:109:0x0775  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] a(android.content.Context r29, int r30, int r31, int r32) {
            /*
                r0 = r29
                r1 = r30
                r2 = r32
                r4 = 16
                r5 = 3
                r7 = -2
                r8 = 4
                r9 = 0
                r10 = 1
                int r11 = ~r1
                r12 = 2
                r13 = 0
                if (r0 != 0) goto L_0x00af
                int r0 = f12122d
                int r0 = r0 + 67
                int r0 = r0 % 128
                f12124i = r0
                java.lang.Object[] r0 = new java.lang.Object[r8]
                int[] r3 = new int[r10]
                r0[r9] = r3
                int[] r3 = new int[r10]
                r0[r12] = r3
                int[] r4 = new int[r10]
                r0[r5] = r4
                int[] r4 = (int[]) r4
                r4[r9] = r1
                int[] r3 = (int[]) r3
                r3[r9] = r1
                r0[r10] = r13
                r3 = 1239061697(0x49da94c1, float:1790616.1)
                r1 = r1 | r3
                int r1 = ~r1
                r3 = -114027029(0xfffffffff93415eb, float:-5.8441124E34)
                r3 = r3 | r1
                int r3 = r3 * -220
                r4 = 552850731(0x20f3d52b, float:4.1306864E-19)
                int r3 = r3 + r4
                r4 = -1339817686(0xffffffffb024012a, float:-5.9664507E-10)
                r1 = r1 | r4
                r4 = 220(0xdc, float:3.08E-43)
                r5 = -108757114(0xfffffffff9847f86, float:-8.599621E34)
                int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
                int r3 = com.facetec.sdk.ns.a.d()
                int r4 = r1 * -495
                int r5 = r2 * -495
                int r5 = -r5
                int r5 = -r5
                r6 = r4 & r5
                r4 = r4 | r5
                int r6 = r6 + r4
                int r4 = ~r1
                int r5 = ~r2
                r7 = r4 | r5
                int r7 = ~r7
                r8 = r4 ^ r3
                r11 = r4 & r3
                r8 = r8 | r11
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * 992
                int r7 = r7 + r6
                r5 = r5 | r4
                int r5 = ~r5
                r4 = r4 | r3
                int r4 = ~r4
                r6 = r5 ^ r4
                r4 = r4 & r5
                r4 = r4 | r6
                int r5 = ~r3
                r6 = r5 ^ r1
                r1 = r1 & r5
                r1 = r1 | r6
                r5 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r5
                int r1 = ~r1
                r5 = r4 ^ r1
                r1 = r1 & r4
                r1 = r1 | r5
                int r1 = r1 * -496
                int r1 = -r1
                int r1 = -r1
                r4 = r7 | r1
                int r4 = r4 << r10
                r1 = r1 ^ r7
                int r4 = r4 - r1
                r1 = r2 ^ r3
                r2 = r2 & r3
                r1 = r1 | r2
                int r1 = r1 * 496
                int r1 = -r1
                int r1 = -r1
                r2 = r4 ^ r1
                r1 = r1 & r4
                int r1 = r1 << r10
                int r2 = r2 + r1
                int r1 = r2 << 13
                r3 = r2 & r1
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                int r2 = r1 >>> 17
                r1 = r1 ^ r2
                int r2 = r1 << 5
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                r2 = r0[r9]
                int[] r2 = (int[]) r2
                r2[r9] = r1
                return r0
            L_0x00af:
                com.facetec.sdk.gd.a.a()
                int r14 = f12122d
                r15 = r14 | 7
                int r15 = r15 << r10
                r14 = r14 ^ 7
                int r15 = r15 - r14
                int r15 = r15 % 128
                f12124i = r15
                java.lang.String r14 = "鶣鷂艦Ѭ?䡩郊둈믥聓⻨ࣚ컈啯睮㈌໪臰寒㯰㡷ꩶ蔔剒퇤"
                int r15 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x091c }
                int r15 = -r15
                int r15 = -r15
                r16 = r15 | 1
                int r16 = r16 << 1
                r15 = r15 ^ r10
                int r15 = r16 - r15
                java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x091c }
                f(r14, r15, r3)     // Catch:{ all -> 0x091c }
                r3 = r3[r9]     // Catch:{ all -> 0x091c }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x091c }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x091c }
                java.lang.String r14 = "⬓⭴荰힚ꭩ䥴䌬˧뫡ﴆ糅硸呼꒒䙉埰࿷别⿊赥㥪"
                int r15 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x091c }
                int r15 = r15 >> r4
                int r6 = com.facetec.sdk.qj.d.a()     // Catch:{ all -> 0x091c }
                int r5 = r15 * -949
                int r5 = r5 + -949
                int r8 = ~r6     // Catch:{ all -> 0x091c }
                r17 = r7 ^ r8
                r18 = r7 & r8
                r12 = r17 | r18
                int r12 = ~r12     // Catch:{ all -> 0x091c }
                int r7 = ~r15     // Catch:{ all -> 0x091c }
                r7 = r7 | r6
                int r7 = ~r7     // Catch:{ all -> 0x091c }
                r18 = r12 ^ r7
                r7 = r7 & r12
                r7 = r18 | r7
                int r7 = r7 * 1900
                int r7 = ~r7     // Catch:{ all -> 0x091c }
                int r5 = r5 - r7
                int r5 = r5 - r10
                int r7 = ~r6     // Catch:{ all -> 0x091c }
                r12 = r7 ^ r15
                r7 = r7 & r15
                r7 = r7 | r12
                int r7 = ~r7     // Catch:{ all -> 0x091c }
                r12 = r6 ^ 1
                r18 = r6 & 1
                r12 = r12 | r18
                int r12 = ~r12     // Catch:{ all -> 0x091c }
                r7 = r7 | r12
                int r7 = r7 * -950
                int r7 = -r7
                int r7 = -r7
                r12 = r5 & r7
                r5 = r5 | r7
                int r12 = r12 + r5
                r5 = r8 | 1
                int r5 = ~r5     // Catch:{ all -> 0x091c }
                r6 = r6 | r15
                int r6 = ~r6     // Catch:{ all -> 0x091c }
                r7 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r7
                int r5 = r5 * 950
                int r5 = -r5
                int r5 = -r5
                int r5 = ~r5     // Catch:{ all -> 0x091c }
                int r12 = r12 - r5
                int r12 = r12 - r10
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x091c }
                f(r14, r12, r5)     // Catch:{ all -> 0x091c }
                r5 = r5[r9]     // Catch:{ all -> 0x091c }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x091c }
                java.lang.reflect.Method r3 = r3.getMethod(r5, r13)     // Catch:{ all -> 0x091c }
                java.lang.Object r0 = r3.invoke(r0, r13)     // Catch:{ all -> 0x091c }
                int r3 = android.view.ViewConfiguration.getPressedStateDuration()
                int r3 = r3 >> r4
                int r5 = r3 * 51
                int r5 = r5 + -49
                r6 = r3 ^ r1
                r7 = r3 & r1
                r6 = r6 | r7
                int r6 = r6 * -50
                r7 = r5 | r6
                int r7 = r7 << r10
                r5 = r5 ^ r6
                int r7 = r7 - r5
                int r5 = ~r3
                r6 = -2
                r8 = r5 ^ -2
                r5 = r5 & r6
                r5 = r5 | r8
                r8 = r5 ^ r1
                r5 = r5 & r1
                r5 = r5 | r8
                int r5 = ~r5
                r8 = r6 ^ r11
                r12 = r6 & r11
                r8 = r8 | r12
                r12 = r8 ^ r3
                r8 = r8 & r3
                r8 = r8 | r12
                int r8 = ~r8
                r5 = r5 | r8
                int r5 = r5 * 50
                int r5 = r5 + r7
                int r7 = ~r1
                r8 = r6 ^ r7
                r7 = r7 & r6
                r7 = r7 | r8
                int r7 = ~r7
                r8 = r6 ^ r3
                r12 = r6 & r3
                r6 = r8 | r12
                int r6 = ~r6
                r8 = r7 ^ r6
                r6 = r6 & r7
                r6 = r6 | r8
                r3 = r3 | r11
                int r3 = ~r3
                r7 = r6 ^ r3
                r3 = r3 & r6
                r3 = r3 | r7
                int r3 = r3 * 50
                int r3 = -r3
                int r3 = -r3
                r6 = r5 ^ r3
                r3 = r3 & r5
                int r3 = r3 << r10
                int r6 = r6 + r3
                java.lang.Object[] r3 = new java.lang.Object[r10]
                java.lang.String r5 = "??唓ܢ摸鼜鎄沐㬩ⶦ뎠辂舚琠襶ꀀ?芾窉ꥸ㹛ግڙᗷ▒射Ḫ捻︚玏⒓뫸邯觲"
                f(r5, r6, r3)
                r3 = r3[r9]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Class r3 = java.lang.Class.forName(r3)
                java.lang.String r5 = ""
                int r6 = android.text.TextUtils.getCapsMode(r5, r9, r9)
                int r6 = 1 - r6
                java.lang.Object[] r7 = new java.lang.Object[r10]
                java.lang.String r8 = "葄萢䃞뜤໰諓⎇궳冴"
                f(r8, r6, r7)
                r6 = r7[r9]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.reflect.Field r3 = r3.getField(r6)
                int r0 = r3.getInt(r0)
                r3 = 2
                r0 = r0 & r3
                r3 = 318(0x13e, float:4.46E-43)
                if (r0 == 0) goto L_0x0232
                int r0 = f12122d
                r6 = r0 | 125(0x7d, float:1.75E-43)
                int r6 = r6 << r10
                r7 = r0 ^ 125(0x7d, float:1.75E-43)
                int r6 = r6 - r7
                int r6 = r6 % 128
                f12124i = r6
                int r0 = r0 + 49
                int r0 = r0 % 128
                f12124i = r0
                r0 = -2
                r0 = r0 & r1
                r6 = r11 & 1
                r0 = r0 | r6
                r6 = 4
                java.lang.Object[] r7 = new java.lang.Object[r6]
                int[] r6 = new int[r10]
                r7[r9] = r6
                int[] r8 = new int[r10]
                r12 = 2
                r7[r12] = r8
                int[] r12 = new int[r10]
                r14 = 3
                r7[r14] = r12
                int[] r12 = (int[]) r12
                r12[r9] = r1
                int[] r8 = (int[]) r8
                r8[r9] = r0
                r7[r10] = r13
                r0 = 102776833(0x6204001, float:3.0139678E-35)
                r8 = r1 | r0
                int r8 = r8 * 988
                r12 = 102506021(0x61c1e25, float:2.9362486E-35)
                int r8 = r8 + r12
                r12 = 119620355(0x7214303, float:1.2131987E-34)
                r12 = r12 | r11
                int r12 = ~r12
                r14 = 1216624848(0x488438d0, float:270790.5)
                r12 = r12 | r14
                int r12 = r12 * -1976
                int r12 = r12 + r8
                r8 = -1233468371(0xffffffffb67ac42d, float:-3.7367092E-6)
                r8 = r8 | r1
                int r8 = ~r8
                r0 = r0 | r8
                r8 = 1233468370(0x49853bd2, float:1091450.2)
                r8 = r8 | r11
                int r8 = ~r8
                r0 = r0 | r8
                int r0 = r0 * 988
                int r0 = r0 + r12
                r8 = r0 | 16
                int r8 = r8 << r10
                r0 = r0 ^ r4
                int r8 = r8 - r0
                int r0 = -r8
                int r0 = -r0
                int r0 = ~r0
                int r0 = r2 - r0
                int r0 = r0 - r10
                int r8 = r0 << 13
                int r12 = ~r8
                r12 = r12 & r0
                int r0 = ~r0
                r0 = r0 & r8
                r0 = r0 | r12
                int r8 = r0 >>> 17
                r12 = r0 & r8
                int r12 = ~r12
                r0 = r0 | r8
                r0 = r0 & r12
                int r8 = r0 << 5
                int r12 = ~r8
                r12 = r12 & r0
                int r0 = ~r0
                r0 = r0 & r8
                r0 = r0 | r12
                int[] r6 = (int[]) r6
                r6[r9] = r0
            L_0x022f:
                r6 = 2
                goto L_0x02dc
            L_0x0232:
                r6 = 4
                java.lang.Object[] r7 = new java.lang.Object[r6]
                int[] r0 = new int[r10]
                r7[r9] = r0
                int[] r0 = new int[r10]
                r6 = 2
                r7[r6] = r0
                int[] r6 = new int[r10]
                r8 = 3
                r7[r8] = r6
                int[] r6 = (int[]) r6
                r6[r9] = r1
                int[] r0 = (int[]) r0
                r0[r9] = r1
                r7[r10] = r13
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                int r0 = r0.getPriority()
                r6 = -306873185(0xffffffffedb57c9f, float:-7.0209306E27)
                r6 = r6 | r0
                int r6 = ~r6
                int r8 = ~r0
                r12 = 1046215541(0x3e5bfb75, float:0.21482642)
                r8 = r8 | r12
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * -318
                r8 = -1956233553(0xffffffff8b663eaf, float:-4.4343547E-32)
                int r6 = r6 + r8
                r8 = 843821937(0x324bb371, float:1.1856955E-8)
                r8 = r8 | r0
                int r8 = ~r8
                r12 = 202393604(0xc104804, float:1.1115028E-31)
                r8 = r8 | r12
                int r8 = r8 * -318
                int r8 = r8 + r6
                r6 = -843821938(0xffffffffcdb44c8e, float:-3.78114496E8)
                r0 = r0 | r6
                int r0 = ~r0
                r6 = -509266789(0xffffffffe1a5349b, float:-3.8093792E20)
                r0 = r0 | r6
                int r0 = r0 * 318
                int r0 = r0 + r8
                int r6 = com.facetec.sdk.oy.a()
                int r8 = r0 * 319
                int r12 = r2 * -317
                int r12 = r12 + r8
                int r8 = ~r2
                int r14 = ~r0
                r14 = r14 | r6
                int r14 = ~r14
                r15 = r8 ^ r14
                r14 = r14 & r8
                r14 = r14 | r15
                int r14 = r14 * -318
                r15 = r12 & r14
                r12 = r12 | r14
                int r15 = r15 + r12
                r12 = r8 ^ r6
                r8 = r8 & r6
                r8 = r8 | r12
                int r8 = ~r8
                int r12 = ~r6
                r12 = r12 | r0
                r12 = r12 | r2
                int r12 = ~r12
                r14 = r8 ^ r12
                r8 = r8 & r12
                r8 = r8 | r14
                int r8 = r8 * 318
                int r8 = -r8
                int r8 = -r8
                r12 = r15 ^ r8
                r8 = r8 & r15
                int r8 = r8 << r10
                int r12 = r12 + r8
                int r8 = ~r2
                int r14 = ~r6
                r15 = r8 ^ r14
                r8 = r8 & r14
                r8 = r8 | r15
                r8 = r8 | r0
                int r8 = ~r8
                r14 = r0 ^ r2
                r0 = r0 & r2
                r0 = r0 | r14
                r14 = r0 ^ r6
                r0 = r0 & r6
                r0 = r0 | r14
                int r0 = ~r0
                r0 = r0 | r8
                int r0 = r0 * 318
                int r0 = -r0
                int r0 = -r0
                r6 = r12 ^ r0
                r0 = r0 & r12
                int r0 = r0 << r10
                int r6 = r6 + r0
                int r0 = r6 << 13
                r0 = r0 ^ r6
                int r6 = r0 >>> 17
                r0 = r0 ^ r6
                int r6 = r0 << 5
                r8 = r0 & r6
                int r8 = ~r8
                r0 = r0 | r6
                r0 = r0 & r8
                r6 = r7[r9]
                int[] r6 = (int[]) r6
                r6[r9] = r0
                goto L_0x022f
            L_0x02dc:
                r0 = r7[r6]
                int[] r0 = (int[]) r0
                r0 = r0[r9]
                if (r0 == r1) goto L_0x0302
                int r0 = f12124i
                r1 = r0 & 91
                r2 = r0 | 91
                int r1 = r1 + r2
                int r2 = r1 % 128
                f12122d = r2
                int r1 = r1 % r6
                if (r1 != 0) goto L_0x0301
                r1 = r0 | 25
                int r1 = r1 << r10
                r0 = r0 ^ 25
                int r1 = r1 - r0
                int r0 = r1 % 128
                f12122d = r0
                int r1 = r1 % r6
                if (r1 != 0) goto L_0x0300
                return r7
            L_0x0300:
                throw r13
            L_0x0301:
                throw r13
            L_0x0302:
                r0 = 1918958650(0x7260fc3a, float:4.4562922E30)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0343 }
                r6 = 0
                r8 = 0
                if (r0 != 0) goto L_0x0346
                float r0 = android.graphics.PointF.length(r8, r8)     // Catch:{ all -> 0x0343 }
                int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                int r19 = 24 - r0
                int r0 = android.graphics.Color.alpha(r9)     // Catch:{ all -> 0x0343 }
                char r0 = (char) r0     // Catch:{ all -> 0x0343 }
                int r12 = android.widget.ExpandableListView.getPackedPositionChild(r6)     // Catch:{ all -> 0x0343 }
                int r12 = 1417 - r12
                byte r14 = (byte) r10     // Catch:{ all -> 0x0343 }
                int r15 = r14 + -1
                byte r15 = (byte) r15     // Catch:{ all -> 0x0343 }
                byte r3 = (byte) r15     // Catch:{ all -> 0x0343 }
                java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x0343 }
                g(r14, r15, r3, r8)     // Catch:{ all -> 0x0343 }
                r3 = r8[r9]     // Catch:{ all -> 0x0343 }
                r24 = r3
                java.lang.String r24 = (java.lang.String) r24     // Catch:{ all -> 0x0343 }
                java.lang.Class[] r3 = new java.lang.Class[r9]     // Catch:{ all -> 0x0343 }
                r22 = -1560561644(0xffffffffa2fbb814, float:-6.8228587E-18)
                r23 = 0
                r20 = r0
                r21 = r12
                r25 = r3
                java.lang.Object r0 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0343 }
                goto L_0x0346
            L_0x0343:
                r0 = move-exception
                goto L_0x0914
            L_0x0346:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0343 }
                java.lang.Object r0 = r0.invoke(r13, r13)     // Catch:{ all -> 0x0343 }
                java.util.Set r0 = (java.util.Set) r0     // Catch:{ all -> 0x0343 }
                r3 = 1580732257(0x5e380f61, float:3.31573152E18)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                if (r3 != 0) goto L_0x038f
                double r14 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r9)
                r19 = 0
                r24 = -1901900977(0xffffffff8ea34b4f, float:-4.0255122E-30)
                r25 = 0
                int r3 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
                int r21 = 24 - r3
                r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r8 = android.graphics.Color.rgb(r9, r9, r9)
                int r3 = r3 - r8
                char r3 = (char) r3
                int r8 = android.view.View.MeasureSpec.getMode(r9)
                int r8 = 1418 - r8
                r12 = 3
                byte r14 = (byte) r12
                int r15 = r14 + -3
                byte r12 = (byte) r15
                byte r15 = (byte) r12
                java.lang.Object[] r6 = new java.lang.Object[r10]
                g(r14, r12, r15, r6)
                r6 = r6[r9]
                r26 = r6
                java.lang.String r26 = (java.lang.String) r26
                r27 = 0
                r22 = r3
                r23 = r8
                java.lang.Object r3 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
            L_0x038f:
                java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                java.lang.Object r3 = r3.get(r13)
                boolean r3 = r0.contains(r3)
                r6 = -1
                if (r3 != 0) goto L_0x03e5
                r3 = 1577961694(0x5e0dc8de, float:2.55416496E18)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                if (r3 != 0) goto L_0x03d9
                int r3 = android.view.ViewConfiguration.getEdgeSlop()
                int r3 = r3 >> r4
                int r21 = 24 - r3
                r3 = 48
                int r3 = android.text.TextUtils.indexOf(r5, r3, r9)
                int r3 = r3 + r10
                char r3 = (char) r3
                int r7 = android.view.ViewConfiguration.getScrollBarSize()
                int r7 = r7 >> 8
                int r7 = r7 + 1418
                byte r8 = (byte) r9
                byte r12 = (byte) r8
                byte r14 = (byte) r12
                java.lang.Object[] r15 = new java.lang.Object[r10]
                g(r8, r12, r14, r15)
                r8 = r15[r9]
                r26 = r8
                java.lang.String r26 = (java.lang.String) r26
                r27 = 0
                r24 = -1902736144(0xffffffff8e968cf0, float:-3.7113573E-30)
                r25 = 0
                r22 = r3
                r23 = r7
                java.lang.Object r3 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
            L_0x03d9:
                java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                java.lang.Object r3 = r3.get(r13)
                boolean r0 = r0.contains(r3)
                if (r0 == 0) goto L_0x04aa
            L_0x03e5:
                int r0 = android.os.Build.VERSION.SDK_INT
                r3 = 30
                if (r0 != r3) goto L_0x04aa
                int r0 = f12122d
                r3 = 33
                r4 = r0 ^ 33
                r0 = r0 & r3
                int r0 = r0 << r10
                int r4 = r4 + r0
                int r4 = r4 % 128
                f12124i = r4
                r3 = 4
                java.lang.Object[] r0 = new java.lang.Object[r3]
                int[] r3 = new int[r10]
                r0[r9] = r3
                int[] r4 = new int[r10]
                r5 = 2
                r0[r5] = r4
                int[] r5 = new int[r10]
                r7 = 3
                r0[r7] = r5
                int[] r5 = (int[]) r5
                r5[r9] = r1
                int[] r4 = (int[]) r4
                r4[r9] = r1
                r0[r10] = r13
                r4 = -12582913(0xffffffffff3fffff, float:-2.5521175E38)
                r5 = r4 | r11
                int r5 = ~r5
                r7 = -1340505814(0xffffffffb019812a, float:-5.584463E-10)
                r5 = r5 | r7
                int r5 = r5 * -591
                r7 = -1765297894(0xffffffff96c7b11a, float:-3.226195E-25)
                int r5 = r5 + r7
                r4 = r4 | r1
                int r4 = r4 * 591
                int r4 = r4 + r5
                int r5 = r4 * -755
                int r7 = ~r4
                int r8 = r5 << 1
                int r8 = r8 - r5
                r5 = r6 ^ r7
                r5 = r5 | r7
                int r5 = ~r5
                r6 = r4 ^ r1
                r7 = r4 & r1
                r6 = r6 | r7
                int r6 = ~r6
                r7 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r7
                int r5 = r5 * -756
                int r5 = r5 + r8
                r6 = r4 ^ r11
                r4 = r4 & r11
                r4 = r4 | r6
                int r4 = r4 * 756
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4
                int r5 = r5 - r4
                int r5 = r5 - r10
                int r4 = r5 * 881
                int r6 = r2 * 881
                int r6 = -r6
                int r6 = -r6
                r7 = r4 ^ r6
                r4 = r4 & r6
                int r4 = r4 << r10
                int r7 = r7 + r4
                int r4 = ~r5
                int r6 = ~r2
                r8 = r4 ^ r6
                r12 = r4 & r6
                r8 = r8 | r12
                int r8 = ~r8
                r12 = r4 ^ r1
                r13 = r4 & r1
                r12 = r12 | r13
                int r12 = ~r12
                r8 = r8 | r12
                r12 = r6 ^ r1
                r6 = r6 & r1
                r6 = r6 | r12
                int r6 = ~r6
                r6 = r6 | r8
                int r6 = r6 * -880
                int r6 = -r6
                int r6 = -r6
                r8 = r7 ^ r6
                r6 = r6 & r7
                int r6 = r6 << r10
                int r8 = r8 + r6
                r6 = r4 ^ r11
                r4 = r4 & r11
                r4 = r4 | r6
                int r4 = ~r4
                r6 = r2 ^ r4
                r2 = r2 & r4
                r2 = r2 | r6
                r4 = r5 ^ r1
                r6 = r5 & r1
                r4 = r4 | r6
                int r4 = ~r4
                r6 = r2 ^ r4
                r2 = r2 & r4
                r2 = r2 | r6
                int r2 = r2 * -880
                r4 = r8 & r2
                r2 = r2 | r8
                int r4 = r4 + r2
                r1 = r1 | r5
                int r1 = ~r1
                int r1 = r1 * 880
                int r1 = r1 + r4
                int r2 = r1 << 13
                r4 = r1 & r2
                int r4 = ~r4
                r1 = r1 | r2
                r1 = r1 & r4
                int r2 = r1 >>> 17
                r4 = r1 & r2
                int r4 = ~r4
                r1 = r1 | r2
                r1 = r1 & r4
                int r2 = r1 << 5
                int r4 = ~r2
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r4
                int[] r3 = (int[]) r3
                r3[r9] = r1
                return r0
            L_0x04aa:
                r0 = r31 & 32
                if (r0 != 0) goto L_0x083c
                int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x05be }
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                r7 = 33
                if (r0 <= r7) goto L_0x06ef
                int r0 = f12124i
                r7 = r0 & 51
                r0 = r0 | 51
                int r7 = r7 + r0
                int r0 = r7 % 128
                f12122d = r0
                r8 = 2
                int r7 = r7 % r8
                if (r7 == 0) goto L_0x05c9
                java.lang.String r0 = "紑紾ہ)뇚쳅钟咺㽉⪷晔⹭톃猹峝Ƕ詌藼㕑?볖길닢啑쁁葬ྒᤷ뛂"
                int r5 = android.view.KeyEvent.keyCodeFromString(r5)     // Catch:{ Exception -> 0x05be }
                int r5 = r10 / r5
                java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x05be }
                f(r0, r5, r7)     // Catch:{ Exception -> 0x05be }
                r0 = r7[r9]     // Catch:{ Exception -> 0x05be }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x05be }
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x0525 }
                r5[r9] = r0     // Catch:{ all -> 0x0525 }
                r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0525 }
                if (r0 != 0) goto L_0x0528
                long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0525 }
                r14 = 0
                int r0 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
                int r19 = 24 - r0
                long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0525 }
                int r0 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
                int r0 = r0 + 24218
                char r0 = (char) r0     // Catch:{ all -> 0x0525 }
                int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0525 }
                int r7 = r7 >> r4
                int r7 = 2019 - r7
                byte[] r8 = $$a     // Catch:{ all -> 0x0525 }
                int r8 = r8.length     // Catch:{ all -> 0x0525 }
                byte r8 = (byte) r8     // Catch:{ all -> 0x0525 }
                r12 = 4
                int r14 = r8 + -4
                byte r12 = (byte) r14     // Catch:{ all -> 0x0525 }
                byte r14 = (byte) r12     // Catch:{ all -> 0x0525 }
                java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ all -> 0x0525 }
                g(r8, r12, r14, r15)     // Catch:{ all -> 0x0525 }
                r8 = r15[r9]     // Catch:{ all -> 0x0525 }
                r24 = r8
                java.lang.String r24 = (java.lang.String) r24     // Catch:{ all -> 0x0525 }
                java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ all -> 0x0525 }
                r8[r9] = r3     // Catch:{ all -> 0x0525 }
                r22 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r23 = 0
                r20 = r0
                r21 = r7
                r25 = r8
                java.lang.Object r0 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0525 }
                goto L_0x0528
            L_0x0525:
                r0 = move-exception
                goto L_0x05c1
            L_0x0528:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0525 }
                java.lang.Object r0 = r0.invoke(r13, r5)     // Catch:{ all -> 0x0525 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0525 }
                long r7 = r0.longValue()     // Catch:{ all -> 0x0525 }
                r0 = 1072224002(0x3fe8d702, float:1.8190615)
                long r14 = (long) r0
                r0 = 71
                long r4 = (long) r0
                long r4 = r4 * r14
                r0 = -69
                long r12 = (long) r0
                long r12 = r12 * r7
                long r12 = r12 + r4
                r0 = -140(0xffffffffffffff74, float:NaN)
                long r3 = (long) r0
                long r9 = (long) r6
                long r19 = r14 ^ r9
                long r19 = r19 | r7
                long r19 = r19 ^ r9
                long r5 = (long) r1
                long r22 = r7 | r5
                long r22 = r22 ^ r9
                long r22 = r19 | r22
                long r3 = r3 * r22
                long r3 = r3 + r12
                r0 = 70
                long r12 = (long) r0
                long r22 = r14 | r7
                long r22 = r22 | r5
                long r22 = r22 ^ r9
                long r22 = r22 * r12
                long r22 = r22 + r3
                long r3 = r7 ^ r9
                long r3 = r3 | r14
                long r3 = r3 ^ r9
                long r3 = r19 | r3
                long r5 = r5 | r14
                long r5 = r5 ^ r9
                long r3 = r3 | r5
                long r12 = r12 * r3
                long r12 = r12 + r22
                r0 = -1816276642(0xffffffff93bdd15e, float:-4.791676E-27)
                long r3 = (long) r0
                long r12 = r12 + r3
                r0 = 97
                long r3 = r12 << r0
                int r0 = (int) r3
                r3 = -2140651692(0xffffffff80683f54, float:-9.57361E-39)
                r4 = r3 | r1
                int r4 = ~r4
                r5 = -1450879916(0xffffffffa9855454, float:-5.921015E-14)
                r4 = r4 | r5
                int r4 = r4 * 398
                r5 = 1783895712(0x6a5416a0, float:6.409978E25)
                int r4 = r4 + r5
                r3 = r3 | r11
                int r3 = ~r3
                r5 = -1450879916(0xffffffffa9855454, float:-5.921015E-14)
                r3 = r3 | r5
                int r3 = r3 * 398
                int r3 = r3 + r4
                r0 = r0 & r3
                int r3 = (int) r12
                java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch:{ Exception -> 0x05be }
                int r4 = r4.getPriority()     // Catch:{ Exception -> 0x05be }
                r5 = -2032512718(0xffffffff86da5132, float:-8.212179E-35)
                r5 = r5 | r4
                int r5 = ~r5     // Catch:{ Exception -> 0x05be }
                r6 = 1207960645(0x48000445, float:131089.08)
                r5 = r5 | r6
                int r5 = r5 * -283
                r6 = 1113219740(0x425a629c, float:54.5963)
                int r5 = r5 + r6
                r6 = -824552073(0xffffffffceda5577, float:-1.83151706E9)
                r4 = r4 | r6
                int r4 = ~r4     // Catch:{ Exception -> 0x05be }
                int r4 = r4 * 283
                int r4 = r4 + r5
                r3 = r3 & r4
                r4 = r0 ^ r3
                r0 = r0 & r3
                r0 = r0 | r4
                if (r0 != 0) goto L_0x06dc
                goto L_0x06d9
            L_0x05be:
                goto L_0x06e4
            L_0x05c1:
                java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x05be }
                if (r3 == 0) goto L_0x05c8
                throw r3     // Catch:{ Exception -> 0x05be }
            L_0x05c8:
                throw r0     // Catch:{ Exception -> 0x05be }
            L_0x05c9:
                java.lang.String r0 = "紑紾ہ)뇚쳅钟咺㽉⪷晔⹭톃猹峝Ƕ詌藼㕑?볖길닢啑쁁葬ྒᤷ뛂"
                int r4 = android.view.KeyEvent.keyCodeFromString(r5)     // Catch:{ Exception -> 0x05be }
                int r4 = -r4
                r5 = 1
                r6 = r4 ^ 1
                r4 = r4 & r5
                int r4 = r4 << r5
                int r6 = r6 + r4
                java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x05be }
                f(r0, r6, r4)     // Catch:{ Exception -> 0x05be }
                r6 = 0
                r0 = r4[r6]     // Catch:{ Exception -> 0x05be }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x05be }
                java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0634 }
                r4[r6] = r0     // Catch:{ all -> 0x0634 }
                r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0634 }
                if (r0 != 0) goto L_0x0637
                r5 = 0
                int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r5)     // Catch:{ all -> 0x0634 }
                int r22 = r0 + 23
                float r0 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0634 }
                r5 = 0
                int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                int r0 = r0 + 24219
                char r0 = (char) r0     // Catch:{ all -> 0x0634 }
                r5 = 0
                int r6 = android.os.Process.getThreadPriority(r5)     // Catch:{ all -> 0x0634 }
                int r6 = r6 + 20
                int r5 = r6 >> 6
                int r5 = 2019 - r5
                byte[] r6 = $$a     // Catch:{ all -> 0x0634 }
                int r6 = r6.length     // Catch:{ all -> 0x0634 }
                byte r6 = (byte) r6     // Catch:{ all -> 0x0634 }
                r7 = 4
                int r8 = r6 + -4
                byte r7 = (byte) r8     // Catch:{ all -> 0x0634 }
                byte r8 = (byte) r7     // Catch:{ all -> 0x0634 }
                r9 = 1
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0634 }
                g(r6, r7, r8, r10)     // Catch:{ all -> 0x0634 }
                r6 = 0
                r7 = r10[r6]     // Catch:{ all -> 0x0634 }
                r27 = r7
                java.lang.String r27 = (java.lang.String) r27     // Catch:{ all -> 0x0634 }
                java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0634 }
                r7[r6] = r3     // Catch:{ all -> 0x0634 }
                r25 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r26 = 0
                r23 = r0
                r24 = r5
                r28 = r7
                java.lang.Object r0 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x0634 }
                goto L_0x0637
            L_0x0634:
                r0 = move-exception
                goto L_0x06e7
            L_0x0637:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0634 }
                r3 = 0
                java.lang.Object r0 = r0.invoke(r3, r4)     // Catch:{ all -> 0x0634 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0634 }
                long r3 = r0.longValue()     // Catch:{ all -> 0x0634 }
                r0 = 1028680890(0x3d506cba, float:0.05088494)
                long r5 = (long) r0
                java.util.Random r0 = new java.util.Random     // Catch:{ Exception -> 0x05be }
                r0.<init>()     // Catch:{ Exception -> 0x05be }
                r7 = 1382558652(0x52682bbc, float:2.49291538E11)
                int r0 = r0.nextInt(r7)     // Catch:{ Exception -> 0x05be }
                r7 = -183(0xffffffffffffff49, float:NaN)
                long r7 = (long) r7     // Catch:{ Exception -> 0x05be }
                long r7 = r7 * r5
                r9 = 185(0xb9, float:2.59E-43)
                long r9 = (long) r9     // Catch:{ Exception -> 0x05be }
                long r9 = r9 * r3
                long r9 = r9 + r7
                r7 = -368(0xfffffffffffffe90, float:NaN)
                long r7 = (long) r7     // Catch:{ Exception -> 0x05be }
                r12 = -1
                long r13 = (long) r12     // Catch:{ Exception -> 0x05be }
                long r19 = r5 ^ r13
                long r22 = r3 | r19
                long r7 = r7 * r22
                long r7 = r7 + r9
                r9 = 184(0xb8, float:2.58E-43)
                long r9 = (long) r9     // Catch:{ Exception -> 0x05be }
                long r22 = r3 ^ r13
                long r24 = r5 | r22
                long r0 = (long) r0     // Catch:{ Exception -> 0x05be }
                long r0 = r0 ^ r13
                long r24 = r24 | r0
                long r24 = r24 * r9
                long r24 = r24 + r7
                long r7 = r19 | r22
                long r7 = r7 ^ r13
                long r0 = r0 | r5
                long r0 = r0 ^ r13
                long r0 = r0 | r7
                long r3 = r3 | r5
                long r3 = r3 ^ r13
                long r0 = r0 | r3
                long r9 = r9 * r0
                long r9 = r9 + r24
                r0 = -1772733530(0xffffffff96563ba6, float:-1.7305604E-25)
                long r0 = (long) r0     // Catch:{ Exception -> 0x05be }
                long r9 = r9 + r0
                r0 = 32
                long r0 = r9 >> r0
                int r1 = (int) r0     // Catch:{ Exception -> 0x05be }
                r0 = 125337788(0x77880bc, float:1.8695278E-34)
                r0 = r0 | r11
                int r0 = ~r0     // Catch:{ Exception -> 0x05be }
                r3 = -1601885952(0xffffffffa0852900, float:-2.2558208E-19)
                r0 = r0 | r3
                r3 = 1562564199(0x5d22d667, float:7.3335495E17)
                r3 = r3 | r11
                int r3 = ~r3     // Catch:{ Exception -> 0x05be }
                r0 = r0 | r3
                int r0 = r0 * -397
                r3 = 1648598486(0x62439dd6, float:9.021221E20)
                int r0 = r0 + r3
                r3 = -1515869916(0xffffffffa5a5a924, float:-2.8737551E-16)
                r3 = r30 | r3
                int r3 = r3 * 397
                int r3 = r3 + r0
                r0 = r1 & r3
                int r1 = (int) r9     // Catch:{ Exception -> 0x05be }
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x05be }
                long r3 = r3.totalMemory()     // Catch:{ Exception -> 0x05be }
                int r4 = (int) r3
                int r3 = ~r4
                r4 = 1379834943(0x523e9c3f, float:2.0466629E11)
                r5 = r3 | r4
                int r5 = ~r5
                r6 = -1514118720(0xffffffffa5c061c0, float:-3.337293E-16)
                r5 = r5 | r6
                int r5 = r5 * -160
                r6 = -613344523(0xffffffffdb711af5, float:-6.7865109E16)
                int r5 = r5 + r6
                r6 = -1477905943(0xffffffffa7e8f1e9, float:-6.4655215E-15)
                r3 = r3 | r6
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * 160
                int r3 = r3 + r5
                r1 = r1 & r3
                r0 = r0 | r1
                r1 = 1
                if (r0 != r1) goto L_0x06dc
            L_0x06d9:
                r0 = 1
                goto L_0x0773
            L_0x06dc:
                int r0 = f12122d
                int r0 = r0 + 107
                int r0 = r0 % 128
                f12124i = r0
            L_0x06e4:
                r0 = 0
                goto L_0x0773
            L_0x06e7:
                java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x05be }
                if (r1 == 0) goto L_0x06ee
                throw r1     // Catch:{ Exception -> 0x05be }
            L_0x06ee:
                throw r0     // Catch:{ Exception -> 0x05be }
            L_0x06ef:
                java.lang.String r0 = "ൔദग़徎圗썔쭢⒵ビࡐ畑肐帻?Ⳋ먗熽"
                r1 = 0
                int r4 = android.text.TextUtils.getOffsetAfter(r5, r1)     // Catch:{ Exception -> 0x05be }
                r5 = 1
                int r4 = r4 + r5
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x05be }
                f(r0, r4, r6)     // Catch:{ Exception -> 0x05be }
                r0 = r6[r1]     // Catch:{ Exception -> 0x05be }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x05be }
                java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0748 }
                r4[r1] = r0     // Catch:{ all -> 0x0748 }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0748 }
                if (r0 != 0) goto L_0x074a
                int r0 = android.graphics.Color.alpha(r1)     // Catch:{ all -> 0x0748 }
                int r22 = 24 - r0
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ all -> 0x0748 }
                r5 = 52382(0xcc9e, float:7.3403E-41)
                int r0 = r0 + r5
                char r0 = (char) r0     // Catch:{ all -> 0x0748 }
                int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0748 }
                int r5 = r5 >> 24
                int r5 = r5 + 1923
                byte r6 = (byte) r1     // Catch:{ all -> 0x0748 }
                byte r7 = (byte) r6     // Catch:{ all -> 0x0748 }
                byte r8 = (byte) r7     // Catch:{ all -> 0x0748 }
                r9 = 1
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0748 }
                g(r6, r7, r8, r10)     // Catch:{ all -> 0x0748 }
                r6 = r10[r1]     // Catch:{ all -> 0x0748 }
                r27 = r6
                java.lang.String r27 = (java.lang.String) r27     // Catch:{ all -> 0x0748 }
                java.lang.Class[] r6 = new java.lang.Class[r9]     // Catch:{ all -> 0x0748 }
                r6[r1] = r3     // Catch:{ all -> 0x0748 }
                r25 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r26 = 0
                r23 = r0
                r24 = r5
                r28 = r6
                java.lang.Object r0 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x0748 }
                goto L_0x074a
            L_0x0748:
                r0 = move-exception
                goto L_0x076b
            L_0x074a:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0748 }
                r1 = 0
                java.lang.Object r0 = r0.invoke(r1, r4)     // Catch:{ all -> 0x0748 }
                java.lang.String r1 = "皗皦〩?︭"
                r3 = 0
                float r4 = android.graphics.PointF.length(r3, r3)     // Catch:{ Exception -> 0x05be }
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                r4 = 1
                int r3 = r3 + r4
                java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x05be }
                f(r1, r3, r5)     // Catch:{ Exception -> 0x05be }
                r1 = 0
                r3 = r5[r1]     // Catch:{ Exception -> 0x05be }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x05be }
                boolean r0 = r0.equals(r3)     // Catch:{ Exception -> 0x05be }
                goto L_0x0773
            L_0x076b:
                java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x05be }
                if (r1 == 0) goto L_0x0772
                throw r1     // Catch:{ Exception -> 0x05be }
            L_0x0772:
                throw r0     // Catch:{ Exception -> 0x05be }
            L_0x0773:
                if (r0 == 0) goto L_0x083c
                int r0 = f12122d
                int r0 = r0 + 77
                int r0 = r0 % 128
                f12124i = r0
                r0 = r30 & -11
                r1 = r11 & 10
                r0 = r0 | r1
                r1 = 4
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r3 = 1
                int[] r4 = new int[r3]
                r5 = 0
                r1[r5] = r4
                int[] r4 = new int[r3]
                r6 = 2
                r1[r6] = r4
                int[] r6 = new int[r3]
                r7 = 3
                r1[r7] = r6
                int[] r6 = (int[]) r6
                r6[r5] = r30
                int[] r4 = (int[]) r4
                r4[r5] = r0
                r4 = 0
                r1[r3] = r4
                java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                long r3 = r0.totalMemory()
                int r0 = (int) r3
                r3 = -204883367(0xfffffffff3c9ba59, float:-3.1965065E31)
                r3 = r3 | r0
                int r3 = ~r3
                r4 = -1148205360(0xffffffffbb8fc6d0, float:-0.004387714)
                r3 = r3 | r4
                int r3 = r3 * -318
                r5 = 2024405671(0x78a9faa7, float:2.7580688E34)
                int r3 = r3 + r5
                r4 = r4 | r0
                int r4 = ~r4
                int r5 = ~r0
                r6 = 1282833839(0x4c767daf, float:6.4616124E7)
                r6 = r6 | r5
                int r6 = ~r6
                r4 = r4 | r6
                r6 = 318(0x13e, float:4.46E-43)
                int r4 = r4 * 318
                int r4 = r4 + r3
                r3 = -1077950474(0xffffffffbfbfc7f6, float:-1.4982898)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 1282833839(0x4c767daf, float:6.4616124E7)
                r0 = r0 | r5
                int r0 = ~r0
                r0 = r0 | r3
                r3 = 16
                int r0 = android.support.v4.media.session.h.k(r0, r6, r4, r3)
                int r3 = com.facetec.sdk.gd.a.a()
                int r4 = r0 * -112
                int r5 = r2 * -112
                int r5 = -r5
                int r5 = -r5
                r6 = r4 & r5
                r4 = r4 | r5
                int r6 = r6 + r4
                int r4 = ~r2
                int r5 = ~r3
                r7 = r4 ^ r5
                r8 = r4 & r5
                r7 = r7 | r8
                int r7 = ~r7
                r8 = r0 ^ r7
                r7 = r7 & r0
                r7 = r7 | r8
                int r7 = r7 * 226
                int r7 = -r7
                int r7 = -r7
                r8 = r6 | r7
                r9 = 1
                int r8 = r8 << r9
                r6 = r6 ^ r7
                int r8 = r8 - r6
                int r6 = ~r0
                r7 = r6 | r2
                int r7 = ~r7
                r9 = r6 ^ r3
                r6 = r6 & r3
                r6 = r6 | r9
                int r6 = ~r6
                r6 = r6 | r7
                int r2 = ~r2
                r7 = r2 ^ r5
                r2 = r2 & r5
                r2 = r2 | r7
                r0 = r0 | r2
                int r0 = ~r0
                r2 = r6 ^ r0
                r0 = r0 & r6
                r0 = r0 | r2
                int r0 = r0 * -113
                int r0 = ~r0
                int r8 = r8 - r0
                r2 = 1
                int r8 = r8 - r2
                r0 = r4 | r3
                int r0 = ~r0
                int r0 = r0 * 113
                r2 = r8 & r0
                r0 = r0 | r8
                int r2 = r2 + r0
                int r0 = r2 << 13
                int r3 = ~r0
                r3 = r3 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r3
                int r2 = r0 >>> 17
                r3 = r0 & r2
                int r3 = ~r3
                r0 = r0 | r2
                r0 = r0 & r3
                int r2 = r0 << 5
                int r3 = ~r2
                r3 = r3 & r0
                int r0 = ~r0
                r0 = r0 & r2
                r0 = r0 | r3
                r3 = 0
                r2 = r1[r3]
                int[] r2 = (int[]) r2
                r2[r3] = r0
                return r1
            L_0x083c:
                r3 = 0
                r1 = 4
                java.lang.Object[] r0 = new java.lang.Object[r1]
                r1 = 1
                int[] r4 = new int[r1]
                r0[r3] = r4
                int[] r4 = new int[r1]
                r5 = 2
                r0[r5] = r4
                int[] r5 = new int[r1]
                r6 = 3
                r0[r6] = r5
                int[] r5 = (int[]) r5
                r5[r3] = r30
                int[] r4 = (int[]) r4
                r4[r3] = r30
                r3 = 0
                r0[r1] = r3
                r1 = 1295666964(0x4d3a4f14, float:1.9535904E8)
                int r1 = android.support.v4.media.session.h.i(r1)
                r3 = -905485487(0xffffffffca076351, float:-2218196.2)
                r4 = r3 | r1
                int r4 = ~r4
                r5 = -447603240(0xffffffffe5521dd8, float:-6.2015468E22)
                r4 = r4 | r5
                int r4 = r4 * -964
                r5 = 369942381(0x160cdf6d, float:1.1379611E-25)
                int r4 = r4 + r5
                int r1 = ~r1
                r1 = r1 | r3
                int r1 = ~r1
                r3 = 626007176(0x25501c88, float:1.8050791E-16)
                r1 = r1 | r3
                int r1 = r1 * -964
                int r1 = r1 + r4
                int r3 = com.facetec.sdk.qg.d()
                int r4 = r1 * 371
                r5 = 1
                int r6 = r4 << 1
                int r6 = r6 - r4
                int r4 = ~r1
                int r5 = ~r3
                r7 = r4 ^ r5
                r5 = r5 & r4
                r5 = r5 | r7
                int r5 = ~r5
                int r5 = r5 * -370
                int r5 = r5 + r6
                int r6 = ~r3
                r7 = -1
                r7 = r7 ^ r6
                r6 = r6 | r7
                int r6 = ~r6
                r7 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r7
                int r3 = ~r3
                r4 = r6 ^ r3
                r3 = r3 & r6
                r3 = r3 | r4
                int r4 = ~r1
                r3 = r3 | r4
                int r3 = r3 * -370
                int r3 = -r3
                int r3 = -r3
                r4 = r5 | r3
                r6 = 1
                int r4 = r4 << r6
                r3 = r3 ^ r5
                int r4 = r4 - r3
                int r1 = ~r1
                int r1 = r1 * 370
                int r1 = r1 + r4
                int r3 = r1 * -244
                int r4 = r2 * 246
                int r4 = r4 + r3
                int r3 = ~r2
                r5 = r3 ^ r11
                r6 = r3 & r11
                r5 = r5 | r6
                int r5 = ~r5
                int r2 = ~r2
                r6 = r2 ^ r1
                r7 = r2 & r1
                r6 = r6 | r7
                int r6 = ~r6
                r5 = r5 | r6
                int r5 = r5 * -245
                r6 = r4 & r5
                r4 = r4 | r5
                int r6 = r6 + r4
                r4 = r3 ^ r30
                r3 = r3 & r30
                r3 = r3 | r4
                int r3 = ~r3
                int r3 = r3 * -245
                r4 = r6 & r3
                r3 = r3 | r6
                int r4 = r4 + r3
                r3 = r2 ^ r30
                r2 = r2 & r30
                r2 = r2 | r3
                int r2 = ~r2
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                int r1 = r1 * 245
                r2 = r4 ^ r1
                r1 = r1 & r4
                r3 = 1
                int r1 = r1 << r3
                int r2 = r2 + r1
                int r1 = r2 << 13
                r3 = r2 & r1
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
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
                int r1 = f12122d
                r3 = r1 & 17
                r1 = r1 | 17
                int r3 = r3 + r1
                int r1 = r3 % 128
                f12124i = r1
                r1 = 2
                int r3 = r3 % r1
                if (r3 != 0) goto L_0x0913
                r1 = 41
                int r1 = r1 / r2
            L_0x0913:
                return r0
            L_0x0914:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x091b
                throw r1
            L_0x091b:
                throw r0
            L_0x091c:
                r0 = move-exception
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x0924
                throw r1
            L_0x0924:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oa.b.a(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(String str, int i6, Object[] objArr) {
            Object obj;
            if (str != null) {
                int i9 = $10 + 77;
                $11 = i9 % 128;
                if (i9 % 2 == 0) {
                    obj = str.toCharArray();
                    int i10 = 46 / 0;
                } else {
                    obj = str.toCharArray();
                }
            } else {
                obj = str;
            }
            hg hgVar = new hg();
            char[] b9 = hg.b(f12123e ^ -2999983094288759713L, (char[]) obj, i6);
            hgVar.f11805e = 4;
            while (true) {
                int i11 = hgVar.f11805e;
                if (i11 < b9.length) {
                    $11 = ($10 + 59) % 128;
                    int i12 = i11 - 4;
                    hgVar.f11804d = i12;
                    long j = (long) (b9[i11] ^ b9[i11 % 4]);
                    long j5 = (long) i12;
                    try {
                        Object[] objArr2 = new Object[3];
                        objArr2[2] = Long.valueOf(f12123e);
                        objArr2[1] = Long.valueOf(j5);
                        objArr2[0] = Long.valueOf(j);
                        Object c9 = jf.c(-797244403);
                        if (c9 == null) {
                            int i13 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 364;
                            byte b10 = (byte) 0;
                            byte b11 = (byte) b10;
                            String $$e = $$e(b10, b11, (byte) b11);
                            Class cls = Long.TYPE;
                            c9 = jf.c(24 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), i13, 14696483, false, $$e, new Class[]{cls, cls, cls});
                        }
                        b9[i11] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = hgVar;
                        objArr3[0] = hgVar;
                        Object c10 = jf.c(789480839);
                        if (c10 == null) {
                            Class<Object> cls2 = Object.class;
                            c10 = jf.c(23 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 61294), MotionEvent.axisFromString("") + 192, -6962775, false, "y", new Class[]{cls2, cls2});
                        }
                        ((Method) c10).invoke((Object) null, objArr3);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                } else {
                    String str2 = new String(b9, 4, b9.length - 4);
                    $10 = ($11 + 81) % 128;
                    objArr[0] = str2;
                    return;
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void g(byte r6, byte r7, short r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = $$a
                int r8 = r8 * 3
                int r8 = 3 - r8
                int r6 = r6 + 97
                int r7 = r7 * 3
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L_0x0015
                r3 = r0
                r4 = 0
                r0 = r8
                goto L_0x002e
            L_0x0015:
                r3 = 0
            L_0x0016:
                int r8 = r8 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L_0x0027
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L_0x0027:
                byte r3 = r0[r8]
                r5 = r8
                r8 = r6
                r6 = r3
                r3 = r0
                r0 = r5
            L_0x002e:
                int r6 = -r6
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L_0x0016
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oa.b.g(byte, byte, short, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{31, 8, Framer.STDIN_FRAME_PREFIX, 97};
            $$b = 112;
        }

        public static void init$1() {
            $$c = new byte[]{125, 110, 51, 100};
            $$d = 190;
        }

        public final oa d() {
            oa oaVar = new oa(this.f12127c, this.f12125a);
            int i6 = f12122d + 75;
            f12124i = i6 % 128;
            if (i6 % 2 != 0) {
                return oaVar;
            }
            throw null;
        }

        public final b e(String str, String str2) {
            f12122d = (f12124i + 111) % 128;
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f12127c.add(oc.e(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", this.f12126b));
                this.f12125a.add(oc.e(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", this.f12126b));
                f12122d = (f12124i + 17) % 128;
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        private b(byte b9) {
            this.f12127c = new ArrayList();
            this.f12125a = new ArrayList();
            this.f12126b = null;
        }
    }

    public oa(List<String> list, List<String> list2) {
        this.f12120d = or.e(list);
        this.f12121e = or.e(list2);
    }

    private long c(ra raVar, boolean z9) {
        qx qxVar;
        if (z9) {
            qxVar = new qx();
        } else {
            qxVar = raVar.c();
        }
        int size = this.f12120d.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 > 0) {
                qxVar.h(38);
            }
            qxVar.c(this.f12120d.get(i6));
            qxVar.h(61);
            qxVar.c(this.f12121e.get(i6));
        }
        if (!z9) {
            return 0;
        }
        long e9 = qxVar.e();
        qxVar.p();
        return e9;
    }

    public final og a() {
        return f12119c;
    }

    public final long b() {
        return c((ra) null, true);
    }

    public final void d(ra raVar) {
        c(raVar, false);
    }
}
