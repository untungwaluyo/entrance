package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import W5.i;
import W5.l;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: n6.n  reason: case insensitive filesystem */
public final class C1461n extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20906e;

    /* renamed from: f  reason: collision with root package name */
    public int f20907f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1465r f20908g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20909h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1461n(C1465r rVar, String str, d dVar) {
        super(2, dVar);
        this.f20908g = rVar;
        this.f20909h = str;
    }

    public final d d(d dVar, Object obj) {
        return new C1461n(this.f20908g, this.f20909h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20907f;
        if (i6 == 0) {
            c.p(obj);
            C1465r rVar = this.f20908g;
            F f10 = rVar.f20924d;
            this.f20906e = f10;
            this.f20907f = 1;
            l lVar = rVar.f20922b;
            lVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new i(lVar, this.f20909h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20906e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1461n) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
