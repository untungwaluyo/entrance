package S5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.PostKirimEmailOtpResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5332e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5333f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5334g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, String str, d dVar) {
        super(2, dVar);
        this.f5333f = eVar;
        this.f5334g = str;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f5333f, this.f5334g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        String str;
        Boolean bool;
        a aVar = a.f4149a;
        int i6 = this.f5332e;
        e eVar = this.f5333f;
        if (i6 == 0) {
            c.p(obj);
            APIServices aPIServices = eVar.f5343a;
            String str2 = this.f5334g;
            this.f5332e = 1;
            obj = aPIServices.t(str2, this);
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
            F f10 = eVar.f5346d;
            PostKirimEmailOtpResponse postKirimEmailOtpResponse = (PostKirimEmailOtpResponse) p5.f5165b;
            if (postKirimEmailOtpResponse != null) {
                bool = Boolean.valueOf(postKirimEmailOtpResponse.getStatus());
            } else {
                bool = null;
            }
            f10.h(bool);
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
        return new a(eVar.f5345c, eVar.f5344b, eVar.f5346d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
