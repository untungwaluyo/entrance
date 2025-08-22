package S5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5335e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f5336f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5337g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5338h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5339i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f5336f = eVar;
        this.f5337g = str;
        this.f5338h = str2;
        this.f5339i = str3;
        this.j = str4;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f5336f, this.f5337g, this.f5338h, this.f5339i, this.j, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        String str;
        a aVar = a.f4149a;
        int i6 = this.f5335e;
        e eVar = this.f5336f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            APIServices aPIServices = eVar.f5343a;
            String str2 = this.f5337g;
            String str3 = this.f5338h;
            String str4 = this.f5339i;
            String str5 = this.j;
            this.f5335e = 1;
            obj = aPIServices.z(str2, str3, str4, str5, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                com.bumptech.glide.c.p(obj);
            } catch (Exception e9) {
                eVar.f5345c.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
                f9 = eVar.f5344b;
            } catch (Throwable th) {
                eVar.f5344b.h(Boolean.FALSE);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            eVar.f5348f.h(p5.f5165b);
        } else {
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            eVar.f5345c.h(str);
        }
        f9 = eVar.f5344b;
        f9.h(Boolean.FALSE);
        return new f(eVar.f5345c, eVar.f5344b, eVar.f5348f);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
