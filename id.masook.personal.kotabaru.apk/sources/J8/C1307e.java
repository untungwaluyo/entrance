package j8;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import h8.v;
import i8.C1124C;
import i8.C1137h;

/* renamed from: j8.e  reason: case insensitive filesystem */
public final class C1307e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19739e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f19740f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1137h f19741g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1309g f19742h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1307e(C1137h hVar, C1309g gVar, d dVar) {
        super(2, dVar);
        this.f19741g = hVar;
        this.f19742h = gVar;
    }

    public final d d(d dVar, Object obj) {
        C1307e eVar = new C1307e(this.f19741g, this.f19742h, dVar);
        eVar.f19740f = obj;
        return eVar;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19739e;
        r rVar = r.f2055a;
        if (i6 == 0) {
            c.p(obj);
            v e9 = this.f19742h.e((C0964u) this.f19740f);
            this.f19739e = 1;
            Object f9 = C1124C.f(this.f19741g, e9, true, this);
            if (f9 != aVar) {
                f9 = rVar;
            }
            if (f9 == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return rVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1307e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
