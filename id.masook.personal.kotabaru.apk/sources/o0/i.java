package O0;

import H7.r;
import K5.z;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4413e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ MasookDB_Impl f4414f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ z f4415g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(z zVar, d dVar, MasookDB_Impl masookDB_Impl) {
        super(2, dVar);
        this.f4414f = masookDB_Impl;
        this.f4415g = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f4415g, dVar, this.f4414f);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f4413e;
        if (i6 == 0) {
            c.p(obj);
            MasookDB_Impl masookDB_Impl = this.f4414f;
            h hVar = new h(this.f4415g, (d) null, masookDB_Impl);
            this.f4413e = 1;
            obj = masookDB_Impl.u(false, hVar, this);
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
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
