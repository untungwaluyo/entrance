package I6;

import A6.h;
import A6.i;
import H7.j;
import M5.b;
import N8.c;
import S6.d;
import S6.g;
import W6.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.C0981a;
import id.masook.masookpersonal.data.remote.models.DataRiwayatBottom;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.joda.time.DurationFieldType;
import org.joda.time.chrono.ISOChronology;
import x5.C1843b;

public final class r extends C1843b {

    /* renamed from: W  reason: collision with root package name */
    public b f2746W;

    /* renamed from: X  reason: collision with root package name */
    public C0981a f2747X;

    /* renamed from: Y  reason: collision with root package name */
    public Z f2748Y;

    /* renamed from: Z  reason: collision with root package name */
    public final j f2749Z = new j(new o(this, 0));

    /* renamed from: p0  reason: collision with root package name */
    public final j f2750p0 = new j(new o(this, 1));

    /* renamed from: q0  reason: collision with root package name */
    public LinearLayoutManager f2751q0;

    /* renamed from: r0  reason: collision with root package name */
    public n f2752r0;

    /* renamed from: s0  reason: collision with root package name */
    public d f2753s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f2754t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f2755u0;
    public int v0 = 1;

    /* renamed from: w0  reason: collision with root package name */
    public boolean f2756w0 = true;

    /* renamed from: x0  reason: collision with root package name */
    public final ArrayList f2757x0 = new ArrayList();

    /* renamed from: y0  reason: collision with root package name */
    public final String f2758y0 = "";

    /* JADX WARNING: type inference failed for: r13v20, types: [java.lang.Object, g6.a] */
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_content_history_presensi, viewGroup, false);
        int i6 = R.id.btn_filter;
        Button button = (Button) C0540e2.n(inflate, R.id.btn_filter);
        if (button != null) {
            i6 = R.id.empty_data;
            TextView textView = (TextView) C0540e2.n(inflate, R.id.empty_data);
            if (textView != null) {
                i6 = R.id.ic_filter;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.ic_filter);
                if (linearLayoutCompat != null) {
                    i6 = R.id.imgAlertInfoRiwayat;
                    if (((ImageView) C0540e2.n(inflate, R.id.imgAlertInfoRiwayat)) != null) {
                        i6 = R.id.imgBgnotData;
                        if (((ImageView) C0540e2.n(inflate, R.id.imgBgnotData)) != null) {
                            i6 = R.id.infoJPresensiRiwayat;
                            ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.infoJPresensiRiwayat);
                            if (constraintLayout != null) {
                                i6 = R.id.llcFilter;
                                if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcFilter)) != null) {
                                    i6 = R.id.llcNodataAJuan;
                                    if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcNodataAJuan)) != null) {
                                        i6 = R.id.pbHistory;
                                        ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pbHistory);
                                        if (progressBar != null) {
                                            i6 = R.id.rvlistHistoryPresensi;
                                            RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvlistHistoryPresensi);
                                            if (recyclerView != null) {
                                                i6 = R.id.rvlistHistoryPresensiDitolak;
                                                RecyclerView recyclerView2 = (RecyclerView) C0540e2.n(inflate, R.id.rvlistHistoryPresensiDitolak);
                                                if (recyclerView2 != null) {
                                                    i6 = R.id.tvDescNoajuan;
                                                    if (((TextView) C0540e2.n(inflate, R.id.tvDescNoajuan)) != null) {
                                                        i6 = R.id.tvFilterDate;
                                                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvFilterDate);
                                                        if (textView2 != null) {
                                                            i6 = R.id.tvFilterKategori;
                                                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvFilterKategori);
                                                            if (textView3 != null) {
                                                                i6 = R.id.tv_filter_tgl;
                                                                TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tv_filter_tgl);
                                                                if (textView4 != null) {
                                                                    i6 = R.id.tvInfoRiwayat;
                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvInfoRiwayat)) != null) {
                                                                        i6 = R.id.tvtitleNoAjuan;
                                                                        if (((TextView) C0540e2.n(inflate, R.id.tvtitleNoAjuan)) != null) {
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate;
                                                                            ? obj = new Object();
                                                                            obj.f16517e = button;
                                                                            obj.f16513a = textView;
                                                                            obj.f16518f = linearLayoutCompat;
                                                                            obj.f16514b = constraintLayout;
                                                                            obj.f16519g = progressBar;
                                                                            obj.f16520h = recyclerView;
                                                                            obj.f16521i = recyclerView2;
                                                                            obj.f16515c = textView2;
                                                                            obj.f16516d = textView3;
                                                                            obj.j = textView4;
                                                                            this.f2747X = obj;
                                                                            k.e(constraintLayout2, "getRoot(...)");
                                                                            return constraintLayout2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void E() {
        this.f23074E = true;
        c0().f2790f.j(s());
        c0().f2791g.j(s());
        c0().f2792h.j(s());
        e0().f5371d.j(s());
        e0().f5372e.j(s());
        e0().f5373f.j(s());
        this.f2747X = null;
    }

    public final void I() {
        this.f23074E = true;
        if (!k.a(Q().getString("jenisTab"), "historyPresensi")) {
            C0981a aVar = this.f2747X;
            k.c(aVar);
            ((TextView) aVar.f16515c).setVisibility(8);
            C0981a aVar2 = this.f2747X;
            k.c(aVar2);
            ((TextView) aVar2.f16516d).setVisibility(8);
            a.f6258l = false;
        }
    }

    public final void K() {
        this.f23074E = true;
        L8.d.b().i(this);
    }

    public final void L() {
        L8.d.b().k(this);
        this.f23074E = true;
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            a.f6255h = false;
            a.f6256i = false;
            a.j = "";
            a.f6257k = "";
            a.f6251d = false;
            a.f6252e = false;
            a.f6253f = false;
            a.f6254g = false;
            if (!k.a(Q().getString("jenisTab"), "historyPresensi")) {
                d0();
            } else if (k.a(Q().getString("isAktivitas"), "0")) {
                a0();
            } else {
                b0();
            }
            C0981a aVar = this.f2747X;
            k.c(aVar);
            ((TextView) aVar.f16515c).setOnClickListener(new q(this, 0));
            C0981a aVar2 = this.f2747X;
            k.c(aVar2);
            ((TextView) aVar2.f16516d).setOnClickListener(new q(this, 1));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final n Z() {
        n nVar = this.f2752r0;
        if (nVar != null) {
            return nVar;
        }
        k.m("adapterHistory");
        throw null;
    }

    public final void a0() {
        Integer userId;
        try {
            C0981a aVar = this.f2747X;
            k.c(aVar);
            ((ConstraintLayout) aVar.f16514b).setVisibility(0);
            g0();
            DateTime dateTime = new DateTime();
            String c9 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime);
            PrintStream printStream = System.out;
            printStream.println("Tanggal Hari Ini: " + c9);
            String c10 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime.k(7));
            printStream.println("Tanggal 7 Hari Sebelumnya: " + c10);
            User i6 = f0().i();
            if (!(i6 == null || (userId = i6.getUserId()) == null)) {
                int intValue = userId.intValue();
                y c02 = c0();
                k.c(c10);
                k.c(c9);
                c02.e(intValue, c10, c9, "0", (String) null, (String) null, (String) null, (String) null);
            }
            c0().f2800q.d(s(), new i(new p(this, 2), 5));
            c0().f2799p.d(s(), new i(new p(this, 3), 5));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void b0() {
        Integer userId;
        try {
            C0981a aVar = this.f2747X;
            k.c(aVar);
            ((ConstraintLayout) aVar.f16514b).setVisibility(0);
            g0();
            DateTime dateTime = new DateTime();
            String c9 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime);
            PrintStream printStream = System.out;
            printStream.println("Tanggal Hari Ini: " + c9);
            String c10 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime.k(7));
            printStream.println("Tanggal 7 Hari Sebelumnya: " + c10);
            User i6 = f0().i();
            if (!(i6 == null || (userId = i6.getUserId()) == null)) {
                int intValue = userId.intValue();
                y c02 = c0();
                k.c(c10);
                k.c(c9);
                c02.e(intValue, c10, c9, "1", (String) null, (String) null, (String) null, (String) null);
            }
            c0().f2800q.d(s(), new i(new p(this, 0), 5));
            c0().f2799p.d(s(), new i(new p(this, 1), 5));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final y c0() {
        return (y) this.f2749Z.getValue();
    }

    public final void d0() {
        Integer userId;
        try {
            C0981a aVar = this.f2747X;
            k.c(aVar);
            ((RecyclerView) aVar.f16520h).setVisibility(8);
            C0981a aVar2 = this.f2747X;
            k.c(aVar2);
            ((RecyclerView) aVar2.f16521i).setVisibility(0);
            C0981a aVar3 = this.f2747X;
            k.c(aVar3);
            ((ConstraintLayout) aVar3.f16514b).setVisibility(8);
            C0981a aVar4 = this.f2747X;
            k.c(aVar4);
            ((TextView) aVar4.f16515c).setVisibility(8);
            C0981a aVar5 = this.f2747X;
            k.c(aVar5);
            ((TextView) aVar5.f16516d).setVisibility(8);
            a.f6258l = false;
            C0981a aVar6 = this.f2747X;
            k.c(aVar6);
            ((LinearLayoutCompat) aVar6.f16518f).setVisibility(0);
            C0981a aVar7 = this.f2747X;
            k.c(aVar7);
            ((LinearLayoutCompat) aVar7.f16518f).setOnClickListener(new q(this, 2));
            C0981a aVar8 = this.f2747X;
            k.c(aVar8);
            ((Button) aVar8.f16517e).setOnClickListener(new q(this, 3));
            R();
            this.f2751q0 = new LinearLayoutManager(1);
            C0981a aVar9 = this.f2747X;
            k.c(aVar9);
            RecyclerView recyclerView = (RecyclerView) aVar9.f16521i;
            LinearLayoutManager linearLayoutManager = this.f2751q0;
            if (linearLayoutManager != null) {
                recyclerView.setLayoutManager(linearLayoutManager);
                C0981a aVar10 = this.f2747X;
                k.c(aVar10);
                RecyclerView recyclerView2 = (RecyclerView) aVar10.f16521i;
                d dVar = this.f2753s0;
                if (dVar != null) {
                    recyclerView2.setAdapter(dVar);
                    User i6 = f0().i();
                    if (!(i6 == null || (userId = i6.getUserId()) == null)) {
                        e0().e("", userId.intValue(), this.v0);
                    }
                    e0().f5371d.d(s(), new i(new p(this, 4), 5));
                    e0().f5373f.d(s(), new i(new p(this, 5), 5));
                    C0981a aVar11 = this.f2747X;
                    k.c(aVar11);
                    ((RecyclerView) aVar11.f16521i).j(new h(this, 3));
                    return;
                }
                k.m("presensiDitolakAdapter");
                throw null;
            }
            k.m("layoutManager");
            throw null;
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final g e0() {
        return (g) this.f2750p0.getValue();
    }

    public final b f0() {
        b bVar = this.f2746W;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    @L8.j
    public final void filterListPresensiDitolak(S6.b bVar) {
        Integer userId;
        k.f(bVar, "event");
        this.f2757x0.clear();
        User i6 = f0().i();
        if (i6 != null && (userId = i6.getUserId()) != null) {
            e0().e(bVar.f5357a, userId.intValue(), 1);
        }
    }

    @L8.j
    public final void filterRiwayatPresensi(z zVar) {
        Integer userId;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        z zVar2 = zVar;
        k.f(zVar2, "event");
        DataRiwayatBottom dataRiwayatBottom = zVar2.f2801a;
        if (dataRiwayatBottom.isOnlyDate()) {
            C0981a aVar = this.f2747X;
            k.c(aVar);
            ((TextView) aVar.f16515c).setVisibility(0);
        } else {
            C0981a aVar2 = this.f2747X;
            k.c(aVar2);
            ((TextView) aVar2.f16515c).setVisibility(8);
        }
        if (dataRiwayatBottom.isOnlyKategori()) {
            if (dataRiwayatBottom.getKategori().get(0) != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            a.f6254g = z9;
            if (dataRiwayatBottom.getKategori().get(1) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            a.f6251d = z10;
            if (dataRiwayatBottom.getKategori().get(2) != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            a.f6252e = z11;
            if (dataRiwayatBottom.getKategori().get(3) != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            a.f6253f = z12;
            C0981a aVar3 = this.f2747X;
            k.c(aVar3);
            ((TextView) aVar3.f16516d).setVisibility(0);
            a.f6258l = true;
        } else {
            a.f6251d = false;
            a.f6252e = false;
            a.f6253f = false;
            a.f6254g = false;
            C0981a aVar4 = this.f2747X;
            k.c(aVar4);
            ((TextView) aVar4.f16516d).setVisibility(8);
            a.f6258l = false;
        }
        if (dataRiwayatBottom.isAturTanggal()) {
            String tglAwal = dataRiwayatBottom.getTglAwal();
            k.f(tglAwal, "<set-?>");
            a.j = tglAwal;
            String tglEnd = dataRiwayatBottom.getTglEnd();
            k.f(tglEnd, "<set-?>");
            a.f6257k = tglEnd;
            C0981a aVar5 = this.f2747X;
            k.c(aVar5);
            ((TextView) aVar5.f16515c).setText(a.a(dataRiwayatBottom.getTglAwal(), dataRiwayatBottom.getTglEnd()));
        } else {
            a.j = "";
            a.f6257k = "";
            DateTime l5 = DateTime.l(dataRiwayatBottom.getTglAwal());
            DateTime l7 = DateTime.l(dataRiwayatBottom.getTglEnd());
            Days days = Days.f21392a;
            DurationFieldType durationFieldType = DurationFieldType.f21408g;
            AtomicReference atomicReference = c.f4379a;
            N8.a a3 = l5.a();
            if (a3 == null) {
                a3 = ISOChronology.U();
            }
            int c9 = Days.d(durationFieldType.a(a3).c(l7.b(), l5.b())).c();
            C0981a aVar6 = this.f2747X;
            k.c(aVar6);
            ((TextView) aVar6.f16515c).setText(Math.abs(c9) + " hari terakhir");
        }
        if (dataRiwayatBottom.getKategori().get(0) == null || dataRiwayatBottom.getKategori().get(1) == null || dataRiwayatBottom.getKategori().get(2) == null || dataRiwayatBottom.getKategori().get(3) == null) {
            String str = "";
            for (String str2 : dataRiwayatBottom.getKategori()) {
                if (str2 == null) {
                    str2 = "";
                }
                str = str + " " + str2;
            }
            C0981a aVar7 = this.f2747X;
            k.c(aVar7);
            ((TextView) aVar7.f16516d).setText(str);
        } else {
            C0981a aVar8 = this.f2747X;
            k.c(aVar8);
            ((TextView) aVar8.f16516d).setText(r(R.string.all_metode));
        }
        User i6 = f0().i();
        if (i6 != null && (userId = i6.getUserId()) != null) {
            c0().e(userId.intValue(), dataRiwayatBottom.getTglAwal(), dataRiwayatBottom.getTglEnd(), this.f2758y0, dataRiwayatBottom.getKategori().get(0), dataRiwayatBottom.getKategori().get(1), dataRiwayatBottom.getKategori().get(2), dataRiwayatBottom.getKategori().get(3));
        }
    }

    public final void g0() {
        C0981a aVar = this.f2747X;
        k.c(aVar);
        ((RecyclerView) aVar.f16520h).setVisibility(0);
        C0981a aVar2 = this.f2747X;
        k.c(aVar2);
        ((RecyclerView) aVar2.f16521i).setVisibility(8);
        C0981a aVar3 = this.f2747X;
        k.c(aVar3);
        ((ProgressBar) aVar3.f16519g).setVisibility(4);
        FragmentActivity l5 = l();
        if (l5 != null) {
            l5.getApplicationContext();
        }
        this.f2751q0 = new LinearLayoutManager(1);
        C0981a aVar4 = this.f2747X;
        k.c(aVar4);
        LinearLayoutManager linearLayoutManager = this.f2751q0;
        if (linearLayoutManager != null) {
            ((RecyclerView) aVar4.f16520h).setLayoutManager(linearLayoutManager);
            C0981a aVar5 = this.f2747X;
            k.c(aVar5);
            ((RecyclerView) aVar5.f16520h).setAdapter(Z());
            return;
        }
        k.m("layoutManager");
        throw null;
    }
}
