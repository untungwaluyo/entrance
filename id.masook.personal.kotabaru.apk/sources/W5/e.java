package W5;

import H7.r;
import L7.d;
import M5.b;
import M7.a;
import N7.j;
import R8.P;
import S4.n;
import V7.p;
import android.content.SharedPreferences;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.responses.DataResponse;
import id.masook.masookpersonal.data.remote.responses.FetchJadwalResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6207e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l f6208f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f6209g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f6210h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f6211i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(l lVar, String str, String str2, String str3, d dVar) {
        super(2, dVar);
        this.f6208f = lVar;
        this.f6209g = str;
        this.f6210h = str2;
        this.f6211i = str3;
    }

    public final d d(d dVar, Object obj) {
        return new e(this.f6208f, this.f6209g, this.f6210h, this.f6211i, dVar);
    }

    public final Object g(Object obj) {
        String str;
        DataResponse dataResponse;
        DataResponse data;
        Organisasi organisasi;
        a aVar = a.f4149a;
        int i6 = this.f6207e;
        l lVar = this.f6208f;
        if (i6 == 0) {
            c.p(obj);
            lVar.f6235d.h(Boolean.TRUE);
            APIServices aPIServices = lVar.f6232a;
            String str2 = this.f6209g;
            String str3 = this.f6210h;
            String str4 = this.f6211i;
            this.f6207e = 1;
            obj = aPIServices.C(str2, str3, str4, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                lVar.f6235d.h(Boolean.FALSE);
                lVar.f6239h.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        C1628L l5 = p5.f5164a;
        int i9 = l5.f22481d;
        Object obj2 = p5.f5165b;
        if (l5.f22492p) {
            lVar.f6235d.h(Boolean.FALSE);
            FetchJadwalResponse fetchJadwalResponse = (FetchJadwalResponse) obj2;
            if (!(fetchJadwalResponse == null || (data = fetchJadwalResponse.getData()) == null || (organisasi = data.getOrganisasi()) == null)) {
                b bVar = lVar.f6234c;
                bVar.getClass();
                String f9 = new n().f(organisasi);
                SharedPreferences.Editor edit = bVar.f4130c.edit();
                edit.putString("organisasi", f9);
                edit.apply();
            }
            F f10 = lVar.f6238g;
            FetchJadwalResponse fetchJadwalResponse2 = (FetchJadwalResponse) obj2;
            Integer num = null;
            if (fetchJadwalResponse2 != null) {
                dataResponse = fetchJadwalResponse2.getData();
            } else {
                dataResponse = null;
            }
            f10.h(dataResponse);
            F f11 = lVar.f6240i;
            FetchJadwalResponse fetchJadwalResponse3 = (FetchJadwalResponse) obj2;
            if (fetchJadwalResponse3 != null) {
                num = fetchJadwalResponse3.getCode();
            }
            f11.h(num);
        } else {
            lVar.f6235d.h(Boolean.FALSE);
            if (String.valueOf(i9).length() > 0) {
                lVar.f6240i.h(new Integer(i9));
            }
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            lVar.f6239h.h(str);
        }
        return new m(lVar.f6236e, lVar.f6237f, lVar.f6238g, lVar.f6240i, lVar.f6239h, lVar.f6235d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
