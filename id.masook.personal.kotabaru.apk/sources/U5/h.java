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

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5656e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5657f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5658g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5659h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5660i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(k kVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f5657f = kVar;
        this.f5658g = str;
        this.f5659h = str2;
        this.f5660i = str3;
        this.j = str4;
    }

    public final d d(d dVar, Object obj) {
        return new h(this.f5657f, this.f5658g, this.f5659h, this.f5660i, this.j, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5656e;
        k kVar = this.f5657f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5658g;
            String str2 = this.f5659h;
            String str3 = this.f5660i;
            String str4 = this.j;
            this.f5656e = 1;
            obj = aPIServices.D(str, str2, str3, str4, this);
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
                kVar.f5683k.h(postApprovResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new s(kVar.f5677d, kVar.f5676c, kVar.f5683k);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
