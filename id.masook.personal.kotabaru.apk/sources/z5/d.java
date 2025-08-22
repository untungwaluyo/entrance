package Z5;

import H7.r;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import W6.f;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.responses.PostEnroll2DResponse;
import java.util.HashMap;
import org.json.JSONObject;
import q8.C1632P;
import q8.C1660z;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6659e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f6660f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1660z f6661g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, C1660z zVar, L7.d dVar) {
        super(2, dVar);
        this.f6660f = eVar;
        this.f6661g = zVar;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f6660f, this.f6661g, dVar);
    }

    public final Object g(Object obj) {
        String string;
        String str;
        Integer num;
        a aVar = a.f4149a;
        int i6 = this.f6659e;
        Boolean bool = null;
        e eVar = this.f6660f;
        if (i6 == 0) {
            c.p(obj);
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
            C1660z zVar = this.f6661g;
            this.f6659e = 1;
            obj = aPIServices.j(hashMap, zVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                e9.printStackTrace();
                eVar.f6665d.h(Boolean.FALSE);
                eVar.f6666e.h("Terjadi kesalahan pada sistem, harap coba beberapa saat lagi");
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            eVar.f6665d.h(Boolean.FALSE);
            F f9 = eVar.f6667f;
            PostEnroll2DResponse postEnroll2DResponse = (PostEnroll2DResponse) p5.f5165b;
            if (postEnroll2DResponse != null) {
                bool = Boolean.valueOf(postEnroll2DResponse.getStatus());
            }
            f9.h(bool);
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
        return new b(eVar.f6666e, eVar.f6665d, eVar.f6667f);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
