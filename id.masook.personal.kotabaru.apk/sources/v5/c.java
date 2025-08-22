package V5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.responses.RiwayatPresensiByDateResponse;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q8.C1632P;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6103e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ h f6104f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f6105g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f6106h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f6107i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f6108k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f6109l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ String f6110m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ String f6111n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(h hVar, int i6, String str, String str2, String str3, String str4, String str5, String str6, String str7, d dVar) {
        super(2, dVar);
        this.f6104f = hVar;
        this.f6105g = i6;
        this.f6106h = str;
        this.f6107i = str2;
        this.j = str3;
        this.f6108k = str4;
        this.f6109l = str5;
        this.f6110m = str6;
        this.f6111n = str7;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f6104f, this.f6105g, this.f6106h, this.f6107i, this.j, this.f6108k, this.f6109l, this.f6110m, this.f6111n, dVar);
    }

    public final Object g(Object obj) {
        Object obj2;
        a aVar = a.f4149a;
        int i6 = this.f6103e;
        h hVar = this.f6104f;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            hVar.f6132d.h(Boolean.TRUE);
            APIServices aPIServices = hVar.f6130b;
            int i9 = this.f6105g;
            String str = this.f6106h;
            String str2 = this.f6107i;
            String str3 = this.j;
            String str4 = this.f6108k;
            String str5 = this.f6109l;
            String str6 = this.f6110m;
            String str7 = this.f6111n;
            this.f6103e = 1;
            obj2 = aPIServices.q(i9, "0", "group_by_date", str, str2, str3, str4, str5, str6, str7, this);
            if (obj2 == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                com.bumptech.glide.c.p(obj);
                obj2 = obj;
            } catch (Exception e9) {
                hVar.f6132d.h(Boolean.FALSE);
                hVar.f6133e.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj2;
        if (p5.f5164a.f22492p) {
            hVar.f6132d.h(Boolean.FALSE);
            RiwayatPresensiByDateResponse riwayatPresensiByDateResponse = (RiwayatPresensiByDateResponse) p5.f5165b;
            if (riwayatPresensiByDateResponse != null) {
                hVar.f6134f.h(riwayatPresensiByDateResponse);
            }
        } else {
            hVar.f6132d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            k.c(p7);
            hVar.f6133e.h(new JSONObject(p7.string()).getString("message"));
        }
        return new a(hVar.f6134f, hVar.f6133e, hVar.f6132d);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
