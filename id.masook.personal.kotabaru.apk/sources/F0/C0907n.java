package f0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import com.bumptech.glide.c;
import i8.C1137h;

/* renamed from: f0.n  reason: case insensitive filesystem */
public final class C0907n extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f16068e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ M f16069f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0907n(M m4, d dVar) {
        super(2, dVar);
        this.f16069f = m4;
    }

    public final d d(d dVar, Object obj) {
        return new C0907n(this.f16069f, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f16068e;
        if (i6 == 0) {
            c.p(obj);
            this.f16068e = 1;
            if (M.e(this.f16069f, this) == aVar) {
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
        return ((C0907n) d((d) obj2, (C1137h) obj)).g(r.f2055a);
    }
}
