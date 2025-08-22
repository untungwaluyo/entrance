package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

public abstract class x1 {

    /* renamed from: a  reason: collision with root package name */
    public final Unsafe f14586a;

    public x1(Unsafe unsafe) {
        this.f14586a = unsafe;
    }

    public final int a(Class cls) {
        return this.f14586a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f14586a.arrayIndexScale(cls);
    }

    public abstract void c(long j, long j5, byte[] bArr);

    public abstract boolean d(long j, Object obj);

    public abstract byte e(long j);

    public abstract byte f(long j, Object obj);

    public abstract double g(long j, Object obj);

    public abstract float h(long j, Object obj);

    public final int i(long j, Object obj) {
        return this.f14586a.getInt(obj, j);
    }

    public final long j(long j, Object obj) {
        return this.f14586a.getLong(obj, j);
    }

    public final Object k(long j, Object obj) {
        return this.f14586a.getObject(obj, j);
    }

    public final long l(Field field) {
        return this.f14586a.objectFieldOffset(field);
    }

    public abstract void m(Object obj, long j, boolean z9);

    public abstract void n(Object obj, long j, byte b9);

    public abstract void o(Object obj, long j, double d9);

    public abstract void p(Object obj, long j, float f9);

    public final void q(Object obj, long j, int i6) {
        this.f14586a.putInt(obj, j, i6);
    }

    public final void r(Object obj, long j, long j5) {
        this.f14586a.putLong(obj, j, j5);
    }

    public final void s(long j, Object obj, Object obj2) {
        this.f14586a.putObject(obj, j, obj2);
    }

    public boolean t() {
        Class<Class> cls = Class.class;
        Class<Object> cls2 = Object.class;
        Unsafe unsafe = this.f14586a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls3 = unsafe.getClass();
            cls3.getMethod("objectFieldOffset", new Class[]{Field.class});
            cls3.getMethod("arrayBaseOffset", new Class[]{cls});
            cls3.getMethod("arrayIndexScale", new Class[]{cls});
            Class cls4 = Long.TYPE;
            cls3.getMethod("getInt", new Class[]{cls2, cls4});
            cls3.getMethod("putInt", new Class[]{cls2, cls4, Integer.TYPE});
            cls3.getMethod("getLong", new Class[]{cls2, cls4});
            cls3.getMethod("putLong", new Class[]{cls2, cls4, cls4});
            cls3.getMethod("getObject", new Class[]{cls2, cls4});
            cls3.getMethod("putObject", new Class[]{cls2, cls4, cls2});
            return true;
        } catch (Throwable th) {
            y1.a(th);
            return false;
        }
    }

    public abstract boolean u();
}
