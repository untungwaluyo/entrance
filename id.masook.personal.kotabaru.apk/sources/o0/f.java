package O0;

import H7.g;
import H7.r;
import K5.z;
import L7.d;
import M7.a;
import N7.j;
import V7.l;
import com.bumptech.glide.c;
import f0.M;
import f0.P;
import f0.W;
import f0.X;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;

public final class f extends j implements l {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4401e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f4402f;

    /* renamed from: g  reason: collision with root package name */
    public Object f4403g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Object f4404h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(z zVar, d dVar, MasookDB_Impl masookDB_Impl) {
        super(1, dVar);
        this.f4403g = masookDB_Impl;
        this.f4404h = zVar;
    }

    public final Object g(Object obj) {
        X x;
        Throwable th;
        switch (this.f4401e) {
            case 0:
                a aVar = a.f4149a;
                int i6 = this.f4402f;
                if (i6 == 0) {
                    c.p(obj);
                    MasookDB_Impl masookDB_Impl = (MasookDB_Impl) this.f4403g;
                    e eVar = new e((z) this.f4404h, (d) null, masookDB_Impl);
                    this.f4402f = 1;
                    obj = masookDB_Impl.u(false, eVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else if (i6 == 1) {
                    c.p(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            default:
                a aVar2 = a.f4149a;
                int i9 = this.f4402f;
                M m4 = (M) this.f4404h;
                if (i9 == 0) {
                    c.p(obj);
                    this.f4402f = 1;
                    obj = M.g(m4, true, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else if (i9 == 1) {
                    try {
                        c.p(obj);
                    } catch (Throwable th2) {
                        W h5 = m4.h();
                        this.f4403g = th2;
                        this.f4402f = 2;
                        Integer a3 = h5.a();
                        if (a3 == aVar2) {
                            return aVar2;
                        }
                        th = th2;
                        obj = a3;
                    }
                } else if (i9 == 2) {
                    th = (Throwable) this.f4403g;
                    c.p(obj);
                    x = new P(th, ((Number) obj).intValue());
                    return new g(x, Boolean.TRUE);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x = (X) obj;
                return new g(x, Boolean.TRUE);
        }
    }

    public final Object invoke(Object obj) {
        d dVar = (d) obj;
        switch (this.f4401e) {
            case 0:
                return new f((z) this.f4404h, dVar, (MasookDB_Impl) this.f4403g).g(r.f2055a);
            default:
                return new f((M) this.f4404h, dVar).g(r.f2055a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(M m4, d dVar) {
        super(1, dVar);
        this.f4404h = m4;
    }
}
