package U4;

import W1.u;
import java.lang.reflect.Method;

public final class q extends t {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Method f5621b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5622c;

    public q(Method method, int i6) {
        this.f5621b = method;
        this.f5622c = i6;
    }

    public final Object a(Class cls) {
        String a3 = u.a(cls);
        if (a3 == null) {
            return this.f5621b.invoke((Object) null, new Object[]{cls, Integer.valueOf(this.f5622c)});
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(a3));
    }
}
