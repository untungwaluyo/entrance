package v6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import U5.b;
import U5.k;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import java.util.HashMap;
import m8.e;

/* renamed from: v6.f  reason: case insensitive filesystem */
public final class C1805f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23701e;

    /* renamed from: f  reason: collision with root package name */
    public int f23702f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23703g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23704h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ HashMap f23705i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1805f(o oVar, String str, HashMap hashMap, String str2, d dVar) {
        super(2, dVar);
        this.f23703g = oVar;
        this.f23704h = str;
        this.f23705i = hashMap;
        this.j = str2;
    }

    public final d d(d dVar, Object obj) {
        return new C1805f(this.f23703g, this.f23704h, this.f23705i, this.j, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23702f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23703g;
            F f10 = oVar.f23763c;
            this.f23701e = f10;
            this.f23702f = 1;
            k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new b(kVar, this.f23704h, this.f23705i, this.j, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23701e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1805f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
