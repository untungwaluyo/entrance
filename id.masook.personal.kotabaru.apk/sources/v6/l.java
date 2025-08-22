package v6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import U5.h;
import U5.k;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class l extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23731e;

    /* renamed from: f  reason: collision with root package name */
    public int f23732f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23733g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23734h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f23735i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f23736k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(o oVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f23733g = oVar;
        this.f23734h = str;
        this.f23735i = str2;
        this.j = str3;
        this.f23736k = str4;
    }

    public final d d(d dVar, Object obj) {
        return new l(this.f23733g, this.f23734h, this.f23735i, this.j, this.f23736k, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23732f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23733g;
            F f10 = oVar.f23782w;
            this.f23731e = f10;
            this.f23732f = 1;
            k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new h(kVar, this.f23734h, this.f23735i, this.j, this.f23736k, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23731e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((l) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
