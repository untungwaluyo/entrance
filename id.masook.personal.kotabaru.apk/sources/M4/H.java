package M4;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.q;
import com.bumptech.glide.c;
import f0.M;
import h0.C1017c;
import i8.C1137h;
import j0.b;

public final class H extends j implements q {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3946e;

    /* renamed from: f  reason: collision with root package name */
    public int f3947f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ Object f3948g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(int i6, d dVar, int i9) {
        super(i6, dVar);
        this.f3946e = i9;
    }

    public final Object a(Object obj, Object obj2, Object obj3) {
        switch (this.f3946e) {
            case 0:
                Throwable th = (Throwable) obj2;
                H h5 = new H(3, (d) obj3, 0);
                h5.f3948g = (C1137h) obj;
                return h5.g(r.f2055a);
            case 1:
                C1137h hVar = (C1137h) obj;
                Throwable th2 = (Throwable) obj2;
                return new H((M) this.f3948g, (d) obj3).g(r.f2055a);
            default:
                ((Boolean) obj2).getClass();
                H h9 = new H(3, (d) obj3, 2);
                h9.f3948g = (C1017c) obj;
                return h9.g(r.f2055a);
        }
    }

    public final Object g(Object obj) {
        switch (this.f3946e) {
            case 0:
                a aVar = a.f4149a;
                int i6 = this.f3947f;
                if (i6 == 0) {
                    c.p(obj);
                    b bVar = new b(true);
                    this.f3948g = null;
                    this.f3947f = 1;
                    if (((C1137h) this.f3948g).c(bVar, this) == aVar) {
                        return aVar;
                    }
                } else if (i6 == 1) {
                    c.p(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return r.f2055a;
            case 1:
                a aVar2 = a.f4149a;
                int i9 = this.f3947f;
                if (i9 == 0) {
                    c.p(obj);
                    this.f3947f = 1;
                    if (M.c((M) this.f3948g, this) == aVar2) {
                        return aVar2;
                    }
                } else if (i9 == 1) {
                    c.p(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return r.f2055a;
            default:
                a aVar3 = a.f4149a;
                int i10 = this.f3947f;
                if (i10 == 0) {
                    c.p(obj);
                    C1017c cVar = (C1017c) this.f3948g;
                    this.f3947f = 1;
                    cVar.getClass();
                    obj = C1017c.a(cVar, this);
                    if (obj == aVar3) {
                        return aVar3;
                    }
                } else if (i10 == 1) {
                    c.p(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H(M m4, d dVar) {
        super(3, dVar);
        this.f3946e = 1;
        this.f3948g = m4;
    }
}
