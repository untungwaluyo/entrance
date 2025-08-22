package B6;

import A6.d;
import H7.r;
import I7.n;
import V7.l;
import W6.a;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import g6.C0997m;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.ItemDaftarCuti;
import id.masook.masookpersonal.data.remote.responses.GetDaftarCutiResponse;
import id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f423a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RiwayatCutiActivity f424b;

    public /* synthetic */ c(RiwayatCutiActivity riwayatCutiActivity, int i6) {
        this.f423a = i6;
        this.f424b = riwayatCutiActivity;
    }

    public final Object invoke(Object obj) {
        Object obj2;
        List<ItemDaftarCuti> data;
        Integer total;
        switch (this.f423a) {
            case 0:
                String str = (String) obj;
                RiwayatCutiActivity riwayatCutiActivity = this.f424b;
                C0997m mVar = riwayatCutiActivity.f17765C;
                if (mVar != null) {
                    ((ProgressBar) mVar.f16647e).setVisibility(4);
                    k.c(str);
                    a.g(riwayatCutiActivity, str);
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                GetDaftarCutiResponse getDaftarCutiResponse = (GetDaftarCutiResponse) obj;
                RiwayatCutiActivity riwayatCutiActivity2 = this.f424b;
                C0997m mVar2 = riwayatCutiActivity2.f17765C;
                Integer num = null;
                if (mVar2 != null) {
                    ((ProgressBar) mVar2.f16647e).setVisibility(4);
                    DataDaftarCuti data2 = getDaftarCutiResponse.getData();
                    if (data2 != null) {
                        obj2 = data2.getNextPageUrl();
                    } else {
                        obj2 = null;
                    }
                    riwayatCutiActivity2.f17772J = String.valueOf(obj2);
                    DataDaftarCuti data3 = getDaftarCutiResponse.getData();
                    if (data3 == null || (total = data3.getTotal()) == null || total.intValue() != 0) {
                        C0997m mVar3 = riwayatCutiActivity2.f17765C;
                        if (mVar3 != null) {
                            ((LinearLayoutCompat) mVar3.f16646d).setVisibility(8);
                            C0997m mVar4 = riwayatCutiActivity2.f17765C;
                            if (mVar4 != null) {
                                ((LinearLayout) mVar4.f16650h).setVisibility(0);
                                DataDaftarCuti data4 = getDaftarCutiResponse.getData();
                                if (!(data4 == null || (data = data4.getData()) == null)) {
                                    riwayatCutiActivity2.f17767E.addAll(data);
                                    d r7 = riwayatCutiActivity2.r();
                                    List list = r7.f1568d.f1656f;
                                    k.e(list, "getCurrentList(...)");
                                    ArrayList q02 = n.q0(list);
                                    q02.addAll(data);
                                    r7.k(q02);
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        C0997m mVar5 = riwayatCutiActivity2.f17765C;
                        if (mVar5 != null) {
                            ((LinearLayout) mVar5.f16650h).setVisibility(8);
                            C0997m mVar6 = riwayatCutiActivity2.f17765C;
                            if (mVar6 != null) {
                                ((LinearLayoutCompat) mVar6.f16646d).setVisibility(0);
                                C0997m mVar7 = riwayatCutiActivity2.f17765C;
                                if (mVar7 != null) {
                                    ((TextView) mVar7.f16654m).setText(riwayatCutiActivity2.getString(R.string.title_riwayat_ajuan_semua));
                                    C0997m mVar8 = riwayatCutiActivity2.f17765C;
                                    if (mVar8 != null) {
                                        mVar8.f16644b.setText(riwayatCutiActivity2.getString(R.string.desc_riwayat_ajuan_semua));
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                    C0997m mVar9 = riwayatCutiActivity2.f17765C;
                    if (mVar9 != null) {
                        DataDaftarCuti data5 = getDaftarCutiResponse.getData();
                        if (data5 != null) {
                            num = data5.getTotal();
                        }
                        ((AppCompatTextView) mVar9.j).setText("(" + num + ")");
                        return r.f2055a;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
        }
    }
}
