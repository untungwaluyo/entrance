package com.google.android.gms.internal.measurement;

import java.security.AccessController;
import libcore.io.Memory;
import sun.misc.Unsafe;

public abstract class R2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f13334a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f13335b = Memory.class;

    /* renamed from: c  reason: collision with root package name */
    public static final Q2 f13336c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f13337d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f13338e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f13339f = ((long) u(byte[].class));

    /* renamed from: g  reason: collision with root package name */
    public static final boolean f13340g;

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007a, code lost:
        if (r0.getType() == java.lang.Long.TYPE) goto L_0x007e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x016f A[SYNTHETIC, Splitter:B:46:0x016f] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0196  */
    static {
        /*
            r2 = 2
            r3 = 0
            r4 = 1
            java.lang.Class<java.lang.Class> r5 = java.lang.Class.class
            sun.misc.Unsafe r0 = q()
            f13334a = r0
            int r6 = com.google.android.gms.internal.measurement.U1.f13351a
            java.lang.Class<libcore.io.Memory> r6 = libcore.io.Memory.class
            f13335b = r6
            java.lang.Class r6 = java.lang.Long.TYPE
            boolean r7 = r(r6)
            java.lang.Class r8 = java.lang.Integer.TYPE
            boolean r8 = r(r8)
            if (r0 != 0) goto L_0x0021
        L_0x001f:
            r7 = 0
            goto L_0x0030
        L_0x0021:
            if (r7 == 0) goto L_0x0029
            com.google.android.gms.internal.measurement.P2 r7 = new com.google.android.gms.internal.measurement.P2
            r7.<init>(r0)
            goto L_0x0030
        L_0x0029:
            if (r8 == 0) goto L_0x001f
            com.google.android.gms.internal.measurement.O2 r7 = new com.google.android.gms.internal.measurement.O2
            r7.<init>(r0)
        L_0x0030:
            f13336c = r7
            java.lang.String r8 = "logMissingMethod"
            java.lang.String r10 = "com.google.protobuf.UnsafeUtil"
            java.lang.String r11 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.Class<com.google.android.gms.internal.measurement.R2> r12 = com.google.android.gms.internal.measurement.R2.class
            java.lang.String r13 = "address"
            java.lang.String r14 = "effectiveDirectAddress"
            java.lang.Class<java.nio.Buffer> r15 = java.nio.Buffer.class
            java.lang.String r9 = "getLong"
            java.lang.Class<java.lang.reflect.Field> r16 = java.lang.reflect.Field.class
            java.lang.String r1 = "objectFieldOffset"
            java.lang.Class<java.lang.Object> r17 = java.lang.Object.class
            if (r7 != 0) goto L_0x004c
        L_0x004a:
            r0 = 0
            goto L_0x009a
        L_0x004c:
            sun.misc.Unsafe r0 = r7.f13326a
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x0083 }
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch:{ all -> 0x0083 }
            r7[r3] = r16     // Catch:{ all -> 0x0083 }
            r0.getMethod(r1, r7)     // Catch:{ all -> 0x0083 }
            java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch:{ all -> 0x0083 }
            r7[r3] = r17     // Catch:{ all -> 0x0083 }
            r7[r4] = r6     // Catch:{ all -> 0x0083 }
            r0.getMethod(r9, r7)     // Catch:{ all -> 0x0083 }
            java.lang.reflect.Field r0 = r15.getDeclaredField(r14)     // Catch:{ all -> 0x0067 }
            goto L_0x0069
        L_0x0067:
            r0 = 0
        L_0x0069:
            if (r0 != 0) goto L_0x007e
            java.lang.reflect.Field r0 = r15.getDeclaredField(r13)     // Catch:{ all -> 0x0070 }
            goto L_0x0072
        L_0x0070:
            r0 = 0
        L_0x0072:
            if (r0 == 0) goto L_0x007d
            java.lang.Class r6 = r0.getType()     // Catch:{ all -> 0x0083 }
            java.lang.Class r7 = java.lang.Long.TYPE     // Catch:{ all -> 0x0083 }
            if (r6 != r7) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            r0 = 0
        L_0x007e:
            if (r0 != 0) goto L_0x0081
            goto L_0x004a
        L_0x0081:
            r0 = 1
            goto L_0x009a
        L_0x0083:
            r0 = move-exception
            java.lang.String r6 = r12.getName()
            java.util.logging.Logger r6 = java.util.logging.Logger.getLogger(r6)
            java.util.logging.Level r7 = java.util.logging.Level.WARNING
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r11.concat(r0)
            r6.logp(r7, r10, r8, r0)
            goto L_0x004a
        L_0x009a:
            f13337d = r0
            com.google.android.gms.internal.measurement.Q2 r0 = f13336c
            if (r0 != 0) goto L_0x00a3
        L_0x00a0:
            r0 = 0
            goto L_0x0129
        L_0x00a3:
            sun.misc.Unsafe r0 = r0.f13326a
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x0111 }
            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x0111 }
            r6[r3] = r16     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r6)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "arrayBaseOffset"
            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x0111 }
            r6[r3] = r5     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r6)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "arrayIndexScale"
            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x0111 }
            r6[r3] = r5     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r6)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "getInt"
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch:{ all -> 0x0111 }
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0111 }
            r6[r3] = r17     // Catch:{ all -> 0x0111 }
            r6[r4] = r5     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r6)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "putInt"
            r6 = 3
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x0111 }
            r7[r3] = r17     // Catch:{ all -> 0x0111 }
            r7[r4] = r5     // Catch:{ all -> 0x0111 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0111 }
            r7[r2] = r6     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r7)     // Catch:{ all -> 0x0111 }
            java.lang.Class[] r1 = new java.lang.Class[r2]     // Catch:{ all -> 0x0111 }
            r1[r3] = r17     // Catch:{ all -> 0x0111 }
            r1[r4] = r5     // Catch:{ all -> 0x0111 }
            r0.getMethod(r9, r1)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "putLong"
            r6 = 3
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x0111 }
            r7[r3] = r17     // Catch:{ all -> 0x0111 }
            r7[r4] = r5     // Catch:{ all -> 0x0111 }
            r7[r2] = r5     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r7)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "getObject"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0111 }
            r6[r3] = r17     // Catch:{ all -> 0x0111 }
            r6[r4] = r5     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r6)     // Catch:{ all -> 0x0111 }
            java.lang.String r1 = "putObject"
            r6 = 3
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x0111 }
            r6[r3] = r17     // Catch:{ all -> 0x0111 }
            r6[r4] = r5     // Catch:{ all -> 0x0111 }
            r6[r2] = r17     // Catch:{ all -> 0x0111 }
            r0.getMethod(r1, r6)     // Catch:{ all -> 0x0111 }
            r0 = 1
            goto L_0x0129
        L_0x0111:
            r0 = move-exception
            java.lang.String r1 = r12.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            java.util.logging.Level r2 = java.util.logging.Level.WARNING
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r11.concat(r0)
            r1.logp(r2, r10, r8, r0)
            goto L_0x00a0
        L_0x0129:
            f13338e = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = u(r0)
            long r0 = (long) r0
            f13339f = r0
            java.lang.Class<boolean[]> r0 = boolean[].class
            u(r0)
            a(r0)
            java.lang.Class<int[]> r0 = int[].class
            u(r0)
            a(r0)
            java.lang.Class<long[]> r0 = long[].class
            u(r0)
            a(r0)
            java.lang.Class<float[]> r0 = float[].class
            u(r0)
            a(r0)
            java.lang.Class<double[]> r0 = double[].class
            u(r0)
            a(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            u(r0)
            a(r0)
            int r0 = com.google.android.gms.internal.measurement.U1.f13351a
            java.lang.reflect.Field r0 = r15.getDeclaredField(r14)     // Catch:{ all -> 0x016b }
            goto L_0x016d
        L_0x016b:
            r0 = 0
        L_0x016d:
            if (r0 != 0) goto L_0x0180
            java.lang.reflect.Field r0 = r15.getDeclaredField(r13)     // Catch:{ all -> 0x0174 }
            goto L_0x0176
        L_0x0174:
            r0 = 0
        L_0x0176:
            if (r0 == 0) goto L_0x0182
            java.lang.Class r1 = r0.getType()
            java.lang.Class r2 = java.lang.Long.TYPE
            if (r1 != r2) goto L_0x0182
        L_0x0180:
            r9 = r0
            goto L_0x0183
        L_0x0182:
            r9 = 0
        L_0x0183:
            if (r9 == 0) goto L_0x018e
            com.google.android.gms.internal.measurement.Q2 r0 = f13336c
            if (r0 == 0) goto L_0x018e
            sun.misc.Unsafe r0 = r0.f13326a
            r0.objectFieldOffset(r9)
        L_0x018e:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L_0x0197
            r3 = 1
        L_0x0197:
            f13340g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.R2.<clinit>():void");
    }

    public static void a(Class cls) {
        if (f13338e) {
            f13336c.f13326a.arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j, byte b9) {
        Unsafe unsafe = f13336c.f13326a;
        long j5 = -4 & j;
        int i6 = unsafe.getInt(obj, j5);
        int i9 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j5, ((255 & b9) << i9) | (i6 & (~(255 << i9))));
    }

    public static void c(Object obj, long j, byte b9) {
        Unsafe unsafe = f13336c.f13326a;
        long j5 = -4 & j;
        int i6 = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j5, ((255 & b9) << i6) | (unsafe.getInt(obj, j5) & (~(255 << i6))));
    }

    public static Object d(Class cls) {
        try {
            return f13334a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static int e(long j, Object obj) {
        return f13336c.f13326a.getInt(obj, j);
    }

    public static void f(Object obj, long j, int i6) {
        f13336c.f13326a.putInt(obj, j, i6);
    }

    public static long g(long j, Object obj) {
        return f13336c.f13326a.getLong(obj, j);
    }

    public static void h(Object obj, long j, long j5) {
        f13336c.f13326a.putLong(obj, j, j5);
    }

    public static boolean i(long j, Object obj) {
        return f13336c.b(j, obj);
    }

    public static void j(Object obj, long j, boolean z9) {
        f13336c.c(obj, j, z9);
    }

    public static float k(long j, Object obj) {
        return f13336c.d(j, obj);
    }

    public static void l(Object obj, long j, float f9) {
        f13336c.e(obj, j, f9);
    }

    public static double m(long j, Object obj) {
        return f13336c.f(j, obj);
    }

    public static void n(Object obj, long j, double d9) {
        f13336c.g(obj, j, d9);
    }

    public static Object o(long j, Object obj) {
        return f13336c.f13326a.getObject(obj, j);
    }

    public static void p(long j, Object obj, Object obj2) {
        f13336c.f13326a.putObject(obj, j, obj2);
    }

    public static Unsafe q() {
        try {
            return (Unsafe) AccessController.doPrivileged(new N2());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean r(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        int i6 = U1.f13351a;
        try {
            Class cls3 = f13335b;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", new Class[]{cls, cls4});
            cls3.getMethod("pokeLong", new Class[]{cls, Long.TYPE, cls4});
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", new Class[]{cls, cls5, cls4});
            cls3.getMethod("peekInt", new Class[]{cls, cls4});
            cls3.getMethod("pokeByte", new Class[]{cls, Byte.TYPE});
            cls3.getMethod("peekByte", new Class[]{cls});
            cls3.getMethod("pokeByteArray", new Class[]{cls, cls2, cls5, cls5});
            cls3.getMethod("peekByteArray", new Class[]{cls, cls2, cls5, cls5});
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean s(long j, Object obj) {
        if (((byte) ((f13336c.f13326a.getInt(obj, -4 & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean t(long j, Object obj) {
        if (((byte) ((f13336c.f13326a.getInt(obj, -4 & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static int u(Class cls) {
        if (f13338e) {
            return f13336c.f13326a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
