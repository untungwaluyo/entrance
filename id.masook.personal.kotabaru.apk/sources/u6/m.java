package U6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import java.util.List;

public final class m extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f5763e;

    /* renamed from: f  reason: collision with root package name */
    public int f5764f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f5765g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5766h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ List f5767i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(o oVar, String str, List list, d dVar) {
        super(2, dVar);
        this.f5765g = oVar;
        this.f5766h = str;
        this.f5767i = list;
    }

    public final d d(d dVar, Object obj) {
        return new m(this.f5765g, this.f5766h, this.f5767i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5764f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f5765g;
            F f10 = oVar.f5777f;
            this.f5763e = f10;
            this.f5764f = 1;
            obj = oVar.f5774c.a(this.f5766h, this.f5767i, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f5763e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((m) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
