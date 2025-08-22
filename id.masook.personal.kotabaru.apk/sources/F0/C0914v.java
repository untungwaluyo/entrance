package f0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.l;
import com.bumptech.glide.c;

/* renamed from: f0.v  reason: case insensitive filesystem */
public final class C0914v extends j implements l {

    /* renamed from: e  reason: collision with root package name */
    public int f16089e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0887E f16090f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0914v(C0887E e9, d dVar) {
        super(1, dVar);
        this.f16090f = e9;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f16089e;
        if (i6 == 0) {
            c.p(obj);
            this.f16089e = 1;
            obj = this.f16090f.invoke(this);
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

    public final Object invoke(Object obj) {
        return new C0914v(this.f16090f, (d) obj).g(r.f2055a);
    }
}
