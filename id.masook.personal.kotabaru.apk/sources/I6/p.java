package I6;

import H7.r;
import I7.s;
import S6.d;
import U8.a;
import V7.l;
import android.widget.ProgressBar;
import android.widget.TextView;
import g6.C0981a;
import id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate;
import id.masook.masookpersonal.data.remote.responses.RiwayatPresensiByDateResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final /* synthetic */ class p implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2742a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f2743b;

    public /* synthetic */ p(r rVar, int i6) {
        this.f2742a = i6;
        this.f2743b = rVar;
    }

    public final Object invoke(Object obj) {
        ArrayList<DataItemRiwayatPresensiByDate> arrayList;
        ArrayList<DataItemRiwayatPresensiByDate> data;
        ArrayList<DataItemRiwayatPresensiByDate> arrayList2;
        ArrayList<DataItemRiwayatPresensiByDate> data2;
        switch (this.f2742a) {
            case 0:
                RiwayatPresensiByDateResponse riwayatPresensiByDateResponse = (RiwayatPresensiByDateResponse) obj;
                r rVar = this.f2743b;
                ArrayList<DataItemRiwayatPresensiByDate> arrayList3 = null;
                rVar.Z().k((List) null);
                rVar.Z().k(s.f2836a);
                rVar.Z().f2739f = true;
                if (riwayatPresensiByDateResponse == null || (data = riwayatPresensiByDateResponse.getData()) == null || data.size() != 0) {
                    n Z8 = rVar.Z();
                    if (riwayatPresensiByDateResponse != null) {
                        arrayList = riwayatPresensiByDateResponse.getData();
                    } else {
                        arrayList = null;
                    }
                    Z8.k(arrayList);
                    C1868e eVar = a.f5785a;
                    if (riwayatPresensiByDateResponse != null) {
                        arrayList3 = riwayatPresensiByDateResponse.getData();
                    }
                    k.c(arrayList3);
                    Objects.toString(arrayList3.get(0).getPresensis());
                    eVar.getClass();
                    C1868e.g(new Object[0]);
                }
                return r.f2055a;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                r rVar2 = this.f2743b;
                if (booleanValue) {
                    C0981a aVar = rVar2.f2747X;
                    k.c(aVar);
                    ((ProgressBar) aVar.f16519g).setVisibility(0);
                } else {
                    C0981a aVar2 = rVar2.f2747X;
                    k.c(aVar2);
                    ((ProgressBar) aVar2.f16519g).setVisibility(4);
                }
                return r.f2055a;
            case 2:
                RiwayatPresensiByDateResponse riwayatPresensiByDateResponse2 = (RiwayatPresensiByDateResponse) obj;
                r rVar3 = this.f2743b;
                ArrayList<DataItemRiwayatPresensiByDate> arrayList4 = null;
                rVar3.Z().k((List) null);
                rVar3.Z().k(s.f2836a);
                if (riwayatPresensiByDateResponse2 == null || (data2 = riwayatPresensiByDateResponse2.getData()) == null || data2.size() != 0) {
                    n Z9 = rVar3.Z();
                    if (riwayatPresensiByDateResponse2 != null) {
                        arrayList2 = riwayatPresensiByDateResponse2.getData();
                    } else {
                        arrayList2 = null;
                    }
                    Z9.k(arrayList2);
                    C1868e eVar2 = a.f5785a;
                    if (riwayatPresensiByDateResponse2 != null) {
                        arrayList4 = riwayatPresensiByDateResponse2.getData();
                    }
                    k.c(arrayList4);
                    arrayList4.get(0).getTanggal();
                    eVar2.getClass();
                    C1868e.g(new Object[0]);
                }
                return r.f2055a;
            case 3:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                r rVar4 = this.f2743b;
                if (booleanValue2) {
                    C0981a aVar3 = rVar4.f2747X;
                    k.c(aVar3);
                    ((ProgressBar) aVar3.f16519g).setVisibility(0);
                } else {
                    C0981a aVar4 = rVar4.f2747X;
                    k.c(aVar4);
                    ((ProgressBar) aVar4.f16519g).setVisibility(4);
                }
                return r.f2055a;
            case 4:
                ArrayList arrayList5 = (ArrayList) obj;
                r rVar5 = this.f2743b;
                rVar5.f2757x0.addAll(arrayList5);
                d dVar = rVar5.f2753s0;
                if (dVar != null) {
                    ArrayList arrayList6 = rVar5.f2757x0;
                    dVar.k(arrayList6);
                    C1868e eVar3 = a.f5785a;
                    k.c(arrayList5);
                    arrayList5.size();
                    arrayList6.size();
                    eVar3.getClass();
                    C1868e.g(new Object[0]);
                    d dVar2 = rVar5.f2753s0;
                    if (dVar2 != null) {
                        if (dVar2.a() == 0) {
                            C0981a aVar5 = rVar5.f2747X;
                            k.c(aVar5);
                            ((TextView) aVar5.f16513a).setVisibility(0);
                        } else {
                            C0981a aVar6 = rVar5.f2747X;
                            k.c(aVar6);
                            ((TextView) aVar6.f16513a).setVisibility(8);
                        }
                        return r.f2055a;
                    }
                    k.m("presensiDitolakAdapter");
                    throw null;
                }
                k.m("presensiDitolakAdapter");
                throw null;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue3 = bool.booleanValue();
                r rVar6 = this.f2743b;
                rVar6.f2756w0 = booleanValue3;
                if (bool.booleanValue()) {
                    C0981a aVar7 = rVar6.f2747X;
                    k.c(aVar7);
                    ((ProgressBar) aVar7.f16519g).setVisibility(0);
                } else {
                    C0981a aVar8 = rVar6.f2747X;
                    k.c(aVar8);
                    ((ProgressBar) aVar8.f16519g).setVisibility(4);
                }
                return r.f2055a;
        }
    }
}
