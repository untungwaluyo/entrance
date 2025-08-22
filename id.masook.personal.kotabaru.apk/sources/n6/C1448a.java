package n6;

import A6.h;
import B5.a;
import H0.L;
import H0.O;
import H0.Y;
import H7.r;
import L5.f;
import L5.g;
import N5.c;
import N5.e;
import S6.d;
import V7.l;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import g6.W;
import g6.X;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.responses.DataNotifikasiJumlahPresensiPegawai;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import me.relex.circleindicator.CircleIndicator2;
import s0.C1690F;
import s0.C1693a;
import s6.C1722b;
import t6.C1742b;
import y1.C1868e;

/* renamed from: n6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1448a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20848a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1454g f20849b;

    public /* synthetic */ C1448a(C1454g gVar, int i6) {
        this.f20848a = i6;
        this.f20849b = gVar;
    }

    public final Object invoke(Object obj) {
        int i6;
        double d9;
        c cVar;
        int i9;
        Integer k_pelanggan;
        switch (this.f20848a) {
            case 0:
                DataNotifikasiJumlahPresensiPegawai dataNotifikasiJumlahPresensiPegawai = (DataNotifikasiJumlahPresensiPegawai) obj;
                if (k.a(dataNotifikasiJumlahPresensiPegawai.isNotifikasiAbsen(), Boolean.TRUE)) {
                    Boolean lastMonthPeriode = dataNotifikasiJumlahPresensiPegawai.getLastMonthPeriode();
                    C1722b bVar = null;
                    if (lastMonthPeriode != null) {
                        boolean booleanValue = lastMonthPeriode.booleanValue();
                        Integer batasTanggal = dataNotifikasiJumlahPresensiPegawai.getBatasTanggal();
                        if (batasTanggal != null) {
                            int intValue = batasTanggal.intValue();
                            Integer jumlahAbsen = dataNotifikasiJumlahPresensiPegawai.getJumlahAbsen();
                            if (jumlahAbsen != null) {
                                int intValue2 = jumlahAbsen.intValue();
                                bVar = new C1722b();
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("lastMonthPeriode", booleanValue);
                                bundle.putInt("batasTanggal", intValue);
                                bundle.putInt("jumlahAbsen", intValue2);
                                bVar.V(bundle);
                            }
                        }
                    }
                    if (bVar != null) {
                        bVar.f0(this.f20849b.P().n(), C1722b.class.getSimpleName());
                    }
                }
                return r.f2055a;
            case 1:
                List list = (List) obj;
                C1454g gVar = this.f20849b;
                gVar.f20869H0 = list;
                u uVar = gVar.f20874p0;
                View view = null;
                if (uVar != null) {
                    uVar.k(list);
                    if (gVar.f20869H0.isEmpty()) {
                        W w7 = gVar.f20873Z;
                        k.c(w7);
                        w7.f16487B.setVisibility(8);
                        W w9 = gVar.f20873Z;
                        k.c(w9);
                        w9.f16489D.setVisibility(8);
                    } else {
                        if (k.a(gVar.g0().f4130c.getString("TampilKuesionerDialog", ""), "1")) {
                            List list2 = gVar.f20869H0;
                            ArrayList arrayList = new ArrayList();
                            for (Object next : list2) {
                                String str = ((g) next).f3771f;
                                if (str != null) {
                                    d9 = Double.parseDouble(str);
                                } else {
                                    d9 = 0.0d;
                                }
                                if (d9 < 100.0d) {
                                    arrayList.add(next);
                                }
                            }
                            gVar.k0(arrayList);
                        }
                        if (list.size() <= 1) {
                            W w10 = gVar.f20873Z;
                            k.c(w10);
                            w10.f16487B.setVisibility(8);
                        } else {
                            View findViewById = gVar.S().findViewById(R.id.indicator);
                            k.e(findViewById, "findViewById(...)");
                            CircleIndicator2 circleIndicator2 = (CircleIndicator2) findViewById;
                            W w11 = gVar.f20873Z;
                            k.c(w11);
                            L l5 = gVar.f20867F0;
                            if (l5 != null) {
                                RecyclerView recyclerView = w11.f16490E;
                                circleIndicator2.f20669k = recyclerView;
                                circleIndicator2.f20670l = l5;
                                int i10 = -1;
                                circleIndicator2.j = -1;
                                O adapter = recyclerView.getAdapter();
                                if (adapter == null) {
                                    i6 = 0;
                                } else {
                                    i6 = adapter.a();
                                }
                                Y layoutManager = circleIndicator2.f20669k.getLayoutManager();
                                if (layoutManager != null) {
                                    L l7 = circleIndicator2.f20670l;
                                    l7.getClass();
                                    if (layoutManager.e()) {
                                        view = L.d(layoutManager, l7.f(layoutManager));
                                    } else if (layoutManager.d()) {
                                        view = L.d(layoutManager, l7.e(layoutManager));
                                    }
                                    if (view != null) {
                                        i10 = Y.G(view);
                                    }
                                }
                                circleIndicator2.a(i6, i10);
                                ArrayList arrayList2 = recyclerView.f7785x0;
                                h hVar = circleIndicator2.f20671m;
                                if (arrayList2 != null) {
                                    arrayList2.remove(hVar);
                                }
                                recyclerView.j(hVar);
                            } else {
                                k.m("pagerSnapHelper");
                                throw null;
                            }
                        }
                    }
                    return r.f2055a;
                }
                k.m("kuesionersAdapter");
                throw null;
            case 2:
                String str2 = (String) obj;
                W w12 = this.f20849b.f20873Z;
                k.c(w12);
                w12.f16489D.setVisibility(8);
                return r.f2055a;
            case 3:
                C1454g gVar2 = this.f20849b;
                f fVar = (f) obj;
                if (fVar != null) {
                    e d10 = gVar2.g0().d();
                    if (d10 != null) {
                        Organisasi h5 = gVar2.g0().h();
                        if (h5 == null || (k_pelanggan = h5.getK_pelanggan()) == null) {
                            i9 = 4;
                        } else {
                            i9 = k_pelanggan.intValue();
                        }
                        cVar = new c(fVar, d10, i9);
                    } else {
                        cVar = null;
                    }
                    W w13 = gVar2.f20873Z;
                    k.c(w13);
                    X x = (X) w13;
                    x.f16497L = cVar;
                    synchronized (x) {
                        x.f16506N |= 4;
                    }
                    x.o();
                    x.D();
                    gVar2.f20866E0 = fVar;
                    Integer num = fVar.f3741G;
                    if (num != null && num.intValue() == 1) {
                        W w14 = gVar2.f20873Z;
                        k.c(w14);
                        w14.f16502y.f16368t.setVisibility(8);
                    } else {
                        W w15 = gVar2.f20873Z;
                        k.c(w15);
                        w15.f16502y.f16368t.setVisibility(0);
                    }
                }
                return r.f2055a;
            case 4:
                k.f((Context) obj, "$this$runOnUiThread");
                W w16 = this.f20849b.f20873Z;
                k.c(w16);
                w16.f16493H.animate().alpha(1.0f).setDuration(300);
                return r.f2055a;
            case 5:
                k.f((Context) obj, "$this$runOnUiThread");
                C1454g gVar3 = this.f20849b;
                gVar3.P().getWindow().clearFlags(16);
                C1690F n5 = gVar3.P().n();
                n5.getClass();
                new C1742b().e0(new C1693a(n5), C1742b.class.getSimpleName());
                W w17 = gVar3.f20873Z;
                k.c(w17);
                w17.f16493H.animate().alpha(1.0f).setDuration(300);
                return r.f2055a;
            case 6:
                k.f((Context) obj, "$this$runOnUiThread");
                W w18 = this.f20849b.f20873Z;
                k.c(w18);
                w18.f16493H.animate().alpha(1.0f).setDuration(300);
                return r.f2055a;
            case 7:
                Context context = (Context) obj;
                k.f(context, "$this$runOnUiThread");
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Perhatian");
                builder.setMessage("Ada data yang perlu diupdate, atau mungkin Anda belum berlangganan, silahkan login kembali!");
                builder.setCancelable(false);
                builder.setPositiveButton(17039370, new a(new C1448a(this.f20849b, 11), 0));
                k.e(builder.show(), "show(...)");
                return r.f2055a;
            case 8:
                ArrayList arrayList3 = (ArrayList) obj;
                k.c(arrayList3);
                boolean isEmpty = arrayList3.isEmpty();
                C1454g gVar4 = this.f20849b;
                if (!isEmpty) {
                    W w19 = gVar4.f20873Z;
                    k.c(w19);
                    w19.f16503z.f16374t.setVisibility(0);
                    W w20 = gVar4.f20873Z;
                    k.c(w20);
                    RecyclerView recyclerView2 = w20.f16503z.f16375u;
                    FragmentActivity l8 = gVar4.l();
                    if (l8 != null) {
                        l8.getApplicationContext();
                    }
                    recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                    W w21 = gVar4.f20873Z;
                    k.c(w21);
                    RecyclerView recyclerView3 = w21.f16503z.f16375u;
                    d dVar = gVar4.f20868G0;
                    if (dVar != null) {
                        recyclerView3.setAdapter(dVar);
                        d dVar2 = gVar4.f20868G0;
                        if (dVar2 != null) {
                            dVar2.k(arrayList3);
                        } else {
                            k.m("presensiDitolakAdapter");
                            throw null;
                        }
                    } else {
                        k.m("presensiDitolakAdapter");
                        throw null;
                    }
                } else {
                    W w22 = gVar4.f20873Z;
                    k.c(w22);
                    w22.f16503z.f16374t.setVisibility(8);
                }
                return r.f2055a;
            case 9:
                k.f((DialogInterface) obj, "it");
                this.f20849b.P().finish();
                return r.f2055a;
            case 10:
                k.f((DialogInterface) obj, "it");
                this.f20849b.g0().m();
                return r.f2055a;
            case 11:
                k.f((DialogInterface) obj, "it");
                this.f20849b.g0().m();
                return r.f2055a;
            case 12:
                Integer num2 = (Integer) obj;
                if ((num2 != null && num2.intValue() == 401) || ((num2 != null && num2.intValue() == 400) || (num2 != null && num2.intValue() == 520))) {
                    this.f20849b.g0().m();
                }
                return r.f2055a;
            default:
                String str3 = (String) obj;
                k.c(str3);
                if (str3.length() > 0) {
                    C1868e eVar = U8.a.f5785a;
                    "error ".concat(str3);
                    eVar.getClass();
                    C1868e.g(new Object[0]);
                    Context applicationContext = this.f20849b.P().getApplicationContext();
                    k.e(applicationContext, "getApplicationContext(...)");
                    W6.a.g(applicationContext, str3);
                }
                return r.f2055a;
        }
    }
}
