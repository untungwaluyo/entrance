package X5;

import H7.r;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.DataPostKuesioner;
import id.masook.masookpersonal.data.remote.responses.PostKuesionerResponse;
import java.util.HashMap;
import org.json.JSONObject;
import q8.C1632P;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6389e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f6390f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ HashMap f6391g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(e eVar, HashMap hashMap, L7.d dVar) {
        super(2, dVar);
        this.f6390f = eVar;
        this.f6391g = hashMap;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f6390f, this.f6391g, dVar);
    }

    public final Object g(Object obj) {
        String str;
        DataPostKuesioner data;
        a aVar = a.f4149a;
        int i6 = this.f6389e;
        e eVar = this.f6390f;
        if (i6 == 0) {
            c.p(obj);
            eVar.f6394c.h(Boolean.TRUE);
            APIServices aPIServices = eVar.f6392a;
            HashMap hashMap = this.f6391g;
            this.f6389e = 1;
            obj = aPIServices.K(hashMap, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                eVar.f6394c.h(Boolean.FALSE);
                eVar.f6395d.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            eVar.f6394c.h(Boolean.FALSE);
            PostKuesionerResponse postKuesionerResponse = (PostKuesionerResponse) p5.f5165b;
            if (!(postKuesionerResponse == null || (data = postKuesionerResponse.getData()) == null)) {
                eVar.f6396e.h(data);
            }
        } else {
            eVar.f6394c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            if (p7 != null) {
                str = p7.string();
            } else {
                str = null;
            }
            eVar.f6395d.h(new JSONObject(String.valueOf(str)).getString("message"));
        }
        return new f(eVar.f6395d, eVar.f6394c, eVar.f6396e);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
