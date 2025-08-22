package Q5;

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
import id.masook.masookpersonal.data.remote.responses.PostAktivitasResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4830e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ h f4831f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f4832g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f4833h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f4834i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f4835k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f4836l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(h hVar, String str, String str2, String str3, String str4, String str5, String str6, d dVar) {
        super(2, dVar);
        this.f4831f = hVar;
        this.f4832g = str;
        this.f4833h = str2;
        this.f4834i = str3;
        this.j = str4;
        this.f4835k = str5;
        this.f4836l = str6;
    }

    public final d d(d dVar, Object obj) {
        return new e(this.f4831f, this.f4832g, this.f4833h, this.f4834i, this.j, this.f4835k, this.f4836l, dVar);
    }

    public final Object g(Object obj) {
        String str;
        a aVar = a.f4149a;
        int i6 = this.f4830e;
        h hVar = this.f4831f;
        if (i6 == 0) {
            c.p(obj);
            hVar.f4856c.h(Boolean.TRUE);
            APIServices aPIServices = hVar.f4854a;
            String str2 = this.f4832g;
            String str3 = this.f4833h;
            String str4 = this.f4834i;
            String str5 = this.j;
            String str6 = this.f4835k;
            String str7 = this.f4836l;
            this.f4830e = 1;
            obj = aPIServices.I(str2, str3, str4, str5, str6, str7, "0", this);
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
            F f9 = hVar.f4857d;
            Object obj2 = p5.f5165b;
            k.c(obj2);
            f9.h(((PostAktivitasResponse) obj2).getCode());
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
        return ((e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
