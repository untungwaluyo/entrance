package R5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.Token;
import id.masook.masookpersonal.data.remote.responses.LoginResponse;
import id.masook.masookpersonal.util.security.Security;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5030e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5031f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5032g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5033h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, String str, String str2, d dVar) {
        super(2, dVar);
        this.f5031f = eVar;
        this.f5032g = str;
        this.f5033h = str2;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f5031f, this.f5032g, this.f5033h, dVar);
    }

    public final Object g(Object obj) {
        String str;
        Token token;
        String str2;
        Long l5;
        String str3;
        Token token2;
        Token token3;
        Token token4;
        Token token5;
        a aVar = a.f4149a;
        int i6 = this.f5030e;
        e eVar = this.f5031f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            APIServices aPIServices = eVar.f5037a;
            Security security = Security.f17954a;
            String clientIdNative = security.getClientIdNative();
            String clientSecretNative = security.getClientSecretNative();
            String str4 = this.f5032g;
            String str5 = this.f5033h;
            this.f5030e = 1;
            obj = aPIServices.Q("password", clientIdNative, clientSecretNative, str4, str5, "TEN-M5IJF", this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                com.bumptech.glide.c.p(obj);
            } catch (Exception e9) {
                eVar.f5040d.h(Boolean.FALSE);
                eVar.f5042f.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        C1628L l7 = p5.f5164a;
        Object obj2 = p5.f5165b;
        String str6 = null;
        if (l7.f22492p) {
            eVar.f5040d.h(Boolean.FALSE);
            F f9 = eVar.f5041e;
            LoginResponse loginResponse = (LoginResponse) obj2;
            if (loginResponse != null) {
                token = loginResponse.getToken();
            } else {
                token = null;
            }
            f9.h(token);
            M5.c cVar = eVar.f5039c;
            LoginResponse loginResponse2 = (LoginResponse) obj2;
            if (loginResponse2 == null || (token5 = loginResponse2.getToken()) == null) {
                str2 = null;
            } else {
                str2 = token5.getTokenType();
            }
            LoginResponse loginResponse3 = (LoginResponse) obj2;
            if (loginResponse3 == null || (token4 = loginResponse3.getToken()) == null) {
                l5 = null;
            } else {
                l5 = token4.getExpiresIn();
            }
            String valueOf = String.valueOf(l5);
            LoginResponse loginResponse4 = (LoginResponse) obj2;
            if (loginResponse4 == null || (token3 = loginResponse4.getToken()) == null) {
                str3 = null;
            } else {
                str3 = token3.getAccessToken();
            }
            LoginResponse loginResponse5 = (LoginResponse) obj2;
            if (!(loginResponse5 == null || (token2 = loginResponse5.getToken()) == null)) {
                str6 = token2.getRefreshToken();
            }
            cVar.b(str2, valueOf, str3, str6);
        } else {
            eVar.f5040d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            if (p7 != null) {
                str6 = p7.string();
            }
            JSONObject jSONObject = new JSONObject(String.valueOf(str6));
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            eVar.f5042f.h(str);
        }
        return new g(eVar.f5041e, eVar.f5042f, eVar.f5040d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
