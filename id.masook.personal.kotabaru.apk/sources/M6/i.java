package m6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import S5.e;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20588e;

    /* renamed from: f  reason: collision with root package name */
    public int f20589f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j f20590g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20591h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str, d dVar) {
        super(2, dVar);
        this.f20590g = jVar;
        this.f20591h = str;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f20590g, this.f20591h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20589f;
        if (i6 == 0) {
            c.p(obj);
            j jVar = this.f20590g;
            F f10 = jVar.f20597g;
            this.f20588e = f10;
            this.f20589f = 1;
            e eVar = jVar.f20592b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new S5.d(eVar, this.f20591h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20588e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
