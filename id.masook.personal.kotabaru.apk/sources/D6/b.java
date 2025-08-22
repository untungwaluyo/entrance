package D6;

import A6.d;
import H7.r;
import V7.l;
import W6.a;
import g6.K;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.masookpersonal.data.remote.responses.GetKategoriCutiResponse;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f649b;

    public /* synthetic */ b(c cVar, int i6) {
        this.f648a = i6;
        this.f649b = cVar;
    }

    public final Object invoke(Object obj) {
        switch (this.f648a) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                c cVar = this.f649b;
                if (booleanValue) {
                    K k2 = cVar.f651C0;
                    k.c(k2);
                    k2.f16435v.setVisibility(0);
                } else {
                    K k5 = cVar.f651C0;
                    k.c(k5);
                    k5.f16435v.setVisibility(8);
                }
                return r.f2055a;
            case 1:
                String str = (String) obj;
                k.c(str);
                if (str.length() > 0) {
                    a.h(this.f649b.R(), str);
                }
                return r.f2055a;
            default:
                GetKategoriCutiResponse getKategoriCutiResponse = (GetKategoriCutiResponse) obj;
                c cVar2 = this.f649b;
                d dVar = cVar2.f654F0;
                if (dVar != null) {
                    dVar.k(getKategoriCutiResponse.getData());
                    ArrayList<DataKategori> data = getKategoriCutiResponse.getData();
                    if (data == null || !data.isEmpty()) {
                        K k9 = cVar2.f651C0;
                        k.c(k9);
                        k9.x.setVisibility(8);
                        K k10 = cVar2.f651C0;
                        k.c(k10);
                        k10.f16436w.setVisibility(0);
                    } else {
                        K k11 = cVar2.f651C0;
                        k.c(k11);
                        k11.x.setVisibility(0);
                        K k12 = cVar2.f651C0;
                        k.c(k12);
                        k12.f16436w.setVisibility(8);
                    }
                    return r.f2055a;
                }
                k.m("filterJenisCutiAdapter");
                throw null;
        }
    }
}
