package N6;

import H7.r;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4295e;

    /* renamed from: f  reason: collision with root package name */
    public int f4296f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f4297g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(h hVar, L7.d dVar) {
        super(2, dVar);
        this.f4297g = hVar;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f4297g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4296f;
        if (i6 == 0) {
            c.p(obj);
            h hVar = this.f4297g;
            F f10 = hVar.f4319f;
            this.f4295e = f10;
            this.f4296f = 1;
            obj = hVar.f4315b.b(this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4295e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
