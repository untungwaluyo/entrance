package U5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.PostApprovResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class i extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5661e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5662f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5663g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5664h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5665i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(k kVar, String str, String str2, String str3, d dVar) {
        super(2, dVar);
        this.f5662f = kVar;
        this.f5663g = str;
        this.f5664h = str2;
        this.f5665i = str3;
    }

    public final d d(d dVar, Object obj) {
        return new i(this.f5662f, this.f5663g, this.f5664h, this.f5665i, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5661e;
        k kVar = this.f5662f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5663g;
            String str2 = this.f5664h;
            String str3 = this.f5665i;
            this.f5661e = 1;
            obj = aPIServices.P(str, str2, str3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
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
            PostApprovResponse postApprovResponse = (PostApprovResponse) p5.f5165b;
            if (postApprovResponse != null) {
                kVar.f5684l.h(postApprovResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new t(kVar.f5677d, kVar.f5676c, kVar.f5684l);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
