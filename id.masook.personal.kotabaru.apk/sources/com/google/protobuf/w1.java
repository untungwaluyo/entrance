package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

public final class w1 extends x1 {
    public final void c(long j, long j5, byte[] bArr) {
        this.f14586a.copyMemory((Object) null, j, bArr, y1.f14593f, j5);
    }

    public final boolean d(long j, Object obj) {
        return this.f14586a.getBoolean(obj, j);
    }

    public final byte e(long j) {
        return this.f14586a.getByte(j);
    }

    public final byte f(long j, Object obj) {
        return this.f14586a.getByte(obj, j);
    }

    public final double g(long j, Object obj) {
        return this.f14586a.getDouble(obj, j);
    }

    public final float h(long j, Object obj) {
        return this.f14586a.getFloat(obj, j);
    }

    public final void m(Object obj, long j, boolean z9) {
        this.f14586a.putBoolean(obj, j, z9);
    }

    public final void n(Object obj, long j, byte b9) {
        this.f14586a.putByte(obj, j, b9);
    }

    public final void o(Object obj, long j, double d9) {
        this.f14586a.putDouble(obj, j, d9);
    }

    public final void p(Object obj, long j, float f9) {
        this.f14586a.putFloat(obj, j, f9);
    }

    public final boolean t() {
        Class<Object> cls = Object.class;
        if (!super.t()) {
            return false;
        }
        try {
            Class<?> cls2 = this.f14586a.getClass();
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
            y1.a(th);
            return false;
        }
    }

    public final boolean u() {
        Class<Object> cls = Object.class;
        Unsafe unsafe = this.f14586a;
        if (unsafe != null) {
            try {
                Class<?> cls2 = unsafe.getClass();
                cls2.getMethod("objectFieldOffset", new Class[]{Field.class});
                Class cls3 = Long.TYPE;
                cls2.getMethod("getLong", new Class[]{cls, cls3});
                if (y1.e() != null) {
                    try {
                        Class<?> cls4 = this.f14586a.getClass();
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
                        y1.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                y1.a(th2);
            }
        }
        return false;
    }
}
