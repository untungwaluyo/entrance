package N6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import Q5.h;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4298e;

    /* renamed from: f  reason: collision with root package name */
    public int f4299f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f4300g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f4301h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f4302i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(h hVar, int i6, String str, d dVar) {
        super(2, dVar);
        this.f4300g = hVar;
        this.f4301h = i6;
        this.f4302i = str;
    }

    public final d d(d dVar, Object obj) {
        return new e(this.f4300g, this.f4301h, this.f4302i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4299f;
        if (i6 == 0) {
            c.p(obj);
            h hVar = this.f4300g;
            F f10 = hVar.f4316c;
            h hVar2 = hVar.f4315b;
            int i9 = this.f4301h;
            String str = this.f4302i;
            this.f4298e = f10;
            this.f4299f = 1;
            hVar2.getClass();
            m8.e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new Q5.d(hVar2, i9, str, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4298e;
            try {
                c.p(obj);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
