package U5;

import H7.r;
import L7.d;
import N7.j;
import R8.P;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.GetDaftarAjuanResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5625e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5626f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5627g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5628h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5629i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(k kVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f5626f = kVar;
        this.f5627g = str;
        this.f5628h = str2;
        this.f5629i = str3;
        this.j = str4;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f5626f, this.f5627g, this.f5628h, this.f5629i, this.j, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f5625e;
        k kVar = this.f5626f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5627g;
            String str2 = this.f5628h;
            String str3 = this.f5629i;
            String str4 = this.j;
            this.f5625e = 1;
            obj = aPIServices.H(str, str2, str3, str4, "15", this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                kVar.f5676c.h(Boolean.FALSE);
                kVar.f5677d.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            kVar.f5676c.h(Boolean.FALSE);
            GetDaftarAjuanResponse getDaftarAjuanResponse = (GetDaftarAjuanResponse) p5.f5165b;
            if (getDaftarAjuanResponse != null) {
                kVar.j.h(getDaftarAjuanResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new l(kVar.f5677d, kVar.f5676c, kVar.j);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
