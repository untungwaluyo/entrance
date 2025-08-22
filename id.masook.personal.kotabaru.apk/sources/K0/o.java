package K0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import kotlin.jvm.internal.t;

public final class o extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public t f3327e;

    /* renamed from: f  reason: collision with root package name */
    public int f3328f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ t f3329g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ p f3330h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(t tVar, p pVar, d dVar) {
        super(2, dVar);
        this.f3329g = tVar;
        this.f3330h = pVar;
    }

    public final d d(d dVar, Object obj) {
        return new o(this.f3329g, this.f3330h, dVar);
    }

    public final Object g(Object obj) {
        t tVar;
        a aVar = a.f4149a;
        int i6 = this.f3328f;
        if (i6 == 0) {
            c.p(obj);
            t tVar2 = this.f3329g;
            this.f3327e = tVar2;
            this.f3328f = 1;
            Object a3 = this.f3330h.a(this);
            if (a3 == aVar) {
                return aVar;
            }
            tVar = tVar2;
            obj = a3;
        } else if (i6 == 1) {
            tVar = this.f3327e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        tVar.f20330a = obj;
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((o) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
