package c6;

import H7.r;
import J5.b;
import K5.h;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import f8.C0964u;
import java.util.HashMap;
import org.joda.time.DateTime;

public final class c extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public L5.j f9146e;

    /* renamed from: f  reason: collision with root package name */
    public int f9147f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f9148g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ HashMap f9149h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(e eVar, HashMap hashMap, d dVar) {
        super(2, dVar);
        this.f9148g = eVar;
        this.f9149h = hashMap;
    }

    public final d d(d dVar, Object obj) {
        return new c(this.f9148g, this.f9149h, dVar);
    }

    public final Object g(Object obj) {
        L5.j jVar;
        Double d9;
        Double d10;
        HashMap hashMap = this.f9149h;
        a aVar = a.f4149a;
        int i6 = this.f9147f;
        e eVar = this.f9148g;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            eVar.f9166d.h(Boolean.TRUE);
            Long l5 = new Long(DateTime.m((String) hashMap.get("waktu_scan"), org.joda.time.format.a.a("yyyy-MM-dd HH:mm:ss")).b());
            String str = (String) hashMap.get("user_id");
            String str2 = (String) hashMap.get("waktu_scan");
            String str3 = (String) hashMap.get("kode");
            String str4 = (String) hashMap.get("latitude");
            if (str4 != null) {
                d9 = new Double(Double.parseDouble(str4));
            } else {
                d9 = null;
            }
            String str5 = (String) hashMap.get("longitude");
            if (str5 != null) {
                d10 = new Double(Double.parseDouble(str5));
            } else {
                d10 = null;
            }
            L5.j jVar2 = r7;
            L5.j jVar3 = new L5.j(l5, str, str2, str3, d9, d10, (String) hashMap.get("nama_perangkat"), (String) hashMap.get("percobaan_ke"));
            b bVar = eVar.f9165c;
            this.f9146e = jVar2;
            this.f9147f = 1;
            if (((h) bVar.f3170g).insert(jVar2, (d) this) == aVar) {
                return aVar;
            }
            jVar = jVar2;
        } else if (i6 == 1) {
            jVar = this.f9146e;
            try {
                com.bumptech.glide.c.p(obj);
            } catch (Exception e9) {
                eVar.f9166d.h(Boolean.FALSE);
                eVar.f9167e.h("Ada error pada koneksi database lokal");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        eVar.f9169g.h(jVar);
        return new f(eVar.f9167e, eVar.f9166d, eVar.f9169g);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((c) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
