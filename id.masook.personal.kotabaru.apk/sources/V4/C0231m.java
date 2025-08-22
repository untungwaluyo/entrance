package V4;

import A1.c;
import S4.B;
import S4.p;
import S4.q;
import S4.s;
import S4.t;
import S4.u;
import U4.j;
import U4.k;
import U4.l;
import U4.m;
import a5.C0263a;
import a5.b;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;
import z.e;

/* renamed from: V4.m  reason: case insensitive filesystem */
public class C0231m extends B {

    /* renamed from: a  reason: collision with root package name */
    public static final C0231m f6054a = new C0231m();

    private C0231m() {
    }

    public static q d(C0263a aVar, int i6) {
        int d9 = e.d(i6);
        if (d9 == 5) {
            return new u(aVar.x0());
        }
        if (d9 == 6) {
            return new u((Number) new j(aVar.x0()));
        }
        if (d9 == 7) {
            return new u(Boolean.valueOf(aVar.p0()));
        }
        if (d9 == 8) {
            aVar.v0();
            return s.f5323a;
        }
        throw new IllegalStateException("Unexpected token: ".concat(c.t(i6)));
    }

    public static void e(b bVar, q qVar) {
        boolean z9;
        if (qVar == null || (qVar instanceof s)) {
            bVar.w();
            return;
        }
        boolean z10 = qVar instanceof u;
        if (!z10) {
            boolean z11 = qVar instanceof p;
            if (z11) {
                bVar.e();
                if (z11) {
                    Iterator it = ((p) qVar).f5322a.iterator();
                    while (it.hasNext()) {
                        e(bVar, (q) it.next());
                    }
                    bVar.p();
                    return;
                }
                throw new IllegalStateException("Not a JSON Array: " + qVar);
            }
            boolean z12 = qVar instanceof t;
            if (z12) {
                bVar.n();
                if (z12) {
                    Iterator it2 = ((l) ((t) qVar).f5324a.entrySet()).iterator();
                    while (((k) it2).hasNext()) {
                        m b9 = ((k) it2).b();
                        bVar.t((String) b9.getKey());
                        e(bVar, (q) b9.getValue());
                    }
                    bVar.r();
                    return;
                }
                throw new IllegalStateException("Not a JSON Object: " + qVar);
            }
            throw new IllegalArgumentException("Couldn't write " + qVar.getClass());
        } else if (z10) {
            u uVar = (u) qVar;
            Serializable serializable = uVar.f5325a;
            if (serializable instanceof Number) {
                bVar.s0(uVar.c());
            } else if (serializable instanceof Boolean) {
                if (serializable instanceof Boolean) {
                    z9 = ((Boolean) serializable).booleanValue();
                } else {
                    z9 = Boolean.parseBoolean(uVar.a());
                }
                bVar.u0(z9);
            } else {
                bVar.t0(uVar.a());
            }
        } else {
            throw new IllegalStateException("Not a JSON Primitive: " + qVar);
        }
    }

    public final Object b(C0263a aVar) {
        q qVar;
        String str;
        q qVar2;
        boolean z9;
        int z0 = aVar.z0();
        int d9 = e.d(z0);
        if (d9 == 0) {
            aVar.b();
            qVar = new p();
        } else if (d9 != 2) {
            qVar = null;
        } else {
            aVar.e();
            qVar = new t();
        }
        if (qVar == null) {
            return d(aVar, z0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.x()) {
                if (qVar instanceof t) {
                    str = aVar.t0();
                } else {
                    str = null;
                }
                int z02 = aVar.z0();
                int d10 = e.d(z02);
                if (d10 == 0) {
                    aVar.b();
                    qVar2 = new p();
                } else if (d10 != 2) {
                    qVar2 = null;
                } else {
                    aVar.e();
                    qVar2 = new t();
                }
                if (qVar2 != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (qVar2 == null) {
                    qVar2 = d(aVar, z02);
                }
                if (qVar instanceof p) {
                    ((p) qVar).f5322a.add(qVar2);
                } else {
                    ((t) qVar).f5324a.put(str, qVar2);
                }
                if (z9) {
                    arrayDeque.addLast(qVar);
                    qVar = qVar2;
                }
            } else {
                if (qVar instanceof p) {
                    aVar.r();
                } else {
                    aVar.t();
                }
                if (arrayDeque.isEmpty()) {
                    return qVar;
                }
                qVar = (q) arrayDeque.removeLast();
            }
        }
    }

    public final /* bridge */ /* synthetic */ void c(b bVar, Object obj) {
        e(bVar, (q) obj);
    }
}
