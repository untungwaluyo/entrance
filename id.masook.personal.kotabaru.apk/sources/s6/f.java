package S6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import b6.C0409a;
import b6.C0410b;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f5364e;

    /* renamed from: f  reason: collision with root package name */
    public int f5365f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ g f5366g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f5367h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5368i;
    public final /* synthetic */ int j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i6, String str, int i9, d dVar) {
        super(2, dVar);
        this.f5366g = gVar;
        this.f5367h = i6;
        this.f5368i = str;
        this.j = i9;
    }

    public final d d(d dVar, Object obj) {
        return new f(this.f5366g, this.f5367h, this.f5368i, this.j, dVar);
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public final Object g(Object obj) {
        F f9;
        Object obj2 = a.f4149a;
        int i6 = this.f5365f;
        if (i6 == 0) {
            c.p(obj);
            g gVar = this.f5366g;
            F f10 = gVar.f5370c;
            this.f5364e = f10;
            this.f5365f = 1;
            C0410b bVar = gVar.f5369b;
            bVar.getClass();
            ? c9 = new C();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new C0409a(bVar, this.f5367h, this.f5368i, this.j, c9, (d) null), this);
            if (obj == obj2) {
                return obj2;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f5364e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
