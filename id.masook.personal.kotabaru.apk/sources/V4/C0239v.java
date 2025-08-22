package V4;

import V3.b;
import X4.c;
import a5.C0263a;
import android.support.v4.media.session.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: V4.v  reason: case insensitive filesystem */
public final class C0239v extends C0236s {

    /* renamed from: e  reason: collision with root package name */
    public static final HashMap f6079e;

    /* renamed from: b  reason: collision with root package name */
    public final Constructor f6080b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f6081c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f6082d = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        f6079e = hashMap;
    }

    public C0239v(Class cls, C0238u uVar) {
        super(uVar);
        b bVar = c.f6378a;
        Constructor n5 = bVar.n(cls);
        this.f6080b = n5;
        c.f(n5);
        String[] v9 = bVar.v(cls);
        for (int i6 = 0; i6 < v9.length; i6++) {
            this.f6082d.put(v9[i6], Integer.valueOf(i6));
        }
        Class[] parameterTypes = this.f6080b.getParameterTypes();
        this.f6081c = new Object[parameterTypes.length];
        for (int i9 = 0; i9 < parameterTypes.length; i9++) {
            this.f6081c[i9] = f6079e.get(parameterTypes[i9]);
        }
    }

    public final Object d() {
        return (Object[]) this.f6081c.clone();
    }

    public final Object e(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f6080b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e9) {
            b bVar = c.f6378a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e9);
        } catch (IllegalArgumentException | InstantiationException e10) {
            throw new RuntimeException("Failed to invoke constructor '" + c.b(constructor) + "' with args " + Arrays.toString(objArr), e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + c.b(constructor) + "' with args " + Arrays.toString(objArr), e11.getCause());
        }
    }

    public final void f(Object obj, C0263a aVar, r rVar) {
        Object[] objArr = (Object[]) obj;
        HashMap hashMap = this.f6082d;
        String str = rVar.f6068c;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            int intValue = num.intValue();
            Object b9 = rVar.f6071f.b(aVar);
            if (b9 != null || !rVar.f6072g) {
                objArr[intValue] = b9;
                return;
            }
            StringBuilder s3 = h.s("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            s3.append(aVar.w(false));
            throw new RuntimeException(s3.toString());
        }
        throw new IllegalStateException("Could not find the index in the constructor '" + c.b(this.f6080b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
    }
}
