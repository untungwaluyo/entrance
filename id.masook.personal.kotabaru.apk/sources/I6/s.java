package I6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V5.h;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;

public final class s extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f2759e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ y f2760f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(y yVar, d dVar) {
        super(2, dVar);
        this.f2760f = yVar;
    }

    public final d d(d dVar, Object obj) {
        return new s(this.f2760f, dVar);
    }

    public final Object g(Object obj) {
        Object obj2 = a.f4149a;
        int i6 = this.f2759e;
        Object obj3 = r.f2055a;
        if (i6 == 0) {
            c.p(obj);
            h hVar = this.f2760f.f2786b;
            this.f2759e = 1;
            Object clear = ((K5.h) hVar.f6131c.f3172i).clear(this);
            if (clear != obj2) {
                clear = obj3;
            }
            if (clear != obj2) {
                clear = obj3;
            }
            if (clear == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj3;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((s) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
