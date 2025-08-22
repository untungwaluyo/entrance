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

public final class n extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f5768e;

    /* renamed from: f  reason: collision with root package name */
    public int f5769f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f5770g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5771h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ List f5772i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(o oVar, String str, List list, d dVar) {
        super(2, dVar);
        this.f5770g = oVar;
        this.f5771h = str;
        this.f5772i = list;
    }

    public final d d(d dVar, Object obj) {
        return new n(this.f5770g, this.f5771h, this.f5772i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5769f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f5770g;
            F f10 = oVar.f5777f;
            this.f5768e = f10;
            this.f5769f = 1;
            obj = oVar.f5773b.d(this.f5771h, this.f5772i, this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f5768e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((n) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
