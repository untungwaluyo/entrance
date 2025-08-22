package U5;

import H7.r;
import J5.b;
import K5.h;
import M7.a;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.data.remote.models.cuti.DataSaldoCuti;
import java.util.ArrayList;
import java.util.Iterator;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final APIServices f5674a;

    /* renamed from: b  reason: collision with root package name */
    public final b f5675b;

    /* renamed from: c  reason: collision with root package name */
    public final F f5676c = new C();

    /* renamed from: d  reason: collision with root package name */
    public final F f5677d = new C();

    /* renamed from: e  reason: collision with root package name */
    public final F f5678e = new C();

    /* renamed from: f  reason: collision with root package name */
    public final F f5679f = new C();

    /* renamed from: g  reason: collision with root package name */
    public final F f5680g = new C();

    /* renamed from: h  reason: collision with root package name */
    public final F f5681h = new C();

    /* renamed from: i  reason: collision with root package name */
    public final F f5682i = new C();
    public final F j = new C();

    /* renamed from: k  reason: collision with root package name */
    public final F f5683k = new C();

    /* renamed from: l  reason: collision with root package name */
    public final F f5684l = new C();

    /* renamed from: m  reason: collision with root package name */
    public final F f5685m = new C();

    /* renamed from: n  reason: collision with root package name */
    public final F f5686n = new C();

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v3, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v4, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v5, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v6, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v7, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v8, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v9, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v10, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v11, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r2v12, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public k(APIServices aPIServices, b bVar) {
        kotlin.jvm.internal.k.f(aPIServices, "apiServices");
        kotlin.jvm.internal.k.f(bVar, "localDBManager");
        this.f5674a = aPIServices;
        this.f5675b = bVar;
        new C();
    }

    public static final Object a(k kVar, ArrayList arrayList, e eVar) {
        kVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                DataSaldoCuti dataSaldoCuti = (DataSaldoCuti) it.next();
                arrayList2.add(new L5.k(dataSaldoCuti.getCutiKategoriId(), dataSaldoCuti.getSisa(), dataSaldoCuti.getTotal(), dataSaldoCuti.getNama(), dataSaldoCuti.getSingkat(), String.valueOf(dataSaldoCuti.getTglMulai()), String.valueOf(dataSaldoCuti.getTglSelesai()), dataSaldoCuti.getDigunakan(), dataSaldoCuti.getMaksAjuan(), dataSaldoCuti.isSaldo()));
            }
        }
        Object addSaldoCuti = ((h) kVar.f5675b.f3171h).addSaldoCuti(arrayList2, eVar);
        a aVar = a.f4149a;
        r rVar = r.f2055a;
        if (addSaldoCuti != aVar) {
            addSaldoCuti = rVar;
        }
        if (addSaldoCuti == aVar) {
            return addSaldoCuti;
        }
        return rVar;
    }
}
