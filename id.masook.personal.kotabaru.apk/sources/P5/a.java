package P5;

import H7.r;
import L7.d;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.AktivasiUserResponse;
import id.masook.masookpersonal.data.remote.responses.DataAktivasiUser;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4575e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f4576f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f4577g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f4578h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f4579i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(c cVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f4576f = cVar;
        this.f4577g = str;
        this.f4578h = str2;
        this.f4579i = str3;
        this.j = str4;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f4576f, this.f4577g, this.f4578h, this.f4579i, this.j, dVar);
    }

    public final Object g(Object obj) {
        String str;
        DataAktivasiUser dataAktivasiUser;
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f4575e;
        c cVar = this.f4576f;
        if (i6 == 0) {
            c.p(obj);
            cVar.f4584b.h(Boolean.TRUE);
            APIServices aPIServices = cVar.f4583a;
            String str2 = this.f4577g;
            String str3 = this.f4578h;
            String str4 = this.f4579i;
            String str5 = this.j;
            this.f4575e = 1;
            obj = aPIServices.J(str2, str3, str4, str5, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                cVar.f4584b.h(Boolean.FALSE);
                cVar.f4585c.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            cVar.f4584b.h(Boolean.FALSE);
            F f9 = cVar.f4587e;
            AktivasiUserResponse aktivasiUserResponse = (AktivasiUserResponse) p5.f5165b;
            if (aktivasiUserResponse != null) {
                dataAktivasiUser = aktivasiUserResponse.getData();
            } else {
                dataAktivasiUser = null;
            }
            f9.h(dataAktivasiUser);
        } else {
            cVar.f4584b.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            cVar.f4585c.h(str);
        }
        return new f(cVar.f4585c, cVar.f4584b, cVar.f4587e);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
