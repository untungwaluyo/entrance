package Q5;

import H7.r;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.GetAktivitasResponse;
import id.masook.masookpersonal.data.remote.responses.List;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4826e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ h f4827f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f4828g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f4829h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(h hVar, int i6, String str, L7.d dVar) {
        super(2, dVar);
        this.f4827f = hVar;
        this.f4828g = i6;
        this.f4829h = str;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f4827f, this.f4828g, this.f4829h, dVar);
    }

    public final Object g(Object obj) {
        String str;
        a aVar = a.f4149a;
        int i6 = this.f4826e;
        h hVar = this.f4827f;
        if (i6 == 0) {
            c.p(obj);
            hVar.f4856c.h(Boolean.TRUE);
            APIServices aPIServices = hVar.f4854a;
            int i9 = this.f4828g;
            String str2 = this.f4829h;
            this.f4826e = 1;
            obj = aPIServices.G(i9, str2, 5, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                hVar.f4856c.h(Boolean.FALSE);
                hVar.f4858e.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            F f9 = hVar.f4859f;
            Object obj2 = p5.f5165b;
            k.c(obj2);
            List data = ((GetAktivitasResponse) obj2).getData();
            k.c(data);
            f9.h(data.getAktivitass());
            hVar.f4856c.h(Boolean.FALSE);
        } else {
            hVar.f4856c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            hVar.f4858e.h(str);
        }
        return new j(hVar.f4859f, hVar.f4857d, hVar.f4858e, hVar.f4856c);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
