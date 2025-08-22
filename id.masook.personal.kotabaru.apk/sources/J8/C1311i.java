package j8;

import H7.r;
import L7.b;
import L7.e;
import L7.i;
import M7.a;
import f8.C0964u;
import f8.C0965v;
import f8.C0966w;
import h8.c;
import h8.d;
import h8.v;
import h8.w;
import i8.C1134e;
import i8.C1136g;
import i8.C1137h;
import k8.C1375b;
import kotlin.jvm.internal.k;

/* renamed from: j8.i  reason: case insensitive filesystem */
public final class C1311i extends C1309g {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f19752d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f19753e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1311i(Object obj, i iVar, int i6, d dVar, int i9) {
        super(iVar, i6, dVar);
        this.f19752d = i9;
        this.f19753e = obj;
    }

    public Object b(C1137h hVar, L7.d dVar) {
        Object b9;
        i iVar;
        switch (this.f19752d) {
            case 0:
                r rVar = r.f2055a;
                int i6 = this.f19747b;
                a aVar = a.f4149a;
                if (i6 == -3) {
                    i context = dVar.getContext();
                    Boolean bool = Boolean.FALSE;
                    b bVar = new b(2);
                    i iVar2 = this.f19746a;
                    if (!((Boolean) iVar2.w(bool, bVar)).booleanValue()) {
                        iVar = context.o(iVar2);
                    } else {
                        iVar = C0966w.i(context, iVar2, false);
                    }
                    if (k.a(iVar, context)) {
                        b9 = ((C1136g) this.f19753e).b(hVar, dVar);
                        if (b9 != aVar) {
                            b9 = rVar;
                        }
                        if (b9 != aVar) {
                            return rVar;
                        }
                    } else {
                        e eVar = e.f3821a;
                        if (k.a(iVar.u(eVar), context.u(eVar))) {
                            i context2 = dVar.getContext();
                            if (!(hVar instanceof w) && !(hVar instanceof s)) {
                                hVar = new C1134e(hVar, context2);
                            }
                            b9 = C1305c.a(iVar, hVar, C1375b.m(iVar), new C1310h(this, (L7.d) null), dVar);
                            if (b9 != aVar) {
                                return rVar;
                            }
                        }
                    }
                    return b9;
                }
                b9 = super.b(hVar, dVar);
                if (b9 != aVar) {
                    return rVar;
                }
                return b9;
            default:
                return super.b(hVar, dVar);
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, java.lang.Iterable] */
    public final Object c(w wVar, L7.d dVar) {
        switch (this.f19752d) {
            case 0:
                Object b9 = ((C1136g) this.f19753e).b(new w(wVar), dVar);
                Object obj = a.f4149a;
                Object obj2 = r.f2055a;
                if (b9 != obj) {
                    b9 = obj2;
                }
                if (b9 == obj) {
                    return b9;
                }
                return obj2;
            default:
                w wVar2 = new w(wVar);
                for (C1136g jVar : this.f19753e) {
                    C0966w.q(wVar, (i) null, (C0965v) null, new j(jVar, wVar2, (L7.d) null), 3);
                }
                return r.f2055a;
        }
    }

    public final C1309g d(i iVar, int i6, d dVar) {
        switch (this.f19752d) {
            case 0:
                return new C1311i((C1136g) this.f19753e, iVar, i6, dVar, 0);
            default:
                return new C1311i(this.f19753e, iVar, i6, dVar, 1);
        }
    }

    public v e(C0964u uVar) {
        switch (this.f19752d) {
            case 1:
                C1308f fVar = new C1308f(this, (L7.d) null);
                d dVar = d.f17158a;
                C0965v vVar = C0965v.f16276a;
                v vVar2 = new v(C0966w.r(uVar, this.f19746a), c.a(this.f19747b, dVar, 4));
                vVar2.g0(vVar, vVar2, fVar);
                return vVar2;
            default:
                return super.e(uVar);
        }
    }

    public String toString() {
        switch (this.f19752d) {
            case 0:
                return ((C1136g) this.f19753e) + " -> " + super.toString();
            default:
                return super.toString();
        }
    }
}
