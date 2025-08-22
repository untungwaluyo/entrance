package T5;

import H7.r;
import L7.d;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.Data;
import id.masook.masookpersonal.data.remote.responses.ListOrganisasiResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5492e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ b f5493f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(b bVar, d dVar) {
        super(2, dVar);
        this.f5493f = bVar;
    }

    public final d d(d dVar, Object obj) {
        return new a(this.f5493f, dVar);
    }

    public final Object g(Object obj) {
        String str;
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f5492e;
        b bVar = this.f5493f;
        if (i6 == 0) {
            c.p(obj);
            bVar.f5495b.h(Boolean.TRUE);
            APIServices aPIServices = bVar.f5494a;
            this.f5492e = 1;
            obj = aPIServices.F(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                bVar.f5495b.h(Boolean.FALSE);
                bVar.f5497d.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            bVar.f5495b.h(Boolean.FALSE);
            F f9 = bVar.f5496c;
            Object obj2 = p5.f5165b;
            k.c(obj2);
            Data data = ((ListOrganisasiResponse) obj2).getData();
            k.c(data);
            f9.h(data.getOrganisasis());
        } else {
            bVar.f5495b.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            bVar.f5497d.h(str);
        }
        return new c(bVar.f5496c, bVar.f5497d, bVar.f5495b);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
