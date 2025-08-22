package R8;

import A1.c;
import V3.b;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import q8.C1625I;
import q8.C1654t;

public final class D extends X {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5100d = 1;

    /* renamed from: e  reason: collision with root package name */
    public final Method f5101e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5102f;

    /* renamed from: g  reason: collision with root package name */
    public final C0175k f5103g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f5104h;

    public D(Method method, int i6, C0175k kVar, String str) {
        this.f5101e = method;
        this.f5102f = i6;
        this.f5103g = kVar;
        this.f5104h = str;
    }

    public final void a(M m4, Object obj) {
        C0175k kVar = this.f5103g;
        Object obj2 = this.f5104h;
        int i6 = this.f5102f;
        Method method = this.f5101e;
        switch (this.f5100d) {
            case 0:
                if (obj != null) {
                    try {
                        m4.c((C1654t) obj2, (C1625I) kVar.k(obj));
                        return;
                    } catch (IOException e9) {
                        throw X.o(method, i6, "Unable to convert " + obj + " to RequestBody", e9);
                    }
                } else {
                    return;
                }
            default:
                Map map = (Map) obj;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (str != null) {
                            Object value = entry.getValue();
                            if (value != null) {
                                C1654t tVar = C1654t.f22613b;
                                m4.c(b.I("Content-Disposition", c.k("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2), (C1625I) kVar.k(value));
                            } else {
                                throw X.o(method, i6, c.k("Part map contained null value for key '", str, "'."), new Object[0]);
                            }
                        } else {
                            throw X.o(method, i6, "Part map contained null key.", new Object[0]);
                        }
                    }
                    return;
                }
                throw X.o(method, i6, "Part map was null.", new Object[0]);
        }
    }

    public D(Method method, int i6, C1654t tVar, C0175k kVar) {
        this.f5101e = method;
        this.f5102f = i6;
        this.f5104h = tVar;
        this.f5103g = kVar;
    }
}
