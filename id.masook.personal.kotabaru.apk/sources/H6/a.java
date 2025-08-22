package H6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import q8.C1660z;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2002e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ b f2003f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f2004g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1660z f2005h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(b bVar, int i6, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f2003f = bVar;
        this.f2004g = i6;
        this.f2005h = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f2003f, this.f2004g, this.f2005h, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f2002e;
        if (i6 == 0) {
            c.p(obj);
            b bVar = this.f2003f;
            this.f2002e = 1;
            if (bVar.f2006b.a(this.f2004g, this.f2005h, this) == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
