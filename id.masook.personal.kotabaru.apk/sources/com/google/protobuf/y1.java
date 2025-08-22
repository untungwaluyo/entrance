package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

public abstract class y1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f14588a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f14589b = C0664e.f14489a;

    /* renamed from: c  reason: collision with root package name */
    public static final x1 f14590c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f14591d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f14592e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f14593f = ((long) c(byte[].class));

    /* renamed from: g  reason: collision with root package name */
    public static final long f14594g;

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f14595h;

    static {
        boolean z9;
        boolean z10;
        long j;
        Unsafe j5 = j();
        f14588a = j5;
        boolean f9 = f(Long.TYPE);
        boolean f10 = f(Integer.TYPE);
        x1 x1Var = null;
        if (j5 != null) {
            if (!C0664e.a()) {
                x1Var = new x1(j5);
            } else if (f9) {
                x1Var = new v1(j5, 1);
            } else if (f10) {
                x1Var = new v1(j5, 0);
            }
        }
        f14590c = x1Var;
        boolean z11 = false;
        if (x1Var == null) {
            z9 = false;
        } else {
            z9 = x1Var.u();
        }
        f14591d = z9;
        if (x1Var == null) {
            z10 = false;
        } else {
            z10 = x1Var.t();
        }
        f14592e = z10;
        Class<boolean[]> cls = boolean[].class;
        c(cls);
        d(cls);
        Class<int[]> cls2 = int[].class;
        c(cls2);
        d(cls2);
        Class<long[]> cls3 = long[].class;
        c(cls3);
        d(cls3);
        Class<float[]> cls4 = float[].class;
        c(cls4);
        d(cls4);
        Class<double[]> cls5 = double[].class;
        c(cls5);
        d(cls5);
        Class<Object[]> cls6 = Object[].class;
        c(cls6);
        d(cls6);
        Field e9 = e();
        if (e9 == null || x1Var == null) {
            j = -1;
        } else {
            j = x1Var.l(e9);
        }
        f14594g = j;
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z11 = true;
        }
        f14595h = z11;
    }

    public static void a(Throwable th) {
        Logger logger = Logger.getLogger(y1.class.getName());
        Level level = Level.WARNING;
        logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f14588a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static int c(Class cls) {
        if (f14592e) {
            return f14590c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f14592e) {
            f14590c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        Class<Buffer> cls = Buffer.class;
        if (C0664e.a()) {
            try {
                field2 = cls.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = cls.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean f(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        if (!C0664e.a()) {
            return false;
        }
        try {
            Class cls3 = f14589b;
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

    public static byte g(byte[] bArr, long j) {
        return f14590c.f(f14593f + j, bArr);
    }

    public static byte h(long j, Object obj) {
        return (byte) ((f14590c.i(-4 & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte i(long j, Object obj) {
        return (byte) ((f14590c.i(-4 & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new u1());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j, boolean z9) {
        f14590c.m(obj, j, z9);
    }

    public static void l(byte[] bArr, long j, byte b9) {
        f14590c.n(bArr, f14593f + j, b9);
    }

    public static void m(Object obj, long j, byte b9) {
        long j5 = -4 & j;
        int i6 = f14590c.i(j5, obj);
        int i9 = ((~((int) j)) & 3) << 3;
        q(obj, j5, ((255 & b9) << i9) | (i6 & (~(255 << i9))));
    }

    public static void n(Object obj, long j, byte b9) {
        long j5 = -4 & j;
        int i6 = (((int) j) & 3) << 3;
        q(obj, j5, ((255 & b9) << i6) | (f14590c.i(j5, obj) & (~(255 << i6))));
    }

    public static void o(Object obj, long j, double d9) {
        f14590c.o(obj, j, d9);
    }

    public static void p(Object obj, long j, float f9) {
        f14590c.p(obj, j, f9);
    }

    public static void q(Object obj, long j, int i6) {
        f14590c.q(obj, j, i6);
    }

    public static void r(Object obj, long j, long j5) {
        f14590c.r(obj, j, j5);
    }

    public static void s(long j, Object obj, Object obj2) {
        f14590c.s(j, obj, obj2);
    }
}
