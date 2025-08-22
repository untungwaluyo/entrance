package com.google.android.gms.internal.measurement;

import A1.c;
import Q2.e;
import android.support.v4.media.session.i;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

public final class B2 implements I2 {
    public static final int[] j = new int[0];

    /* renamed from: k  reason: collision with root package name */
    public static final Unsafe f13198k = R2.q();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f13199a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f13200b;

    /* renamed from: c  reason: collision with root package name */
    public final int f13201c;

    /* renamed from: d  reason: collision with root package name */
    public final int f13202d;

    /* renamed from: e  reason: collision with root package name */
    public final S1 f13203e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f13204f;

    /* renamed from: g  reason: collision with root package name */
    public final int f13205g;

    /* renamed from: h  reason: collision with root package name */
    public final int f13206h;

    /* renamed from: i  reason: collision with root package name */
    public final C0545f2 f13207i;

    public B2(int[] iArr, Object[] objArr, int i6, int i9, S1 s12, int[] iArr2, int i10, int i11, C0545f2 f2Var, C0545f2 f2Var2) {
        this.f13199a = iArr;
        this.f13200b = objArr;
        this.f13201c = i6;
        this.f13202d = i9;
        this.f13204f = iArr2;
        this.f13205g = i10;
        this.f13206h = i11;
        this.f13207i = f2Var;
        this.f13203e = s12;
    }

    public static int F(int i6) {
        return (i6 >>> 20) & 255;
    }

    public static boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C0555h2) {
            return ((C0555h2) obj).e();
        }
        return true;
    }

    public static int k(long j5, Object obj) {
        return ((Integer) R2.o(j5, obj)).intValue();
    }

    public static long l(long j5, Object obj) {
        return ((Long) R2.o(j5, obj)).longValue();
    }

    public static final int s(byte[] bArr, int i6, int i9, U2 u22, Class cls, V1 v12) {
        int i10;
        boolean z9;
        U2 u23 = U2.STRING;
        switch (u22.ordinal()) {
            case 0:
                i10 = i6 + 8;
                v12.f13361c = Double.valueOf(Double.longBitsToDouble(e.K(bArr, i6)));
                break;
            case 1:
                i10 = i6 + 4;
                v12.f13361c = Float.valueOf(Float.intBitsToFloat(e.J(bArr, i6)));
                break;
            case 2:
            case 3:
                int I5 = e.I(bArr, i6, v12);
                v12.f13361c = Long.valueOf(v12.f13360b);
                return I5;
            case 4:
            case 12:
            case 13:
                int F4 = e.F(bArr, i6, v12);
                v12.f13361c = Integer.valueOf(v12.f13359a);
                return F4;
            case 5:
            case 15:
                i10 = i6 + 8;
                v12.f13361c = Long.valueOf(e.K(bArr, i6));
                break;
            case 6:
            case 14:
                i10 = i6 + 4;
                v12.f13361c = Integer.valueOf(e.J(bArr, i6));
                break;
            case 7:
                int I9 = e.I(bArr, i6, v12);
                if (v12.f13360b != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                v12.f13361c = Boolean.valueOf(z9);
                return I9;
            case 8:
                return e.L(bArr, i6, v12);
            case 10:
                I2 b9 = F2.f13236c.b(cls);
                C0555h2 a3 = b9.a();
                int O9 = e.O(a3, b9, bArr, i6, i9, v12);
                b9.b(a3);
                v12.f13361c = a3;
                return O9;
            case 11:
                return e.M(bArr, i6, v12);
            case 16:
                int F9 = e.F(bArr, i6, v12);
                v12.f13361c = Integer.valueOf(i.C(v12.f13359a));
                return F9;
            case 17:
                int I10 = e.I(bArr, i6, v12);
                v12.f13361c = Long.valueOf(i.D(v12.f13360b));
                return I10;
            default:
                throw new RuntimeException("unsupported field type.");
        }
        return i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:122:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x027f  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0282  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.B2 u(com.google.android.gms.internal.measurement.H2 r33, com.google.android.gms.internal.measurement.C0545f2 r34, com.google.android.gms.internal.measurement.C0545f2 r35) {
        /*
            r0 = r33
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.H2
            if (r1 == 0) goto L_0x03ff
            java.lang.String r1 = r33.c()
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r6) goto L_0x0023
            r4 = 1
        L_0x0019:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x0024
            r4 = r7
            goto L_0x0019
        L_0x0023:
            r7 = 1
        L_0x0024:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x0043
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0030:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x0040
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L_0x0030
        L_0x0040:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L_0x0043:
            if (r7 != 0) goto L_0x0052
            int[] r7 = j
            r15 = r7
            r7 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            goto L_0x0166
        L_0x0052:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x0071
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x005e:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x006e
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L_0x005e
        L_0x006e:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L_0x0071:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x0090
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x007d:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L_0x008d
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x007d
        L_0x008d:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L_0x0090:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L_0x00af
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x009c:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L_0x00ac
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x009c
        L_0x00ac:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00af:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L_0x00ce
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00bb:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L_0x00cb
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00bb
        L_0x00cb:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00ce:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L_0x00ed
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00da:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L_0x00ea
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00da
        L_0x00ea:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00ed:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L_0x010c
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00f9:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L_0x0109
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00f9
        L_0x0109:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x010c:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L_0x012d
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0118:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L_0x0129
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0118
        L_0x0129:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x012d:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L_0x0150
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x0139:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r6) goto L_0x014b
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x0139
        L_0x014b:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x0150:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int r16 = r4 + r4
            int r16 = r16 + r7
            int[] r7 = new int[r13]
            r13 = r9
            r9 = r16
            r16 = r14
            r14 = r10
            r32 = r7
            r7 = r4
            r4 = r15
            r15 = r32
        L_0x0166:
            sun.misc.Unsafe r10 = f13198k
            java.lang.Object[] r17 = r33.d()
            com.google.android.gms.internal.measurement.S1 r18 = r33.a()
            java.lang.Class r3 = r18.getClass()
            int r18 = r16 + r12
            int r12 = r11 + r11
            int r11 = r11 * 3
            int[] r11 = new int[r11]
            java.lang.Object[] r12 = new java.lang.Object[r12]
            r22 = r16
            r23 = r18
            r20 = 0
            r21 = 0
        L_0x0186:
            if (r4 >= r2) goto L_0x03e4
            int r24 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x01ae
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r8 = r24
            r24 = 13
        L_0x0196:
            int r25 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r6) goto L_0x01a8
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r24
            r4 = r4 | r8
            int r24 = r24 + 13
            r8 = r25
            goto L_0x0196
        L_0x01a8:
            int r8 = r8 << r24
            r4 = r4 | r8
            r8 = r25
            goto L_0x01b0
        L_0x01ae:
            r8 = r24
        L_0x01b0:
            int r24 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r6) goto L_0x01d6
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r5 = r24
            r24 = 13
        L_0x01be:
            int r26 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r6) goto L_0x01d0
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r24
            r8 = r8 | r5
            int r24 = r24 + 13
            r5 = r26
            goto L_0x01be
        L_0x01d0:
            int r5 = r5 << r24
            r8 = r8 | r5
            r5 = r26
            goto L_0x01d8
        L_0x01d6:
            r5 = r24
        L_0x01d8:
            r6 = r8 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x01e2
            int r6 = r20 + 1
            r15[r20] = r21
            r20 = r6
        L_0x01e2:
            r6 = r8 & 255(0xff, float:3.57E-43)
            r0 = r8 & 2048(0x800, float:2.87E-42)
            r26 = r2
            r2 = 51
            if (r6 < r2) goto L_0x029e
            int r2 = r5 + 1
            char r5 = r1.charAt(r5)
            r27 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r2) goto L_0x0220
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r30 = 13
            r32 = r27
            r27 = r5
            r5 = r32
        L_0x0203:
            int r31 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r2) goto L_0x0219
            r2 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r30
            r27 = r27 | r2
            int r30 = r30 + 13
            r5 = r31
            r2 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0203
        L_0x0219:
            int r2 = r5 << r30
            r5 = r27 | r2
            r2 = r31
            goto L_0x0222
        L_0x0220:
            r2 = r27
        L_0x0222:
            r27 = r2
            int r2 = r6 + -51
            r30 = r14
            r14 = 9
            if (r2 == r14) goto L_0x0230
            r14 = 17
            if (r2 != r14) goto L_0x0232
        L_0x0230:
            r14 = 1
            goto L_0x0250
        L_0x0232:
            r14 = 12
            if (r2 != r14) goto L_0x025d
            int r2 = r33.b()
            r14 = 1
            if (r2 == r14) goto L_0x0242
            if (r0 == 0) goto L_0x0240
            goto L_0x0242
        L_0x0240:
            r0 = 0
            goto L_0x025d
        L_0x0242:
            int r2 = r9 + 1
            int r25 = r21 / 3
            int r25 = r25 + r25
            int r25 = r25 + 1
            r9 = r17[r9]
            r12[r25] = r9
        L_0x024e:
            r9 = r2
            goto L_0x025d
        L_0x0250:
            int r2 = r9 + 1
            int r25 = r21 / 3
            int r25 = r25 + r25
            int r28 = r25 + 1
            r9 = r17[r9]
            r12[r28] = r9
            goto L_0x024e
        L_0x025d:
            int r5 = r5 + r5
            r2 = r17[r5]
            boolean r14 = r2 instanceof java.lang.reflect.Field
            if (r14 == 0) goto L_0x0269
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
        L_0x0266:
            r31 = r13
            goto L_0x0272
        L_0x0269:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.reflect.Field r2 = v(r3, r2)
            r17[r5] = r2
            goto L_0x0266
        L_0x0272:
            long r13 = r10.objectFieldOffset(r2)
            int r2 = (int) r13
            int r5 = r5 + 1
            r13 = r17[r5]
            boolean r14 = r13 instanceof java.lang.reflect.Field
            if (r14 == 0) goto L_0x0282
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
            goto L_0x028a
        L_0x0282:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = v(r3, r13)
            r17[r5] = r13
        L_0x028a:
            long r13 = r10.objectFieldOffset(r13)
            int r5 = (int) r13
            r29 = r0
            r25 = r1
            r28 = r4
            r14 = r5
            r4 = r27
            r0 = 55296(0xd800, float:7.7486E-41)
            r5 = 0
            goto L_0x03a8
        L_0x029e:
            r31 = r13
            r30 = r14
            int r2 = r9 + 1
            r13 = r17[r9]
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = v(r3, r13)
            r14 = 9
            if (r6 == r14) goto L_0x02b4
            r14 = 17
            if (r6 != r14) goto L_0x02b9
        L_0x02b4:
            r28 = r4
            r4 = 1
            goto L_0x0323
        L_0x02b9:
            r14 = 27
            if (r6 == r14) goto L_0x0315
            r14 = 49
            if (r6 != r14) goto L_0x02c7
            int r9 = r9 + 2
            r28 = r4
            r4 = 1
            goto L_0x031a
        L_0x02c7:
            r14 = 12
            if (r6 == r14) goto L_0x02fb
            r14 = 30
            if (r6 == r14) goto L_0x02fb
            r14 = 44
            if (r6 != r14) goto L_0x02d4
            goto L_0x02fb
        L_0x02d4:
            r14 = 50
            if (r6 != r14) goto L_0x02f2
            int r14 = r9 + 2
            int r28 = r22 + 1
            r15[r22] = r21
            int r22 = r21 / 3
            r2 = r17[r2]
            int r22 = r22 + r22
            r12[r22] = r2
            if (r0 == 0) goto L_0x02f6
            int r22 = r22 + 1
            int r2 = r9 + 3
            r9 = r17[r14]
            r12[r22] = r9
            r22 = r28
        L_0x02f2:
            r28 = r4
            r4 = 1
            goto L_0x032d
        L_0x02f6:
            r2 = r14
            r22 = r28
            r0 = 0
            goto L_0x02f2
        L_0x02fb:
            int r14 = r33.b()
            r28 = r4
            r4 = 1
            if (r14 == r4) goto L_0x0309
            if (r0 == 0) goto L_0x0307
            goto L_0x0309
        L_0x0307:
            r0 = 0
            goto L_0x032d
        L_0x0309:
            int r9 = r9 + 2
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r4
            r2 = r17[r2]
            r12[r14] = r2
        L_0x0313:
            r2 = r9
            goto L_0x032d
        L_0x0315:
            r28 = r4
            r4 = 1
            int r9 = r9 + 2
        L_0x031a:
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r4
            r2 = r17[r2]
            r12[r14] = r2
            goto L_0x0313
        L_0x0323:
            int r9 = r21 / 3
            int r9 = r9 + r9
            int r9 = r9 + r4
            java.lang.Class r14 = r13.getType()
            r12[r9] = r14
        L_0x032d:
            long r13 = r10.objectFieldOffset(r13)
            int r9 = (int) r13
            r13 = r8 & 4096(0x1000, float:5.74E-42)
            r14 = 1048575(0xfffff, float:1.469367E-39)
            if (r13 == 0) goto L_0x038b
            r13 = 17
            if (r6 > r13) goto L_0x038b
            int r13 = r5 + 1
            char r5 = r1.charAt(r5)
            r14 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r14) goto L_0x0363
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r24 = 13
        L_0x034c:
            int r25 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r14) goto L_0x035e
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r24
            r5 = r5 | r13
            int r24 = r24 + 13
            r13 = r25
            goto L_0x034c
        L_0x035e:
            int r13 = r13 << r24
            r5 = r5 | r13
            r13 = r25
        L_0x0363:
            int r24 = r7 + r7
            int r25 = r5 / 32
            int r25 = r25 + r24
            r4 = r17[r25]
            boolean r14 = r4 instanceof java.lang.reflect.Field
            if (r14 == 0) goto L_0x0376
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
        L_0x0371:
            r29 = r0
            r25 = r1
            goto L_0x037f
        L_0x0376:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.reflect.Field r4 = v(r3, r4)
            r17[r25] = r4
            goto L_0x0371
        L_0x037f:
            long r0 = r10.objectFieldOffset(r4)
            int r1 = (int) r0
            int r5 = r5 % 32
            r14 = r1
            r0 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0394
        L_0x038b:
            r29 = r0
            r25 = r1
            r0 = 55296(0xd800, float:7.7486E-41)
            r13 = r5
            r5 = 0
        L_0x0394:
            r1 = 18
            if (r6 < r1) goto L_0x03a2
            r1 = 49
            if (r6 > r1) goto L_0x03a2
            int r1 = r23 + 1
            r15[r23] = r9
            r23 = r1
        L_0x03a2:
            r4 = r13
            r32 = r9
            r9 = r2
            r2 = r32
        L_0x03a8:
            int r1 = r21 + 1
            r11[r21] = r28
            int r13 = r21 + 2
            r0 = r8 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x03b5
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x03b6
        L_0x03b5:
            r0 = 0
        L_0x03b6:
            r8 = r8 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L_0x03bd
            r8 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x03be
        L_0x03bd:
            r8 = 0
        L_0x03be:
            if (r29 == 0) goto L_0x03c3
            r27 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x03c5
        L_0x03c3:
            r27 = 0
        L_0x03c5:
            int r6 = r6 << 20
            r0 = r0 | r8
            r0 = r0 | r27
            r0 = r0 | r6
            r0 = r0 | r2
            r11[r1] = r0
            int r21 = r21 + 3
            int r0 = r5 << 20
            r0 = r0 | r14
            r11[r13] = r0
            r0 = r33
            r1 = r25
            r2 = r26
            r14 = r30
            r13 = r31
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0186
        L_0x03e4:
            r31 = r13
            r30 = r14
            com.google.android.gms.internal.measurement.B2 r0 = new com.google.android.gms.internal.measurement.B2
            com.google.android.gms.internal.measurement.S1 r14 = r33.a()
            r9 = r0
            r10 = r11
            r11 = r12
            r12 = r31
            r13 = r30
            r17 = r18
            r18 = r34
            r19 = r35
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        L_0x03ff:
            android.support.v4.media.session.h.v(r33)
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B2.u(com.google.android.gms.internal.measurement.H2, com.google.android.gms.internal.measurement.f2, com.google.android.gms.internal.measurement.f2):com.google.android.gms.internal.measurement.B2");
    }

    public static Field v(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e9) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(arrays).length());
            c.p(sb, "Field ", str, " for ", name);
            throw new RuntimeException(c.n(sb, " not found. Known fields are ", arrays), e9);
        }
    }

    public final Object A(int i6, Object obj) {
        I2 y8 = y(i6);
        int E9 = E(i6) & 1048575;
        if (!o(i6, obj)) {
            return y8.a();
        }
        Object object = f13198k.getObject(obj, (long) E9);
        if (j(object)) {
            return object;
        }
        C0555h2 a3 = y8.a();
        if (object != null) {
            y8.e(a3, object);
        }
        return a3;
    }

    public final void B(Object obj, Object obj2, int i6) {
        f13198k.putObject(obj, (long) (E(i6) & 1048575), obj2);
        p(i6, obj);
    }

    public final Object C(Object obj, int i6, int i9) {
        I2 y8 = y(i9);
        if (!q(obj, i6, i9)) {
            return y8.a();
        }
        Object object = f13198k.getObject(obj, (long) (E(i9) & 1048575));
        if (j(object)) {
            return object;
        }
        C0555h2 a3 = y8.a();
        if (object != null) {
            y8.e(a3, object);
        }
        return a3;
    }

    public final void D(int i6, int i9, Object obj, Object obj2) {
        f13198k.putObject(obj, (long) (E(i9) & 1048575), obj2);
        R2.f(obj, (long) (this.f13199a[i9 + 2] & 1048575), i6);
    }

    public final int E(int i6) {
        return this.f13199a[i6 + 1];
    }

    public final C0555h2 a() {
        return (C0555h2) ((C0555h2) this.f13203e).o(4);
    }

    public final void b(Object obj) {
        if (j(obj)) {
            int i6 = 0;
            if (obj instanceof C0555h2) {
                C0555h2 h2Var = (C0555h2) obj;
                h2Var.j();
                h2Var.zza = 0;
                h2Var.f();
            }
            while (true) {
                int[] iArr = this.f13199a;
                if (i6 < iArr.length) {
                    int E9 = E(i6);
                    int i9 = 1048575 & E9;
                    int F4 = F(E9);
                    long j5 = (long) i9;
                    if (F4 != 9) {
                        if (F4 == 60 || F4 == 68) {
                            if (q(obj, iArr[i6], i6)) {
                                y(i6).b(f13198k.getObject(obj, j5));
                            }
                            i6 += 3;
                        } else {
                            switch (F4) {
                                case 17:
                                    break;
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                                case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                                case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                                case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                                case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                                case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                                case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                                case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                                case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case 48:
                                case 49:
                                    ((T1) ((C0585n2) R2.o(j5, obj))).b();
                                    continue;
                                case 50:
                                    Unsafe unsafe = f13198k;
                                    Object object = unsafe.getObject(obj, j5);
                                    if (object != null) {
                                        ((C0634x2) object).c();
                                        unsafe.putObject(obj, j5, object);
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                        }
                    }
                    if (o(i6, obj)) {
                        y(i6).b(f13198k.getObject(obj, j5));
                    }
                    i6 += 3;
                } else {
                    this.f13207i.getClass();
                    C0545f2.e(obj);
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03ac, code lost:
        r2 = (r2 * r1) + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x04be, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x04c9, code lost:
        r13 = r13 + r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0215, code lost:
        r13 = r13 + r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(com.google.android.gms.internal.measurement.C0555h2 r19) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            r8 = 1
            sun.misc.Unsafe r9 = f13198k
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r12 = 0
            r13 = 0
        L_0x0010:
            int[] r2 = r6.f13199a
            int r3 = r2.length
            if (r12 >= r3) goto L_0x077b
            int r3 = r6.E(r12)
            int r4 = F(r3)
            r14 = r2[r12]
            int r5 = r12 + 2
            r2 = r2[r5]
            r5 = r2 & r11
            r15 = 17
            if (r4 > r15) goto L_0x003f
            if (r5 == r0) goto L_0x0036
            if (r5 != r11) goto L_0x002f
            r1 = 0
            goto L_0x0035
        L_0x002f:
            long r0 = (long) r5
            int r0 = r9.getInt(r7, r0)
            r1 = r0
        L_0x0035:
            r0 = r5
        L_0x0036:
            int r2 = r2 >>> 20
            int r2 = r8 << r2
            r15 = r0
            r16 = r1
            r5 = r2
            goto L_0x0043
        L_0x003f:
            r15 = r0
            r16 = r1
            r5 = 0
        L_0x0043:
            r0 = r3 & r11
            com.google.android.gms.internal.measurement.d2 r1 = com.google.android.gms.internal.measurement.C0535d2.DOUBLE_LIST_PACKED
            int r1 = r1.a()
            if (r4 < r1) goto L_0x0052
            com.google.android.gms.internal.measurement.d2 r1 = com.google.android.gms.internal.measurement.C0535d2.SINT64_LIST_PACKED
            r1.getClass()
        L_0x0052:
            long r2 = (long) r0
            r17 = 63
            r1 = 4
            r0 = 8
            switch(r4) {
                case 0: goto L_0x075b;
                case 1: goto L_0x0745;
                case 2: goto L_0x0726;
                case 3: goto L_0x0707;
                case 4: goto L_0x06e7;
                case 5: goto L_0x06cf;
                case 6: goto L_0x06b8;
                case 7: goto L_0x06a2;
                case 8: goto L_0x066d;
                case 9: goto L_0x0650;
                case 10: goto L_0x062b;
                case 11: goto L_0x060c;
                case 12: goto L_0x05ec;
                case 13: goto L_0x05d5;
                case 14: goto L_0x05bd;
                case 15: goto L_0x0599;
                case 16: goto L_0x0575;
                case 17: goto L_0x0555;
                case 18: goto L_0x0549;
                case 19: goto L_0x053d;
                case 20: goto L_0x051c;
                case 21: goto L_0x0500;
                case 22: goto L_0x04e4;
                case 23: goto L_0x04d8;
                case 24: goto L_0x04cc;
                case 25: goto L_0x04b0;
                case 26: goto L_0x0478;
                case 27: goto L_0x0449;
                case 28: goto L_0x041a;
                case 29: goto L_0x03ff;
                case 30: goto L_0x03e4;
                case 31: goto L_0x03d8;
                case 32: goto L_0x03cc;
                case 33: goto L_0x03b1;
                case 34: goto L_0x0392;
                case 35: goto L_0x037a;
                case 36: goto L_0x0362;
                case 37: goto L_0x034a;
                case 38: goto L_0x0332;
                case 39: goto L_0x031a;
                case 40: goto L_0x0302;
                case 41: goto L_0x02ea;
                case 42: goto L_0x02d0;
                case 43: goto L_0x02b8;
                case 44: goto L_0x02a0;
                case 45: goto L_0x0288;
                case 46: goto L_0x0270;
                case 47: goto L_0x0258;
                case 48: goto L_0x0240;
                case 49: goto L_0x0218;
                case 50: goto L_0x01db;
                case 51: goto L_0x01cd;
                case 52: goto L_0x01bf;
                case 53: goto L_0x01a9;
                case 54: goto L_0x0193;
                case 55: goto L_0x017c;
                case 56: goto L_0x016e;
                case 57: goto L_0x0160;
                case 58: goto L_0x0152;
                case 59: goto L_0x0127;
                case 60: goto L_0x0113;
                case 61: goto L_0x00f4;
                case 62: goto L_0x00de;
                case 63: goto L_0x00c8;
                case 64: goto L_0x00ba;
                case 65: goto L_0x00ac;
                case 66: goto L_0x0091;
                case 67: goto L_0x0074;
                case 68: goto L_0x005d;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x0771
        L_0x005d:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            java.lang.Object r0 = r9.getObject(r7, r2)
            com.google.android.gms.internal.measurement.S1 r0 = (com.google.android.gms.internal.measurement.S1) r0
            com.google.android.gms.internal.measurement.I2 r1 = r6.y(r12)
            int r0 = com.google.android.gms.internal.measurement.Z1.O(r14, r0, r1)
        L_0x0071:
            int r13 = r13 + r0
            goto L_0x0771
        L_0x0074:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            long r1 = l(r2, r7)
            long r3 = r1 + r1
            long r1 = r1 >> r17
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            long r1 = r1 ^ r3
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
        L_0x008d:
            int r1 = r1 + r0
            int r13 = r13 + r1
            goto L_0x0771
        L_0x0091:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = k(r2, r7)
            int r2 = r1 + r1
            int r1 = r1 >> 31
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            r1 = r1 ^ r2
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x00ac:
            boolean r1 = r6.q(r7, r14, r12)
            if (r1 == 0) goto L_0x0771
            int r1 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x00ba:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r1, r13)
            goto L_0x0771
        L_0x00c8:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = k(r2, r7)
            long r1 = (long) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x00de:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = k(r2, r7)
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x00f4:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            java.lang.Object r1 = r9.getObject(r7, r2)
            com.google.android.gms.internal.measurement.Y1 r1 = (com.google.android.gms.internal.measurement.Y1) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = r1.c()
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r1)
        L_0x010e:
            int r2 = r2 + r1
            int r2 = r2 + r0
            int r13 = r13 + r2
            goto L_0x0771
        L_0x0113:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            java.lang.Object r0 = r9.getObject(r7, r2)
            com.google.android.gms.internal.measurement.I2 r1 = r6.y(r12)
            int r0 = com.google.android.gms.internal.measurement.J2.C(r14, r0, r1)
            goto L_0x0071
        L_0x0127:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            java.lang.Object r1 = r9.getObject(r7, r2)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.Y1
            if (r2 == 0) goto L_0x0146
            com.google.android.gms.internal.measurement.Y1 r1 = (com.google.android.gms.internal.measurement.Y1) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = r1.c()
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            goto L_0x010e
        L_0x0146:
            java.lang.String r1 = (java.lang.String) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.M(r1)
            goto L_0x008d
        L_0x0152:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r8, r13)
            goto L_0x0771
        L_0x0160:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r1, r13)
            goto L_0x0771
        L_0x016e:
            boolean r1 = r6.q(r7, r14, r12)
            if (r1 == 0) goto L_0x0771
            int r1 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x017c:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = k(r2, r7)
            long r1 = (long) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x0193:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            long r1 = l(r2, r7)
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x01a9:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            long r1 = l(r2, r7)
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x01bf:
            boolean r0 = r6.q(r7, r14, r12)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r1, r13)
            goto L_0x0771
        L_0x01cd:
            boolean r1 = r6.q(r7, r14, r12)
            if (r1 == 0) goto L_0x0771
            int r1 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x01db:
            java.lang.Object r0 = r9.getObject(r7, r2)
            int r1 = r12 / 3
            java.lang.Object[] r2 = r6.f13200b
            int r1 = r1 + r1
            r1 = r2[r1]
            com.google.android.gms.internal.measurement.x2 r0 = (com.google.android.gms.internal.measurement.C0634x2) r0
            com.google.android.gms.internal.measurement.w2 r1 = (com.google.android.gms.internal.measurement.C0629w2) r1
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x01f2
        L_0x01f0:
            r2 = 0
            goto L_0x0215
        L_0x01f2:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L_0x01fb:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0215
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            int r3 = r1.c(r4, r3, r14)
            int r2 = r2 + r3
            goto L_0x01fb
        L_0x0215:
            int r13 = r13 + r2
            goto L_0x0771
        L_0x0218:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.I2 r1 = r6.y(r12)
            com.google.android.gms.internal.measurement.f2 r2 = com.google.android.gms.internal.measurement.J2.f13263a
            int r2 = r0.size()
            if (r2 != 0) goto L_0x022c
            r4 = 0
            goto L_0x023d
        L_0x022c:
            r3 = 0
            r4 = 0
        L_0x022e:
            if (r3 >= r2) goto L_0x023d
            java.lang.Object r5 = r0.get(r3)
            com.google.android.gms.internal.measurement.S1 r5 = (com.google.android.gms.internal.measurement.S1) r5
            int r5 = com.google.android.gms.internal.measurement.Z1.O(r14, r5, r1)
            int r4 = r4 + r5
            int r3 = r3 + r8
            goto L_0x022e
        L_0x023d:
            int r13 = r13 + r4
            goto L_0x0771
        L_0x0240:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.t(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0258:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.x(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0270:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.A(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0288:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.y(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x02a0:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.u(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x02b8:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.w(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x02d0:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x02ea:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.y(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0302:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.A(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x031a:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.v(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0332:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.s(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x034a:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.r(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0362:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.y(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x037a:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.A(r0)
            if (r0 <= 0) goto L_0x0771
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            goto L_0x010e
        L_0x0392:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x03a2
            goto L_0x01f0
        L_0x03a2:
            int r2 = r14 << 3
            int r0 = com.google.android.gms.internal.measurement.J2.t(r0)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
        L_0x03ac:
            int r2 = r2 * r1
            int r2 = r2 + r0
            goto L_0x0215
        L_0x03b1:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x03c1
            goto L_0x01f0
        L_0x03c1:
            int r2 = r14 << 3
            int r0 = com.google.android.gms.internal.measurement.J2.x(r0)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            goto L_0x03ac
        L_0x03cc:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.B(r14, r0)
            goto L_0x0071
        L_0x03d8:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.z(r14, r0)
            goto L_0x0071
        L_0x03e4:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x03f4
            goto L_0x01f0
        L_0x03f4:
            int r2 = r14 << 3
            int r0 = com.google.android.gms.internal.measurement.J2.u(r0)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            goto L_0x03ac
        L_0x03ff:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x040f
            goto L_0x01f0
        L_0x040f:
            int r2 = r14 << 3
            int r0 = com.google.android.gms.internal.measurement.J2.w(r0)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            goto L_0x03ac
        L_0x041a:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x042a
            goto L_0x01f0
        L_0x042a:
            int r2 = r14 << 3
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            int r2 = r2 * r1
            r1 = 0
        L_0x0433:
            int r3 = r0.size()
            if (r1 >= r3) goto L_0x0215
            java.lang.Object r3 = r0.get(r1)
            com.google.android.gms.internal.measurement.Y1 r3 = (com.google.android.gms.internal.measurement.Y1) r3
            int r3 = r3.c()
            int r2 = android.support.v4.media.session.h.j(r3, r3, r2)
            int r1 = r1 + r8
            goto L_0x0433
        L_0x0449:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.I2 r1 = r6.y(r12)
            com.google.android.gms.internal.measurement.f2 r2 = com.google.android.gms.internal.measurement.J2.f13263a
            int r2 = r0.size()
            if (r2 != 0) goto L_0x045d
            r3 = 0
            goto L_0x0475
        L_0x045d:
            int r3 = r14 << 3
            int r3 = com.google.android.gms.internal.measurement.Z1.e0(r3)
            int r3 = r3 * r2
            r4 = 0
        L_0x0466:
            if (r4 >= r2) goto L_0x0475
            java.lang.Object r5 = r0.get(r4)
            com.google.android.gms.internal.measurement.S1 r5 = (com.google.android.gms.internal.measurement.S1) r5
            int r5 = com.google.android.gms.internal.measurement.Z1.N(r5, r1)
            int r3 = r3 + r5
            int r4 = r4 + r8
            goto L_0x0466
        L_0x0475:
            int r13 = r13 + r3
            goto L_0x0771
        L_0x0478:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0488
            goto L_0x01f0
        L_0x0488:
            int r2 = r14 << 3
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            int r2 = r2 * r1
            r3 = 0
        L_0x0491:
            if (r3 >= r1) goto L_0x0215
            java.lang.Object r4 = r0.get(r3)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.Y1
            if (r5 == 0) goto L_0x04a6
            com.google.android.gms.internal.measurement.Y1 r4 = (com.google.android.gms.internal.measurement.Y1) r4
            int r4 = r4.c()
            int r2 = android.support.v4.media.session.h.j(r4, r4, r2)
            goto L_0x04ae
        L_0x04a6:
            java.lang.String r4 = (java.lang.String) r4
            int r4 = com.google.android.gms.internal.measurement.Z1.M(r4)
            int r4 = r4 + r2
            r2 = r4
        L_0x04ae:
            int r3 = r3 + r8
            goto L_0x0491
        L_0x04b0:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r0 = r0.size()
            if (r0 != 0) goto L_0x04c0
        L_0x04be:
            r1 = 0
            goto L_0x04c9
        L_0x04c0:
            int r1 = r14 << 3
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r1 = r1 + r8
            int r1 = r1 * r0
        L_0x04c9:
            int r13 = r13 + r1
            goto L_0x0771
        L_0x04cc:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.z(r14, r0)
            goto L_0x0071
        L_0x04d8:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.B(r14, r0)
            goto L_0x0071
        L_0x04e4:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x04f4
            goto L_0x01f0
        L_0x04f4:
            int r2 = r14 << 3
            int r0 = com.google.android.gms.internal.measurement.J2.v(r0)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            goto L_0x03ac
        L_0x0500:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0510
            goto L_0x01f0
        L_0x0510:
            int r2 = r14 << 3
            int r0 = com.google.android.gms.internal.measurement.J2.s(r0)
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r2)
            goto L_0x03ac
        L_0x051c:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.measurement.f2 r1 = com.google.android.gms.internal.measurement.J2.f13263a
            int r1 = r0.size()
            if (r1 != 0) goto L_0x052b
            goto L_0x04be
        L_0x052b:
            int r1 = r14 << 3
            int r2 = com.google.android.gms.internal.measurement.J2.r(r0)
            int r0 = r0.size()
            int r1 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            int r1 = r1 * r0
            int r1 = r1 + r2
            goto L_0x04c9
        L_0x053d:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.z(r14, r0)
            goto L_0x0071
        L_0x0549:
            java.lang.Object r0 = r9.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.measurement.J2.B(r14, r0)
            goto L_0x0071
        L_0x0555:
            r0 = r18
            r1 = r19
            r3 = r2
            r2 = r12
            r10 = r3
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            java.lang.Object r0 = r9.getObject(r7, r10)
            com.google.android.gms.internal.measurement.S1 r0 = (com.google.android.gms.internal.measurement.S1) r0
            com.google.android.gms.internal.measurement.I2 r1 = r6.y(r12)
            int r0 = com.google.android.gms.internal.measurement.Z1.O(r14, r0, r1)
            goto L_0x0071
        L_0x0575:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            long r1 = r9.getLong(r7, r10)
            long r3 = r1 + r1
            long r1 = r1 >> r17
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            long r1 = r1 ^ r3
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x0599:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = r9.getInt(r7, r10)
            int r2 = r1 + r1
            int r1 = r1 >> 31
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            r1 = r1 ^ r2
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x05bd:
            r10 = 8
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r10, r13)
            goto L_0x0771
        L_0x05d5:
            r0 = r18
            r10 = 4
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r10, r13)
            goto L_0x0771
        L_0x05ec:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = r9.getInt(r7, r10)
            long r1 = (long) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x060c:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = r9.getInt(r7, r10)
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r13 = android.support.v4.media.session.h.j(r1, r0, r13)
            goto L_0x0771
        L_0x062b:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            java.lang.Object r1 = r9.getObject(r7, r10)
            com.google.android.gms.internal.measurement.Y1 r1 = (com.google.android.gms.internal.measurement.Y1) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = r1.c()
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            goto L_0x010e
        L_0x0650:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            java.lang.Object r0 = r9.getObject(r7, r10)
            com.google.android.gms.internal.measurement.I2 r1 = r6.y(r12)
            int r0 = com.google.android.gms.internal.measurement.J2.C(r14, r0, r1)
            goto L_0x0071
        L_0x066d:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            java.lang.Object r1 = r9.getObject(r7, r10)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.Y1
            if (r2 == 0) goto L_0x0696
            com.google.android.gms.internal.measurement.Y1 r1 = (com.google.android.gms.internal.measurement.Y1) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = r1.c()
            int r2 = com.google.android.gms.internal.measurement.Z1.e0(r1)
            goto L_0x010e
        L_0x0696:
            java.lang.String r1 = (java.lang.String) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.M(r1)
            goto L_0x008d
        L_0x06a2:
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r8, r13)
            goto L_0x0771
        L_0x06b8:
            r10 = 4
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r10, r13)
            goto L_0x0771
        L_0x06cf:
            r10 = 8
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r10, r13)
            goto L_0x0771
        L_0x06e7:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r1 = r9.getInt(r7, r10)
            long r1 = (long) r1
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x0707:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            long r1 = r9.getLong(r7, r10)
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x0726:
            r10 = r2
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            long r1 = r9.getLong(r7, r10)
            int r0 = com.google.android.gms.internal.measurement.Z1.e0(r0)
            int r1 = com.google.android.gms.internal.measurement.Z1.L(r1)
            goto L_0x008d
        L_0x0745:
            r10 = 4
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r10, r13)
            goto L_0x0771
        L_0x075b:
            r10 = 8
            r0 = r18
            r1 = r19
            r2 = r12
            r3 = r15
            r4 = r16
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0771
            int r0 = r14 << 3
            int r13 = android.support.v4.media.session.h.j(r0, r10, r13)
        L_0x0771:
            int r12 = r12 + 3
            r0 = r15
            r1 = r16
            r11 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0010
        L_0x077b:
            com.google.android.gms.internal.measurement.M2 r0 = r7.zzc
            int r0 = r0.c()
            int r0 = r0 + r13
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B2.c(com.google.android.gms.internal.measurement.h2):int");
    }

    public final boolean d(C0555h2 h2Var, C0555h2 h2Var2) {
        boolean z9;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f13199a;
            if (i6 < iArr.length) {
                int E9 = E(i6);
                long j5 = (long) (E9 & 1048575);
                switch (F(E9)) {
                    case 0:
                        if (!m(h2Var, h2Var2, i6)) {
                            break;
                        } else {
                            Q2 q22 = R2.f13336c;
                            if (Double.doubleToLongBits(q22.f(j5, h2Var)) != Double.doubleToLongBits(q22.f(j5, h2Var2))) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 1:
                        if (!m(h2Var, h2Var2, i6)) {
                            break;
                        } else {
                            Q2 q23 = R2.f13336c;
                            if (Float.floatToIntBits(q23.d(j5, h2Var)) != Float.floatToIntBits(q23.d(j5, h2Var2))) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 2:
                        if (m(h2Var, h2Var2, i6) && R2.g(j5, h2Var) == R2.g(j5, h2Var2)) {
                            continue;
                        }
                    case 3:
                        if (m(h2Var, h2Var2, i6) && R2.g(j5, h2Var) == R2.g(j5, h2Var2)) {
                            continue;
                        }
                    case 4:
                        if (m(h2Var, h2Var2, i6) && R2.e(j5, h2Var) == R2.e(j5, h2Var2)) {
                            continue;
                        }
                    case 5:
                        if (m(h2Var, h2Var2, i6) && R2.g(j5, h2Var) == R2.g(j5, h2Var2)) {
                            continue;
                        }
                    case 6:
                        if (m(h2Var, h2Var2, i6) && R2.e(j5, h2Var) == R2.e(j5, h2Var2)) {
                            continue;
                        }
                    case 7:
                        if (!m(h2Var, h2Var2, i6)) {
                            break;
                        } else {
                            Q2 q24 = R2.f13336c;
                            if (q24.b(j5, h2Var) != q24.b(j5, h2Var2)) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 8:
                        if (m(h2Var, h2Var2, i6) && J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2))) {
                            continue;
                        }
                    case 9:
                        if (m(h2Var, h2Var2, i6) && J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2))) {
                            continue;
                        }
                    case 10:
                        if (m(h2Var, h2Var2, i6) && J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2))) {
                            continue;
                        }
                    case 11:
                        if (m(h2Var, h2Var2, i6) && R2.e(j5, h2Var) == R2.e(j5, h2Var2)) {
                            continue;
                        }
                    case 12:
                        if (m(h2Var, h2Var2, i6) && R2.e(j5, h2Var) == R2.e(j5, h2Var2)) {
                            continue;
                        }
                    case 13:
                        if (m(h2Var, h2Var2, i6) && R2.e(j5, h2Var) == R2.e(j5, h2Var2)) {
                            continue;
                        }
                    case 14:
                        if (m(h2Var, h2Var2, i6) && R2.g(j5, h2Var) == R2.g(j5, h2Var2)) {
                            continue;
                        }
                    case 15:
                        if (m(h2Var, h2Var2, i6) && R2.e(j5, h2Var) == R2.e(j5, h2Var2)) {
                            continue;
                        }
                    case 16:
                        if (m(h2Var, h2Var2, i6) && R2.g(j5, h2Var) == R2.g(j5, h2Var2)) {
                            continue;
                        }
                    case 17:
                        if (m(h2Var, h2Var2, i6) && J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2))) {
                            continue;
                        }
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                    case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                    case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                    case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                    case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                    case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                    case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                    case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                    case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        z9 = J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2));
                        break;
                    case 50:
                        z9 = J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j9 = (long) (iArr[i6 + 2] & 1048575);
                        if (R2.e(j9, h2Var) == R2.e(j9, h2Var2) && J2.a(R2.o(j5, h2Var), R2.o(j5, h2Var2))) {
                            continue;
                        }
                }
                if (z9) {
                    i6 += 3;
                }
            } else if (!h2Var.zzc.equals(h2Var2.zzc)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    public final void e(Object obj, Object obj2) {
        if (j(obj)) {
            obj2.getClass();
            int i6 = 0;
            while (true) {
                int[] iArr = this.f13199a;
                if (i6 < iArr.length) {
                    int E9 = E(i6);
                    int i9 = E9 & 1048575;
                    int F4 = F(E9);
                    int i10 = iArr[i6];
                    long j5 = (long) i9;
                    switch (F4) {
                        case 0:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.n(obj, j5, R2.f13336c.f(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 1:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.l(obj, j5, R2.f13336c.d(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 2:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.h(obj, j5, R2.g(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 3:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.h(obj, j5, R2.g(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 4:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.f(obj, j5, R2.e(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 5:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.h(obj, j5, R2.g(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 6:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.f(obj, j5, R2.e(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 7:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.j(obj, j5, R2.f13336c.b(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 8:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.p(j5, obj, R2.o(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 9:
                            w(obj, obj2, i6);
                            break;
                        case 10:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.p(j5, obj, R2.o(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 11:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.f(obj, j5, R2.e(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 12:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.f(obj, j5, R2.e(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 13:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.f(obj, j5, R2.e(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 14:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.h(obj, j5, R2.g(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 15:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.f(obj, j5, R2.e(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 16:
                            if (!o(i6, obj2)) {
                                break;
                            } else {
                                R2.h(obj, j5, R2.g(j5, obj2));
                                p(i6, obj);
                                break;
                            }
                        case 17:
                            w(obj, obj2, i6);
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                        case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                        case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                        case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                        case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                        case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                        case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                        case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                        case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            C0585n2 n2Var = (C0585n2) R2.o(j5, obj);
                            C0585n2 n2Var2 = (C0585n2) R2.o(j5, obj2);
                            int size = n2Var.size();
                            int size2 = n2Var2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((T1) n2Var).f13344a) {
                                    n2Var = n2Var.t(size2 + size);
                                }
                                n2Var.addAll(n2Var2);
                            }
                            if (size > 0) {
                                n2Var2 = n2Var;
                            }
                            R2.p(j5, obj, n2Var2);
                            break;
                        case 50:
                            C0545f2 f2Var = J2.f13263a;
                            R2.p(j5, obj, C0545f2.c(R2.o(j5, obj), R2.o(j5, obj2)));
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                            if (!q(obj2, i10, i6)) {
                                break;
                            } else {
                                R2.p(j5, obj, R2.o(j5, obj2));
                                R2.f(obj, (long) (iArr[i6 + 2] & 1048575), i10);
                                break;
                            }
                        case 60:
                            x(obj, obj2, i6);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (!q(obj2, i10, i6)) {
                                break;
                            } else {
                                R2.p(j5, obj, R2.o(j5, obj2));
                                R2.f(obj, (long) (iArr[i6 + 2] & 1048575), i10);
                                break;
                            }
                        case 68:
                            x(obj, obj2, i6);
                            break;
                    }
                    i6 += 3;
                } else {
                    J2.b(obj, obj2);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public final void f(Object obj, byte[] bArr, int i6, int i9, V1 v12) {
        t(obj, bArr, i6, i9, 0, v12);
    }

    public final void g(Object obj, C0624v2 v2Var) {
        int i6;
        int i9;
        int i10;
        int i11;
        Object obj2 = obj;
        C0624v2 v2Var2 = v2Var;
        Unsafe unsafe = f13198k;
        int i12 = 1048575;
        boolean z9 = false;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f13199a;
            if (i15 < iArr.length) {
                int E9 = E(i15);
                int F4 = F(E9);
                int i16 = iArr[i15];
                if (F4 <= 17) {
                    int i17 = iArr[i15 + 2];
                    int i18 = i17 & i12;
                    if (i18 != i13) {
                        if (i18 == i12) {
                            i6 = 0;
                        } else {
                            i6 = unsafe.getInt(obj2, (long) i18);
                        }
                        i13 = i18;
                    }
                    i11 = 1 << (i17 >>> 20);
                    i10 = i13;
                    i9 = i6;
                } else {
                    i10 = i13;
                    i9 = i6;
                    i11 = 0;
                }
                long j5 = (long) (E9 & i12);
                switch (F4) {
                    case 0:
                        long j9 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.k(i16, R2.m(j9, obj2));
                            break;
                        }
                    case 1:
                        long j10 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.j(i16, R2.k(j10, obj2));
                            break;
                        }
                    case 2:
                        long j11 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.h(i16, unsafe.getLong(obj2, j11));
                            break;
                        }
                    case 3:
                        long j12 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.m(i16, unsafe.getLong(obj2, j12));
                            break;
                        }
                    case 4:
                        long j13 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.n(i16, unsafe.getInt(obj2, j13));
                            break;
                        }
                    case 5:
                        long j14 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.o(i16, unsafe.getLong(obj2, j14));
                            break;
                        }
                    case 6:
                        long j15 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.p(i16, unsafe.getInt(obj2, j15));
                            break;
                        }
                    case 7:
                        long j16 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.q(i16, R2.i(j16, obj2));
                            break;
                        }
                    case 8:
                        long j17 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            Object object = unsafe.getObject(obj2, j17);
                            if (!(object instanceof String)) {
                                v2Var2.r(i16, (Y1) object);
                                break;
                            } else {
                                Z1 z12 = (Z1) v2Var2.f13659a;
                                z12.Y((i16 << 3) | 2);
                                z12.d0((String) object);
                                break;
                            }
                        }
                    case 9:
                        long j18 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.v(i16, unsafe.getObject(obj2, j18), y(i15));
                            break;
                        }
                    case 10:
                        long j19 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.r(i16, (Y1) unsafe.getObject(obj2, j19));
                            break;
                        }
                    case 11:
                        long j20 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.s(i16, unsafe.getInt(obj2, j20));
                            break;
                        }
                    case 12:
                        long j21 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.l(i16, unsafe.getInt(obj2, j21));
                            break;
                        }
                    case 13:
                        long j22 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.g(i16, unsafe.getInt(obj2, j22));
                            break;
                        }
                    case 14:
                        long j23 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.i(i16, unsafe.getLong(obj2, j23));
                            break;
                        }
                    case 15:
                        long j24 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.t(i16, unsafe.getInt(obj2, j24));
                            break;
                        }
                    case 16:
                        long j25 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.u(i16, unsafe.getLong(obj2, j25));
                            break;
                        }
                    case 17:
                        long j26 = j5;
                        if (!n(obj, i15, i10, i9, i11)) {
                            break;
                        } else {
                            v2Var2.w(i16, unsafe.getObject(obj2, j26), y(i15));
                            break;
                        }
                    case 18:
                        J2.d(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 19:
                        J2.e(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 20:
                        J2.f(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 21:
                        J2.g(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 22:
                        J2.k(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 23:
                        J2.i(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 24:
                        J2.n(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 25:
                        J2.q(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 26:
                        int i19 = iArr[i15];
                        List list = (List) unsafe.getObject(obj2, j5);
                        C0545f2 f2Var = J2.f13263a;
                        if (list != null && !list.isEmpty()) {
                            v2Var2.c(i19, list);
                            break;
                        }
                    case 27:
                        int i20 = iArr[i15];
                        List list2 = (List) unsafe.getObject(obj2, j5);
                        I2 y8 = y(i15);
                        C0545f2 f2Var2 = J2.f13263a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i21 = 0; i21 < list2.size(); i21++) {
                                v2Var2.v(i20, list2.get(i21), y8);
                            }
                            break;
                        }
                    case 28:
                        int i22 = iArr[i15];
                        List list3 = (List) unsafe.getObject(obj2, j5);
                        C0545f2 f2Var3 = J2.f13263a;
                        if (list3 != null && !list3.isEmpty()) {
                            v2Var2.d(i22, list3);
                            break;
                        }
                    case 29:
                        J2.l(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 30:
                        J2.p(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 31:
                        J2.o(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 32:
                        J2.j(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 33:
                        J2.m(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case 34:
                        J2.h(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, z9);
                        break;
                    case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                        J2.d(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                        J2.e(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                        J2.f(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                        J2.g(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                        J2.k(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                        J2.i(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                        J2.n(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                        J2.q(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                        J2.l(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case 44:
                        J2.p(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case 45:
                        J2.o(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case 46:
                        J2.j(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case 47:
                        J2.m(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case 48:
                        J2.h(iArr[i15], (List) unsafe.getObject(obj2, j5), v2Var2, true);
                        break;
                    case 49:
                        int i23 = iArr[i15];
                        List list4 = (List) unsafe.getObject(obj2, j5);
                        I2 y9 = y(i15);
                        C0545f2 f2Var4 = J2.f13263a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i24 = 0; i24 < list4.size(); i24++) {
                                v2Var2.w(i23, list4.get(i24), y9);
                            }
                            break;
                        }
                    case 50:
                        Object object2 = unsafe.getObject(obj2, j5);
                        if (object2 == null) {
                            break;
                        } else {
                            int i25 = i15 / 3;
                            v2Var2.e(i16, ((C0629w2) this.f13200b[i25 + i25]).d(), (C0634x2) object2);
                            break;
                        }
                    case 51:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.k(i16, ((Double) R2.o(j5, obj2)).doubleValue());
                            break;
                        }
                    case 52:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.j(i16, ((Float) R2.o(j5, obj2)).floatValue());
                            break;
                        }
                    case 53:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.h(i16, l(j5, obj2));
                            break;
                        }
                    case 54:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.m(i16, l(j5, obj2));
                            break;
                        }
                    case 55:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.n(i16, k(j5, obj2));
                            break;
                        }
                    case 56:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.o(i16, l(j5, obj2));
                            break;
                        }
                    case 57:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.p(i16, k(j5, obj2));
                            break;
                        }
                    case 58:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.q(i16, ((Boolean) R2.o(j5, obj2)).booleanValue());
                            break;
                        }
                    case 59:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            Object object3 = unsafe.getObject(obj2, j5);
                            if (!(object3 instanceof String)) {
                                v2Var2.r(i16, (Y1) object3);
                                break;
                            } else {
                                Z1 z13 = (Z1) v2Var2.f13659a;
                                z13.Y((i16 << 3) | 2);
                                z13.d0((String) object3);
                                break;
                            }
                        }
                    case 60:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.v(i16, unsafe.getObject(obj2, j5), y(i15));
                            break;
                        }
                    case 61:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.r(i16, (Y1) unsafe.getObject(obj2, j5));
                            break;
                        }
                    case 62:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.s(i16, k(j5, obj2));
                            break;
                        }
                    case 63:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.l(i16, k(j5, obj2));
                            break;
                        }
                    case 64:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.g(i16, k(j5, obj2));
                            break;
                        }
                    case 65:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.i(i16, l(j5, obj2));
                            break;
                        }
                    case 66:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.t(i16, k(j5, obj2));
                            break;
                        }
                    case 67:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.u(i16, l(j5, obj2));
                            break;
                        }
                    case 68:
                        if (!q(obj2, i16, i15)) {
                            break;
                        } else {
                            v2Var2.w(i16, unsafe.getObject(obj2, j5), y(i15));
                            break;
                        }
                }
                i15 += 3;
                i13 = i10;
                i14 = i9;
                i12 = 1048575;
                z9 = false;
            } else {
                ((C0555h2) obj2).zzc.b(v2Var2);
                return;
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0045, code lost:
        r1 = r1 + ((int) (r2 ^ (r2 >>> 32)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d9, code lost:
        if (r2 != false) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00db, code lost:
        r6 = 1231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dd, code lost:
        r1 = r6 + r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0183, code lost:
        r1 = r1 + r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01eb, code lost:
        if (r2 != false) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0033, code lost:
        r1 = r2 + r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h(com.google.android.gms.internal.measurement.C0555h2 r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            int[] r2 = r10.f13199a
            int r3 = r2.length
            if (r0 >= r3) goto L_0x023f
            int r3 = r10.E(r0)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            int r3 = F(r3)
            r2 = r2[r0]
            long r4 = (long) r4
            r6 = 1237(0x4d5, float:1.733E-42)
            r7 = 1231(0x4cf, float:1.725E-42)
            r8 = 37
            r9 = 32
            switch(r3) {
                case 0: goto L_0x022b;
                case 1: goto L_0x021d;
                case 2: goto L_0x0213;
                case 3: goto L_0x0209;
                case 4: goto L_0x0201;
                case 5: goto L_0x01f7;
                case 6: goto L_0x01ef;
                case 7: goto L_0x01e1;
                case 8: goto L_0x01d3;
                case 9: goto L_0x01c6;
                case 10: goto L_0x01ba;
                case 11: goto L_0x01b2;
                case 12: goto L_0x01aa;
                case 13: goto L_0x01a2;
                case 14: goto L_0x0198;
                case 15: goto L_0x0190;
                case 16: goto L_0x0186;
                case 17: goto L_0x0177;
                case 18: goto L_0x016b;
                case 19: goto L_0x016b;
                case 20: goto L_0x016b;
                case 21: goto L_0x016b;
                case 22: goto L_0x016b;
                case 23: goto L_0x016b;
                case 24: goto L_0x016b;
                case 25: goto L_0x016b;
                case 26: goto L_0x016b;
                case 27: goto L_0x016b;
                case 28: goto L_0x016b;
                case 29: goto L_0x016b;
                case 30: goto L_0x016b;
                case 31: goto L_0x016b;
                case 32: goto L_0x016b;
                case 33: goto L_0x016b;
                case 34: goto L_0x016b;
                case 35: goto L_0x016b;
                case 36: goto L_0x016b;
                case 37: goto L_0x016b;
                case 38: goto L_0x016b;
                case 39: goto L_0x016b;
                case 40: goto L_0x016b;
                case 41: goto L_0x016b;
                case 42: goto L_0x016b;
                case 43: goto L_0x016b;
                case 44: goto L_0x016b;
                case 45: goto L_0x016b;
                case 46: goto L_0x016b;
                case 47: goto L_0x016b;
                case 48: goto L_0x016b;
                case 49: goto L_0x016b;
                case 50: goto L_0x015f;
                case 51: goto L_0x0145;
                case 52: goto L_0x012d;
                case 53: goto L_0x011d;
                case 54: goto L_0x010d;
                case 55: goto L_0x00ff;
                case 56: goto L_0x00ef;
                case 57: goto L_0x00e1;
                case 58: goto L_0x00c5;
                case 59: goto L_0x00b1;
                case 60: goto L_0x00a0;
                case 61: goto L_0x008f;
                case 62: goto L_0x0082;
                case 63: goto L_0x0075;
                case 64: goto L_0x0068;
                case 65: goto L_0x0059;
                case 66: goto L_0x004c;
                case 67: goto L_0x0037;
                case 68: goto L_0x0023;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x023b
        L_0x0023:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            int r2 = r2.hashCode()
        L_0x0033:
            int r2 = r2 + r1
            r1 = r2
            goto L_0x023b
        L_0x0037:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            long r2 = l(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
        L_0x0045:
            long r4 = r2 >>> r9
            long r2 = r2 ^ r4
            int r3 = (int) r2
            int r1 = r1 + r3
            goto L_0x023b
        L_0x004c:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            int r2 = k(r4, r11)
            goto L_0x0033
        L_0x0059:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            long r2 = l(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x0068:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            int r2 = k(r4, r11)
            goto L_0x0033
        L_0x0075:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            int r2 = k(r4, r11)
            goto L_0x0033
        L_0x0082:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            int r2 = k(r4, r11)
            goto L_0x0033
        L_0x008f:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00a0:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00b1:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00c5:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.nio.charset.Charset r3 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            if (r2 == 0) goto L_0x00dd
        L_0x00db:
            r6 = 1231(0x4cf, float:1.725E-42)
        L_0x00dd:
            int r6 = r6 + r1
            r1 = r6
            goto L_0x023b
        L_0x00e1:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            int r2 = k(r4, r11)
            goto L_0x0033
        L_0x00ef:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            long r2 = l(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x00ff:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            int r2 = k(r4, r11)
            goto L_0x0033
        L_0x010d:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            long r2 = l(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x011d:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            long r2 = l(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x012d:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L_0x0033
        L_0x0145:
            boolean r2 = r10.q(r11, r2, r0)
            if (r2 == 0) goto L_0x023b
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x015f:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x016b:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x0177:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            if (r2 == 0) goto L_0x0183
            int r8 = r2.hashCode()
        L_0x0183:
            int r1 = r1 + r8
            goto L_0x023b
        L_0x0186:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.R2.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x0190:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.R2.e(r4, r11)
            goto L_0x0033
        L_0x0198:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.R2.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x01a2:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.R2.e(r4, r11)
            goto L_0x0033
        L_0x01aa:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.R2.e(r4, r11)
            goto L_0x0033
        L_0x01b2:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.R2.e(r4, r11)
            goto L_0x0033
        L_0x01ba:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x01c6:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            if (r2 == 0) goto L_0x0183
            int r8 = r2.hashCode()
            goto L_0x0183
        L_0x01d3:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.R2.o(r4, r11)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x01e1:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.Q2 r2 = com.google.android.gms.internal.measurement.R2.f13336c
            boolean r2 = r2.b(r4, r11)
            java.nio.charset.Charset r3 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            if (r2 == 0) goto L_0x00dd
            goto L_0x00db
        L_0x01ef:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.R2.e(r4, r11)
            goto L_0x0033
        L_0x01f7:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.R2.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x0201:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.R2.e(r4, r11)
            goto L_0x0033
        L_0x0209:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.R2.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x0213:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.R2.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x021d:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.Q2 r2 = com.google.android.gms.internal.measurement.R2.f13336c
            float r2 = r2.d(r4, r11)
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L_0x0033
        L_0x022b:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.Q2 r2 = com.google.android.gms.internal.measurement.R2.f13336c
            double r2 = r2.f(r4, r11)
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            goto L_0x0045
        L_0x023b:
            int r0 = r0 + 3
            goto L_0x0002
        L_0x023f:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.M2 r11 = r11.zzc
            int r11 = r11.hashCode()
            int r11 = r11 + r1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B2.h(com.google.android.gms.internal.measurement.h2):int");
    }

    public final boolean i(Object obj) {
        int i6;
        int i9;
        Object obj2 = obj;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.f13205g) {
            int i13 = this.f13204f[i12];
            int[] iArr = this.f13199a;
            int i14 = iArr[i13];
            int E9 = E(i13);
            int i15 = iArr[i13 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i10) {
                if (i16 != 1048575) {
                    i11 = f13198k.getInt(obj2, (long) i16);
                }
                i6 = i11;
                i9 = i16;
            } else {
                i9 = i10;
                i6 = i11;
            }
            if ((268435456 & E9) != 0 && !n(obj, i13, i9, i6, i17)) {
                return false;
            }
            int F4 = F(E9);
            if (F4 != 9 && F4 != 17) {
                if (F4 != 27) {
                    if (F4 == 60 || F4 == 68) {
                        if (q(obj2, i14, i13) && !y(i13).i(R2.o((long) (E9 & 1048575), obj2))) {
                            return false;
                        }
                    } else if (F4 != 49) {
                        if (F4 != 50) {
                            continue;
                        } else {
                            C0634x2 x2Var = (C0634x2) R2.o((long) (E9 & 1048575), obj2);
                            if (!x2Var.isEmpty()) {
                                int i18 = i13 / 3;
                                if (((U2) ((C0629w2) this.f13200b[i18 + i18]).d().f13628b).a() == V2.f13371i) {
                                    I2 i22 = null;
                                    for (Object next : x2Var.values()) {
                                        if (i22 == null) {
                                            i22 = F2.a().b(next.getClass());
                                        }
                                        if (!i22.i(next)) {
                                            return false;
                                        }
                                    }
                                    continue;
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) R2.o((long) (E9 & 1048575), obj2);
                if (!list.isEmpty()) {
                    I2 y8 = y(i13);
                    for (int i19 = 0; i19 < list.size(); i19++) {
                        if (!y8.i(list.get(i19))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (n(obj, i13, i9, i6, i17) && !y(i13).i(R2.o((long) (E9 & 1048575), obj2))) {
                return false;
            }
            i12++;
            i10 = i9;
            i11 = i6;
        }
        return true;
    }

    public final boolean m(C0555h2 h2Var, C0555h2 h2Var2, int i6) {
        if (o(i6, h2Var) == o(i6, h2Var2)) {
            return true;
        }
        return false;
    }

    public final boolean n(Object obj, int i6, int i9, int i10, int i11) {
        if (i9 == 1048575) {
            return o(i6, obj);
        }
        if ((i10 & i11) != 0) {
            return true;
        }
        return false;
    }

    public final boolean o(int i6, Object obj) {
        int i9 = this.f13199a[i6 + 2];
        long j5 = (long) (i9 & 1048575);
        if (j5 == 1048575) {
            int E9 = E(i6);
            long j9 = (long) (E9 & 1048575);
            switch (F(E9)) {
                case 0:
                    if (Double.doubleToRawLongBits(R2.f13336c.f(j9, obj)) != 0) {
                        return true;
                    }
                    return false;
                case 1:
                    if (Float.floatToRawIntBits(R2.f13336c.d(j9, obj)) != 0) {
                        return true;
                    }
                    return false;
                case 2:
                    if (R2.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 3:
                    if (R2.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 4:
                    if (R2.e(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 5:
                    if (R2.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 6:
                    if (R2.e(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 7:
                    return R2.f13336c.b(j9, obj);
                case 8:
                    Object o5 = R2.o(j9, obj);
                    if (o5 instanceof String) {
                        if (!((String) o5).isEmpty()) {
                            return true;
                        }
                        return false;
                    } else if (!(o5 instanceof Y1)) {
                        throw new IllegalArgumentException();
                    } else if (!Y1.f13388c.equals(o5)) {
                        return true;
                    } else {
                        return false;
                    }
                case 9:
                    if (R2.o(j9, obj) != null) {
                        return true;
                    }
                    return false;
                case 10:
                    if (!Y1.f13388c.equals(R2.o(j9, obj))) {
                        return true;
                    }
                    return false;
                case 11:
                    if (R2.e(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 12:
                    if (R2.e(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 13:
                    if (R2.e(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 14:
                    if (R2.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 15:
                    if (R2.e(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 16:
                    if (R2.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 17:
                    if (R2.o(j9, obj) != null) {
                        return true;
                    }
                    return false;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i9 >>> 20)) & R2.e(j5, obj)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void p(int i6, Object obj) {
        int i9 = this.f13199a[i6 + 2];
        long j5 = (long) (1048575 & i9);
        if (j5 != 1048575) {
            R2.f(obj, j5, (1 << (i9 >>> 20)) | R2.e(j5, obj));
        }
    }

    public final boolean q(Object obj, int i6, int i9) {
        if (R2.e((long) (this.f13199a[i9 + 2] & 1048575), obj) == i6) {
            return true;
        }
        return false;
    }

    public final int r(int i6, int i9) {
        int[] iArr = this.f13199a;
        int length = (iArr.length / 3) - 1;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int i12 = iArr[i11];
            if (i6 == i12) {
                return i11;
            }
            if (i6 < i12) {
                length = i10 - 1;
            } else {
                i9 = i10 + 1;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v57, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v65, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v85, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v86, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v87, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v89, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v94, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v96, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v97, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v98, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v99, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v101, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v102, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v103, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v104, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v106, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v108, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v109, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v111, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v112, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v113, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v105, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v114, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v107, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v115, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v108, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v116, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v109, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v114, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v124, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v125, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v126, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v130, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v132, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v134, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v135, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v136, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v109, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v112, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v139, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v140, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v142, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v148, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v70, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v71, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v150, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v151, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v72, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v153, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v87, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v121, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v155, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v74, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v156, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v158, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v75, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v159, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v161, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v162, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v164, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v165, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v167, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v168, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v170, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v172, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v173, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v174, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v175, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v77, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v176, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v78, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v177, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v79, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v180, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v183, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v124, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v122, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r4v78, types: [com.google.android.gms.internal.measurement.n2, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v149, types: [com.google.android.gms.internal.measurement.n2, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v30, types: [int] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0308, code lost:
        r11 = r48;
        r4 = r8;
        r8 = r10;
        r18 = r14;
        r3 = r15;
        r2 = r16;
        r16 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0383, code lost:
        r10 = r47;
        r11 = r48;
        r4 = r8;
        r18 = r14;
        r16 = r20;
        r8 = r3;
        r3 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03b4, code lost:
        r29 = r46;
        r11 = r1;
        r40 = r4;
        r4 = r7;
        r10 = r8;
        r16 = r20;
        r37 = r25;
        r1 = r48;
        r8 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x04ab, code lost:
        r24 = r13;
        r13 = r0;
        r0 = r44;
        r41 = r8;
        r8 = r1;
        r1 = r41;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x04c4, code lost:
        r41 = r8;
        r8 = r1;
        r1 = r41;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0526, code lost:
        r24 = r13;
        r13 = r0;
        r0 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x0609, code lost:
        r13 = r1;
        r1 = r8;
        r8 = r43;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0612, code lost:
        r24 = r13;
        r13 = r1;
        r1 = r8;
        r8 = r43;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0718, code lost:
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0790, code lost:
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x07b1, code lost:
        r2 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:376:0x096c, code lost:
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x096d, code lost:
        if (r2 == r13) goto L_0x097c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:378:0x096f, code lost:
        r4 = r1;
        r1 = r8;
        r10 = r11;
        r18 = r14;
        r3 = r15;
        r16 = r20;
        r8 = r46;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:379:0x097c, code lost:
        r10 = r1;
        r4 = r2;
        r11 = r8;
        r16 = r20;
        r40 = r36;
        r8 = r46;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:431:0x0b14, code lost:
        r40 = r36;
        r8 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:439:0x0b7a, code lost:
        r46 = r10;
        r40 = r36;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0131, code lost:
        r4 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:441:0x0b82, code lost:
        r46 = r10;
        r40 = r36;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:458:0x0bf0, code lost:
        r40 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:459:0x0bf2, code lost:
        r46 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:463:0x0c13, code lost:
        r40 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:464:0x0c15, code lost:
        r46 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:481:0x0c8b, code lost:
        r2 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:489:0x0cb7, code lost:
        r2 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x016e, code lost:
        r4 = r19;
        r3 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:508:0x0d97, code lost:
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:509:0x0d98, code lost:
        if (r2 == r13) goto L_0x0da1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:510:0x0d9a, code lost:
        r4 = r46;
        r10 = r47;
        r1 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:511:0x0da1, code lost:
        r10 = r46;
        r1 = r48;
        r4 = r2;
        r16 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:521:0x0df4, code lost:
        if (r3 == 1048575) goto L_0x0dfa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:522:0x0df6, code lost:
        r8.putInt(r0, (long) r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:523:0x0dfa, code lost:
        r3 = r11.f13205g;
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:525:0x0e00, code lost:
        if (r3 >= r11.f13206h) goto L_0x0e94;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:526:0x0e02, code lost:
        r5 = r11.f13204f[r3];
        r6 = r32[r5];
        r7 = com.google.android.gms.internal.measurement.R2.o((long) (r11.E(r5) & 1048575), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:527:0x0e15, code lost:
        if (r7 == null) goto L_0x0e8e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:528:0x0e17, code lost:
        r9 = r11.z(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:529:0x0e1b, code lost:
        if (r9 == null) goto L_0x0e8e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:530:0x0e1d, code lost:
        r5 = r5 / 3;
        r5 = ((com.google.android.gms.internal.measurement.C0629w2) r29[r5 + r5]).d();
        r7 = ((com.google.android.gms.internal.measurement.C0634x2) r7).entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:532:0x0e36, code lost:
        if (r7.hasNext() == false) goto L_0x0e8e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:533:0x0e38, code lost:
        r10 = (java.util.Map.Entry) r7.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:534:0x0e4c, code lost:
        if (r9.a(((java.lang.Integer) r10.getValue()).intValue()) != false) goto L_0x0e32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:535:0x0e4e, code lost:
        if (r4 != null) goto L_0x0e57;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:536:0x0e50, code lost:
        r24.getClass();
        r4 = com.google.android.gms.internal.measurement.C0545f2.d(r44);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:537:0x0e57, code lost:
        r12 = com.google.android.gms.internal.measurement.C0629w2.b(r5, r10.getKey(), r10.getValue());
        r13 = com.google.android.gms.internal.measurement.Y1.f13388c;
        r13 = new byte[r12];
        r15 = new com.google.android.gms.internal.measurement.Z1(r13, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:539:?, code lost:
        com.google.android.gms.internal.measurement.C0629w2.a(r15, r5, r10.getKey(), r10.getValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0197, code lost:
        r10 = r47;
        r11 = r48;
        r4 = r8;
        r18 = r14;
        r3 = r15;
        r16 = r20;
        r8 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:540:0x0e77, code lost:
        r4.d((r6 << 3) | 2, a.C0252a.D(r15, r13));
        r7.remove();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:541:0x0e87, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:543:0x0e8d, code lost:
        throw new java.lang.RuntimeException(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:544:0x0e8e, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:545:0x0e94, code lost:
        if (r4 == null) goto L_0x0e9a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:546:0x0e96, code lost:
        ((com.google.android.gms.internal.measurement.C0555h2) r0).zzc = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:547:0x0e9a, code lost:
        if (r1 != 0) goto L_0x0ea9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:549:0x0e9e, code lost:
        if (r2 != r47) goto L_0x0ea1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:551:0x0ea8, code lost:
        throw new com.google.android.gms.internal.measurement.C0600q2(r37);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:552:0x0ea9, code lost:
        r3 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:553:0x0ead, code lost:
        if (r2 > r47) goto L_0x0eb2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:554:0x0eaf, code lost:
        if (r14 != r1) goto L_0x0eb2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:555:0x0eb1, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:557:0x0eb7, code lost:
        throw new com.google.android.gms.internal.measurement.C0600q2(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x020f, code lost:
        r3 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0244, code lost:
        r18 = r14;
        r3 = r15;
        r16 = r20;
     */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r2v55, types: [int, byte] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x0648  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x06f1  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0749  */
    /* JADX WARNING: Removed duplicated region for block: B:607:0x067a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:613:0x0718 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:615:0x0718 A[SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int t(java.lang.Object r44, byte[] r45, int r46, int r47, int r48, com.google.android.gms.internal.measurement.V1 r49) {
        /*
            r43 = this;
            r1 = r43
            r0 = r44
            r9 = r45
            r10 = r47
            r11 = r48
            r12 = r49
            r15 = 1
            boolean r2 = j(r44)
            if (r2 == 0) goto L_0x0eb8
            sun.misc.Unsafe r8 = f13198k
            r2 = r46
            r3 = -1
            r4 = 0
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r17 = 0
            r18 = 0
        L_0x0020:
            int[] r13 = r1.f13199a
            java.lang.Object[] r5 = r1.f13200b
            com.google.android.gms.internal.measurement.f2 r6 = r1.f13207i
            java.lang.String r7 = "Failed to parse the message."
            r22 = 0
            if (r2 >= r10) goto L_0x0dde
            int r14 = r2 + 1
            byte r2 = r9[r2]
            if (r2 >= 0) goto L_0x003d
            int r2 = Q2.e.H(r2, r9, r14, r12)
            int r14 = r12.f13359a
            r18 = r14
            r14 = r2
        L_0x003b:
            r2 = 3
            goto L_0x0040
        L_0x003d:
            r18 = r2
            goto L_0x003b
        L_0x0040:
            int r15 = r18 >>> 3
            int r2 = r1.f13202d
            r46 = r5
            int r5 = r1.f13201c
            if (r15 <= r3) goto L_0x0059
            r3 = 3
            int r4 = r4 / r3
            if (r15 < r5) goto L_0x0055
            if (r15 > r2) goto L_0x0055
            int r2 = r1.r(r15, r4)
            goto L_0x0056
        L_0x0055:
            r2 = -1
        L_0x0056:
            r4 = r2
            r5 = 0
            goto L_0x0066
        L_0x0059:
            if (r15 < r5) goto L_0x0064
            if (r15 > r2) goto L_0x0064
            r5 = 0
            int r2 = r1.r(r15, r5)
            r4 = r2
            goto L_0x0066
        L_0x0064:
            r5 = 0
            r4 = -1
        L_0x0066:
            com.google.android.gms.internal.measurement.M2 r3 = com.google.android.gms.internal.measurement.M2.f13286f
            r2 = -1
            if (r4 != r2) goto L_0x0084
            r29 = r46
            r40 = r3
            r24 = r6
            r37 = r7
            r32 = r13
            r4 = r14
            r14 = r18
            r10 = 0
            r21 = -1
            r33 = 0
            r41 = r11
            r11 = r1
            r1 = r41
            goto L_0x0da8
        L_0x0084:
            r2 = r18 & 7
            r21 = 1
            int r24 = r4 + 1
            r5 = r13[r24]
            r24 = r6
            int r6 = F(r5)
            r25 = r7
            r19 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r19
            long r10 = (long) r7
            r26 = 536870912(0x20000000, float:1.0842022E-19)
            r27 = 0
            java.lang.String r7 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r30 = r7
            java.lang.String r7 = ""
            r31 = r7
            r7 = 17
            if (r6 > r7) goto L_0x03c4
            r7 = 2
            int r29 = r4 + 2
            r7 = r13[r29]
            int r29 = r7 >>> 20
            r23 = 1
            int r29 = r23 << r29
            r32 = r13
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r13
            r19 = r3
            r3 = r16
            r16 = r14
            if (r7 == r3) goto L_0x00db
            if (r3 == r13) goto L_0x00ce
            long r13 = (long) r3
            r3 = r17
            r8.putInt(r0, r13, r3)
            r13 = 1048575(0xfffff, float:1.469367E-39)
        L_0x00ce:
            if (r7 != r13) goto L_0x00d2
            r3 = 0
            goto L_0x00d7
        L_0x00d2:
            long r13 = (long) r7
            int r3 = r8.getInt(r0, r13)
        L_0x00d7:
            r17 = r3
            r13 = r7
            goto L_0x00de
        L_0x00db:
            r13 = r17
            r13 = r3
        L_0x00de:
            switch(r6) {
                case 0: goto L_0x0390;
                case 1: goto L_0x0360;
                case 2: goto L_0x0338;
                case 3: goto L_0x0338;
                case 4: goto L_0x0318;
                case 5: goto L_0x02e2;
                case 6: goto L_0x02c1;
                case 7: goto L_0x029a;
                case 8: goto L_0x024b;
                case 9: goto L_0x0212;
                case 10: goto L_0x01ef;
                case 11: goto L_0x0318;
                case 12: goto L_0x01a5;
                case 13: goto L_0x02c1;
                case 14: goto L_0x02e2;
                case 15: goto L_0x0174;
                case 16: goto L_0x0135;
                default: goto L_0x00e1;
            }
        L_0x00e1:
            r3 = 3
            if (r2 != r3) goto L_0x0122
            r17 = r17 | r29
            java.lang.Object r10 = r1.A(r4, r0)
            int r2 = r15 << 3
            r7 = r2 | 4
            com.google.android.gms.internal.measurement.I2 r3 = r1.y(r4)
            r14 = r18
            r6 = -1
            r2 = r10
            r11 = r4
            r4 = r45
            r20 = r13
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r18 = 0
            r5 = r16
            r21 = -1
            r6 = r47
            r33 = 0
            r34 = r8
            r8 = r49
            int r2 = Q2.e.P(r2, r3, r4, r5, r6, r7, r8)
            r1.B(r0, r10, r11)
            r10 = r47
            r4 = r11
            r18 = r14
            r3 = r15
            r16 = r20
            r8 = r34
        L_0x011d:
            r15 = 1
        L_0x011e:
            r11 = r48
            goto L_0x0020
        L_0x0122:
            r20 = r13
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r3 = r8
            r7 = r16
            r8 = r4
        L_0x0131:
            r4 = r19
            goto L_0x03b4
        L_0x0135:
            r34 = r8
            r20 = r13
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            if (r2 != 0) goto L_0x016c
            r17 = r17 | r29
            r7 = r16
            int r16 = Q2.e.I(r9, r7, r12)
            long r2 = r12.f13360b
            long r6 = android.support.v4.media.session.i.D(r2)
            r2 = r34
            r3 = r44
            r4 = r10
            r2.putLong(r3, r4, r6)
            r10 = r47
            r11 = r48
            r4 = r8
            r18 = r14
            r3 = r15
            r2 = r16
            r16 = r20
            r8 = r34
        L_0x0169:
            r15 = 1
            goto L_0x0020
        L_0x016c:
            r7 = r16
        L_0x016e:
            r4 = r19
            r3 = r34
            goto L_0x03b4
        L_0x0174:
            r34 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            if (r2 != 0) goto L_0x016e
            r17 = r17 | r29
            int r2 = Q2.e.F(r9, r7, r12)
            int r3 = r12.f13359a
            int r3 = android.support.v4.media.session.i.C(r3)
            r6 = r34
            r6.putInt(r0, r10, r3)
        L_0x0197:
            r10 = r47
            r11 = r48
            r4 = r8
            r18 = r14
            r3 = r15
            r16 = r20
            r15 = 1
            r8 = r6
            goto L_0x0020
        L_0x01a5:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            if (r2 != 0) goto L_0x01ec
            int r2 = Q2.e.F(r9, r7, r12)
            int r3 = r12.f13359a
            com.google.android.gms.internal.measurement.k2 r4 = r1.z(r8)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 & r7
            if (r5 == 0) goto L_0x01e6
            if (r4 == 0) goto L_0x01e6
            boolean r4 = r4.a(r3)
            if (r4 == 0) goto L_0x01ce
            goto L_0x01e6
        L_0x01ce:
            r4 = r0
            com.google.android.gms.internal.measurement.h2 r4 = (com.google.android.gms.internal.measurement.C0555h2) r4
            com.google.android.gms.internal.measurement.M2 r5 = r4.zzc
            r10 = r19
            if (r5 != r10) goto L_0x01dd
            com.google.android.gms.internal.measurement.M2 r5 = com.google.android.gms.internal.measurement.M2.a()
            r4.zzc = r5
        L_0x01dd:
            long r3 = (long) r3
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r5.d(r14, r3)
            goto L_0x0197
        L_0x01e6:
            r17 = r17 | r29
            r6.putInt(r0, r10, r3)
            goto L_0x0197
        L_0x01ec:
            r3 = r6
            goto L_0x0131
        L_0x01ef:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r3 = 2
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r3) goto L_0x020f
            r17 = r17 | r29
            int r2 = Q2.e.M(r9, r7, r12)
            java.lang.Object r4 = r12.f13361c
            r6.putObject(r0, r10, r4)
            goto L_0x0197
        L_0x020f:
            r3 = r6
            goto L_0x03b4
        L_0x0212:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r3 = 2
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r3) goto L_0x020f
            r17 = r17 | r29
            java.lang.Object r10 = r1.A(r8, r0)
            com.google.android.gms.internal.measurement.I2 r3 = r1.y(r8)
            r2 = r10
            r4 = r45
            r5 = r7
            r11 = r6
            r6 = r47
            r7 = r49
            int r2 = Q2.e.O(r2, r3, r4, r5, r6, r7)
            r1.B(r0, r10, r8)
            r10 = r47
            r4 = r8
            r8 = r11
        L_0x0244:
            r18 = r14
            r3 = r15
            r16 = r20
            goto L_0x011d
        L_0x024b:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r3 = 2
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r3) goto L_0x020f
            r2 = r5 & r26
            if (r2 == 0) goto L_0x026d
            r2 = r17 | r29
            int r3 = Q2.e.L(r9, r7, r12)
            r17 = r2
            r2 = r3
            goto L_0x028b
        L_0x026d:
            int r2 = Q2.e.F(r9, r7, r12)
            int r3 = r12.f13359a
            if (r3 < 0) goto L_0x0292
            r4 = r17 | r29
            if (r3 != 0) goto L_0x0280
            r5 = r31
            r12.f13361c = r5
        L_0x027d:
            r17 = r4
            goto L_0x028b
        L_0x0280:
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r7 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            r5.<init>(r9, r2, r3, r7)
            r12.f13361c = r5
            int r2 = r2 + r3
            goto L_0x027d
        L_0x028b:
            java.lang.Object r3 = r12.f13361c
            r6.putObject(r0, r10, r3)
            goto L_0x0197
        L_0x0292:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r2 = r30
            r0.<init>(r2)
            throw r0
        L_0x029a:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != 0) goto L_0x020f
            r17 = r17 | r29
            int r2 = Q2.e.I(r9, r7, r12)
            long r3 = r12.f13360b
            int r5 = (r3 > r27 ? 1 : (r3 == r27 ? 0 : -1))
            if (r5 == 0) goto L_0x02bb
            r7 = 1
            goto L_0x02bc
        L_0x02bb:
            r7 = 0
        L_0x02bc:
            com.google.android.gms.internal.measurement.R2.j(r0, r10, r7)
            goto L_0x0197
        L_0x02c1:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r3 = 5
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r3) goto L_0x020f
            int r2 = r7 + 4
            r17 = r17 | r29
            int r3 = Q2.e.J(r9, r7)
            r6.putInt(r0, r10, r3)
            goto L_0x0197
        L_0x02e2:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r3 = 1
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r3) goto L_0x020f
            int r16 = r7 + 8
            r17 = r17 | r29
            long r24 = Q2.e.K(r9, r7)
            r2 = r6
            r3 = r44
            r4 = r10
            r10 = r6
            r6 = r24
            r2.putLong(r3, r4, r6)
        L_0x0308:
            r11 = r48
            r4 = r8
            r8 = r10
            r18 = r14
            r3 = r15
            r2 = r16
            r16 = r20
        L_0x0313:
            r15 = 1
            r10 = r47
            goto L_0x0020
        L_0x0318:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != 0) goto L_0x020f
            r17 = r17 | r29
            int r2 = Q2.e.F(r9, r7, r12)
            int r3 = r12.f13359a
            r6.putInt(r0, r10, r3)
            goto L_0x0197
        L_0x0338:
            r6 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != 0) goto L_0x020f
            r17 = r17 | r29
            int r16 = Q2.e.I(r9, r7, r12)
            long r4 = r12.f13360b
            r2 = r6
            r3 = r44
            r24 = r4
            r4 = r10
            r10 = r6
            r6 = r24
            r2.putLong(r3, r4, r6)
            goto L_0x0308
        L_0x0360:
            r3 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r5 = 5
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r5) goto L_0x03b4
            int r2 = r7 + 4
            r17 = r17 | r29
            int r4 = Q2.e.J(r9, r7)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            com.google.android.gms.internal.measurement.R2.l(r0, r10, r4)
        L_0x0383:
            r10 = r47
            r11 = r48
            r4 = r8
            r18 = r14
            r16 = r20
            r8 = r3
            r3 = r15
            goto L_0x0169
        L_0x0390:
            r3 = r8
            r20 = r13
            r7 = r16
            r14 = r18
            r5 = 1
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r21 = -1
            r33 = 0
            r8 = r4
            r4 = r19
            if (r2 != r5) goto L_0x03b4
            int r2 = r7 + 8
            r17 = r17 | r29
            long r4 = Q2.e.K(r9, r7)
            double r4 = java.lang.Double.longBitsToDouble(r4)
            com.google.android.gms.internal.measurement.R2.n(r0, r10, r4)
            goto L_0x0383
        L_0x03b4:
            r29 = r46
            r11 = r1
            r40 = r4
            r4 = r7
            r10 = r8
            r16 = r20
            r37 = r25
            r1 = r48
            r8 = r3
            goto L_0x0da8
        L_0x03c4:
            r32 = r13
            r7 = r14
            r14 = r18
            r21 = -1
            r33 = 0
            r18 = r3
            r13 = r8
            r3 = r30
            r8 = r4
            r4 = 27
            if (r6 != r4) goto L_0x0429
            r4 = 2
            if (r2 != r4) goto L_0x0417
            java.lang.Object r2 = r13.getObject(r0, r10)
            com.google.android.gms.internal.measurement.n2 r2 = (com.google.android.gms.internal.measurement.C0585n2) r2
            com.google.android.gms.internal.measurement.T1 r2 = (com.google.android.gms.internal.measurement.T1) r2
            boolean r3 = r2.a()
            if (r3 != 0) goto L_0x03f9
            int r3 = r2.size()
            if (r3 != 0) goto L_0x03f1
            r3 = 10
            goto L_0x03f2
        L_0x03f1:
            int r3 = r3 + r3
        L_0x03f2:
            com.google.android.gms.internal.measurement.n2 r2 = r2.t(r3)
            r13.putObject(r0, r10, r2)
        L_0x03f9:
            r10 = r2
            com.google.android.gms.internal.measurement.I2 r2 = r1.y(r8)
            r20 = r16
            r3 = r14
            r4 = r45
            r5 = r7
            r6 = r47
            r7 = r10
            r10 = r8
            r8 = r49
            int r2 = Q2.e.S(r2, r3, r4, r5, r6, r7, r8)
            r11 = r48
            r4 = r10
            r8 = r13
            r18 = r14
            r3 = r15
            goto L_0x0313
        L_0x0417:
            r20 = r16
            r29 = r46
            r11 = r47
            r10 = r8
            r38 = r13
            r36 = r18
            r1 = r25
            r13 = r7
            r18 = r15
            goto L_0x0ae4
        L_0x0429:
            r20 = r16
            r4 = 49
            r30 = r3
            java.lang.String r3 = "Protocol message had invalid UTF-8."
            r16 = r3
            java.lang.String r3 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            if (r6 > r4) goto L_0x0994
            long r4 = (long) r5
            java.lang.Object r26 = r13.getObject(r0, r10)
            com.google.android.gms.internal.measurement.n2 r26 = (com.google.android.gms.internal.measurement.C0585n2) r26
            r34 = r4
            r4 = r26
            com.google.android.gms.internal.measurement.T1 r4 = (com.google.android.gms.internal.measurement.T1) r4
            boolean r5 = r4.a()
            if (r5 != 0) goto L_0x0456
            int r5 = r4.size()
            int r5 = r5 + r5
            com.google.android.gms.internal.measurement.n2 r4 = r4.t(r5)
            r13.putObject(r0, r10, r4)
        L_0x0456:
            r10 = r4
            switch(r6) {
                case 18: goto L_0x0942;
                case 19: goto L_0x090c;
                case 20: goto L_0x08b9;
                case 21: goto L_0x08b9;
                case 22: goto L_0x0891;
                case 23: goto L_0x082c;
                case 24: goto L_0x07c8;
                case 25: goto L_0x0793;
                case 26: goto L_0x06b7;
                case 27: goto L_0x068b;
                case 28: goto L_0x061a;
                case 29: goto L_0x0891;
                case 30: goto L_0x0588;
                case 31: goto L_0x07c8;
                case 32: goto L_0x082c;
                case 33: goto L_0x052c;
                case 34: goto L_0x04cb;
                case 35: goto L_0x0942;
                case 36: goto L_0x090c;
                case 37: goto L_0x08b9;
                case 38: goto L_0x08b9;
                case 39: goto L_0x0891;
                case 40: goto L_0x082c;
                case 41: goto L_0x07c8;
                case 42: goto L_0x0793;
                case 43: goto L_0x0891;
                case 44: goto L_0x0588;
                case 45: goto L_0x07c8;
                case 46: goto L_0x082c;
                case 47: goto L_0x052c;
                case 48: goto L_0x04cb;
                default: goto L_0x045a;
            }
        L_0x045a:
            r4 = 3
            if (r2 != r4) goto L_0x04b7
            r2 = r14 & -8
            r11 = r2 | 4
            com.google.android.gms.internal.measurement.I2 r16 = r1.y(r8)
            r2 = r16
            r6 = r18
            r3 = r45
            r4 = r7
            r29 = r46
            r5 = r47
            r36 = r6
            r46 = r13
            r13 = r24
            r6 = r11
            r0 = r7
            r37 = r25
            r7 = r49
            int r2 = Q2.e.N(r2, r3, r4, r5, r6, r7)
            java.lang.Object r3 = r12.f13361c
            r10.add(r3)
            r7 = r47
        L_0x0487:
            if (r2 >= r7) goto L_0x04aa
            int r4 = Q2.e.F(r9, r2, r12)
            int r3 = r12.f13359a
            if (r14 != r3) goto L_0x04aa
            r2 = r16
            r3 = r45
            r5 = r47
            r6 = r11
            r18 = r11
            r11 = r7
            r7 = r49
            int r2 = Q2.e.N(r2, r3, r4, r5, r6, r7)
            java.lang.Object r3 = r12.f13361c
            r10.add(r3)
            r7 = r11
            r11 = r18
            goto L_0x0487
        L_0x04aa:
            r11 = r7
        L_0x04ab:
            r24 = r13
            r13 = r0
            r0 = r44
            r41 = r8
            r8 = r1
            r1 = r41
            goto L_0x096d
        L_0x04b7:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r0 = r44
            r13 = r7
        L_0x04c4:
            r41 = r8
            r8 = r1
            r1 = r41
            goto L_0x096c
        L_0x04cb:
            r29 = r46
            r11 = r47
            r0 = r7
            r46 = r13
            r36 = r18
            r13 = r24
            r37 = r25
            r4 = 2
            if (r2 != r4) goto L_0x04fd
            com.google.android.gms.internal.measurement.t2 r10 = (com.google.android.gms.internal.measurement.C0614t2) r10
            int r2 = Q2.e.F(r9, r0, r12)
            int r4 = r12.f13359a
            int r4 = r4 + r2
        L_0x04e4:
            if (r2 >= r4) goto L_0x04f4
            int r2 = Q2.e.I(r9, r2, r12)
            long r5 = r12.f13360b
            long r5 = android.support.v4.media.session.i.D(r5)
            r10.h(r5)
            goto L_0x04e4
        L_0x04f4:
            if (r2 != r4) goto L_0x04f7
            goto L_0x04ab
        L_0x04f7:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x04fd:
            if (r2 != 0) goto L_0x0526
            com.google.android.gms.internal.measurement.t2 r10 = (com.google.android.gms.internal.measurement.C0614t2) r10
            int r2 = Q2.e.I(r9, r0, r12)
            long r3 = r12.f13360b
            long r3 = android.support.v4.media.session.i.D(r3)
            r10.h(r3)
        L_0x050e:
            if (r2 >= r11) goto L_0x04ab
            int r3 = Q2.e.F(r9, r2, r12)
            int r4 = r12.f13359a
            if (r14 != r4) goto L_0x04ab
            int r2 = Q2.e.I(r9, r3, r12)
            long r3 = r12.f13360b
            long r3 = android.support.v4.media.session.i.D(r3)
            r10.h(r3)
            goto L_0x050e
        L_0x0526:
            r24 = r13
            r13 = r0
            r0 = r44
            goto L_0x04c4
        L_0x052c:
            r29 = r46
            r11 = r47
            r0 = r7
            r46 = r13
            r36 = r18
            r13 = r24
            r37 = r25
            r4 = 2
            if (r2 != r4) goto L_0x055f
            com.google.android.gms.internal.measurement.i2 r10 = (com.google.android.gms.internal.measurement.C0560i2) r10
            int r2 = Q2.e.F(r9, r0, r12)
            int r4 = r12.f13359a
            int r4 = r4 + r2
        L_0x0545:
            if (r2 >= r4) goto L_0x0555
            int r2 = Q2.e.F(r9, r2, r12)
            int r5 = r12.f13359a
            int r5 = android.support.v4.media.session.i.C(r5)
            r10.h(r5)
            goto L_0x0545
        L_0x0555:
            if (r2 != r4) goto L_0x0559
            goto L_0x04ab
        L_0x0559:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x055f:
            if (r2 != 0) goto L_0x0526
            com.google.android.gms.internal.measurement.i2 r10 = (com.google.android.gms.internal.measurement.C0560i2) r10
            int r2 = Q2.e.F(r9, r0, r12)
            int r3 = r12.f13359a
            int r3 = android.support.v4.media.session.i.C(r3)
            r10.h(r3)
        L_0x0570:
            if (r2 >= r11) goto L_0x04ab
            int r3 = Q2.e.F(r9, r2, r12)
            int r4 = r12.f13359a
            if (r14 != r4) goto L_0x04ab
            int r2 = Q2.e.F(r9, r3, r12)
            int r3 = r12.f13359a
            int r3 = android.support.v4.media.session.i.C(r3)
            r10.h(r3)
            goto L_0x0570
        L_0x0588:
            r29 = r46
            r11 = r47
            r0 = r7
            r46 = r13
            r36 = r18
            r13 = r24
            r37 = r25
            r3 = 2
            if (r2 != r3) goto L_0x059d
            int r2 = Q2.e.R(r9, r0, r10, r12)
            goto L_0x05ac
        L_0x059d:
            if (r2 != 0) goto L_0x060f
            r2 = r14
            r3 = r45
            r4 = r0
            r5 = r47
            r6 = r10
            r7 = r49
            int r2 = Q2.e.Q(r2, r3, r4, r5, r6, r7)
        L_0x05ac:
            com.google.android.gms.internal.measurement.k2 r3 = r1.z(r8)
            com.google.android.gms.internal.measurement.f2 r4 = com.google.android.gms.internal.measurement.J2.f13263a
            if (r3 == 0) goto L_0x0600
            int r4 = r10.size()
            r6 = r22
            r5 = 0
            r7 = 0
        L_0x05bc:
            if (r7 >= r4) goto L_0x05f1
            java.lang.Object r16 = r10.get(r7)
            r18 = r0
            r0 = r16
            java.lang.Integer r0 = (java.lang.Integer) r0
            r16 = r2
            int r2 = r0.intValue()
            boolean r24 = r3.a(r2)
            if (r24 == 0) goto L_0x05e1
            if (r7 == r5) goto L_0x05d9
            r10.set(r5, r0)
        L_0x05d9:
            r0 = 1
            int r5 = r5 + r0
            r0 = r44
            r1 = r18
        L_0x05df:
            r2 = 1
            goto L_0x05ea
        L_0x05e1:
            r0 = r44
            r1 = r18
            java.lang.Object r6 = com.google.android.gms.internal.measurement.J2.c(r0, r15, r2, r6, r13)
            goto L_0x05df
        L_0x05ea:
            int r7 = r7 + r2
            r0 = r1
            r2 = r16
            r1 = r43
            goto L_0x05bc
        L_0x05f1:
            r1 = r0
            r16 = r2
            r0 = r44
            if (r5 == r4) goto L_0x0605
            java.util.List r2 = r10.subList(r5, r4)
            r2.clear()
            goto L_0x0605
        L_0x0600:
            r1 = r0
            r16 = r2
            r0 = r44
        L_0x0605:
            r24 = r13
            r2 = r16
        L_0x0609:
            r13 = r1
            r1 = r8
            r8 = r43
            goto L_0x096d
        L_0x060f:
            r1 = r0
            r0 = r44
        L_0x0612:
            r24 = r13
            r13 = r1
            r1 = r8
            r8 = r43
            goto L_0x096c
        L_0x061a:
            r29 = r46
            r11 = r47
            r1 = r7
            r46 = r13
            r36 = r18
            r13 = r24
            r37 = r25
            r4 = 2
            if (r2 != r4) goto L_0x0612
            int r2 = Q2.e.F(r9, r1, r12)
            int r4 = r12.f13359a
            if (r4 < 0) goto L_0x0683
            int r5 = r9.length
            int r5 = r5 - r2
            if (r4 > r5) goto L_0x067d
            if (r4 != 0) goto L_0x063e
            com.google.android.gms.internal.measurement.Y1 r4 = com.google.android.gms.internal.measurement.Y1.f13388c
            r10.add(r4)
            goto L_0x0646
        L_0x063e:
            com.google.android.gms.internal.measurement.Y1 r5 = com.google.android.gms.internal.measurement.Y1.f(r9, r2, r4)
            r10.add(r5)
        L_0x0645:
            int r2 = r2 + r4
        L_0x0646:
            if (r2 >= r11) goto L_0x067a
            int r4 = Q2.e.F(r9, r2, r12)
            int r5 = r12.f13359a
            if (r14 != r5) goto L_0x067a
            int r2 = Q2.e.F(r9, r4, r12)
            int r4 = r12.f13359a
            if (r4 < 0) goto L_0x0672
            int r5 = r9.length
            int r5 = r5 - r2
            if (r4 > r5) goto L_0x066c
            if (r4 != 0) goto L_0x0664
            com.google.android.gms.internal.measurement.Y1 r4 = com.google.android.gms.internal.measurement.Y1.f13388c
            r10.add(r4)
            goto L_0x0646
        L_0x0664:
            com.google.android.gms.internal.measurement.Y1 r5 = com.google.android.gms.internal.measurement.Y1.f(r9, r2, r4)
            r10.add(r5)
            goto L_0x0645
        L_0x066c:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0672:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r1 = r30
            r0.<init>(r1)
            throw r0
        L_0x067a:
            r24 = r13
            goto L_0x0609
        L_0x067d:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0683:
            r1 = r30
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r1)
            throw r0
        L_0x068b:
            r29 = r46
            r11 = r47
            r1 = r7
            r46 = r13
            r36 = r18
            r13 = r24
            r37 = r25
            r3 = 2
            if (r2 != r3) goto L_0x0612
            r7 = r1
            r1 = r43
            com.google.android.gms.internal.measurement.I2 r2 = r1.y(r8)
            r3 = r14
            r4 = r45
            r5 = r7
            r6 = r47
            r24 = r13
            r13 = r7
            r7 = r10
            r10 = r8
            r8 = r49
            int r2 = Q2.e.S(r2, r3, r4, r5, r6, r7, r8)
            r8 = r1
            r1 = r10
            goto L_0x096d
        L_0x06b7:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r3 = 2
            r13 = r7
            r7 = r8
            r8 = r1
            r1 = r30
            if (r2 != r3) goto L_0x0790
            r2 = 536870912(0x20000000, double:2.652494739E-315)
            long r2 = r34 & r2
            int r4 = (r2 > r27 ? 1 : (r2 == r27 ? 0 : -1))
            if (r4 != 0) goto L_0x0721
            int r2 = Q2.e.F(r9, r13, r12)
            int r3 = r12.f13359a
            if (r3 < 0) goto L_0x071b
            if (r3 != 0) goto L_0x06e2
            r4 = r31
            r10.add(r4)
            goto L_0x06ef
        L_0x06e2:
            r4 = r31
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r6 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            r5.<init>(r9, r2, r3, r6)
            r10.add(r5)
        L_0x06ee:
            int r2 = r2 + r3
        L_0x06ef:
            if (r2 >= r11) goto L_0x0718
            int r3 = Q2.e.F(r9, r2, r12)
            int r5 = r12.f13359a
            if (r14 != r5) goto L_0x0718
            int r2 = Q2.e.F(r9, r3, r12)
            int r3 = r12.f13359a
            if (r3 < 0) goto L_0x0712
            if (r3 != 0) goto L_0x0707
            r10.add(r4)
            goto L_0x06ef
        L_0x0707:
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r6 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            r5.<init>(r9, r2, r3, r6)
            r10.add(r5)
            goto L_0x06ee
        L_0x0712:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r1)
            throw r0
        L_0x0718:
            r1 = r7
            goto L_0x096d
        L_0x071b:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r1)
            throw r0
        L_0x0721:
            r4 = r31
            int r2 = Q2.e.F(r9, r13, r12)
            int r3 = r12.f13359a
            if (r3 < 0) goto L_0x078a
            if (r3 != 0) goto L_0x0731
            r10.add(r4)
            goto L_0x0747
        L_0x0731:
            int r5 = r2 + r3
            boolean r6 = com.google.android.gms.internal.measurement.T2.a(r9, r2, r5)
            if (r6 == 0) goto L_0x0782
            java.lang.String r6 = new java.lang.String
            r18 = r5
            java.nio.charset.Charset r5 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            r6.<init>(r9, r2, r3, r5)
            r10.add(r6)
        L_0x0745:
            r2 = r18
        L_0x0747:
            if (r2 >= r11) goto L_0x0718
            int r3 = Q2.e.F(r9, r2, r12)
            int r5 = r12.f13359a
            if (r14 != r5) goto L_0x0718
            int r2 = Q2.e.F(r9, r3, r12)
            int r3 = r12.f13359a
            if (r3 < 0) goto L_0x077c
            if (r3 != 0) goto L_0x075f
            r10.add(r4)
            goto L_0x0747
        L_0x075f:
            int r5 = r2 + r3
            boolean r6 = com.google.android.gms.internal.measurement.T2.a(r9, r2, r5)
            if (r6 == 0) goto L_0x0774
            java.lang.String r6 = new java.lang.String
            r18 = r5
            java.nio.charset.Charset r5 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            r6.<init>(r9, r2, r3, r5)
            r10.add(r6)
            goto L_0x0745
        L_0x0774:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r1 = r16
            r0.<init>(r1)
            throw r0
        L_0x077c:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r1)
            throw r0
        L_0x0782:
            r1 = r16
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r1)
            throw r0
        L_0x078a:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r1)
            throw r0
        L_0x0790:
            r1 = r7
            goto L_0x096c
        L_0x0793:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r13 = r7
            r7 = r8
            r8 = r1
            r1 = 2
            if (r2 != r1) goto L_0x07be
            android.support.v4.media.session.h.u(r10)
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            int r2 = r2 + r1
            if (r1 < r2) goto L_0x07ba
            if (r1 != r2) goto L_0x07b4
        L_0x07b1:
            r2 = r1
            goto L_0x0718
        L_0x07b4:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x07ba:
            Q2.e.I(r9, r1, r12)
            throw r22
        L_0x07be:
            if (r2 == 0) goto L_0x07c1
            goto L_0x0790
        L_0x07c1:
            android.support.v4.media.session.h.u(r10)
            Q2.e.I(r9, r13, r12)
            throw r22
        L_0x07c8:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r13 = r7
            r7 = r8
            r8 = r1
            r1 = 2
            if (r2 != r1) goto L_0x080a
            com.google.android.gms.internal.measurement.i2 r10 = (com.google.android.gms.internal.measurement.C0560i2) r10
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            int r4 = r1 + r2
            int r5 = r9.length
            if (r4 > r5) goto L_0x0804
            int r5 = r10.size()
            int r2 = r2 / 4
            int r2 = r2 + r5
            r10.i(r2)
        L_0x07ef:
            if (r1 >= r4) goto L_0x07fb
            int r2 = Q2.e.J(r9, r1)
            r10.h(r2)
            int r1 = r1 + 4
            goto L_0x07ef
        L_0x07fb:
            if (r1 != r4) goto L_0x07fe
            goto L_0x07b1
        L_0x07fe:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0804:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x080a:
            r1 = 5
            if (r2 != r1) goto L_0x0790
            int r1 = r13 + 4
            com.google.android.gms.internal.measurement.i2 r10 = (com.google.android.gms.internal.measurement.C0560i2) r10
            int r2 = Q2.e.J(r9, r13)
            r10.h(r2)
        L_0x0818:
            if (r1 >= r11) goto L_0x07b1
            int r2 = Q2.e.F(r9, r1, r12)
            int r3 = r12.f13359a
            if (r14 != r3) goto L_0x07b1
            int r1 = Q2.e.J(r9, r2)
            r10.h(r1)
            int r1 = r2 + 4
            goto L_0x0818
        L_0x082c:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r13 = r7
            r7 = r8
            r8 = r1
            r1 = 2
            if (r2 != r1) goto L_0x086f
            com.google.android.gms.internal.measurement.t2 r10 = (com.google.android.gms.internal.measurement.C0614t2) r10
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            int r4 = r1 + r2
            int r5 = r9.length
            if (r4 > r5) goto L_0x0869
            int r5 = r10.size()
            int r2 = r2 / 8
            int r2 = r2 + r5
            r10.i(r2)
        L_0x0853:
            if (r1 >= r4) goto L_0x085f
            long r5 = Q2.e.K(r9, r1)
            r10.h(r5)
            int r1 = r1 + 8
            goto L_0x0853
        L_0x085f:
            if (r1 != r4) goto L_0x0863
            goto L_0x07b1
        L_0x0863:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0869:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x086f:
            r1 = 1
            if (r2 != r1) goto L_0x0790
            int r1 = r13 + 8
            com.google.android.gms.internal.measurement.t2 r10 = (com.google.android.gms.internal.measurement.C0614t2) r10
            long r2 = Q2.e.K(r9, r13)
            r10.h(r2)
        L_0x087d:
            if (r1 >= r11) goto L_0x07b1
            int r2 = Q2.e.F(r9, r1, r12)
            int r3 = r12.f13359a
            if (r14 != r3) goto L_0x07b1
            long r3 = Q2.e.K(r9, r2)
            r10.h(r3)
            int r1 = r2 + 8
            goto L_0x087d
        L_0x0891:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r13 = r7
            r7 = r8
            r8 = r1
            r1 = 2
            if (r2 != r1) goto L_0x08a7
            int r1 = Q2.e.R(r9, r13, r10, r12)
            goto L_0x07b1
        L_0x08a7:
            if (r2 != 0) goto L_0x0790
            r2 = r14
            r3 = r45
            r4 = r13
            r5 = r47
            r6 = r10
            r1 = r7
            r7 = r49
            int r2 = Q2.e.Q(r2, r3, r4, r5, r6, r7)
            goto L_0x096d
        L_0x08b9:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r4 = 2
            r13 = r7
            r41 = r8
            r8 = r1
            r1 = r41
            if (r2 != r4) goto L_0x08eb
            com.google.android.gms.internal.measurement.t2 r10 = (com.google.android.gms.internal.measurement.C0614t2) r10
            int r2 = Q2.e.F(r9, r13, r12)
            int r4 = r12.f13359a
            int r4 = r4 + r2
        L_0x08d5:
            if (r2 >= r4) goto L_0x08e1
            int r2 = Q2.e.I(r9, r2, r12)
            long r5 = r12.f13360b
            r10.h(r5)
            goto L_0x08d5
        L_0x08e1:
            if (r2 != r4) goto L_0x08e5
            goto L_0x096d
        L_0x08e5:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x08eb:
            if (r2 != 0) goto L_0x096c
            com.google.android.gms.internal.measurement.t2 r10 = (com.google.android.gms.internal.measurement.C0614t2) r10
            int r2 = Q2.e.I(r9, r13, r12)
            long r3 = r12.f13360b
            r10.h(r3)
        L_0x08f8:
            if (r2 >= r11) goto L_0x096d
            int r3 = Q2.e.F(r9, r2, r12)
            int r4 = r12.f13359a
            if (r14 != r4) goto L_0x096d
            int r2 = Q2.e.I(r9, r3, r12)
            long r3 = r12.f13360b
            r10.h(r3)
            goto L_0x08f8
        L_0x090c:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r4 = 2
            r13 = r7
            r41 = r8
            r8 = r1
            r1 = r41
            if (r2 != r4) goto L_0x0933
            android.support.v4.media.session.h.u(r10)
            int r0 = Q2.e.F(r9, r13, r12)
            int r1 = r12.f13359a
            int r0 = r0 + r1
            int r1 = r9.length
            if (r0 <= r1) goto L_0x0932
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0932:
            throw r22
        L_0x0933:
            r3 = 5
            if (r2 == r3) goto L_0x0937
            goto L_0x096c
        L_0x0937:
            android.support.v4.media.session.h.u(r10)
            int r0 = Q2.e.J(r9, r13)
            java.lang.Float.intBitsToFloat(r0)
            throw r22
        L_0x0942:
            r29 = r46
            r11 = r47
            r46 = r13
            r36 = r18
            r37 = r25
            r4 = 2
            r13 = r7
            r41 = r8
            r8 = r1
            r1 = r41
            if (r2 != r4) goto L_0x0969
            android.support.v4.media.session.h.u(r10)
            int r0 = Q2.e.F(r9, r13, r12)
            int r1 = r12.f13359a
            int r0 = r0 + r1
            int r1 = r9.length
            if (r0 <= r1) goto L_0x0968
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0968:
            throw r22
        L_0x0969:
            r3 = 1
            if (r2 == r3) goto L_0x0989
        L_0x096c:
            r2 = r13
        L_0x096d:
            if (r2 == r13) goto L_0x097c
            r4 = r1
            r1 = r8
            r10 = r11
            r18 = r14
            r3 = r15
            r16 = r20
            r15 = 1
            r8 = r46
            goto L_0x011e
        L_0x097c:
            r10 = r1
            r4 = r2
            r11 = r8
            r16 = r20
            r40 = r36
            r8 = r46
        L_0x0985:
            r1 = r48
            goto L_0x0da8
        L_0x0989:
            android.support.v4.media.session.h.u(r10)
            long r0 = Q2.e.K(r9, r13)
            java.lang.Double.longBitsToDouble(r0)
            throw r22
        L_0x0994:
            r29 = r46
            r46 = r13
            r36 = r18
            r37 = r25
            r4 = r31
            r13 = r7
            r41 = r10
            r11 = r47
            r10 = r8
            r7 = r41
            r1 = 50
            if (r6 != r1) goto L_0x0af5
            r1 = 2
            if (r2 != r1) goto L_0x0ade
            r1 = 3
            int r2 = r10 / 3
            int r2 = r2 + r2
            r1 = r29[r2]
            r6 = r46
            java.lang.Object r2 = r6.getObject(r0, r7)
            r5 = r2
            com.google.android.gms.internal.measurement.x2 r5 = (com.google.android.gms.internal.measurement.C0634x2) r5
            boolean r5 = r5.d()
            if (r5 != 0) goto L_0x09d1
            com.google.android.gms.internal.measurement.x2 r5 = com.google.android.gms.internal.measurement.C0634x2.a()
            com.google.android.gms.internal.measurement.x2 r5 = r5.b()
            com.google.android.gms.internal.measurement.C0545f2.c(r5, r2)
            r6.putObject(r0, r7, r5)
            r2 = r5
        L_0x09d1:
            com.google.android.gms.internal.measurement.w2 r1 = (com.google.android.gms.internal.measurement.C0629w2) r1
            com.google.android.gms.internal.measurement.t r1 = r1.d()
            r8 = r2
            com.google.android.gms.internal.measurement.x2 r8 = (com.google.android.gms.internal.measurement.C0634x2) r8
            int r2 = Q2.e.F(r9, r13, r12)
            int r5 = r12.f13359a
            if (r5 < 0) goto L_0x0ad8
            int r7 = r11 - r2
            if (r5 > r7) goto L_0x0ad8
            int r7 = r2 + r5
            r1.getClass()
            r3 = r4
            r5 = r3
        L_0x09ed:
            if (r2 >= r7) goto L_0x0a9e
            r46 = r3
            r16 = r5
            r3 = 1
            int r5 = r2 + 1
            byte r2 = r9[r2]
            if (r2 >= 0) goto L_0x0a08
            int r2 = Q2.e.H(r2, r9, r5, r12)
            int r5 = r12.f13359a
            r18 = 3
            r41 = r5
            r5 = r2
            r2 = r41
            goto L_0x0a0a
        L_0x0a08:
            r18 = 3
        L_0x0a0a:
            int r3 = r2 >>> 3
            r34 = r6
            r6 = r2 & 7
            r18 = r7
            r7 = 1
            if (r3 == r7) goto L_0x0a6f
            r7 = 2
            if (r3 == r7) goto L_0x0a28
            r3 = r46
            r39 = r4
            r0 = r16
            r38 = r34
            r41 = r18
            r18 = r15
            r15 = r41
            goto L_0x0a99
        L_0x0a28:
            java.lang.Object r3 = r1.f13628b
            r7 = r3
            com.google.android.gms.internal.measurement.U2 r7 = (com.google.android.gms.internal.measurement.U2) r7
            int r3 = r7.b()
            if (r6 != r3) goto L_0x0a60
            java.lang.Class r6 = r4.getClass()
            r2 = r45
            r3 = r5
            r25 = r4
            r4 = r47
            r0 = r16
            r5 = r7
            r7 = r34
            r38 = r7
            r39 = r25
            r41 = r18
            r18 = r15
            r15 = r41
            r7 = r49
            int r2 = s(r2, r3, r4, r5, r6, r7)
            java.lang.Object r3 = r12.f13361c
        L_0x0a55:
            r5 = r0
        L_0x0a56:
            r7 = r15
            r15 = r18
            r6 = r38
            r4 = r39
            r0 = r44
            goto L_0x09ed
        L_0x0a60:
            r39 = r4
            r0 = r16
            r38 = r34
            r41 = r18
            r18 = r15
            r15 = r41
        L_0x0a6c:
            r3 = r46
            goto L_0x0a99
        L_0x0a6f:
            r39 = r4
            r0 = r16
            r38 = r34
            r41 = r18
            r18 = r15
            r15 = r41
            java.lang.Object r3 = r1.f13627a
            r7 = r3
            com.google.android.gms.internal.measurement.U2 r7 = (com.google.android.gms.internal.measurement.U2) r7
            int r3 = r7.b()
            if (r6 != r3) goto L_0x0a6c
            r6 = 0
            r2 = r45
            r0 = r46
            r3 = r5
            r4 = r47
            r5 = r7
            r7 = r49
            int r2 = s(r2, r3, r4, r5, r6, r7)
            java.lang.Object r5 = r12.f13361c
            r3 = r0
            goto L_0x0a56
        L_0x0a99:
            int r2 = Q2.e.U(r2, r9, r5, r11, r12)
            goto L_0x0a55
        L_0x0a9e:
            r0 = r5
            r38 = r6
            r18 = r15
            r15 = r7
            if (r2 != r15) goto L_0x0ad0
            r8.put(r0, r3)
            if (r15 == r13) goto L_0x0abf
            r1 = r43
            r0 = r44
            r4 = r10
            r10 = r11
            r2 = r15
            r3 = r18
            r16 = r20
            r8 = r38
            r15 = 1
            r11 = r48
            r18 = r14
            goto L_0x0020
        L_0x0abf:
            r11 = r43
            r0 = r44
            r1 = r48
            r4 = r15
            r15 = r18
            r16 = r20
            r40 = r36
            r8 = r38
            goto L_0x0da8
        L_0x0ad0:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r1 = r37
            r0.<init>(r1)
            throw r0
        L_0x0ad8:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0ade:
            r38 = r46
            r18 = r15
            r1 = r37
        L_0x0ae4:
            r11 = r43
            r0 = r44
            r37 = r1
            r4 = r13
            r15 = r18
            r16 = r20
            r40 = r36
            r8 = r38
            goto L_0x0985
        L_0x0af5:
            r38 = r46
            r39 = r4
            r18 = r15
            r1 = r37
            r0 = 2
            int r4 = r10 + 2
            r0 = r32[r4]
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r3
            long r3 = (long) r0
            switch(r6) {
                case 51: goto L_0x0d6f;
                case 52: goto L_0x0d47;
                case 53: goto L_0x0d23;
                case 54: goto L_0x0d23;
                case 55: goto L_0x0d00;
                case 56: goto L_0x0cdd;
                case 57: goto L_0x0cba;
                case 58: goto L_0x0c8e;
                case 59: goto L_0x0c43;
                case 60: goto L_0x0c19;
                case 61: goto L_0x0bf6;
                case 62: goto L_0x0d00;
                case 63: goto L_0x0bab;
                case 64: goto L_0x0cba;
                case 65: goto L_0x0cdd;
                case 66: goto L_0x0b88;
                case 67: goto L_0x0b55;
                case 68: goto L_0x0b1a;
                default: goto L_0x0b0a;
            }
        L_0x0b0a:
            r11 = r43
            r0 = r44
            r37 = r1
            r46 = r10
            r15 = r18
        L_0x0b14:
            r40 = r36
            r8 = r38
            goto L_0x0d97
        L_0x0b1a:
            r0 = 3
            if (r2 != r0) goto L_0x0b4a
            r0 = r14 & -8
            r7 = r0 | 4
            r8 = r43
            r0 = r44
            r15 = r18
            java.lang.Object r6 = r8.C(r0, r15, r10)
            com.google.android.gms.internal.measurement.I2 r3 = r8.y(r10)
            r2 = r6
            r4 = r45
            r5 = r13
            r37 = r1
            r1 = r6
            r6 = r47
            r11 = r8
            r8 = r49
            int r2 = Q2.e.P(r2, r3, r4, r5, r6, r7, r8)
            r11.D(r15, r10, r0, r1)
            r46 = r10
            r40 = r36
            r8 = r38
            goto L_0x0d98
        L_0x0b4a:
            r11 = r43
            r0 = r44
            r37 = r1
            r15 = r18
            r46 = r10
            goto L_0x0b14
        L_0x0b55:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r15 = r18
            if (r2 != 0) goto L_0x0b80
            int r1 = Q2.e.I(r9, r13, r12)
            r46 = r1
            long r1 = r12.f13360b
            long r1 = android.support.v4.media.session.i.D(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r8 = r38
            r8.putObject(r0, r6, r1)
            r8.putInt(r0, r3, r15)
            r2 = r46
        L_0x0b7a:
            r46 = r10
            r40 = r36
            goto L_0x0d98
        L_0x0b80:
            r8 = r38
        L_0x0b82:
            r46 = r10
            r40 = r36
            goto L_0x0d97
        L_0x0b88:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r15 = r18
            r8 = r38
            if (r2 != 0) goto L_0x0b82
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            int r2 = android.support.v4.media.session.i.C(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
            r2 = r1
            goto L_0x0b7a
        L_0x0bab:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r15 = r18
            r8 = r38
            if (r2 != 0) goto L_0x0b82
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            com.google.android.gms.internal.measurement.k2 r5 = r11.z(r10)
            if (r5 == 0) goto L_0x0bca
            boolean r5 = r5.a(r2)
            if (r5 == 0) goto L_0x0bcd
        L_0x0bca:
            r5 = r36
            goto L_0x0be5
        L_0x0bcd:
            r3 = r0
            com.google.android.gms.internal.measurement.h2 r3 = (com.google.android.gms.internal.measurement.C0555h2) r3
            com.google.android.gms.internal.measurement.M2 r4 = r3.zzc
            r5 = r36
            if (r4 != r5) goto L_0x0bdc
            com.google.android.gms.internal.measurement.M2 r4 = com.google.android.gms.internal.measurement.M2.a()
            r3.zzc = r4
        L_0x0bdc:
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r4.d(r14, r2)
            goto L_0x0bef
        L_0x0be5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
        L_0x0bef:
            r2 = r1
        L_0x0bf0:
            r40 = r5
        L_0x0bf2:
            r46 = r10
            goto L_0x0d98
        L_0x0bf6:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r15 = r18
            r5 = r36
            r8 = r38
            r1 = 2
            if (r2 != r1) goto L_0x0c13
            int r2 = Q2.e.M(r9, r13, r12)
            java.lang.Object r1 = r12.f13361c
            r8.putObject(r0, r6, r1)
            r8.putInt(r0, r3, r15)
            goto L_0x0bf0
        L_0x0c13:
            r40 = r5
        L_0x0c15:
            r46 = r10
            goto L_0x0d97
        L_0x0c19:
            r11 = r43
            r0 = r44
            r37 = r1
            r15 = r18
            r5 = r36
            r8 = r38
            r1 = 2
            if (r2 != r1) goto L_0x0c13
            java.lang.Object r1 = r11.C(r0, r15, r10)
            com.google.android.gms.internal.measurement.I2 r3 = r11.y(r10)
            r2 = r1
            r4 = r45
            r7 = r5
            r5 = r13
            r6 = r47
            r40 = r7
            r7 = r49
            int r2 = Q2.e.O(r2, r3, r4, r5, r6, r7)
            r11.D(r15, r10, r0, r1)
            goto L_0x0bf2
        L_0x0c43:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r15 = r18
            r40 = r36
            r8 = r38
            r1 = 2
            if (r2 != r1) goto L_0x0c15
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            if (r2 != 0) goto L_0x0c63
            r46 = r10
            r10 = r39
            r8.putObject(r0, r6, r10)
            goto L_0x0c88
        L_0x0c63:
            r46 = r10
            r5 = r5 & r26
            int r10 = r1 + r2
            if (r5 == 0) goto L_0x0c7a
            boolean r5 = com.google.android.gms.internal.measurement.T2.a(r9, r1, r10)
            if (r5 == 0) goto L_0x0c72
            goto L_0x0c7a
        L_0x0c72:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r1 = r16
            r0.<init>(r1)
            throw r0
        L_0x0c7a:
            java.lang.String r5 = new java.lang.String
            r16 = r10
            java.nio.charset.Charset r10 = com.google.android.gms.internal.measurement.C0590o2.f13600a
            r5.<init>(r9, r1, r2, r10)
            r8.putObject(r0, r6, r5)
            r1 = r16
        L_0x0c88:
            r8.putInt(r0, r3, r15)
        L_0x0c8b:
            r2 = r1
            goto L_0x0d98
        L_0x0c8e:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            if (r2 != 0) goto L_0x0d97
            int r1 = Q2.e.I(r9, r13, r12)
            r5 = r1
            long r1 = r12.f13360b
            int r10 = (r1 > r27 ? 1 : (r1 == r27 ? 0 : -1))
            if (r10 == 0) goto L_0x0cac
            r1 = 1
            goto L_0x0cad
        L_0x0cac:
            r1 = 0
        L_0x0cad:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r8.putObject(r0, r6, r1)
            r8.putInt(r0, r3, r15)
        L_0x0cb7:
            r2 = r5
            goto L_0x0d98
        L_0x0cba:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            r1 = 5
            if (r2 != r1) goto L_0x0d97
            int r1 = r13 + 4
            int r2 = Q2.e.J(r9, r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
            goto L_0x0c8b
        L_0x0cdd:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            r1 = 1
            if (r2 != r1) goto L_0x0d97
            int r1 = r13 + 8
            long r25 = Q2.e.K(r9, r13)
            java.lang.Long r2 = java.lang.Long.valueOf(r25)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
            goto L_0x0c8b
        L_0x0d00:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            if (r2 != 0) goto L_0x0d97
            int r1 = Q2.e.F(r9, r13, r12)
            int r2 = r12.f13359a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
            goto L_0x0c8b
        L_0x0d23:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            if (r2 != 0) goto L_0x0d97
            int r1 = Q2.e.I(r9, r13, r12)
            r5 = r1
            long r1 = r12.f13360b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r8.putObject(r0, r6, r1)
            r8.putInt(r0, r3, r15)
            goto L_0x0cb7
        L_0x0d47:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            r1 = 5
            if (r2 != r1) goto L_0x0d97
            int r1 = r13 + 4
            int r2 = Q2.e.J(r9, r13)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
            goto L_0x0c8b
        L_0x0d6f:
            r11 = r43
            r0 = r44
            r37 = r1
            r6 = r7
            r46 = r10
            r15 = r18
            r40 = r36
            r8 = r38
            r1 = 1
            if (r2 != r1) goto L_0x0d97
            int r1 = r13 + 8
            long r25 = Q2.e.K(r9, r13)
            double r25 = java.lang.Double.longBitsToDouble(r25)
            java.lang.Double r2 = java.lang.Double.valueOf(r25)
            r8.putObject(r0, r6, r2)
            r8.putInt(r0, r3, r15)
            goto L_0x0c8b
        L_0x0d97:
            r2 = r13
        L_0x0d98:
            if (r2 == r13) goto L_0x0da1
            r4 = r46
            r10 = r47
            r1 = r11
            goto L_0x0244
        L_0x0da1:
            r10 = r46
            r1 = r48
            r4 = r2
            r16 = r20
        L_0x0da8:
            if (r14 != r1) goto L_0x0db5
            if (r1 == 0) goto L_0x0db5
            r2 = r4
            r3 = r16
            r4 = r17
        L_0x0db1:
            r5 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0df4
        L_0x0db5:
            r2 = r0
            com.google.android.gms.internal.measurement.h2 r2 = (com.google.android.gms.internal.measurement.C0555h2) r2
            com.google.android.gms.internal.measurement.M2 r3 = r2.zzc
            r5 = r40
            if (r3 != r5) goto L_0x0dc4
            com.google.android.gms.internal.measurement.M2 r3 = com.google.android.gms.internal.measurement.M2.a()
            r2.zzc = r3
        L_0x0dc4:
            r6 = r3
            r2 = r14
            r3 = r45
            r5 = r47
            r7 = r49
            int r2 = Q2.e.T(r2, r3, r4, r5, r6, r7)
            r4 = r10
            r18 = r14
            r3 = r15
            r15 = 1
            r10 = r47
            r41 = r11
            r11 = r1
            r1 = r41
            goto L_0x0020
        L_0x0dde:
            r29 = r5
            r24 = r6
            r37 = r7
            r32 = r13
            r20 = r16
            r41 = r11
            r11 = r1
            r1 = r41
            r4 = r17
            r14 = r18
            r3 = r20
            goto L_0x0db1
        L_0x0df4:
            if (r3 == r5) goto L_0x0dfa
            long r5 = (long) r3
            r8.putInt(r0, r5, r4)
        L_0x0dfa:
            int r3 = r11.f13205g
            r4 = r22
        L_0x0dfe:
            int r5 = r11.f13206h
            if (r3 >= r5) goto L_0x0e94
            int[] r5 = r11.f13204f
            r5 = r5[r3]
            r6 = r32[r5]
            int r7 = r11.E(r5)
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r8
            long r9 = (long) r7
            java.lang.Object r7 = com.google.android.gms.internal.measurement.R2.o(r9, r0)
            if (r7 == 0) goto L_0x0e8e
            com.google.android.gms.internal.measurement.k2 r9 = r11.z(r5)
            if (r9 == 0) goto L_0x0e8e
            com.google.android.gms.internal.measurement.x2 r7 = (com.google.android.gms.internal.measurement.C0634x2) r7
            r10 = 3
            int r5 = r5 / r10
            int r5 = r5 + r5
            r5 = r29[r5]
            com.google.android.gms.internal.measurement.w2 r5 = (com.google.android.gms.internal.measurement.C0629w2) r5
            com.google.android.gms.internal.measurement.t r5 = r5.d()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x0e32:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x0e8e
            java.lang.Object r10 = r7.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r12 = r10.getValue()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            boolean r12 = r9.a(r12)
            if (r12 != 0) goto L_0x0e32
            if (r4 != 0) goto L_0x0e57
            r24.getClass()
            com.google.android.gms.internal.measurement.M2 r4 = com.google.android.gms.internal.measurement.C0545f2.d(r44)
        L_0x0e57:
            java.lang.Object r12 = r10.getKey()
            java.lang.Object r13 = r10.getValue()
            int r12 = com.google.android.gms.internal.measurement.C0629w2.b(r5, r12, r13)
            com.google.android.gms.internal.measurement.Y1 r13 = com.google.android.gms.internal.measurement.Y1.f13388c
            byte[] r13 = new byte[r12]
            com.google.android.gms.internal.measurement.Z1 r15 = new com.google.android.gms.internal.measurement.Z1
            r15.<init>(r13, r12)
            java.lang.Object r12 = r10.getKey()     // Catch:{ IOException -> 0x0e87 }
            java.lang.Object r10 = r10.getValue()     // Catch:{ IOException -> 0x0e87 }
            com.google.android.gms.internal.measurement.C0629w2.a(r15, r5, r12, r10)     // Catch:{ IOException -> 0x0e87 }
            com.google.android.gms.internal.measurement.Y1 r10 = a.C0252a.D(r15, r13)
            r12 = 3
            int r13 = r6 << 3
            r15 = 2
            r13 = r13 | r15
            r4.d(r13, r10)
            r7.remove()
            goto L_0x0e32
        L_0x0e87:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x0e8e:
            r12 = 3
            r15 = 2
            r5 = 1
            int r3 = r3 + r5
            goto L_0x0dfe
        L_0x0e94:
            if (r4 == 0) goto L_0x0e9a
            com.google.android.gms.internal.measurement.h2 r0 = (com.google.android.gms.internal.measurement.C0555h2) r0
            r0.zzc = r4
        L_0x0e9a:
            if (r1 != 0) goto L_0x0ea9
            r0 = r47
            if (r2 != r0) goto L_0x0ea1
            goto L_0x0eb1
        L_0x0ea1:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r3 = r37
            r0.<init>(r3)
            throw r0
        L_0x0ea9:
            r0 = r47
            r3 = r37
            if (r2 > r0) goto L_0x0eb2
            if (r14 != r1) goto L_0x0eb2
        L_0x0eb1:
            return r2
        L_0x0eb2:
            com.google.android.gms.internal.measurement.q2 r0 = new com.google.android.gms.internal.measurement.q2
            r0.<init>(r3)
            throw r0
        L_0x0eb8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = java.lang.String.valueOf(r44)
            java.lang.String r2 = "Mutating immutable message: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B2.t(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.V1):int");
    }

    public final void w(Object obj, Object obj2, int i6) {
        if (o(i6, obj2)) {
            Unsafe unsafe = f13198k;
            long E9 = (long) (E(i6) & 1048575);
            Object object = unsafe.getObject(obj2, E9);
            if (object != null) {
                I2 y8 = y(i6);
                if (!o(i6, obj)) {
                    if (!j(object)) {
                        unsafe.putObject(obj, E9, object);
                    } else {
                        C0555h2 a3 = y8.a();
                        y8.e(a3, object);
                        unsafe.putObject(obj, E9, a3);
                    }
                    p(i6, obj);
                    return;
                }
                Object object2 = unsafe.getObject(obj, E9);
                if (!j(object2)) {
                    C0555h2 a7 = y8.a();
                    y8.e(a7, object2);
                    unsafe.putObject(obj, E9, a7);
                    object2 = a7;
                }
                y8.e(object2, object);
                return;
            }
            int i9 = this.f13199a[i6];
            String obj3 = obj2.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 38 + obj3.length());
            sb.append("Source subfield ");
            sb.append(i9);
            sb.append(" is present but null: ");
            sb.append(obj3);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final void x(Object obj, Object obj2, int i6) {
        int[] iArr = this.f13199a;
        int i9 = iArr[i6];
        if (q(obj2, i9, i6)) {
            Unsafe unsafe = f13198k;
            long E9 = (long) (E(i6) & 1048575);
            Object object = unsafe.getObject(obj2, E9);
            if (object != null) {
                I2 y8 = y(i6);
                if (!q(obj, i9, i6)) {
                    if (!j(object)) {
                        unsafe.putObject(obj, E9, object);
                    } else {
                        C0555h2 a3 = y8.a();
                        y8.e(a3, object);
                        unsafe.putObject(obj, E9, a3);
                    }
                    R2.f(obj, (long) (iArr[i6 + 2] & 1048575), i9);
                    return;
                }
                Object object2 = unsafe.getObject(obj, E9);
                if (!j(object2)) {
                    C0555h2 a7 = y8.a();
                    y8.e(a7, object2);
                    unsafe.putObject(obj, E9, a7);
                    object2 = a7;
                }
                y8.e(object2, object);
                return;
            }
            int i10 = iArr[i6];
            String obj3 = obj2.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 38 + obj3.length());
            sb.append("Source subfield ");
            sb.append(i10);
            sb.append(" is present but null: ");
            sb.append(obj3);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final I2 y(int i6) {
        int i9 = i6 / 3;
        int i10 = i9 + i9;
        Object[] objArr = this.f13200b;
        I2 i22 = (I2) objArr[i10];
        if (i22 != null) {
            return i22;
        }
        I2 b9 = F2.f13236c.b((Class) objArr[i10 + 1]);
        objArr[i10] = b9;
        return b9;
    }

    public final C0570k2 z(int i6) {
        int i9 = i6 / 3;
        return (C0570k2) this.f13200b[i9 + i9 + 1];
    }
}
