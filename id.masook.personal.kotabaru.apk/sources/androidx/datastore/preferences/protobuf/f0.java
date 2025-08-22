package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

public final class f0 extends g0 {
    public final boolean c(long j, Object obj) {
        return this.f7430a.getBoolean(obj, j);
    }

    public final double d(long j, Object obj) {
        return this.f7430a.getDouble(obj, j);
    }

    public final float e(long j, Object obj) {
        return this.f7430a.getFloat(obj, j);
    }

    public final void j(Object obj, long j, boolean z9) {
        this.f7430a.putBoolean(obj, j, z9);
    }

    public final void k(Object obj, long j, byte b9) {
        this.f7430a.putByte(obj, j, b9);
    }

    public final void l(Object obj, long j, double d9) {
        this.f7430a.putDouble(obj, j, d9);
    }

    public final void m(Object obj, long j, float f9) {
        this.f7430a.putFloat(obj, j, f9);
    }

    public final boolean q() {
        Class<Object> cls = Object.class;
        if (!super.q()) {
            return false;
        }
        try {
            Class<?> cls2 = this.f7430a.getClass();
            Class cls3 = Long.TYPE;
            cls2.getMethod("getByte", new Class[]{cls, cls3});
            cls2.getMethod("putByte", new Class[]{cls, cls3, Byte.TYPE});
            cls2.getMethod("getBoolean", new Class[]{cls, cls3});
            cls2.getMethod("putBoolean", new Class[]{cls, cls3, Boolean.TYPE});
            cls2.getMethod("getFloat", new Class[]{cls, cls3});
            cls2.getMethod("putFloat", new Class[]{cls, cls3, Float.TYPE});
            cls2.getMethod("getDouble", new Class[]{cls, cls3});
            cls2.getMethod("putDouble", new Class[]{cls, cls3, Double.TYPE});
            return true;
        } catch (Throwable th) {
            h0.a(th);
            return false;
        }
    }

    public final boolean r() {
        Class<Object> cls = Object.class;
        Unsafe unsafe = this.f7430a;
        if (unsafe != null) {
            try {
                Class<?> cls2 = unsafe.getClass();
                cls2.getMethod("objectFieldOffset", new Class[]{Field.class});
                Class cls3 = Long.TYPE;
                cls2.getMethod("getLong", new Class[]{cls, cls3});
                if (h0.g() != null) {
                    try {
                        Class<?> cls4 = this.f7430a.getClass();
                        cls4.getMethod("getByte", new Class[]{cls3});
                        cls4.getMethod("putByte", new Class[]{cls3, Byte.TYPE});
                        cls4.getMethod("getInt", new Class[]{cls3});
                        cls4.getMethod("putInt", new Class[]{cls3, Integer.TYPE});
                        cls4.getMethod("getLong", new Class[]{cls3});
                        cls4.getMethod("putLong", new Class[]{cls3, cls3});
                        cls4.getMethod("copyMemory", new Class[]{cls3, cls3, cls3});
                        cls4.getMethod("copyMemory", new Class[]{cls, cls3, cls, cls3, cls3});
                        return true;
                    } catch (Throwable th) {
                        h0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                h0.a(th2);
            }
        }
        return false;
    }
}
