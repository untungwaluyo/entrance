package f0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

/* renamed from: f0.J  reason: case insensitive filesystem */
public final class C0892J extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15972e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f15973f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ M f15974g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0892J(M m4, d dVar) {
        super(2, dVar);
        this.f15974g = m4;
    }

    public final d d(d dVar, Object obj) {
        C0892J j = new C0892J(this.f15974g, dVar);
        j.f15973f = obj;
        return j;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f15972e;
        if (i6 == 0) {
            c.p(obj);
            this.f15972e = 1;
            if (M.d(this.f15974g, (O) this.f15973f, this) == aVar) {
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
        return ((C0892J) d((d) obj2, (O) obj)).g(r.f2055a);
    }
}
