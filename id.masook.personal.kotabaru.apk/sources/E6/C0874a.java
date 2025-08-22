package e6;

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
import id.masook.masookpersonal.data.remote.responses.CheckVersiApiResponse;
import id.masook.masookpersonal.data.remote.responses.Versi;
import org.json.JSONObject;
import q8.C1632P;

/* renamed from: e6.a  reason: case insensitive filesystem */
public final class C0874a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f15879e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0875b f15880f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0874a(C0875b bVar, d dVar) {
        super(2, dVar);
        this.f15880f = bVar;
    }

    public final d d(d dVar, Object obj) {
        return new C0874a(this.f15880f, dVar);
    }

    public final Object g(Object obj) {
        String str;
        Versi data;
        a aVar = a.f4149a;
        int i6 = this.f15879e;
        C0875b bVar = this.f15880f;
        if (i6 == 0) {
            c.p(obj);
            bVar.f15884d.h(Boolean.TRUE);
            APIServices aPIServices = bVar.f15881a;
            this.f15879e = 1;
            obj = aPIServices.w(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                bVar.f15884d.h(Boolean.FALSE);
                bVar.f15883c.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        Object obj2 = null;
        if (p5.f5164a.f22492p) {
            bVar.f15884d.h(Boolean.FALSE);
            F f9 = bVar.f15882b;
            CheckVersiApiResponse checkVersiApiResponse = (CheckVersiApiResponse) p5.f5165b;
            if (!(checkVersiApiResponse == null || (data = checkVersiApiResponse.getData()) == null)) {
                obj2 = data.getVersi();
            }
            f9.h(obj2);
        } else {
            bVar.f15884d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            if (p7 != null) {
                obj2 = p7.string();
            }
            JSONObject jSONObject = new JSONObject(String.valueOf(obj2));
            if (!jSONObject.has("message")) {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            } else if (jSONObject.getInt("code") != 404) {
                str = jSONObject.getString("message");
            } else {
                str = "Pemeriksaan versi mengalami kegagalan, harap coba lagi nanti.";
            }
            bVar.f15883c.h(str);
        }
        return new C0876c(bVar.f15882b, bVar.f15883c, bVar.f15884d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0874a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
