package w6;

import G6.b;
import H7.r;
import I4.w;
import I7.n;
import V7.l;
import W6.a;
import android.widget.ProgressBar;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.data.remote.responses.GetDaftarAjuanResponse;
import id.masook.masookpersonal.data.remote.responses.ItemDaftarAjuan;
import id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

/* renamed from: w6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1832b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListDaftarAjuanActivity f23928b;

    public /* synthetic */ C1832b(ListDaftarAjuanActivity listDaftarAjuanActivity, int i6) {
        this.f23927a = i6;
        this.f23928b = listDaftarAjuanActivity;
    }

    public final Object invoke(Object obj) {
        int i6;
        Integer num;
        ArrayList<DataDaftarAjuan> data;
        Integer total;
        ArrayList<DataDaftarAjuan> data2;
        r rVar = r.f2055a;
        ListDaftarAjuanActivity listDaftarAjuanActivity = this.f23928b;
        switch (this.f23927a) {
            case 0:
                String str = (String) obj;
                w wVar = listDaftarAjuanActivity.f17696C;
                if (wVar != null) {
                    ((ProgressBar) wVar.f2684c).setVisibility(4);
                    k.c(str);
                    a.g(listDaftarAjuanActivity, str);
                    return rVar;
                }
                k.m("binding");
                throw null;
            default:
                GetDaftarAjuanResponse getDaftarAjuanResponse = (GetDaftarAjuanResponse) obj;
                int i9 = ListDaftarAjuanActivity.f17694K;
                ItemDaftarAjuan data3 = getDaftarAjuanResponse.getData();
                if (!(data3 == null || (data2 = data3.getData()) == null)) {
                    listDaftarAjuanActivity.f17700G.addAll(data2);
                }
                w wVar2 = listDaftarAjuanActivity.f17696C;
                if (wVar2 != null) {
                    ((ProgressBar) wVar2.f2684c).setVisibility(4);
                    ItemDaftarAjuan data4 = getDaftarAjuanResponse.getData();
                    if (data4 == null || (total = data4.getTotal()) == null) {
                        i6 = 0;
                    } else {
                        i6 = total.intValue();
                    }
                    listDaftarAjuanActivity.f17702I = i6;
                    ItemDaftarAjuan data5 = getDaftarAjuanResponse.getData();
                    if (data5 != null) {
                        num = data5.getTo();
                    } else {
                        num = null;
                    }
                    listDaftarAjuanActivity.f17703J = String.valueOf(num);
                    ItemDaftarAjuan data6 = getDaftarAjuanResponse.getData();
                    if (!(data6 == null || (data = data6.getData()) == null)) {
                        b bVar = listDaftarAjuanActivity.f17699F;
                        if (bVar != null) {
                            List list = bVar.f1568d.f1656f;
                            k.e(list, "getCurrentList(...)");
                            ArrayList q02 = n.q0(list);
                            q02.addAll(data);
                            bVar.k(q02);
                        } else {
                            k.m("cutiAdapter");
                            throw null;
                        }
                    }
                    return rVar;
                }
                k.m("binding");
                throw null;
        }
    }
}
