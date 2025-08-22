package U4;

import W1.u;
import java.lang.reflect.Method;

public final class r extends t {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Method f5623b;

    public r(Method method) {
        this.f5623b = method;
    }

    public final Object a(Class cls) {
        String a3 = u.a(cls);
        if (a3 == null) {
            return this.f5623b.invoke((Object) null, new Object[]{cls, Object.class});
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(a3));
    }
}
