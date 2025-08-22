package P6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import a6.C0269f;
import a6.C0270g;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import java.util.HashMap;
import m8.e;

public final class k extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4618e;

    /* renamed from: f  reason: collision with root package name */
    public int f4619f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ l f4620g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f4621h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ HashMap f4622i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(l lVar, String str, HashMap hashMap, d dVar) {
        super(2, dVar);
        this.f4620g = lVar;
        this.f4621h = str;
        this.f4622i = hashMap;
    }

    public final d d(d dVar, Object obj) {
        return new k(this.f4620g, this.f4621h, this.f4622i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4619f;
        if (i6 == 0) {
            c.p(obj);
            l lVar = this.f4620g;
            F f10 = lVar.f4624c;
            C0270g gVar = lVar.f4623b;
            String str = this.f4621h;
            HashMap hashMap = this.f4622i;
            this.f4618e = f10;
            this.f4619f = 1;
            gVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new C0269f(gVar, hashMap, str, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4618e;
            try {
                c.p(obj);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((k) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
