package f0;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V3.b;
import V7.p;
import com.bumptech.glide.c;
import java.util.List;

/* renamed from: f0.d  reason: case insensitive filesystem */
public final class C0897d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f16030e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f16031f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ List f16032g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0897d(List list, d dVar) {
        super(2, dVar);
        this.f16032g = list;
    }

    public final d d(d dVar, Object obj) {
        C0897d dVar2 = new C0897d(this.f16032g, dVar);
        dVar2.f16031f = obj;
        return dVar2;
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f16030e;
        if (i6 == 0) {
            c.p(obj);
            this.f16030e = 1;
            if (b.a(this.f16032g, (C0904k) this.f16031f, this) == aVar) {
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
        return ((C0897d) d((d) obj2, (C0904k) obj)).g(r.f2055a);
    }
}
