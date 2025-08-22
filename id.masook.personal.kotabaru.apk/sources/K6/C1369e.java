package k6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import P5.b;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: k6.e  reason: case insensitive filesystem */
public final class C1369e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20246e;

    /* renamed from: f  reason: collision with root package name */
    public int f20247f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1370f f20248g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20249h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1369e(C1370f fVar, String str, d dVar) {
        super(2, dVar);
        this.f20248g = fVar;
        this.f20249h = str;
    }

    public final d d(d dVar, Object obj) {
        return new C1369e(this.f20248g, this.f20249h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20247f;
        if (i6 == 0) {
            c.p(obj);
            C1370f fVar = this.f20248g;
            F f10 = fVar.f20251c;
            this.f20246e = f10;
            this.f20247f = 1;
            P5.c cVar = fVar.f20250b;
            cVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new b(cVar, this.f20249h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20246e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1369e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
