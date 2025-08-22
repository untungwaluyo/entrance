package R5;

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
import id.masook.masookpersonal.data.remote.responses.PostDeleteFCMTokenResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5027e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5028f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5029g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, String str, d dVar) {
        super(2, dVar);
        this.f5028f = eVar;
        this.f5029g = str;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f5028f, this.f5029g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        Boolean bool;
        String str;
        Boolean bool2;
        a aVar = a.f4149a;
        int i6 = this.f5027e;
        e eVar = this.f5028f;
        if (i6 == 0) {
            c.p(obj);
            eVar.f5040d.h(Boolean.TRUE);
            APIServices aPIServices = eVar.f5037a;
            String str2 = this.f5029g;
            this.f5027e = 1;
            obj = aPIServices.M(str2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                eVar.f5042f.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
                f9 = eVar.f5040d;
                bool = Boolean.FALSE;
            } catch (Throwable th) {
                eVar.f5040d.h(Boolean.FALSE);
                eVar.f5038b.m();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            F f10 = eVar.f5044h;
            PostDeleteFCMTokenResponse postDeleteFCMTokenResponse = (PostDeleteFCMTokenResponse) p5.f5165b;
            if (postDeleteFCMTokenResponse != null) {
                bool2 = Boolean.valueOf(postDeleteFCMTokenResponse.getData());
            } else {
                bool2 = null;
            }
            f10.h(bool2);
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
        f9 = eVar.f5040d;
        bool = Boolean.FALSE;
        f9.h(bool);
        eVar.f5038b.m();
        return new a(eVar.f5042f, eVar.f5040d, eVar.f5044h);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
