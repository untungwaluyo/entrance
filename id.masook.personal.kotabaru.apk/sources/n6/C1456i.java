package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;

/* renamed from: n6.i  reason: case insensitive filesystem */
public final class C1456i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20887e;

    /* renamed from: f  reason: collision with root package name */
    public int f20888f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1465r f20889g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20890h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1456i(C1465r rVar, String str, d dVar) {
        super(2, dVar);
        this.f20889g = rVar;
        this.f20890h = str;
    }

    public final d d(d dVar, Object obj) {
        return new C1456i(this.f20889g, this.f20890h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20888f;
        if (i6 == 0) {
            c.p(obj);
            C1465r rVar = this.f20889g;
            F f10 = rVar.f20927g;
            this.f20887e = f10;
            this.f20888f = 1;
            obj = rVar.f20922b.b(this.f20890h, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20887e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.k(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1456i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
