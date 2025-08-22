package j8;

import I7.n;
import L7.i;
import L7.j;
import M7.a;
import Q2.e;
import V7.l;
import f8.C0964u;
import f8.C0965v;
import f8.C0966w;
import h8.c;
import h8.d;
import h8.v;
import h8.w;
import i8.C1136g;
import i8.C1137h;
import java.util.ArrayList;
import k8.r;
import kotlin.jvm.internal.k;

/* renamed from: j8.g  reason: case insensitive filesystem */
public abstract class C1309g implements q {

    /* renamed from: a  reason: collision with root package name */
    public final i f19746a;

    /* renamed from: b  reason: collision with root package name */
    public final int f19747b;

    /* renamed from: c  reason: collision with root package name */
    public final d f19748c;

    public C1309g(i iVar, int i6, d dVar) {
        this.f19746a = iVar;
        this.f19747b = i6;
        this.f19748c = dVar;
    }

    public final C1136g a(i iVar, int i6, d dVar) {
        i iVar2 = this.f19746a;
        i o5 = iVar.o(iVar2);
        d dVar2 = d.f17158a;
        d dVar3 = this.f19748c;
        int i9 = this.f19747b;
        if (dVar == dVar2) {
            if (i9 != -3) {
                if (i6 != -3) {
                    if (i9 != -2) {
                        if (i6 != -2) {
                            i6 += i9;
                            if (i6 < 0) {
                                i6 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i6 = i9;
            }
            dVar = dVar3;
        }
        if (k.a(o5, iVar2) && i6 == i9 && dVar == dVar3) {
            return this;
        }
        return d(o5, i6, dVar);
    }

    public Object b(C1137h hVar, L7.d dVar) {
        C1307e eVar = new C1307e(hVar, this, (L7.d) null);
        r rVar = new r(dVar, dVar.getContext());
        Object A9 = e.A(rVar, true, rVar, eVar);
        if (A9 == a.f4149a) {
            return A9;
        }
        return H7.r.f2055a;
    }

    public abstract Object c(w wVar, L7.d dVar);

    public abstract C1309g d(i iVar, int i6, d dVar);

    public v e(C0964u uVar) {
        int i6 = this.f19747b;
        if (i6 == -3) {
            i6 = -2;
        }
        C0965v vVar = C0965v.f16278c;
        C1308f fVar = new C1308f(this, (L7.d) null);
        v vVar2 = new v(C0966w.r(uVar, this.f19746a), c.a(i6, this.f19748c, 4));
        vVar2.g0(vVar, vVar2, fVar);
        return vVar2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        j jVar = j.f3822a;
        i iVar = this.f19746a;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i6 = this.f19747b;
        if (i6 != -3) {
            arrayList.add("capacity=" + i6);
        }
        d dVar = d.f17158a;
        d dVar2 = this.f19748c;
        if (dVar2 != dVar) {
            arrayList.add("onBufferOverflow=" + dVar2);
        }
        return getClass().getSimpleName() + '[' + n.b0(arrayList, ", ", (String) null, (String) null, (l) null, 62) + ']';
    }
}
