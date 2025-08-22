package v6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import U5.k;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23715e;

    /* renamed from: f  reason: collision with root package name */
    public int f23716f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23717g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23718h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(o oVar, String str, d dVar) {
        super(2, dVar);
        this.f23717g = oVar;
        this.f23718h = str;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f23717g, this.f23718h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23716f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23717g;
            F f10 = oVar.f23766f;
            this.f23715e = f10;
            this.f23716f = 1;
            k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new U5.e(kVar, this.f23718h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23715e;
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
