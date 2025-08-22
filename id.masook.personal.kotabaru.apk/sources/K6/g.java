package K6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import T5.b;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f3598e;

    /* renamed from: f  reason: collision with root package name */
    public int f3599f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f3600g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f3601h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(h hVar, String str, d dVar) {
        super(2, dVar);
        this.f3600g = hVar;
        this.f3601h = str;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f3600g, this.f3601h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f3599f;
        h hVar = this.f3600g;
        if (i6 == 0) {
            c.p(obj);
            F f10 = hVar.f3603c;
            this.f3598e = f10;
            this.f3599f = 1;
            b bVar = hVar.f3602b;
            bVar.getClass();
            e eVar = f8.F.f16199a;
            Object z9 = C0966w.z(m8.d.f20640c, new T5.a(bVar, (d) null), this);
            if (z9 == aVar) {
                return aVar;
            }
            f9 = f10;
            obj = z9;
        } else if (i6 == 1) {
            f9 = this.f3598e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        hVar.f3606f.k(Boolean.FALSE);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
