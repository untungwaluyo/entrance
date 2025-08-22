package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;

public final class fd {

    /* renamed from: a  reason: collision with root package name */
    static final Type[] f11258a = new Type[0];

    /* renamed from: c  reason: collision with root package name */
    private static /* synthetic */ boolean f11259c = true;

    public static final class a implements Serializable, ParameterizedType {

        /* renamed from: a  reason: collision with root package name */
        public static int f11260a;

        /* renamed from: e  reason: collision with root package name */
        public static int f11261e;

        /* renamed from: b  reason: collision with root package name */
        private final Type[] f11262b;

        /* renamed from: c  reason: collision with root package name */
        private final Type f11263c;

        /* renamed from: d  reason: collision with root package name */
        private final Type f11264d;

        public a(Type type, Type type2, Type... typeArr) {
            Type type3;
            boolean z9;
            Objects.requireNonNull(type2);
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z10 = true;
                if (Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (type == null && !z9) {
                    z10 = false;
                }
                fc.b(z10);
            }
            if (type == null) {
                type3 = null;
            } else {
                type3 = fd.a(type);
            }
            this.f11263c = type3;
            this.f11264d = fd.a(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f11262b = typeArr2;
            int length = typeArr2.length;
            for (int i6 = 0; i6 < length; i6++) {
                Objects.requireNonNull(this.f11262b[i6]);
                fd.e(this.f11262b[i6]);
                Type[] typeArr3 = this.f11262b;
                typeArr3[i6] = fd.a(typeArr3[i6]);
            }
        }

        public static int a() {
            int i6 = f11261e;
            int i9 = i6 % 6344724;
            f11261e = i6 + 1;
            if (i9 != 0) {
                return f11260a;
            }
            int h5 = h.h();
            f11260a = h5;
            return h5;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType) || !fd.a(this, (ParameterizedType) obj)) {
                return false;
            }
            return true;
        }

        public final Type[] getActualTypeArguments() {
            return (Type[]) this.f11262b.clone();
        }

        public final Type getOwnerType() {
            return this.f11263c;
        }

        public final Type getRawType() {
            return this.f11264d;
        }

        public final int hashCode() {
            int i6;
            int hashCode = Arrays.hashCode(this.f11262b) ^ this.f11264d.hashCode();
            Type type = this.f11263c;
            if (type != null) {
                i6 = type.hashCode();
            } else {
                i6 = 0;
            }
            return hashCode ^ i6;
        }

        public final String toString() {
            int length = this.f11262b.length;
            if (length == 0) {
                return fd.d(this.f11264d);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(fd.d(this.f11264d));
            sb.append("<");
            sb.append(fd.d(this.f11262b[0]));
            for (int i6 = 1; i6 < length; i6++) {
                sb.append(", ");
                sb.append(fd.d(this.f11262b[i6]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    public static final class b implements Serializable, GenericArrayType {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: a  reason: collision with root package name */
        private static int f11265a = 0;

        /* renamed from: c  reason: collision with root package name */
        private static int[] f11266c = {-1695035271, -1218161222, 1376060876, 296743493, -523674302, -555602465, -1727208708, 284208275, 1169079598, 599895803, 325124437, -1679843326, 360939420, -2046220046, -1440889460, -1677603728, 777880300, 552072254};

        /* renamed from: d  reason: collision with root package name */
        private static int f11267d = 1;

        /* renamed from: e  reason: collision with root package name */
        private final Type f11268e;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(int r6, int r7, byte r8) {
            /*
                byte[] r0 = $$c
                int r7 = r7 * 2
                int r7 = r7 + 4
                int r8 = r8 * 4
                int r1 = r8 + 1
                int r6 = r6 * 2
                int r6 = 110 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L_0x0018
                r6 = r8
                r3 = r0
                r4 = 0
                r0 = r7
                goto L_0x002c
            L_0x0018:
                r3 = 0
            L_0x0019:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L_0x0026
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L_0x0026:
                byte r3 = r0[r7]
                r5 = r0
                r0 = r7
                r7 = r3
                r3 = r5
            L_0x002c:
                int r7 = -r7
                int r0 = r0 + 1
                int r6 = r6 + r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fd.b.$$e(int, int, byte):java.lang.String");
        }

        static {
            init$1();
            init$0();
        }

        public b(Type type) {
            Objects.requireNonNull(type);
            this.f11268e = fd.a(type);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:36:0x0445, code lost:
            if (r0.contains(((java.lang.reflect.Field) r3).get((java.lang.Object) null)) != false) goto L_0x0447;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x051f, code lost:
            if (android.os.Build.VERSION.SDK_INT > 33) goto L_0x0521;
         */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x0755  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0759  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] a(android.content.Context r27, int r28, int r29, int r30) {
            /*
                r0 = r27
                r1 = r28
                r2 = r30
                r3 = 3
                r4 = 4
                r7 = 18
                r8 = -19
                r9 = 0
                r11 = 1
                java.lang.String r12 = ""
                int r13 = f11265a
                r14 = r13 | 47
                int r14 = r14 << r11
                r15 = r13 ^ 47
                int r14 = r14 - r15
                int r15 = r14 % 128
                f11267d = r15
                r15 = 2
                int r14 = r14 % r15
                r10 = 0
                if (r14 == 0) goto L_0x087c
                if (r0 != 0) goto L_0x00bc
                java.lang.Object[] r0 = new java.lang.Object[r4]
                int[] r4 = new int[r11]
                r0[r9] = r4
                int[] r4 = new int[r11]
                r0[r15] = r4
                int[] r5 = new int[r11]
                r0[r3] = r5
                int[] r5 = (int[]) r5
                r5[r9] = r1
                int[] r4 = (int[]) r4
                r4[r9] = r1
                r0[r11] = r10
                int r3 = ~r1
                r4 = -1305923635(0xffffffffb2292fcd, float:-9.847963E-9)
                r5 = r4 | r3
                int r5 = ~r5
                r6 = -47165092(0xfffffffffd30515c, float:-1.464791E37)
                r7 = r6 | r1
                int r7 = ~r7
                r5 = r5 | r7
                r7 = 47165091(0x2cfaea3, float:3.0516153E-37)
                r8 = r3 | r7
                int r8 = ~r8
                r5 = r5 | r8
                int r5 = r5 * 959
                r8 = 1762427702(0x690c8336, float:1.0616828E25)
                int r5 = r5 + r8
                r3 = r3 | r6
                int r3 = ~r3
                r4 = r4 | r1
                int r4 = ~r4
                r3 = r3 | r4
                r1 = r1 | r7
                int r1 = ~r1
                r1 = r1 | r3
                int r1 = r1 * 959
                int r1 = r1 + r5
                int r3 = com.facetec.sdk.rf.a()
                int r4 = r1 * -51
                int r5 = r2 * 53
                int r5 = r5 + r4
                int r4 = ~r3
                r6 = r4 ^ r1
                r7 = r4 & r1
                r6 = r6 | r7
                r7 = r6 ^ r2
                r6 = r6 & r2
                r6 = r6 | r7
                int r6 = ~r6
                int r6 = r6 * 52
                int r6 = r6 + r5
                int r5 = ~r2
                r7 = r5 ^ r4
                r4 = r4 & r5
                r4 = r4 | r7
                int r4 = ~r4
                r7 = r5 ^ r1
                r5 = r5 & r1
                r5 = r5 | r7
                int r5 = ~r5
                r7 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r7
                int r3 = ~r3
                r5 = r3 ^ r1
                r7 = r3 & r1
                r5 = r5 | r7
                int r5 = ~r5
                r7 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r7
                int r4 = r4 * -52
                int r4 = r4 + r6
                int r5 = ~r1
                r6 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r6
                int r3 = ~r3
                int r1 = ~r1
                r1 = r1 | r2
                int r1 = ~r1
                r2 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r2
                int r1 = r1 * 52
                r2 = r4 & r1
                r1 = r1 | r4
                int r2 = r2 + r1
                int r1 = r2 << 13
                r1 = r1 ^ r2
                int r2 = r1 >>> 17
                r1 = r1 ^ r2
                int r2 = r1 << 5
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = r0[r9]
                int[] r2 = (int[]) r2
                r2[r9] = r1
                return r0
            L_0x00bc:
                r14 = r13 & 107(0x6b, float:1.5E-43)
                r13 = r13 | 107(0x6b, float:1.5E-43)
                int r14 = r14 + r13
                int r14 = r14 % 128
                f11267d = r14
                r13 = 12
                int[] r13 = new int[r13]     // Catch:{ all -> 0x0873 }
                r13 = {-979324552, 87038367, 940161633, 1596562452, -173408823, 30622436, -1262761353, -127299701, -227667535, -1600192976, 207424430, 470138942} // fill-array     // Catch:{ all -> 0x0873 }
                r14 = 48
                int r3 = android.text.TextUtils.indexOf(r12, r14, r9)     // Catch:{ all -> 0x0873 }
                int r14 = com.facetec.sdk.qc.AnonymousClass9.a()     // Catch:{ all -> 0x0873 }
                int r4 = r3 * 784
                int r4 = r4 + -18768
                r15 = r4 | 19575(0x4c77, float:2.743E-41)
                int r15 = r15 << r11
                r4 = r4 ^ 19575(0x4c77, float:2.743E-41)
                int r15 = r15 - r4
                int r4 = ~r3     // Catch:{ all -> 0x0873 }
                int r5 = ~r14     // Catch:{ all -> 0x0873 }
                r4 = r4 | r5
                r4 = r4 | 24
                int r4 = ~r4     // Catch:{ all -> 0x0873 }
                int r4 = r4 * -783
                int r4 = ~r4     // Catch:{ all -> 0x0873 }
                int r15 = r15 - r4
                int r15 = r15 - r11
                int r3 = ~r3     // Catch:{ all -> 0x0873 }
                int r4 = ~r14     // Catch:{ all -> 0x0873 }
                r4 = r4 | 24
                int r4 = ~r4     // Catch:{ all -> 0x0873 }
                r5 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = r3 * 783
                int r3 = r3 + r15
                java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch:{ all -> 0x0873 }
                b(r13, r3, r4)     // Catch:{ all -> 0x0873 }
                r3 = r4[r9]     // Catch:{ all -> 0x0873 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0873 }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0873 }
                r4 = 10
                int[] r4 = new int[r4]     // Catch:{ all -> 0x0873 }
                r4 = {1607015558, 877196266, 424405346, -778446498, 1944012510, 251711088, 113486307, -1439562301, 1979500409, -190547267} // fill-array     // Catch:{ all -> 0x0873 }
                float r5 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0873 }
                r13 = 0
                int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
                int r14 = com.facetec.sdk.qo.a()     // Catch:{ all -> 0x0873 }
                int r15 = r5 * -1965
                int r15 = r15 + 17712
                r17 = r5 ^ -19
                r18 = r5 & -19
                r6 = r17 | r18
                int r6 = r6 * 983
                int r6 = r6 + r15
                int r15 = ~r5     // Catch:{ all -> 0x0873 }
                int r14 = ~r14     // Catch:{ all -> 0x0873 }
                r17 = r8 ^ r14
                r18 = r8 & r14
                r8 = r17 | r18
                int r8 = ~r8     // Catch:{ all -> 0x0873 }
                r17 = r15 ^ r8
                r8 = r8 & r15
                r8 = r17 | r8
                int r8 = r8 * -983
                int r8 = r8 + r6
                int r5 = ~r5     // Catch:{ all -> 0x0873 }
                r6 = r5 ^ r14
                r5 = r5 & r14
                r5 = r5 | r6
                int r5 = ~r5     // Catch:{ all -> 0x0873 }
                r6 = r15 ^ 18
                r14 = r15 & 18
                r6 = r6 | r14
                int r6 = ~r6     // Catch:{ all -> 0x0873 }
                r14 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r14
                int r5 = r5 * 983
                int r5 = r5 + r8
                java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x0873 }
                b(r4, r5, r6)     // Catch:{ all -> 0x0873 }
                r4 = r6[r9]     // Catch:{ all -> 0x0873 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0873 }
                java.lang.reflect.Method r3 = r3.getMethod(r4, r10)     // Catch:{ all -> 0x0873 }
                java.lang.Object r0 = r3.invoke(r0, r10)     // Catch:{ all -> 0x0873 }
                int[] r3 = new int[r7]
                r3 = {-979324552, 87038367, 940161633, 1596562452, -173408823, 30622436, -1262761353, -127299701, 2122978332, 198976144, 424405346, -778446498, 1944012510, 251711088, 113486307, -1439562301, 1979500409, -190547267} // fill-array
                float r4 = android.media.AudioTrack.getMaxVolume()
                r5 = 2034479327(0x7943b0df, float:6.350533E34)
                r6 = 638416190(0x260d753e, float:4.9078095E-16)
                int r4 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
                int r4 = -r4
                int r4 = -r4
                r7 = 33
                r8 = r4 | 33
                int r8 = r8 << r11
                r4 = r4 ^ r7
                int r8 = r8 - r4
                java.lang.Object[] r4 = new java.lang.Object[r11]
                b(r3, r8, r4)
                r3 = r4[r9]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Class r3 = java.lang.Class.forName(r3)
                r4 = 829662458(0x3173a4fa, float:3.5454932E-9)
                r7 = 462800211(0x1b95c553, float:2.47775E-22)
                int[] r4 = new int[]{r5, r6, r4, r7}
                float r5 = android.view.ViewConfiguration.getScrollFriction()
                int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
                int r5 = -r5
                int r6 = com.facetec.sdk.dy.e.c()
                int r7 = r5 * 758
                r8 = r7 | -4536(0xffffffffffffee48, float:NaN)
                int r8 = r8 << r11
                r7 = r7 ^ -4536(0xffffffffffffee48, float:NaN)
                int r8 = r8 - r7
                int r7 = ~r6
                r14 = r5 ^ r7
                r7 = r7 & r5
                r7 = r7 | r14
                int r7 = r7 * -757
                int r7 = -r7
                int r7 = -r7
                r14 = r8 | r7
                int r14 = r14 << r11
                r7 = r7 ^ r8
                int r14 = r14 - r7
                r7 = -7
                r8 = r7 ^ r5
                r15 = r7 & r5
                r8 = r8 | r15
                r15 = r8 ^ r6
                r8 = r8 & r6
                r8 = r8 | r15
                int r8 = ~r8
                int r8 = r8 * 1514
                int r8 = r8 + r14
                int r14 = ~r5
                r15 = r14 ^ -7
                r14 = r14 & r7
                r14 = r14 | r15
                int r14 = ~r14
                int r15 = ~r6
                r16 = r7 ^ r15
                r7 = r7 & r15
                r7 = r16 | r7
                int r7 = ~r7
                r7 = r7 | r14
                r5 = r5 | 6
                r5 = r5 | r6
                int r5 = ~r5
                r5 = r5 | r7
                int r5 = r5 * 757
                int r5 = -r5
                int r5 = -r5
                r6 = r8 & r5
                r5 = r5 | r8
                int r6 = r6 + r5
                java.lang.Object[] r5 = new java.lang.Object[r11]
                b(r4, r6, r5)
                r4 = r5[r9]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.reflect.Field r3 = r3.getField(r4)
                int r0 = r3.getInt(r0)
                r3 = 2
                r0 = r0 & r3
                if (r0 == 0) goto L_0x02d3
                int r0 = f11267d
                r3 = -19
                int r0 = r0 - r3
                int r0 = r0 % 128
                f11265a = r0
                r0 = r1 & 1
                int r0 = ~r0
                r3 = r1 | 1
                r0 = r0 & r3
                r3 = 4
                java.lang.Object[] r4 = new java.lang.Object[r3]
                int[] r3 = new int[r11]
                r4[r9] = r3
                int[] r3 = new int[r11]
                r5 = 2
                r4[r5] = r3
                int[] r5 = new int[r11]
                r6 = 3
                r4[r6] = r5
                int[] r5 = (int[]) r5
                r5[r9] = r1
                int[] r3 = (int[]) r3
                r3[r9] = r0
                r4[r11] = r10
                int r0 = ~r1
                r3 = -285737217(0xffffffffeef7feff, float:-3.8375534E28)
                r3 = r3 | r0
                int r3 = ~r3
                r5 = 395848960(0x17982d00, float:9.834129E-25)
                r5 = r5 | r1
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 520
                r5 = 1487646253(0x58abae2d, float:1.51011654E15)
                int r3 = r3 + r5
                r5 = -395848961(0xffffffffe867d2ff, float:-4.3790354E24)
                r5 = r5 | r0
                int r5 = ~r5
                r6 = 957239765(0x390e51d5, float:1.357266E-4)
                r6 = r6 | r1
                int r6 = ~r6
                r5 = r5 | r6
                int r5 = r5 * -1040
                int r5 = r5 + r3
                r3 = -957239766(0xffffffffc6f1ae2a, float:-30935.082)
                r0 = r0 | r3
                int r0 = ~r0
                r3 = 110111744(0x6902c00, float:5.423143E-35)
                r0 = r0 | r3
                r0 = r0 | r6
                int r0 = r0 * 520
                int r0 = r0 + r5
                int r3 = com.facetec.sdk.nq.c.c()
                int r5 = r0 * -978
                int r5 = ~r5
                int r5 = 15679 - r5
                int r0 = ~r0
                int r6 = ~r3
                r7 = r0 ^ r6
                r8 = r0 & r6
                r7 = r7 | r8
                int r7 = ~r7
                int r7 = r7 * 979
                int r7 = -r7
                int r7 = -r7
                r8 = r5 & r7
                r5 = r5 | r7
                int r8 = r8 + r5
                r5 = r3 ^ 16
                r7 = r3 & 16
                r5 = r5 | r7
                int r5 = r5 * -979
                int r5 = r5 + r8
                r0 = r0 | r3
                int r0 = ~r0
                r3 = r6 ^ 16
                r6 = r6 & 16
                r3 = r3 | r6
                int r3 = ~r3
                r0 = r0 | r3
                int r0 = r0 * 979
                r3 = r5 | r0
                int r3 = r3 << r11
                r0 = r0 ^ r5
                int r3 = r3 - r0
                int r0 = com.facetec.sdk.dy.e.c()
                int r5 = r3 * -575
                int r6 = r2 * -575
                int r6 = -r6
                int r6 = -r6
                r7 = r5 ^ r6
                r5 = r5 & r6
                int r5 = r5 << r11
                int r7 = r7 + r5
                int r5 = ~r3
                int r6 = ~r2
                r8 = r5 ^ r6
                r14 = r5 & r6
                r8 = r8 | r14
                int r8 = ~r8
                r14 = r6 ^ r0
                r15 = r6 & r0
                r14 = r14 | r15
                int r14 = ~r14
                r8 = r8 | r14
                int r8 = r8 * 576
                r14 = r7 & r8
                r7 = r7 | r8
                int r14 = r14 + r7
                int r7 = ~r3
                r8 = r7 ^ r2
                r7 = r7 & r2
                r7 = r7 | r8
                int r7 = ~r7
                int r0 = ~r0
                r8 = r6 ^ r0
                r0 = r0 & r6
                r0 = r0 | r8
                r8 = r0 ^ r3
                r0 = r0 & r3
                r0 = r0 | r8
                int r0 = ~r0
                r3 = r7 ^ r0
                r0 = r0 & r7
                r0 = r0 | r3
                int r0 = r0 * 576
                r3 = r14 | r0
                int r3 = r3 << r11
                r0 = r0 ^ r14
                int r3 = r3 - r0
                r0 = r5 ^ r6
                r5 = r5 & r6
                r0 = r0 | r5
                int r0 = ~r0
                int r0 = r0 * 576
                r5 = r3 & r0
                r0 = r0 | r3
                int r5 = r5 + r0
                int r0 = r5 << 13
                r3 = r5 & r0
                int r3 = ~r3
                r0 = r0 | r5
                r0 = r0 & r3
                int r3 = r0 >>> 17
                int r5 = ~r3
                r5 = r5 & r0
                int r0 = ~r0
                r0 = r0 & r3
                r0 = r0 | r5
                int r3 = r0 << 5
                r0 = r0 ^ r3
                r3 = r4[r9]
                int[] r3 = (int[]) r3
                r3[r9] = r0
            L_0x02d1:
                r3 = 2
                goto L_0x033b
            L_0x02d3:
                int r0 = f11267d
                int r0 = r0 + 55
                int r0 = r0 % 128
                f11265a = r0
                r3 = 4
                java.lang.Object[] r4 = new java.lang.Object[r3]
                int[] r0 = new int[r11]
                r4[r9] = r0
                int[] r0 = new int[r11]
                r3 = 2
                r4[r3] = r0
                int[] r3 = new int[r11]
                r5 = 3
                r4[r5] = r3
                int[] r3 = (int[]) r3
                r3[r9] = r1
                int[] r0 = (int[]) r0
                r0[r9] = r1
                r4[r11] = r10
                int r0 = android.os.Process.myTid()
                r3 = 1285517245(0x4c9f6fbd, float:8.3590632E7)
                r5 = r3 | r0
                int r5 = ~r5
                r6 = 67571480(0x4070f18, float:1.5876104E-36)
                r5 = r5 | r6
                int r5 = r5 * -756
                r6 = -290908271(0xffffffffeea91791, float:-2.6165728E28)
                int r5 = r5 + r6
                int r0 = ~r0
                r0 = r0 | r3
                int r0 = r0 * 756
                int r0 = r0 + r5
                r3 = r2 & r0
                r0 = r0 | r2
                int r3 = r3 + r0
                int r0 = r3 << 13
                r5 = r3 & r0
                int r5 = ~r5
                r0 = r0 | r3
                r0 = r0 & r5
                int r3 = r0 >>> 17
                int r5 = ~r3
                r5 = r5 & r0
                int r0 = ~r0
                r0 = r0 & r3
                r0 = r0 | r5
                int r3 = r0 << 5
                int r5 = ~r3
                r5 = r5 & r0
                int r0 = ~r0
                r0 = r0 & r3
                r0 = r0 | r5
                r3 = r4[r9]
                int[] r3 = (int[]) r3
                r3[r9] = r0
                int r0 = f11267d
                r3 = r0 | 39
                int r3 = r3 << r11
                r0 = r0 ^ 39
                int r3 = r3 - r0
                int r3 = r3 % 128
                f11265a = r3
                goto L_0x02d1
            L_0x033b:
                r0 = r4[r3]
                int[] r0 = (int[]) r0
                r0 = r0[r9]
                if (r0 == r1) goto L_0x0355
                int r0 = f11267d
                r1 = r0 | 115(0x73, float:1.61E-43)
                int r1 = r1 << r11
                r0 = r0 ^ 115(0x73, float:1.61E-43)
                int r1 = r1 - r0
                int r0 = r1 % 128
                f11265a = r0
                r2 = 2
                int r1 = r1 % r2
                if (r1 != 0) goto L_0x0354
                return r4
            L_0x0354:
                throw r10
            L_0x0355:
                r0 = 1918958650(0x7260fc3a, float:4.4562922E30)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x039b }
                if (r0 != 0) goto L_0x039e
                int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x039b }
                int r0 = r0 >> 16
                int r20 = r0 + 24
                int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x039b }
                int r0 = r0 >> 16
                char r0 = (char) r0     // Catch:{ all -> 0x039b }
                r3 = 48
                int r4 = android.text.TextUtils.indexOf(r12, r3, r9)     // Catch:{ all -> 0x039b }
                int r3 = 1417 - r4
                int r4 = $$b     // Catch:{ all -> 0x039b }
                r5 = 2
                int r4 = r4 - r5
                byte r4 = (byte) r4     // Catch:{ all -> 0x039b }
                int r5 = r4 + -1
                byte r5 = (byte) r5     // Catch:{ all -> 0x039b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x039b }
                java.lang.Object[] r7 = new java.lang.Object[r11]     // Catch:{ all -> 0x039b }
                f(r4, r5, r6, r7)     // Catch:{ all -> 0x039b }
                r4 = r7[r9]     // Catch:{ all -> 0x039b }
                r25 = r4
                java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x039b }
                java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch:{ all -> 0x039b }
                r23 = -1560561644(0xffffffffa2fbb814, float:-6.8228587E-18)
                r24 = 0
                r21 = r0
                r22 = r3
                r26 = r4
                java.lang.Object r0 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x039b }
                goto L_0x039e
            L_0x039b:
                r0 = move-exception
                goto L_0x086b
            L_0x039e:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x039b }
                java.lang.Object r0 = r0.invoke(r10, r10)     // Catch:{ all -> 0x039b }
                java.util.Set r0 = (java.util.Set) r0     // Catch:{ all -> 0x039b }
                r3 = 1580732257(0x5e380f61, float:3.31573152E18)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                r4 = 0
                if (r3 != 0) goto L_0x03e6
                int r3 = android.view.View.MeasureSpec.getSize(r9)
                int r20 = 24 - r3
                int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)
                char r3 = (char) r3
                long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
                r23 = -1901900977(0xffffffff8ea34b4f, float:-4.0255122E-30)
                r24 = 0
                int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                int r6 = r8 + 1418
                int r7 = $$b
                byte r7 = (byte) r7
                r8 = 3
                int r14 = r7 + -3
                byte r8 = (byte) r14
                byte r14 = (byte) r8
                java.lang.Object[] r15 = new java.lang.Object[r11]
                f(r7, r8, r14, r15)
                r7 = r15[r9]
                r25 = r7
                java.lang.String r25 = (java.lang.String) r25
                r26 = 0
                r21 = r3
                r22 = r6
                java.lang.Object r3 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)
            L_0x03e6:
                java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                java.lang.Object r3 = r3.get(r10)
                boolean r3 = r0.contains(r3)
                if (r3 != 0) goto L_0x0447
                int r3 = f11265a
                int r3 = r3 + 113
                int r3 = r3 % 128
                f11267d = r3
                r3 = 1577961694(0x5e0dc8de, float:2.55416496E18)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                if (r3 != 0) goto L_0x043b
                long r6 = android.os.SystemClock.uptimeMillis()
                r23 = -1902736144(0xffffffff8e968cf0, float:-3.7113573E-30)
                r24 = 0
                int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                int r20 = r3 + 23
                long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                int r3 = r3 + -1
                char r3 = (char) r3
                int r6 = android.view.View.getDefaultSize(r9, r9)
                int r6 = r6 + 1418
                int r7 = $$b
                r8 = 3
                int r7 = r7 - r8
                byte r7 = (byte) r7
                byte r8 = (byte) r7
                byte r14 = (byte) r8
                java.lang.Object[] r15 = new java.lang.Object[r11]
                f(r7, r8, r14, r15)
                r7 = r15[r9]
                r25 = r7
                java.lang.String r25 = (java.lang.String) r25
                r26 = 0
                r21 = r3
                r22 = r6
                java.lang.Object r3 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)
            L_0x043b:
                java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                java.lang.Object r3 = r3.get(r10)
                boolean r0 = r0.contains(r3)
                if (r0 == 0) goto L_0x04fd
            L_0x0447:
                int r0 = android.os.Build.VERSION.SDK_INT
                r3 = 30
                if (r0 != r3) goto L_0x04fd
                com.facetec.sdk.qc.AnonymousClass1.c()
                r3 = 4
                java.lang.Object[] r0 = new java.lang.Object[r3]
                int[] r3 = new int[r11]
                r0[r9] = r3
                int[] r3 = new int[r11]
                r4 = 2
                r0[r4] = r3
                int[] r4 = new int[r11]
                r5 = 3
                r0[r5] = r4
                int[] r4 = (int[]) r4
                r4[r9] = r1
                int[] r3 = (int[]) r3
                r3[r9] = r1
                r0[r11] = r10
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                long r3 = r1.getId()
                int r1 = (int) r3
                int r3 = ~r1
                r4 = 1072070325(0x3fe67eb5, float:1.8007418)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 281018400(0x10c00020, float:7.573084E-29)
                r4 = r4 | r5
                int r4 = r4 * 220
                r5 = -698452255(0xffffffffd65e76e1, float:-6.1150541E13)
                int r4 = r4 + r5
                r5 = 1071658528(0x3fe03620, float:1.7516518)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 281430197(0x10c648b5, float:7.820925E-29)
                r3 = r3 | r5
                int r3 = r3 * -440
                int r3 = r3 + r4
                r4 = 1072070325(0x3fe67eb5, float:1.8007418)
                r1 = r1 | r4
                int r1 = r1 * 220
                int r1 = r1 + r3
                int r3 = com.facetec.sdk.dy.e.c()
                int r4 = r1 * -515
                int r5 = r2 * 517
                int r5 = r5 + r4
                int r4 = ~r2
                r6 = r4 ^ r3
                r7 = r4 & r3
                r6 = r6 | r7
                int r6 = ~r6
                int r7 = ~r3
                r7 = r7 | r1
                int r7 = ~r7
                r8 = r6 ^ r7
                r6 = r6 & r7
                r6 = r6 | r8
                int r7 = ~r3
                r8 = r7 ^ r2
                r10 = r7 & r2
                r8 = r8 | r10
                int r10 = ~r8
                r12 = r6 ^ r10
                r6 = r6 & r10
                r6 = r6 | r12
                int r6 = r6 * -516
                int r6 = r6 + r5
                int r5 = ~r1
                r4 = r4 | r5
                r5 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = ~r3
                int r1 = ~r1
                r4 = r1 ^ r7
                r5 = r1 & r7
                r4 = r4 | r5
                r4 = r4 | r2
                int r4 = ~r4
                r5 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = r3 * 516
                int r3 = r3 + r6
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                int r1 = ~r1
                int r2 = ~r8
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                int r1 = r1 * 516
                int r1 = -r1
                int r1 = -r1
                r2 = r3 ^ r1
                r1 = r1 & r3
                int r1 = r1 << r11
                int r2 = r2 + r1
                int r1 = r2 << 13
                r1 = r1 ^ r2
                int r2 = r1 >>> 17
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                int r2 = r1 << 5
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                r2 = r0[r9]
                int[] r2 = (int[]) r2
                r2[r9] = r1
                return r0
            L_0x04fd:
                r0 = r29 & 32
                if (r0 != 0) goto L_0x0811
                int r0 = f11267d
                r3 = r0 | 95
                int r3 = r3 << r11
                r0 = r0 ^ 95
                int r3 = r3 - r0
                int r0 = r3 % 128
                f11265a = r0
                r6 = 2
                int r3 = r3 % r6
                if (r3 == 0) goto L_0x051b
                int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0518 }
                r3 = 86
                if (r0 <= r3) goto L_0x0650
                goto L_0x0521
            L_0x0518:
                goto L_0x0645
            L_0x051b:
                int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0518 }
                r3 = 33
                if (r0 <= r3) goto L_0x0650
            L_0x0521:
                r0 = 14
                int[] r0 = new int[r0]     // Catch:{ Exception -> 0x0518 }
                r0 = {-1506134155, -1821131441, -581416453, -891887308, 1306611595, 1920040105, -1106993231, 120534395, 564909276, -234495391, 1950001613, -1622093921, 209806321, 158210511} // fill-array     // Catch:{ Exception -> 0x0518 }
                int r3 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ Exception -> 0x0518 }
                int r3 = ~r3     // Catch:{ Exception -> 0x0518 }
                r6 = 16777243(0x100001b, float:2.3509963E-38)
                int r6 = r6 - r3
                java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x0518 }
                b(r0, r6, r3)     // Catch:{ Exception -> 0x0518 }
                r0 = r3[r9]     // Catch:{ Exception -> 0x0518 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0518 }
                java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ all -> 0x0588 }
                r3[r9] = r0     // Catch:{ all -> 0x0588 }
                r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0588 }
                if (r0 != 0) goto L_0x058b
                int r0 = android.widget.ExpandableListView.getPackedPositionType(r4)     // Catch:{ all -> 0x0588 }
                int r16 = 23 - r0
                long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0588 }
                int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                int r0 = r0 + 24219
                char r0 = (char) r0     // Catch:{ all -> 0x0588 }
                int r4 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0588 }
                int r4 = r4 >> 16
                int r4 = 2019 - r4
                byte[] r5 = $$a     // Catch:{ all -> 0x0588 }
                int r5 = r5.length     // Catch:{ all -> 0x0588 }
                byte r5 = (byte) r5     // Catch:{ all -> 0x0588 }
                r6 = 4
                int r7 = r5 + -4
                byte r6 = (byte) r7     // Catch:{ all -> 0x0588 }
                byte r7 = (byte) r6     // Catch:{ all -> 0x0588 }
                java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x0588 }
                f(r5, r6, r7, r8)     // Catch:{ all -> 0x0588 }
                r5 = r8[r9]     // Catch:{ all -> 0x0588 }
                r21 = r5
                java.lang.String r21 = (java.lang.String) r21     // Catch:{ all -> 0x0588 }
                java.lang.Class[] r5 = new java.lang.Class[r11]     // Catch:{ all -> 0x0588 }
                java.lang.Class<java.lang.String> r6 = java.lang.String.class
                r5[r9] = r6     // Catch:{ all -> 0x0588 }
                r19 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r20 = 0
                r17 = r0
                r18 = r4
                r22 = r5
                java.lang.Object r0 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0588 }
                goto L_0x058b
            L_0x0588:
                r0 = move-exception
                goto L_0x0648
            L_0x058b:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0588 }
                java.lang.Object r0 = r0.invoke(r10, r3)     // Catch:{ all -> 0x0588 }
                java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0588 }
                long r3 = r0.longValue()     // Catch:{ all -> 0x0588 }
                r0 = 663386836(0x278a7ad4, float:3.8435865E-15)
                long r5 = (long) r0
                int r0 = java.lang.Thread.activeCount()     // Catch:{ Exception -> 0x0518 }
                r7 = 673(0x2a1, float:9.43E-43)
                long r7 = (long) r7     // Catch:{ Exception -> 0x0518 }
                long r7 = r7 * r5
                r12 = -1343(0xfffffffffffffac1, float:NaN)
                long r12 = (long) r12     // Catch:{ Exception -> 0x0518 }
                long r12 = r12 * r3
                long r12 = r12 + r7
                r7 = 672(0x2a0, float:9.42E-43)
                long r7 = (long) r7     // Catch:{ Exception -> 0x0518 }
                long r14 = (long) r0     // Catch:{ Exception -> 0x0518 }
                long r16 = r5 | r14
                r0 = -1
                long r9 = (long) r0     // Catch:{ Exception -> 0x0518 }
                long r16 = r16 ^ r9
                long r16 = r3 | r16
                long r16 = r16 * r7
                long r16 = r16 + r12
                r0 = -672(0xfffffffffffffd60, float:NaN)
                long r12 = (long) r0     // Catch:{ Exception -> 0x0518 }
                long r20 = r5 ^ r9
                long r22 = r14 ^ r9
                long r20 = r20 | r22
                long r20 = r20 ^ r9
                long r14 = r14 | r3
                long r14 = r14 ^ r9
                long r14 = r20 | r14
                long r12 = r12 * r14
                long r12 = r12 + r16
                long r3 = r3 ^ r9
                long r14 = r3 | r22
                long r14 = r14 ^ r9
                long r3 = r3 | r5
                long r3 = r3 ^ r9
                long r3 = r3 | r14
                long r7 = r7 * r3
                long r7 = r7 + r12
                r0 = -1407439476(0xffffffffac1c2d8c, float:-2.2194217E-12)
                long r3 = (long) r0     // Catch:{ Exception -> 0x0518 }
                long r7 = r7 + r3
                r0 = 32
                long r3 = r7 >> r0
                int r0 = (int) r3     // Catch:{ Exception -> 0x0518 }
                int r3 = ~r1     // Catch:{ Exception -> 0x0518 }
                r4 = -1080083619(0xffffffffbf9f3b5d, float:-1.2439991)
                r4 = r4 | r3
                int r4 = ~r4     // Catch:{ Exception -> 0x0518 }
                r5 = -1777657267(0xffffffff960b1a4d, float:-1.123663E-25)
                r4 = r4 | r5
                int r4 = r4 * -828
                r5 = 1754752898(0x68976782, float:5.719894E24)
                int r4 = r4 + r5
                r5 = -1080083619(0xffffffffbf9f3b5d, float:-1.2439991)
                r3 = r3 | r5
                r5 = -828(0xfffffffffffffcc4, float:NaN)
                r6 = 956038136(0x38fbfbf8, float:1.20155455E-4)
                int r3 = android.support.v4.media.session.h.k(r3, r5, r4, r6)     // Catch:{ Exception -> 0x0518 }
                r0 = r0 & r3
                int r3 = (int) r7     // Catch:{ Exception -> 0x0518 }
                java.util.Random r4 = new java.util.Random     // Catch:{ Exception -> 0x0518 }
                r4.<init>()     // Catch:{ Exception -> 0x0518 }
                r5 = 1242405315(0x4a0d99c3, float:2319984.8)
                int r4 = r4.nextInt(r5)     // Catch:{ Exception -> 0x0518 }
                int r5 = ~r4
                r6 = 1965865851(0x752cbb7b, float:2.1896426E32)
                r7 = r6 | r5
                int r7 = ~r7
                r8 = -528639442(0xffffffffe07d9a2e, float:-7.3095876E19)
                r9 = r8 | r4
                int r9 = ~r9
                r7 = r7 | r9
                int r7 = r7 * 217
                r9 = -1700580252(0xffffffff9aa33464, float:-6.749986E-23)
                int r7 = r7 + r9
                r4 = r4 | r6
                int r4 = ~r4
                r6 = 176309376(0xa824480, float:1.2544311E-32)
                r4 = r4 | r6
                int r4 = r4 * 217
                int r4 = r4 + r7
                r5 = r5 | r8
                int r5 = ~r5
                r6 = -1965865852(0xffffffff8ad34484, float:-2.0344334E-32)
                r5 = r5 | r6
                int r5 = r5 * 217
                int r5 = r5 + r4
                r3 = r3 & r5
                r0 = r0 | r3
                if (r0 != r11) goto L_0x0645
                int r0 = f11265a
                r3 = r0 | 25
                int r3 = r3 << r11
                r0 = r0 ^ 25
                int r3 = r3 - r0
                int r3 = r3 % 128
                f11267d = r3
                r0 = 1
                goto L_0x0753
            L_0x0645:
                r0 = 0
                goto L_0x0753
            L_0x0648:
                java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x0518 }
                if (r3 == 0) goto L_0x064f
                throw r3     // Catch:{ Exception -> 0x0518 }
            L_0x064f:
                throw r0     // Catch:{ Exception -> 0x0518 }
            L_0x0650:
                r0 = 8
                int[] r0 = new int[r0]     // Catch:{ Exception -> 0x0518 }
                r0 = {956410300, -1017633659, 564909276, -234495391, 1950001613, -1622093921, -865371568, -1821667623} // fill-array     // Catch:{ Exception -> 0x0518 }
                r3 = 48
                r6 = 0
                int r3 = android.text.TextUtils.lastIndexOf(r12, r3, r6, r6)     // Catch:{ Exception -> 0x0518 }
                int r3 = -r3
                int r3 = ~r3     // Catch:{ Exception -> 0x0518 }
                int r3 = 11 - r3
                java.lang.Object[] r7 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x0518 }
                b(r0, r3, r7)     // Catch:{ Exception -> 0x0518 }
                r0 = r7[r6]     // Catch:{ Exception -> 0x0518 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0518 }
                java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ all -> 0x06be }
                r3[r6] = r0     // Catch:{ all -> 0x06be }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x06be }
                if (r0 != 0) goto L_0x06c1
                double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r6)     // Catch:{ all -> 0x06be }
                r9 = 0
                int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                int r20 = r0 + 24
                float r0 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x06be }
                r6 = 52382(0xcc9e, float:7.3403E-41)
                int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                int r0 = r0 + r6
                char r0 = (char) r0     // Catch:{ all -> 0x06be }
                long r6 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x06be }
                int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                int r4 = r8 + 1922
                int r5 = $$b     // Catch:{ all -> 0x06be }
                r6 = 3
                int r5 = r5 - r6
                byte r5 = (byte) r5     // Catch:{ all -> 0x06be }
                byte r6 = (byte) r5     // Catch:{ all -> 0x06be }
                byte r7 = (byte) r6     // Catch:{ all -> 0x06be }
                java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x06be }
                f(r5, r6, r7, r8)     // Catch:{ all -> 0x06be }
                r5 = 0
                r6 = r8[r5]     // Catch:{ all -> 0x06be }
                r25 = r6
                java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x06be }
                java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ all -> 0x06be }
                java.lang.Class<java.lang.String> r7 = java.lang.String.class
                r6[r5] = r7     // Catch:{ all -> 0x06be }
                r23 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r24 = 0
                r21 = r0
                r22 = r4
                r26 = r6
                java.lang.Object r0 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x06be }
                goto L_0x06c1
            L_0x06be:
                r0 = move-exception
                goto L_0x074b
            L_0x06c1:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x06be }
                r4 = 0
                java.lang.Object r0 = r0.invoke(r4, r3)     // Catch:{ all -> 0x06be }
                r3 = -128704663(0xfffffffff8541f69, float:-1.7209438E34)
                r4 = -919791195(0xffffffffc92d19a5, float:-709018.3)
                int[] r3 = new int[]{r4, r3}     // Catch:{ Exception -> 0x0518 }
                int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x0518 }
                int r4 = r4 >> 16
                int r5 = r4 * -919
                r6 = r5 | -919(0xfffffffffffffc69, float:NaN)
                int r6 = r6 << r11
                r5 = r5 ^ -919(0xfffffffffffffc69, float:NaN)
                int r6 = r6 - r5
                int r5 = ~r4     // Catch:{ Exception -> 0x0518 }
                r7 = -2
                r8 = r5 | -2
                r9 = r8 ^ r1
                r8 = r8 & r1
                r8 = r8 | r9
                int r8 = ~r8     // Catch:{ Exception -> 0x0518 }
                int r9 = ~r1     // Catch:{ Exception -> 0x0518 }
                r10 = r7 ^ r9
                r12 = r7 & r9
                r7 = r10 | r12
                r10 = r7 ^ r4
                r7 = r7 & r4
                r7 = r7 | r10
                int r7 = ~r7     // Catch:{ Exception -> 0x0518 }
                r10 = r8 ^ r7
                r7 = r7 & r8
                r7 = r7 | r10
                int r7 = r7 * 920
                int r7 = ~r7     // Catch:{ Exception -> 0x0518 }
                int r6 = r6 - r7
                int r6 = r6 - r11
                int r7 = ~r4     // Catch:{ Exception -> 0x0518 }
                r8 = -2
                r10 = r7 ^ -2
                r12 = r7 & -2
                r8 = r10 | r12
                int r8 = ~r8     // Catch:{ Exception -> 0x0518 }
                r10 = r7 ^ r9
                r7 = r7 & r9
                r7 = r7 | r10
                int r7 = ~r7     // Catch:{ Exception -> 0x0518 }
                r9 = r8 ^ r7
                r7 = r7 & r8
                r7 = r7 | r9
                int r7 = r7 * 920
                r8 = r6 | r7
                int r8 = r8 << r11
                r6 = r6 ^ r7
                int r8 = r8 - r6
                r6 = -2
                r7 = r5 | -2
                int r6 = ~r1     // Catch:{ Exception -> 0x0518 }
                r9 = r7 ^ r6
                r6 = r6 & r7
                r6 = r6 | r9
                int r6 = ~r6     // Catch:{ Exception -> 0x0518 }
                r5 = r5 | r11
                r7 = r5 ^ r1
                r5 = r5 & r1
                r5 = r5 | r7
                int r5 = ~r5     // Catch:{ Exception -> 0x0518 }
                r7 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r7
                r6 = -2
                r7 = r6 ^ r4
                r4 = r4 & r6
                r4 = r4 | r7
                r6 = r4 ^ r1
                r4 = r4 & r1
                r4 = r4 | r6
                int r4 = ~r4     // Catch:{ Exception -> 0x0518 }
                r4 = r4 | r5
                int r4 = r4 * 920
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4     // Catch:{ Exception -> 0x0518 }
                int r8 = r8 - r4
                int r8 = r8 - r11
                java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x0518 }
                b(r3, r8, r4)     // Catch:{ Exception -> 0x0518 }
                r3 = 0
                r4 = r4[r3]     // Catch:{ Exception -> 0x0518 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0518 }
                boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x0518 }
                goto L_0x0753
            L_0x074b:
                java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x0518 }
                if (r3 == 0) goto L_0x0752
                throw r3     // Catch:{ Exception -> 0x0518 }
            L_0x0752:
                throw r0     // Catch:{ Exception -> 0x0518 }
            L_0x0753:
                if (r0 == r11) goto L_0x0759
                r3 = 4
                r4 = 0
                goto L_0x0813
            L_0x0759:
                int r0 = f11267d
                int r0 = r0 + 75
                int r0 = r0 % 128
                f11265a = r0
                r0 = r1 ^ 10
                r3 = 4
                java.lang.Object[] r3 = new java.lang.Object[r3]
                int[] r4 = new int[r11]
                r5 = 0
                r3[r5] = r4
                int[] r4 = new int[r11]
                r6 = 2
                r3[r6] = r4
                int[] r6 = new int[r11]
                r7 = 3
                r3[r7] = r6
                int[] r6 = (int[]) r6
                r6[r5] = r1
                int[] r4 = (int[]) r4
                r4[r5] = r0
                r4 = 0
                r3[r11] = r4
                int r0 = android.os.Process.myTid()
                int r4 = ~r0
                r5 = -13009163(0xffffffffff397ef5, float:-2.4656638E38)
                r5 = r5 | r4
                int r5 = ~r5
                r6 = 1272889675(0x4bdec14b, float:2.919695E7)
                r6 = r6 | r0
                int r6 = ~r6
                r5 = r5 | r6
                int r5 = r5 * 520
                r6 = -1218044195(0xffffffffb7661edd, float:-1.3716254E-5)
                int r5 = r5 + r6
                r6 = -1272889676(0xffffffffb4213eb4, float:-1.5017105E-7)
                r6 = r6 | r4
                int r6 = ~r6
                r7 = 80199050(0x4c7bd8a, float:4.695874E-36)
                r0 = r0 | r7
                int r0 = ~r0
                r6 = r6 | r0
                int r6 = r6 * -1040
                int r6 = r6 + r5
                r5 = -80199051(0xfffffffffb384275, float:-9.567305E35)
                r4 = r4 | r5
                int r4 = ~r4
                r5 = 1259880513(0x4b184041, float:9977921.0)
                r4 = r4 | r5
                r0 = r0 | r4
                int r0 = r0 * 520
                int r0 = r0 + r6
                int r4 = r0 * -375
                int r4 = r4 + -6000
                int r5 = ~r0
                r6 = -17
                r7 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r7
                int r5 = ~r5
                r7 = r1 ^ r5
                r5 = r5 & r1
                r5 = r5 | r7
                r7 = r0 ^ 16
                r8 = r0 & 16
                r7 = r7 | r8
                int r7 = ~r7
                r5 = r5 | r7
                int r5 = r5 * 376
                int r5 = -r5
                int r5 = -r5
                r8 = r4 | r5
                int r8 = r8 << r11
                r4 = r4 ^ r5
                int r8 = r8 - r4
                int r4 = ~r1
                r5 = r4 ^ 16
                r4 = r4 & 16
                r4 = r4 | r5
                int r4 = ~r4
                r5 = r4 ^ r7
                r4 = r4 & r7
                r4 = r4 | r5
                int r4 = r4 * -376
                r5 = r8 | r4
                int r5 = r5 << r11
                r4 = r4 ^ r8
                int r5 = r5 - r4
                r1 = r1 | r6
                int r1 = ~r1
                r4 = r0 ^ r1
                r0 = r0 & r1
                r0 = r0 | r4
                int r0 = r0 * 376
                r1 = r5 | r0
                int r1 = r1 << r11
                r0 = r0 ^ r5
                int r1 = r1 - r0
                r0 = r2 & r1
                r1 = r1 | r2
                int r0 = r0 + r1
                int r1 = r0 << 13
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r4 = 0
                r1 = r3[r4]
                int[] r1 = (int[]) r1
                r1[r4] = r0
                return r3
            L_0x0811:
                r4 = 0
                r3 = 4
            L_0x0813:
                java.lang.Object[] r0 = new java.lang.Object[r3]
                int[] r3 = new int[r11]
                r0[r4] = r3
                int[] r3 = new int[r11]
                r5 = 2
                r0[r5] = r3
                int[] r5 = new int[r11]
                r6 = 3
                r0[r6] = r5
                int[] r5 = (int[]) r5
                r5[r4] = r1
                int[] r3 = (int[]) r3
                r3[r4] = r1
                r1 = 0
                r0[r11] = r1
                int r1 = android.os.Process.myUid()
                int r3 = ~r1
                r4 = -818438100(0xffffffffcf37a02c, float:-3.08072755E9)
                r5 = r4 | r3
                int r5 = ~r5
                r6 = 534650626(0x1fde1f02, float:9.4071955E-20)
                r7 = r1 | r6
                int r7 = ~r7
                r5 = r5 | r7
                int r5 = r5 * 333
                r7 = 1341141061(0x4ff03045, float:8.0593905E9)
                int r5 = r5 + r7
                r1 = r1 | r4
                int r1 = ~r1
                r3 = r3 | r6
                int r3 = ~r3
                r1 = r1 | r3
                int r1 = r1 * 333
                int r1 = r1 + r5
                r3 = r2 & r1
                r1 = r1 | r2
                int r3 = r3 + r1
                int r1 = r3 << 13
                int r2 = ~r1
                r2 = r2 & r3
                int r3 = ~r3
                r1 = r1 & r3
                r1 = r1 | r2
                int r2 = r1 >>> 17
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                int r2 = r1 << 5
                r1 = r1 ^ r2
                r2 = 0
                r3 = r0[r2]
                int[] r3 = (int[]) r3
                r3[r2] = r1
                return r0
            L_0x086b:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x0872
                throw r1
            L_0x0872:
                throw r0
            L_0x0873:
                r0 = move-exception
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x087b
                throw r1
            L_0x087b:
                throw r0
            L_0x087c:
                r1 = r10
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fd.b.a(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void b(int[] iArr, int i6, Object[] objArr) {
            Class<Object> cls;
            int i9;
            int[] iArr2 = iArr;
            int i10 = 2;
            int i11 = 0;
            int i12 = 1;
            gz gzVar = new gz();
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr2.length * 2)];
            int[] iArr3 = f11266c;
            int i13 = -1061859755;
            if (iArr3 != null) {
                int length = iArr3.length;
                int[] iArr4 = new int[length];
                int i14 = 0;
                while (i14 < length) {
                    int i15 = $11 + 79;
                    $10 = i15 % 128;
                    if (i15 % i10 != 0) {
                        try {
                            Object[] objArr2 = new Object[1];
                            objArr2[i11] = Integer.valueOf(iArr3[i14]);
                            Object c9 = jf.c(i13);
                            if (c9 == null) {
                                byte b9 = (byte) 5;
                                byte b10 = (byte) (b9 - 5);
                                c9 = jf.c(23 - TextUtils.lastIndexOf("", '0', i11, i11), (char) (-1 - MotionEvent.axisFromString("")), 1177 - (ExpandableListView.getPackedPositionForChild(i11, i11) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(i11, i11) == 0 ? 0 : -1)), 271452795, false, $$e(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                            }
                            iArr4[i14] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                            i14 = 0;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(iArr3[i14])};
                        Object c10 = jf.c(-1061859755);
                        if (c10 == null) {
                            byte b11 = (byte) 5;
                            byte b12 = (byte) (b11 - 5);
                            c10 = jf.c((ViewConfiguration.getPressedStateDuration() >> 16) + 24, (char) ((Process.getThreadPriority(0) + 20) >> 6), 1178 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 271452795, false, $$e(b11, b12, (byte) b12), new Class[]{Integer.TYPE});
                        }
                        iArr4[i14] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                        i14++;
                    }
                    i10 = 2;
                    i11 = 0;
                    i13 = -1061859755;
                }
                iArr3 = iArr4;
            }
            int length2 = iArr3.length;
            int[] iArr5 = new int[length2];
            int[] iArr6 = f11266c;
            if (iArr6 != null) {
                int length3 = iArr6.length;
                int[] iArr7 = new int[length3];
                loop1:
                while (true) {
                    int i16 = 0;
                    while (i16 < length3) {
                        int i17 = $11 + 73;
                        $10 = i17 % 128;
                        if (i17 % 2 != 0) {
                            Object[] objArr4 = new Object[i12];
                            objArr4[0] = Integer.valueOf(iArr6[i16]);
                            Object c11 = jf.c(-1061859755);
                            if (c11 == null) {
                                byte b13 = (byte) 5;
                                i9 = length3;
                                byte b14 = (byte) (b13 - 5);
                                c11 = jf.c(24 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) View.resolveSizeAndState(0, 0, 0), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 1177, 271452795, false, $$e(b13, b14, (byte) b14), new Class[]{Integer.TYPE});
                            } else {
                                i9 = length3;
                            }
                            iArr7[i16] = ((Integer) ((Method) c11).invoke((Object) null, objArr4)).intValue();
                            length3 = i9;
                            i12 = 1;
                        } else {
                            int i18 = length3;
                            Object[] objArr5 = {Integer.valueOf(iArr6[i16])};
                            Object c12 = jf.c(-1061859755);
                            if (c12 == null) {
                                byte b15 = (byte) 5;
                                byte b16 = (byte) (b15 - 5);
                                c12 = jf.c(24 - View.getDefaultSize(0, 0), (char) TextUtils.getOffsetAfter("", 0), View.MeasureSpec.getMode(0) + 1178, 271452795, false, $$e(b15, b16, (byte) b16), new Class[]{Integer.TYPE});
                            }
                            iArr7[i16] = ((Integer) ((Method) c12).invoke((Object) null, objArr5)).intValue();
                            i16++;
                            length3 = i18;
                            i12 = 1;
                        }
                    }
                    break loop1;
                }
                iArr6 = iArr7;
            }
            System.arraycopy(iArr6, 0, iArr5, 0, length2);
            gzVar.f11767e = 0;
            while (true) {
                int i19 = gzVar.f11767e;
                if (i19 < iArr2.length) {
                    $10 = ($11 + 119) % 128;
                    int i20 = iArr2[i19];
                    int i21 = 16;
                    char c13 = (char) (i20 >> 16);
                    cArr[0] = c13;
                    char c14 = (char) i20;
                    cArr[1] = c14;
                    char c15 = (char) (iArr2[i19 + 1] >> 16);
                    cArr[2] = c15;
                    char c16 = (char) iArr2[i19 + 1];
                    cArr[3] = c16;
                    gzVar.f11765a = (c13 << 16) + c14;
                    gzVar.f11766d = (c15 << 16) + c16;
                    gz.c(iArr5);
                    int i22 = 0;
                    while (true) {
                        cls = Object.class;
                        if (i22 >= i21) {
                            break;
                        }
                        int i23 = gzVar.f11765a ^ iArr5[i22];
                        gzVar.f11765a = i23;
                        int b17 = gz.b(i23);
                        Object[] objArr6 = new Object[4];
                        objArr6[3] = gzVar;
                        objArr6[2] = gzVar;
                        objArr6[1] = Integer.valueOf(b17);
                        objArr6[0] = gzVar;
                        Object c17 = jf.c(1049675146);
                        if (c17 == null) {
                            byte b18 = (byte) 0;
                            byte b19 = (byte) b18;
                            c17 = jf.c(24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) TextUtils.indexOf("", "", 0), 546 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -301235804, false, $$e(b18, b19, (byte) b19), new Class[]{cls, Integer.TYPE, cls, cls});
                        }
                        int intValue = ((Integer) ((Method) c17).invoke((Object) null, objArr6)).intValue();
                        gzVar.f11765a = gzVar.f11766d;
                        gzVar.f11766d = intValue;
                        i22++;
                        i21 = 16;
                    }
                    int i24 = gzVar.f11765a;
                    int i25 = gzVar.f11766d;
                    gzVar.f11765a = i25;
                    gzVar.f11766d = i24;
                    int i26 = i24 ^ iArr5[16];
                    gzVar.f11766d = i26;
                    int i27 = i25 ^ iArr5[17];
                    gzVar.f11765a = i27;
                    cArr[0] = (char) (i27 >>> 16);
                    cArr[1] = (char) i27;
                    cArr[2] = (char) (i26 >>> 16);
                    cArr[3] = (char) i26;
                    gz.c(iArr5);
                    int i28 = gzVar.f11767e;
                    cArr2[i28 * 2] = cArr[0];
                    cArr2[(i28 * 2) + 1] = cArr[1];
                    cArr2[(i28 * 2) + 2] = cArr[2];
                    cArr2[(i28 * 2) + 3] = cArr[3];
                    Object[] objArr7 = new Object[2];
                    objArr7[1] = gzVar;
                    objArr7[0] = gzVar;
                    Object c18 = jf.c(727041434);
                    if (c18 == null) {
                        byte b20 = (byte) 1;
                        byte b21 = (byte) (b20 - 1);
                        c18 = jf.c((ViewConfiguration.getLongPressTimeout() >> 16) + 23, (char) (32491 - Process.getGidForName("")), Color.argb(0, 0, 0, 0) + 2042, -70352460, false, $$e(b20, b21, (byte) b21), new Class[]{cls, cls});
                    }
                    ((Method) c18).invoke((Object) null, objArr7);
                } else {
                    objArr[0] = new String(cArr2, 0, i6);
                    return;
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void f(short r5, int r6, short r7, java.lang.Object[] r8) {
            /*
                int r6 = r6 * 2
                int r6 = 4 - r6
                byte[] r0 = $$a
                int r7 = r7 * 2
                int r1 = 1 - r7
                int r5 = r5 + 97
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L_0x0017
                r4 = r5
                r5 = r7
                r3 = 0
                goto L_0x0029
            L_0x0017:
                r3 = 0
            L_0x0018:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r7) goto L_0x0025
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L_0x0025:
                int r3 = r3 + 1
                byte r4 = r0[r6]
            L_0x0029:
                int r5 = r5 + r4
                int r6 = r6 + 1
                goto L_0x0018
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fd.b.f(short, int, short, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{18, -109, 83, -16};
            $$b = 3;
        }

        public static void init$1() {
            $$c = new byte[]{57, -121, 35, 56};
            $$d = 148;
        }

        public final boolean equals(Object obj) {
            f11267d = (f11265a + 123) % 128;
            if (!(obj instanceof GenericArrayType) || !fd.a(this, (GenericArrayType) obj)) {
                return false;
            }
            int i6 = (f11267d + 49) % 128;
            f11265a = i6;
            int i9 = i6 + 107;
            f11267d = i9 % 128;
            if (i9 % 2 != 0) {
                return true;
            }
            throw null;
        }

        public final Type getGenericComponentType() {
            int i6 = f11267d;
            Type type = this.f11268e;
            f11265a = (i6 + 71) % 128;
            return type;
        }

        public final int hashCode() {
            int i6 = f11267d + 55;
            f11265a = i6 % 128;
            if (i6 % 2 == 0) {
                return this.f11268e.hashCode();
            }
            int i9 = 29 / 0;
            return this.f11268e.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(fd.d(this.f11268e));
            sb.append("[]");
            String obj = sb.toString();
            f11267d = (f11265a + 61) % 128;
            return obj;
        }
    }

    public static final class c implements Serializable, WildcardType {

        /* renamed from: a  reason: collision with root package name */
        public static int f11269a;

        /* renamed from: b  reason: collision with root package name */
        public static int f11270b;

        /* renamed from: c  reason: collision with root package name */
        private final Type f11271c;

        /* renamed from: d  reason: collision with root package name */
        private final Type f11272d;

        public c(Type[] typeArr, Type[] typeArr2) {
            boolean z9;
            boolean z10;
            boolean z11 = true;
            if (typeArr2.length <= 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            fc.b(z9);
            if (typeArr.length == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            fc.b(z10);
            if (typeArr2.length == 1) {
                Objects.requireNonNull(typeArr2[0]);
                fd.e(typeArr2[0]);
                Class<Object> cls = Object.class;
                fc.b(typeArr[0] != cls ? false : z11);
                this.f11272d = fd.a(typeArr2[0]);
                this.f11271c = cls;
                return;
            }
            Objects.requireNonNull(typeArr[0]);
            fd.e(typeArr[0]);
            this.f11272d = null;
            this.f11271c = fd.a(typeArr[0]);
        }

        public static int e() {
            int i6 = f11270b;
            int i9 = i6 % 5033171;
            f11270b = i6 + 1;
            if (i9 != 0) {
                return f11269a;
            }
            int myUid = Process.myUid();
            f11269a = myUid;
            return myUid;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof WildcardType) || !fd.a(this, (WildcardType) obj)) {
                return false;
            }
            return true;
        }

        public final Type[] getLowerBounds() {
            Type type = this.f11272d;
            if (type == null) {
                return fd.f11258a;
            }
            return new Type[]{type};
        }

        public final Type[] getUpperBounds() {
            return new Type[]{this.f11271c};
        }

        public final int hashCode() {
            int i6;
            Type type = this.f11272d;
            if (type != null) {
                i6 = type.hashCode() + 31;
            } else {
                i6 = 1;
            }
            return i6 ^ (this.f11271c.hashCode() + 31);
        }

        public final String toString() {
            if (this.f11272d != null) {
                StringBuilder sb = new StringBuilder("? super ");
                sb.append(fd.d(this.f11272d));
                return sb.toString();
            } else if (this.f11271c == Object.class) {
                return "?";
            } else {
                StringBuilder sb2 = new StringBuilder("? extends ");
                sb2.append(fd.d(this.f11271c));
                return sb2.toString();
            }
        }
    }

    private fd() {
        throw new UnsupportedOperationException();
    }

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new b(a((Type) cls.getComponentType())) : cls;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new a(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            return new b(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
    }

    public static Type b(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        return ((Class) type).getComponentType();
    }

    private static ParameterizedType c(Type type, Type type2, Type... typeArr) {
        return new a(type, type2, typeArr);
    }

    public static String d(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=java.lang.Class<?>, code=java.lang.Class<? super ?>, for r5v0, types: [java.lang.Class<?>] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.reflect.Type e(java.lang.reflect.Type r4, java.lang.Class<? super java.lang.Object> r5, java.lang.Class<?> r6) {
        /*
        L_0x0000:
            if (r6 != r5) goto L_0x0003
            return r4
        L_0x0003:
            boolean r4 = r6.isInterface()
            if (r4 == 0) goto L_0x0031
            java.lang.Class[] r4 = r5.getInterfaces()
            int r0 = r4.length
            r1 = 0
        L_0x000f:
            if (r1 >= r0) goto L_0x0031
            r2 = r4[r1]
            if (r2 != r6) goto L_0x001c
            java.lang.reflect.Type[] r4 = r5.getGenericInterfaces()
            r4 = r4[r1]
            return r4
        L_0x001c:
            boolean r2 = r6.isAssignableFrom(r2)
            if (r2 == 0) goto L_0x002e
            java.lang.reflect.Type[] r5 = r5.getGenericInterfaces()
            r5 = r5[r1]
            r4 = r4[r1]
        L_0x002a:
            r3 = r5
            r5 = r4
            r4 = r3
            goto L_0x0000
        L_0x002e:
            int r1 = r1 + 1
            goto L_0x000f
        L_0x0031:
            boolean r4 = r5.isInterface()
            if (r4 != 0) goto L_0x0053
        L_0x0037:
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            if (r5 == r4) goto L_0x0053
            java.lang.Class r4 = r5.getSuperclass()
            if (r4 != r6) goto L_0x0046
            java.lang.reflect.Type r4 = r5.getGenericSuperclass()
            return r4
        L_0x0046:
            boolean r0 = r6.isAssignableFrom(r4)
            if (r0 == 0) goto L_0x0051
            java.lang.reflect.Type r5 = r5.getGenericSuperclass()
            goto L_0x002a
        L_0x0051:
            r5 = r4
            goto L_0x0037
        L_0x0053:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fd.e(java.lang.reflect.Type, java.lang.Class, java.lang.Class):java.lang.reflect.Type");
    }

    private static GenericArrayType f(Type type) {
        return new b(type);
    }

    private static WildcardType g(Type type) {
        Type[] typeArr;
        if (type instanceof WildcardType) {
            typeArr = ((WildcardType) type).getLowerBounds();
        } else {
            typeArr = new Type[]{type};
        }
        return new c(new Type[]{Object.class}, typeArr);
    }

    private static WildcardType j(Type type) {
        Type[] typeArr;
        if (type instanceof WildcardType) {
            typeArr = ((WildcardType) type).getUpperBounds();
        } else {
            typeArr = new Type[]{type};
        }
        return new c(typeArr, f11258a);
    }

    public static Class<?> c(Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                fc.b(rawType instanceof Class);
                return (Class) rawType;
            } else if (type instanceof GenericArrayType) {
                return Array.newInstance(c(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            } else {
                if (type instanceof TypeVariable) {
                    return Object.class;
                }
                if (type instanceof WildcardType) {
                    Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                    if (f11259c || upperBounds.length == 1) {
                        type = upperBounds[0];
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    String name = type == null ? "null" : type.getClass().getName();
                    StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
                    sb.append(type);
                    sb.append("> is of type ");
                    sb.append(name);
                    throw new IllegalArgumentException(sb.toString());
                }
            }
        }
        return (Class) type;
    }

    public static Type d(Type type, Class<?> cls, Type type2) {
        return c(type, cls, type2, new HashMap());
    }

    public static boolean a(Type type, Type type2) {
        while (type != type2) {
            if (type instanceof Class) {
                return type.equals(type2);
            }
            if (type instanceof ParameterizedType) {
                if (!(type2 instanceof ParameterizedType)) {
                    return false;
                }
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                if (!c((Object) parameterizedType.getOwnerType(), (Object) parameterizedType2.getOwnerType()) || !parameterizedType.getRawType().equals(parameterizedType2.getRawType()) || !Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments())) {
                    return false;
                }
                return true;
            } else if (type instanceof GenericArrayType) {
                if (!(type2 instanceof GenericArrayType)) {
                    return false;
                }
                type = ((GenericArrayType) type).getGenericComponentType();
                type2 = ((GenericArrayType) type2).getGenericComponentType();
            } else if (type instanceof WildcardType) {
                if (!(type2 instanceof WildcardType)) {
                    return false;
                }
                WildcardType wildcardType = (WildcardType) type;
                WildcardType wildcardType2 = (WildcardType) type2;
                if (!Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) || !Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                    return false;
                }
                return true;
            } else if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
                return false;
            } else {
                TypeVariable typeVariable = (TypeVariable) type;
                TypeVariable typeVariable2 = (TypeVariable) type2;
                if (typeVariable.getGenericDeclaration() != typeVariable2.getGenericDeclaration() || !typeVariable.getName().equals(typeVariable2.getName())) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    public static Type e(Type type, Class<?> cls) {
        Type a3 = a(type, cls, Collection.class);
        if (a3 instanceof ParameterizedType) {
            return ((ParameterizedType) a3).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    private static Type e(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> a3 = a(typeVariable);
        if (a3 == null) {
            return typeVariable;
        }
        Type e9 = e(type, cls, a3);
        if (!(e9 instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) e9).getActualTypeArguments()[e((Object[]) a3.getTypeParameters(), (Object) typeVariable)];
    }

    private static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Type[] c(Type type, Class<?> cls) {
        if (type == Properties.class) {
            Class<String> cls2 = String.class;
            return new Type[]{cls2, cls2};
        }
        Type a3 = a(type, cls, Map.class);
        if (a3 instanceof ParameterizedType) {
            return ((ParameterizedType) a3).getActualTypeArguments();
        }
        Class<Object> cls3 = Object.class;
        return new Type[]{cls3, cls3};
    }

    private static int e(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (obj.equals(objArr[i6])) {
                return i6;
            }
        }
        throw new NoSuchElementException();
    }

    public static void e(Type type) {
        fc.b(!(type instanceof Class) || !((Class) type).isPrimitive());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.reflect.Type[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v20, resolved type: java.lang.reflect.ParameterizedType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v21, resolved type: java.lang.reflect.GenericArrayType} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.reflect.Type c(java.lang.reflect.Type r9, java.lang.Class<?> r10, java.lang.reflect.Type r11, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type> r12) {
        /*
            r0 = 0
        L_0x0001:
            boolean r1 = r11 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto L_0x0025
            r1 = r11
            java.lang.reflect.TypeVariable r1 = (java.lang.reflect.TypeVariable) r1
            java.lang.Object r2 = r12.get(r1)
            java.lang.reflect.Type r2 = (java.lang.reflect.Type) r2
            if (r2 == 0) goto L_0x0016
            java.lang.Class r9 = java.lang.Void.TYPE
            if (r2 != r9) goto L_0x0015
            return r11
        L_0x0015:
            return r2
        L_0x0016:
            java.lang.Class r11 = java.lang.Void.TYPE
            r12.put(r1, r11)
            if (r0 != 0) goto L_0x001e
            r0 = r1
        L_0x001e:
            java.lang.reflect.Type r11 = e((java.lang.reflect.Type) r9, (java.lang.Class<?>) r10, (java.lang.reflect.TypeVariable<?>) r1)
            if (r11 == r1) goto L_0x00dd
            goto L_0x0001
        L_0x0025:
            boolean r1 = r11 instanceof java.lang.Class
            if (r1 == 0) goto L_0x004a
            r1 = r11
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isArray()
            if (r2 == 0) goto L_0x004a
            java.lang.Class r11 = r1.getComponentType()
            java.lang.reflect.Type r9 = c(r9, r10, r11, r12)
            boolean r10 = c((java.lang.Object) r11, (java.lang.Object) r9)
            if (r10 == 0) goto L_0x0043
            r11 = r1
            goto L_0x00dd
        L_0x0043:
            java.lang.reflect.GenericArrayType r9 = f(r9)
        L_0x0047:
            r11 = r9
            goto L_0x00dd
        L_0x004a:
            boolean r1 = r11 instanceof java.lang.reflect.GenericArrayType
            if (r1 == 0) goto L_0x0065
            java.lang.reflect.GenericArrayType r11 = (java.lang.reflect.GenericArrayType) r11
            java.lang.reflect.Type r1 = r11.getGenericComponentType()
            java.lang.reflect.Type r9 = c(r9, r10, r1, r12)
            boolean r10 = c((java.lang.Object) r1, (java.lang.Object) r9)
            if (r10 == 0) goto L_0x0060
            goto L_0x00dd
        L_0x0060:
            java.lang.reflect.GenericArrayType r9 = f(r9)
            goto L_0x0047
        L_0x0065:
            boolean r1 = r11 instanceof java.lang.reflect.ParameterizedType
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x00a9
            java.lang.reflect.ParameterizedType r11 = (java.lang.reflect.ParameterizedType) r11
            java.lang.reflect.Type r1 = r11.getOwnerType()
            java.lang.reflect.Type r4 = c(r9, r10, r1, r12)
            boolean r1 = c((java.lang.Object) r4, (java.lang.Object) r1)
            r1 = r1 ^ r3
            java.lang.reflect.Type[] r5 = r11.getActualTypeArguments()
            int r6 = r5.length
        L_0x007f:
            if (r2 >= r6) goto L_0x009e
            r7 = r5[r2]
            java.lang.reflect.Type r7 = c(r9, r10, r7, r12)
            r8 = r5[r2]
            boolean r8 = c((java.lang.Object) r7, (java.lang.Object) r8)
            if (r8 != 0) goto L_0x009b
            if (r1 != 0) goto L_0x0099
            java.lang.Object r1 = r5.clone()
            r5 = r1
            java.lang.reflect.Type[] r5 = (java.lang.reflect.Type[]) r5
            r1 = 1
        L_0x0099:
            r5[r2] = r7
        L_0x009b:
            int r2 = r2 + 1
            goto L_0x007f
        L_0x009e:
            if (r1 == 0) goto L_0x00dd
            java.lang.reflect.Type r9 = r11.getRawType()
            java.lang.reflect.ParameterizedType r9 = c(r4, r9, r5)
            goto L_0x0047
        L_0x00a9:
            boolean r1 = r11 instanceof java.lang.reflect.WildcardType
            if (r1 == 0) goto L_0x00dd
            java.lang.reflect.WildcardType r11 = (java.lang.reflect.WildcardType) r11
            java.lang.reflect.Type[] r1 = r11.getLowerBounds()
            java.lang.reflect.Type[] r4 = r11.getUpperBounds()
            int r5 = r1.length
            if (r5 != r3) goto L_0x00c9
            r3 = r1[r2]
            java.lang.reflect.Type r9 = c(r9, r10, r3, r12)
            r10 = r1[r2]
            if (r9 == r10) goto L_0x00dd
            java.lang.reflect.WildcardType r11 = g(r9)
            goto L_0x00dd
        L_0x00c9:
            int r1 = r4.length
            if (r1 != r3) goto L_0x00dd
            r1 = r4[r2]
            java.lang.reflect.Type r9 = c(r9, r10, r1, r12)     // Catch:{ all -> 0x00db }
            r10 = r4[r2]
            if (r9 == r10) goto L_0x00dd
            java.lang.reflect.WildcardType r11 = j(r9)
            goto L_0x00dd
        L_0x00db:
            r9 = move-exception
            throw r9
        L_0x00dd:
            if (r0 == 0) goto L_0x00e2
            r12.put(r0, r11)
        L_0x00e2:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fd.c(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.Map):java.lang.reflect.Type");
    }

    private static Type a(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (f11259c || upperBounds.length == 1) {
                type = upperBounds[0];
            } else {
                throw new AssertionError();
            }
        }
        fc.b(cls2.isAssignableFrom(cls));
        return d(type, cls, e(type, cls, cls2));
    }

    private static Class<?> a(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }
}
