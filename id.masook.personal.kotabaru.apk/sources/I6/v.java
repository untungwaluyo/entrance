package I6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V5.h;
import V7.p;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class v extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f2774e;

    /* renamed from: f  reason: collision with root package name */
    public int f2775f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ y f2776g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f2777h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v(y yVar, int i6, d dVar) {
        super(2, dVar);
        this.f2776g = yVar;
        this.f2777h = i6;
    }

    public final d d(d dVar, Object obj) {
        return new v(this.f2776g, this.f2777h, dVar);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public final Object g(Object obj) {
        F f9;
        Object obj2 = a.f4149a;
        int i6 = this.f2775f;
        if (i6 == 0) {
            c.p(obj);
            y yVar = this.f2776g;
            F f10 = yVar.f2789e;
            this.f2774e = f10;
            this.f2775f = 1;
            h hVar = yVar.f2786b;
            hVar.getClass();
            ? c9 = new C();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new V5.e(hVar, this.f2777h, c9, (d) null), this);
            if (obj == obj2) {
                return obj2;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f2774e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((v) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
