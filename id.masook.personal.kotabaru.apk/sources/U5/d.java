package U5;

import H7.r;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.GetKategoriCutiResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5639e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5640f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5641g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(k kVar, String str, L7.d dVar) {
        super(2, dVar);
        this.f5640f = kVar;
        this.f5641g = str;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f5640f, this.f5641g, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5639e;
        k kVar = this.f5640f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5641g;
            this.f5639e = 1;
            obj = aPIServices.l(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                kVar.f5677d.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
                f9 = kVar.f5676c;
            } catch (Throwable th) {
                kVar.f5676c.h(Boolean.FALSE);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            GetKategoriCutiResponse getKategoriCutiResponse = (GetKategoriCutiResponse) p5.f5165b;
            if (getKategoriCutiResponse != null) {
                kVar.f5680g.h(getKategoriCutiResponse);
            }
        } else {
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        f9 = kVar.f5676c;
        f9.h(Boolean.FALSE);
        return new o(kVar.f5677d, kVar.f5676c, kVar.f5680g);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
