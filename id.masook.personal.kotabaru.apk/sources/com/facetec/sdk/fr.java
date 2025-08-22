package com.facetec.sdk;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class fr {

    /* renamed from: e  reason: collision with root package name */
    public static final fr f11378e = a();

    private static fr a() {
        Class<ObjectStreamClass> cls = ObjectStreamClass.class;
        Class<Class> cls2 = Class.class;
        try {
            Class<?> cls3 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls3.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            final Object obj = declaredField.get((Object) null);
            final Method method = cls3.getMethod("allocateInstance", new Class[]{cls2});
            return new fr() {
                public final <T> T c(Class<T> cls) {
                    fr.e(cls);
                    return method.invoke(obj, new Object[]{cls});
                }
            };
        } catch (Exception unused) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("getConstructorId", new Class[]{cls2});
                declaredMethod.setAccessible(true);
                final int intValue = ((Integer) declaredMethod.invoke((Object) null, new Object[]{Object.class})).intValue();
                final Method declaredMethod2 = cls.getDeclaredMethod("newInstance", new Class[]{cls2, Integer.TYPE});
                declaredMethod2.setAccessible(true);
                return new fr() {
                    public final <T> T c(Class<T> cls) {
                        fr.e(cls);
                        return declaredMethod2.invoke((Object) null, new Object[]{cls, Integer.valueOf(intValue)});
                    }
                };
            } catch (Exception unused2) {
                try {
                    final Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{cls2, cls2});
                    declaredMethod3.setAccessible(true);
                    return new fr() {
                        public final <T> T c(Class<T> cls) {
                            fr.e(cls);
                            return declaredMethod3.invoke((Object) null, new Object[]{cls, Object.class});
                        }
                    };
                } catch (Exception unused3) {
                    return new fr() {
                        public final <T> T c(Class<T> cls) {
                            StringBuilder sb = new StringBuilder("Cannot allocate ");
                            sb.append(cls);
                            sb.append(". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
                            throw new UnsupportedOperationException(sb.toString());
                        }
                    };
                }
            }
        }
    }

    public static /* synthetic */ void e(Class cls) {
        String c9 = fa.c((Class<?>) cls);
        if (c9 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(c9));
        }
    }

    public abstract <T> T c(Class<T> cls);
}
