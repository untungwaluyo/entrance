package com.facetec.sdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

final class qr<T> {

    /* renamed from: c  reason: collision with root package name */
    public static int f12903c;

    /* renamed from: e  reason: collision with root package name */
    public static int f12904e;

    /* renamed from: a  reason: collision with root package name */
    private final Class[] f12905a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f12906b;

    /* renamed from: d  reason: collision with root package name */
    private final String f12907d;

    public qr(Class<?> cls, String str, Class... clsArr) {
        this.f12906b = cls;
        this.f12907d = str;
        this.f12905a = clsArr;
    }

    private Object c(T t2, Object... objArr) {
        Method a3 = a(t2.getClass());
        if (a3 != null) {
            try {
                return a3.invoke(t2, objArr);
            } catch (IllegalAccessException e9) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: ".concat(String.valueOf(a3)));
                assertionError.initCause(e9);
                throw assertionError;
            }
        } else {
            StringBuilder sb = new StringBuilder("Method ");
            sb.append(this.f12907d);
            sb.append(" not supported for object ");
            sb.append(t2);
            throw new AssertionError(sb.toString());
        }
    }

    public final boolean a(T t2) {
        return a(t2.getClass()) != null;
    }

    public final Object b(T t2, Object... objArr) {
        try {
            return a(t2, objArr);
        } catch (InvocationTargetException e9) {
            Throwable targetException = e9.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object d(T t2, Object... objArr) {
        try {
            return c(t2, objArr);
        } catch (InvocationTargetException e9) {
            Throwable targetException = e9.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    private Object a(T t2, Object... objArr) {
        Method a3 = a(t2.getClass());
        if (a3 == null) {
            return null;
        }
        try {
            return a3.invoke(t2, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    private Method a(Class<?> cls) {
        Class<?> cls2;
        String str = this.f12907d;
        if (str == null) {
            return null;
        }
        Method c9 = c(cls, str, this.f12905a);
        if (c9 == null || (cls2 = this.f12906b) == null || cls2.isAssignableFrom(c9.getReturnType())) {
            return c9;
        }
        return null;
    }

    private static Method c(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    public static int c() {
        int i6 = f12903c;
        int i9 = i6 % 6605473;
        f12903c = i6 + 1;
        if (i9 != 0) {
            return f12904e;
        }
        int priority = Thread.currentThread().getPriority();
        f12904e = priority;
        return priority;
    }
}
