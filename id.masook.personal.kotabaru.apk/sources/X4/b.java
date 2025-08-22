package X4;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class b extends V3.b {

    /* renamed from: e  reason: collision with root package name */
    public final Method f6374e;

    /* renamed from: f  reason: collision with root package name */
    public final Method f6375f;

    /* renamed from: g  reason: collision with root package name */
    public final Method f6376g;

    /* renamed from: h  reason: collision with root package name */
    public final Method f6377h;

    public b() {
        Class<Class> cls = Class.class;
        this.f6374e = cls.getMethod("isRecord", new Class[0]);
        this.f6375f = cls.getMethod("getRecordComponents", new Class[0]);
        Class<?> cls2 = Class.forName("java.lang.reflect.RecordComponent");
        this.f6376g = cls2.getMethod("getName", new Class[0]);
        this.f6377h = cls2.getMethod("getType", new Class[0]);
    }

    public final boolean E(Class cls) {
        try {
            return ((Boolean) this.f6374e.invoke(cls, new Object[0])).booleanValue();
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }

    public final Method m(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), new Class[0]);
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }

    public final Constructor n(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f6375f.invoke(cls, new Object[0]);
            Class[] clsArr = new Class[objArr.length];
            for (int i6 = 0; i6 < objArr.length; i6++) {
                clsArr[i6] = (Class) this.f6377h.invoke(objArr[i6], new Object[0]);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }

    public final String[] v(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f6375f.invoke(cls, new Object[0]);
            String[] strArr = new String[objArr.length];
            for (int i6 = 0; i6 < objArr.length; i6++) {
                strArr[i6] = (String) this.f6376g.invoke(objArr[i6], new Object[0]);
            }
            return strArr;
        } catch (ReflectiveOperationException e9) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e9);
        }
    }
}
