package K0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import kotlin.jvm.internal.t;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f3293e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ p f3294f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ t f3295g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(p pVar, t tVar, d dVar) {
        super(2, dVar);
        this.f3294f = pVar;
        this.f3295g = tVar;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f3294f, this.f3295g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f3293e;
        if (i6 == 0) {
            c.p(obj);
            Object obj2 = this.f3295g.f20330a;
            this.f3293e = 1;
            obj = this.f3294f.invoke(obj2, this);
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
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
