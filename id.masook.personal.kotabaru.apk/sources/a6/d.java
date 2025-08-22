package A6;

import B6.b;
import H0.C0005c;
import H0.H;
import H0.o0;
import I2.C0075g;
import I7.n;
import M5.c;
import U8.a;
import W6.e;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import d0.C0829c;
import d8.l;
import de.hdodenhof.circleimageview.CircleImageView;
import g6.p0;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.masookpersonal.data.remote.models.cuti.ItemDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final class d extends H {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f136e;

    /* renamed from: f  reason: collision with root package name */
    public Object f137f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(C0005c cVar, int i6) {
        super(cVar);
        this.f136e = i6;
    }

    public final void e(o0 o0Var, int i6) {
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        String str5;
        String tglAkhir;
        int i9 = i6;
        switch (this.f136e) {
            case 0:
                DataDaftarAjuan dataDaftarAjuan = (DataDaftarAjuan) j(i9);
                C0075g gVar = ((c) o0Var).f135u;
                ((TextView) gVar.f2504f).setText(dataDaftarAjuan.getNama());
                ((TextView) gVar.f2502d).setText(dataDaftarAjuan.getKeterangan());
                String wkt_proses = dataDaftarAjuan.getWkt_proses();
                String str6 = null;
                if (wkt_proses != null) {
                    str = wkt_proses.substring(0, 19);
                    k.e(str, "substring(...)");
                } else {
                    str = null;
                }
                ((TextView) gVar.f2501c).setText(e.a(str, "yyyy-MM-dd HH:mm:ss", true, true));
                MStatusDaftarCuti mStatus = dataDaftarAjuan.getMStatus();
                if (mStatus != null) {
                    str2 = mStatus.getStatus();
                } else {
                    str2 = null;
                }
                TextView textView = (TextView) gVar.f2503e;
                textView.setText(str2);
                ((ConstraintLayout) gVar.f2499a).setOnClickListener(new a(dataDaftarAjuan, 0));
                CircleImageView circleImageView = (CircleImageView) gVar.f2500b;
                UserDataCuti users = dataDaftarAjuan.getUsers();
                if (users != null) {
                    str3 = users.getFileFoto();
                } else {
                    str3 = null;
                }
                e.o(circleImageView, str3);
                Integer cutiId = dataDaftarAjuan.getCutiId();
                String tglAkhir2 = dataDaftarAjuan.getTglAkhir();
                String keterangan = dataDaftarAjuan.getKeterangan();
                Object fileLampiran = dataDaftarAjuan.getFileLampiran();
                String nama = dataDaftarAjuan.getNama();
                String tglAwal = dataDaftarAjuan.getTglAwal();
                String created_at = dataDaftarAjuan.getCreated_at();
                Object lampiran = dataDaftarAjuan.getLampiran();
                MStatusDaftarCuti mStatus2 = dataDaftarAjuan.getMStatus();
                if (mStatus2 != null) {
                    num = mStatus2.getKStatus();
                } else {
                    num = null;
                }
                MStatusDaftarCuti mStatus3 = dataDaftarAjuan.getMStatus();
                if (mStatus3 != null) {
                    str6 = mStatus3.getStatus();
                }
                ItemDaftarCuti itemDaftarCuti = new ItemDaftarCuti(cutiId, tglAkhir2, keterangan, fileLampiran, nama, tglAwal, created_at, lampiran, new MStatusDaftarCuti(num, str6), dataDaftarAjuan.getKStatus(), dataDaftarAjuan.getTingkat());
                C1868e eVar = a.f5785a;
                Objects.toString(dataDaftarAjuan.getMStatus());
                eVar.getClass();
                C1868e.j(new Object[0]);
                MStatusDaftarCuti mStatus4 = itemDaftarCuti.getMStatus();
                if (mStatus4 != null) {
                    W6.a.r(textView, mStatus4);
                    return;
                }
                return;
            case 1:
                ItemDaftarCuti itemDaftarCuti2 = (ItemDaftarCuti) j(i9);
                D8.a aVar = ((b) o0Var).f422u;
                ((TextView) aVar.f670b).setText(itemDaftarCuti2.getNama());
                ((TextView) aVar.f673e).setText(itemDaftarCuti2.getKeterangan());
                String tglAwal2 = itemDaftarCuti2.getTglAwal();
                String str7 = null;
                if (tglAwal2 == null || (tglAkhir = itemDaftarCuti2.getTglAkhir()) == null) {
                    str4 = null;
                } else {
                    str4 = W6.a.a(tglAwal2, tglAkhir);
                }
                ((TextView) aVar.f672d).setText(str4);
                MStatusDaftarCuti mStatus5 = itemDaftarCuti2.getMStatus();
                if (mStatus5 != null) {
                    str5 = mStatus5.getStatus();
                } else {
                    str5 = null;
                }
                TextView textView2 = (TextView) aVar.f674f;
                textView2.setText(str5);
                ((ConstraintLayout) aVar.f671c).setOnClickListener(new B6.a(itemDaftarCuti2, 0));
                Integer cutiId2 = itemDaftarCuti2.getCutiId();
                String tglAkhir3 = itemDaftarCuti2.getTglAkhir();
                String keterangan2 = itemDaftarCuti2.getKeterangan();
                Object fileLampiran2 = itemDaftarCuti2.getFileLampiran();
                String nama2 = itemDaftarCuti2.getNama();
                String tglAwal3 = itemDaftarCuti2.getTglAwal();
                String created_at2 = itemDaftarCuti2.getCreated_at();
                Object lampiran2 = itemDaftarCuti2.getLampiran();
                Integer kStatus = itemDaftarCuti2.getKStatus();
                MStatusDaftarCuti mStatus6 = itemDaftarCuti2.getMStatus();
                if (mStatus6 != null) {
                    str7 = mStatus6.getStatus();
                }
                MStatusDaftarCuti mStatus7 = new ItemDaftarCuti(cutiId2, tglAkhir3, keterangan2, fileLampiran2, nama2, tglAwal3, created_at2, lampiran2, new MStatusDaftarCuti(kStatus, str7), itemDaftarCuti2.getKStatus(), itemDaftarCuti2.getTingkat()).getMStatus();
                if (mStatus7 != null) {
                    W6.a.r(textView2, mStatus7);
                    return;
                }
                return;
            default:
                D6.e eVar2 = (D6.e) o0Var;
                DataKategori dataKategori = (DataKategori) j(i9);
                p0 p0Var = (p0) eVar2.f658u;
                p0Var.f16679w = dataKategori;
                synchronized (p0Var) {
                    p0Var.f16690y |= 1;
                }
                p0Var.o();
                p0Var.D();
                M5.b bVar = (M5.b) this.f137f;
                if (bVar != null) {
                    HashMap f9 = bVar.f();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : f9.entrySet()) {
                        if (l.D((CharSequence) entry.getKey(), "cuti_kategori_id", false) && k.a(entry.getValue(), String.valueOf(dataKategori.getCutiKategoriId()))) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        eVar2.f658u.f16676t.setChecked(true);
                    }
                    eVar2.f658u.f16677u.setOnClickListener(new B6.a(eVar2, 1));
                    eVar2.f658u.f16676t.setOnCheckedChangeListener(new D6.d(dataKategori, 0));
                    return;
                }
                k.m("sessionManager");
                throw null;
        }
    }

    /* JADX WARNING: type inference failed for: r8v1, types: [A6.c, H0.o0] */
    /* JADX WARNING: type inference failed for: r8v2, types: [B6.b, H0.o0] */
    /* JADX WARNING: type inference failed for: r2v2, types: [D6.e, H0.o0] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        ViewGroup viewGroup2 = viewGroup;
        int i9 = R.id.tvtitleCuti;
        switch (this.f136e) {
            case 0:
                k.f(viewGroup2, "parent");
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_approv_cuti, viewGroup2, false);
                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                CircleImageView circleImageView = (CircleImageView) C0540e2.n(inflate, R.id.imgProfileDaftarAjuan);
                if (circleImageView != null) {
                    TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDateRiwayatCuti);
                    if (textView != null) {
                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvDescCuti);
                        if (textView2 != null) {
                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvLabelCuti);
                            if (textView3 != null) {
                                TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvtitleCuti);
                                if (textView4 != null) {
                                    C0075g gVar = new C0075g(constraintLayout, (View) constraintLayout, (View) circleImageView, textView, textView2, textView3, textView4);
                                    ? o0Var = new o0(constraintLayout);
                                    o0Var.f135u = gVar;
                                    return o0Var;
                                }
                            } else {
                                i9 = R.id.tvLabelCuti;
                            }
                        } else {
                            i9 = R.id.tvDescCuti;
                        }
                    } else {
                        i9 = R.id.tvDateRiwayatCuti;
                    }
                } else {
                    i9 = R.id.imgProfileDaftarAjuan;
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i9)));
            case 1:
                k.f(viewGroup2, "parent");
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_list_cuti, viewGroup2, false);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate2;
                TextView textView5 = (TextView) C0540e2.n(inflate2, R.id.tvDateRiwayatCuti);
                if (textView5 != null) {
                    TextView textView6 = (TextView) C0540e2.n(inflate2, R.id.tvDescCuti);
                    if (textView6 != null) {
                        TextView textView7 = (TextView) C0540e2.n(inflate2, R.id.tvLabelCuti);
                        if (textView7 != null) {
                            TextView textView8 = (TextView) C0540e2.n(inflate2, R.id.tvtitleCuti);
                            if (textView8 != null) {
                                D8.a aVar = new D8.a(constraintLayout2, constraintLayout2, textView5, textView6, textView7, textView8, 10);
                                ? o0Var2 = new o0(constraintLayout2);
                                o0Var2.f422u = aVar;
                                return o0Var2;
                            }
                        } else {
                            i9 = R.id.tvLabelCuti;
                        }
                    } else {
                        i9 = R.id.tvDescCuti;
                    }
                } else {
                    i9 = R.id.tvDateRiwayatCuti;
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate2.getResources().getResourceName(i9)));
            default:
                k.f(viewGroup2, "parent");
                Context context = viewGroup.getContext();
                k.f(context, "<set-?>");
                this.f137f = new M5.b(context, new c(context));
                LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
                int i10 = g6.o0.x;
                g6.o0 o0Var3 = (g6.o0) C0829c.b(from, R.layout.item_filter_jenis_cuti, viewGroup2, false);
                k.e(o0Var3, "inflate(...)");
                ? o0Var4 = new o0(o0Var3.f15545i);
                o0Var4.f658u = o0Var3;
                return o0Var4;
        }
    }

    public void l(List list) {
        List list2 = this.f1568d.f1656f;
        k.e(list2, "getCurrentList(...)");
        ArrayList q02 = n.q0(list2);
        q02.addAll(list);
        k(q02);
    }

    public void m(String str, List list) {
        String keterangan;
        String keterangan2;
        switch (this.f136e) {
            case 0:
                k.f(list, "list");
                if (str == null || !(!l.N(str))) {
                    this.f137f = n.q0(list);
                } else {
                    this.f137f = n.q0(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        DataDaftarAjuan dataDaftarAjuan = (DataDaftarAjuan) next;
                        String nama = dataDaftarAjuan.getNama();
                        if ((nama != null && l.D(nama, str, true)) || ((keterangan = dataDaftarAjuan.getKeterangan()) != null && l.D(keterangan, str, true))) {
                            arrayList.add(next);
                        }
                    }
                    list = arrayList;
                }
                k(list);
                return;
            default:
                k.f(list, "list");
                if (str == null || !(!l.N(str))) {
                    this.f137f = n.q0(list);
                } else {
                    this.f137f = n.q0(list);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        ItemDaftarCuti itemDaftarCuti = (ItemDaftarCuti) next2;
                        String nama2 = itemDaftarCuti.getNama();
                        if ((nama2 != null && l.D(nama2, str, true)) || ((keterangan2 = itemDaftarCuti.getKeterangan()) != null && l.D(keterangan2, str, true))) {
                            arrayList2.add(next2);
                        }
                    }
                    list = arrayList2;
                }
                k(list);
                return;
        }
    }
}
