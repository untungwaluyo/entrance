package W5;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import R8.P;
import V7.p;
import com.bumptech.glide.c;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.responses.DataNotifikasiJumlahPresensiPegawai;
import id.masook.masookpersonal.data.remote.responses.GetNotifikasiJumlahPresensiPegawaiResponse;
import org.json.JSONObject;
import q8.C1632P;

public final class h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f6217e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l f6218f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(l lVar, d dVar) {
        super(2, dVar);
        this.f6218f = lVar;
    }

    public final d d(d dVar, Object obj) {
        return new h(this.f6218f, dVar);
    }

    public final Object g(Object obj) {
        String str;
        DataNotifikasiJumlahPresensiPegawai data;
        String str2;
        a aVar = a.f4149a;
        int i6 = this.f6217e;
        String str3 = null;
        l lVar = this.f6218f;
        if (i6 == 0) {
            c.p(obj);
            lVar.f6235d.h(Boolean.TRUE);
            APIServices aPIServices = lVar.f6232a;
            Organisasi h5 = lVar.f6234c.h();
            if (h5 != null) {
                str2 = h5.getOrganisasiKode();
            } else {
                str2 = null;
            }
            String valueOf = String.valueOf(str2);
            this.f6217e = 1;
            obj = aPIServices.i(valueOf, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            try {
                c.p(obj);
            } catch (Exception e9) {
                lVar.f6235d.h(Boolean.FALSE);
                lVar.f6239h.h("Jaringan internet Anda terputus, sehingga gagal menghubungi server");
                e9.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        P p5 = (P) obj;
        if (p5.f5164a.f22492p) {
            lVar.f6235d.h(Boolean.FALSE);
            GetNotifikasiJumlahPresensiPegawaiResponse getNotifikasiJumlahPresensiPegawaiResponse = (GetNotifikasiJumlahPresensiPegawaiResponse) p5.f5165b;
            if (!(getNotifikasiJumlahPresensiPegawaiResponse == null || (data = getNotifikasiJumlahPresensiPegawaiResponse.getData()) == null)) {
                lVar.f6241k.h(data);
            }
        } else {
            lVar.f6235d.h(Boolean.FALSE);
            C1632P p7 = p5.f5166c;
            if (p7 != null) {
                str3 = p7.string();
            }
            JSONObject jSONObject = new JSONObject(String.valueOf(str3));
            if (jSONObject.has("message")) {
                str = jSONObject.getString("message");
            } else {
                str = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi";
            }
            lVar.f6239h.h(str);
        }
        return new b(lVar.f6239h, lVar.f6235d, lVar.f6241k);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
