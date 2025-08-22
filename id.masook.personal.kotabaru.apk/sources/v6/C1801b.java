package v6;

import A6.h;
import G6.b;
import H0.L;
import H0.O;
import H0.Y;
import H7.r;
import V7.l;
import W6.a;
import W6.e;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import de.hdodenhof.circleimageview.CircleImageView;
import g6.H;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.DataSaldoCuti;
import id.masook.masookpersonal.data.remote.models.cuti.ItemDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem;
import id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti;
import id.masook.masookpersonal.data.remote.responses.GetDaftarAjuanResponse;
import id.masook.masookpersonal.data.remote.responses.GetDaftarCutiResponse;
import id.masook.masookpersonal.data.remote.responses.GetSaldoCuitResponse;
import id.masook.masookpersonal.data.remote.responses.ItemDaftarAjuan;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import me.relex.circleindicator.CircleIndicator2;
import y1.C1868e;

/* renamed from: v6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1801b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23681a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1802c f23682b;

    public /* synthetic */ C1801b(C1802c cVar, int i6) {
        this.f23681a = i6;
        this.f23682b = cVar;
    }

    public final Object invoke(Object obj) {
        List<ItemDaftarCuti> list;
        List<ItemDaftarCuti> list2;
        String str;
        String tglAkhir;
        String tglAkhir2;
        Spanned spanned;
        ArrayList<DataDaftarAjuan> arrayList;
        int i6;
        String str2;
        ArrayList<DataDaftarAjuan> arrayList2;
        View view;
        Integer num;
        Integer total;
        ArrayList<DataDaftarAjuan> arrayList3;
        ArrayList<DataDaftarAjuan> arrayList4;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer num2;
        Integer num3;
        MStatusDaftarCuti mStatus;
        Integer num4;
        Integer num5;
        MStatusDaftarCuti mStatus2;
        switch (this.f23681a) {
            case 0:
                String str7 = (String) obj;
                Context R4 = this.f23682b.R();
                k.c(str7);
                a.g(R4, str7);
                return r.f2055a;
            case 1:
                GetDaftarCutiResponse getDaftarCutiResponse = (GetDaftarCutiResponse) obj;
                C1802c cVar = this.f23682b;
                k.c(cVar.f23684X);
                getDaftarCutiResponse.getData();
                try {
                    DataDaftarCuti data = getDaftarCutiResponse.getData();
                    String str8 = null;
                    if (data != null) {
                        list = data.getData();
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        if (!list.isEmpty()) {
                            H h5 = cVar.f23684X;
                            k.c(h5);
                            h5.f16390M.setVisibility(4);
                            H h9 = cVar.f23684X;
                            k.c(h9);
                            h9.f16387J.setVisibility(0);
                            H h10 = cVar.f23684X;
                            k.c(h10);
                            h10.f16412l0.setVisibility(0);
                            H h11 = cVar.f23684X;
                            k.c(h11);
                            TextView textView = h11.f16417q0;
                            DataDaftarCuti data2 = getDaftarCutiResponse.getData();
                            if (data2 != null) {
                                list2 = data2.getData();
                            } else {
                                list2 = null;
                            }
                            k.c(list2);
                            textView.setText(list2.get(0).getNama());
                            H h12 = cVar.f23684X;
                            k.c(h12);
                            h12.f16403a0.setText(getDaftarCutiResponse.getData().getData().get(0).getKeterangan());
                            MStatusDaftarCuti mStatus3 = getDaftarCutiResponse.getData().getData().get(0).getMStatus();
                            if (mStatus3 != null) {
                                H h13 = cVar.f23684X;
                                k.c(h13);
                                TextView textView2 = h13.f16407f0;
                                k.e(textView2, "tvLabelSampel1");
                                a.r(textView2, mStatus3);
                            }
                            Integer cutiId = getDaftarCutiResponse.getData().getData().get(0).getCutiId();
                            k.c(cutiId);
                            cVar.f23685Y = cutiId.intValue();
                            H h14 = cVar.f23684X;
                            k.c(h14);
                            TextView textView3 = h14.f16398V;
                            String tglAwal = getDaftarCutiResponse.getData().getData().get(0).getTglAwal();
                            if (tglAwal == null || (tglAkhir2 = getDaftarCutiResponse.getData().getData().get(0).getTglAkhir()) == null) {
                                str = null;
                            } else {
                                str = a.a(tglAwal, tglAkhir2);
                            }
                            textView3.setText(str);
                            if (getDaftarCutiResponse.getData().getData().size() > 1) {
                                H h15 = cVar.f23684X;
                                k.c(h15);
                                h15.f16381D.setVisibility(0);
                                H h16 = cVar.f23684X;
                                k.c(h16);
                                h16.f16418r0.setText(getDaftarCutiResponse.getData().getData().get(1).getNama());
                                H h17 = cVar.f23684X;
                                k.c(h17);
                                h17.f16404b0.setText(getDaftarCutiResponse.getData().getData().get(1).getKeterangan());
                                MStatusDaftarCuti mStatus4 = getDaftarCutiResponse.getData().getData().get(1).getMStatus();
                                if (mStatus4 != null) {
                                    H h18 = cVar.f23684X;
                                    k.c(h18);
                                    TextView textView4 = h18.g0;
                                    k.e(textView4, "tvLabelSampel2");
                                    a.r(textView4, mStatus4);
                                }
                                Integer cutiId2 = getDaftarCutiResponse.getData().getData().get(1).getCutiId();
                                k.c(cutiId2);
                                cVar.f23686Z = cutiId2.intValue();
                                H h19 = cVar.f23684X;
                                k.c(h19);
                                TextView textView5 = h19.f16399W;
                                String tglAwal2 = getDaftarCutiResponse.getData().getData().get(1).getTglAwal();
                                if (!(tglAwal2 == null || (tglAkhir = getDaftarCutiResponse.getData().getData().get(1).getTglAkhir()) == null)) {
                                    str8 = a.a(tglAwal2, tglAkhir);
                                }
                                textView5.setText(str8);
                            }
                            return r.f2055a;
                        }
                    }
                    H h20 = cVar.f23684X;
                    k.c(h20);
                    h20.f16390M.setVisibility(0);
                    H h21 = cVar.f23684X;
                    k.c(h21);
                    h21.f16387J.setVisibility(8);
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                return r.f2055a;
            case 2:
                GetSaldoCuitResponse getSaldoCuitResponse = (GetSaldoCuitResponse) obj;
                C1802c cVar2 = this.f23682b;
                H h22 = cVar2.f23684X;
                k.c(h22);
                h22.f16426y.setVisibility(0);
                ArrayList<DataSaldoCuti> data3 = getSaldoCuitResponse.getData();
                if (data3 != null && !data3.isEmpty()) {
                    k.c(cVar2.f23684X);
                    H h23 = cVar2.f23684X;
                    k.c(h23);
                    ArrayList<DataSaldoCuti> data4 = getSaldoCuitResponse.getData();
                    k.c(data4);
                    Object sisa = data4.get(0).getSisa();
                    if (sisa == null) {
                        sisa = "-";
                    }
                    h23.f16413m0.setText(sisa + " Hari");
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 24) {
                        spanned = Html.fromHtml("dari kuota <b>" + getSaldoCuitResponse.getData().get(0).getTotal() + "</b> hari /thn", 0);
                    } else {
                        spanned = Html.fromHtml("dari kuota <b>" + getSaldoCuitResponse.getData().get(0).getTotal() + "</b> hari /thn");
                    }
                    if (i9 >= 24) {
                        H h24 = cVar2.f23684X;
                        k.c(h24);
                        h24.f16415o0.setText(spanned);
                    } else {
                        H h25 = cVar2.f23684X;
                        k.c(h25);
                        h25.f16415o0.setText("dari kuota " + getSaldoCuitResponse.getData().get(0).getTotal() + " hari /thn");
                    }
                    Object total2 = getSaldoCuitResponse.getData().get(0).getTotal();
                    Object obj2 = "";
                    if (total2 == null) {
                        total2 = obj2;
                    }
                    String str9 = total2 + "0";
                    Object sisa2 = getSaldoCuitResponse.getData().get(0).getSisa();
                    if (sisa2 != null) {
                        obj2 = sisa2;
                    }
                    U8.a.f5785a.getClass();
                    C1868e.j(new Object[0]);
                    H h26 = cVar2.f23684X;
                    k.c(h26);
                    float parseFloat = Float.parseFloat(str9);
                    CircularProgressBar circularProgressBar = h26.x;
                    circularProgressBar.setProgressMax(parseFloat);
                    circularProgressBar.setProgress(Float.parseFloat(obj2 + "0"));
                    CircularProgressBar.h(circularProgressBar, circularProgressBar.getProgress(), 1000L, 12);
                }
                return r.f2055a;
            case 3:
                String str10 = (String) obj;
                C1802c cVar3 = this.f23682b;
                H h27 = cVar3.f23684X;
                k.c(h27);
                h27.f16427z.setVisibility(8);
                Context R9 = cVar3.R();
                k.c(str10);
                a.g(R9, str10);
                return r.f2055a;
            default:
                GetDaftarAjuanResponse getDaftarAjuanResponse = (GetDaftarAjuanResponse) obj;
                C1802c cVar4 = this.f23682b;
                int i10 = 0;
                String str11 = null;
                if (cVar4.f23692u0) {
                    ItemDaftarAjuan data5 = getDaftarAjuanResponse.getData();
                    if (data5 != null) {
                        arrayList3 = data5.getData();
                    } else {
                        arrayList3 = null;
                    }
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        ItemDaftarAjuan data6 = getDaftarAjuanResponse.getData();
                        if (data6 != null) {
                            arrayList4 = data6.getData();
                        } else {
                            arrayList4 = null;
                        }
                        H h28 = cVar4.f23684X;
                        k.c(h28);
                        h28.f16391N.setVisibility(8);
                        H h29 = cVar4.f23684X;
                        k.c(h29);
                        h29.f16386I.setVisibility(0);
                        H h30 = cVar4.f23684X;
                        k.c(h30);
                        k.c(arrayList4);
                        h30.f16414n0.setText(arrayList4.get(0).getNama());
                        H h31 = cVar4.f23684X;
                        k.c(h31);
                        h31.f16400X.setText(arrayList4.get(0).getKeterangan());
                        String wkt_proses = arrayList4.get(0).getWkt_proses();
                        if (wkt_proses != null) {
                            str3 = wkt_proses.substring(0, 19);
                            k.e(str3, "substring(...)");
                        } else {
                            str3 = null;
                        }
                        H h32 = cVar4.f23684X;
                        k.c(h32);
                        h32.f16396T.setText(e.a(str3, "yyyy-MM-dd HH:mm:ss", true, true));
                        U8.a.f5785a.getClass();
                        C1868e.j(new Object[0]);
                        ArrayList<PetugasSetujuCutiItem> petugasSetujus = arrayList4.get(0).getPetugasSetujus();
                        if (petugasSetujus != null) {
                            for (PetugasSetujuCutiItem petugasSetujuCutiItem : petugasSetujus) {
                                UserDataCuti users = petugasSetujuCutiItem.getUsers();
                                if (users != null) {
                                    num4 = users.getUserId();
                                } else {
                                    num4 = null;
                                }
                                User i11 = cVar4.b0().i();
                                if (i11 != null) {
                                    num5 = i11.getUserId();
                                } else {
                                    num5 = null;
                                }
                                if (k.a(num4, num5) && (mStatus2 = petugasSetujuCutiItem.getMStatus()) != null) {
                                    H h33 = cVar4.f23684X;
                                    k.c(h33);
                                    TextView textView6 = h33.f16406d0;
                                    k.e(textView6, "tvLabelAprov1");
                                    a.r(textView6, mStatus2);
                                }
                            }
                        }
                        Integer cutiId3 = arrayList4.get(0).getCutiId();
                        k.c(cutiId3);
                        cVar4.f23687p0 = cutiId3.intValue();
                        H h34 = cVar4.f23684X;
                        k.c(h34);
                        CircleImageView circleImageView = h34.f16384G;
                        k.e(circleImageView, "imgProfileApprov1");
                        UserDataCuti users2 = arrayList4.get(0).getUsers();
                        if (users2 != null) {
                            str4 = users2.getFileFoto();
                        } else {
                            str4 = null;
                        }
                        e.o(circleImageView, str4);
                        if (arrayList4.size() > 1) {
                            H h35 = cVar4.f23684X;
                            k.c(h35);
                            h35.f16379B.setVisibility(0);
                            H h36 = cVar4.f23684X;
                            k.c(h36);
                            h36.f16416p0.setText(arrayList4.get(1).getNama());
                            H h37 = cVar4.f23684X;
                            k.c(h37);
                            h37.f16402Z.setText(arrayList4.get(1).getKeterangan());
                            String wkt_proses2 = arrayList4.get(1).getWkt_proses();
                            if (wkt_proses2 != null) {
                                str5 = wkt_proses2.substring(0, 19);
                                k.e(str5, "substring(...)");
                            } else {
                                str5 = null;
                            }
                            H h38 = cVar4.f23684X;
                            k.c(h38);
                            h38.f16397U.setText(e.a(str5, "yyyy-MM-dd HH:mm:ss", true, true));
                            H h39 = cVar4.f23684X;
                            k.c(h39);
                            CircleImageView circleImageView2 = h39.f16385H;
                            k.e(circleImageView2, "imgProfileApprov2");
                            UserDataCuti users3 = arrayList4.get(1).getUsers();
                            if (users3 != null) {
                                str6 = users3.getFileFoto();
                            } else {
                                str6 = null;
                            }
                            e.o(circleImageView2, str6);
                            ArrayList<PetugasSetujuCutiItem> petugasSetujus2 = arrayList4.get(1).getPetugasSetujus();
                            if (petugasSetujus2 != null) {
                                for (PetugasSetujuCutiItem petugasSetujuCutiItem2 : petugasSetujus2) {
                                    UserDataCuti users4 = petugasSetujuCutiItem2.getUsers();
                                    if (users4 != null) {
                                        num2 = users4.getUserId();
                                    } else {
                                        num2 = null;
                                    }
                                    User i12 = cVar4.b0().i();
                                    if (i12 != null) {
                                        num3 = i12.getUserId();
                                    } else {
                                        num3 = null;
                                    }
                                    if (k.a(num2, num3) && (mStatus = petugasSetujuCutiItem2.getMStatus()) != null) {
                                        H h40 = cVar4.f23684X;
                                        k.c(h40);
                                        TextView textView7 = h40.e0;
                                        k.e(textView7, "tvLabelAprov2");
                                        a.r(textView7, mStatus);
                                    }
                                }
                            }
                            Integer cutiId4 = arrayList4.get(1).getCutiId();
                            k.c(cutiId4);
                            cVar4.f23688q0 = cutiId4.intValue();
                        }
                    }
                } else {
                    ItemDaftarAjuan data7 = getDaftarAjuanResponse.getData();
                    if (data7 != null) {
                        arrayList = data7.getData();
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        H h41 = cVar4.f23684X;
                        k.c(h41);
                        h41.f16382E.setVisibility(8);
                        H h42 = cVar4.f23684X;
                        k.c(h42);
                        h42.f16427z.setVisibility(8);
                    } else {
                        H h43 = cVar4.f23684X;
                        k.c(h43);
                        h43.f16382E.setVisibility(0);
                        H h44 = cVar4.f23684X;
                        k.c(h44);
                        ItemDaftarAjuan data8 = getDaftarAjuanResponse.getData();
                        if (data8 == null || (total = data8.getTotal()) == null) {
                            i6 = 0;
                        } else {
                            i6 = total.intValue();
                        }
                        if (i6 > 9) {
                            str2 = "9+";
                        } else {
                            ItemDaftarAjuan data9 = getDaftarAjuanResponse.getData();
                            if (data9 != null) {
                                num = data9.getTotal();
                            } else {
                                num = null;
                            }
                            str2 = String.valueOf(num);
                        }
                        h44.f16405c0.setText(str2);
                        b bVar = cVar4.f23689r0;
                        if (bVar != null) {
                            ItemDaftarAjuan data10 = getDaftarAjuanResponse.getData();
                            if (data10 != null) {
                                arrayList2 = data10.getData();
                            } else {
                                arrayList2 = null;
                            }
                            bVar.k(arrayList2);
                            C1868e eVar = U8.a.f5785a;
                            getDaftarAjuanResponse.toString();
                            eVar.getClass();
                            C1868e.j(new Object[0]);
                            C1868e.j(new Object[0]);
                            View findViewById = cVar4.S().findViewById(R.id.indicatorDaftarAjuan);
                            k.e(findViewById, "findViewById(...)");
                            CircleIndicator2 circleIndicator2 = (CircleIndicator2) findViewById;
                            H h45 = cVar4.f23684X;
                            k.c(h45);
                            L l5 = cVar4.f23691t0;
                            if (l5 != null) {
                                RecyclerView recyclerView = h45.f16393P;
                                circleIndicator2.f20669k = recyclerView;
                                circleIndicator2.f20670l = l5;
                                int i13 = -1;
                                circleIndicator2.j = -1;
                                O adapter = recyclerView.getAdapter();
                                if (adapter != null) {
                                    i10 = adapter.a();
                                }
                                Y layoutManager = circleIndicator2.f20669k.getLayoutManager();
                                if (layoutManager != null) {
                                    L l7 = circleIndicator2.f20670l;
                                    l7.getClass();
                                    if (layoutManager.e()) {
                                        view = L.d(layoutManager, l7.f(layoutManager));
                                    } else if (layoutManager.d()) {
                                        view = L.d(layoutManager, l7.e(layoutManager));
                                    } else {
                                        view = null;
                                    }
                                    if (view != null) {
                                        i13 = Y.G(view);
                                    }
                                }
                                circleIndicator2.a(i10, i13);
                                ArrayList arrayList5 = recyclerView.f7785x0;
                                h hVar = circleIndicator2.f20671m;
                                if (arrayList5 != null) {
                                    arrayList5.remove(hVar);
                                }
                                recyclerView.j(hVar);
                            } else {
                                k.m("pagerSnapHelper");
                                throw null;
                            }
                        } else {
                            k.m("persetujuanCutiAdapter");
                            throw null;
                        }
                    }
                    cVar4.f23692u0 = true;
                    o a02 = cVar4.a0();
                    Organisasi h46 = cVar4.b0().h();
                    if (h46 != null) {
                        str11 = h46.getOrganisasiKode();
                    }
                    o.f(a02, String.valueOf(str11), "5", "6", 8);
                }
                return r.f2055a;
        }
    }
}
