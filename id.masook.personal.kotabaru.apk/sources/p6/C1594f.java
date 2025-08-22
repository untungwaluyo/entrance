package p6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import X5.e;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

/* renamed from: p6.f  reason: case insensitive filesystem */
public final class C1594f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f22217e;

    /* renamed from: f  reason: collision with root package name */
    public int f22218f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1596h f22219g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1594f(C1596h hVar, d dVar) {
        super(2, dVar);
        this.f22219g = hVar;
    }

    public final d d(d dVar, Object obj) {
        return new C1594f(this.f22219g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f22218f;
        if (i6 == 0) {
            c.p(obj);
            C1596h hVar = this.f22219g;
            F f10 = hVar.f22229g;
            this.f22217e = f10;
            this.f22218f = 1;
            e eVar = hVar.f22224b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new X5.c(eVar, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f22217e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1594f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
