package Z6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6669e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ APIServices f6670f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f6671g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(APIServices aPIServices, String str, d dVar) {
        super(2, dVar);
        this.f6670f = aPIServices;
        this.f6671g = str;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f6670f, this.f6671g, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f6669e;
        if (i6 == 0) {
            c.p(obj);
            this.f6669e = 1;
            obj = this.f6670f.o(this.f6671g, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
