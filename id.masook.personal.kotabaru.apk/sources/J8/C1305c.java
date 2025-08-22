package j8;

import L7.d;
import L7.i;
import L7.j;
import N7.a;
import N7.c;
import N7.h;
import V7.p;
import k8.C1375b;
import k8.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;

/* renamed from: j8.c  reason: case insensitive filesystem */
public abstract class C1305c {

    /* renamed from: a  reason: collision with root package name */
    public static final d[] f19736a = new d[0];

    /* renamed from: b  reason: collision with root package name */
    public static final u f19737b = new u("NULL", 0);

    /* renamed from: c  reason: collision with root package name */
    public static final u f19738c = new u("UNINITIALIZED", 0);

    /* JADX INFO: finally extract failed */
    public static final Object a(i iVar, Object obj, Object obj2, p pVar, d dVar) {
        Object obj3;
        Object obj4;
        Object n5 = C1375b.n(iVar, obj2);
        try {
            x xVar = new x(dVar, iVar);
            if (!(pVar instanceof a)) {
                k.f(pVar, "<this>");
                i context = xVar.getContext();
                if (context == j.f3822a) {
                    obj4 = new h(xVar);
                } else {
                    obj4 = new c(xVar, context);
                }
                w.b(2, pVar);
                obj3 = pVar.invoke(obj, obj4);
            } else {
                w.b(2, pVar);
                obj3 = pVar.invoke(obj, xVar);
            }
            C1375b.g(iVar, n5);
            if (obj3 == M7.a.f4149a) {
                k.f(dVar, "frame");
            }
            return obj3;
        } catch (Throwable th) {
            C1375b.g(iVar, n5);
            throw th;
        }
    }
}
