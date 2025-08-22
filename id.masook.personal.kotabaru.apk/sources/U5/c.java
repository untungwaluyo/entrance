package U5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.GetDetailCutiResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5635e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5636f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5637g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5638h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(k kVar, String str, String str2, d dVar) {
        super(2, dVar);
        this.f5636f = kVar;
        this.f5637g = str;
        this.f5638h = str2;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f5636f, this.f5637g, this.f5638h, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5635e;
        k kVar = this.f5636f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5637g;
            String str2 = this.f5638h;
            this.f5635e = 1;
            obj = aPIServices.d(str, str2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                com.bumptech.glide.c.p(obj);
            } catch (Exception e9) {
                kVar.f5676c.h(Boolean.FALSE);
                kVar.f5677d.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            kVar.f5676c.h(Boolean.FALSE);
            GetDetailCutiResponse getDetailCutiResponse = (GetDetailCutiResponse) p5.f5165b;
            if (getDetailCutiResponse != null) {
                kVar.f5682i.h(getDetailCutiResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new n(kVar.f5677d, kVar.f5676c, kVar.f5682i);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
