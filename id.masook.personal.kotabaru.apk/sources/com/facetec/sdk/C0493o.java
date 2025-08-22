package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.stetho.server.http.HttpStatus;
import java.lang.reflect.Method;

/* renamed from: com.facetec.sdk.o  reason: case insensitive filesystem */
public class C0493o {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static char[] f12111a = {25589, 25514, 25478, 25486, 25486, 25478, 25472, 25473, 25512, 25519, 25484, 25483, 25553, 25484, 25481, 25473, 25526, 25552, 25504, 25476, 25486, 25490, 25481, 25483, 25525, 25565, 25511, 25514, 25557, 25514, 25476, 25486, 25490, 25481, 25483, 25525, 25565, 25508, 25567, 25565, 25526, 25515, 25506, 25396, 25381, 25387, 25381, 25389, 25377, 25426, 25381, 25387, 25377, 25391, 25383, 25377, 25424, 25495, 25348, 25348, 25397, 25393, 25344, 25346, 25344, 25345, 25404, 25398, 25404, 25354, 25344, 25463, 25465, 25468, 25458, 25464, 25455, 25465, 25456, 25464, 25495, 25459, 25457, 25455, 25461, 25453, 25455, 25502, 25528, 25467, 25470, 25528, 25410, 25464, 25459, 25410, 25464, 25465, 25453, 25528, 25458, 25592, 25552, 25558, 25514, 25505, 25557, 25490, 25495, 25491, 25479, 25481, 25481, 25509, 25522, 25486, 25478, 25486, 25489, 25487, 25484, 25492, 25521, 25514, 25478, 25481, 25489, 25523, 25562, 25526, 25481, 25489, 25484, 25477, 25477, 25476, 25472, 25480, 25486, 25527, 25521, 25472, 25481, 25552, 25478, 25482, 25477, 25480, 25489, 25490, 25529, 25532, 25486, 25476, 25545, 25505, 25522, 25491, 25520, 25526, 25494, 25486, 25485, 25494, 25491, 25486, 25513, 25518, 25483, 25485, 25489, 25484, 25486, 25480, 25476, 25484, 25492, 25493, 25487, 25480, 25487, 25481, 25557, 25491, 25492, 25487, 25483, 25488, 25531, 25521, 25486, 25492, 25535, 25507, 25490, 25534, 25528, 25480, 25449, 25461, 25463, 25456, 25458, 25460, 25456, 25458, 25457, 25458, 25460, 25455, 25452, 25463, 25458, 25459, 25452, 25463};

    /* renamed from: b  reason: collision with root package name */
    private static int f12112b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static long f12113c = -3038160471302154401L;

    /* renamed from: d  reason: collision with root package name */
    private static int f12114d = 0;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r5, short r6, int r7) {
        /*
            int r7 = r7 * 4
            int r0 = 1 - r7
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r1 = $$a
            int r5 = r5 + 114
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L_0x0016
            r4 = r7
            r3 = 0
            goto L_0x0026
        L_0x0016:
            r3 = 0
        L_0x0017:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L_0x0022
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L_0x0022:
            byte r4 = r1[r6]
            int r3 = r3 + 1
        L_0x0026:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0493o.$$c(byte, short, int):java.lang.String");
    }

    static {
        init$0();
    }

    /* JADX WARNING: type inference failed for: r14v0 */
    /* JADX WARNING: type inference failed for: r14v3 */
    /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r14v1, types: [int, boolean] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] c(android.content.Context r18, int r19, int r20) {
        /*
            r0 = r18
            r1 = r20
            r2 = 5
            r3 = 13
            java.lang.String r4 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001"
            java.lang.String r5 = "픣槓ࢀ왍侷ㇲꙸ詊᮷趮牴繌ힽ?๲≍控ᖮ?陌㾽懴陲婛쮧"
            java.lang.String r6 = ""
            java.lang.String r7 = "핮覓폻఻프髲㕚餖횽ꆈ襞䴍⋦涉?ㄚ绪?ᅚ쫧薓攕ꤖڦ燋뤋ᵀ勋㷎ഋ셞껃䅒딀﫰喒镋礏㛿"
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9 = 4
            r10 = 2
            r11 = 3
            r12 = 0
            r13 = 1
            r14 = 0
            if (r0 != 0) goto L_0x0063
            java.lang.Object[] r0 = new java.lang.Object[r9]
            int[] r4 = new int[r13]
            r0[r14] = r4
            int[] r4 = new int[r13]
            r0[r10] = r4
            int[] r5 = new int[r13]
            r0[r11] = r5
            int[] r5 = (int[]) r5
            r5[r14] = r19
            int[] r4 = (int[]) r4
            r4[r14] = r19
            r0[r13] = r12
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r4 = r4.freeMemory()
            int r5 = (int) r4
            r4 = 558910043(0x21504a5b, float:7.057155E-19)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = 235306529(0xe067e21, float:1.6577504E-30)
            r5 = r5 | r4
            int r5 = r5 * -658
            r6 = 1365554535(0x5164b567, float:6.1393498E10)
            int r5 = r5 + r6
            r6 = 658(0x292, float:9.22E-43)
            r7 = 235287584(0xe063420, float:1.6541872E-30)
            r4 = r4 | r7
            int r1 = android.support.v4.media.session.h.k(r4, r6, r5, r1)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = r0[r14]
            int[] r2 = (int[]) r2
            r2[r14] = r1
            return r0
        L_0x0063:
            r15 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionGroup(r15)     // Catch:{ all -> 0x039e }
            java.lang.Object[] r3 = new java.lang.Object[r13]     // Catch:{ all -> 0x039e }
            f(r7, r9, r3)     // Catch:{ all -> 0x039e }
            r3 = r3[r14]     // Catch:{ all -> 0x039e }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x039e }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x039e }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x039e }
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r10)     // Catch:{ all -> 0x039e }
            java.lang.Object[] r3 = (java.lang.Object[]) r3     // Catch:{ all -> 0x039e }
            java.lang.String r9 = "宷赕偞爽寴鸛癣䭼៙툱∬쏞☱ꍹ뿒稷娫潚殛츚٣᭼⟙ȱ읒鏞嘱빲獾侊ꨀ樍"
            int r17 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x039e }
            int r2 = r17 >> 16
            java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ all -> 0x039e }
            f(r9, r2, r10)     // Catch:{ all -> 0x039e }
            r2 = r10[r14]     // Catch:{ all -> 0x039e }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x039e }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x039e }
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x03c4 }
            r9[r14] = r2     // Catch:{ all -> 0x03c4 }
            int r2 = android.text.TextUtils.indexOf(r6, r6, r14, r14)     // Catch:{ all -> 0x03c4 }
            java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x03c4 }
            f(r7, r2, r6)     // Catch:{ all -> 0x03c4 }
            r2 = r6[r14]     // Catch:{ all -> 0x03c4 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x03c4 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x03c4 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x03c4 }
            java.lang.Class[] r6 = new java.lang.Class[r13]     // Catch:{ all -> 0x03c4 }
            r6[r14] = r8     // Catch:{ all -> 0x03c4 }
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r6)     // Catch:{ all -> 0x03c4 }
            java.lang.Object r2 = r2.newInstance(r9)     // Catch:{ all -> 0x03c4 }
            r3[r14] = r2     // Catch:{ all -> 0x039e }
            r2 = 12
            r6 = 31
            int[] r2 = new int[]{r2, r6, r14, r14}     // Catch:{ all -> 0x039e }
            java.lang.String r6 = "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000"
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x039e }
            e(r2, r13, r6, r9)     // Catch:{ all -> 0x039e }
            r2 = r9[r14]     // Catch:{ all -> 0x039e }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x039e }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x039e }
            java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x03bb }
            r6[r14] = r2     // Catch:{ all -> 0x03bb }
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x03bb }
            byte r2 = (byte) r2     // Catch:{ all -> 0x03bb }
            int r2 = r2 + r13
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x03bb }
            f(r7, r2, r9)     // Catch:{ all -> 0x03bb }
            r2 = r9[r14]     // Catch:{ all -> 0x03bb }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x03bb }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x03bb }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x03bb }
            java.lang.Class[] r7 = new java.lang.Class[r13]     // Catch:{ all -> 0x03bb }
            r7[r14] = r8     // Catch:{ all -> 0x03bb }
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r7)     // Catch:{ all -> 0x03bb }
            java.lang.Object r2 = r2.newInstance(r6)     // Catch:{ all -> 0x03bb }
            r3[r13] = r2     // Catch:{ all -> 0x039e }
            int r2 = android.graphics.Color.argb(r14, r14, r14, r14)     // Catch:{ all -> 0x03b2 }
            java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x03b2 }
            f(r5, r2, r6)     // Catch:{ all -> 0x03b2 }
            r2 = r6[r14]     // Catch:{ all -> 0x03b2 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x03b2 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x03b2 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x03b2 }
            java.lang.String r6 = "鳲롩✥ޣ鲕ꬌő㻳킓啎苂ҕጌ饨훂碜伈ⵂ᫆검"
            long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x03b2 }
            int r7 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            int r7 = r7 + -1
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x03b2 }
            f(r6, r7, r9)     // Catch:{ all -> 0x03b2 }
            r6 = r9[r14]     // Catch:{ all -> 0x03b2 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x03b2 }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x03b2 }
            java.lang.reflect.Method r2 = r2.getMethod(r6, r12)     // Catch:{ all -> 0x03b2 }
            java.lang.Object r2 = r2.invoke(r0, r12)     // Catch:{ all -> 0x03b2 }
            r6 = 0
            float r7 = android.util.TypedValue.complexToFraction(r14, r6, r6)     // Catch:{ all -> 0x03a9 }
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            java.lang.Object[] r7 = new java.lang.Object[r13]     // Catch:{ all -> 0x03a9 }
            f(r5, r6, r7)     // Catch:{ all -> 0x03a9 }
            r5 = r7[r14]     // Catch:{ all -> 0x03a9 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x03a9 }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x03a9 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x03a9 }
            r6 = 14
            r7 = 43
            r9 = 98
            int[] r7 = new int[]{r7, r6, r9, r11}     // Catch:{ all -> 0x03a9 }
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x03a9 }
            e(r7, r13, r12, r9)     // Catch:{ all -> 0x03a9 }
            r7 = r9[r14]     // Catch:{ all -> 0x03a9 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x03a9 }
            java.lang.String r7 = r7.intern()     // Catch:{ all -> 0x03a9 }
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x03a9 }
            java.lang.Object r0 = r5.invoke(r0, r12)     // Catch:{ all -> 0x03a9 }
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x03a0 }
            r5 = 64
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x03a0 }
            r7[r13] = r5     // Catch:{ all -> 0x03a0 }
            r7[r14] = r0     // Catch:{ all -> 0x03a0 }
            java.lang.String r0 = "꧴붖巣ꦕ껸箇?⾇撹㆗᛹ャ䶑䫸垗ﲹ馄ﻻ்裇햕㋵ﾈ哶憓曳뎮붚髷构곲즆"
            int r5 = android.view.View.resolveSizeAndState(r14, r14, r14)     // Catch:{ all -> 0x03a0 }
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x03a0 }
            f(r0, r5, r9)     // Catch:{ all -> 0x03a0 }
            r0 = r9[r14]     // Catch:{ all -> 0x03a0 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x03a0 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x03a0 }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x03a0 }
            r5 = 57
            r9 = 124(0x7c, float:1.74E-43)
            int[] r5 = new int[]{r5, r6, r9, r14}     // Catch:{ all -> 0x03a0 }
            java.lang.String r6 = "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000"
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x03a0 }
            e(r5, r13, r6, r9)     // Catch:{ all -> 0x03a0 }
            r5 = r9[r14]     // Catch:{ all -> 0x03a0 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x03a0 }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x03a0 }
            r6 = 2
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x03a0 }
            r9[r14] = r8     // Catch:{ all -> 0x03a0 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x03a0 }
            r9[r13] = r6     // Catch:{ all -> 0x03a0 }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r9)     // Catch:{ all -> 0x03a0 }
            java.lang.Object r0 = r0.invoke(r2, r7)     // Catch:{ all -> 0x03a0 }
            r2 = 6
            r5 = 71
            r6 = 30
            r7 = 44
            int[] r2 = new int[]{r5, r6, r7, r2}     // Catch:{ all -> 0x039e }
            java.lang.Object[] r5 = new java.lang.Object[r13]     // Catch:{ all -> 0x039e }
            e(r2, r13, r12, r5)     // Catch:{ all -> 0x039e }
            r2 = r5[r14]     // Catch:{ all -> 0x039e }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x039e }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x039e }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x039e }
            java.lang.String r5 = "옕㹸Ｆ䦘왦ⴑ?烶詴愌赓쳪幰锋"
            int r6 = android.graphics.Color.red(r14)     // Catch:{ all -> 0x039e }
            java.lang.Object[] r7 = new java.lang.Object[r13]     // Catch:{ all -> 0x039e }
            f(r5, r6, r7)     // Catch:{ all -> 0x039e }
            r5 = r7[r14]     // Catch:{ all -> 0x039e }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x039e }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x039e }
            java.lang.reflect.Field r2 = r2.getField(r5)     // Catch:{ all -> 0x039e }
            java.lang.Object r0 = r2.get(r0)     // Catch:{ all -> 0x039e }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x039e }
            int r2 = r0.length     // Catch:{ all -> 0x039e }
            r5 = 0
        L_0x01ee:
            if (r5 >= r2) goto L_0x039e
            r6 = r0[r5]     // Catch:{ all -> 0x039e }
            r7 = 101(0x65, float:1.42E-43)
            r9 = 5
            int[] r7 = new int[]{r7, r9, r14, r11}     // Catch:{ all -> 0x039e }
            java.lang.String r9 = "\u0001\u0001\u0001\u0001\u0000"
            java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ all -> 0x039e }
            e(r7, r14, r9, r10)     // Catch:{ all -> 0x039e }
            r7 = r10[r14]     // Catch:{ all -> 0x039e }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x039e }
            java.lang.String r7 = r7.intern()     // Catch:{ all -> 0x039e }
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x0395 }
            r9[r14] = r7     // Catch:{ all -> 0x0395 }
            r7 = 37
            r10 = 106(0x6a, float:1.49E-43)
            int[] r15 = new int[]{r10, r7, r14, r11}     // Catch:{ all -> 0x0395 }
            java.lang.Object[] r7 = new java.lang.Object[r13]     // Catch:{ all -> 0x0395 }
            e(r15, r14, r4, r7)     // Catch:{ all -> 0x0395 }
            r7 = r7[r14]     // Catch:{ all -> 0x0395 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0395 }
            java.lang.String r7 = r7.intern()     // Catch:{ all -> 0x0395 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0395 }
            r15 = 11
            r10 = 143(0x8f, float:2.0E-43)
            int[] r10 = new int[]{r10, r15, r14, r14}     // Catch:{ all -> 0x0395 }
            java.lang.String r15 = "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000"
            java.lang.Object[] r11 = new java.lang.Object[r13]     // Catch:{ all -> 0x0395 }
            e(r10, r13, r15, r11)     // Catch:{ all -> 0x0395 }
            r10 = r11[r14]     // Catch:{ all -> 0x0395 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0395 }
            java.lang.String r10 = r10.intern()     // Catch:{ all -> 0x0395 }
            java.lang.Class[] r11 = new java.lang.Class[r13]     // Catch:{ all -> 0x0395 }
            r11[r14] = r8     // Catch:{ all -> 0x0395 }
            java.lang.reflect.Method r7 = r7.getMethod(r10, r11)     // Catch:{ all -> 0x0395 }
            java.lang.Object r7 = r7.invoke(r12, r9)     // Catch:{ all -> 0x0395 }
            java.io.ByteArrayInputStream r9 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x039e }
            r10 = 20
            r11 = 154(0x9a, float:2.16E-43)
            r15 = 28
            r12 = 3
            int[] r10 = new int[]{r11, r15, r12, r10}     // Catch:{ all -> 0x038c }
            java.lang.String r11 = "\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000"
            java.lang.Object[] r12 = new java.lang.Object[r13]     // Catch:{ all -> 0x038c }
            e(r10, r13, r11, r12)     // Catch:{ all -> 0x038c }
            r10 = r12[r14]     // Catch:{ all -> 0x038c }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x038c }
            java.lang.String r10 = r10.intern()     // Catch:{ all -> 0x038c }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x038c }
            r11 = 182(0xb6, float:2.55E-43)
            r12 = 2
            r15 = 11
            int[] r11 = new int[]{r11, r15, r14, r12}     // Catch:{ all -> 0x038c }
            java.lang.String r12 = "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"
            java.lang.Object[] r15 = new java.lang.Object[r13]     // Catch:{ all -> 0x038c }
            e(r11, r13, r12, r15)     // Catch:{ all -> 0x038c }
            r11 = r15[r14]     // Catch:{ all -> 0x038c }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x038c }
            java.lang.String r11 = r11.intern()     // Catch:{ all -> 0x038c }
            r12 = 0
            java.lang.reflect.Method r10 = r10.getMethod(r11, r12)     // Catch:{ all -> 0x038c }
            java.lang.Object r6 = r10.invoke(r6, r12)     // Catch:{ all -> 0x038c }
            byte[] r6 = (byte[]) r6     // Catch:{ all -> 0x038c }
            r9.<init>(r6)     // Catch:{ all -> 0x039e }
            java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x0383 }
            r6[r14] = r9     // Catch:{ all -> 0x0383 }
            r9 = 3
            r10 = 37
            r11 = 106(0x6a, float:1.49E-43)
            int[] r10 = new int[]{r11, r10, r14, r9}     // Catch:{ all -> 0x0383 }
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x0383 }
            e(r10, r14, r4, r9)     // Catch:{ all -> 0x0383 }
            r9 = r9[r14]     // Catch:{ all -> 0x0383 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0383 }
            java.lang.String r9 = r9.intern()     // Catch:{ all -> 0x0383 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0383 }
            java.lang.String r10 = "ҩ끞呟ꭲӎꌻ爱鈗䣛☫⸗鳪ᬻ稆䜸帶똑㓈Ⱥ"
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r14, r14)     // Catch:{ all -> 0x0383 }
            java.lang.Object[] r12 = new java.lang.Object[r13]     // Catch:{ all -> 0x0383 }
            f(r10, r11, r12)     // Catch:{ all -> 0x0383 }
            r10 = r12[r14]     // Catch:{ all -> 0x0383 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0383 }
            java.lang.String r10 = r10.intern()     // Catch:{ all -> 0x0383 }
            java.lang.Class[] r11 = new java.lang.Class[r13]     // Catch:{ all -> 0x0383 }
            java.lang.Class<java.io.InputStream> r12 = java.io.InputStream.class
            r11[r14] = r12     // Catch:{ all -> 0x0383 }
            java.lang.reflect.Method r9 = r9.getMethod(r10, r11)     // Catch:{ all -> 0x0383 }
            java.lang.Object r6 = r9.invoke(r7, r6)     // Catch:{ all -> 0x0383 }
            r7 = 2
            r9 = 0
        L_0x02cf:
            if (r9 >= r7) goto L_0x037d
            r7 = r3[r9]     // Catch:{ all -> 0x039e }
            java.lang.String r10 = "䮹贫鼧䯓鹊륑?ޗ퉘散폌♙ⅎㅴ꿀稅镄ﵥ篋칟줉襘㞌ț㴞啃菜噙煓忟ꩂꕄ굡⯍﹎"
            int r11 = android.view.KeyEvent.normalizeMetaState(r14)     // Catch:{ all -> 0x0374 }
            java.lang.Object[] r12 = new java.lang.Object[r13]     // Catch:{ all -> 0x0374 }
            f(r10, r11, r12)     // Catch:{ all -> 0x0374 }
            r10 = r12[r14]     // Catch:{ all -> 0x0374 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0374 }
            java.lang.String r10 = r10.intern()     // Catch:{ all -> 0x0374 }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x0374 }
            r11 = 193(0xc1, float:2.7E-43)
            r12 = 23
            r15 = 42
            r14 = 13
            int[] r11 = new int[]{r11, r12, r15, r14}     // Catch:{ all -> 0x0374 }
            java.lang.String r12 = "\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001"
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0374 }
            r15 = 0
            e(r11, r15, r12, r14)     // Catch:{ all -> 0x0374 }
            r11 = r14[r15]     // Catch:{ all -> 0x0374 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0374 }
            java.lang.String r11 = r11.intern()     // Catch:{ all -> 0x0374 }
            r12 = 0
            java.lang.reflect.Method r10 = r10.getMethod(r11, r12)     // Catch:{ all -> 0x0374 }
            java.lang.Object r10 = r10.invoke(r6, r12)     // Catch:{ all -> 0x0374 }
            boolean r7 = r7.equals(r10)     // Catch:{ all -> 0x039e }
            if (r7 == 0) goto L_0x036f
            r0 = r19 ^ 1
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x039e }
            int[] r2 = new int[r13]     // Catch:{ all -> 0x039e }
            r4 = 0
            r3[r4] = r2     // Catch:{ all -> 0x039e }
            int[] r2 = new int[r13]     // Catch:{ all -> 0x039e }
            r4 = 2
            r3[r4] = r2     // Catch:{ all -> 0x039e }
            int[] r4 = new int[r13]     // Catch:{ all -> 0x039e }
            r5 = 3
            r3[r5] = r4     // Catch:{ all -> 0x039e }
            int[] r4 = (int[]) r4     // Catch:{ all -> 0x039e }
            r5 = 0
            r4[r5] = r19     // Catch:{ all -> 0x039e }
            int[] r2 = (int[]) r2     // Catch:{ all -> 0x039e }
            r2[r5] = r0     // Catch:{ all -> 0x039e }
            r2 = 0
            r3[r13] = r2     // Catch:{ all -> 0x039e }
            int r0 = android.os.Process.myUid()     // Catch:{ all -> 0x039e }
            int r2 = ~r0     // Catch:{ all -> 0x039e }
            r4 = -697909720(0xffffffffd666be28, float:-6.3426097E13)
            r4 = r4 | r2
            int r4 = ~r4     // Catch:{ all -> 0x039e }
            r5 = 554238166(0x210900d6, float:4.641851E-19)
            r4 = r4 | r5
            r5 = 798850559(0x2f9d7dff, float:2.864766E-10)
            r0 = r0 | r5
            int r0 = ~r0     // Catch:{ all -> 0x039e }
            r4 = r4 | r0
            int r4 = r4 * -252
            r5 = -712814211(0xffffffffd583517d, float:-1.80482516E13)
            int r4 = r4 + r5
            r5 = -143671554(0xfffffffff76fbefe, float:-4.862628E33)
            r2 = r2 | r5
            int r2 = ~r2     // Catch:{ all -> 0x039e }
            r0 = r0 | r2
            int r0 = r0 * 252
            int r0 = r0 + r4
            int r0 = r0 + 16
            int r0 = r0 + r1
            r2 = 13
            int r4 = r0 << 13
            r0 = r0 ^ r4
            int r2 = r0 >>> 17
            r0 = r0 ^ r2
            r2 = 5
            int r4 = r0 << 5
            r0 = r0 ^ r4
            r2 = 0
            r4 = r3[r2]     // Catch:{ all -> 0x039e }
            int[] r4 = (int[]) r4     // Catch:{ all -> 0x039e }
            r4[r2] = r0     // Catch:{ all -> 0x039e }
            return r3
        L_0x036f:
            int r9 = r9 + r13
            r7 = 2
            r14 = 0
            goto L_0x02cf
        L_0x0374:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x037c
            throw r2     // Catch:{ all -> 0x039e }
        L_0x037c:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x037d:
            int r5 = r5 + r13
            r11 = 3
            r12 = 0
            r14 = 0
            goto L_0x01ee
        L_0x0383:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x038b
            throw r2     // Catch:{ all -> 0x039e }
        L_0x038b:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x038c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x0394
            throw r2     // Catch:{ all -> 0x039e }
        L_0x0394:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x0395:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x039d
            throw r2     // Catch:{ all -> 0x039e }
        L_0x039d:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x039e:
            r2 = 4
            goto L_0x03cd
        L_0x03a0:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x03a8
            throw r2     // Catch:{ all -> 0x039e }
        L_0x03a8:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x03a9:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x03b1
            throw r2     // Catch:{ all -> 0x039e }
        L_0x03b1:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x03b2:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x03ba
            throw r2     // Catch:{ all -> 0x039e }
        L_0x03ba:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x03bb:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x03c3
            throw r2     // Catch:{ all -> 0x039e }
        L_0x03c3:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x03c4:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x039e }
            if (r2 == 0) goto L_0x03cc
            throw r2     // Catch:{ all -> 0x039e }
        L_0x03cc:
            throw r0     // Catch:{ all -> 0x039e }
        L_0x03cd:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            int[] r2 = new int[r13]
            r3 = 0
            r0[r3] = r2
            int[] r2 = new int[r13]
            r4 = 2
            r0[r4] = r2
            int[] r4 = new int[r13]
            r5 = 3
            r0[r5] = r4
            int[] r4 = (int[]) r4
            r4[r3] = r19
            int[] r2 = (int[]) r2
            r2[r3] = r19
            r2 = 0
            r0[r13] = r2
            int r2 = android.os.Process.myPid()
            int r3 = ~r2
            r4 = -538095352(0xffffffffdfed5108, float:-3.4200916E19)
            r4 = r4 | r3
            int r4 = ~r4
            r4 = r4 | 8225(0x2021, float:1.1526E-41)
            r5 = 814993374(0x3093cfde, float:1.0754737E-9)
            r3 = r3 | r5
            int r3 = ~r3
            r3 = r3 | r4
            int r3 = r3 * -397
            r4 = -1204509331(0xffffffffb834a56d, float:-4.306941E-5)
            int r3 = r3 + r4
            r4 = 276914473(0x10816129, float:5.103123E-29)
            r2 = r2 | r4
            r4 = 397(0x18d, float:5.56E-43)
            int r1 = android.support.v4.media.session.h.k(r2, r4, r3, r1)
            r2 = 13
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            r2 = 5
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 0
            r3 = r0[r2]
            int[] r3 = (int[]) r3
            r3[r2] = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0493o.c(android.content.Context, int, int):java.lang.Object[]");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0016, code lost:
        if (r2 != null) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001d, code lost:
        if (r2 != null) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(java.lang.Throwable r7) {
        /*
            r0 = 1
            r1 = 0
            int r2 = f12112b
            int r2 = r2 + 123
            int r3 = r2 % 128
            f12114d = r3
            int r2 = r2 % 2
            r3 = 0
            if (r2 == 0) goto L_0x0019
            java.lang.String r2 = com.facetec.sdk.bh.a((android.content.Context) r3)
            r4 = 14
            int r4 = r4 / r1
            if (r2 == 0) goto L_0x005e
            goto L_0x001f
        L_0x0019:
            java.lang.String r2 = com.facetec.sdk.bh.a((android.content.Context) r3)
            if (r2 == 0) goto L_0x005e
        L_0x001f:
            r4 = 12
            int[] r4 = new int[]{r1, r4, r1, r1}
            java.lang.Object[] r5 = new java.lang.Object[r0]
            java.lang.String r6 = "\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000"
            e(r4, r0, r6, r5)
            r4 = r5[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            boolean r2 = r2.startsWith(r4)
            if (r2 == 0) goto L_0x005e
            int r2 = f12112b
            int r2 = r2 + 13
            int r2 = r2 % 128
            f12114d = r2
            int r2 = r2 + 41
            int r4 = r2 % 128
            f12112b = r4
            int r2 = r2 % 2
            if (r2 == 0) goto L_0x005a
            java.lang.reflect.Method r2 = d()
            if (r2 == 0) goto L_0x005e
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x005e }
            r0[r1] = r7     // Catch:{ Exception -> 0x005e }
            r2.invoke(r3, r0)     // Catch:{ Exception -> 0x005e }
            goto L_0x005e
        L_0x005a:
            d()
            throw r3
        L_0x005e:
            android.util.Log.getStackTraceString(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0493o.d(java.lang.Throwable):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x024e, code lost:
        throw null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void e(int[] r24, boolean r25, java.lang.String r26, java.lang.Object[] r27) {
        /*
            r0 = r26
            r1 = 2
            r2 = 0
            r3 = 1
            int r4 = $10
            int r4 = r4 + 77
            int r5 = r4 % 128
            $11 = r5
            int r4 = r4 % r1
            if (r4 == 0) goto L_0x024d
            if (r0 == 0) goto L_0x001e
            int r5 = r5 + 85
            int r5 = r5 % 128
            $10 = r5
            java.lang.String r4 = "ISO-8859-1"
            byte[] r0 = r0.getBytes(r4)
        L_0x001e:
            byte[] r0 = (byte[]) r0
            com.facetec.sdk.hd r4 = new com.facetec.sdk.hd
            r4.<init>()
            r5 = r24[r2]
            r7 = r24[r3]
            r8 = r24[r1]
            r9 = 3
            r9 = r24[r9]
            char[] r10 = f12111a
            r11 = 0
            if (r10 == 0) goto L_0x00a2
            int r13 = r10.length
            char[] r14 = new char[r13]
            r15 = 0
        L_0x0038:
            if (r15 >= r13) goto L_0x00a1
            char r16 = r10[r15]
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0085 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0085 }
            r1[r2] = r16     // Catch:{ all -> 0x0085 }
            r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0085 }
            if (r16 != 0) goto L_0x0088
            long r17 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0085 }
            int r16 = (r17 > r11 ? 1 : (r17 == r11 ? 0 : -1))
            int r17 = 32 - r16
            int r16 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0085 }
            int r11 = r16 >> 16
            int r11 = 16304 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0085 }
            int r12 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0085 }
            int r12 = r12 >> 16
            int r12 = r12 + 1100
            byte r6 = (byte) r2     // Catch:{ all -> 0x0085 }
            byte r2 = (byte) r6     // Catch:{ all -> 0x0085 }
            byte r3 = (byte) r2     // Catch:{ all -> 0x0085 }
            java.lang.String r22 = $$c(r6, r2, r3)     // Catch:{ all -> 0x0085 }
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0085 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0085 }
            r6 = 0
            r3[r6] = r2     // Catch:{ all -> 0x0085 }
            r20 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r21 = 0
            r18 = r11
            r19 = r12
            r23 = r3
            java.lang.Object r16 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0085 }
            goto L_0x0088
        L_0x0085:
            r0 = move-exception
            goto L_0x01cf
        L_0x0088:
            r2 = r16
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0085 }
            r3 = 0
            java.lang.Object r1 = r2.invoke(r3, r1)     // Catch:{ all -> 0x0085 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0085 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0085 }
            r14[r15] = r1
            r1 = 1
            int r15 = r15 + r1
            r1 = 2
            r2 = 0
            r3 = 1
            r11 = 0
            goto L_0x0038
        L_0x00a1:
            r10 = r14
        L_0x00a2:
            char[] r1 = new char[r7]
            r2 = 0
            java.lang.System.arraycopy(r10, r5, r1, r2, r7)
            if (r0 == 0) goto L_0x01d8
            char[] r3 = new char[r7]
            r4.f11799a = r2
            r2 = 0
        L_0x00af:
            int r5 = r4.f11799a
            if (r5 >= r7) goto L_0x01d7
            byte r6 = r0[r5]
            r10 = 48
            java.lang.String r11 = ""
            r12 = 1
            if (r6 != r12) goto L_0x0116
            char r6 = r1[r5]
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0085 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0085 }
            r14[r12] = r2     // Catch:{ all -> 0x0085 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0085 }
            r6 = 0
            r14[r6] = r2     // Catch:{ all -> 0x0085 }
            r2 = 1156791717(0x44f33da5, float:1945.9264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0085 }
            if (r2 != 0) goto L_0x0106
            int r2 = android.view.View.combineMeasuredStates(r6, r6)     // Catch:{ all -> 0x0085 }
            int r17 = 24 - r2
            int r2 = android.text.TextUtils.indexOf(r11, r10, r6)     // Catch:{ all -> 0x0085 }
            int r2 = -1 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x0085 }
            int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0085 }
            int r6 = r6 >> 16
            int r19 = r6 + 48
            java.lang.String r22 = "s"
            r6 = 2
            java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x0085 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0085 }
            r12 = 0
            r10[r12] = r6     // Catch:{ all -> 0x0085 }
            r12 = 1
            r10[r12] = r6     // Catch:{ all -> 0x0085 }
            r20 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r21 = 0
            r18 = r2
            r23 = r10
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0085 }
        L_0x0106:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0085 }
            r6 = 0
            java.lang.Object r2 = r2.invoke(r6, r14)     // Catch:{ all -> 0x0085 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0085 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0085 }
            r3[r5] = r2
            goto L_0x0170
        L_0x0116:
            char r6 = r1[r5]
            r12 = 2
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0085 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0085 }
            r12 = 1
            r13[r12] = r2     // Catch:{ all -> 0x0085 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0085 }
            r6 = 0
            r13[r6] = r2     // Catch:{ all -> 0x0085 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0085 }
            if (r2 != 0) goto L_0x0161
            int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0085 }
            int r2 = r2 >> 8
            int r17 = r2 + 24
            r2 = 0
            int r6 = android.text.TextUtils.lastIndexOf(r11, r10, r2, r2)     // Catch:{ all -> 0x0085 }
            r12 = 1
            int r6 = r6 + r12
            char r6 = (char) r6     // Catch:{ all -> 0x0085 }
            int r12 = android.text.TextUtils.indexOf(r11, r11, r2)     // Catch:{ all -> 0x0085 }
            int r19 = 48 - r12
            java.lang.String r22 = "q"
            r10 = 2
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0085 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0085 }
            r12[r2] = r10     // Catch:{ all -> 0x0085 }
            r2 = 1
            r12[r2] = r10     // Catch:{ all -> 0x0085 }
            r20 = 196969229(0xbbd830d, float:7.2997335E-32)
            r21 = 0
            r18 = r6
            r23 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0085 }
        L_0x0161:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0085 }
            r6 = 0
            java.lang.Object r2 = r2.invoke(r6, r13)     // Catch:{ all -> 0x0085 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0085 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0085 }
            r3[r5] = r2
        L_0x0170:
            int r2 = r4.f11799a
            char r2 = r3[r2]
            r5 = 2
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0085 }
            r5 = 1
            r6[r5] = r4     // Catch:{ all -> 0x0085 }
            r5 = 0
            r6[r5] = r4     // Catch:{ all -> 0x0085 }
            r10 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0085 }
            if (r10 != 0) goto L_0x01c5
            int r10 = android.text.TextUtils.getOffsetBefore(r11, r5)     // Catch:{ all -> 0x0085 }
            int r17 = r10 + 24
            int r10 = android.text.TextUtils.indexOf(r11, r11, r5)     // Catch:{ all -> 0x0085 }
            char r10 = (char) r10     // Catch:{ all -> 0x0085 }
            long r11 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)     // Catch:{ all -> 0x0085 }
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = r15 + 618
            byte[] r12 = $$a     // Catch:{ all -> 0x0085 }
            byte r12 = r12[r5]     // Catch:{ all -> 0x0085 }
            r5 = 1
            int r12 = r12 + r5
            byte r5 = (byte) r12     // Catch:{ all -> 0x0085 }
            int r12 = r5 + -5
            byte r12 = (byte) r12     // Catch:{ all -> 0x0085 }
            byte r15 = (byte) r12     // Catch:{ all -> 0x0085 }
            java.lang.String r22 = $$c(r5, r12, r15)     // Catch:{ all -> 0x0085 }
            r5 = 2
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0085 }
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            r15 = 0
            r12[r15] = r5     // Catch:{ all -> 0x0085 }
            r15 = 1
            r12[r15] = r5     // Catch:{ all -> 0x0085 }
            r20 = 1187926963(0x46ce53b3, float:26409.85)
            r21 = 0
            r18 = r10
            r19 = r11
            r23 = r12
            java.lang.Object r10 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0085 }
            goto L_0x01c7
        L_0x01c5:
            r13 = 0
        L_0x01c7:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0085 }
            r5 = 0
            r10.invoke(r5, r6)     // Catch:{ all -> 0x0085 }
            goto L_0x00af
        L_0x01cf:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01d6
            throw r1
        L_0x01d6:
            throw r0
        L_0x01d7:
            r1 = r3
        L_0x01d8:
            if (r9 <= 0) goto L_0x01e9
            char[] r0 = new char[r7]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r7)
            int r3 = r7 - r9
            java.lang.System.arraycopy(r0, r2, r1, r3, r9)
            java.lang.System.arraycopy(r0, r9, r1, r2, r3)
            goto L_0x01ea
        L_0x01e9:
            r2 = 0
        L_0x01ea:
            if (r25 == 0) goto L_0x0217
            int r0 = $11
            int r3 = r0 + 97
            int r3 = r3 % 128
            $10 = r3
            char[] r3 = new char[r7]
            r4.f11799a = r2
            int r0 = r0 + 67
            int r0 = r0 % 128
            $10 = r0
        L_0x01fe:
            int r0 = r4.f11799a
            if (r0 >= r7) goto L_0x0216
            int r2 = $10
            int r2 = r2 + 37
            int r2 = r2 % 128
            $11 = r2
            int r2 = r7 - r0
            r5 = 1
            int r2 = r2 - r5
            char r2 = r1[r2]
            r3[r0] = r2
            int r0 = r0 + r5
            r4.f11799a = r0
            goto L_0x01fe
        L_0x0216:
            r1 = r3
        L_0x0217:
            if (r8 <= 0) goto L_0x0244
            r0 = 0
        L_0x021a:
            r4.f11799a = r0
            int r0 = r4.f11799a
            if (r0 >= r7) goto L_0x0244
            int r2 = $10
            int r2 = r2 + 7
            int r3 = r2 % 128
            $11 = r3
            r3 = 2
            int r2 = r2 % r3
            if (r2 != 0) goto L_0x0238
            char r2 = r1[r0]
            r3 = 4
            r3 = r24[r3]
            int r2 = r2 - r3
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 0
            int r0 = r0 / r2
            goto L_0x021a
        L_0x0238:
            char r2 = r1[r0]
            r3 = 2
            r5 = r24[r3]
            int r2 = r2 - r5
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x021a
        L_0x0244:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r27[r1] = r0
            return
        L_0x024d:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0493o.e(int[], boolean, java.lang.String, java.lang.Object[]):void");
    }

    private static void f(String str, int i6, Object[] objArr) {
        Object obj;
        if (str != null) {
            int i9 = $10 + 9;
            $11 = i9 % 128;
            if (i9 % 2 != 0) {
                obj = str.toCharArray();
            } else {
                str.toCharArray();
                throw null;
            }
        } else {
            obj = str;
        }
        hg hgVar = new hg();
        char[] b9 = hg.b(f12113c ^ -2999983094288759713L, (char[]) obj, i6);
        hgVar.f11805e = 4;
        while (true) {
            int i10 = hgVar.f11805e;
            if (i10 < b9.length) {
                $11 = ($10 + 19) % 128;
                int i11 = i10 - 4;
                hgVar.f11804d = i11;
                long j = (long) (b9[i10] ^ b9[i10 % 4]);
                long j5 = (long) i11;
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = Long.valueOf(f12113c);
                    objArr2[1] = Long.valueOf(j5);
                    objArr2[0] = Long.valueOf(j);
                    Object c9 = jf.c(-797244403);
                    if (c9 == null) {
                        int i12 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 23;
                        byte length = (byte) $$a.length;
                        byte b10 = (byte) (length - 4);
                        String $$c = $$c(length, b10, (byte) b10);
                        Class cls = Long.TYPE;
                        c9 = jf.c(i12, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.lastIndexOf("", '0') + 365, 14696483, false, $$c, new Class[]{cls, cls, cls});
                    }
                    b9[i10] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = hgVar;
                    objArr3[0] = hgVar;
                    Object c10 = jf.c(789480839);
                    if (c10 == null) {
                        Class<Object> cls2 = Object.class;
                        c10 = jf.c(21 - ImageFormat.getBitsPerPixel(0), (char) (61295 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))), View.getDefaultSize(0, 0) + 191, -6962775, false, "y", new Class[]{cls2, cls2});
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
                objArr[0] = new String(b9, 4, b9.length - 4);
                return;
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{4, -51, 84, 16};
        $$b = 33;
    }

    private static Method d() {
        Method method;
        int i6 = f12114d + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
        f12112b = i6 % 128;
        Class<Throwable> cls = Throwable.class;
        if (i6 % 2 == 0) {
            try {
                Object[] objArr = new Object[1];
                f("騉?ᕌ驪졏㌡?홪葒札易ɡ灌ꬵ㈔繠ⱃἿ﹎ꩨ顎䌨訒呉뜨噎削Rשּׂ蹡ﱌ⼵긔褐ꡃ錿", Color.red(1), objArr);
                Class<?> cls2 = Class.forName(((String) objArr[0]).intern());
                Object[] objArr2 = new Object[1];
                f("堋﹮Ȓ딂塧⑵豇ᑳꄍ灷ひ쁿唇뱽摬", ViewConfiguration.getEdgeSlop(), objArr2);
                String intern = ((String) objArr2[0]).intern();
                Class[] clsArr = new Class[0];
                clsArr[1] = cls;
                method = cls2.getMethod(intern, clsArr);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                return null;
            }
        } else {
            Object[] objArr3 = new Object[1];
            f("騉?ᕌ驪졏㌡?홪葒札易ɡ灌ꬵ㈔繠ⱃἿ﹎ꩨ顎䌨訒呉뜨噎削Rשּׂ蹡ﱌ⼵긔褐ꡃ錿", Color.red(0), objArr3);
            Class<?> cls3 = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            f("堋﹮Ȓ딂塧⑵豇ᑳꄍ灷ひ쁿唇뱽摬", ViewConfiguration.getEdgeSlop() >> 16, objArr4);
            method = cls3.getMethod(((String) objArr4[0]).intern(), new Class[]{cls});
        }
        f12114d = (f12112b + 63) % 128;
        return method;
    }
}
