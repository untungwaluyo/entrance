package m6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import S5.b;
import S5.e;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

/* renamed from: m6.g  reason: case insensitive filesystem */
public final class C1421g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20578e;

    /* renamed from: f  reason: collision with root package name */
    public int f20579f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j f20580g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20581h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1421g(j jVar, String str, d dVar) {
        super(2, dVar);
        this.f20580g = jVar;
        this.f20581h = str;
    }

    public final d d(d dVar, Object obj) {
        return new C1421g(this.f20580g, this.f20581h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20579f;
        if (i6 == 0) {
            c.p(obj);
            j jVar = this.f20580g;
            F f10 = jVar.f20593c;
            this.f20578e = f10;
            this.f20579f = 1;
            e eVar = jVar.f20592b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new b(eVar, this.f20581h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20578e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1421g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
