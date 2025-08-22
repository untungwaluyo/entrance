package U4;

import W1.u;
import java.lang.reflect.Method;

public final class p extends t {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Method f5619b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f5620c;

    public p(Method method, Object obj) {
        this.f5619b = method;
        this.f5620c = obj;
    }

    public final Object a(Class cls) {
        String a3 = u.a(cls);
        if (a3 == null) {
            return this.f5619b.invoke(this.f5620c, new Object[]{cls});
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(a3));
    }
}
