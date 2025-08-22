package androidx.lifecycle;

import I7.c;
import V3.b;
import d8.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;

/* renamed from: androidx.lifecycle.y  reason: case insensitive filesystem */
public abstract class C0325y {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f7648a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f7649b = new HashMap();

    public static void a(Constructor constructor, C0321u uVar) {
        try {
            k.c(constructor.newInstance(new Object[]{uVar}));
            throw new ClassCastException();
        } catch (IllegalAccessException e9) {
            throw new RuntimeException(e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static int b(Class cls) {
        Constructor<?> constructor;
        boolean z9;
        boolean z10;
        boolean z11;
        String str;
        int i6 = 1;
        HashMap hashMap = f7648a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package packageR = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (packageR != null) {
                    str = packageR.getName();
                } else {
                    str = "";
                }
                k.c(str);
                if (str.length() != 0) {
                    k.c(canonicalName);
                    canonicalName = canonicalName.substring(str.length() + 1);
                    k.e(canonicalName, "substring(...)");
                }
                k.c(canonicalName);
                String concat = s.y(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (str.length() != 0) {
                    concat = str + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(new Class[]{cls});
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e9) {
                throw new RuntimeException(e9);
            }
            HashMap hashMap2 = f7649b;
            if (constructor != null) {
                hashMap2.put(cls, b.F(constructor));
            } else {
                C0305d dVar = C0305d.f7618c;
                HashMap hashMap3 = dVar.f7620b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z9 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                z9 = false;
                                break;
                            } else if (((H) declaredMethods[i9].getAnnotation(H.class)) != null) {
                                dVar.a(cls, declaredMethods);
                                z9 = true;
                                break;
                            } else {
                                i9++;
                            }
                        }
                    } catch (NoClassDefFoundError e10) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
                    }
                }
                if (!z9) {
                    Class superclass = cls.getSuperclass();
                    Class<C0321u> cls2 = C0321u.class;
                    if (superclass == null || !cls2.isAssignableFrom(superclass)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        k.c(superclass);
                        if (b(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            k.c(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    c d9 = w.d(cls.getInterfaces());
                    while (true) {
                        if (d9.hasNext()) {
                            Class cls3 = (Class) d9.next();
                            if (cls3 == null || !cls2.isAssignableFrom(cls3)) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                k.c(cls3);
                                if (b(cls3) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls3);
                                k.c(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i6 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i6));
        return i6;
    }
}
