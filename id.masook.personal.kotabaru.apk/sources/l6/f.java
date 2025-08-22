package l6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R5.b;
import R5.e;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20450e;

    /* renamed from: f  reason: collision with root package name */
    public int f20451f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ i f20452g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20453h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(i iVar, String str, d dVar) {
        super(2, dVar);
        this.f20452g = iVar;
        this.f20453h = str;
    }

    public final d d(d dVar, Object obj) {
        return new f(this.f20452g, this.f20453h, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20451f;
        if (i6 == 0) {
            c.p(obj);
            i iVar = this.f20452g;
            F f10 = iVar.f20469h;
            this.f20450e = f10;
            this.f20451f = 1;
            e eVar = iVar.f20463b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new b(eVar, this.f20453h, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20450e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
