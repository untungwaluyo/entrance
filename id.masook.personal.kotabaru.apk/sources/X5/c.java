package X5;

import H7.r;
import J5.b;
import K5.h;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import f8.C0964u;
import java.util.List;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f6386e;

    /* renamed from: f  reason: collision with root package name */
    public int f6387f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f6388g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, d dVar) {
        super(2, dVar);
        this.f6388g = eVar;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f6388g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f6387f;
        e eVar = this.f6388g;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            eVar.f6394c.h(Boolean.TRUE);
            F f10 = eVar.f6397f;
            b bVar = eVar.f6393b;
            this.f6386e = f10;
            this.f6387f = 1;
            List all = ((h) bVar.f3167d).getAll();
            if (all == aVar) {
                return aVar;
            }
            f9 = f10;
            obj = all;
        } else if (i6 == 1) {
            f9 = this.f6386e;
            try {
                com.bumptech.glide.c.p(obj);
            } catch (Exception e9) {
                eVar.f6394c.h(Boolean.FALSE);
                eVar.f6395d.h("Ada error pada koneksi database lokal");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return new a(eVar.f6395d, eVar.f6394c, eVar.f6397f);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
