package f0;

import H7.r;
import L7.d;
import N7.j;
import V7.l;
import com.bumptech.glide.c;

/* renamed from: f0.f  reason: case insensitive filesystem */
public final class C0899f extends j implements l {

    /* renamed from: e  reason: collision with root package name */
    public int f16037e;

    public final Object g(Object obj) {
        int i6 = this.f16037e;
        if (i6 == 0) {
            c.p(obj);
            this.f16037e = 1;
            throw null;
        } else if (i6 == 1) {
            c.p(obj);
            return r.f2055a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [N7.j, f0.f] */
    public final Object invoke(Object obj) {
        ? jVar = new j(1, (d) obj);
        r rVar = r.f2055a;
        jVar.g(rVar);
        return rVar;
    }
}
