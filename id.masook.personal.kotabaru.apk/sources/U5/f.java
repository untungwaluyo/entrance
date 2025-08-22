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
import id.masook.masookpersonal.data.remote.responses.GetStatistikCutiResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5646e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5647f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5648g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(k kVar, String str, d dVar) {
        super(2, dVar);
        this.f5647f = kVar;
        this.f5648g = str;
    }

    public final d d(d dVar, Object obj) {
        return new f(this.f5647f, this.f5648g, dVar);
    }

    public final Object g(Object obj) {
        a aVar = a.f4149a;
        int i6 = this.f5646e;
        k kVar = this.f5647f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5648g;
            this.f5646e = 1;
            obj = aPIServices.R(str, this);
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
            GetStatistikCutiResponse getStatistikCutiResponse = (GetStatistikCutiResponse) p5.f5165b;
            if (getStatistikCutiResponse != null) {
                kVar.f5686n.h(getStatistikCutiResponse);
            }
        } else {
            kVar.f5676c.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        return new q(kVar.f5677d, kVar.f5676c, kVar.f5686n);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
