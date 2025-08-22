package V4;

import A1.c;
import S4.B;
import S4.n;
import S4.z;
import Z4.a;
import a5.C0263a;
import a5.b;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import z.e;

/* renamed from: V4.q  reason: case insensitive filesystem */
public final class C0235q extends B {

    /* renamed from: c  reason: collision with root package name */
    public static final C0233o f6063c = new C0233o(z.f5326a, 1);

    /* renamed from: a  reason: collision with root package name */
    public final n f6064a;

    /* renamed from: b  reason: collision with root package name */
    public final z f6065b;

    public C0235q(n nVar, z zVar) {
        this.f6064a = nVar;
        this.f6065b = zVar;
    }

    public final Object b(C0263a aVar) {
        Object obj;
        String str;
        Serializable serializable;
        boolean z9;
        int z0 = aVar.z0();
        int d9 = e.d(z0);
        if (d9 == 0) {
            aVar.b();
            obj = new ArrayList();
        } else if (d9 != 2) {
            obj = null;
        } else {
            aVar.e();
            obj = new U4.n(true);
        }
        if (obj == null) {
            return d(aVar, z0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.x()) {
                if (obj instanceof Map) {
                    str = aVar.t0();
                } else {
                    str = null;
                }
                int z02 = aVar.z0();
                int d10 = e.d(z02);
                if (d10 == 0) {
                    aVar.b();
                    serializable = new ArrayList();
                } else if (d10 != 2) {
                    serializable = null;
                } else {
                    aVar.e();
                    serializable = new U4.n(true);
                }
                if (serializable != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (serializable == null) {
                    serializable = d(aVar, z02);
                }
                if (obj instanceof List) {
                    ((List) obj).add(serializable);
                } else {
                    ((Map) obj).put(str, serializable);
                }
                if (z9) {
                    arrayDeque.addLast(obj);
                    obj = serializable;
                }
            } else {
                if (obj instanceof List) {
                    aVar.r();
                } else {
                    aVar.t();
                }
                if (arrayDeque.isEmpty()) {
                    return obj;
                }
                obj = arrayDeque.removeLast();
            }
        }
    }

    public final void c(b bVar, Object obj) {
        if (obj == null) {
            bVar.w();
            return;
        }
        Class<?> cls = obj.getClass();
        n nVar = this.f6064a;
        nVar.getClass();
        B c9 = nVar.c(new a(cls));
        if (c9 instanceof C0235q) {
            bVar.n();
            bVar.r();
            return;
        }
        c9.c(bVar, obj);
    }

    public final Serializable d(C0263a aVar, int i6) {
        int d9 = e.d(i6);
        if (d9 == 5) {
            return aVar.x0();
        }
        if (d9 == 6) {
            return this.f6065b.a(aVar);
        }
        if (d9 == 7) {
            return Boolean.valueOf(aVar.p0());
        }
        if (d9 == 8) {
            aVar.v0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: ".concat(c.t(i6)));
    }
}
