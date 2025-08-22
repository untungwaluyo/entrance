package Y1;

import C.c;
import J1.l;
import J1.x;
import V1.d;
import d2.k;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import u.e;
import u.i;

public final class b {

    /* renamed from: c  reason: collision with root package name */
    public static final x f6448c;

    /* renamed from: a  reason: collision with root package name */
    public final e f6449a = new i(0);

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f6450b = new AtomicReference();

    static {
        Class<Object> cls = Object.class;
        Class<Object> cls2 = Object.class;
        Class<Object> cls3 = Object.class;
        Class<Object> cls4 = Object.class;
        f6448c = new x(cls4, cls2, cls3, Collections.singletonList(new l(cls, Object.class, Object.class, Collections.emptyList(), new d(0), (c) null)), (c) null);
    }

    public final void a(Class cls, Class cls2, Class cls3, x xVar) {
        synchronized (this.f6449a) {
            e eVar = this.f6449a;
            k kVar = new k(cls, cls2, cls3);
            if (xVar == null) {
                xVar = f6448c;
            }
            eVar.put(kVar, xVar);
        }
    }
}
