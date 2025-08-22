package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d  reason: case insensitive filesystem */
public final class C0305d {

    /* renamed from: c  reason: collision with root package name */
    public static final C0305d f7618c = new C0305d();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f7619a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f7620b = new HashMap();

    public static void b(HashMap hashMap, C0304c cVar, C0315n nVar, Class cls) {
        C0315n nVar2 = (C0315n) hashMap.get(cVar);
        if (nVar2 != null && nVar != nVar2) {
            Method method = cVar.f7617b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + nVar2 + ", new value " + nVar);
        } else if (nVar2 == null) {
            hashMap.put(cVar, nVar);
        }
    }

    public final C0303b a(Class cls, Method[] methodArr) {
        int i6;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f7619a;
        if (superclass != null) {
            C0303b bVar = (C0303b) hashMap2.get(superclass);
            if (bVar == null) {
                bVar = a(superclass, (Method[]) null);
            }
            hashMap.putAll(bVar.f7615b);
        }
        for (Class cls2 : cls.getInterfaces()) {
            C0303b bVar2 = (C0303b) hashMap2.get(cls2);
            if (bVar2 == null) {
                bVar2 = a(cls2, (Method[]) null);
            }
            for (Map.Entry entry : bVar2.f7615b.entrySet()) {
                b(hashMap, (C0304c) entry.getKey(), (C0315n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e9) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e9);
            }
        }
        boolean z9 = false;
        for (Method method : methodArr) {
            H h5 = (H) method.getAnnotation(H.class);
            if (h5 != null) {
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i6 = 0;
                } else if (C0322v.class.isAssignableFrom(parameterTypes[0])) {
                    i6 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                C0315n value = h5.value();
                if (parameterTypes.length > 1) {
                    if (!C0315n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == C0315n.ON_ANY) {
                        i6 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0304c(method, i6), value, cls);
                    z9 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0303b bVar3 = new C0303b(hashMap);
        hashMap2.put(cls, bVar3);
        this.f7620b.put(cls, Boolean.valueOf(z9));
        return bVar3;
    }
}
