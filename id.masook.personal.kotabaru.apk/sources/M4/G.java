package M4;

import H7.r;
import I0.C0060q;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class G extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f3944e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ L f3945f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(L l5, d dVar) {
        super(2, dVar);
        this.f3945f = l5;
    }

    public final d d(d dVar, Object obj) {
        return new G(this.f3945f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f3944e;
        if (i6 == 0) {
            c.p(obj);
            L l5 = this.f3945f;
            C0060q qVar = l5.f3960d;
            F f9 = new F(l5, 0);
            this.f3944e = 1;
            if (qVar.b(f9, this) == aVar) {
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
        return ((G) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
