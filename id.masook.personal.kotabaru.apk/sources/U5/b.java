package U5;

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
import id.masook.masookpersonal.data.remote.responses.GetDaftarCutiResponse;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f5630e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f5631f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f5632g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ HashMap f5633h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f5634i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(k kVar, String str, HashMap hashMap, String str2, d dVar) {
        super(2, dVar);
        this.f5631f = kVar;
        this.f5632g = str;
        this.f5633h = hashMap;
        this.f5634i = str2;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f5631f, this.f5632g, this.f5633h, this.f5634i, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f5630e;
        k kVar = this.f5631f;
        if (i6 == 0) {
            c.p(obj);
            kVar.f5676c.h(Boolean.TRUE);
            APIServices aPIServices = kVar.f5674a;
            String str = this.f5632g;
            HashMap hashMap = this.f5633h;
            String str2 = this.f5634i;
            this.f5630e = 1;
            obj = aPIServices.k(str, hashMap, str2, "15", this);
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
            GetDaftarCutiResponse getDaftarCutiResponse = (GetDaftarCutiResponse) p5.f5165b;
            if (getDaftarCutiResponse != null) {
                kVar.f5678e.h(getDaftarCutiResponse);
            }
        } else {
            C1632P p7 = p5.f5166c;
            k.c(p7);
            kVar.f5677d.h(new JSONObject(p7.string()).getString("message"));
        }
        f9 = kVar.f5676c;
        f9.h(Boolean.FALSE);
        return new m(kVar.f5677d, kVar.f5676c, kVar.f5678e);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
