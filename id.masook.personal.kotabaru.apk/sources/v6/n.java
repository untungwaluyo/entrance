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
import q8.C1660z;

public final class n extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23742e;

    /* renamed from: f  reason: collision with root package name */
    public int f23743f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23744g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23745h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f23746i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f23747k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f23748l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ String f23749m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ C1660z f23750n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(o oVar, String str, String str2, String str3, String str4, String str5, String str6, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f23744g = oVar;
        this.f23745h = str;
        this.f23746i = str2;
        this.j = str3;
        this.f23747k = str4;
        this.f23748l = str5;
        this.f23749m = str6;
        this.f23750n = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new n(this.f23744g, this.f23745h, this.f23746i, this.j, this.f23747k, this.f23748l, this.f23749m, this.f23750n, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23743f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23744g;
            F f10 = oVar.f23755E;
            this.f23742e = f10;
            this.f23743f = 1;
            k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new U5.j(kVar, this.f23745h, this.f23746i, this.j, this.f23747k, this.f23748l, this.f23749m, this.f23750n, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23742e;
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
