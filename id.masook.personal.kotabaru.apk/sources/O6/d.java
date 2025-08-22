package O6;

import H7.r;
import M7.a;
import N7.j;
import V7.p;
import Z5.e;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import q8.C1660z;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4519e;

    /* renamed from: f  reason: collision with root package name */
    public int f4520f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f4521g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1660z f4522h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, C1660z zVar, L7.d dVar) {
        super(2, dVar);
        this.f4521g = eVar;
        this.f4522h = zVar;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f4521g, this.f4522h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4520f;
        if (i6 == 0) {
            c.p(obj);
            e eVar = this.f4521g;
            F f10 = eVar.f4524c;
            this.f4519e = f10;
            this.f4520f = 1;
            e eVar2 = eVar.f4523b;
            eVar2.getClass();
            m8.e eVar3 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new Z5.c(eVar2, this.f4522h, (L7.d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4519e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
