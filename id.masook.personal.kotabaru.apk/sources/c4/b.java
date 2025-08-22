package C4;

import D4.c;
import V3.g;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

public final /* synthetic */ class b implements B4.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f563a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f564b;

    public /* synthetic */ b(Object obj, int i6) {
        this.f563a = i6;
        this.f564b = obj;
    }

    public final Object get() {
        switch (this.f563a) {
            case 0:
                return new c((g) this.f564b);
            case 1:
                String str = (String) this.f564b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                    throw new RuntimeException("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e9) {
                    throw new RuntimeException(A1.c.k("Could not instantiate ", str, "."), e9);
                } catch (InstantiationException e10) {
                    throw new RuntimeException(A1.c.k("Could not instantiate ", str, "."), e10);
                } catch (NoSuchMethodException e11) {
                    throw new RuntimeException(A1.c.j("Could not instantiate ", str), e11);
                } catch (InvocationTargetException e12) {
                    throw new RuntimeException(A1.c.j("Could not instantiate ", str), e12);
                }
            default:
                return (ComponentRegistrar) this.f564b;
        }
    }
}
