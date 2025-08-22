package R5;

import H7.r;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.PostStoreFCMTokenResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5034e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5035f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5036g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, String str, L7.d dVar) {
        super(2, dVar);
        this.f5035f = eVar;
        this.f5036g = str;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f5035f, this.f5036g, dVar);
    }

    public final Object g(Object obj) {
        String str;
        Boolean bool;
        a aVar = a.f4149a;
        int i6 = this.f5034e;
        e eVar = this.f5035f;
        if (i6 == 0) {
            c.p(obj);
            eVar.f5040d.h(Boolean.TRUE);
            APIServices aPIServices = eVar.f5037a;
            String str2 = this.f5036g;
            this.f5034e = 1;
            obj = aPIServices.o(str2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                eVar.f5040d.h(Boolean.FALSE);
                eVar.f5042f.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            F f9 = eVar.f5043g;
            PostStoreFCMTokenResponse postStoreFCMTokenResponse = (PostStoreFCMTokenResponse) p5.f5165b;
            if (postStoreFCMTokenResponse != null) {
                bool = Boolean.valueOf(postStoreFCMTokenResponse.getData());
            } else {
                bool = null;
            }
            f9.h(bool);
        } else {
            eVar.f5040d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            eVar.f5042f.h(str);
        }
        return new h(eVar.f5042f, eVar.f5040d, eVar.f5043g);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
