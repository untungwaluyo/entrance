package f0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import com.bumptech.glide.c;

/* renamed from: f0.o  reason: case insensitive filesystem */
public final class C0908o extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f16070e;

    /* JADX WARNING: type inference failed for: r0v0, types: [N7.j, L7.d, f0.o] */
    public final d d(d dVar, Object obj) {
        ? jVar = new j(2, dVar);
        jVar.f16070e = obj;
        return jVar;
    }

    public final Object g(Object obj) {
        c.p(obj);
        return Boolean.valueOf(!(((X) this.f16070e) instanceof N));
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0908o) d((d) obj2, (X) obj)).g(r.f2055a);
    }
}
