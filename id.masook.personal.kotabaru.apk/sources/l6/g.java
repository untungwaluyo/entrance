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

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20454e;

    /* renamed from: f  reason: collision with root package name */
    public int f20455f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ i f20456g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20457h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f20458i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(i iVar, String str, String str2, d dVar) {
        super(2, dVar);
        this.f20456g = iVar;
        this.f20457h = str;
        this.f20458i = str2;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f20456g, this.f20457h, this.f20458i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20455f;
        i iVar = this.f20456g;
        if (i6 == 0) {
            c.p(obj);
            F f10 = iVar.f20464c;
            this.f20454e = f10;
            this.f20455f = 1;
            e eVar = iVar.f20463b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            Object z9 = C0966w.z(m8.d.f20640c, new R5.c(eVar, this.f20457h, this.f20458i, (d) null), this);
            if (z9 == aVar) {
                return aVar;
            }
            f9 = f10;
            obj = z9;
        } else if (i6 == 1) {
            f9 = this.f20454e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        iVar.f20467f.k(Boolean.FALSE);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
