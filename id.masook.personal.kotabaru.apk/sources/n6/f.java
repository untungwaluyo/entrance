package N6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import Q5.h;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f4303e;

    /* renamed from: f  reason: collision with root package name */
    public int f4304f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f4305g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f4306h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f4307i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f4308k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f4309l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ String f4310m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(h hVar, String str, String str2, String str3, String str4, String str5, String str6, d dVar) {
        super(2, dVar);
        this.f4305g = hVar;
        this.f4306h = str;
        this.f4307i = str2;
        this.j = str3;
        this.f4308k = str4;
        this.f4309l = str5;
        this.f4310m = str6;
    }

    public final d d(d dVar, Object obj) {
        return new f(this.f4305g, this.f4306h, this.f4307i, this.j, this.f4308k, this.f4309l, this.f4310m, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f4304f;
        if (i6 == 0) {
            c.p(obj);
            h hVar = this.f4305g;
            F f10 = hVar.f4316c;
            h hVar2 = hVar.f4315b;
            String str = this.f4306h;
            String str2 = this.f4307i;
            String str3 = this.j;
            String str4 = this.f4308k;
            String str5 = this.f4309l;
            String str6 = this.f4310m;
            this.f4303e = f10;
            this.f4304f = 1;
            hVar2.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new Q5.e(hVar2, str, str2, str3, str4, str5, str6, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f4303e;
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
        return ((f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
