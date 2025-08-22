package R8;

import java.io.IOException;
import java.lang.reflect.Method;
import q8.C1625I;

public final class z extends X {

    /* renamed from: d  reason: collision with root package name */
    public final Method f5224d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5225e;

    /* renamed from: f  reason: collision with root package name */
    public final C0175k f5226f;

    public z(Method method, int i6, C0175k kVar) {
        this.f5224d = method;
        this.f5225e = i6;
        this.f5226f = kVar;
    }

    public final void a(M m4, Object obj) {
        Method method = this.f5224d;
        int i6 = this.f5225e;
        if (obj != null) {
            try {
                m4.f5130k = (C1625I) this.f5226f.k(obj);
            } catch (IOException e9) {
                throw X.p(method, e9, i6, "Unable to convert " + obj + " to RequestBody", new Object[0]);
            }
        } else {
            throw X.o(method, i6, "Body parameter value must not be null.", new Object[0]);
        }
    }
}
