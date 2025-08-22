package U5;

import H7.r;
import L7.d;
import M7.a;
import R8.P;
import V7.p;
import a.C0252a;
import com.bumptech.glide.c;
import d8.k;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.PostEditAjuanCutiResponse;
import org.json.JSONObject;
import q8.C1624H;
import q8.C1625I;
import q8.C1632P;
import q8.C1659y;
import q8.C1660z;

public final class j extends N7.j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5666e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5667f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5668g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5669h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5670i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f5671k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f5672l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ C1660z f5673m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str, String str2, String str3, String str4, String str5, String str6, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f5667f = kVar;
        this.f5668g = str;
        this.f5669h = str2;
        this.f5670i = str3;
        this.j = str4;
        this.f5671k = str5;
        this.f5672l = str6;
        this.f5673m = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new j(this.f5667f, this.f5668g, this.f5669h, this.f5670i, this.j, this.f5671k, this.f5672l, this.f5673m, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5666e;
        k kVar = this.f5667f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5668g;
            String str2 = this.f5669h;
            int i9 = C1625I.f22463a;
            String str3 = this.f5670i;
            k kVar2 = C1659y.f22632e;
            C1624H e9 = c.e(str3, C0252a.v("text/plain"));
            C1624H e10 = c.e(this.j, C0252a.v("text/plain"));
            C1624H e11 = c.e(this.f5671k, C0252a.v("text/plain"));
            C1624H e12 = c.e(this.f5672l, C0252a.v("text/plain"));
            C1660z zVar = this.f5673m;
            this.f5666e = 1;
            obj = aPIServices.B(str, str2, e9, e10, e11, e12, zVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e13) {
                kVar.f5676c.h(Boolean.FALSE);
                kVar.f5677d.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e13.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            kVar.f5676c.h(Boolean.FALSE);
            PostEditAjuanCutiResponse postEditAjuanCutiResponse = (PostEditAjuanCutiResponse) p5.f5165b;
            if (postEditAjuanCutiResponse != null) {
                kVar.f5685m.h(postEditAjuanCutiResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            kotlin.jvm.internal.k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new u(kVar.f5677d, kVar.f5676c, kVar.f5685m);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
