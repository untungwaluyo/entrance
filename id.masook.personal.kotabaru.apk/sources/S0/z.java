package s0;

import A1.c;
import java.lang.reflect.InvocationTargetException;
import u.i;

public final class z {

    /* renamed from: b  reason: collision with root package name */
    public static final i f23131b = new i(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1689E f23132a;

    public z(C1689E e9) {
        this.f23132a = e9;
    }

    public static Class b(ClassLoader classLoader, String str) {
        i iVar = f23131b;
        i iVar2 = (i) iVar.get(classLoader);
        if (iVar2 == null) {
            iVar2 = new i(0);
            iVar.put(classLoader, iVar2);
        }
        Class cls = (Class) iVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        iVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException(c.k("Unable to instantiate fragment ", str, ": make sure class name exists"), e9);
        } catch (ClassCastException e10) {
            throw new RuntimeException(c.k("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        }
    }

    public final C1709q a(String str) {
        try {
            return (C1709q) c(this.f23132a.f22926t.f23116b.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (InstantiationException e9) {
            throw new RuntimeException(c.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e9);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(c.k("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException(c.k("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(c.k("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e12);
        }
    }
}
