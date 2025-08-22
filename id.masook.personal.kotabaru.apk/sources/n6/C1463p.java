package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import c6.b;
import c6.e;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import java.util.HashMap;

/* renamed from: n6.p  reason: case insensitive filesystem */
public final class C1463p extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20915e;

    /* renamed from: f  reason: collision with root package name */
    public int f20916f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1465r f20917g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20918h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ HashMap f20919i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1463p(C1465r rVar, String str, HashMap hashMap, d dVar) {
        super(2, dVar);
        this.f20917g = rVar;
        this.f20918h = str;
        this.f20919i = hashMap;
    }

    public final d d(d dVar, Object obj) {
        return new C1463p(this.f20917g, this.f20918h, this.f20919i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20916f;
        if (i6 == 0) {
            c.p(obj);
            C1465r rVar = this.f20917g;
            F f10 = rVar.f20941v;
            this.f20915e = f10;
            this.f20916f = 1;
            e eVar = rVar.f20923c;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new b(eVar, this.f20919i, this.f20918h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20915e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1463p) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
