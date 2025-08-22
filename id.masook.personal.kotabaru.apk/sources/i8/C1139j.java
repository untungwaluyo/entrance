package i8;

import H7.r;
import I0.C0060q;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import j8.s;

/* renamed from: i8.j  reason: case insensitive filesystem */
public final class C1139j extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f17504e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0060q f17505f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1139j(C0060q qVar, d dVar) {
        super(2, dVar);
        this.f17505f = qVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1139j(this.f17505f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f17504e;
        r rVar = r.f2055a;
        if (i6 == 0) {
            c.p(obj);
            this.f17504e = 1;
            Object b9 = this.f17505f.b(s.f19779a, this);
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
        return ((C1139j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
