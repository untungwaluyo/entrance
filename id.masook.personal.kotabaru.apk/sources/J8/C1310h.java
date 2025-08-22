package j8;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import i8.C1136g;
import i8.C1137h;

/* renamed from: j8.h  reason: case insensitive filesystem */
public final class C1310h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f19749e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f19750f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1311i f19751g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1310h(C1311i iVar, d dVar) {
        super(2, dVar);
        this.f19751g = iVar;
    }

    public final d d(d dVar, Object obj) {
        C1310h hVar = new C1310h(this.f19751g, dVar);
        hVar.f19750f = obj;
        return hVar;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f19749e;
        r rVar = r.f2055a;
        if (i6 == 0) {
            c.p(obj);
            this.f19749e = 1;
            Object b9 = ((C1136g) this.f19751g.f19753e).b((C1137h) this.f19750f, this);
            if (b9 != aVar) {
                b9 = rVar;
            }
            if (b9 == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return rVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1310h) d((d) obj2, (C1137h) obj)).g(r.f2055a);
    }
}
