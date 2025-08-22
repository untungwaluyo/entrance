package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

public abstract class g0 {

    /* renamed from: a  reason: collision with root package name */
    public final Unsafe f7430a;

    public g0(Unsafe unsafe) {
        this.f7430a = unsafe;
    }

    public final int a(Class cls) {
        return this.f7430a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f7430a.arrayIndexScale(cls);
    }

    public abstract boolean c(long j, Object obj);

    public abstract double d(long j, Object obj);

    public abstract float e(long j, Object obj);

    public final int f(long j, Object obj) {
        return this.f7430a.getInt(obj, j);
    }

    public final long g(long j, Object obj) {
        return this.f7430a.getLong(obj, j);
    }

    public final Object h(long j, Object obj) {
        return this.f7430a.getObject(obj, j);
    }

    public final long i(Field field) {
        return this.f7430a.objectFieldOffset(field);
    }

    public abstract void j(Object obj, long j, boolean z9);

    public abstract void k(Object obj, long j, byte b9);

    public abstract void l(Object obj, long j, double d9);

    public abstract void m(Object obj, long j, float f9);

    public final void n(Object obj, long j, int i6) {
        this.f7430a.putInt(obj, j, i6);
    }

    public final void o(Object obj, long j, long j5) {
        this.f7430a.putLong(obj, j, j5);
    }

    public final void p(long j, Object obj, Object obj2) {
        this.f7430a.putObject(obj, j, obj2);
    }

    public boolean q() {
        Class<Class> cls = Class.class;
        Class<Object> cls2 = Object.class;
        Unsafe unsafe = this.f7430a;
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
            h0.a(th);
            return false;
        }
    }

    public abstract boolean r();
}
