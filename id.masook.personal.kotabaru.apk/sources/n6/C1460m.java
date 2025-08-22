package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import W5.h;
import W5.l;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: n6.m  reason: case insensitive filesystem */
public final class C1460m extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20903e;

    /* renamed from: f  reason: collision with root package name */
    public int f20904f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1465r f20905g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1460m(C1465r rVar, d dVar) {
        super(2, dVar);
        this.f20905g = rVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1460m(this.f20905g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20904f;
        if (i6 == 0) {
            c.p(obj);
            C1465r rVar = this.f20905g;
            F f10 = rVar.f20939t;
            this.f20903e = f10;
            this.f20904f = 1;
            l lVar = rVar.f20922b;
            lVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new h(lVar, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20903e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1460m) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
