package S5;

import H7.r;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.GetVerifikasiOtpResponse;
import id.masook.masookpersonal.data.remote.responses.VerifikasiOtpData;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5340e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5341f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5342g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, String str, L7.d dVar) {
        super(2, dVar);
        this.f5341f = eVar;
        this.f5342g = str;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f5341f, this.f5342g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        String str;
        VerifikasiOtpData verifikasiOtpData;
        a aVar = a.f4149a;
        int i6 = this.f5340e;
        e eVar = this.f5341f;
        if (i6 == 0) {
            c.p(obj);
            APIServices aPIServices = eVar.f5343a;
            String str2 = this.f5342g;
            this.f5340e = 1;
            obj = aPIServices.O(str2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                eVar.f5345c.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
                f9 = eVar.f5344b;
            } catch (Throwable th) {
                eVar.f5344b.h(Boolean.FALSE);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            F f10 = eVar.f5347e;
            GetVerifikasiOtpResponse getVerifikasiOtpResponse = (GetVerifikasiOtpResponse) p5.f5165b;
            if (getVerifikasiOtpResponse != null) {
                verifikasiOtpData = getVerifikasiOtpResponse.getData();
            } else {
                verifikasiOtpData = null;
            }
            f10.h(verifikasiOtpData);
        } else {
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            eVar.f5345c.h(str);
        }
        f9 = eVar.f5344b;
        f9.h(Boolean.FALSE);
        return new g(eVar.f5345c, eVar.f5344b, eVar.f5347e);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
