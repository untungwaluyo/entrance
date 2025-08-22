package androidx.lifecycle;

import I7.c;
import I7.m;
import V3.b;
import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;

public abstract class V {

    /* renamed from: a  reason: collision with root package name */
    public static final List f7604a;

    /* renamed from: b  reason: collision with root package name */
    public static final List f7605b;

    static {
        Class<N> cls = N.class;
        f7604a = b.G(Application.class, cls);
        f7605b = b.F(cls);
    }

    public static final Constructor a(List list, Class cls) {
        k.f(list, "signature");
        c d9 = w.d(cls.getConstructors());
        while (d9.hasNext()) {
            Constructor constructor = (Constructor) d9.next();
            Class[] parameterTypes = constructor.getParameterTypes();
            k.e(parameterTypes, "getParameterTypes(...)");
            List k02 = m.k0(parameterTypes);
            if (list.equals(k02)) {
                return constructor;
            }
            if (list.size() == k02.size() && k02.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final X b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (X) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Failed to access " + cls, e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e11.getCause());
        }
    }
}
