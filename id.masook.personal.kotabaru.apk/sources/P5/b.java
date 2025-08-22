package P5;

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
import id.masook.masookpersonal.data.remote.responses.CheckTokenAktivasiResponse;
import id.masook.masookpersonal.data.remote.responses.DataTokenAktivasi;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4580e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f4581f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f4582g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(c cVar, String str, d dVar) {
        super(2, dVar);
        this.f4581f = cVar;
        this.f4582g = str;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f4581f, this.f4582g, dVar);
    }

    public final Object g(Object obj) {
        String str;
        DataTokenAktivasi dataTokenAktivasi;
        a aVar = a.f4149a;
        int i6 = this.f4580e;
        c cVar = this.f4581f;
        if (i6 == 0) {
            c.p(obj);
            cVar.f4584b.h(Boolean.TRUE);
            APIServices aPIServices = cVar.f4583a;
            String str2 = this.f4582g;
            this.f4580e = 1;
            obj = aPIServices.p(str2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                cVar.f4584b.h(Boolean.FALSE);
                cVar.f4585c.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            cVar.f4584b.h(Boolean.FALSE);
            F f9 = cVar.f4586d;
            CheckTokenAktivasiResponse checkTokenAktivasiResponse = (CheckTokenAktivasiResponse) p5.f5165b;
            if (checkTokenAktivasiResponse != null) {
                dataTokenAktivasi = checkTokenAktivasiResponse.getData();
            } else {
                dataTokenAktivasi = null;
            }
            f9.h(dataTokenAktivasi);
        } else {
            cVar.f4584b.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            cVar.f4585c.h(str);
        }
        return new e(cVar.f4585c, cVar.f4584b, cVar.f4586d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
