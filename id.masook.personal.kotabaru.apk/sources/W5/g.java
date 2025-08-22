package W5;

import H7.r;
import L7.d;
import M5.b;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import android.content.SharedPreferences;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.GetLicenseTextResponse;
import id.masook.masookpersonal.data.remote.responses.LicenseTextData;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;

public final class g extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6215e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l f6216f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(l lVar, d dVar) {
        super(2, dVar);
        this.f6216f = lVar;
    }

    public final d d(d dVar, Object obj) {
        return new g(this.f6216f, dVar);
    }

    public final Object g(Object obj) {
        String str;
        LicenseTextData data;
        LicenseTextData data2;
        String key;
        String tglExpired;
        a aVar = a.f4149a;
        int i6 = this.f6215e;
        l lVar = this.f6216f;
        if (i6 == 0) {
            c.p(obj);
            lVar.f6235d.h(Boolean.TRUE);
            APIServices aPIServices = lVar.f6232a;
            this.f6215e = 1;
            obj = aPIServices.h(this);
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
        Object obj2 = p5.f5165b;
        String str2 = null;
        if (l5.f22492p) {
            lVar.f6235d.h(Boolean.FALSE);
            GetLicenseTextResponse getLicenseTextResponse = (GetLicenseTextResponse) obj2;
            b bVar = lVar.f6234c;
            if (getLicenseTextResponse != null) {
                LicenseTextData data3 = getLicenseTextResponse.getData();
                if (!(data3 == null || (tglExpired = data3.getTglExpired()) == null)) {
                    bVar.getClass();
                    SharedPreferences.Editor edit = bVar.f4130c.edit();
                    edit.putString("licenseExpired", tglExpired);
                    edit.apply();
                }
            }
            GetLicenseTextResponse getLicenseTextResponse2 = (GetLicenseTextResponse) obj2;
            if (!(getLicenseTextResponse2 == null || (data2 = getLicenseTextResponse2.getData()) == null || (key = data2.getKey()) == null)) {
                bVar.getClass();
                SharedPreferences.Editor edit2 = bVar.f4130c.edit();
                edit2.putString("licenseText", key);
                edit2.apply();
            }
            F f9 = lVar.j;
            GetLicenseTextResponse getLicenseTextResponse3 = (GetLicenseTextResponse) obj2;
            if (!(getLicenseTextResponse3 == null || (data = getLicenseTextResponse3.getData()) == null)) {
                str2 = data.getKey();
            }
            f9.h(str2);
        } else {
            lVar.f6235d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            if (p7 != null) {
                str2 = p7.string();
            }
            JSONObject jSONObject = new JSONObject(String.valueOf(str2));
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            lVar.f6239h.h(str);
        }
        return new a(lVar.f6239h, lVar.f6235d, lVar.j);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
