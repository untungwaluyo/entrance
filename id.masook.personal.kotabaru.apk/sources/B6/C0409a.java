package b6;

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
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import id.masook.masookpersonal.data.remote.responses.GetPresensiDitolakResponse;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

/* renamed from: b6.a  reason: case insensitive filesystem */
public final class C0409a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f8889e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0410b f8890f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f8891g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f8892h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f8893i;
    public final /* synthetic */ F j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0409a(C0410b bVar, int i6, String str, int i9, F f9, d dVar) {
        super(2, dVar);
        this.f8890f = bVar;
        this.f8891g = i6;
        this.f8892h = str;
        this.f8893i = i9;
        this.j = f9;
    }

    public final d d(d dVar, Object obj) {
        return new C0409a(this.f8890f, this.f8891g, this.f8892h, this.f8893i, this.j, dVar);
    }

    public final Object g(Object obj) {
        String str;
        ArrayList<PresensiDitolak> arrayList;
        GetPresensiDitolakResponse.PageData data;
        a aVar = a.f4149a;
        int i6 = this.f8889e;
        F f9 = this.j;
        C0410b bVar = this.f8890f;
        if (i6 == 0) {
            c.p(obj);
            bVar.f8895b.h(Boolean.TRUE);
            APIServices aPIServices = bVar.f8894a;
            int i9 = this.f8891g;
            String str2 = this.f8892h;
            int i10 = this.f8893i;
            this.f8889e = 1;
            obj = aPIServices.m(i9, str2, i10, 6, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                bVar.f8895b.h(Boolean.FALSE);
                bVar.f8896c.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            GetPresensiDitolakResponse getPresensiDitolakResponse = (GetPresensiDitolakResponse) p5.f5165b;
            if (getPresensiDitolakResponse == null || (data = getPresensiDitolakResponse.getData()) == null) {
                arrayList = null;
            } else {
                arrayList = data.getListPresensiDitolak();
            }
            f9.h(arrayList);
            bVar.f8895b.h(Boolean.FALSE);
        } else {
            bVar.f8895b.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            JSONObject jSONObject = new JSONObject(p7.string());
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            bVar.f8896c.h(str);
        }
        return new C0411c(f9, bVar.f8896c, bVar.f8895b);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0409a) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
