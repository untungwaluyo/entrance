package U5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import a.C0252a;
import com.bumptech.glide.c;
import d8.k;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.PostAjukanCutiResponse;
import org.json.JSONObject;
import q8.C1624H;
import q8.C1625I;
import q8.C1632P;
import q8.C1659y;
import q8.C1660z;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5649e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5650f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5651g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5652h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5653i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f5654k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ C1660z f5655l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(k kVar, String str, String str2, String str3, String str4, String str5, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f5650f = kVar;
        this.f5651g = str;
        this.f5652h = str2;
        this.f5653i = str3;
        this.j = str4;
        this.f5654k = str5;
        this.f5655l = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f5650f, this.f5651g, this.f5652h, this.f5653i, this.j, this.f5654k, this.f5655l, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5649e;
        k kVar = this.f5650f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5651g;
            int i9 = C1625I.f22463a;
            String str2 = this.f5652h;
            k kVar2 = C1659y.f22632e;
            C1624H e9 = c.e(str2, C0252a.v("text/plain"));
            C1624H e10 = c.e(this.f5653i, C0252a.v("text/plain"));
            C1624H e11 = c.e(this.j, C0252a.v("text/plain"));
            C1624H e12 = c.e(this.f5654k, C0252a.v("text/plain"));
            C1660z zVar = this.f5655l;
            this.f5649e = 1;
            obj = aPIServices.v(str, e9, e10, e11, e12, zVar, this);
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
            PostAjukanCutiResponse postAjukanCutiResponse = (PostAjukanCutiResponse) p5.f5165b;
            if (postAjukanCutiResponse != null) {
                kVar.f5681h.h(postAjukanCutiResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            kotlin.jvm.internal.k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new r(kVar.f5677d, kVar.f5676c, kVar.f5681h);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
