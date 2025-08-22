package Z5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import W6.f;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.responses.DataAuthenticate2D;
import id.masook.masookpersonal.data.remote.responses.PostAuthenticate2DResponse;
import java.util.HashMap;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;
import q8.C1660z;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6656e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f6657f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1660z f6658g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f6657f = eVar;
        this.f6658g = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f6657f, this.f6658g, dVar);
    }

    public final Object g(Object obj) {
        String string;
        String str;
        DataAuthenticate2D data;
        Integer num;
        a aVar = a.f4149a;
        int i6 = this.f6656e;
        e eVar = this.f6657f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            eVar.f6665d.h(Boolean.TRUE);
            HashMap hashMap = new HashMap();
            f fVar = eVar.f6664c;
            User i9 = eVar.f6663b.i();
            if (i9 != null) {
                num = i9.getUserId();
            } else {
                num = null;
            }
            String valueOf = String.valueOf(num);
            fVar.getClass();
            hashMap.put("user_id", f.a(valueOf));
            APIServices aPIServices = eVar.f6662a;
            C1660z zVar = this.f6658g;
            this.f6656e = 1;
            obj = aPIServices.a(hashMap, zVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                com.bumptech.glide.c.p(obj);
            } catch (Exception e9) {
                e9.printStackTrace();
                eVar.f6665d.h(Boolean.FALSE);
                eVar.f6666e.h("Terjadi kesalahan pada sistem, harap coba beberapa saat lagi");
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        C1628L l5 = p5.f5164a;
        if (l5.f22492p) {
            eVar.f6665d.h(Boolean.FALSE);
            PostAuthenticate2DResponse postAuthenticate2DResponse = (PostAuthenticate2DResponse) p5.f5165b;
            if (!(postAuthenticate2DResponse == null || (data = postAuthenticate2DResponse.getData()) == null)) {
                eVar.f6668g.h(data);
            }
        } else if (l5.f22481d == 502) {
            L8.d.b().e(new Object());
        } else {
            eVar.f6665d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            if (!(p7 == null || (string = p7.string()) == null)) {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has("message")) {
                    str = jSONObject.getString("message");
                } else {
                    str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
                }
                eVar.f6666e.h(str);
            }
        }
        return new a(eVar.f6666e, eVar.f6665d, eVar.f6668g);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
