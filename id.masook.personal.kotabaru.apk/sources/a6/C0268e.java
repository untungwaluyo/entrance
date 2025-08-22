package a6;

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
import id.masook.masookpersonal.data.remote.responses.GetSessionTokenResponse;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;

/* renamed from: a6.e  reason: case insensitive filesystem */
public final class C0268e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6734e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0270g f6735f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0268e(C0270g gVar, d dVar) {
        super(2, dVar);
        this.f6735f = gVar;
    }

    public final d d(d dVar, Object obj) {
        return new C0268e(this.f6735f, dVar);
    }

    public final Object g(Object obj) {
        String str;
        a aVar = a.f4149a;
        int i6 = this.f6734e;
        C0270g gVar = this.f6735f;
        if (i6 == 0) {
            c.p(obj);
            gVar.f6744d.h(Boolean.TRUE);
            APIServices aPIServices = gVar.f6742b;
            this.f6734e = 1;
            obj = aPIServices.N(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                gVar.f6744d.h(Boolean.FALSE);
                gVar.f6746f.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        C1628L l5 = p5.f5164a;
        String str2 = null;
        if (l5.f22492p) {
            gVar.f6744d.h(Boolean.FALSE);
            F f9 = gVar.f6747g;
            GetSessionTokenResponse getSessionTokenResponse = (GetSessionTokenResponse) p5.f5165b;
            if (getSessionTokenResponse != null) {
                str2 = getSessionTokenResponse.getData();
            }
            f9.h(str2);
        } else if (l5.f22481d == 502) {
            L8.d.b().e(new Object());
        } else {
            gVar.f6744d.h(Boolean.FALSE);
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
            gVar.f6746f.h(str);
        }
        return new C0264a(gVar.f6746f, gVar.f6744d, gVar.f6747g);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0268e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
