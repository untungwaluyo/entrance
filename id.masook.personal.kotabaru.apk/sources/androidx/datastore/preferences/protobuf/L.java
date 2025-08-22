package androidx.datastore.preferences.protobuf;

import H0.C0024w;
import android.support.v4.media.session.h;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

public final class L implements U {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f7361n = new int[0];

    /* renamed from: o  reason: collision with root package name */
    public static final Unsafe f7362o = h0.i();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f7363a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f7364b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7365c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7366d;

    /* renamed from: e  reason: collision with root package name */
    public final C0277a f7367e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f7368f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f7369g;

    /* renamed from: h  reason: collision with root package name */
    public final int f7370h;

    /* renamed from: i  reason: collision with root package name */
    public final int f7371i;
    public final N j;

    /* renamed from: k  reason: collision with root package name */
    public final A f7372k;

    /* renamed from: l  reason: collision with root package name */
    public final c0 f7373l;

    /* renamed from: m  reason: collision with root package name */
    public final H f7374m;

    public L(int[] iArr, Object[] objArr, int i6, int i9, C0277a aVar, int[] iArr2, int i10, int i11, N n5, A a3, c0 c0Var, C0290n nVar, H h5) {
        this.f7363a = iArr;
        this.f7364b = objArr;
        this.f7365c = i6;
        this.f7366d = i9;
        this.f7368f = aVar instanceof C0296u;
        this.f7369g = iArr2;
        this.f7370h = i10;
        this.f7371i = i11;
        this.j = n5;
        this.f7372k = a3;
        this.f7373l = c0Var;
        this.f7367e = aVar;
        this.f7374m = h5;
    }

    public static Field F(Class cls, String str) {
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

    public static int K(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C0296u) {
            return ((C0296u) obj).i();
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x026c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.datastore.preferences.protobuf.L w(androidx.datastore.preferences.protobuf.T r32, androidx.datastore.preferences.protobuf.N r33, androidx.datastore.preferences.protobuf.A r34, androidx.datastore.preferences.protobuf.c0 r35, androidx.datastore.preferences.protobuf.C0290n r36, androidx.datastore.preferences.protobuf.H r37) {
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
            int[] r6 = f7361n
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
            sun.misc.Unsafe r9 = f7362o
            java.lang.Object[] r16 = r32.b()
            androidx.datastore.preferences.protobuf.a r17 = r32.a()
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
            java.lang.reflect.Field r11 = F(r2, r11)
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
            java.lang.reflect.Field r11 = F(r2, r11)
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
            java.lang.reflect.Field r12 = F(r2, r12)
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
            java.lang.reflect.Field r13 = F(r2, r13)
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
            androidx.datastore.preferences.protobuf.L r0 = new androidx.datastore.preferences.protobuf.L
            androidx.datastore.preferences.protobuf.a r13 = r32.a()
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.L.w(androidx.datastore.preferences.protobuf.T, androidx.datastore.preferences.protobuf.N, androidx.datastore.preferences.protobuf.A, androidx.datastore.preferences.protobuf.c0, androidx.datastore.preferences.protobuf.n, androidx.datastore.preferences.protobuf.H):androidx.datastore.preferences.protobuf.L");
    }

    public static long x(int i6) {
        return (long) (i6 & 1048575);
    }

    public static int y(long j5, Object obj) {
        return ((Integer) h0.f7440c.h(j5, obj)).intValue();
    }

    public static long z(long j5, Object obj) {
        return ((Long) h0.f7440c.h(j5, obj)).longValue();
    }

    public final int A(int i6) {
        if (i6 < this.f7365c || i6 > this.f7366d) {
            return -1;
        }
        int[] iArr = this.f7363a;
        int length = (iArr.length / 3) - 1;
        int i9 = 0;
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

    public final void B(Object obj, long j5, C0024w wVar, U u9, C0289m mVar) {
        int u10;
        this.f7372k.getClass();
        C0297v b9 = A.b(j5, obj);
        int i6 = wVar.f1836b;
        if ((i6 & 7) == 3) {
            do {
                C0296u newInstance = u9.newInstance();
                wVar.e(newInstance, u9, mVar);
                u9.b(newInstance);
                ((S) b9).add(newInstance);
                C0286j jVar = (C0286j) wVar.f1839e;
                if (!jVar.c() && wVar.f1838d == 0) {
                    u10 = jVar.u();
                } else {
                    return;
                }
            } while (u10 == i6);
            wVar.f1838d = u10;
            return;
        }
        throw C0300y.b();
    }

    public final void C(Object obj, int i6, C0024w wVar, U u9, C0289m mVar) {
        int u10;
        this.f7372k.getClass();
        C0297v b9 = A.b((long) (i6 & 1048575), obj);
        int i9 = wVar.f1836b;
        if ((i9 & 7) == 2) {
            do {
                C0296u newInstance = u9.newInstance();
                wVar.g(newInstance, u9, mVar);
                u9.b(newInstance);
                ((S) b9).add(newInstance);
                C0286j jVar = (C0286j) wVar.f1839e;
                if (!jVar.c() && wVar.f1838d == 0) {
                    u10 = jVar.u();
                } else {
                    return;
                }
            } while (u10 == i9);
            wVar.f1838d = u10;
            return;
        }
        throw C0300y.b();
    }

    public final void D(int i6, C0024w wVar, Object obj) {
        boolean z9;
        if ((536870912 & i6) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            wVar.U(2);
            h0.o((long) (i6 & 1048575), obj, ((C0286j) wVar.f1839e).t());
        } else if (this.f7368f) {
            wVar.U(2);
            h0.o((long) (i6 & 1048575), obj, ((C0286j) wVar.f1839e).s());
        } else {
            h0.o((long) (i6 & 1048575), obj, wVar.k());
        }
    }

    public final void E(int i6, C0024w wVar, Object obj) {
        boolean z9;
        if ((536870912 & i6) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        A a3 = this.f7372k;
        if (z9) {
            a3.getClass();
            wVar.N(A.b((long) (i6 & 1048575), obj), true);
            return;
        }
        a3.getClass();
        wVar.N(A.b((long) (i6 & 1048575), obj), false);
    }

    public final void G(int i6, Object obj) {
        int i9 = this.f7363a[i6 + 2];
        long j5 = (long) (1048575 & i9);
        if (j5 != 1048575) {
            h0.m(obj, j5, (1 << (i9 >>> 20)) | h0.f7440c.f(j5, obj));
        }
    }

    public final void H(Object obj, int i6, int i9) {
        h0.m(obj, (long) (this.f7363a[i9 + 2] & 1048575), i6);
    }

    public final void I(Object obj, int i6, C0277a aVar) {
        f7362o.putObject(obj, (long) (L(i6) & 1048575), aVar);
        G(i6, obj);
    }

    public final void J(Object obj, int i6, int i9, C0277a aVar) {
        f7362o.putObject(obj, (long) (L(i9) & 1048575), aVar);
        H(obj, i6, i9);
    }

    public final int L(int i6) {
        return this.f7363a[i6 + 1];
    }

    public final void M(Object obj, D d9) {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        Object obj2 = obj;
        D d10 = d9;
        int[] iArr = this.f7363a;
        int length = iArr.length;
        Unsafe unsafe = f7362o;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i16 < length) {
            int L9 = L(i16);
            int i17 = iArr[i16];
            int K9 = K(L9);
            if (K9 <= 17) {
                int i18 = iArr[i16 + 2];
                int i19 = i18 & i13;
                if (i19 != i14) {
                    if (i19 == i13) {
                        i6 = 0;
                    } else {
                        i6 = unsafe.getInt(obj2, (long) i19);
                    }
                    i14 = i19;
                }
                i11 = i14;
                i10 = i6;
                i9 = 1 << (i18 >>> 20);
            } else {
                i11 = i14;
                i10 = i6;
                i9 = 0;
            }
            long j5 = (long) (L9 & i13);
            switch (K9) {
                case 0:
                    i12 = i11;
                    long j9 = j5;
                    if (!n(obj, i16, i12, i10, i9)) {
                        break;
                    } else {
                        d10.c(i17, h0.f7440c.d(j9, obj2));
                        continue;
                    }
                case 1:
                    i12 = i11;
                    long j10 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.g(i17, h0.f7440c.e(j10, obj2));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    i12 = i11;
                    long j11 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.j(i17, unsafe.getLong(obj2, j11));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    i12 = i11;
                    long j12 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.q(i17, unsafe.getLong(obj2, j12));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    i12 = i11;
                    long j13 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.i(i17, unsafe.getInt(obj2, j13));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    i12 = i11;
                    long j14 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.f(i17, unsafe.getLong(obj2, j14));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    i12 = i11;
                    long j15 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.e(i17, unsafe.getInt(obj2, j15));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    i12 = i11;
                    long j16 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.a(i17, h0.f7440c.c(j16, obj2));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    i12 = i11;
                    long j17 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        Object object = unsafe.getObject(obj2, j17);
                        if (!(object instanceof String)) {
                            d10.b(i17, (C0283g) object);
                            break;
                        } else {
                            ((C0287k) d10.f7351a).d0(i17, (String) object);
                            break;
                        }
                    } else {
                        continue;
                    }
                case 9:
                    i12 = i11;
                    long j18 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.k(i17, unsafe.getObject(obj2, j18), l(i16));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    i12 = i11;
                    long j19 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.b(i17, (C0283g) unsafe.getObject(obj2, j19));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    i12 = i11;
                    long j20 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.p(i17, unsafe.getInt(obj2, j20));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    i12 = i11;
                    long j21 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.d(i17, unsafe.getInt(obj2, j21));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    i12 = i11;
                    long j22 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.l(i17, unsafe.getInt(obj2, j22));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    i12 = i11;
                    long j23 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.m(i17, unsafe.getLong(obj2, j23));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    i12 = i11;
                    long j24 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.n(i17, unsafe.getInt(obj2, j24));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    i12 = i11;
                    long j25 = j5;
                    if (n(obj, i16, i12, i10, i9)) {
                        d10.o(i17, unsafe.getLong(obj2, j25));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    i12 = i11;
                    long j26 = j5;
                    if (n(obj, i16, i11, i10, i9)) {
                        d10.h(i17, unsafe.getObject(obj2, j26), l(i16));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    V.E(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 19:
                    V.I(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 20:
                    V.L(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 21:
                    V.T(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 22:
                    V.K(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 23:
                    V.H(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 24:
                    V.G(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 25:
                    V.C(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 26:
                    V.R(iArr[i16], (List) unsafe.getObject(obj2, j5), d10);
                    break;
                case 27:
                    V.M(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, l(i16));
                    break;
                case 28:
                    V.D(iArr[i16], (List) unsafe.getObject(obj2, j5), d10);
                    break;
                case 29:
                    V.S(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 30:
                    V.F(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 31:
                    V.N(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 32:
                    V.O(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 33:
                    V.P(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case 34:
                    V.Q(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, false);
                    break;
                case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                    V.E(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                    V.I(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                    V.L(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                    V.T(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                    V.K(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                    V.H(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                    V.G(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                    V.C(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                    V.S(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case 44:
                    V.F(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case 45:
                    V.N(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case 46:
                    V.O(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case 47:
                    V.P(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case 48:
                    V.Q(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, true);
                    break;
                case 49:
                    V.J(iArr[i16], (List) unsafe.getObject(obj2, j5), d10, l(i16));
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj2, j5);
                    if (object2 != null) {
                        int i20 = 2;
                        Object obj3 = this.f7364b[(i16 / 3) * 2];
                        this.f7374m.getClass();
                        E e9 = ((F) obj3).f7355a;
                        C0287k kVar = (C0287k) d10.f7351a;
                        kVar.getClass();
                        for (Map.Entry entry : ((G) object2).entrySet()) {
                            kVar.f0(i17, i20);
                            kVar.h0(F.a(e9, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C0292p.b(kVar, e9.f7352a, 1, key);
                            C0292p.b(kVar, e9.f7353b, 2, value);
                            i20 = 2;
                        }
                        break;
                    }
                    break;
                case 51:
                    if (p(obj2, i17, i16)) {
                        d10.c(i17, ((Double) h0.f7440c.h(j5, obj2)).doubleValue());
                        break;
                    }
                    break;
                case 52:
                    if (p(obj2, i17, i16)) {
                        d10.g(i17, ((Float) h0.f7440c.h(j5, obj2)).floatValue());
                        break;
                    }
                    break;
                case 53:
                    if (p(obj2, i17, i16)) {
                        d10.j(i17, z(j5, obj2));
                        break;
                    }
                    break;
                case 54:
                    if (p(obj2, i17, i16)) {
                        d10.q(i17, z(j5, obj2));
                        break;
                    }
                    break;
                case 55:
                    if (p(obj2, i17, i16)) {
                        d10.i(i17, y(j5, obj2));
                        break;
                    }
                    break;
                case 56:
                    if (p(obj2, i17, i16)) {
                        d10.f(i17, z(j5, obj2));
                        break;
                    }
                    break;
                case 57:
                    if (p(obj2, i17, i16)) {
                        d10.e(i17, y(j5, obj2));
                        break;
                    }
                    break;
                case 58:
                    if (p(obj2, i17, i16)) {
                        d10.a(i17, ((Boolean) h0.f7440c.h(j5, obj2)).booleanValue());
                        break;
                    }
                    break;
                case 59:
                    if (p(obj2, i17, i16)) {
                        Object object3 = unsafe.getObject(obj2, j5);
                        if (!(object3 instanceof String)) {
                            d10.b(i17, (C0283g) object3);
                            break;
                        } else {
                            ((C0287k) d10.f7351a).d0(i17, (String) object3);
                            break;
                        }
                    }
                    break;
                case 60:
                    if (p(obj2, i17, i16)) {
                        d10.k(i17, unsafe.getObject(obj2, j5), l(i16));
                        break;
                    }
                    break;
                case 61:
                    if (p(obj2, i17, i16)) {
                        d10.b(i17, (C0283g) unsafe.getObject(obj2, j5));
                        break;
                    }
                    break;
                case 62:
                    if (p(obj2, i17, i16)) {
                        d10.p(i17, y(j5, obj2));
                        break;
                    }
                    break;
                case 63:
                    if (p(obj2, i17, i16)) {
                        d10.d(i17, y(j5, obj2));
                        break;
                    }
                    break;
                case 64:
                    if (p(obj2, i17, i16)) {
                        d10.l(i17, y(j5, obj2));
                        break;
                    }
                    break;
                case 65:
                    if (p(obj2, i17, i16)) {
                        d10.m(i17, z(j5, obj2));
                        break;
                    }
                    break;
                case 66:
                    if (p(obj2, i17, i16)) {
                        d10.n(i17, y(j5, obj2));
                        break;
                    }
                    break;
                case 67:
                    if (p(obj2, i17, i16)) {
                        d10.o(i17, z(j5, obj2));
                        break;
                    }
                    break;
                case 68:
                    if (p(obj2, i17, i16)) {
                        d10.h(i17, unsafe.getObject(obj2, j5), l(i16));
                        break;
                    }
                    break;
            }
            i12 = i11;
            i16 += 3;
            i14 = i12;
            i15 = i10;
            i13 = 1048575;
        }
        this.f7373l.getClass();
        ((C0296u) obj2).unknownFields.d(d10);
    }

    public final void a(Object obj, Object obj2) {
        if (o(obj)) {
            obj2.getClass();
            int i6 = 0;
            while (true) {
                int[] iArr = this.f7363a;
                if (i6 < iArr.length) {
                    int L9 = L(i6);
                    long j5 = (long) (1048575 & L9);
                    int i9 = iArr[i6];
                    switch (K(L9)) {
                        case 0:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                g0 g0Var = h0.f7440c;
                                g0Var.l(obj, j5, g0Var.d(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 1:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                g0 g0Var2 = h0.f7440c;
                                g0Var2.m(obj, j5, g0Var2.e(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 2:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.n(obj, j5, h0.f7440c.g(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 3:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.n(obj, j5, h0.f7440c.g(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 4:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.m(obj, j5, h0.f7440c.f(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 5:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.n(obj, j5, h0.f7440c.g(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 6:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.m(obj, j5, h0.f7440c.f(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 7:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                g0 g0Var3 = h0.f7440c;
                                g0Var3.j(obj, j5, g0Var3.c(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 8:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.o(j5, obj, h0.f7440c.h(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 9:
                            s(obj, obj2, i6);
                            break;
                        case 10:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.o(j5, obj, h0.f7440c.h(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 11:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.m(obj, j5, h0.f7440c.f(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 12:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.m(obj, j5, h0.f7440c.f(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 13:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.m(obj, j5, h0.f7440c.f(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 14:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.n(obj, j5, h0.f7440c.g(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 15:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.m(obj, j5, h0.f7440c.f(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 16:
                            if (!m(i6, obj2)) {
                                break;
                            } else {
                                h0.n(obj, j5, h0.f7440c.g(j5, obj2));
                                G(i6, obj);
                                break;
                            }
                        case 17:
                            s(obj, obj2, i6);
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
                            this.f7372k.getClass();
                            g0 g0Var4 = h0.f7440c;
                            C0297v vVar = (C0297v) g0Var4.h(j5, obj);
                            C0297v vVar2 = (C0297v) g0Var4.h(j5, obj2);
                            S s3 = (S) vVar;
                            int i10 = s3.f7385c;
                            int i11 = ((S) vVar2).f7385c;
                            if (i10 > 0 && i11 > 0) {
                                if (!((C0278b) vVar).f7409a) {
                                    vVar = s3.c(i11 + i10);
                                }
                                ((C0278b) vVar).addAll(vVar2);
                            }
                            if (i10 > 0) {
                                vVar2 = vVar;
                            }
                            h0.o(j5, obj, vVar2);
                            break;
                        case 50:
                            Class cls = V.f7390a;
                            g0 g0Var5 = h0.f7440c;
                            Object h5 = g0Var5.h(j5, obj);
                            Object h9 = g0Var5.h(j5, obj2);
                            this.f7374m.getClass();
                            h0.o(j5, obj, H.b(h5, h9));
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
                            if (!p(obj2, i9, i6)) {
                                break;
                            } else {
                                h0.o(j5, obj, h0.f7440c.h(j5, obj2));
                                H(obj, i9, i6);
                                break;
                            }
                        case 60:
                            t(obj, obj2, i6);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (!p(obj2, i9, i6)) {
                                break;
                            } else {
                                h0.o(j5, obj, h0.f7440c.h(j5, obj2));
                                H(obj, i9, i6);
                                break;
                            }
                        case 68:
                            t(obj, obj2, i6);
                            break;
                    }
                    i6 += 3;
                } else {
                    V.A(this.f7373l, obj, obj2);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException(h.n(obj, "Mutating immutable message: "));
        }
    }

    public final void b(Object obj) {
        if (o(obj)) {
            if (obj instanceof C0296u) {
                C0296u uVar = (C0296u) obj;
                uVar.d();
                uVar.c();
                uVar.j();
            }
            int[] iArr = this.f7363a;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int L9 = L(i6);
                long j5 = (long) (1048575 & L9);
                int K9 = K(L9);
                if (K9 != 9) {
                    if (K9 == 60 || K9 == 68) {
                        if (p(obj, iArr[i6], i6)) {
                            l(i6).b(f7362o.getObject(obj, j5));
                        }
                    } else {
                        switch (K9) {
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
                                this.f7372k.getClass();
                                A.a(j5, obj);
                                continue;
                            case 50:
                                Unsafe unsafe = f7362o;
                                Object object = unsafe.getObject(obj, j5);
                                if (object != null) {
                                    this.f7374m.getClass();
                                    H.c(object);
                                    unsafe.putObject(obj, j5, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (m(i6, obj)) {
                    l(i6).b(f7362o.getObject(obj, j5));
                }
            }
            this.f7373l.getClass();
            c0.b(obj);
        }
    }

    public final boolean c(Object obj) {
        int i6;
        int i9;
        Object obj2 = obj;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.f7370h) {
            int i13 = this.f7369g[i12];
            int[] iArr = this.f7363a;
            int i14 = iArr[i13];
            int L9 = L(i13);
            int i15 = iArr[i13 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i10) {
                if (i16 != 1048575) {
                    i11 = f7362o.getInt(obj2, (long) i16);
                }
                i6 = i11;
                i9 = i16;
            } else {
                i9 = i10;
                i6 = i11;
            }
            if ((268435456 & L9) != 0 && !n(obj, i13, i9, i6, i17)) {
                return false;
            }
            int K9 = K(L9);
            if (K9 != 9 && K9 != 17) {
                if (K9 != 27) {
                    if (K9 == 60 || K9 == 68) {
                        if (p(obj2, i14, i13)) {
                            if (!l(i13).c(h0.f7440c.h((long) (L9 & 1048575), obj2))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else if (K9 != 49) {
                        if (K9 != 50) {
                            continue;
                        } else {
                            Object h5 = h0.f7440c.h((long) (L9 & 1048575), obj2);
                            this.f7374m.getClass();
                            G g5 = (G) h5;
                            if (g5.isEmpty()) {
                                continue;
                            } else {
                                if (((F) this.f7364b[(i13 / 3) * 2]).f7355a.f7353b.f7475a != q0.MESSAGE) {
                                    continue;
                                } else {
                                    U u9 = null;
                                    for (Object next : g5.values()) {
                                        if (u9 == null) {
                                            u9 = Q.f7380c.a(next.getClass());
                                        }
                                        if (!u9.c(next)) {
                                            return false;
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    }
                }
                List list = (List) h0.f7440c.h((long) (L9 & 1048575), obj2);
                if (list.isEmpty()) {
                    continue;
                } else {
                    U l5 = l(i13);
                    for (int i18 = 0; i18 < list.size(); i18++) {
                        if (!l5.c(list.get(i18))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (n(obj, i13, i9, i6, i17)) {
                if (!l(i13).c(h0.f7440c.h((long) (L9 & 1048575), obj2))) {
                    return false;
                }
            } else {
                continue;
            }
            i12++;
            i10 = i9;
            i11 = i6;
        }
        return true;
    }

    public final void d(Object obj, D d9) {
        d9.getClass();
        M(obj, d9);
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
    public final int e(androidx.datastore.preferences.protobuf.C0296u r12) {
        /*
            r11 = this;
            int[] r0 = r11.f7363a
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x0005:
            if (r2 >= r1) goto L_0x027d
            int r4 = r11.L(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            int r4 = K(r4)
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
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L_0x0033:
            int r4 = r4 + r3
            r3 = r4
            goto L_0x0279
        L_0x0037:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = z(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0048:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = y(r6, r12)
            goto L_0x0033
        L_0x0055:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = z(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0066:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = y(r6, r12)
            goto L_0x0033
        L_0x0073:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = y(r6, r12)
            goto L_0x0033
        L_0x0080:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = y(r6, r12)
            goto L_0x0033
        L_0x008d:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00a0:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00b3:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00c9:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = androidx.datastore.preferences.protobuf.C0298w.f7495a
            if (r4 == 0) goto L_0x00e3
        L_0x00e1:
            r8 = 1231(0x4cf, float:1.725E-42)
        L_0x00e3:
            int r8 = r8 + r3
            r3 = r8
            goto L_0x0279
        L_0x00e7:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = y(r6, r12)
            goto L_0x0033
        L_0x00f5:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = z(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0107:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            int r4 = y(r6, r12)
            goto L_0x0033
        L_0x0115:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = z(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0127:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            long r4 = z(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0139:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L_0x0033
        L_0x0153:
            boolean r4 = r11.p(r12, r5, r2)
            if (r4 == 0) goto L_0x0279
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0171:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x017f:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x018d:
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            if (r4 == 0) goto L_0x0199
            int r10 = r4.hashCode()
        L_0x0199:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L_0x0279
        L_0x019e:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x01ac:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r4 = r4.f(r6, r12)
            goto L_0x0033
        L_0x01b6:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x01c4:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r4 = r4.f(r6, r12)
            goto L_0x0033
        L_0x01ce:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r4 = r4.f(r6, r12)
            goto L_0x0033
        L_0x01d8:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r4 = r4.f(r6, r12)
            goto L_0x0033
        L_0x01e2:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x01f0:
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            if (r4 == 0) goto L_0x0199
            int r10 = r4.hashCode()
            goto L_0x0199
        L_0x01fd:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x020d:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            boolean r4 = r4.c(r6, r12)
            java.nio.charset.Charset r5 = androidx.datastore.preferences.protobuf.C0298w.f7495a
            if (r4 == 0) goto L_0x00e3
            goto L_0x00e1
        L_0x021b:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r4 = r4.f(r6, r12)
            goto L_0x0033
        L_0x0225:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0233:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r4 = r4.f(r6, r12)
            goto L_0x0033
        L_0x023d:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x024b:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0259:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            float r4 = r4.e(r6, r12)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L_0x0033
        L_0x0267:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            double r4 = r4.d(r6, r12)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = androidx.datastore.preferences.protobuf.C0298w.b(r4)
            goto L_0x0033
        L_0x0279:
            int r2 = r2 + 3
            goto L_0x0005
        L_0x027d:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.c0 r0 = r11.f7373l
            r0.getClass()
            androidx.datastore.preferences.protobuf.b0 r12 = r12.unknownFields
            int r12 = r12.hashCode()
            int r12 = r12 + r3
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.L.e(androidx.datastore.preferences.protobuf.u):int");
    }

    public final void f(Object obj, C0024w wVar, C0289m mVar) {
        mVar.getClass();
        if (o(obj)) {
            q(this.f7373l, obj, wVar, mVar);
            return;
        }
        throw new IllegalArgumentException(h.n(obj, "Mutating immutable message: "));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0074, code lost:
        if (androidx.datastore.preferences.protobuf.V.B(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008a, code lost:
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009e, code lost:
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b4, code lost:
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c8, code lost:
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00dc, code lost:
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f0, code lost:
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0108, code lost:
        if (androidx.datastore.preferences.protobuf.V.B(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0120, code lost:
        if (androidx.datastore.preferences.protobuf.V.B(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0138, code lost:
        if (androidx.datastore.preferences.protobuf.V.B(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x014c, code lost:
        if (r5.c(r7, r12) == r5.c(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0160, code lost:
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0176, code lost:
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x018a, code lost:
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x019f, code lost:
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01b4, code lost:
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01cf, code lost:
        if (java.lang.Float.floatToIntBits(r5.e(r7, r12)) == java.lang.Float.floatToIntBits(r5.e(r7, r13))) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01ec, code lost:
        if (java.lang.Double.doubleToLongBits(r5.d(r7, r12)) == java.lang.Double.doubleToLongBits(r5.d(r7, r13))) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (androidx.datastore.preferences.protobuf.V.B(r9.h(r7, r12), r9.h(r7, r13)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        r4 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(androidx.datastore.preferences.protobuf.C0296u r12, androidx.datastore.preferences.protobuf.C0296u r13) {
        /*
            r11 = this;
            int[] r0 = r11.f7363a
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x0005:
            r4 = 1
            if (r3 >= r1) goto L_0x01f5
            int r5 = r11.L(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            int r5 = K(r5)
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
            androidx.datastore.preferences.protobuf.g0 r9 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r10 = r9.f(r5, r12)
            int r5 = r9.f(r5, r13)
            if (r10 != r5) goto L_0x003d
            java.lang.Object r5 = r9.h(r7, r12)
            java.lang.Object r6 = r9.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.V.B(r5, r6)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x003d:
            r4 = 0
            goto L_0x01ee
        L_0x0040:
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r5 = r4.h(r7, r12)
            java.lang.Object r4 = r4.h(r7, r13)
            boolean r4 = androidx.datastore.preferences.protobuf.V.B(r5, r4)
            goto L_0x01ee
        L_0x0050:
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r5 = r4.h(r7, r12)
            java.lang.Object r4 = r4.h(r7, r13)
            boolean r4 = androidx.datastore.preferences.protobuf.V.B(r5, r4)
            goto L_0x01ee
        L_0x0060:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.V.B(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x0078:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x008e:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00a2:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x00b8:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00cc:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00e0:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00f4:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.V.B(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x010c:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.V.B(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x0124:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.V.B(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x013c:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            boolean r6 = r5.c(r7, r12)
            boolean r5 = r5.c(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x0150:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x0164:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x017a:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x018d:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x01a2:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x01b7:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            float r6 = r5.e(r7, r12)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.e(r7, r13)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x01d2:
            boolean r5 = r11.i(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            androidx.datastore.preferences.protobuf.g0 r5 = androidx.datastore.preferences.protobuf.h0.f7440c
            double r9 = r5.d(r7, r12)
            long r9 = java.lang.Double.doubleToLongBits(r9)
            double r5 = r5.d(r7, r13)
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
            androidx.datastore.preferences.protobuf.c0 r0 = r11.f7373l
            r0.getClass()
            androidx.datastore.preferences.protobuf.b0 r12 = r12.unknownFields
            androidx.datastore.preferences.protobuf.b0 r13 = r13.unknownFields
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0205
            return r2
        L_0x0205:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.L.g(androidx.datastore.preferences.protobuf.u, androidx.datastore.preferences.protobuf.u):boolean");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f8, code lost:
        r12 = r0 + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01aa, code lost:
        r12 = r12 + ((r2 + r1) + r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h(androidx.datastore.preferences.protobuf.C0296u r17) {
        /*
            r16 = this;
            r6 = r16
            r7 = r17
            sun.misc.Unsafe r8 = f7362o
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r11 = 0
            r12 = 0
        L_0x000f:
            int[] r2 = r6.f7363a
            int r3 = r2.length
            if (r11 >= r3) goto L_0x0549
            int r3 = r6.L(r11)
            int r4 = K(r3)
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
            androidx.datastore.preferences.protobuf.q r0 = androidx.datastore.preferences.protobuf.C0293q.DOUBLE_LIST_PACKED
            int r0 = r0.a()
            if (r4 < r0) goto L_0x0052
            androidx.datastore.preferences.protobuf.q r0 = androidx.datastore.preferences.protobuf.C0293q.SINT64_LIST_PACKED
            int r0 = r0.a()
        L_0x0052:
            switch(r4) {
                case 0: goto L_0x052d;
                case 1: goto L_0x051a;
                case 2: goto L_0x0502;
                case 3: goto L_0x04ea;
                case 4: goto L_0x04d2;
                case 5: goto L_0x04bf;
                case 6: goto L_0x04ac;
                case 7: goto L_0x0499;
                case 8: goto L_0x0473;
                case 9: goto L_0x0457;
                case 10: goto L_0x043d;
                case 11: goto L_0x0425;
                case 12: goto L_0x040d;
                case 13: goto L_0x03fa;
                case 14: goto L_0x03e7;
                case 15: goto L_0x03cf;
                case 16: goto L_0x03b7;
                case 17: goto L_0x0398;
                case 18: goto L_0x038c;
                case 19: goto L_0x0380;
                case 20: goto L_0x0374;
                case 21: goto L_0x0368;
                case 22: goto L_0x035c;
                case 23: goto L_0x0350;
                case 24: goto L_0x0344;
                case 25: goto L_0x0338;
                case 26: goto L_0x032c;
                case 27: goto L_0x031c;
                case 28: goto L_0x0310;
                case 29: goto L_0x0304;
                case 30: goto L_0x02f8;
                case 31: goto L_0x02ec;
                case 32: goto L_0x02e0;
                case 33: goto L_0x02d4;
                case 34: goto L_0x02c8;
                case 35: goto L_0x02b2;
                case 36: goto L_0x029c;
                case 37: goto L_0x0286;
                case 38: goto L_0x0270;
                case 39: goto L_0x025a;
                case 40: goto L_0x0244;
                case 41: goto L_0x022e;
                case 42: goto L_0x0218;
                case 43: goto L_0x0203;
                case 44: goto L_0x01ee;
                case 45: goto L_0x01d9;
                case 46: goto L_0x01c4;
                case 47: goto L_0x01af;
                case 48: goto L_0x0196;
                case 49: goto L_0x0186;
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
            goto L_0x0540
        L_0x0057:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r2)
            androidx.datastore.preferences.protobuf.a r0 = (androidx.datastore.preferences.protobuf.C0277a) r0
            androidx.datastore.preferences.protobuf.U r1 = r6.l(r11)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.C(r13, r0, r1)
        L_0x006b:
            int r12 = r12 + r0
            goto L_0x0540
        L_0x006e:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            long r0 = z(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.I(r13, r0)
            goto L_0x006b
        L_0x007d:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = y(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.H(r13, r0)
            goto L_0x006b
        L_0x008c:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.G(r13)
            goto L_0x006b
        L_0x0097:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.F(r13)
            goto L_0x006b
        L_0x00a2:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = y(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.y(r13, r0)
            goto L_0x006b
        L_0x00b1:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = y(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.M(r13, r0)
            goto L_0x006b
        L_0x00c0:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r2)
            androidx.datastore.preferences.protobuf.g r0 = (androidx.datastore.preferences.protobuf.C0283g) r0
            int r0 = androidx.datastore.preferences.protobuf.C0287k.w(r13, r0)
            goto L_0x006b
        L_0x00d1:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r2)
            androidx.datastore.preferences.protobuf.U r1 = r6.l(r11)
            int r0 = androidx.datastore.preferences.protobuf.V.o(r13, r0, r1)
            goto L_0x006b
        L_0x00e4:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r2)
            boolean r1 = r0 instanceof androidx.datastore.preferences.protobuf.C0283g
            if (r1 == 0) goto L_0x00fc
            androidx.datastore.preferences.protobuf.g r0 = (androidx.datastore.preferences.protobuf.C0283g) r0
            int r0 = androidx.datastore.preferences.protobuf.C0287k.w(r13, r0)
        L_0x00f8:
            int r0 = r0 + r12
            r12 = r0
            goto L_0x0540
        L_0x00fc:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = androidx.datastore.preferences.protobuf.C0287k.J(r13, r0)
            goto L_0x00f8
        L_0x0103:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.v(r13)
            goto L_0x006b
        L_0x010f:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.z(r13)
            goto L_0x006b
        L_0x011b:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.A(r13)
            goto L_0x006b
        L_0x0127:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = y(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.D(r13, r0)
            goto L_0x006b
        L_0x0137:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            long r0 = z(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.O(r13, r0)
            goto L_0x006b
        L_0x0147:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            long r0 = z(r2, r7)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.E(r13, r0)
            goto L_0x006b
        L_0x0157:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.B(r13)
            goto L_0x006b
        L_0x0163:
            boolean r0 = r6.p(r7, r13, r11)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.x(r13)
            goto L_0x006b
        L_0x016f:
            java.lang.Object r0 = r8.getObject(r7, r2)
            int r1 = r11 / 3
            int r1 = r1 * 2
            java.lang.Object[] r2 = r6.f7364b
            r1 = r2[r1]
            androidx.datastore.preferences.protobuf.H r2 = r6.f7374m
            r2.getClass()
            int r0 = androidx.datastore.preferences.protobuf.H.a(r0, r1, r13)
            goto L_0x006b
        L_0x0186:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            androidx.datastore.preferences.protobuf.U r1 = r6.l(r11)
            int r0 = androidx.datastore.preferences.protobuf.V.j(r13, r0, r1)
            goto L_0x006b
        L_0x0196:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.t(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
        L_0x01aa:
            int r2 = r2 + r1
            int r2 = r2 + r0
            int r12 = r12 + r2
            goto L_0x0540
        L_0x01af:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.r(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x01c4:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.i(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x01d9:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.g(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x01ee:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.e(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x0203:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.w(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x0218:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.b(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x022e:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.g(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x0244:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.i(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x025a:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.l(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x0270:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.y(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x0286:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.n(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x029c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.g(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x02b2:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.i(r0)
            if (r0 <= 0) goto L_0x0540
            int r1 = androidx.datastore.preferences.protobuf.C0287k.L(r13)
            int r2 = androidx.datastore.preferences.protobuf.C0287k.N(r0)
            goto L_0x01aa
        L_0x02c8:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.s(r13, r0)
            goto L_0x006b
        L_0x02d4:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.q(r13, r0)
            goto L_0x006b
        L_0x02e0:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.h(r13, r0)
            goto L_0x006b
        L_0x02ec:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.f(r13, r0)
            goto L_0x006b
        L_0x02f8:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.d(r13, r0)
            goto L_0x006b
        L_0x0304:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.v(r13, r0)
            goto L_0x006b
        L_0x0310:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.c(r13, r0)
            goto L_0x006b
        L_0x031c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            androidx.datastore.preferences.protobuf.U r1 = r6.l(r11)
            int r0 = androidx.datastore.preferences.protobuf.V.p(r13, r0, r1)
            goto L_0x006b
        L_0x032c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.u(r13, r0)
            goto L_0x006b
        L_0x0338:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.a(r13, r0)
            goto L_0x006b
        L_0x0344:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.f(r13, r0)
            goto L_0x006b
        L_0x0350:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.h(r13, r0)
            goto L_0x006b
        L_0x035c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.k(r13, r0)
            goto L_0x006b
        L_0x0368:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.x(r13, r0)
            goto L_0x006b
        L_0x0374:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.m(r13, r0)
            goto L_0x006b
        L_0x0380:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.f(r13, r0)
            goto L_0x006b
        L_0x038c:
            java.lang.Object r0 = r8.getObject(r7, r2)
            java.util.List r0 = (java.util.List) r0
            int r0 = androidx.datastore.preferences.protobuf.V.h(r13, r0)
            goto L_0x006b
        L_0x0398:
            r0 = r16
            r1 = r17
            r3 = r2
            r2 = r11
            r9 = r3
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r9)
            androidx.datastore.preferences.protobuf.a r0 = (androidx.datastore.preferences.protobuf.C0277a) r0
            androidx.datastore.preferences.protobuf.U r1 = r6.l(r11)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.C(r13, r0, r1)
            goto L_0x006b
        L_0x03b7:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            long r0 = r8.getLong(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.I(r13, r0)
            goto L_0x006b
        L_0x03cf:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.H(r13, r0)
            goto L_0x006b
        L_0x03e7:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.G(r13)
            goto L_0x006b
        L_0x03fa:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.F(r13)
            goto L_0x006b
        L_0x040d:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.y(r13, r0)
            goto L_0x006b
        L_0x0425:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.M(r13, r0)
            goto L_0x006b
        L_0x043d:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r9)
            androidx.datastore.preferences.protobuf.g r0 = (androidx.datastore.preferences.protobuf.C0283g) r0
            int r0 = androidx.datastore.preferences.protobuf.C0287k.w(r13, r0)
            goto L_0x006b
        L_0x0457:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r9)
            androidx.datastore.preferences.protobuf.U r1 = r6.l(r11)
            int r0 = androidx.datastore.preferences.protobuf.V.o(r13, r0, r1)
            goto L_0x006b
        L_0x0473:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            java.lang.Object r0 = r8.getObject(r7, r9)
            boolean r1 = r0 instanceof androidx.datastore.preferences.protobuf.C0283g
            if (r1 == 0) goto L_0x0491
            androidx.datastore.preferences.protobuf.g r0 = (androidx.datastore.preferences.protobuf.C0283g) r0
            int r0 = androidx.datastore.preferences.protobuf.C0287k.w(r13, r0)
            goto L_0x00f8
        L_0x0491:
            java.lang.String r0 = (java.lang.String) r0
            int r0 = androidx.datastore.preferences.protobuf.C0287k.J(r13, r0)
            goto L_0x00f8
        L_0x0499:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.v(r13)
            goto L_0x006b
        L_0x04ac:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.z(r13)
            goto L_0x006b
        L_0x04bf:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.A(r13)
            goto L_0x006b
        L_0x04d2:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = r8.getInt(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.D(r13, r0)
            goto L_0x006b
        L_0x04ea:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            long r0 = r8.getLong(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.O(r13, r0)
            goto L_0x006b
        L_0x0502:
            r9 = r2
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            long r0 = r8.getLong(r7, r9)
            int r0 = androidx.datastore.preferences.protobuf.C0287k.E(r13, r0)
            goto L_0x006b
        L_0x051a:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.B(r13)
            goto L_0x006b
        L_0x052d:
            r0 = r16
            r1 = r17
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0540
            int r0 = androidx.datastore.preferences.protobuf.C0287k.x(r13)
            goto L_0x006b
        L_0x0540:
            int r11 = r11 + 3
            r0 = r14
            r1 = r15
            r10 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000f
        L_0x0549:
            androidx.datastore.preferences.protobuf.c0 r0 = r6.f7373l
            r0.getClass()
            androidx.datastore.preferences.protobuf.b0 r0 = r7.unknownFields
            int r0 = r0.b()
            int r0 = r0 + r12
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.L.h(androidx.datastore.preferences.protobuf.u):int");
    }

    public final boolean i(C0296u uVar, C0296u uVar2, int i6) {
        if (m(i6, uVar) == m(i6, uVar2)) {
            return true;
        }
        return false;
    }

    public final void j(Object obj, Object obj2, int i6) {
        int i9 = this.f7363a[i6];
        if (h0.f7440c.h((long) (L(i6) & 1048575), obj) != null) {
            k(i6);
        }
    }

    public final void k(int i6) {
        if (this.f7364b[((i6 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final U l(int i6) {
        int i9 = (i6 / 3) * 2;
        Object[] objArr = this.f7364b;
        U u9 = (U) objArr[i9];
        if (u9 != null) {
            return u9;
        }
        U a3 = Q.f7380c.a((Class) objArr[i9 + 1]);
        objArr[i9] = a3;
        return a3;
    }

    public final boolean m(int i6, Object obj) {
        int i9 = this.f7363a[i6 + 2];
        long j5 = (long) (i9 & 1048575);
        if (j5 == 1048575) {
            int L9 = L(i6);
            long j9 = (long) (L9 & 1048575);
            switch (K(L9)) {
                case 0:
                    if (Double.doubleToRawLongBits(h0.f7440c.d(j9, obj)) != 0) {
                        return true;
                    }
                    return false;
                case 1:
                    if (Float.floatToRawIntBits(h0.f7440c.e(j9, obj)) != 0) {
                        return true;
                    }
                    return false;
                case 2:
                    if (h0.f7440c.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 3:
                    if (h0.f7440c.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 4:
                    if (h0.f7440c.f(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 5:
                    if (h0.f7440c.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 6:
                    if (h0.f7440c.f(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 7:
                    return h0.f7440c.c(j9, obj);
                case 8:
                    Object h5 = h0.f7440c.h(j9, obj);
                    if (h5 instanceof String) {
                        return !((String) h5).isEmpty();
                    }
                    if (h5 instanceof C0283g) {
                        return !C0283g.f7426c.equals(h5);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (h0.f7440c.h(j9, obj) != null) {
                        return true;
                    }
                    return false;
                case 10:
                    return !C0283g.f7426c.equals(h0.f7440c.h(j9, obj));
                case 11:
                    if (h0.f7440c.f(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 12:
                    if (h0.f7440c.f(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 13:
                    if (h0.f7440c.f(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 14:
                    if (h0.f7440c.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 15:
                    if (h0.f7440c.f(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 16:
                    if (h0.f7440c.g(j9, obj) != 0) {
                        return true;
                    }
                    return false;
                case 17:
                    if (h0.f7440c.h(j9, obj) != null) {
                        return true;
                    }
                    return false;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i9 >>> 20)) & h0.f7440c.f(j5, obj)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean n(Object obj, int i6, int i9, int i10, int i11) {
        if (i9 == 1048575) {
            return m(i6, obj);
        }
        if ((i10 & i11) != 0) {
            return true;
        }
        return false;
    }

    public final C0296u newInstance() {
        this.j.getClass();
        return ((C0296u) this.f7367e).k();
    }

    public final boolean p(Object obj, int i6, int i9) {
        if (h0.f7440c.f((long) (this.f7363a[i9 + 2] & 1048575), obj) == i6) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ae, code lost:
        r18 = r14;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x0643 */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0648 A[Catch:{ all -> 0x025c }] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x066f A[LOOP:5: B:136:0x066d->B:137:0x066f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0679  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0653 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(androidx.datastore.preferences.protobuf.c0 r20, java.lang.Object r21, H0.C0024w r22, androidx.datastore.preferences.protobuf.C0289m r23) {
        /*
            r19 = this;
            r8 = r19
            r9 = r20
            r10 = r21
            r0 = r22
            r11 = r23
            int[] r12 = r8.f7369g
            int r13 = r8.f7371i
            int r14 = r8.f7370h
            r1 = 0
            r15 = r1
        L_0x0012:
            int r1 = r22.d()     // Catch:{ all -> 0x00b2 }
            int r7 = r8.A(r1)     // Catch:{ all -> 0x00b2 }
            r6 = 0
            if (r7 >= 0) goto L_0x005f
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r2) goto L_0x0037
        L_0x0022:
            if (r14 >= r13) goto L_0x002c
            r0 = r12[r14]
            r8.j(r10, r15, r0)
            int r14 = r14 + 1
            goto L_0x0022
        L_0x002c:
            if (r15 == 0) goto L_0x0036
            r20.getClass()
            r0 = r10
            androidx.datastore.preferences.protobuf.u r0 = (androidx.datastore.preferences.protobuf.C0296u) r0
            r0.unknownFields = r15
        L_0x0036:
            return
        L_0x0037:
            r20.getClass()     // Catch:{ all -> 0x00b2 }
            if (r15 != 0) goto L_0x0046
            androidx.datastore.preferences.protobuf.b0 r1 = androidx.datastore.preferences.protobuf.c0.a(r21)     // Catch:{ all -> 0x00b2 }
            r15 = r1
            goto L_0x0046
        L_0x0042:
            r18 = r14
            goto L_0x066b
        L_0x0046:
            boolean r1 = androidx.datastore.preferences.protobuf.c0.c(r6, r0, r15)     // Catch:{ all -> 0x00b2 }
            if (r1 == 0) goto L_0x004d
            goto L_0x0012
        L_0x004d:
            if (r14 >= r13) goto L_0x0057
            r0 = r12[r14]
            r8.j(r10, r15, r0)
            int r14 = r14 + 1
            goto L_0x004d
        L_0x0057:
            if (r15 == 0) goto L_0x005e
            r0 = r10
            androidx.datastore.preferences.protobuf.u r0 = (androidx.datastore.preferences.protobuf.C0296u) r0
            r0.unknownFields = r15
        L_0x005e:
            return
        L_0x005f:
            int r3 = r8.L(r7)     // Catch:{ all -> 0x00b2 }
            int r2 = K(r3)     // Catch:{ x -> 0x007a }
            java.lang.Object r4 = r0.f1839e
            androidx.datastore.preferences.protobuf.j r4 = (androidx.datastore.preferences.protobuf.C0286j) r4
            androidx.datastore.preferences.protobuf.A r5 = r8.f7372k
            switch(r2) {
                case 0: goto L_0x0626;
                case 1: goto L_0x060e;
                case 2: goto L_0x05f9;
                case 3: goto L_0x05e3;
                case 4: goto L_0x05cd;
                case 5: goto L_0x05b6;
                case 6: goto L_0x059f;
                case 7: goto L_0x0587;
                case 8: goto L_0x057c;
                case 9: goto L_0x0563;
                case 10: goto L_0x0550;
                case 11: goto L_0x053a;
                case 12: goto L_0x0521;
                case 13: goto L_0x050a;
                case 14: goto L_0x04f3;
                case 15: goto L_0x04dd;
                case 16: goto L_0x04c7;
                case 17: goto L_0x04ae;
                case 18: goto L_0x049b;
                case 19: goto L_0x0488;
                case 20: goto L_0x0475;
                case 21: goto L_0x0462;
                case 22: goto L_0x044f;
                case 23: goto L_0x043c;
                case 24: goto L_0x0429;
                case 25: goto L_0x0416;
                case 26: goto L_0x040e;
                case 27: goto L_0x03fa;
                case 28: goto L_0x03e7;
                case 29: goto L_0x03d4;
                case 30: goto L_0x03bb;
                case 31: goto L_0x03a8;
                case 32: goto L_0x0395;
                case 33: goto L_0x0382;
                case 34: goto L_0x036f;
                case 35: goto L_0x035c;
                case 36: goto L_0x0349;
                case 37: goto L_0x0336;
                case 38: goto L_0x0323;
                case 39: goto L_0x0310;
                case 40: goto L_0x02fd;
                case 41: goto L_0x02ea;
                case 42: goto L_0x02d7;
                case 43: goto L_0x02c4;
                case 44: goto L_0x02ab;
                case 45: goto L_0x0298;
                case 46: goto L_0x0285;
                case 47: goto L_0x0272;
                case 48: goto L_0x025f;
                case 49: goto L_0x0243;
                case 50: goto L_0x0228;
                case 51: goto L_0x0210;
                case 52: goto L_0x01f8;
                case 53: goto L_0x01e1;
                case 54: goto L_0x01ca;
                case 55: goto L_0x01b3;
                case 56: goto L_0x019b;
                case 57: goto L_0x0183;
                case 58: goto L_0x016c;
                case 59: goto L_0x0164;
                case 60: goto L_0x014e;
                case 61: goto L_0x013e;
                case 62: goto L_0x0127;
                case 63: goto L_0x010e;
                case 64: goto L_0x00f7;
                case 65: goto L_0x00e0;
                case 66: goto L_0x00ca;
                case 67: goto L_0x00b4;
                case 68: goto L_0x009a;
                default: goto L_0x0070;
            }
        L_0x0070:
            if (r15 != 0) goto L_0x007f
            r20.getClass()     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.b0 r15 = androidx.datastore.preferences.protobuf.c0.a(r21)     // Catch:{ x -> 0x007a }
            goto L_0x007f
        L_0x007a:
            r18 = r14
            r14 = 0
            goto L_0x0643
        L_0x007f:
            r20.getClass()     // Catch:{ x -> 0x007a }
            boolean r1 = androidx.datastore.preferences.protobuf.c0.c(r6, r0, r15)     // Catch:{ x -> 0x007a }
            if (r1 != 0) goto L_0x00ae
        L_0x0088:
            if (r14 >= r13) goto L_0x0092
            r0 = r12[r14]
            r8.j(r10, r15, r0)
            int r14 = r14 + 1
            goto L_0x0088
        L_0x0092:
            if (r15 == 0) goto L_0x0099
            r0 = r10
            androidx.datastore.preferences.protobuf.u r0 = (androidx.datastore.preferences.protobuf.C0296u) r0
            r0.unknownFields = r15
        L_0x0099:
            return
        L_0x009a:
            java.lang.Object r2 = r8.v(r10, r1, r7)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.a r2 = (androidx.datastore.preferences.protobuf.C0277a) r2     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.U r3 = r8.l(r7)     // Catch:{ x -> 0x007a }
            r4 = 3
            r0.U(r4)     // Catch:{ x -> 0x007a }
            r0.e(r2, r3, r11)     // Catch:{ x -> 0x007a }
            r8.J(r10, r1, r7, r2)     // Catch:{ x -> 0x007a }
        L_0x00ae:
            r18 = r14
            goto L_0x0667
        L_0x00b2:
            r0 = move-exception
            goto L_0x0042
        L_0x00b4:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            long r4 = r4.r()     // Catch:{ x -> 0x007a }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x00ca:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            int r4 = r4.q()     // Catch:{ x -> 0x007a }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x00e0:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r5 = 1
            r0.U(r5)     // Catch:{ x -> 0x007a }
            long r4 = r4.p()     // Catch:{ x -> 0x007a }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x00f7:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r5 = 5
            r0.U(r5)     // Catch:{ x -> 0x007a }
            int r4 = r4.o()     // Catch:{ x -> 0x007a }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x010e:
            r0.U(r6)     // Catch:{ x -> 0x007a }
            int r2 = r4.i()     // Catch:{ x -> 0x007a }
            r8.k(r7)     // Catch:{ x -> 0x007a }
            long r3 = x(r3)     // Catch:{ x -> 0x007a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r3, r10, r2)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x0127:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            int r4 = r4.v()     // Catch:{ x -> 0x007a }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x013e:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.g r4 = r22.k()     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x014e:
            java.lang.Object r2 = r8.v(r10, r1, r7)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.a r2 = (androidx.datastore.preferences.protobuf.C0277a) r2     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.U r3 = r8.l(r7)     // Catch:{ x -> 0x007a }
            r4 = 2
            r0.U(r4)     // Catch:{ x -> 0x007a }
            r0.g(r2, r3, r11)     // Catch:{ x -> 0x007a }
            r8.J(r10, r1, r7, r2)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x0164:
            r8.D(r3, r0, r10)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x016c:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            boolean r4 = r4.f()     // Catch:{ x -> 0x007a }
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x0183:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r5 = 5
            r0.U(r5)     // Catch:{ x -> 0x007a }
            int r4 = r4.j()     // Catch:{ x -> 0x007a }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x019b:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r5 = 1
            r0.U(r5)     // Catch:{ x -> 0x007a }
            long r4 = r4.k()     // Catch:{ x -> 0x007a }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x01b3:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            int r4 = r4.m()     // Catch:{ x -> 0x007a }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x01ca:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            long r4 = r4.w()     // Catch:{ x -> 0x007a }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x01e1:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r0.U(r6)     // Catch:{ x -> 0x007a }
            long r4 = r4.n()     // Catch:{ x -> 0x007a }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x01f8:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r5 = 5
            r0.U(r5)     // Catch:{ x -> 0x007a }
            float r4 = r4.l()     // Catch:{ x -> 0x007a }
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x0210:
            long r2 = x(r3)     // Catch:{ x -> 0x007a }
            r5 = 1
            r0.U(r5)     // Catch:{ x -> 0x007a }
            double r4 = r4.h()     // Catch:{ x -> 0x007a }
            java.lang.Double r4 = java.lang.Double.valueOf(r4)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.h0.o(r2, r10, r4)     // Catch:{ x -> 0x007a }
            r8.H(r10, r1, r7)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x0228:
            int r1 = r7 / 3
            r2 = 2
            int r1 = r1 * 2
            java.lang.Object[] r2 = r8.f7364b     // Catch:{ x -> 0x0240 }
            r4 = r2[r1]     // Catch:{ x -> 0x0240 }
            r1 = r19
            r2 = r21
            r3 = r7
            r5 = r23
            r7 = 0
            r6 = r22
            r1.r(r2, r3, r4, r5, r6)     // Catch:{ x -> 0x007a }
            goto L_0x00ae
        L_0x0240:
            r7 = 0
            goto L_0x007a
        L_0x0243:
            long r3 = x(r3)     // Catch:{ x -> 0x007a }
            androidx.datastore.preferences.protobuf.U r7 = r8.l(r7)     // Catch:{ x -> 0x007a }
            r1 = r19
            r2 = r21
            r5 = r22
            r18 = r14
            r14 = 0
            r6 = r7
            r7 = r23
            r1.B(r2, r3, r5, r6, r7)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x025c:
            r0 = move-exception
            goto L_0x066b
        L_0x025f:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.L(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0272:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.J(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0285:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.H(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0298:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.F(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x02ab:
            r18 = r14
            r14 = 0
            long r2 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r2 = androidx.datastore.preferences.protobuf.A.b(r2, r10)     // Catch:{ x -> 0x0643 }
            r0.q(r2)     // Catch:{ x -> 0x0643 }
            r8.k(r7)     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.V.z(r10, r1, r2, r15, r9)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x02c4:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.P(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x02d7:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.i(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x02ea:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.u(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x02fd:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.w(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0310:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.A(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0323:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.R(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0336:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.C(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0349:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.y(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x035c:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.o(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x036f:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.L(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0382:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.J(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0395:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.H(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x03a8:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.F(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x03bb:
            r18 = r14
            r14 = 0
            long r2 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r2 = androidx.datastore.preferences.protobuf.A.b(r2, r10)     // Catch:{ x -> 0x0643 }
            r0.q(r2)     // Catch:{ x -> 0x0643 }
            r8.k(r7)     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.V.z(r10, r1, r2, r15, r9)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x03d4:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.P(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x03e7:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.m(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x03fa:
            r18 = r14
            r14 = 0
            androidx.datastore.preferences.protobuf.U r5 = r8.l(r7)     // Catch:{ x -> 0x0643 }
            r1 = r19
            r2 = r21
            r4 = r22
            r6 = r23
            r1.C(r2, r3, r4, r5, r6)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x040e:
            r18 = r14
            r14 = 0
            r8.E(r3, r0, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0416:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.i(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0429:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.u(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x043c:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.w(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x044f:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.A(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0462:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.R(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0475:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.C(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0488:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.y(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x049b:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r5.getClass()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.v r1 = androidx.datastore.preferences.protobuf.A.b(r1, r10)     // Catch:{ x -> 0x0643 }
            r0.o(r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x04ae:
            r18 = r14
            r14 = 0
            java.lang.Object r1 = r8.u(r7, r10)     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.a r1 = (androidx.datastore.preferences.protobuf.C0277a) r1     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.U r2 = r8.l(r7)     // Catch:{ x -> 0x0643 }
            r3 = 3
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            r0.e(r1, r2, r11)     // Catch:{ x -> 0x0643 }
            r8.I(r10, r7, r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x04c7:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            long r3 = r4.r()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.n(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x04dd:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            int r3 = r4.q()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.m(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x04f3:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r3 = 1
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            long r3 = r4.p()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.n(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x050a:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r3 = 5
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            int r3 = r4.o()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.m(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0521:
            r18 = r14
            r14 = 0
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            int r1 = r4.i()     // Catch:{ x -> 0x0643 }
            r8.k(r7)     // Catch:{ x -> 0x0643 }
            long r2 = x(r3)     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.m(r10, r2, r1)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x053a:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            int r3 = r4.v()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.m(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0550:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.g r3 = r22.k()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.o(r1, r10, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0563:
            r18 = r14
            r14 = 0
            java.lang.Object r1 = r8.u(r7, r10)     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.a r1 = (androidx.datastore.preferences.protobuf.C0277a) r1     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.U r2 = r8.l(r7)     // Catch:{ x -> 0x0643 }
            r3 = 2
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            r0.g(r1, r2, r11)     // Catch:{ x -> 0x0643 }
            r8.I(r10, r7, r1)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x057c:
            r18 = r14
            r14 = 0
            r8.D(r3, r0, r10)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0587:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            boolean r3 = r4.f()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c     // Catch:{ x -> 0x0643 }
            r4.j(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x059f:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r3 = 5
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            int r3 = r4.j()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.m(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x05b6:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r3 = 1
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            long r3 = r4.k()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.n(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x05cd:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            int r3 = r4.m()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.m(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x05e3:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            long r3 = r4.w()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.n(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x05f9:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r0.U(r14)     // Catch:{ x -> 0x0643 }
            long r3 = r4.n()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.h0.n(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x060e:
            r18 = r14
            r14 = 0
            long r1 = x(r3)     // Catch:{ x -> 0x0643 }
            r3 = 5
            r0.U(r3)     // Catch:{ x -> 0x0643 }
            float r3 = r4.l()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.g0 r4 = androidx.datastore.preferences.protobuf.h0.f7440c     // Catch:{ x -> 0x0643 }
            r4.m(r10, r1, r3)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0626:
            r18 = r14
            r14 = 0
            long r5 = x(r3)     // Catch:{ x -> 0x0643 }
            r1 = 1
            r0.U(r1)     // Catch:{ x -> 0x0643 }
            double r16 = r4.h()     // Catch:{ x -> 0x0643 }
            androidx.datastore.preferences.protobuf.g0 r1 = androidx.datastore.preferences.protobuf.h0.f7440c     // Catch:{ x -> 0x0643 }
            r2 = r21
            r3 = r5
            r5 = r16
            r1.l(r2, r3, r5)     // Catch:{ x -> 0x0643 }
            r8.G(r7, r10)     // Catch:{ x -> 0x0643 }
            goto L_0x0667
        L_0x0643:
            r20.getClass()     // Catch:{ all -> 0x025c }
            if (r15 != 0) goto L_0x064d
            androidx.datastore.preferences.protobuf.b0 r1 = androidx.datastore.preferences.protobuf.c0.a(r21)     // Catch:{ all -> 0x025c }
            r15 = r1
        L_0x064d:
            boolean r1 = androidx.datastore.preferences.protobuf.c0.c(r14, r0, r15)     // Catch:{ all -> 0x025c }
            if (r1 != 0) goto L_0x0667
            r14 = r18
        L_0x0655:
            if (r14 >= r13) goto L_0x065f
            r0 = r12[r14]
            r8.j(r10, r15, r0)
            int r14 = r14 + 1
            goto L_0x0655
        L_0x065f:
            if (r15 == 0) goto L_0x0666
            r0 = r10
            androidx.datastore.preferences.protobuf.u r0 = (androidx.datastore.preferences.protobuf.C0296u) r0
            r0.unknownFields = r15
        L_0x0666:
            return
        L_0x0667:
            r14 = r18
            goto L_0x0012
        L_0x066b:
            r14 = r18
        L_0x066d:
            if (r14 >= r13) goto L_0x0677
            r1 = r12[r14]
            r8.j(r10, r15, r1)
            int r14 = r14 + 1
            goto L_0x066d
        L_0x0677:
            if (r15 == 0) goto L_0x0681
            r20.getClass()
            r1 = r10
            androidx.datastore.preferences.protobuf.u r1 = (androidx.datastore.preferences.protobuf.C0296u) r1
            r1.unknownFields = r15
        L_0x0681:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.L.q(androidx.datastore.preferences.protobuf.c0, java.lang.Object, H0.w, androidx.datastore.preferences.protobuf.m):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0092, code lost:
        if (r13.V() != false) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009a, code lost:
        throw new java.io.IOException(r7);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x008e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(java.lang.Object r9, int r10, java.lang.Object r11, androidx.datastore.preferences.protobuf.C0289m r12, H0.C0024w r13) {
        /*
            r8 = this;
            int r10 = r8.L(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            androidx.datastore.preferences.protobuf.g0 r10 = androidx.datastore.preferences.protobuf.h0.f7440c
            java.lang.Object r10 = r10.h(r0, r9)
            androidx.datastore.preferences.protobuf.H r2 = r8.f7374m
            if (r10 != 0) goto L_0x0020
            r2.getClass()
            androidx.datastore.preferences.protobuf.G r10 = androidx.datastore.preferences.protobuf.G.f7356b
            androidx.datastore.preferences.protobuf.G r10 = r10.b()
            androidx.datastore.preferences.protobuf.h0.o(r0, r9, r10)
            goto L_0x0037
        L_0x0020:
            r2.getClass()
            r3 = r10
            androidx.datastore.preferences.protobuf.G r3 = (androidx.datastore.preferences.protobuf.G) r3
            boolean r3 = r3.f7357a
            if (r3 != 0) goto L_0x0037
            androidx.datastore.preferences.protobuf.G r3 = androidx.datastore.preferences.protobuf.G.f7356b
            androidx.datastore.preferences.protobuf.G r3 = r3.b()
            androidx.datastore.preferences.protobuf.H.b(r3, r10)
            androidx.datastore.preferences.protobuf.h0.o(r0, r9, r3)
            r10 = r3
        L_0x0037:
            r2.getClass()
            androidx.datastore.preferences.protobuf.G r10 = (androidx.datastore.preferences.protobuf.G) r10
            androidx.datastore.preferences.protobuf.F r11 = (androidx.datastore.preferences.protobuf.F) r11
            androidx.datastore.preferences.protobuf.E r9 = r11.f7355a
            r11 = 2
            r13.U(r11)
            java.lang.Object r0 = r13.f1839e
            androidx.datastore.preferences.protobuf.j r0 = (androidx.datastore.preferences.protobuf.C0286j) r0
            int r1 = r0.v()
            int r1 = r0.e(r1)
            java.lang.String r2 = ""
            i0.g r3 = r9.f7354c
            r4 = r3
        L_0x0055:
            int r5 = r13.d()     // Catch:{ all -> 0x0079 }
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L_0x009b
            boolean r6 = r0.c()     // Catch:{ all -> 0x0079 }
            if (r6 == 0) goto L_0x0065
            goto L_0x009b
        L_0x0065:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L_0x0086
            if (r5 == r11) goto L_0x007b
            boolean r5 = r13.V()     // Catch:{ x -> 0x008e }
            if (r5 == 0) goto L_0x0073
            goto L_0x0055
        L_0x0073:
            androidx.datastore.preferences.protobuf.y r5 = new androidx.datastore.preferences.protobuf.y     // Catch:{ x -> 0x008e }
            r5.<init>(r7)     // Catch:{ x -> 0x008e }
            throw r5     // Catch:{ x -> 0x008e }
        L_0x0079:
            r9 = move-exception
            goto L_0x00a2
        L_0x007b:
            androidx.datastore.preferences.protobuf.n0 r5 = r9.f7353b     // Catch:{ x -> 0x008e }
            java.lang.Class r6 = r3.getClass()     // Catch:{ x -> 0x008e }
            java.lang.Object r4 = r13.s(r5, r6, r12)     // Catch:{ x -> 0x008e }
            goto L_0x0055
        L_0x0086:
            androidx.datastore.preferences.protobuf.l0 r5 = r9.f7352a     // Catch:{ x -> 0x008e }
            r6 = 0
            java.lang.Object r2 = r13.s(r5, r6, r6)     // Catch:{ x -> 0x008e }
            goto L_0x0055
        L_0x008e:
            boolean r5 = r13.V()     // Catch:{ all -> 0x0079 }
            if (r5 == 0) goto L_0x0095
            goto L_0x0055
        L_0x0095:
            androidx.datastore.preferences.protobuf.y r9 = new androidx.datastore.preferences.protobuf.y     // Catch:{ all -> 0x0079 }
            r9.<init>(r7)     // Catch:{ all -> 0x0079 }
            throw r9     // Catch:{ all -> 0x0079 }
        L_0x009b:
            r10.put(r2, r4)     // Catch:{ all -> 0x0079 }
            r0.d(r1)
            return
        L_0x00a2:
            r0.d(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.L.r(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.m, H0.w):void");
    }

    public final void s(Object obj, Object obj2, int i6) {
        if (m(i6, obj2)) {
            long L9 = (long) (L(i6) & 1048575);
            Unsafe unsafe = f7362o;
            Object object = unsafe.getObject(obj2, L9);
            if (object != null) {
                U l5 = l(i6);
                if (!m(i6, obj)) {
                    if (!o(object)) {
                        unsafe.putObject(obj, L9, object);
                    } else {
                        C0296u newInstance = l5.newInstance();
                        l5.a(newInstance, object);
                        unsafe.putObject(obj, L9, newInstance);
                    }
                    G(i6, obj);
                    return;
                }
                Object object2 = unsafe.getObject(obj, L9);
                if (!o(object2)) {
                    C0296u newInstance2 = l5.newInstance();
                    l5.a(newInstance2, object2);
                    unsafe.putObject(obj, L9, newInstance2);
                    object2 = newInstance2;
                }
                l5.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.f7363a[i6] + " is present but null: " + obj2);
        }
    }

    public final void t(Object obj, Object obj2, int i6) {
        int[] iArr = this.f7363a;
        int i9 = iArr[i6];
        if (p(obj2, i9, i6)) {
            long L9 = (long) (L(i6) & 1048575);
            Unsafe unsafe = f7362o;
            Object object = unsafe.getObject(obj2, L9);
            if (object != null) {
                U l5 = l(i6);
                if (!p(obj, i9, i6)) {
                    if (!o(object)) {
                        unsafe.putObject(obj, L9, object);
                    } else {
                        C0296u newInstance = l5.newInstance();
                        l5.a(newInstance, object);
                        unsafe.putObject(obj, L9, newInstance);
                    }
                    H(obj, i9, i6);
                    return;
                }
                Object object2 = unsafe.getObject(obj, L9);
                if (!o(object2)) {
                    C0296u newInstance2 = l5.newInstance();
                    l5.a(newInstance2, object2);
                    unsafe.putObject(obj, L9, newInstance2);
                    object2 = newInstance2;
                }
                l5.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2);
        }
    }

    public final Object u(int i6, Object obj) {
        U l5 = l(i6);
        long L9 = (long) (L(i6) & 1048575);
        if (!m(i6, obj)) {
            return l5.newInstance();
        }
        Object object = f7362o.getObject(obj, L9);
        if (o(object)) {
            return object;
        }
        C0296u newInstance = l5.newInstance();
        if (object != null) {
            l5.a(newInstance, object);
        }
        return newInstance;
    }

    public final Object v(Object obj, int i6, int i9) {
        U l5 = l(i9);
        if (!p(obj, i6, i9)) {
            return l5.newInstance();
        }
        Object object = f7362o.getObject(obj, (long) (L(i9) & 1048575));
        if (o(object)) {
            return object;
        }
        C0296u newInstance = l5.newInstance();
        if (object != null) {
            l5.a(newInstance, object);
        }
        return newInstance;
    }
}
