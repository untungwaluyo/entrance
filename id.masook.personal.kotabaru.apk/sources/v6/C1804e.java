package v6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import U5.k;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: v6.e  reason: case insensitive filesystem */
public final class C1804e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23695e;

    /* renamed from: f  reason: collision with root package name */
    public int f23696f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23697g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23698h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f23699i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f23700k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1804e(o oVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f23697g = oVar;
        this.f23698h = str;
        this.f23699i = str2;
        this.j = str3;
        this.f23700k = str4;
    }

    public final d d(d dVar, Object obj) {
        return new C1804e(this.f23697g, this.f23698h, this.f23699i, this.j, this.f23700k, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23696f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23697g;
            F f10 = oVar.f23779t;
            this.f23695e = f10;
            this.f23696f = 1;
            k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new U5.a(kVar, this.f23698h, this.f23699i, this.j, this.f23700k, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23695e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1804e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
