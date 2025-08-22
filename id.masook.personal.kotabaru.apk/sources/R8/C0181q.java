package R8;

import id.masook.masookpersonal.data.remote.api.APIServices;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: R8.q  reason: case insensitive filesystem */
public final class C0181q {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5198a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f5199b;

    /* renamed from: c  reason: collision with root package name */
    public final List f5200c;

    public C0181q(Object obj, Method method, ArrayList arrayList) {
        this.f5198a = obj;
        this.f5199b = method;
        this.f5200c = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return String.format("%s.%s() %s", new Object[]{APIServices.class.getName(), this.f5199b.getName(), this.f5200c});
    }
}
