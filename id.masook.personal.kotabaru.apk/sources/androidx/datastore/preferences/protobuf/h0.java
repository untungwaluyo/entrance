package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

public abstract class h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f7438a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f7439b = C0279c.f7416a;

    /* renamed from: c  reason: collision with root package name */
    public static final g0 f7440c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f7441d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f7442e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f7443f = ((long) e(byte[].class));

    /* renamed from: g  reason: collision with root package name */
    public static final boolean f7444g;

    static {
        boolean z9;
        boolean z10;
        Unsafe i6 = i();
        f7438a = i6;
        boolean h5 = h(Long.TYPE);
        boolean h9 = h(Integer.TYPE);
        g0 g0Var = null;
        if (i6 != null) {
            if (!C0279c.a()) {
                g0Var = new g0(i6);
            } else if (h5) {
                g0Var = new e0(i6, 1);
            } else if (h9) {
                g0Var = new e0(i6, 0);
            }
        }
        f7440c = g0Var;
        boolean z11 = false;
        if (g0Var == null) {
            z9 = false;
        } else {
            z9 = g0Var.r();
        }
        f7441d = z9;
        if (g0Var == null) {
            z10 = false;
        } else {
            z10 = g0Var.q();
        }
        f7442e = z10;
        Class<boolean[]> cls = boolean[].class;
        e(cls);
        f(cls);
        Class<int[]> cls2 = int[].class;
        e(cls2);
        f(cls2);
        Class<long[]> cls3 = long[].class;
        e(cls3);
        f(cls3);
        Class<float[]> cls4 = float[].class;
        e(cls4);
        f(cls4);
        Class<double[]> cls5 = double[].class;
        e(cls5);
        f(cls5);
        Class<Object[]> cls6 = Object[].class;
        e(cls6);
        f(cls6);
        Field g5 = g();
        if (!(g5 == null || g0Var == null)) {
            g0Var.i(g5);
        }
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z11 = true;
        }
        f7444g = z11;
    }

    public static void a(Throwable th) {
        Logger logger = Logger.getLogger(h0.class.getName());
        Level level = Level.WARNING;
        logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static boolean b(long j, Object obj) {
        if (((byte) ((f7440c.f(-4 & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static boolean c(long j, Object obj) {
        if (((byte) ((f7440c.f(-4 & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static Object d(Class cls) {
        try {
            return f7438a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    public static int e(Class cls) {
        if (f7442e) {
            return f7440c.a(cls);
        }
        return -1;
    }

    public static void f(Class cls) {
        if (f7442e) {
            f7440c.b(cls);
        }
    }

    public static Field g() {
        Field field;
        Field field2;
        Class<Buffer> cls = Buffer.class;
        if (C0279c.a()) {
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

    public static boolean h(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        if (!C0279c.a()) {
            return false;
        }
        try {
            Class cls3 = f7439b;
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

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new d0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j, byte b9) {
        f7440c.k(bArr, f7443f + j, b9);
    }

    public static void k(Object obj, long j, byte b9) {
        long j5 = -4 & j;
        int f9 = f7440c.f(j5, obj);
        int i6 = ((~((int) j)) & 3) << 3;
        m(obj, j5, ((255 & b9) << i6) | (f9 & (~(255 << i6))));
    }

    public static void l(Object obj, long j, byte b9) {
        long j5 = -4 & j;
        int i6 = (((int) j) & 3) << 3;
        m(obj, j5, ((255 & b9) << i6) | (f7440c.f(j5, obj) & (~(255 << i6))));
    }

    public static void m(Object obj, long j, int i6) {
        f7440c.n(obj, j, i6);
    }

    public static void n(Object obj, long j, long j5) {
        f7440c.o(obj, j, j5);
    }

    public static void o(long j, Object obj, Object obj2) {
        f7440c.p(j, obj, obj2);
    }
}
