package l6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R5.e;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20459e;

    /* renamed from: f  reason: collision with root package name */
    public int f20460f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ i f20461g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20462h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(i iVar, String str, d dVar) {
        super(2, dVar);
        this.f20461g = iVar;
        this.f20462h = str;
    }

    public final d d(d dVar, Object obj) {
        return new h(this.f20461g, this.f20462h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20460f;
        if (i6 == 0) {
            c.p(obj);
            i iVar = this.f20461g;
            F f10 = iVar.f20468g;
            this.f20459e = f10;
            this.f20460f = 1;
            e eVar = iVar.f20463b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new R5.d(eVar, this.f20462h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20459e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
