package com.google.protobuf;

import H0.C0024w;
import android.support.v4.media.session.h;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

public final class J0 implements Z0 {

    /* renamed from: p  reason: collision with root package name */
    public static final int[] f14367p = new int[0];

    /* renamed from: q  reason: collision with root package name */
    public static final Unsafe f14368q = y1.j();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f14369a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f14370b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14371c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14372d;

    /* renamed from: e  reason: collision with root package name */
    public final G0 f14373e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14374f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14375g;

    /* renamed from: h  reason: collision with root package name */
    public final int[] f14376h;

    /* renamed from: i  reason: collision with root package name */
    public final int f14377i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final P0 f14378k;

    /* renamed from: l  reason: collision with root package name */
    public final C0705v0 f14379l;

    /* renamed from: m  reason: collision with root package name */
    public final q1 f14380m;

    /* renamed from: n  reason: collision with root package name */
    public final I f14381n;

    /* renamed from: o  reason: collision with root package name */
    public final C0 f14382o;

    public J0(int[] iArr, Object[] objArr, int i6, int i9, G0 g0, int[] iArr2, int i10, int i11, P0 p02, C0705v0 v0Var, q1 q1Var, I i12, C0 c02) {
        boolean z9;
        this.f14369a = iArr;
        this.f14370b = objArr;
        this.f14371c = i6;
        this.f14372d = i9;
        this.f14375g = g0 instanceof C0656b0;
        if (i12 == null || !(g0 instanceof GeneratedMessageLite$ExtendableMessage)) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f14374f = z9;
        this.f14376h = iArr2;
        this.f14377i = i10;
        this.j = i11;
        this.f14378k = p02;
        this.f14379l = v0Var;
        this.f14380m = q1Var;
        this.f14381n = i12;
        this.f14373e = g0;
        this.f14382o = c02;
    }

    public static J0 A(Y0 y02, P0 p02, C0705v0 v0Var, q1 q1Var, I i6, C0 c02) {
        if (y02 instanceof Y0) {
            return B(y02, p02, v0Var, q1Var, i6, c02);
        }
        y02.getClass();
        throw new ClassCastException();
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x026c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.protobuf.J0 B(com.google.protobuf.Y0 r32, com.google.protobuf.P0 r33, com.google.protobuf.C0705v0 r34, com.google.protobuf.q1 r35, com.google.protobuf.I r36, com.google.protobuf.C0 r37) {
        /*
            java.lang.String r0 = r32.c()
            int r1 = r0.length()
            r2 = 0
            char r3 = r0.charAt(r2)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r3 < r5) goto L_0x001d
            r3 = 1
        L_0x0013:
            int r6 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x001e
            r3 = r6
            goto L_0x0013
        L_0x001d:
            r6 = 1
        L_0x001e:
            int r3 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x003d
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r8 = 13
        L_0x002a:
            int r9 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x003a
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r8
            r6 = r6 | r3
            int r8 = r8 + 13
            r3 = r9
            goto L_0x002a
        L_0x003a:
            int r3 = r3 << r8
            r6 = r6 | r3
            r3 = r9
        L_0x003d:
            if (r6 != 0) goto L_0x004b
            int[] r6 = f14367p
            r14 = r6
            r6 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            goto L_0x0154
        L_0x004b:
            int r6 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x006a
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r8 = 13
        L_0x0057:
            int r9 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x0067
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r8
            r3 = r3 | r6
            int r8 = r8 + 13
            r6 = r9
            goto L_0x0057
        L_0x0067:
            int r6 = r6 << r8
            r3 = r3 | r6
            r6 = r9
        L_0x006a:
            int r8 = r6 + 1
            char r6 = r0.charAt(r6)
            if (r6 < r5) goto L_0x0089
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0076:
            int r10 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r5) goto L_0x0086
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r9
            r6 = r6 | r8
            int r9 = r9 + 13
            r8 = r10
            goto L_0x0076
        L_0x0086:
            int r8 = r8 << r9
            r6 = r6 | r8
            r8 = r10
        L_0x0089:
            int r9 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r5) goto L_0x00a8
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0095:
            int r11 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r5) goto L_0x00a5
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r8 = r8 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x0095
        L_0x00a5:
            int r9 = r9 << r10
            r8 = r8 | r9
            r9 = r11
        L_0x00a8:
            int r10 = r9 + 1
            char r9 = r0.charAt(r9)
            if (r9 < r5) goto L_0x00c7
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x00b4:
            int r12 = r10 + 1
            char r10 = r0.charAt(r10)
            if (r10 < r5) goto L_0x00c4
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x00b4
        L_0x00c4:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00c7:
            int r11 = r10 + 1
            char r10 = r0.charAt(r10)
            if (r10 < r5) goto L_0x00e6
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00d3:
            int r13 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r5) goto L_0x00e3
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00d3
        L_0x00e3:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00e6:
            int r12 = r11 + 1
            char r11 = r0.charAt(r11)
            if (r11 < r5) goto L_0x0105
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00f2:
            int r14 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r5) goto L_0x0102
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00f2
        L_0x0102:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x0105:
            int r13 = r12 + 1
            char r12 = r0.charAt(r12)
            if (r12 < r5) goto L_0x0124
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x0111:
            int r15 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r5) goto L_0x0121
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x0111
        L_0x0121:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x0124:
            int r14 = r13 + 1
            char r13 = r0.charAt(r13)
            if (r13 < r5) goto L_0x0145
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0130:
            int r16 = r14 + 1
            char r14 = r0.charAt(r14)
            if (r14 < r5) goto L_0x0141
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0130
        L_0x0141:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0145:
            int r15 = r13 + r11
            int r15 = r15 + r12
            int[] r12 = new int[r15]
            int r15 = r3 * 2
            int r15 = r15 + r6
            r6 = r3
            r3 = r14
            r14 = r12
            r12 = r8
            r8 = r15
            r15 = r13
            r13 = r9
        L_0x0154:
            sun.misc.Unsafe r9 = f14368q
            java.lang.Object[] r16 = r32.b()
            com.google.protobuf.G0 r17 = r32.a()
            java.lang.Class r2 = r17.getClass()
            int r7 = r10 * 3
            int[] r7 = new int[r7]
            int r10 = r10 * 2
            java.lang.Object[] r10 = new java.lang.Object[r10]
            int r19 = r15 + r11
            r21 = r15
            r22 = r19
            r11 = 0
            r20 = 0
        L_0x0173:
            if (r3 >= r1) goto L_0x03ca
            int r23 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 < r5) goto L_0x019b
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r4 = r23
            r23 = 13
        L_0x0183:
            int r25 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 < r5) goto L_0x0195
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r23
            r3 = r3 | r4
            int r23 = r23 + 13
            r4 = r25
            goto L_0x0183
        L_0x0195:
            int r4 = r4 << r23
            r3 = r3 | r4
            r4 = r25
            goto L_0x019d
        L_0x019b:
            r4 = r23
        L_0x019d:
            int r23 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 < r5) goto L_0x01ca
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r5 = r23
            r23 = 13
        L_0x01ab:
            int r26 = r5 + 1
            char r5 = r0.charAt(r5)
            r27 = r1
            r1 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r1) goto L_0x01c4
            r1 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r23
            r4 = r4 | r1
            int r23 = r23 + 13
            r5 = r26
            r1 = r27
            goto L_0x01ab
        L_0x01c4:
            int r1 = r5 << r23
            r4 = r4 | r1
            r1 = r26
            goto L_0x01ce
        L_0x01ca:
            r27 = r1
            r1 = r23
        L_0x01ce:
            r5 = r4 & 255(0xff, float:3.57E-43)
            r23 = r15
            r15 = r4 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L_0x01db
            int r15 = r11 + 1
            r14[r11] = r20
            r11 = r15
        L_0x01db:
            r15 = 51
            if (r5 < r15) goto L_0x0288
            int r15 = r1 + 1
            char r1 = r0.charAt(r1)
            r26 = r11
            r11 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r11) goto L_0x020a
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            r30 = 13
        L_0x01f0:
            int r31 = r15 + 1
            char r15 = r0.charAt(r15)
            if (r15 < r11) goto L_0x0205
            r11 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r30
            r1 = r1 | r11
            int r30 = r30 + 13
            r15 = r31
            r11 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01f0
        L_0x0205:
            int r11 = r15 << r30
            r1 = r1 | r11
            r15 = r31
        L_0x020a:
            int r11 = r5 + -51
            r30 = r15
            r15 = 9
            if (r11 == r15) goto L_0x0237
            r15 = 17
            if (r11 != r15) goto L_0x0217
            goto L_0x0237
        L_0x0217:
            r15 = 12
            if (r11 != r15) goto L_0x0244
            int r11 = r32.d()
            r15 = 1
            boolean r11 = z.e.a(r11, r15)
            if (r11 != 0) goto L_0x022a
            r11 = r4 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x0244
        L_0x022a:
            int r11 = r20 / 3
            int r11 = r11 * 2
            int r11 = r11 + r15
            int r15 = r8 + 1
            r8 = r16[r8]
            r10[r11] = r8
        L_0x0235:
            r8 = r15
            goto L_0x0244
        L_0x0237:
            int r11 = r20 / 3
            int r11 = r11 * 2
            r15 = 1
            int r11 = r11 + r15
            int r15 = r8 + 1
            r8 = r16[r8]
            r10[r11] = r8
            goto L_0x0235
        L_0x0244:
            int r1 = r1 * 2
            r11 = r16[r1]
            boolean r15 = r11 instanceof java.lang.reflect.Field
            if (r15 == 0) goto L_0x0250
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
        L_0x024e:
            r15 = r12
            goto L_0x0259
        L_0x0250:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.reflect.Field r11 = N(r2, r11)
            r16[r1] = r11
            goto L_0x024e
        L_0x0259:
            long r11 = r9.objectFieldOffset(r11)
            int r12 = (int) r11
            int r1 = r1 + 1
            r11 = r16[r1]
            r28 = r8
            boolean r8 = r11 instanceof java.lang.reflect.Field
            if (r8 == 0) goto L_0x026c
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
        L_0x026a:
            r1 = r12
            goto L_0x0275
        L_0x026c:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.reflect.Field r11 = N(r2, r11)
            r16[r1] = r11
            goto L_0x026a
        L_0x0275:
            long r11 = r9.objectFieldOffset(r11)
            int r8 = (int) r11
            r12 = r1
            r11 = r8
            r25 = r28
            r8 = r30
            r1 = 0
            r30 = r13
            r28 = r15
            r15 = r10
            goto L_0x0386
        L_0x0288:
            r26 = r11
            r15 = r12
            int r11 = r8 + 1
            r12 = r16[r8]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.reflect.Field r12 = N(r2, r12)
            r30 = r13
            r13 = 9
            if (r5 == r13) goto L_0x029f
            r13 = 17
            if (r5 != r13) goto L_0x02a4
        L_0x029f:
            r28 = r15
            r15 = 1
            goto L_0x030c
        L_0x02a4:
            r13 = 27
            if (r5 == r13) goto L_0x02ac
            r13 = 49
            if (r5 != r13) goto L_0x02b0
        L_0x02ac:
            r28 = r15
            r15 = 1
            goto L_0x0300
        L_0x02b0:
            r13 = 12
            if (r5 == r13) goto L_0x02e6
            r13 = 30
            if (r5 == r13) goto L_0x02e6
            r13 = 44
            if (r5 != r13) goto L_0x02bd
            goto L_0x02e6
        L_0x02bd:
            r13 = 50
            if (r5 != r13) goto L_0x02dd
            int r13 = r21 + 1
            r14[r21] = r20
            int r21 = r20 / 3
            int r21 = r21 * 2
            int r28 = r8 + 2
            r11 = r16[r11]
            r10[r21] = r11
            r11 = r4 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x02e1
            int r21 = r21 + 1
            int r11 = r8 + 3
            r8 = r16[r28]
            r10[r21] = r8
            r21 = r13
        L_0x02dd:
            r28 = r15
            r15 = 1
            goto L_0x0317
        L_0x02e1:
            r21 = r13
            r11 = r28
            goto L_0x02dd
        L_0x02e6:
            int r13 = r32.d()
            r28 = r15
            r15 = 1
            if (r13 == r15) goto L_0x02f3
            r13 = r4 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0317
        L_0x02f3:
            int r13 = r20 / 3
            int r13 = r13 * 2
            int r13 = r13 + r15
            int r8 = r8 + 2
            r11 = r16[r11]
            r10[r13] = r11
        L_0x02fe:
            r11 = r8
            goto L_0x0317
        L_0x0300:
            int r13 = r20 / 3
            int r13 = r13 * 2
            int r13 = r13 + r15
            int r8 = r8 + 2
            r11 = r16[r11]
            r10[r13] = r11
            goto L_0x02fe
        L_0x030c:
            int r8 = r20 / 3
            int r8 = r8 * 2
            int r8 = r8 + r15
            java.lang.Class r13 = r12.getType()
            r10[r8] = r13
        L_0x0317:
            long r12 = r9.objectFieldOffset(r12)
            int r12 = (int) r12
            r8 = r4 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L_0x036d
            r8 = 17
            if (r5 > r8) goto L_0x036d
            int r8 = r1 + 1
            char r1 = r0.charAt(r1)
            r13 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r13) goto L_0x034a
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            r24 = 13
        L_0x0333:
            int r25 = r8 + 1
            char r8 = r0.charAt(r8)
            if (r8 < r13) goto L_0x0345
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r24
            r1 = r1 | r8
            int r24 = r24 + 13
            r8 = r25
            goto L_0x0333
        L_0x0345:
            int r8 = r8 << r24
            r1 = r1 | r8
            r8 = r25
        L_0x034a:
            int r24 = r6 * 2
            int r25 = r1 / 32
            int r25 = r25 + r24
            r13 = r16[r25]
            boolean r15 = r13 instanceof java.lang.reflect.Field
            if (r15 == 0) goto L_0x035c
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
        L_0x0358:
            r15 = r10
            r25 = r11
            goto L_0x0365
        L_0x035c:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = N(r2, r13)
            r16[r25] = r13
            goto L_0x0358
        L_0x0365:
            long r10 = r9.objectFieldOffset(r13)
            int r11 = (int) r10
            int r1 = r1 % 32
            goto L_0x0378
        L_0x036d:
            r15 = r10
            r25 = r11
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r8 = r1
            r1 = 0
            r11 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0378:
            r10 = 18
            if (r5 < r10) goto L_0x0386
            r10 = 49
            if (r5 > r10) goto L_0x0386
            int r10 = r22 + 1
            r14[r22] = r12
            r22 = r10
        L_0x0386:
            int r10 = r20 + 1
            r7[r20] = r3
            int r3 = r20 + 2
            r13 = r4 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x0393
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0394
        L_0x0393:
            r13 = 0
        L_0x0394:
            r29 = r0
            r0 = r4 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x039d
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x039e
        L_0x039d:
            r0 = 0
        L_0x039e:
            r0 = r0 | r13
            r4 = r4 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L_0x03a6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x03a7
        L_0x03a6:
            r4 = 0
        L_0x03a7:
            r0 = r0 | r4
            int r4 = r5 << 20
            r0 = r0 | r4
            r0 = r0 | r12
            r7[r10] = r0
            int r20 = r20 + 3
            int r0 = r1 << 20
            r0 = r0 | r11
            r7[r3] = r0
            r3 = r8
            r10 = r15
            r15 = r23
            r8 = r25
            r11 = r26
            r1 = r27
            r12 = r28
            r0 = r29
            r13 = r30
            r5 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0173
        L_0x03ca:
            r28 = r12
            r30 = r13
            r23 = r15
            r15 = r10
            com.google.protobuf.J0 r0 = new com.google.protobuf.J0
            com.google.protobuf.G0 r13 = r32.a()
            r8 = r0
            r9 = r7
            r11 = r28
            r12 = r30
            r15 = r23
            r16 = r19
            r17 = r33
            r18 = r34
            r19 = r35
            r20 = r36
            r21 = r37
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.B(com.google.protobuf.Y0, com.google.protobuf.P0, com.google.protobuf.v0, com.google.protobuf.q1, com.google.protobuf.I, com.google.protobuf.C0):com.google.protobuf.J0");
    }

    public static long C(int i6) {
        return (long) (i6 & 1048575);
    }

    public static int D(long j5, Object obj) {
        return ((Integer) y1.f14590c.k(j5, obj)).intValue();
    }

    public static long E(long j5, Object obj) {
        return ((Long) y1.f14590c.k(j5, obj)).longValue();
    }

    public static Field N(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder s3 = h.s("Field ", str, " for ");
            s3.append(cls.getName());
            s3.append(" not found. Known fields are ");
            s3.append(Arrays.toString(declaredFields));
            throw new RuntimeException(s3.toString());
        }
    }

    public static int T(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    public static void k(Object obj) {
        if (!s(obj)) {
            throw new IllegalArgumentException(h.n(obj, "Mutating immutable message: "));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return r2 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return r2 + 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int l(byte[] r1, int r2, int r3, com.google.protobuf.J1 r4, java.lang.Class r5, com.google.protobuf.C0673h r6) {
        /*
            int r4 = r4.ordinal()
            switch(r4) {
                case 0: goto L_0x009e;
                case 1: goto L_0x0093;
                case 2: goto L_0x0086;
                case 3: goto L_0x0086;
                case 4: goto L_0x0079;
                case 5: goto L_0x006c;
                case 6: goto L_0x005f;
                case 7: goto L_0x0049;
                case 8: goto L_0x0044;
                case 9: goto L_0x0007;
                case 10: goto L_0x0039;
                case 11: goto L_0x0033;
                case 12: goto L_0x0079;
                case 13: goto L_0x0079;
                case 14: goto L_0x005f;
                case 15: goto L_0x006c;
                case 16: goto L_0x0021;
                case 17: goto L_0x000f;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "unsupported field type."
            r1.<init>(r2)
            throw r1
        L_0x000f:
            int r1 = com.google.protobuf.C0676i.Q(r1, r2, r6)
            long r2 = r6.f14498b
            long r2 = com.google.protobuf.C0700t.d(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r6.f14499c = r2
            goto L_0x00a9
        L_0x0021:
            int r1 = com.google.protobuf.C0676i.O(r1, r2, r6)
            int r2 = r6.f14497a
            int r2 = com.google.protobuf.C0700t.c(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.f14499c = r2
            goto L_0x00a9
        L_0x0033:
            int r1 = com.google.protobuf.C0676i.f(r1, r2, r6)
            goto L_0x00a9
        L_0x0039:
            com.google.protobuf.W0 r4 = com.google.protobuf.W0.f14450c
            com.google.protobuf.Z0 r4 = r4.a(r5)
            int r1 = com.google.protobuf.C0676i.s(r4, r1, r2, r3, r6)
            goto L_0x00a9
        L_0x0044:
            int r1 = com.google.protobuf.C0676i.I(r1, r2, r6)
            goto L_0x00a9
        L_0x0049:
            int r1 = com.google.protobuf.C0676i.Q(r1, r2, r6)
            long r2 = r6.f14498b
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x0057
            r2 = 1
            goto L_0x0058
        L_0x0057:
            r2 = 0
        L_0x0058:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r6.f14499c = r2
            goto L_0x00a9
        L_0x005f:
            int r1 = com.google.protobuf.C0676i.k(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.f14499c = r1
        L_0x0069:
            int r1 = r2 + 4
            goto L_0x00a9
        L_0x006c:
            long r3 = com.google.protobuf.C0676i.m(r1, r2)
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r6.f14499c = r1
        L_0x0076:
            int r1 = r2 + 8
            goto L_0x00a9
        L_0x0079:
            int r1 = com.google.protobuf.C0676i.O(r1, r2, r6)
            int r2 = r6.f14497a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.f14499c = r2
            goto L_0x00a9
        L_0x0086:
            int r1 = com.google.protobuf.C0676i.Q(r1, r2, r6)
            long r2 = r6.f14498b
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r6.f14499c = r2
            goto L_0x00a9
        L_0x0093:
            float r1 = com.google.protobuf.C0676i.o(r1, r2)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r6.f14499c = r1
            goto L_0x0069
        L_0x009e:
            double r3 = com.google.protobuf.C0676i.h(r1, r2)
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r6.f14499c = r1
            goto L_0x0076
        L_0x00a9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.l(byte[], int, int, com.google.protobuf.J1, java.lang.Class, com.google.protobuf.h):int");
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C0656b0) {
            return ((C0656b0) obj).isMutable();
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r1v6, types: [int, byte] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int F(java.lang.Object r18, byte[] r19, int r20, int r21, int r22, long r23, com.google.protobuf.C0673h r25) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r7 = r19
            r8 = r21
            r2 = r23
            r9 = r25
            sun.misc.Unsafe r4 = f14368q
            r5 = r22
            java.lang.Object r5 = r0.o(r5)
            java.lang.Object r6 = r4.getObject(r1, r2)
            com.google.protobuf.C0 r10 = r0.f14382o
            r10.getClass()
            boolean r10 = com.google.protobuf.C0.d(r6)
            if (r10 == 0) goto L_0x002e
            com.google.protobuf.B0 r10 = com.google.protobuf.C0.f()
            com.google.protobuf.C0.e(r10, r6)
            r4.putObject(r1, r2, r10)
            r6 = r10
        L_0x002e:
            C.c r10 = com.google.protobuf.C0.a(r5)
            com.google.protobuf.B0 r11 = com.google.protobuf.C0.b(r6)
            r1 = r20
            int r1 = com.google.protobuf.C0676i.O(r7, r1, r9)
            int r2 = r9.f14497a
            if (r2 < 0) goto L_0x00b2
            int r3 = r8 - r1
            if (r2 > r3) goto L_0x00b2
            int r12 = r1 + r2
            java.lang.String r2 = ""
            java.lang.Object r3 = r10.f465d
            r13 = r3
            com.google.protobuf.Value r13 = (com.google.protobuf.Value) r13
            r14 = r2
            r15 = r13
        L_0x004f:
            if (r1 >= r12) goto L_0x00a7
            int r2 = r1 + 1
            byte r1 = r7[r1]
            if (r1 >= 0) goto L_0x0062
            int r1 = com.google.protobuf.C0676i.N(r1, r7, r2, r9)
            int r2 = r9.f14497a
            r16 = r2
            r2 = r1
            r1 = r16
        L_0x0062:
            int r3 = r1 >>> 3
            r4 = r1 & 7
            r5 = 1
            if (r3 == r5) goto L_0x0089
            r5 = 2
            if (r3 == r5) goto L_0x006d
            goto L_0x00a2
        L_0x006d:
            java.lang.Object r3 = r10.f464c
            r5 = r3
            com.google.protobuf.H1 r5 = (com.google.protobuf.H1) r5
            int r3 = r5.f14389b
            if (r4 != r3) goto L_0x00a2
            java.lang.Class r6 = r13.getClass()
            r1 = r19
            r3 = r21
            r4 = r5
            r5 = r6
            r6 = r25
            int r1 = l(r1, r2, r3, r4, r5, r6)
            java.lang.Object r15 = r9.f14499c
            goto L_0x004f
        L_0x0089:
            java.lang.Object r3 = r10.f463b
            r5 = r3
            com.google.protobuf.F1 r5 = (com.google.protobuf.F1) r5
            int r3 = r5.f14389b
            if (r4 != r3) goto L_0x00a2
            r6 = 0
            r1 = r19
            r3 = r21
            r4 = r5
            r5 = r6
            r6 = r25
            int r1 = l(r1, r2, r3, r4, r5, r6)
            java.lang.Object r14 = r9.f14499c
            goto L_0x004f
        L_0x00a2:
            int r1 = com.google.protobuf.C0676i.Z(r1, r7, r2, r8, r9)
            goto L_0x004f
        L_0x00a7:
            if (r1 != r12) goto L_0x00ad
            r11.put(r14, r15)
            return r12
        L_0x00ad:
            com.google.protobuf.p0 r1 = com.google.protobuf.C0694p0.f()
            throw r1
        L_0x00b2:
            com.google.protobuf.p0 r1 = com.google.protobuf.C0694p0.g()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.F(java.lang.Object, byte[], int, int, int, long, com.google.protobuf.h):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v29, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r0v37, types: [java.lang.Object, com.google.protobuf.m0] */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02eb, code lost:
        if (r0 != r15) goto L_0x02ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0305, code lost:
        r8 = r31;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x032f, code lost:
        if (r0 != r15) goto L_0x02ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x034f, code lost:
        if (r0 != r15) goto L_0x02ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e3, code lost:
        r2 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e4, code lost:
        r1 = r18;
        r6 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x010f, code lost:
        r5 = r12 | r9;
        r3 = r31;
        r11 = r32;
        r12 = r6;
        r2 = r7;
        r0 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0130, code lost:
        r5 = r12 | r9;
        r3 = r31;
        r11 = r32;
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01d2, code lost:
        r0 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x024d, code lost:
        r8 = r31;
        r14 = r33;
        r2 = r3;
        r26 = r7;
        r27 = r10;
        r20 = r12;
        r21 = r23;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int G(java.lang.Object r29, byte[] r30, int r31, int r32, int r33, com.google.protobuf.C0673h r34) {
        /*
            r28 = this;
            r14 = r28
            r15 = r29
            r13 = r30
            r11 = r32
            r12 = r34
            k(r29)
            sun.misc.Unsafe r10 = f14368q
            r0 = r31
            r1 = -1
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0018:
            if (r0 >= r11) goto L_0x03bd
            int r3 = r0 + 1
            byte r0 = r13[r0]
            if (r0 >= 0) goto L_0x0029
            int r0 = com.google.protobuf.C0676i.N(r0, r13, r3, r12)
            int r3 = r12.f14497a
            r4 = r3
            r3 = r0
            goto L_0x002a
        L_0x0029:
            r4 = r0
        L_0x002a:
            int r0 = r4 >>> 3
            r8 = r4 & 7
            int r7 = r14.f14372d
            int r9 = r14.f14371c
            r31 = r4
            r4 = 3
            if (r0 <= r1) goto L_0x0046
            int r2 = r2 / r4
            if (r0 < r9) goto L_0x0041
            if (r0 > r7) goto L_0x0041
            int r1 = r14.Q(r0, r2)
            goto L_0x0042
        L_0x0041:
            r1 = -1
        L_0x0042:
            r7 = r1
            r2 = -1
            r9 = 0
            goto L_0x0054
        L_0x0046:
            if (r0 < r9) goto L_0x0050
            if (r0 > r7) goto L_0x0050
            r9 = 0
            int r1 = r14.Q(r0, r9)
            goto L_0x0052
        L_0x0050:
            r9 = 0
            r1 = -1
        L_0x0052:
            r7 = r1
            r2 = -1
        L_0x0054:
            if (r7 != r2) goto L_0x006b
            r8 = r31
            r14 = r33
            r18 = r0
            r2 = r3
            r20 = r5
            r21 = r6
            r27 = r10
            r17 = -1
            r19 = 0
            r26 = 0
            goto L_0x0352
        L_0x006b:
            int r1 = r7 + 1
            int[] r2 = r14.f14369a
            r1 = r2[r1]
            int r4 = T(r1)
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r1 & r16
            long r11 = (long) r9
            r9 = 17
            r20 = r11
            if (r4 > r9) goto L_0x025e
            int r9 = r7 + 2
            r2 = r2[r9]
            int r9 = r2 >>> 20
            r12 = 1
            int r9 = r12 << r9
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r12
            if (r2 == r6) goto L_0x00a6
            if (r6 == r12) goto L_0x0096
            long r11 = (long) r6
            r10.putInt(r15, r11, r5)
        L_0x0096:
            r11 = 1048575(0xfffff, float:1.469367E-39)
            if (r2 != r11) goto L_0x009d
            r5 = 0
            goto L_0x00a2
        L_0x009d:
            long r5 = (long) r2
            int r5 = r10.getInt(r15, r5)
        L_0x00a2:
            r23 = r2
            r12 = r5
            goto L_0x00ac
        L_0x00a6:
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r12 = r5
            r23 = r6
        L_0x00ac:
            r2 = 5
            switch(r4) {
                case 0: goto L_0x0237;
                case 1: goto L_0x0225;
                case 2: goto L_0x0208;
                case 3: goto L_0x0208;
                case 4: goto L_0x01f3;
                case 5: goto L_0x01d6;
                case 6: goto L_0x01c1;
                case 7: goto L_0x01a3;
                case 8: goto L_0x0184;
                case 9: goto L_0x0164;
                case 10: goto L_0x014f;
                case 11: goto L_0x01f3;
                case 12: goto L_0x0138;
                case 13: goto L_0x01c1;
                case 14: goto L_0x01d6;
                case 15: goto L_0x0119;
                case 16: goto L_0x00f2;
                case 17: goto L_0x00b8;
                default: goto L_0x00b0;
            }
        L_0x00b0:
            r6 = r34
            r18 = r0
            r17 = -1
            goto L_0x024d
        L_0x00b8:
            r1 = 3
            if (r8 != r1) goto L_0x00ea
            java.lang.Object r8 = r14.y(r7, r15)
            int r1 = r0 << 3
            r5 = r1 | 4
            com.google.protobuf.Z0 r1 = r14.p(r7)
            r18 = r0
            r0 = r8
            r17 = -1
            r2 = r30
            r6 = r31
            r4 = r32
            r6 = r34
            int r0 = com.google.protobuf.C0676i.V(r0, r1, r2, r3, r4, r5, r6)
            r14.R(r15, r8, r7)
            r5 = r12 | r9
            r3 = r31
            r11 = r32
            r12 = r34
        L_0x00e3:
            r2 = r7
        L_0x00e4:
            r1 = r18
            r6 = r23
            goto L_0x0018
        L_0x00ea:
            r18 = r0
            r17 = -1
            r6 = r34
            goto L_0x024d
        L_0x00f2:
            r18 = r0
            r17 = -1
            r6 = r34
            if (r8 != 0) goto L_0x024d
            r4 = r20
            int r8 = com.google.protobuf.C0676i.Q(r13, r3, r6)
            long r0 = r6.f14498b
            long r20 = com.google.protobuf.C0700t.d(r0)
            r0 = r10
            r1 = r29
            r2 = r4
            r4 = r20
            r0.putLong(r1, r2, r4)
        L_0x010f:
            r5 = r12 | r9
            r3 = r31
            r11 = r32
            r12 = r6
            r2 = r7
            r0 = r8
            goto L_0x00e4
        L_0x0119:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != 0) goto L_0x024d
            int r0 = com.google.protobuf.C0676i.O(r13, r3, r6)
            int r1 = r6.f14497a
            int r1 = com.google.protobuf.C0700t.c(r1)
            r10.putInt(r15, r4, r1)
        L_0x0130:
            r5 = r12 | r9
            r3 = r31
            r11 = r32
            r12 = r6
            goto L_0x00e3
        L_0x0138:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != 0) goto L_0x024d
            int r0 = com.google.protobuf.C0676i.O(r13, r3, r6)
            int r1 = r6.f14497a
            r14.n(r7)
            r10.putInt(r15, r4, r1)
            goto L_0x0130
        L_0x014f:
            r6 = r34
            r18 = r0
            r4 = r20
            r0 = 2
            r17 = -1
            if (r8 != r0) goto L_0x024d
            int r0 = com.google.protobuf.C0676i.f(r13, r3, r6)
            java.lang.Object r1 = r6.f14499c
            r10.putObject(r15, r4, r1)
            goto L_0x0130
        L_0x0164:
            r6 = r34
            r18 = r0
            r0 = 2
            r17 = -1
            if (r8 != r0) goto L_0x024d
            java.lang.Object r8 = r14.y(r7, r15)
            com.google.protobuf.Z0 r1 = r14.p(r7)
            r0 = r8
            r2 = r30
            r4 = r32
            r5 = r34
            int r0 = com.google.protobuf.C0676i.W(r0, r1, r2, r3, r4, r5)
            r14.R(r15, r8, r7)
            goto L_0x0130
        L_0x0184:
            r6 = r34
            r18 = r0
            r4 = r20
            r0 = 2
            r17 = -1
            if (r8 != r0) goto L_0x024d
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0199
            int r0 = com.google.protobuf.C0676i.I(r13, r3, r6)
            goto L_0x019d
        L_0x0199:
            int r0 = com.google.protobuf.C0676i.F(r13, r3, r6)
        L_0x019d:
            java.lang.Object r1 = r6.f14499c
            r10.putObject(r15, r4, r1)
            goto L_0x0130
        L_0x01a3:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != 0) goto L_0x024d
            int r0 = com.google.protobuf.C0676i.Q(r13, r3, r6)
            long r1 = r6.f14498b
            r20 = 0
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 == 0) goto L_0x01bb
            r1 = 1
            goto L_0x01bc
        L_0x01bb:
            r1 = 0
        L_0x01bc:
            com.google.protobuf.y1.k(r15, r4, r1)
            goto L_0x0130
        L_0x01c1:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != r2) goto L_0x024d
            int r0 = com.google.protobuf.C0676i.k(r13, r3)
            r10.putInt(r15, r4, r0)
        L_0x01d2:
            int r0 = r3 + 4
            goto L_0x0130
        L_0x01d6:
            r6 = r34
            r18 = r0
            r4 = r20
            r0 = 1
            r17 = -1
            if (r8 != r0) goto L_0x024d
            long r20 = com.google.protobuf.C0676i.m(r13, r3)
            r0 = r10
            r1 = r29
            r8 = r3
            r2 = r4
            r4 = r20
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x0130
        L_0x01f3:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != 0) goto L_0x024d
            int r0 = com.google.protobuf.C0676i.O(r13, r3, r6)
            int r1 = r6.f14497a
            r10.putInt(r15, r4, r1)
            goto L_0x0130
        L_0x0208:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != 0) goto L_0x024d
            int r8 = com.google.protobuf.C0676i.Q(r13, r3, r6)
            long r2 = r6.f14498b
            r0 = r10
            r1 = r29
            r20 = r2
            r2 = r4
            r4 = r20
            r0.putLong(r1, r2, r4)
            goto L_0x010f
        L_0x0225:
            r6 = r34
            r18 = r0
            r4 = r20
            r17 = -1
            if (r8 != r2) goto L_0x024d
            float r0 = com.google.protobuf.C0676i.o(r13, r3)
            com.google.protobuf.y1.p(r15, r4, r0)
            goto L_0x01d2
        L_0x0237:
            r6 = r34
            r18 = r0
            r4 = r20
            r0 = 1
            r17 = -1
            if (r8 != r0) goto L_0x024d
            double r0 = com.google.protobuf.C0676i.h(r13, r3)
            com.google.protobuf.y1.o(r15, r4, r0)
            int r0 = r3 + 8
            goto L_0x0130
        L_0x024d:
            r8 = r31
            r14 = r33
            r2 = r3
            r26 = r7
            r27 = r10
            r20 = r12
            r21 = r23
            r19 = 0
            goto L_0x0352
        L_0x025e:
            r18 = r0
            r11 = r20
            r17 = -1
            r0 = 27
            if (r4 != r0) goto L_0x02bf
            r0 = 2
            if (r8 != r0) goto L_0x02b0
            java.lang.Object r0 = r10.getObject(r15, r11)
            com.google.protobuf.m0 r0 = (com.google.protobuf.C0688m0) r0
            com.google.protobuf.d r0 = (com.google.protobuf.C0661d) r0
            boolean r1 = r0.b()
            if (r1 != 0) goto L_0x028b
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0282
            r1 = 10
            goto L_0x0284
        L_0x0282:
            int r1 = r1 * 2
        L_0x0284:
            com.google.protobuf.m0 r0 = r0.n(r1)
            r10.putObject(r15, r11, r0)
        L_0x028b:
            r8 = r0
            com.google.protobuf.Z0 r0 = r14.p(r7)
            r1 = r31
            r2 = r30
            r4 = r32
            r20 = r5
            r5 = r8
            r21 = r6
            r6 = r34
            int r0 = com.google.protobuf.C0676i.t(r0, r1, r2, r3, r4, r5, r6)
            r3 = r31
            r11 = r32
            r12 = r34
            r2 = r7
            r1 = r18
            r5 = r20
            r6 = r21
            goto L_0x0018
        L_0x02b0:
            r20 = r5
            r21 = r6
            r14 = r33
            r15 = r3
            r26 = r7
            r27 = r10
            r19 = 0
            goto L_0x0332
        L_0x02bf:
            r20 = r5
            r21 = r6
            r0 = 49
            if (r4 > r0) goto L_0x0309
            long r5 = (long) r1
            r0 = r28
            r1 = r29
            r2 = r30
            r9 = r3
            r22 = r4
            r4 = r32
            r24 = r5
            r5 = r31
            r6 = r8
            r26 = r7
            r15 = r9
            r19 = 0
            r8 = r24
            r27 = r10
            r10 = r22
            r14 = r33
            r13 = r34
            int r0 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r13)
            if (r0 == r15) goto L_0x0305
        L_0x02ed:
            r14 = r28
            r15 = r29
            r13 = r30
            r3 = r31
            r11 = r32
            r12 = r34
            r1 = r18
            r5 = r20
            r6 = r21
            r2 = r26
            r10 = r27
            goto L_0x0018
        L_0x0305:
            r8 = r31
            r2 = r0
            goto L_0x0352
        L_0x0309:
            r14 = r33
            r15 = r3
            r22 = r4
            r26 = r7
            r27 = r10
            r19 = 0
            r0 = 50
            r9 = r22
            if (r9 != r0) goto L_0x0336
            r0 = 2
            if (r8 != r0) goto L_0x0332
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r15
            r4 = r32
            r5 = r26
            r6 = r11
            r8 = r34
            int r0 = r0.F(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x0305
            goto L_0x02ed
        L_0x0332:
            r8 = r31
            r2 = r15
            goto L_0x0352
        L_0x0336:
            r0 = r28
            r10 = r1
            r1 = r29
            r2 = r30
            r3 = r15
            r4 = r32
            r5 = r31
            r6 = r18
            r7 = r8
            r8 = r10
            r10 = r11
            r12 = r26
            r13 = r34
            int r0 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x0305
            goto L_0x02ed
        L_0x0352:
            if (r8 != r14) goto L_0x0366
            if (r14 == 0) goto L_0x0366
            r9 = r28
            r6 = r29
            r0 = r2
            r3 = r8
            r10 = r14
            r5 = r20
        L_0x035f:
            r1 = r21
            r2 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x03c8
        L_0x0366:
            r9 = r28
            r10 = r14
            boolean r0 = r9.f14374f
            r11 = r34
            if (r0 == 0) goto L_0x038b
            com.google.protobuf.H r0 = r11.f14500d
            com.google.protobuf.H r1 = com.google.protobuf.H.b()
            if (r0 == r1) goto L_0x038b
            com.google.protobuf.G0 r5 = r9.f14373e
            com.google.protobuf.q1 r6 = r9.f14380m
            r0 = r8
            r1 = r30
            r3 = r32
            r4 = r29
            r7 = r34
            int r0 = com.google.protobuf.C0676i.j(r0, r1, r2, r3, r4, r5, r6, r7)
            r6 = r29
            goto L_0x03a9
        L_0x038b:
            r6 = r29
            r0 = r6
            com.google.protobuf.b0 r0 = (com.google.protobuf.C0656b0) r0
            com.google.protobuf.p1 r1 = r0.unknownFields
            com.google.protobuf.p1 r3 = com.google.protobuf.p1.f14523f
            if (r1 != r3) goto L_0x039d
            com.google.protobuf.p1 r1 = new com.google.protobuf.p1
            r1.<init>()
            r0.unknownFields = r1
        L_0x039d:
            r4 = r1
            r0 = r8
            r1 = r30
            r3 = r32
            r5 = r34
            int r0 = com.google.protobuf.C0676i.J(r0, r1, r2, r3, r4, r5)
        L_0x03a9:
            r13 = r30
            r15 = r6
            r3 = r8
            r14 = r9
            r12 = r11
            r1 = r18
            r5 = r20
            r6 = r21
            r2 = r26
            r10 = r27
            r11 = r32
            goto L_0x0018
        L_0x03bd:
            r20 = r5
            r21 = r6
            r27 = r10
            r9 = r14
            r6 = r15
            r10 = r33
            goto L_0x035f
        L_0x03c8:
            if (r1 == r2) goto L_0x03d0
            long r1 = (long) r1
            r4 = r27
            r4.putInt(r6, r1, r5)
        L_0x03d0:
            int r1 = r9.f14377i
        L_0x03d2:
            int r2 = r9.j
            if (r1 >= r2) goto L_0x03e1
            int[] r2 = r9.f14376h
            r2 = r2[r1]
            r4 = 0
            r9.m(r6, r4, r2)
            int r1 = r1 + 1
            goto L_0x03d2
        L_0x03e1:
            if (r10 != 0) goto L_0x03ed
            r1 = r32
            if (r0 != r1) goto L_0x03e8
            goto L_0x03f3
        L_0x03e8:
            com.google.protobuf.p0 r0 = com.google.protobuf.C0694p0.f()
            throw r0
        L_0x03ed:
            r1 = r32
            if (r0 > r1) goto L_0x03f4
            if (r3 != r10) goto L_0x03f4
        L_0x03f3:
            return r0
        L_0x03f4:
            com.google.protobuf.p0 r0 = com.google.protobuf.C0694p0.f()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.G(java.lang.Object, byte[], int, int, int, com.google.protobuf.h):int");
    }

    public final int H(Object obj, byte[] bArr, int i6, int i9, int i10, int i11, int i12, int i13, int i14, long j5, int i15, C0673h hVar) {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i16 = i6;
        int i17 = i11;
        int i18 = i12;
        long j9 = j5;
        int i19 = i15;
        C0673h hVar2 = hVar;
        Unsafe unsafe = f14368q;
        long j10 = (long) (this.f14369a[i19 + 2] & 1048575);
        boolean z9 = true;
        switch (i14) {
            case 51:
                if (i18 == 1) {
                    unsafe.putObject(obj2, j9, Double.valueOf(C0676i.h(bArr, i6)));
                    int i20 = i16 + 8;
                    unsafe.putInt(obj2, j10, i17);
                    return i20;
                }
                break;
            case 52:
                if (i18 == 5) {
                    unsafe.putObject(obj2, j9, Float.valueOf(C0676i.o(bArr, i6)));
                    int i21 = i16 + 4;
                    unsafe.putInt(obj2, j10, i17);
                    return i21;
                }
                break;
            case 53:
            case 54:
                if (i18 == 0) {
                    int Q = C0676i.Q(bArr2, i16, hVar2);
                    unsafe.putObject(obj2, j9, Long.valueOf(hVar2.f14498b));
                    unsafe.putInt(obj2, j10, i17);
                    return Q;
                }
                break;
            case 55:
            case 62:
                if (i18 == 0) {
                    int O9 = C0676i.O(bArr2, i16, hVar2);
                    unsafe.putObject(obj2, j9, Integer.valueOf(hVar2.f14497a));
                    unsafe.putInt(obj2, j10, i17);
                    return O9;
                }
                break;
            case 56:
            case 65:
                if (i18 == 1) {
                    unsafe.putObject(obj2, j9, Long.valueOf(C0676i.m(bArr, i6)));
                    int i22 = i16 + 8;
                    unsafe.putInt(obj2, j10, i17);
                    return i22;
                }
                break;
            case 57:
            case 64:
                if (i18 == 5) {
                    unsafe.putObject(obj2, j9, Integer.valueOf(C0676i.k(bArr, i6)));
                    int i23 = i16 + 4;
                    unsafe.putInt(obj2, j10, i17);
                    return i23;
                }
                break;
            case 58:
                if (i18 == 0) {
                    int Q3 = C0676i.Q(bArr2, i16, hVar2);
                    if (hVar2.f14498b == 0) {
                        z9 = false;
                    }
                    unsafe.putObject(obj2, j9, Boolean.valueOf(z9));
                    unsafe.putInt(obj2, j10, i17);
                    return Q3;
                }
                break;
            case 59:
                if (i18 == 2) {
                    int O10 = C0676i.O(bArr2, i16, hVar2);
                    int i24 = hVar2.f14497a;
                    if (i24 == 0) {
                        unsafe.putObject(obj2, j9, "");
                    } else if ((i13 & 536870912) == 0 || B1.e(bArr2, O10, O10 + i24)) {
                        unsafe.putObject(obj2, j9, new String(bArr2, O10, i24, C0690n0.f14517a));
                        O10 += i24;
                    } else {
                        throw C0694p0.b();
                    }
                    unsafe.putInt(obj2, j10, i17);
                    return O10;
                }
                break;
            case 60:
                if (i18 == 2) {
                    Object z10 = z(obj2, i17, i19);
                    int W8 = C0676i.W(z10, p(i19), bArr, i6, i9, hVar);
                    S(i17, i19, obj2, z10);
                    return W8;
                }
                break;
            case 61:
                if (i18 == 2) {
                    int f9 = C0676i.f(bArr2, i16, hVar2);
                    unsafe.putObject(obj2, j9, hVar2.f14499c);
                    unsafe.putInt(obj2, j10, i17);
                    return f9;
                }
                break;
            case 63:
                if (i18 == 0) {
                    int O11 = C0676i.O(bArr2, i16, hVar2);
                    int i25 = hVar2.f14497a;
                    n(i19);
                    unsafe.putObject(obj2, j9, Integer.valueOf(i25));
                    unsafe.putInt(obj2, j10, i17);
                    return O11;
                }
                break;
            case 66:
                if (i18 == 0) {
                    int O12 = C0676i.O(bArr2, i16, hVar2);
                    unsafe.putObject(obj2, j9, Integer.valueOf(C0700t.c(hVar2.f14497a)));
                    unsafe.putInt(obj2, j10, i17);
                    return O12;
                }
                break;
            case 67:
                if (i18 == 0) {
                    int Q9 = C0676i.Q(bArr2, i16, hVar2);
                    unsafe.putObject(obj2, j9, Long.valueOf(C0700t.d(hVar2.f14498b)));
                    unsafe.putInt(obj2, j10, i17);
                    return Q9;
                }
                break;
            case 68:
                if (i18 == 3) {
                    Object z11 = z(obj2, i17, i19);
                    Object obj3 = z11;
                    int V8 = C0676i.V(obj3, p(i19), bArr, i6, i9, (i10 & -8) | 4, hVar);
                    S(i17, i19, obj2, z11);
                    return V8;
                }
                break;
        }
        return i16;
    }

    /* JADX WARNING: type inference failed for: r10v4, types: [java.lang.Object, com.google.protobuf.m0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int I(java.lang.Object r14, byte[] r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, com.google.protobuf.C0673h r26) {
        /*
            r13 = this;
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r19
            r7 = r20
            r5 = r24
            r8 = r26
            sun.misc.Unsafe r9 = f14368q
            java.lang.Object r10 = r9.getObject(r14, r5)
            com.google.protobuf.m0 r10 = (com.google.protobuf.C0688m0) r10
            com.google.protobuf.d r10 = (com.google.protobuf.C0661d) r10
            boolean r11 = r10.b()
            r12 = 2
            if (r11 != 0) goto L_0x0030
            int r11 = r10.size()
            if (r11 != 0) goto L_0x0027
            r11 = 10
            goto L_0x0029
        L_0x0027:
            int r11 = r11 * 2
        L_0x0029:
            com.google.protobuf.m0 r10 = r10.n(r11)
            r9.putObject(r14, r5, r10)
        L_0x0030:
            r1 = 1
            r5 = 5
            switch(r23) {
                case 18: goto L_0x0194;
                case 19: goto L_0x017c;
                case 20: goto L_0x0164;
                case 21: goto L_0x0164;
                case 22: goto L_0x014b;
                case 23: goto L_0x0131;
                case 24: goto L_0x0117;
                case 25: goto L_0x00fd;
                case 26: goto L_0x00d0;
                case 27: goto L_0x00b6;
                case 28: goto L_0x00a4;
                case 29: goto L_0x014b;
                case 30: goto L_0x0086;
                case 31: goto L_0x0117;
                case 32: goto L_0x0131;
                case 33: goto L_0x006c;
                case 34: goto L_0x0052;
                case 35: goto L_0x0194;
                case 36: goto L_0x017c;
                case 37: goto L_0x0164;
                case 38: goto L_0x0164;
                case 39: goto L_0x014b;
                case 40: goto L_0x0131;
                case 41: goto L_0x0117;
                case 42: goto L_0x00fd;
                case 43: goto L_0x014b;
                case 44: goto L_0x0086;
                case 45: goto L_0x0117;
                case 46: goto L_0x0131;
                case 47: goto L_0x006c;
                case 48: goto L_0x0052;
                case 49: goto L_0x0037;
                default: goto L_0x0035;
            }
        L_0x0035:
            goto L_0x01ac
        L_0x0037:
            r1 = 3
            if (r4 != r1) goto L_0x01ac
            com.google.protobuf.Z0 r1 = r13.p(r7)
            r19 = r1
            r20 = r18
            r21 = r15
            r22 = r16
            r23 = r17
            r24 = r10
            r25 = r26
            int r1 = com.google.protobuf.C0676i.r(r19, r20, r21, r22, r23, r24, r25)
            goto L_0x01ad
        L_0x0052:
            if (r4 != r12) goto L_0x005a
            int r1 = com.google.protobuf.C0676i.A(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x005a:
            if (r4 != 0) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.E(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x006c:
            if (r4 != r12) goto L_0x0074
            int r1 = com.google.protobuf.C0676i.z(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x0074:
            if (r4 != 0) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.D(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x0086:
            if (r4 != r12) goto L_0x008d
            int r1 = com.google.protobuf.C0676i.B(r15, r3, r10, r8)
            goto L_0x009d
        L_0x008d:
            if (r4 != 0) goto L_0x01ac
            r1 = r18
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r10
            r6 = r26
            int r1 = com.google.protobuf.C0676i.P(r1, r2, r3, r4, r5, r6)
        L_0x009d:
            r13.n(r7)
            java.lang.Class r2 = com.google.protobuf.C0654a1.f14478a
            goto L_0x01ad
        L_0x00a4:
            if (r4 != r12) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.g(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x00b6:
            if (r4 != r12) goto L_0x01ac
            com.google.protobuf.Z0 r1 = r13.p(r7)
            r19 = r1
            r20 = r18
            r21 = r15
            r22 = r16
            r23 = r17
            r24 = r10
            r25 = r26
            int r1 = com.google.protobuf.C0676i.t(r19, r20, r21, r22, r23, r24, r25)
            goto L_0x01ad
        L_0x00d0:
            if (r4 != r12) goto L_0x01ac
            r4 = 536870912(0x20000000, double:2.652494739E-315)
            long r4 = r21 & r4
            r6 = 0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 != 0) goto L_0x00ed
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.G(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x00ed:
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.H(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x00fd:
            if (r4 != r12) goto L_0x0105
            int r1 = com.google.protobuf.C0676i.u(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x0105:
            if (r4 != 0) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.e(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x0117:
            if (r4 != r12) goto L_0x011f
            int r1 = com.google.protobuf.C0676i.w(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x011f:
            if (r4 != r5) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.l(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x0131:
            if (r4 != r12) goto L_0x0139
            int r1 = com.google.protobuf.C0676i.x(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x0139:
            if (r4 != r1) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.n(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x014b:
            if (r4 != r12) goto L_0x0153
            int r1 = com.google.protobuf.C0676i.B(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x0153:
            if (r4 != 0) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.P(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x0164:
            if (r4 != r12) goto L_0x016b
            int r1 = com.google.protobuf.C0676i.C(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x016b:
            if (r4 != 0) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.R(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x017c:
            if (r4 != r12) goto L_0x0183
            int r1 = com.google.protobuf.C0676i.y(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x0183:
            if (r4 != r5) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.p(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x0194:
            if (r4 != r12) goto L_0x019b
            int r1 = com.google.protobuf.C0676i.v(r15, r3, r10, r8)
            goto L_0x01ad
        L_0x019b:
            if (r4 != r1) goto L_0x01ac
            r19 = r15
            r20 = r16
            r21 = r17
            r22 = r10
            r23 = r26
            int r1 = com.google.protobuf.C0676i.i(r18, r19, r20, r21, r22, r23)
            goto L_0x01ad
        L_0x01ac:
            r1 = r3
        L_0x01ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.I(java.lang.Object, byte[], int, int, int, int, int, long, int, long, com.google.protobuf.h):int");
    }

    public final void J(Object obj, long j5, C0024w wVar, Z0 z0, H h5) {
        int E9;
        List c9 = this.f14379l.c(j5, obj);
        int i6 = wVar.f1836b;
        if ((i6 & 7) == 3) {
            do {
                Object newInstance = z0.newInstance();
                wVar.f(newInstance, z0, h5);
                z0.b(newInstance);
                c9.add(newInstance);
                C0700t tVar = (C0700t) wVar.f1839e;
                if (!tVar.g() && wVar.f1838d == 0) {
                    E9 = tVar.E();
                } else {
                    return;
                }
            } while (E9 == i6);
            wVar.f1838d = E9;
            return;
        }
        throw C0694p0.c();
    }

    public final void K(Object obj, int i6, C0024w wVar, Z0 z0, H h5) {
        int E9;
        List c9 = this.f14379l.c((long) (i6 & 1048575), obj);
        int i9 = wVar.f1836b;
        if ((i9 & 7) == 2) {
            do {
                Object newInstance = z0.newInstance();
                wVar.h(newInstance, z0, h5);
                z0.b(newInstance);
                c9.add(newInstance);
                C0700t tVar = (C0700t) wVar.f1839e;
                if (!tVar.g() && wVar.f1838d == 0) {
                    E9 = tVar.E();
                } else {
                    return;
                }
            } while (E9 == i9);
            wVar.f1838d = E9;
            return;
        }
        throw C0694p0.c();
    }

    public final void L(int i6, C0024w wVar, Object obj) {
        boolean z9;
        if ((536870912 & i6) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            wVar.U(2);
            y1.s((long) (i6 & 1048575), obj, ((C0700t) wVar.f1839e).D());
        } else if (this.f14375g) {
            wVar.U(2);
            y1.s((long) (i6 & 1048575), obj, ((C0700t) wVar.f1839e).C());
        } else {
            y1.s((long) (i6 & 1048575), obj, wVar.l());
        }
    }

    public final void M(int i6, C0024w wVar, Object obj) {
        boolean z9;
        if ((536870912 & i6) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        C0705v0 v0Var = this.f14379l;
        if (z9) {
            wVar.O(v0Var.c((long) (i6 & 1048575), obj), true);
        } else {
            wVar.O(v0Var.c((long) (i6 & 1048575), obj), false);
        }
    }

    public final void O(int i6, Object obj) {
        int i9 = this.f14369a[i6 + 2];
        long j5 = (long) (1048575 & i9);
        if (j5 != 1048575) {
            y1.q(obj, j5, (1 << (i9 >>> 20)) | y1.f14590c.i(j5, obj));
        }
    }

    public final void P(Object obj, int i6, int i9) {
        y1.q(obj, (long) (this.f14369a[i9 + 2] & 1048575), i6);
    }

    public final int Q(int i6, int i9) {
        int[] iArr = this.f14369a;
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

    public final void R(Object obj, Object obj2, int i6) {
        f14368q.putObject(obj, (long) (U(i6) & 1048575), obj2);
        O(i6, obj);
    }

    public final void S(int i6, int i9, Object obj, Object obj2) {
        f14368q.putObject(obj, (long) (U(i9) & 1048575), obj2);
        P(obj, i6, i9);
    }

    public final int U(int i6) {
        return this.f14369a[i6 + 1];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:183:0x079e, code lost:
        r4 = r13 + 3;
        r0 = r15;
        r12 = r16;
        r2 = r20;
        r1 = r21;
        r13 = r22;
        r11 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009c, code lost:
        r21 = r2;
        r23 = r11;
        r16 = r12;
        r22 = r13;
        r13 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x025f, code lost:
        r13 = r4;
        r16 = r12;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x02db  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0303  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0317  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x032b  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x033f  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0353  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x037b  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x03a3  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x03df  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x03f3  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0407  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x041a  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0431  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0444  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0458  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x046c  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0480  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0494  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x04a8  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x04bc  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x04d0  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x04e4  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0510  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0535  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x055a  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x057f  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x05a4  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x05c9  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x05ee  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0615  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x063e  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0674  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x069b  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x06c0  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x06e5  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x070a  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x072f  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0753  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x0779  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x07b3  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x027c  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02a2  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02b5  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x02c8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void V(java.lang.Object r27, com.google.protobuf.C0713z0 r28) {
        /*
            r26 = this;
            r6 = r26
            r7 = r27
            r8 = r28
            boolean r0 = r6.f14374f
            com.google.protobuf.I r9 = r6.f14381n
            if (r0 == 0) goto L_0x0025
            r9.getClass()
            com.google.protobuf.P r0 = com.google.protobuf.I.c(r27)
            boolean r1 = r0.i()
            if (r1 != 0) goto L_0x0025
            java.util.Iterator r0 = r0.l()
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            r11 = r0
            goto L_0x0027
        L_0x0025:
            r1 = 0
            r11 = 0
        L_0x0027:
            int[] r12 = r6.f14369a
            int r13 = r12.length
            sun.misc.Unsafe r14 = f14368q
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r2 = 0
            r4 = 0
        L_0x0031:
            if (r4 >= r13) goto L_0x07ad
            int r3 = r6.U(r4)
            r10 = r12[r4]
            int r5 = T(r3)
            r15 = 17
            r18 = r1
            if (r5 > r15) goto L_0x006e
            int r15 = r4 + 2
            r15 = r12[r15]
            r20 = r2
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r15 & r1
            if (r2 == r0) goto L_0x005f
            if (r2 != r1) goto L_0x0054
            r0 = 0
            goto L_0x0059
        L_0x0054:
            long r0 = (long) r2
            int r0 = r14.getInt(r7, r0)
        L_0x0059:
            r25 = r2
            r2 = r0
            r0 = r25
            goto L_0x0061
        L_0x005f:
            r2 = r20
        L_0x0061:
            int r1 = r15 >>> 20
            r15 = 1
            int r1 = r15 << r1
            r15 = r0
            r20 = r2
            r2 = r18
            r18 = r1
            goto L_0x0075
        L_0x006e:
            r20 = r2
            r15 = r0
            r2 = r18
            r18 = 0
        L_0x0075:
            if (r2 == 0) goto L_0x0093
            r9.getClass()
            int r0 = com.google.protobuf.I.a(r2)
            if (r0 > r10) goto L_0x0093
            com.google.protobuf.I.g(r8, r2)
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0091
            java.lang.Object r0 = r11.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r2 = r0
            goto L_0x0075
        L_0x0091:
            r2 = 0
            goto L_0x0075
        L_0x0093:
            r17 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r3 & r17
            long r0 = (long) r0
            switch(r5) {
                case 0: goto L_0x0779;
                case 1: goto L_0x0753;
                case 2: goto L_0x072f;
                case 3: goto L_0x070a;
                case 4: goto L_0x06e5;
                case 5: goto L_0x06c0;
                case 6: goto L_0x069b;
                case 7: goto L_0x0674;
                case 8: goto L_0x063e;
                case 9: goto L_0x0615;
                case 10: goto L_0x05ee;
                case 11: goto L_0x05c9;
                case 12: goto L_0x05a4;
                case 13: goto L_0x057f;
                case 14: goto L_0x055a;
                case 15: goto L_0x0535;
                case 16: goto L_0x0510;
                case 17: goto L_0x04e4;
                case 18: goto L_0x04d0;
                case 19: goto L_0x04bc;
                case 20: goto L_0x04a8;
                case 21: goto L_0x0494;
                case 22: goto L_0x0480;
                case 23: goto L_0x046c;
                case 24: goto L_0x0458;
                case 25: goto L_0x0444;
                case 26: goto L_0x0431;
                case 27: goto L_0x041a;
                case 28: goto L_0x0407;
                case 29: goto L_0x03f3;
                case 30: goto L_0x03df;
                case 31: goto L_0x03cb;
                case 32: goto L_0x03b7;
                case 33: goto L_0x03a3;
                case 34: goto L_0x038f;
                case 35: goto L_0x037b;
                case 36: goto L_0x0367;
                case 37: goto L_0x0353;
                case 38: goto L_0x033f;
                case 39: goto L_0x032b;
                case 40: goto L_0x0317;
                case 41: goto L_0x0303;
                case 42: goto L_0x02ef;
                case 43: goto L_0x02db;
                case 44: goto L_0x02c8;
                case 45: goto L_0x02b5;
                case 46: goto L_0x02a2;
                case 47: goto L_0x028f;
                case 48: goto L_0x027c;
                case 49: goto L_0x0266;
                case 50: goto L_0x01e3;
                case 51: goto L_0x01cc;
                case 52: goto L_0x01b5;
                case 53: goto L_0x01a6;
                case 54: goto L_0x0197;
                case 55: goto L_0x0188;
                case 56: goto L_0x0179;
                case 57: goto L_0x016a;
                case 58: goto L_0x0153;
                case 59: goto L_0x0133;
                case 60: goto L_0x0120;
                case 61: goto L_0x010f;
                case 62: goto L_0x0101;
                case 63: goto L_0x00f3;
                case 64: goto L_0x00e5;
                case 65: goto L_0x00d7;
                case 66: goto L_0x00c9;
                case 67: goto L_0x00bb;
                case 68: goto L_0x00a9;
                default: goto L_0x009c;
            }
        L_0x009c:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r13 = r4
            goto L_0x079e
        L_0x00a9:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            java.lang.Object r0 = r14.getObject(r7, r0)
            com.google.protobuf.Z0 r1 = r6.p(r4)
            r8.h(r10, r0, r1)
            goto L_0x009c
        L_0x00bb:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            long r0 = E(r0, r7)
            r8.o(r10, r0)
            goto L_0x009c
        L_0x00c9:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            int r0 = D(r0, r7)
            r8.n(r10, r0)
            goto L_0x009c
        L_0x00d7:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            long r0 = E(r0, r7)
            r8.m(r10, r0)
            goto L_0x009c
        L_0x00e5:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            int r0 = D(r0, r7)
            r8.l(r10, r0)
            goto L_0x009c
        L_0x00f3:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            int r0 = D(r0, r7)
            r8.d(r10, r0)
            goto L_0x009c
        L_0x0101:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            int r0 = D(r0, r7)
            r8.p(r10, r0)
            goto L_0x009c
        L_0x010f:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            java.lang.Object r0 = r14.getObject(r7, r0)
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            r8.b(r10, r0)
            goto L_0x009c
        L_0x0120:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            java.lang.Object r0 = r14.getObject(r7, r0)
            com.google.protobuf.Z0 r1 = r6.p(r4)
            r8.k(r10, r0, r1)
            goto L_0x009c
        L_0x0133:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            java.lang.Object r0 = r14.getObject(r7, r0)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x014c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r8.f14597a
            com.google.protobuf.w r1 = (com.google.protobuf.C0706w) r1
            r1.O0(r10, r0)
            goto L_0x009c
        L_0x014c:
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            r8.b(r10, r0)
            goto L_0x009c
        L_0x0153:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            com.google.protobuf.x1 r3 = com.google.protobuf.y1.f14590c
            java.lang.Object r0 = r3.k(r0, r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r8.a(r10, r0)
            goto L_0x009c
        L_0x016a:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            int r0 = D(r0, r7)
            r8.e(r10, r0)
            goto L_0x009c
        L_0x0179:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            long r0 = E(r0, r7)
            r8.f(r10, r0)
            goto L_0x009c
        L_0x0188:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            int r0 = D(r0, r7)
            r8.i(r10, r0)
            goto L_0x009c
        L_0x0197:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            long r0 = E(r0, r7)
            r8.q(r10, r0)
            goto L_0x009c
        L_0x01a6:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            long r0 = E(r0, r7)
            r8.j(r10, r0)
            goto L_0x009c
        L_0x01b5:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            com.google.protobuf.x1 r3 = com.google.protobuf.y1.f14590c
            java.lang.Object r0 = r3.k(r0, r7)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r8.g(r10, r0)
            goto L_0x009c
        L_0x01cc:
            boolean r3 = r6.t(r7, r10, r4)
            if (r3 == 0) goto L_0x009c
            com.google.protobuf.x1 r3 = com.google.protobuf.y1.f14590c
            java.lang.Object r0 = r3.k(r0, r7)
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r8.c(r10, r0)
            goto L_0x009c
        L_0x01e3:
            java.lang.Object r0 = r14.getObject(r7, r0)
            if (r0 == 0) goto L_0x0259
            java.lang.Object r1 = r6.o(r4)
            com.google.protobuf.C0 r3 = r6.f14382o
            r3.getClass()
            com.google.protobuf.A0 r1 = (com.google.protobuf.A0) r1
            C.c r1 = r1.f14344a
            com.google.protobuf.B0 r0 = (com.google.protobuf.B0) r0
            java.lang.Object r3 = r8.f14597a
            com.google.protobuf.w r3 = (com.google.protobuf.C0706w) r3
            r3.getClass()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0207:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0259
            java.lang.Object r5 = r0.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            r18 = r0
            r0 = 2
            r3.Q0(r10, r0)
            java.lang.Object r0 = r5.getKey()
            r21 = r2
            java.lang.Object r2 = r5.getValue()
            r22 = r13
            java.lang.Object r13 = r1.f463b
            com.google.protobuf.F1 r13 = (com.google.protobuf.F1) r13
            r23 = r11
            r11 = 1
            int r0 = com.google.protobuf.P.c(r13, r11, r0)
            java.lang.Object r11 = r1.f464c
            com.google.protobuf.H1 r11 = (com.google.protobuf.H1) r11
            r24 = r1
            r1 = 2
            int r2 = com.google.protobuf.P.c(r11, r1, r2)
            int r2 = r2 + r0
            r3.S0(r2)
            java.lang.Object r0 = r5.getKey()
            java.lang.Object r2 = r5.getValue()
            r5 = 1
            com.google.protobuf.P.r(r3, r13, r5, r0)
            com.google.protobuf.P.r(r3, r11, r1, r2)
            r0 = r18
            r2 = r21
            r13 = r22
            r11 = r23
            r1 = r24
            goto L_0x0207
        L_0x0259:
            r21 = r2
            r23 = r11
            r22 = r13
        L_0x025f:
            r13 = r4
            r16 = r12
            r19 = 0
            goto L_0x079e
        L_0x0266:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.Z0 r1 = r6.p(r4)
            com.google.protobuf.C0654a1.K(r2, r0, r8, r1)
            goto L_0x025f
        L_0x027c:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            r3 = 1
            com.google.protobuf.C0654a1.R(r2, r0, r8, r3)
            goto L_0x025f
        L_0x028f:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.Q(r2, r0, r8, r3)
            goto L_0x025f
        L_0x02a2:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.P(r2, r0, r8, r3)
            goto L_0x025f
        L_0x02b5:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.O(r2, r0, r8, r3)
            goto L_0x025f
        L_0x02c8:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.G(r2, r0, r8, r3)
            goto L_0x025f
        L_0x02db:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.T(r2, r0, r8, r3)
            goto L_0x025f
        L_0x02ef:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.D(r2, r0, r8, r3)
            goto L_0x025f
        L_0x0303:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.H(r2, r0, r8, r3)
            goto L_0x025f
        L_0x0317:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.I(r2, r0, r8, r3)
            goto L_0x025f
        L_0x032b:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.L(r2, r0, r8, r3)
            goto L_0x025f
        L_0x033f:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.U(r2, r0, r8, r3)
            goto L_0x025f
        L_0x0353:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.M(r2, r0, r8, r3)
            goto L_0x025f
        L_0x0367:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.J(r2, r0, r8, r3)
            goto L_0x025f
        L_0x037b:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 1
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.F(r2, r0, r8, r3)
            goto L_0x025f
        L_0x038f:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            r3 = 0
            com.google.protobuf.C0654a1.R(r2, r0, r8, r3)
            goto L_0x025f
        L_0x03a3:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.Q(r2, r0, r8, r3)
            goto L_0x025f
        L_0x03b7:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.P(r2, r0, r8, r3)
            goto L_0x025f
        L_0x03cb:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.O(r2, r0, r8, r3)
            goto L_0x025f
        L_0x03df:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.G(r2, r0, r8, r3)
            goto L_0x025f
        L_0x03f3:
            r21 = r2
            r23 = r11
            r22 = r13
            r3 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.T(r2, r0, r8, r3)
            goto L_0x025f
        L_0x0407:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.E(r2, r0, r8)
            goto L_0x025f
        L_0x041a:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.Z0 r1 = r6.p(r4)
            com.google.protobuf.C0654a1.N(r2, r0, r8, r1)
            goto L_0x025f
        L_0x0431:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.S(r2, r0, r8)
            goto L_0x025f
        L_0x0444:
            r21 = r2
            r23 = r11
            r22 = r13
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            r5 = 0
            com.google.protobuf.C0654a1.D(r2, r0, r8, r5)
            goto L_0x025f
        L_0x0458:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.H(r2, r0, r8, r5)
            goto L_0x025f
        L_0x046c:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.I(r2, r0, r8, r5)
            goto L_0x025f
        L_0x0480:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.L(r2, r0, r8, r5)
            goto L_0x025f
        L_0x0494:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.U(r2, r0, r8, r5)
            goto L_0x025f
        L_0x04a8:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.M(r2, r0, r8, r5)
            goto L_0x025f
        L_0x04bc:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.J(r2, r0, r8, r5)
            goto L_0x025f
        L_0x04d0:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r12[r4]
            java.lang.Object r0 = r14.getObject(r7, r0)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.C0654a1.F(r2, r0, r8, r5)
            goto L_0x025f
        L_0x04e4:
            r21 = r2
            r23 = r11
            r22 = r13
            r5 = 0
            r2 = r0
            r0 = r26
            r1 = r27
            r13 = r12
            r11 = r2
            r2 = r4
            r3 = r15
            r16 = r13
            r13 = r4
            r4 = r20
            r19 = 0
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            java.lang.Object r0 = r14.getObject(r7, r11)
            com.google.protobuf.Z0 r1 = r6.p(r13)
            r8.h(r10, r0, r1)
            goto L_0x079e
        L_0x0510:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            long r0 = r14.getLong(r7, r11)
            r8.o(r10, r0)
            goto L_0x079e
        L_0x0535:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            int r0 = r14.getInt(r7, r11)
            r8.n(r10, r0)
            goto L_0x079e
        L_0x055a:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            long r0 = r14.getLong(r7, r11)
            r8.m(r10, r0)
            goto L_0x079e
        L_0x057f:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            int r0 = r14.getInt(r7, r11)
            r8.l(r10, r0)
            goto L_0x079e
        L_0x05a4:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            int r0 = r14.getInt(r7, r11)
            r8.d(r10, r0)
            goto L_0x079e
        L_0x05c9:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            int r0 = r14.getInt(r7, r11)
            r8.p(r10, r0)
            goto L_0x079e
        L_0x05ee:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            java.lang.Object r0 = r14.getObject(r7, r11)
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            r8.b(r10, r0)
            goto L_0x079e
        L_0x0615:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            java.lang.Object r0 = r14.getObject(r7, r11)
            com.google.protobuf.Z0 r1 = r6.p(r13)
            r8.k(r10, r0, r1)
            goto L_0x079e
        L_0x063e:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            java.lang.Object r0 = r14.getObject(r7, r11)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x066d
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r8.f14597a
            com.google.protobuf.w r1 = (com.google.protobuf.C0706w) r1
            r1.O0(r10, r0)
            goto L_0x079e
        L_0x066d:
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            r8.b(r10, r0)
            goto L_0x079e
        L_0x0674:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            com.google.protobuf.x1 r0 = com.google.protobuf.y1.f14590c
            boolean r0 = r0.d(r11, r7)
            r8.a(r10, r0)
            goto L_0x079e
        L_0x069b:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            int r0 = r14.getInt(r7, r11)
            r8.e(r10, r0)
            goto L_0x079e
        L_0x06c0:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            long r0 = r14.getLong(r7, r11)
            r8.f(r10, r0)
            goto L_0x079e
        L_0x06e5:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            int r0 = r14.getInt(r7, r11)
            r8.i(r10, r0)
            goto L_0x079e
        L_0x070a:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            long r0 = r14.getLong(r7, r11)
            r8.q(r10, r0)
            goto L_0x079e
        L_0x072f:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            long r0 = r14.getLong(r7, r11)
            r8.j(r10, r0)
            goto L_0x079e
        L_0x0753:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            com.google.protobuf.x1 r0 = com.google.protobuf.y1.f14590c
            float r0 = r0.h(r11, r7)
            r8.g(r10, r0)
            goto L_0x079e
        L_0x0779:
            r21 = r2
            r23 = r11
            r16 = r12
            r22 = r13
            r19 = 0
            r11 = r0
            r13 = r4
            r0 = r26
            r1 = r27
            r2 = r13
            r3 = r15
            r4 = r20
            r5 = r18
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x079e
            com.google.protobuf.x1 r0 = com.google.protobuf.y1.f14590c
            double r0 = r0.g(r11, r7)
            r8.c(r10, r0)
        L_0x079e:
            int r4 = r13 + 3
            r0 = r15
            r12 = r16
            r2 = r20
            r1 = r21
            r13 = r22
            r11 = r23
            goto L_0x0031
        L_0x07ad:
            r18 = r1
            r23 = r11
        L_0x07b1:
            if (r1 == 0) goto L_0x07c9
            r9.getClass()
            com.google.protobuf.I.g(r8, r1)
            boolean r0 = r23.hasNext()
            if (r0 == 0) goto L_0x07c7
            java.lang.Object r0 = r23.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r1 = r0
            goto L_0x07b1
        L_0x07c7:
            r1 = 0
            goto L_0x07b1
        L_0x07c9:
            com.google.protobuf.q1 r0 = r6.f14380m
            r0.getClass()
            r0 = r7
            com.google.protobuf.b0 r0 = (com.google.protobuf.C0656b0) r0
            com.google.protobuf.p1 r0 = r0.unknownFields
            r0.g(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.V(java.lang.Object, com.google.protobuf.z0):void");
    }

    public final void a(Object obj, Object obj2) {
        k(obj);
        obj2.getClass();
        int i6 = 0;
        while (true) {
            int[] iArr = this.f14369a;
            if (i6 < iArr.length) {
                int U9 = U(i6);
                long j5 = (long) (1048575 & U9);
                int i9 = iArr[i6];
                switch (T(U9)) {
                    case 0:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.o(obj, j5, y1.f14590c.g(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 1:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.p(obj, j5, y1.f14590c.h(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 2:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.r(obj, j5, y1.f14590c.j(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 3:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.r(obj, j5, y1.f14590c.j(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 4:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.q(obj, j5, y1.f14590c.i(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 5:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.r(obj, j5, y1.f14590c.j(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 6:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.q(obj, j5, y1.f14590c.i(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 7:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.k(obj, j5, y1.f14590c.d(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 8:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.s(j5, obj, y1.f14590c.k(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 9:
                        w(obj, obj2, i6);
                        break;
                    case 10:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.s(j5, obj, y1.f14590c.k(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 11:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.q(obj, j5, y1.f14590c.i(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 12:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.q(obj, j5, y1.f14590c.i(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 13:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.q(obj, j5, y1.f14590c.i(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 14:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.r(obj, j5, y1.f14590c.j(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 15:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.q(obj, j5, y1.f14590c.i(j5, obj2));
                            O(i6, obj);
                            break;
                        }
                    case 16:
                        if (!q(i6, obj2)) {
                            break;
                        } else {
                            y1.r(obj, j5, y1.f14590c.j(j5, obj2));
                            O(i6, obj);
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
                        this.f14379l.b(j5, obj, obj2);
                        break;
                    case 50:
                        Class cls = C0654a1.f14478a;
                        x1 x1Var = y1.f14590c;
                        Object k2 = x1Var.k(j5, obj);
                        Object k5 = x1Var.k(j5, obj2);
                        this.f14382o.getClass();
                        y1.s(j5, obj, C0.e(k2, k5));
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
                        if (!t(obj2, i9, i6)) {
                            break;
                        } else {
                            y1.s(j5, obj, y1.f14590c.k(j5, obj2));
                            P(obj, i9, i6);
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
                        if (!t(obj2, i9, i6)) {
                            break;
                        } else {
                            y1.s(j5, obj, y1.f14590c.k(j5, obj2));
                            P(obj, i9, i6);
                            break;
                        }
                    case 68:
                        x(obj, obj2, i6);
                        break;
                }
                i6 += 3;
            } else {
                C0654a1.B(this.f14380m, obj, obj2);
                if (this.f14374f) {
                    this.f14381n.getClass();
                    P p5 = ((GeneratedMessageLite$ExtendableMessage) obj2).extensions;
                    if (!p5.f14432a.isEmpty()) {
                        ((GeneratedMessageLite$ExtendableMessage) obj).ensureExtensionsAreMutable().n(p5);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final void b(Object obj) {
        if (s(obj)) {
            if (obj instanceof C0656b0) {
                C0656b0 b0Var = (C0656b0) obj;
                b0Var.clearMemoizedSerializedSize();
                b0Var.clearMemoizedHashCode();
                b0Var.markImmutable();
            }
            int[] iArr = this.f14369a;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int U9 = U(i6);
                long j5 = (long) (1048575 & U9);
                int T7 = T(U9);
                if (T7 != 9) {
                    if (T7 == 60 || T7 == 68) {
                        if (t(obj, iArr[i6], i6)) {
                            p(i6).b(f14368q.getObject(obj, j5));
                        }
                    } else {
                        switch (T7) {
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
                                this.f14379l.a(j5, obj);
                                continue;
                            case 50:
                                Unsafe unsafe = f14368q;
                                Object object = unsafe.getObject(obj, j5);
                                if (object != null) {
                                    this.f14382o.getClass();
                                    C0.g(object);
                                    unsafe.putObject(obj, j5, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (q(i6, obj)) {
                    p(i6).b(f14368q.getObject(obj, j5));
                }
            }
            this.f14380m.getClass();
            q1.b(obj);
            if (this.f14374f) {
                this.f14381n.getClass();
                I.e(obj);
            }
        }
    }

    public final boolean c(Object obj) {
        int i6;
        int i9;
        Object obj2 = obj;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.f14377i) {
            int i13 = this.f14376h[i12];
            int[] iArr = this.f14369a;
            int i14 = iArr[i13];
            int U9 = U(i13);
            int i15 = iArr[i13 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i10) {
                if (i16 != 1048575) {
                    i11 = f14368q.getInt(obj2, (long) i16);
                }
                i6 = i11;
                i9 = i16;
            } else {
                i9 = i10;
                i6 = i11;
            }
            if ((268435456 & U9) != 0 && !r(obj, i13, i9, i6, i17)) {
                return false;
            }
            int T7 = T(U9);
            if (T7 != 9 && T7 != 17) {
                if (T7 != 27) {
                    if (T7 == 60 || T7 == 68) {
                        if (t(obj2, i14, i13)) {
                            if (!p(i13).c(y1.f14590c.k((long) (U9 & 1048575), obj2))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else if (T7 != 49) {
                        if (T7 != 50) {
                            continue;
                        } else {
                            Object k2 = y1.f14590c.k((long) (U9 & 1048575), obj2);
                            this.f14382o.getClass();
                            B0 b02 = (B0) k2;
                            if (!b02.isEmpty() && ((H1) ((A0) o(i13)).f14344a.f464c).f14388a == K1.MESSAGE) {
                                Z0 z0 = null;
                                for (Object next : b02.values()) {
                                    if (z0 == null) {
                                        z0 = W0.f14450c.a(next.getClass());
                                    }
                                    if (!z0.c(next)) {
                                        return false;
                                    }
                                }
                                continue;
                            }
                        }
                    }
                }
                List list = (List) y1.f14590c.k((long) (U9 & 1048575), obj2);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Z0 p5 = p(i13);
                    for (int i18 = 0; i18 < list.size(); i18++) {
                        if (!p5.c(list.get(i18))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (r(obj, i13, i9, i6, i17)) {
                if (!p(i13).c(y1.f14590c.k((long) (U9 & 1048575), obj2))) {
                    return false;
                }
            } else {
                continue;
            }
            i12++;
            i10 = i9;
            i11 = i6;
        }
        if (this.f14374f) {
            this.f14381n.getClass();
            if (!I.c(obj).j()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f8, code lost:
        r12 = r0 + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01a6, code lost:
        r12 = r12 + ((r2 + r1) + r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(com.google.protobuf.C0656b0 r17) {
        /*
            r16 = this;
            r6 = r16
            r7 = r17
            sun.misc.Unsafe r8 = f14368q
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r11 = 0
            r12 = 0
        L_0x000f:
            int[] r2 = r6.f14369a
            int r3 = r2.length
            if (r11 >= r3) goto L_0x0545
            int r3 = r6.U(r11)
            int r4 = T(r3)
            r13 = r2[r11]
            int r5 = r11 + 2
            r2 = r2[r5]
            r5 = r2 & r10
            r14 = 17
            if (r4 > r14) goto L_0x003e
            if (r5 == r0) goto L_0x0035
            if (r5 != r10) goto L_0x002e
            r1 = 0
            goto L_0x0034
        L_0x002e:
            long r0 = (long) r5
            int r0 = r8.getInt(r7, r0)
            r1 = r0
        L_0x0034:
            r0 = r5
        L_0x0035:
            int r2 = r2 >>> 20
            r5 = 1
            int r2 = r5 << r2
            r14 = r0
            r15 = r1
            r5 = r2
            goto L_0x0041
        L_0x003e:
            r14 = r0
            r15 = r1
            r5 = 0
        L_0x0041:
            r0 = r3 & r10
            long r2 = (long) r0
            com.google.protobuf.Q r0 = com.google.protobuf.Q.DOUBLE_LIST_PACKED
            int r0 = r0.a()
            if (r4 < r0) goto L_0x0052
            com.google.protobuf.Q r0 = com.google.protobuf.Q.SINT64_LIST_PACKED
            int r0 = r0.a()
        L_0x0052:
            switch(r4) {
                case 0: goto L_0x0529;
                case 1: goto L_0x0516;
                case 2: goto L_0x04fe;
                case 3: goto L_0x04e6;
                case 4: goto L_0x04ce;
                case 5: goto L_0x04bb;
                case 6: goto L_0x04a8;
                case 7: goto L_0x0495;
                case 8: goto L_0x046f;
                case 9: goto L_0x0453;
                case 10: goto L_0x0439;
                case 11: goto L_0x0421;
                case 12: goto L_0x0409;
                case 13: goto L_0x03f6;
                case 14: goto L_0x03e3;
                case 15: goto L_0x03cb;
                case 16: goto L_0x03b3;
                case 17: goto L_0x0394;
                case 18: goto L_0x0388;
                case 19: goto L_0x037c;
                case 20: goto L_0x0370;
                case 21: goto L_0x0364;
                case 22: goto L_0x0358;
                case 23: goto L_0x034c;
                case 24: goto L_0x0340;
                case 25: goto L_0x0334;
                case 26: goto L_0x0328;
                case 27: goto L_0x0318;
                case 28: goto L_0x030c;
                case 29: goto L_0x0300;
                case 30: goto L_0x02f4;
                case 31: goto L_0x02e8;
                case 32: goto L_0x02dc;
                case 33: goto L_0x02d0;
                case 34: goto L_0x02c4;
                case 35: goto L_0x02ae;
                case 36: goto L_0x0298;
                case 37: goto L_0x0282;
                case 38: goto L_0x026c;
                case 39: goto L_0x0256;
                case 40: goto L_0x0240;
                case 41: goto L_0x022a;
                case 42: goto L_0x0214;
                case 43: goto L_0x01ff;
                case 44: goto L_0x01ea;
                case 45: goto L_0x01d5;
                case 46: goto L_0x01c0;
                case 47: goto L_0x01ab;
                case 48: goto L_0x0192;
                case 49: goto L_0x0182;
                case 50: goto L_0x016f;
                case 51: goto L_0x0163;
                case 52: goto L_0x0157;
                case 53: goto L_0x0147;
                case 54: goto L_0x0137;
                case 55: goto L_0x0127;
                case 56: goto L_0x011b;
                case 57: goto L_0x010f;
                case 58: goto L_0x0103;
                case 59: goto L_0x00e4;
                case 60: goto L_0x00d1;
                case 61: goto L_0x00c0;
                case 62: goto L_0x00b1;
                case 63: goto L_0x00a2;
                case 64: goto L_0x0097;
                case 65: goto L_0x008c;
                case 66: goto L_0x007d;
                case 67: goto L_0x006e;
                case 68: goto L_0x0057;
                default: goto L_0x0055;
            }
        L_0x0055:
            goto L_0x053c
        L_0x0057:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r2)
            com.google.protobuf.G0 r0 = (com.google.protobuf.G0) r0
            com.google.protobuf.Z0 r1 = r6.p(r11)
            int r0 = com.google.protobuf.C0706w.j0(r13, r0, r1)
        L_0x006b:
            int r12 = r12 + r0
            goto L_0x053c
        L_0x006e:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            long r0 = E(r2, r7)
            int r0 = com.google.protobuf.C0706w.q0(r13, r0)
            goto L_0x006b
        L_0x007d:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = D(r2, r7)
            int r0 = com.google.protobuf.C0706w.p0(r13, r0)
            goto L_0x006b
        L_0x008c:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.o0(r13)
            goto L_0x006b
        L_0x0097:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.n0(r13)
            goto L_0x006b
        L_0x00a2:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = D(r2, r7)
            int r0 = com.google.protobuf.C0706w.f0(r13, r0)
            goto L_0x006b
        L_0x00b1:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = D(r2, r7)
            int r0 = com.google.protobuf.C0706w.u0(r13, r0)
            goto L_0x006b
        L_0x00c0:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r2)
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            int r0 = com.google.protobuf.C0706w.c0(r13, r0)
            goto L_0x006b
        L_0x00d1:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r2)
            com.google.protobuf.Z0 r1 = r6.p(r11)
            int r0 = com.google.protobuf.C0654a1.o(r13, r0, r1)
            goto L_0x006b
        L_0x00e4:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r2)
            boolean r1 = r0 instanceof com.google.protobuf.C0691o
            if (r1 == 0) goto L_0x00fc
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            int r0 = com.google.protobuf.C0706w.c0(r13, r0)
        L_0x00f8:
            int r0 = r0 + r12
            r12 = r0
            goto L_0x053c
        L_0x00fc:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.google.protobuf.C0706w.r0(r13, r0)
            goto L_0x00f8
        L_0x0103:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.b0(r13)
            goto L_0x006b
        L_0x010f:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.g0(r13)
            goto L_0x006b
        L_0x011b:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.h0(r13)
            goto L_0x006b
        L_0x0127:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = D(r2, r7)
            int r0 = com.google.protobuf.C0706w.k0(r13, r0)
            goto L_0x006b
        L_0x0137:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            long r0 = E(r2, r7)
            int r0 = com.google.protobuf.C0706w.w0(r13, r0)
            goto L_0x006b
        L_0x0147:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            long r0 = E(r2, r7)
            int r0 = com.google.protobuf.C0706w.m0(r13, r0)
            goto L_0x006b
        L_0x0157:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.i0(r13)
            goto L_0x006b
        L_0x0163:
            boolean r0 = r6.t(r7, r13, r11)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.e0(r13)
            goto L_0x006b
        L_0x016f:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.lang.Object r1 = r6.o(r11)
            com.google.protobuf.C0 r2 = r6.f14382o
            r2.getClass()
            int r0 = com.google.protobuf.C0.c(r0, r1, r13)
            goto L_0x006b
        L_0x0182:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.Z0 r1 = r6.p(r11)
            int r0 = com.google.protobuf.C0654a1.j(r13, r0, r1)
            goto L_0x006b
        L_0x0192:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.t(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
        L_0x01a6:
            int r2 = r2 + r1
            int r2 = r2 + r0
            int r12 = r12 + r2
            goto L_0x053c
        L_0x01ab:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.r(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x01c0:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.i(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x01d5:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.g(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x01ea:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.e(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x01ff:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.w(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x0214:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.b(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x022a:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.g(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x0240:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.i(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x0256:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.l(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x026c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.y(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x0282:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.n(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x0298:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.g(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x02ae:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.i(r0)
            if (r0 <= 0) goto L_0x053c
            int r1 = com.google.protobuf.C0706w.t0(r13)
            int r2 = com.google.protobuf.C0706w.v0(r0)
            goto L_0x01a6
        L_0x02c4:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.s(r13, r0)
            goto L_0x006b
        L_0x02d0:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.q(r13, r0)
            goto L_0x006b
        L_0x02dc:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.h(r13, r0)
            goto L_0x006b
        L_0x02e8:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.f(r13, r0)
            goto L_0x006b
        L_0x02f4:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.d(r13, r0)
            goto L_0x006b
        L_0x0300:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.v(r13, r0)
            goto L_0x006b
        L_0x030c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.c(r13, r0)
            goto L_0x006b
        L_0x0318:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            com.google.protobuf.Z0 r1 = r6.p(r11)
            int r0 = com.google.protobuf.C0654a1.p(r13, r0, r1)
            goto L_0x006b
        L_0x0328:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.u(r13, r0)
            goto L_0x006b
        L_0x0334:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.a(r13, r0)
            goto L_0x006b
        L_0x0340:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.f(r13, r0)
            goto L_0x006b
        L_0x034c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.h(r13, r0)
            goto L_0x006b
        L_0x0358:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.k(r13, r0)
            goto L_0x006b
        L_0x0364:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.x(r13, r0)
            goto L_0x006b
        L_0x0370:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.m(r13, r0)
            goto L_0x006b
        L_0x037c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.f(r13, r0)
            goto L_0x006b
        L_0x0388:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.protobuf.C0654a1.h(r13, r0)
            goto L_0x006b
        L_0x0394:
            r0 = r16
            r1 = r17
            r3 = r2
            r2 = r11
            r9 = r3
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.protobuf.G0 r0 = (com.google.protobuf.G0) r0
            com.google.protobuf.Z0 r1 = r6.p(r11)
            int r0 = com.google.protobuf.C0706w.j0(r13, r0, r1)
            goto L_0x006b
        L_0x03b3:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            long r0 = r8.getLong(r7, r9)
            int r0 = com.google.protobuf.C0706w.q0(r13, r0)
            goto L_0x006b
        L_0x03cb:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.C0706w.p0(r13, r0)
            goto L_0x006b
        L_0x03e3:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.o0(r13)
            goto L_0x006b
        L_0x03f6:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.n0(r13)
            goto L_0x006b
        L_0x0409:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.C0706w.f0(r13, r0)
            goto L_0x006b
        L_0x0421:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.C0706w.u0(r13, r0)
            goto L_0x006b
        L_0x0439:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            int r0 = com.google.protobuf.C0706w.c0(r13, r0)
            goto L_0x006b
        L_0x0453:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.protobuf.Z0 r1 = r6.p(r11)
            int r0 = com.google.protobuf.C0654a1.o(r13, r0, r1)
            goto L_0x006b
        L_0x046f:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            java.lang.Object r0 = r8.getObject(r7, r9)
            boolean r1 = r0 instanceof com.google.protobuf.C0691o
            if (r1 == 0) goto L_0x048d
            com.google.protobuf.o r0 = (com.google.protobuf.C0691o) r0
            int r0 = com.google.protobuf.C0706w.c0(r13, r0)
            goto L_0x00f8
        L_0x048d:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.google.protobuf.C0706w.r0(r13, r0)
            goto L_0x00f8
        L_0x0495:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.b0(r13)
            goto L_0x006b
        L_0x04a8:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.g0(r13)
            goto L_0x006b
        L_0x04bb:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.h0(r13)
            goto L_0x006b
        L_0x04ce:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = r8.getInt(r7, r9)
            int r0 = com.google.protobuf.C0706w.k0(r13, r0)
            goto L_0x006b
        L_0x04e6:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            long r0 = r8.getLong(r7, r9)
            int r0 = com.google.protobuf.C0706w.w0(r13, r0)
            goto L_0x006b
        L_0x04fe:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            long r0 = r8.getLong(r7, r9)
            int r0 = com.google.protobuf.C0706w.m0(r13, r0)
            goto L_0x006b
        L_0x0516:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.i0(r13)
            goto L_0x006b
        L_0x0529:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x053c
            int r0 = com.google.protobuf.C0706w.e0(r13)
            goto L_0x006b
        L_0x053c:
            int r11 = r11 + 3
            r0 = r14
            r1 = r15
            r10 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000f
        L_0x0545:
            com.google.protobuf.q1 r0 = r6.f14380m
            r0.getClass()
            com.google.protobuf.p1 r0 = r7.unknownFields
            int r0 = r0.c()
            int r0 = r0 + r12
            boolean r1 = r6.f14374f
            if (r1 == 0) goto L_0x0563
            com.google.protobuf.I r1 = r6.f14381n
            r1.getClass()
            com.google.protobuf.P r1 = com.google.protobuf.I.c(r17)
            int r1 = r1.h()
            int r0 = r0 + r1
        L_0x0563:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.d(com.google.protobuf.b0):int");
    }

    public final void e(Object obj, C0713z0 z0Var) {
        z0Var.getClass();
        V(obj, z0Var);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0074, code lost:
        if (com.google.protobuf.C0654a1.C(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008a, code lost:
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009e, code lost:
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b4, code lost:
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c8, code lost:
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00dc, code lost:
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f0, code lost:
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0108, code lost:
        if (com.google.protobuf.C0654a1.C(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0120, code lost:
        if (com.google.protobuf.C0654a1.C(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0138, code lost:
        if (com.google.protobuf.C0654a1.C(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x014c, code lost:
        if (r5.d(r7, r12) == r5.d(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0160, code lost:
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0176, code lost:
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x018a, code lost:
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x019f, code lost:
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01b4, code lost:
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01cf, code lost:
        if (java.lang.Float.floatToIntBits(r5.h(r7, r12)) == java.lang.Float.floatToIntBits(r5.h(r7, r13))) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01ec, code lost:
        if (java.lang.Double.doubleToLongBits(r5.g(r7, r12)) == java.lang.Double.doubleToLongBits(r5.g(r7, r13))) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (com.google.protobuf.C0654a1.C(r9.k(r7, r12), r9.k(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        r4 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(com.google.protobuf.C0656b0 r12, com.google.protobuf.C0656b0 r13) {
        /*
            r11 = this;
            int[] r0 = r11.f14369a
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x0005:
            r4 = 1
            if (r3 >= r1) goto L_0x01f5
            int r5 = r11.U(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            int r5 = T(r5)
            switch(r5) {
                case 0: goto L_0x01d2;
                case 1: goto L_0x01b7;
                case 2: goto L_0x01a2;
                case 3: goto L_0x018d;
                case 4: goto L_0x017a;
                case 5: goto L_0x0164;
                case 6: goto L_0x0150;
                case 7: goto L_0x013c;
                case 8: goto L_0x0124;
                case 9: goto L_0x010c;
                case 10: goto L_0x00f4;
                case 11: goto L_0x00e0;
                case 12: goto L_0x00cc;
                case 13: goto L_0x00b8;
                case 14: goto L_0x00a2;
                case 15: goto L_0x008e;
                case 16: goto L_0x0078;
                case 17: goto L_0x0060;
                case 18: goto L_0x0050;
                case 19: goto L_0x0050;
                case 20: goto L_0x0050;
                case 21: goto L_0x0050;
                case 22: goto L_0x0050;
                case 23: goto L_0x0050;
                case 24: goto L_0x0050;
                case 25: goto L_0x0050;
                case 26: goto L_0x0050;
                case 27: goto L_0x0050;
                case 28: goto L_0x0050;
                case 29: goto L_0x0050;
                case 30: goto L_0x0050;
                case 31: goto L_0x0050;
                case 32: goto L_0x0050;
                case 33: goto L_0x0050;
                case 34: goto L_0x0050;
                case 35: goto L_0x0050;
                case 36: goto L_0x0050;
                case 37: goto L_0x0050;
                case 38: goto L_0x0050;
                case 39: goto L_0x0050;
                case 40: goto L_0x0050;
                case 41: goto L_0x0050;
                case 42: goto L_0x0050;
                case 43: goto L_0x0050;
                case 44: goto L_0x0050;
                case 45: goto L_0x0050;
                case 46: goto L_0x0050;
                case 47: goto L_0x0050;
                case 48: goto L_0x0050;
                case 49: goto L_0x0050;
                case 50: goto L_0x0040;
                case 51: goto L_0x001b;
                case 52: goto L_0x001b;
                case 53: goto L_0x001b;
                case 54: goto L_0x001b;
                case 55: goto L_0x001b;
                case 56: goto L_0x001b;
                case 57: goto L_0x001b;
                case 58: goto L_0x001b;
                case 59: goto L_0x001b;
                case 60: goto L_0x001b;
                case 61: goto L_0x001b;
                case 62: goto L_0x001b;
                case 63: goto L_0x001b;
                case 64: goto L_0x001b;
                case 65: goto L_0x001b;
                case 66: goto L_0x001b;
                case 67: goto L_0x001b;
                case 68: goto L_0x001b;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x01ee
        L_0x001b:
            int r5 = r3 + 2
            r5 = r0[r5]
            r5 = r5 & r6
            long r5 = (long) r5
            com.google.protobuf.x1 r9 = com.google.protobuf.y1.f14590c
            int r10 = r9.i(r5, r12)
            int r5 = r9.i(r5, r13)
            if (r10 != r5) goto L_0x003d
            java.lang.Object r5 = r9.k(r7, r12)
            java.lang.Object r6 = r9.k(r7, r13)
            boolean r5 = com.google.protobuf.C0654a1.C(r5, r6)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x003d:
            r4 = 0
            goto L_0x01ee
        L_0x0040:
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r5 = r4.k(r7, r12)
            java.lang.Object r4 = r4.k(r7, r13)
            boolean r4 = com.google.protobuf.C0654a1.C(r5, r4)
            goto L_0x01ee
        L_0x0050:
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r5 = r4.k(r7, r12)
            java.lang.Object r4 = r4.k(r7, r13)
            boolean r4 = com.google.protobuf.C0654a1.C(r5, r4)
            goto L_0x01ee
        L_0x0060:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            java.lang.Object r6 = r5.k(r7, r12)
            java.lang.Object r5 = r5.k(r7, r13)
            boolean r5 = com.google.protobuf.C0654a1.C(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x0078:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            long r9 = r5.j(r7, r12)
            long r5 = r5.j(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x008e:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            int r6 = r5.i(r7, r12)
            int r5 = r5.i(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00a2:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            long r9 = r5.j(r7, r12)
            long r5 = r5.j(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x00b8:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            int r6 = r5.i(r7, r12)
            int r5 = r5.i(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00cc:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            int r6 = r5.i(r7, r12)
            int r5 = r5.i(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00e0:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            int r6 = r5.i(r7, r12)
            int r5 = r5.i(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00f4:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            java.lang.Object r6 = r5.k(r7, r12)
            java.lang.Object r5 = r5.k(r7, r13)
            boolean r5 = com.google.protobuf.C0654a1.C(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x010c:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            java.lang.Object r6 = r5.k(r7, r12)
            java.lang.Object r5 = r5.k(r7, r13)
            boolean r5 = com.google.protobuf.C0654a1.C(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x0124:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            java.lang.Object r6 = r5.k(r7, r12)
            java.lang.Object r5 = r5.k(r7, r13)
            boolean r5 = com.google.protobuf.C0654a1.C(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x013c:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            boolean r6 = r5.d(r7, r12)
            boolean r5 = r5.d(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x0150:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            int r6 = r5.i(r7, r12)
            int r5 = r5.i(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x0164:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            long r9 = r5.j(r7, r12)
            long r5 = r5.j(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x017a:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            int r6 = r5.i(r7, r12)
            int r5 = r5.i(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x018d:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            long r9 = r5.j(r7, r12)
            long r5 = r5.j(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x01a2:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            long r9 = r5.j(r7, r12)
            long r5 = r5.j(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x01b7:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            float r6 = r5.h(r7, r12)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.h(r7, r13)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x01d2:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.x1 r5 = com.google.protobuf.y1.f14590c
            double r9 = r5.g(r7, r12)
            long r9 = java.lang.Double.doubleToLongBits(r9)
            double r5 = r5.g(r7, r13)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
        L_0x01ee:
            if (r4 != 0) goto L_0x01f1
            return r2
        L_0x01f1:
            int r3 = r3 + 3
            goto L_0x0005
        L_0x01f5:
            com.google.protobuf.q1 r0 = r11.f14380m
            r0.getClass()
            com.google.protobuf.p1 r0 = r12.unknownFields
            com.google.protobuf.p1 r1 = r13.unknownFields
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0205
            return r2
        L_0x0205:
            boolean r0 = r11.f14374f
            if (r0 == 0) goto L_0x021b
            com.google.protobuf.I r0 = r11.f14381n
            r0.getClass()
            com.google.protobuf.GeneratedMessageLite$ExtendableMessage r12 = (com.google.protobuf.GeneratedMessageLite$ExtendableMessage) r12
            com.google.protobuf.P r12 = r12.extensions
            com.google.protobuf.GeneratedMessageLite$ExtendableMessage r13 = (com.google.protobuf.GeneratedMessageLite$ExtendableMessage) r13
            com.google.protobuf.P r13 = r13.extensions
            boolean r12 = r12.equals(r13)
            return r12
        L_0x021b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.f(com.google.protobuf.b0, com.google.protobuf.b0):boolean");
    }

    public final void g(Object obj, byte[] bArr, int i6, int i9, C0673h hVar) {
        G(obj, bArr, i6, i9, 0, hVar);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00df, code lost:
        if (r4 != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e1, code lost:
        r8 = 1231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e3, code lost:
        r3 = r8 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0199, code lost:
        r3 = (r3 * 53) + r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0033, code lost:
        r3 = r4 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0217, code lost:
        if (r4 != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0279, code lost:
        r2 = r2 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h(com.google.protobuf.C0656b0 r12) {
        /*
            r11 = this;
            int[] r0 = r11.f14369a
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x0005:
            if (r2 >= r1) goto L_0x027d
            int r4 = r11.U(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            int r4 = T(r4)
            r8 = 1237(0x4d5, float:1.733E-42)
            r9 = 1231(0x4cf, float:1.725E-42)
            r10 = 37
            switch(r4) {
                case 0: goto L_0x0267;
                case 1: goto L_0x0259;
                case 2: goto L_0x024b;
                case 3: goto L_0x023d;
                case 4: goto L_0x0233;
                case 5: goto L_0x0225;
                case 6: goto L_0x021b;
                case 7: goto L_0x020d;
                case 8: goto L_0x01fd;
                case 9: goto L_0x01f0;
                case 10: goto L_0x01e2;
                case 11: goto L_0x01d8;
                case 12: goto L_0x01ce;
                case 13: goto L_0x01c4;
                case 14: goto L_0x01b6;
                case 15: goto L_0x01ac;
                case 16: goto L_0x019e;
                case 17: goto L_0x018d;
                case 18: goto L_0x017f;
                case 19: goto L_0x017f;
                case 20: goto L_0x017f;
                case 21: goto L_0x017f;
                case 22: goto L_0x017f;
                case 23: goto L_0x017f;
                case 24: goto L_0x017f;
                case 25: goto L_0x017f;
                case 26: goto L_0x017f;
                case 27: goto L_0x017f;
                case 28: goto L_0x017f;
                case 29: goto L_0x017f;
                case 30: goto L_0x017f;
                case 31: goto L_0x017f;
                case 32: goto L_0x017f;
                case 33: goto L_0x017f;
                case 34: goto L_0x017f;
                case 35: goto L_0x017f;
                case 36: goto L_0x017f;
                case 37: goto L_0x017f;
                case 38: goto L_0x017f;
                case 39: goto L_0x017f;
                case 40: goto L_0x017f;
                case 41: goto L_0x017f;
                case 42: goto L_0x017f;
                case 43: goto L_0x017f;
                case 44: goto L_0x017f;
                case 45: goto L_0x017f;
                case 46: goto L_0x017f;
                case 47: goto L_0x017f;
                case 48: goto L_0x017f;
                case 49: goto L_0x017f;
                case 50: goto L_0x0171;
                case 51: goto L_0x0153;
                case 52: goto L_0x0139;
                case 53: goto L_0x0127;
                case 54: goto L_0x0115;
                case 55: goto L_0x0107;
                case 56: goto L_0x00f5;
                case 57: goto L_0x00e7;
                case 58: goto L_0x00c9;
                case 59: goto L_0x00b3;
                case 60: goto L_0x00a0;
                case 61: goto L_0x008d;
                case 62: goto L_0x0080;
                case 63: goto L_0x0073;
                case 64: goto L_0x0066;
                case 65: goto L_0x0055;
                case 66: goto L_0x0048;
                case 67: goto L_0x0037;
                case 68: goto L_0x0021;
                default: goto L_0x001f;
            }
        L_0x001f:
            goto L_0x0279
        L_0x0021:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L_0x0033:
            int r4 = r4 + r3
            r3 = r4
            goto L_0x0279
        L_0x0037:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0048:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L_0x0033
        L_0x0055:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0066:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L_0x0033
        L_0x0073:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L_0x0033
        L_0x0080:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L_0x0033
        L_0x008d:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00a0:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00b3:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00c9:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = com.google.protobuf.C0690n0.f14517a
            if (r4 == 0) goto L_0x00e3
        L_0x00e1:
            r8 = 1231(0x4cf, float:1.725E-42)
        L_0x00e3:
            int r8 = r8 + r3
            r3 = r8
            goto L_0x0279
        L_0x00e7:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L_0x0033
        L_0x00f5:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0107:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L_0x0033
        L_0x0115:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0127:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0139:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L_0x0033
        L_0x0153:
            boolean r4 = r11.t(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0171:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x017f:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x018d:
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            if (r4 == 0) goto L_0x0199
            int r10 = r4.hashCode()
        L_0x0199:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L_0x0279
        L_0x019e:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            long r4 = r4.j(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x01ac:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            int r4 = r4.i(r6, r12)
            goto L_0x0033
        L_0x01b6:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            long r4 = r4.j(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x01c4:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            int r4 = r4.i(r6, r12)
            goto L_0x0033
        L_0x01ce:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            int r4 = r4.i(r6, r12)
            goto L_0x0033
        L_0x01d8:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            int r4 = r4.i(r6, r12)
            goto L_0x0033
        L_0x01e2:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x01f0:
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            if (r4 == 0) goto L_0x0199
            int r10 = r4.hashCode()
            goto L_0x0199
        L_0x01fd:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            java.lang.Object r4 = r4.k(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x020d:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            boolean r4 = r4.d(r6, r12)
            java.nio.charset.Charset r5 = com.google.protobuf.C0690n0.f14517a
            if (r4 == 0) goto L_0x00e3
            goto L_0x00e1
        L_0x021b:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            int r4 = r4.i(r6, r12)
            goto L_0x0033
        L_0x0225:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            long r4 = r4.j(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0233:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            int r4 = r4.i(r6, r12)
            goto L_0x0033
        L_0x023d:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            long r4 = r4.j(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x024b:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            long r4 = r4.j(r6, r12)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0259:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            float r4 = r4.h(r6, r12)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L_0x0033
        L_0x0267:
            int r3 = r3 * 53
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            double r4 = r4.g(r6, r12)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.protobuf.C0690n0.b(r4)
            goto L_0x0033
        L_0x0279:
            int r2 = r2 + 3
            goto L_0x0005
        L_0x027d:
            int r3 = r3 * 53
            com.google.protobuf.q1 r0 = r11.f14380m
            r0.getClass()
            com.google.protobuf.p1 r0 = r12.unknownFields
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            boolean r1 = r11.f14374f
            if (r1 == 0) goto L_0x02a1
            int r0 = r0 * 53
            com.google.protobuf.I r1 = r11.f14381n
            r1.getClass()
            com.google.protobuf.GeneratedMessageLite$ExtendableMessage r12 = (com.google.protobuf.GeneratedMessageLite$ExtendableMessage) r12
            com.google.protobuf.P r12 = r12.extensions
            com.google.protobuf.b1 r12 = r12.f14432a
            int r12 = r12.hashCode()
            int r0 = r0 + r12
        L_0x02a1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.h(com.google.protobuf.b0):int");
    }

    public final void i(Object obj, C0024w wVar, H h5) {
        h5.getClass();
        k(obj);
        u(this.f14380m, this.f14381n, obj, wVar, h5);
    }

    public final boolean j(C0656b0 b0Var, C0656b0 b0Var2, int i6) {
        if (q(i6, b0Var) == q(i6, b0Var2)) {
            return true;
        }
        return false;
    }

    public final void m(Object obj, Object obj2, int i6) {
        int i9 = this.f14369a[i6];
        if (y1.f14590c.k((long) (U(i6) & 1048575), obj) != null) {
            n(i6);
        }
    }

    public final void n(int i6) {
        if (this.f14370b[((i6 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Object newInstance() {
        this.f14378k.getClass();
        return ((C0656b0) this.f14373e).newMutableInstance();
    }

    public final Object o(int i6) {
        return this.f14370b[(i6 / 3) * 2];
    }

    public final Z0 p(int i6) {
        int i9 = (i6 / 3) * 2;
        Object[] objArr = this.f14370b;
        Z0 z0 = (Z0) objArr[i9];
        if (z0 != null) {
            return z0;
        }
        Z0 a3 = W0.f14450c.a((Class) objArr[i9 + 1]);
        objArr[i9] = a3;
        return a3;
    }

    public final boolean q(int i6, Object obj) {
        int i9 = this.f14369a[i6 + 2];
        long j5 = (long) (i9 & 1048575);
        if (j5 == 1048575) {
            int U9 = U(i6);
            long j9 = (long) (U9 & 1048575);
            switch (T(U9)) {
                case 0:
                    if (Double.doubleToRawLongBits(y1.f14590c.g(j9, obj)) != 0) {
                        return true;
                    }
                    return false;
                case 1:
                    if (Float.floatToRawIntBits(y1.f14590c.h(j9, obj)) != 0) {
                        return true;
                    }
                    return false;
                case 2:
                    if (y1.f14590c.j(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 3:
                    if (y1.f14590c.j(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 4:
                    if (y1.f14590c.i(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 5:
                    if (y1.f14590c.j(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 6:
                    if (y1.f14590c.i(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 7:
                    return y1.f14590c.d(j9, obj);
                case 8:
                    Object k2 = y1.f14590c.k(j9, obj);
                    if (k2 instanceof String) {
                        return !((String) k2).isEmpty();
                    }
                    if (k2 instanceof C0691o) {
                        return !C0691o.f14519b.equals(k2);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (y1.f14590c.k(j9, obj) != null) {
                        return true;
                    }
                    return false;
                case 10:
                    return !C0691o.f14519b.equals(y1.f14590c.k(j9, obj));
                case 11:
                    if (y1.f14590c.i(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 12:
                    if (y1.f14590c.i(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 13:
                    if (y1.f14590c.i(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 14:
                    if (y1.f14590c.j(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 15:
                    if (y1.f14590c.i(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 16:
                    if (y1.f14590c.j(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 17:
                    if (y1.f14590c.k(j9, obj) != null) {
                        return true;
                    }
                    return false;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i9 >>> 20)) & y1.f14590c.i(j5, obj)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean r(Object obj, int i6, int i9, int i10, int i11) {
        if (i9 == 1048575) {
            return q(i6, obj);
        }
        if ((i10 & i11) != 0) {
            return true;
        }
        return false;
    }

    public final boolean t(Object obj, int i6, int i9) {
        if (y1.f14590c.i((long) (this.f14369a[i9 + 2] & 1048575), obj) == i6) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02de, code lost:
        r7 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:?, code lost:
        r18.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x058e, code lost:
        if (r7 == null) goto L_0x0590;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0590, code lost:
        r7 = com.google.protobuf.q1.a(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0599, code lost:
        if (com.google.protobuf.q1.c(r7, r0) == false) goto L_0x059b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x059b, code lost:
        if (r14 < r13) goto L_0x059d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x059d, code lost:
        m(r10, r7, r12[r14]);
        r14 = r14 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x05a5, code lost:
        if (r7 != null) goto L_0x05a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x05a7, code lost:
        com.google.protobuf.q1.d(r10, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:?, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:146:0x058b */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x05b0 A[LOOP:5: B:157:0x05ae->B:158:0x05b0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x05ba  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(com.google.protobuf.q1 r18, com.google.protobuf.I r19, java.lang.Object r20, H0.C0024w r21, com.google.protobuf.H r22) {
        /*
            r17 = this;
            r8 = r17
            r9 = r18
            r10 = r20
            r0 = r21
            r11 = r22
            int[] r12 = r8.f14376h
            int r13 = r8.j
            int r14 = r8.f14377i
            r7 = 0
            r16 = 0
        L_0x0013:
            int r1 = r21.d()     // Catch:{ all -> 0x009f }
            int r2 = r8.f14371c     // Catch:{ all -> 0x05ab }
            r3 = 0
            if (r1 < r2) goto L_0x0026
            int r2 = r8.f14372d     // Catch:{ all -> 0x05ab }
            if (r1 > r2) goto L_0x0026
            int r2 = r8.Q(r1, r3)     // Catch:{ all -> 0x05ab }
            r4 = r2
            goto L_0x0028
        L_0x0026:
            r2 = -1
            r4 = -1
        L_0x0028:
            if (r4 >= 0) goto L_0x00a3
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r2) goto L_0x0042
        L_0x002f:
            if (r14 >= r13) goto L_0x0039
            r0 = r12[r14]
            r8.m(r10, r7, r0)
            int r14 = r14 + 1
            goto L_0x002f
        L_0x0039:
            if (r7 == 0) goto L_0x0041
            r18.getClass()
            com.google.protobuf.q1.d(r10, r7)
        L_0x0041:
            return
        L_0x0042:
            boolean r2 = r8.f14374f     // Catch:{ all -> 0x009f }
            if (r2 != 0) goto L_0x0048
            r3 = 0
            goto L_0x0052
        L_0x0048:
            com.google.protobuf.G0 r2 = r8.f14373e     // Catch:{ all -> 0x009f }
            r19.getClass()     // Catch:{ all -> 0x0077 }
            com.google.protobuf.Z r1 = com.google.protobuf.I.b(r11, r2, r1)     // Catch:{ all -> 0x0077 }
            r3 = r1
        L_0x0052:
            if (r3 == 0) goto L_0x007c
            if (r16 != 0) goto L_0x0063
            r19.getClass()     // Catch:{ all -> 0x0060 }
            com.google.protobuf.P r1 = com.google.protobuf.I.d(r20)     // Catch:{ all -> 0x0060 }
            r16 = r1
            goto L_0x0063
        L_0x0060:
            r0 = move-exception
            goto L_0x05ae
        L_0x0063:
            r19.getClass()     // Catch:{ all -> 0x0077 }
            r1 = r20
            r2 = r21
            r4 = r22
            r5 = r16
            r6 = r7
            r15 = r7
            r7 = r18
            java.lang.Object r7 = com.google.protobuf.I.f(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00f2 }
            goto L_0x0013
        L_0x0077:
            r0 = move-exception
        L_0x0078:
            r15 = r7
        L_0x0079:
            r7 = r15
            goto L_0x05ae
        L_0x007c:
            r15 = r7
            r18.getClass()     // Catch:{ all -> 0x00f2 }
            if (r15 != 0) goto L_0x0087
            com.google.protobuf.p1 r7 = com.google.protobuf.q1.a(r20)     // Catch:{ all -> 0x00f2 }
            goto L_0x0088
        L_0x0087:
            r7 = r15
        L_0x0088:
            boolean r1 = com.google.protobuf.q1.c(r7, r0)     // Catch:{ all -> 0x0060 }
            if (r1 == 0) goto L_0x008f
            goto L_0x0013
        L_0x008f:
            if (r14 >= r13) goto L_0x0099
            r0 = r12[r14]
            r8.m(r10, r7, r0)
            int r14 = r14 + 1
            goto L_0x008f
        L_0x0099:
            if (r7 == 0) goto L_0x009e
            com.google.protobuf.q1.d(r10, r7)
        L_0x009e:
            return
        L_0x009f:
            r0 = move-exception
            r15 = r7
            goto L_0x05ae
        L_0x00a3:
            r15 = r7
            int r5 = r8.U(r4)     // Catch:{ all -> 0x00f2 }
            int r2 = T(r5)     // Catch:{ o0 -> 0x00c0 }
            r7 = 3
            java.lang.Object r6 = r0.f1839e
            com.google.protobuf.t r6 = (com.google.protobuf.C0700t) r6
            com.google.protobuf.v0 r3 = r8.f14379l
            switch(r2) {
                case 0: goto L_0x0577;
                case 1: goto L_0x0563;
                case 2: goto L_0x054f;
                case 3: goto L_0x053b;
                case 4: goto L_0x0527;
                case 5: goto L_0x0513;
                case 6: goto L_0x04ff;
                case 7: goto L_0x04eb;
                case 8: goto L_0x04e3;
                case 9: goto L_0x04cd;
                case 10: goto L_0x04bd;
                case 11: goto L_0x04a9;
                case 12: goto L_0x0492;
                case 13: goto L_0x047e;
                case 14: goto L_0x046a;
                case 15: goto L_0x0456;
                case 16: goto L_0x0442;
                case 17: goto L_0x042d;
                case 18: goto L_0x0420;
                case 19: goto L_0x0413;
                case 20: goto L_0x0406;
                case 21: goto L_0x03f9;
                case 22: goto L_0x03ec;
                case 23: goto L_0x03df;
                case 24: goto L_0x03d2;
                case 25: goto L_0x03c5;
                case 26: goto L_0x03c0;
                case 27: goto L_0x03ad;
                case 28: goto L_0x03a0;
                case 29: goto L_0x0393;
                case 30: goto L_0x0380;
                case 31: goto L_0x0373;
                case 32: goto L_0x0366;
                case 33: goto L_0x0359;
                case 34: goto L_0x034d;
                case 35: goto L_0x0341;
                case 36: goto L_0x0335;
                case 37: goto L_0x0329;
                case 38: goto L_0x031d;
                case 39: goto L_0x0311;
                case 40: goto L_0x0305;
                case 41: goto L_0x02f9;
                case 42: goto L_0x02ed;
                case 43: goto L_0x02e1;
                case 44: goto L_0x02cd;
                case 45: goto L_0x02c1;
                case 46: goto L_0x02b5;
                case 47: goto L_0x02a9;
                case 48: goto L_0x029d;
                case 49: goto L_0x0287;
                case 50: goto L_0x0275;
                case 51: goto L_0x025d;
                case 52: goto L_0x0245;
                case 53: goto L_0x022d;
                case 54: goto L_0x0215;
                case 55: goto L_0x01fd;
                case 56: goto L_0x01e5;
                case 57: goto L_0x01cd;
                case 58: goto L_0x01b5;
                case 59: goto L_0x01ad;
                case 60: goto L_0x0197;
                case 61: goto L_0x0187;
                case 62: goto L_0x016f;
                case 63: goto L_0x0154;
                case 64: goto L_0x013c;
                case 65: goto L_0x0124;
                case 66: goto L_0x010c;
                case 67: goto L_0x00f4;
                case 68: goto L_0x00dd;
                default: goto L_0x00b6;
            }
        L_0x00b6:
            if (r15 != 0) goto L_0x00c3
            r18.getClass()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.p1 r7 = com.google.protobuf.q1.a(r20)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x00c4
        L_0x00c0:
            r7 = r15
            goto L_0x058b
        L_0x00c3:
            r7 = r15
        L_0x00c4:
            r18.getClass()     // Catch:{ o0 -> 0x058b }
            boolean r1 = com.google.protobuf.q1.c(r7, r0)     // Catch:{ o0 -> 0x058b }
            if (r1 != 0) goto L_0x0013
        L_0x00cd:
            if (r14 >= r13) goto L_0x00d7
            r0 = r12[r14]
            r8.m(r10, r7, r0)
            int r14 = r14 + 1
            goto L_0x00cd
        L_0x00d7:
            if (r7 == 0) goto L_0x00dc
            com.google.protobuf.q1.d(r10, r7)
        L_0x00dc:
            return
        L_0x00dd:
            java.lang.Object r2 = r8.z(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.G0 r2 = (com.google.protobuf.G0) r2     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.Z0 r3 = r8.p(r4)     // Catch:{ o0 -> 0x00c0 }
            r0.U(r7)     // Catch:{ o0 -> 0x00c0 }
            r0.f(r2, r3, r11)     // Catch:{ o0 -> 0x00c0 }
            r8.S(r1, r4, r10, r2)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x00f2:
            r0 = move-exception
            goto L_0x0079
        L_0x00f4:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.B()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x010c:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            int r5 = r6.A()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0124:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 1
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.z()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x013c:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 5
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            int r5 = r6.y()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0154:
            r2 = 0
            r0.U(r2)     // Catch:{ o0 -> 0x00c0 }
            int r2 = r6.o()     // Catch:{ o0 -> 0x00c0 }
            r8.n(r4)     // Catch:{ o0 -> 0x00c0 }
            long r5 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r5, r10, r2)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x016f:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            int r5 = r6.F()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0187:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.o r5 = r21.l()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0197:
            java.lang.Object r2 = r8.z(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.G0 r2 = (com.google.protobuf.G0) r2     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.Z0 r3 = r8.p(r4)     // Catch:{ o0 -> 0x00c0 }
            r5 = 2
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            r0.h(r2, r3, r11)     // Catch:{ o0 -> 0x00c0 }
            r8.S(r1, r4, r10, r2)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x01ad:
            r8.L(r5, r0, r10)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x01b5:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            boolean r5 = r6.l()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x01cd:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 5
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            int r5 = r6.p()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x01e5:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 1
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.q()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x01fd:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            int r5 = r6.t()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0215:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.G()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x022d:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 0
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.u()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0245:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 5
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            float r5 = r6.r()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Float r5 = java.lang.Float.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x025d:
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r5 = 1
            r0.U(r5)     // Catch:{ o0 -> 0x00c0 }
            double r5 = r6.n()     // Catch:{ o0 -> 0x00c0 }
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r2, r10, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.P(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0275:
            java.lang.Object r5 = r8.o(r4)     // Catch:{ o0 -> 0x00c0 }
            r1 = r17
            r2 = r20
            r3 = r4
            r4 = r5
            r5 = r22
            r6 = r21
            r1.v(r2, r3, r4, r5, r6)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0287:
            long r5 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.Z0 r7 = r8.p(r4)     // Catch:{ o0 -> 0x00c0 }
            r1 = r17
            r2 = r20
            r3 = r5
            r5 = r21
            r6 = r7
            r7 = r22
            r1.J(r2, r3, r5, r6, r7)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x029d:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.M(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x02a9:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.K(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x02b5:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.I(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x02c1:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.G(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x02cd:
            long r5 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r2 = r3.c(r5, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.r(r2)     // Catch:{ o0 -> 0x00c0 }
            r8.n(r4)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.C0654a1.A(r10, r1, r2, r15, r9)     // Catch:{ o0 -> 0x00c0 }
        L_0x02de:
            r7 = r15
            goto L_0x0013
        L_0x02e1:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.Q(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x02ed:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.j(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x02f9:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.v(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0305:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.x(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0311:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.B(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x031d:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.S(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0329:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.D(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0335:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.z(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0341:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.p(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x034d:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.M(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0359:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.K(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0366:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.I(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0373:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.G(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0380:
            long r5 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r2 = r3.c(r5, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.r(r2)     // Catch:{ o0 -> 0x00c0 }
            r8.n(r4)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.C0654a1.A(r10, r1, r2, r15, r9)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0393:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.Q(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03a0:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.n(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03ad:
            com.google.protobuf.Z0 r6 = r8.p(r4)     // Catch:{ o0 -> 0x00c0 }
            r1 = r17
            r2 = r20
            r3 = r5
            r4 = r21
            r5 = r6
            r6 = r22
            r1.K(r2, r3, r4, r5, r6)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03c0:
            r8.M(r5, r0, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03c5:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.j(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03d2:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.v(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03df:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.x(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03ec:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.B(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x03f9:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.S(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0406:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.D(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0413:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.z(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0420:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            java.util.List r1 = r3.c(r1, r10)     // Catch:{ o0 -> 0x00c0 }
            r0.p(r1)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x042d:
            java.lang.Object r1 = r8.y(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.G0 r1 = (com.google.protobuf.G0) r1     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.Z0 r2 = r8.p(r4)     // Catch:{ o0 -> 0x00c0 }
            r0.U(r7)     // Catch:{ o0 -> 0x00c0 }
            r0.f(r1, r2, r11)     // Catch:{ o0 -> 0x00c0 }
            r8.R(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0442:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.B()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.r(r10, r1, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0456:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            int r3 = r6.A()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.q(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x046a:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 1
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.z()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.r(r10, r1, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x047e:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 5
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            int r3 = r6.y()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.q(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0492:
            r1 = 0
            r0.U(r1)     // Catch:{ o0 -> 0x00c0 }
            int r1 = r6.o()     // Catch:{ o0 -> 0x00c0 }
            r8.n(r4)     // Catch:{ o0 -> 0x00c0 }
            long r2 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.q(r10, r2, r1)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x04a9:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            int r3 = r6.F()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.q(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x04bd:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.o r3 = r21.l()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.s(r1, r10, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x04cd:
            java.lang.Object r1 = r8.y(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.G0 r1 = (com.google.protobuf.G0) r1     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.Z0 r2 = r8.p(r4)     // Catch:{ o0 -> 0x00c0 }
            r3 = 2
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            r0.h(r1, r2, r11)     // Catch:{ o0 -> 0x00c0 }
            r8.R(r10, r1, r4)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x04e3:
            r8.L(r5, r0, r10)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x04eb:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            boolean r3 = r6.l()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.k(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x04ff:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 5
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            int r3 = r6.p()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.q(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0513:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 1
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.q()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.r(r10, r1, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0527:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            int r3 = r6.t()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.q(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x053b:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.G()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.r(r10, r1, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x054f:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 0
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            long r5 = r6.u()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.r(r10, r1, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0563:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 5
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            float r3 = r6.r()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.p(r10, r1, r3)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x0577:
            long r1 = C(r5)     // Catch:{ o0 -> 0x00c0 }
            r3 = 1
            r0.U(r3)     // Catch:{ o0 -> 0x00c0 }
            double r5 = r6.n()     // Catch:{ o0 -> 0x00c0 }
            com.google.protobuf.y1.o(r10, r1, r5)     // Catch:{ o0 -> 0x00c0 }
            r8.O(r4, r10)     // Catch:{ o0 -> 0x00c0 }
            goto L_0x02de
        L_0x058b:
            r18.getClass()     // Catch:{ all -> 0x0060 }
            if (r7 != 0) goto L_0x0595
            com.google.protobuf.p1 r1 = com.google.protobuf.q1.a(r20)     // Catch:{ all -> 0x0060 }
            r7 = r1
        L_0x0595:
            boolean r1 = com.google.protobuf.q1.c(r7, r0)     // Catch:{ all -> 0x0060 }
            if (r1 != 0) goto L_0x0013
        L_0x059b:
            if (r14 >= r13) goto L_0x05a5
            r0 = r12[r14]
            r8.m(r10, r7, r0)
            int r14 = r14 + 1
            goto L_0x059b
        L_0x05a5:
            if (r7 == 0) goto L_0x05aa
            com.google.protobuf.q1.d(r10, r7)
        L_0x05aa:
            return
        L_0x05ab:
            r0 = move-exception
            goto L_0x0078
        L_0x05ae:
            if (r14 >= r13) goto L_0x05b8
            r1 = r12[r14]
            r8.m(r10, r7, r1)
            int r14 = r14 + 1
            goto L_0x05ae
        L_0x05b8:
            if (r7 == 0) goto L_0x05c0
            r18.getClass()
            com.google.protobuf.q1.d(r10, r7)
        L_0x05c0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.u(com.google.protobuf.q1, com.google.protobuf.I, java.lang.Object, H0.w, com.google.protobuf.H):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0097, code lost:
        if (r13.V() != false) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009f, code lost:
        throw new java.io.IOException(r7);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0093 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(java.lang.Object r9, int r10, java.lang.Object r11, com.google.protobuf.H r12, H0.C0024w r13) {
        /*
            r8 = this;
            int r10 = r8.U(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            com.google.protobuf.x1 r10 = com.google.protobuf.y1.f14590c
            java.lang.Object r10 = r10.k(r0, r9)
            com.google.protobuf.C0 r2 = r8.f14382o
            if (r10 != 0) goto L_0x0020
            r2.getClass()
            com.google.protobuf.B0 r10 = com.google.protobuf.B0.f14345b
            com.google.protobuf.B0 r10 = r10.c()
            com.google.protobuf.y1.s(r0, r9, r10)
            goto L_0x0036
        L_0x0020:
            r2.getClass()
            boolean r3 = com.google.protobuf.C0.d(r10)
            if (r3 == 0) goto L_0x0036
            com.google.protobuf.B0 r3 = com.google.protobuf.B0.f14345b
            com.google.protobuf.B0 r3 = r3.c()
            com.google.protobuf.C0.e(r3, r10)
            com.google.protobuf.y1.s(r0, r9, r3)
            r10 = r3
        L_0x0036:
            r2.getClass()
            com.google.protobuf.B0 r10 = (com.google.protobuf.B0) r10
            com.google.protobuf.A0 r11 = (com.google.protobuf.A0) r11
            C.c r9 = r11.f14344a
            r11 = 2
            r13.U(r11)
            java.lang.Object r0 = r13.f1839e
            com.google.protobuf.t r0 = (com.google.protobuf.C0700t) r0
            int r1 = r0.F()
            int r1 = r0.k(r1)
            java.lang.String r2 = ""
            java.lang.Object r3 = r9.f465d
            com.google.protobuf.Value r3 = (com.google.protobuf.Value) r3
            r4 = r3
        L_0x0056:
            int r5 = r13.d()     // Catch:{ all -> 0x007a }
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L_0x00a0
            boolean r6 = r0.g()     // Catch:{ all -> 0x007a }
            if (r6 == 0) goto L_0x0066
            goto L_0x00a0
        L_0x0066:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L_0x0089
            if (r5 == r11) goto L_0x007c
            boolean r5 = r13.V()     // Catch:{ o0 -> 0x0093 }
            if (r5 == 0) goto L_0x0074
            goto L_0x0056
        L_0x0074:
            com.google.protobuf.p0 r5 = new com.google.protobuf.p0     // Catch:{ o0 -> 0x0093 }
            r5.<init>(r7)     // Catch:{ o0 -> 0x0093 }
            throw r5     // Catch:{ o0 -> 0x0093 }
        L_0x007a:
            r9 = move-exception
            goto L_0x00a7
        L_0x007c:
            java.lang.Object r5 = r9.f464c     // Catch:{ o0 -> 0x0093 }
            com.google.protobuf.H1 r5 = (com.google.protobuf.H1) r5     // Catch:{ o0 -> 0x0093 }
            java.lang.Class r6 = r3.getClass()     // Catch:{ o0 -> 0x0093 }
            java.lang.Object r4 = r13.t(r5, r6, r12)     // Catch:{ o0 -> 0x0093 }
            goto L_0x0056
        L_0x0089:
            java.lang.Object r5 = r9.f463b     // Catch:{ o0 -> 0x0093 }
            com.google.protobuf.F1 r5 = (com.google.protobuf.F1) r5     // Catch:{ o0 -> 0x0093 }
            r6 = 0
            java.lang.Object r2 = r13.t(r5, r6, r6)     // Catch:{ o0 -> 0x0093 }
            goto L_0x0056
        L_0x0093:
            boolean r5 = r13.V()     // Catch:{ all -> 0x007a }
            if (r5 == 0) goto L_0x009a
            goto L_0x0056
        L_0x009a:
            com.google.protobuf.p0 r9 = new com.google.protobuf.p0     // Catch:{ all -> 0x007a }
            r9.<init>(r7)     // Catch:{ all -> 0x007a }
            throw r9     // Catch:{ all -> 0x007a }
        L_0x00a0:
            r10.put(r2, r4)     // Catch:{ all -> 0x007a }
            r0.j(r1)
            return
        L_0x00a7:
            r0.j(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.J0.v(java.lang.Object, int, java.lang.Object, com.google.protobuf.H, H0.w):void");
    }

    public final void w(Object obj, Object obj2, int i6) {
        if (q(i6, obj2)) {
            long U9 = (long) (U(i6) & 1048575);
            Unsafe unsafe = f14368q;
            Object object = unsafe.getObject(obj2, U9);
            if (object != null) {
                Z0 p5 = p(i6);
                if (!q(i6, obj)) {
                    if (!s(object)) {
                        unsafe.putObject(obj, U9, object);
                    } else {
                        Object newInstance = p5.newInstance();
                        p5.a(newInstance, object);
                        unsafe.putObject(obj, U9, newInstance);
                    }
                    O(i6, obj);
                    return;
                }
                Object object2 = unsafe.getObject(obj, U9);
                if (!s(object2)) {
                    Object newInstance2 = p5.newInstance();
                    p5.a(newInstance2, object2);
                    unsafe.putObject(obj, U9, newInstance2);
                    object2 = newInstance2;
                }
                p5.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.f14369a[i6] + " is present but null: " + obj2);
        }
    }

    public final void x(Object obj, Object obj2, int i6) {
        int[] iArr = this.f14369a;
        int i9 = iArr[i6];
        if (t(obj2, i9, i6)) {
            long U9 = (long) (U(i6) & 1048575);
            Unsafe unsafe = f14368q;
            Object object = unsafe.getObject(obj2, U9);
            if (object != null) {
                Z0 p5 = p(i6);
                if (!t(obj, i9, i6)) {
                    if (!s(object)) {
                        unsafe.putObject(obj, U9, object);
                    } else {
                        Object newInstance = p5.newInstance();
                        p5.a(newInstance, object);
                        unsafe.putObject(obj, U9, newInstance);
                    }
                    P(obj, i9, i6);
                    return;
                }
                Object object2 = unsafe.getObject(obj, U9);
                if (!s(object2)) {
                    Object newInstance2 = p5.newInstance();
                    p5.a(newInstance2, object2);
                    unsafe.putObject(obj, U9, newInstance2);
                    object2 = newInstance2;
                }
                p5.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2);
        }
    }

    public final Object y(int i6, Object obj) {
        Z0 p5 = p(i6);
        long U9 = (long) (U(i6) & 1048575);
        if (!q(i6, obj)) {
            return p5.newInstance();
        }
        Object object = f14368q.getObject(obj, U9);
        if (s(object)) {
            return object;
        }
        Object newInstance = p5.newInstance();
        if (object != null) {
            p5.a(newInstance, object);
        }
        return newInstance;
    }

    public final Object z(Object obj, int i6, int i9) {
        Z0 p5 = p(i9);
        if (!t(obj, i6, i9)) {
            return p5.newInstance();
        }
        Object object = f14368q.getObject(obj, (long) (U(i9) & 1048575));
        if (s(object)) {
            return object;
        }
        Object newInstance = p5.newInstance();
        if (object != null) {
            p5.a(newInstance, object);
        }
        return newInstance;
    }
}
