package v6;

import A6.f;
import A6.i;
import H0.L;
import H7.j;
import K.e;
import L8.d;
import M5.b;
import W6.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import d0.C0829c;
import de.hdodenhof.circleimageview.CircleImageView;
import f8.C0965v;
import f8.C0966w;
import g6.H;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.k;
import l1.C1393f;
import w6.C1831a;
import x5.C1843b;
import y1.C1868e;

/* renamed from: v6.c  reason: case insensitive filesystem */
public final class C1802c extends C1843b {

    /* renamed from: W  reason: collision with root package name */
    public b f23683W;

    /* renamed from: X  reason: collision with root package name */
    public H f23684X;

    /* renamed from: Y  reason: collision with root package name */
    public int f23685Y;

    /* renamed from: Z  reason: collision with root package name */
    public int f23686Z;

    /* renamed from: p0  reason: collision with root package name */
    public int f23687p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f23688q0;

    /* renamed from: r0  reason: collision with root package name */
    public G6.b f23689r0;

    /* renamed from: s0  reason: collision with root package name */
    public LinearLayoutManager f23690s0;

    /* renamed from: t0  reason: collision with root package name */
    public L f23691t0;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f23692u0;
    public Z v0;

    /* renamed from: w0  reason: collision with root package name */
    public final j f23693w0 = new j(new f(this, 24));

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        int i6 = H.v0;
        H h5 = (H) C0829c.b(layoutInflater, R.layout.fragment_cuti, viewGroup, false);
        this.f23684X = h5;
        k.c(h5);
        View view = h5.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void D() {
        this.f23074E = true;
        this.f23684X = null;
    }

    public final void K() {
        this.f23074E = true;
        d.b().i(this);
    }

    public final void L() {
        this.f23074E = true;
        d.b().k(this);
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                b0().t(C1393f.m(P()));
                c0();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void Z(int i6) {
        if (i6 == 1) {
            H h5 = this.f23684X;
            k.c(h5);
            H h9 = this.f23684X;
            k.c(h9);
            h5.f16420t.setTextColor(e.c(h9.f16420t.getContext(), R.color.colorPrimary));
            H h10 = this.f23684X;
            k.c(h10);
            H h11 = this.f23684X;
            k.c(h11);
            h10.f16420t.setBackground(e.e(h11.f16420t.getContext(), R.drawable.bg_rectangle_outline_primary_fill_color));
            H h12 = this.f23684X;
            k.c(h12);
            H h13 = this.f23684X;
            k.c(h13);
            h12.f16425w.setBackground(e.e(h13.f16425w.getContext(), R.drawable.bg_grey_light_rounded_outline));
            H h14 = this.f23684X;
            k.c(h14);
            H h15 = this.f23684X;
            k.c(h15);
            h14.f16395S.setTextColor(e.c(h15.f16395S.getContext(), R.color.colorGrey));
            return;
        }
        H h16 = this.f23684X;
        k.c(h16);
        H h17 = this.f23684X;
        k.c(h17);
        h16.f16395S.setTextColor(e.c(h17.f16420t.getContext(), R.color.colorPrimary));
        H h18 = this.f23684X;
        k.c(h18);
        H h19 = this.f23684X;
        k.c(h19);
        h18.f16425w.setBackground(e.e(h19.f16420t.getContext(), R.drawable.bg_rectangle_outline_primary_fill_color));
        H h20 = this.f23684X;
        k.c(h20);
        H h21 = this.f23684X;
        k.c(h21);
        h20.f16420t.setBackground(e.e(h21.f16425w.getContext(), R.drawable.bg_grey_light_rounded_outline));
        H h22 = this.f23684X;
        k.c(h22);
        H h23 = this.f23684X;
        k.c(h23);
        h22.f16420t.setTextColor(e.c(h23.f16395S.getContext(), R.color.colorGrey));
    }

    public final o a0() {
        return (o) this.f23693w0.getValue();
    }

    public final b b0() {
        b bVar = this.f23683W;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void c0() {
        boolean z9;
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        User i6 = b0().i();
        if (i6 != null) {
            z9 = k.a(i6.isEnableCuti(), Boolean.TRUE);
        } else {
            z9 = false;
        }
        if (!z9) {
            H h5 = this.f23684X;
            k.c(h5);
            h5.Q.setVisibility(8);
            H h9 = this.f23684X;
            k.c(h9);
            h9.f16394R.setVisibility(0);
            Locale locale = Locale.ROOT;
            String lowerCase = "kotabaru".toLowerCase(locale);
            k.e(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("simpatika")) {
                H h10 = this.f23684X;
                k.c(h10);
                h10.f16419s0.setText(r(R.string.cuti_title_simpatika_is_disable));
                H h11 = this.f23684X;
                k.c(h11);
                h11.f16401Y.setText(r(R.string.cuti_desc_simpatika_is_disable));
                H h12 = this.f23684X;
                k.c(h12);
                h12.f16424v.setVisibility(8);
            } else {
                String lowerCase2 = "kotabaru".toLowerCase(locale);
                k.e(lowerCase2, "toLowerCase(...)");
                if (lowerCase2.equals("kotabaru")) {
                    H h13 = this.f23684X;
                    k.c(h13);
                    h13.f16419s0.setText(r(R.string.cuti_title_kotabaru_is_disable));
                    H h14 = this.f23684X;
                    k.c(h14);
                    h14.f16401Y.setText(r(R.string.cuti_desc_kotabaru_is_disable));
                    H h15 = this.f23684X;
                    k.c(h15);
                    h15.f16424v.setVisibility(8);
                }
            }
        } else {
            H h16 = this.f23684X;
            k.c(h16);
            h16.Q.setVisibility(0);
            H h17 = this.f23684X;
            k.c(h17);
            h17.f16394R.setVisibility(8);
            if (a.f6250c.equals("1")) {
                C1868e eVar = U8.a.f5785a;
                "ISTRIGGERSUCCESAPPROV ".concat(a.f6250c);
                eVar.getClass();
                C1868e.j(new Object[0]);
                Z(2);
                H h18 = this.f23684X;
                k.c(h18);
                LinearLayoutCompat linearLayoutCompat = h18.f16388K;
                k.e(linearLayoutCompat, "llcAjuanCuti");
                H h19 = this.f23684X;
                k.c(h19);
                LinearLayoutCompat linearLayoutCompat2 = h19.f16392O;
                k.e(linearLayoutCompat2, "llcPersetujuanCutiCuti");
                a.e(linearLayoutCompat, linearLayoutCompat2);
                H h20 = this.f23684X;
                k.c(h20);
                LinearLayoutCompat linearLayoutCompat3 = h20.f16392O;
                k.e(linearLayoutCompat3, "llcPersetujuanCutiCuti");
                H h21 = this.f23684X;
                k.c(h21);
                LinearLayoutCompat linearLayoutCompat4 = h21.f16388K;
                k.e(linearLayoutCompat4, "llcAjuanCuti");
                a.t(linearLayoutCompat3, linearLayoutCompat4);
            } else {
                Z(1);
                H h22 = this.f23684X;
                k.c(h22);
                LinearLayoutCompat linearLayoutCompat5 = h22.f16388K;
                k.e(linearLayoutCompat5, "llcAjuanCuti");
                H h23 = this.f23684X;
                k.c(h23);
                LinearLayoutCompat linearLayoutCompat6 = h23.f16392O;
                k.e(linearLayoutCompat6, "llcPersetujuanCutiCuti");
                a.t(linearLayoutCompat5, linearLayoutCompat6);
                H h24 = this.f23684X;
                k.c(h24);
                LinearLayoutCompat linearLayoutCompat7 = h24.f16392O;
                k.e(linearLayoutCompat7, "llcPersetujuanCutiCuti");
                H h25 = this.f23684X;
                k.c(h25);
                LinearLayoutCompat linearLayoutCompat8 = h25.f16388K;
                k.e(linearLayoutCompat8, "llcAjuanCuti");
                a.e(linearLayoutCompat7, linearLayoutCompat8);
            }
            this.f23689r0 = new G6.b(new A6.b(14), 1);
            R();
            this.f23690s0 = new LinearLayoutManager(0);
            H h26 = this.f23684X;
            k.c(h26);
            LinearLayoutManager linearLayoutManager = this.f23690s0;
            if (linearLayoutManager != null) {
                h26.f16393P.setLayoutManager(linearLayoutManager);
                H h27 = this.f23684X;
                k.c(h27);
                G6.b bVar = this.f23689r0;
                if (bVar != null) {
                    h27.f16393P.setAdapter(bVar);
                    L l5 = new L();
                    this.f23691t0 = l5;
                    try {
                        H h28 = this.f23684X;
                        k.c(h28);
                        l5.a(h28.f16393P);
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                    User i9 = b0().i();
                    if (i9 != null) {
                        z10 = k.a(i9.isPetugasApproval(), Boolean.TRUE);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        H h29 = this.f23684X;
                        k.c(h29);
                        h29.f16389L.setVisibility(0);
                        o a02 = a0();
                        Organisasi h30 = b0().h();
                        if (h30 != null) {
                            str5 = h30.getOrganisasiKode();
                        } else {
                            str5 = null;
                        }
                        o.f(a02, String.valueOf(str5), "4", (String) null, 12);
                    }
                    H h31 = this.f23684X;
                    k.c(h31);
                    CircleImageView circleImageView = h31.f16383F;
                    k.e(circleImageView, "imgCirclerProfile");
                    W6.e.p(circleImageView, b0().j());
                    H h32 = this.f23684X;
                    k.c(h32);
                    User i10 = b0().i();
                    if (i10 != null) {
                        str = i10.getNama();
                    } else {
                        str = null;
                    }
                    h32.f16421t0.setText(str);
                    H h33 = this.f23684X;
                    k.c(h33);
                    User i11 = b0().i();
                    if (i11 != null) {
                        str2 = i11.getEmail();
                    } else {
                        str2 = null;
                    }
                    h33.f16423u0.setText(str2);
                    a0().f23764d.d(s(), new i(new C1801b(this, 0), 27));
                    a0().f23765e.d(s(), new i(new C1801b(this, 1), 27));
                    a0().f23767g.d(s(), new i(new C1801b(this, 2), 27));
                    a0().f23780u.d(s(), new i(new C1801b(this, 3), 27));
                    a0().f23781v.d(s(), new i(new C1801b(this, 4), 27));
                    o a03 = a0();
                    Organisasi h34 = b0().h();
                    if (h34 != null) {
                        str3 = h34.getOrganisasiKode();
                    } else {
                        str3 = null;
                    }
                    a03.g(String.valueOf(str3), new HashMap(), (String) null);
                    o a04 = a0();
                    Organisasi h35 = b0().h();
                    if (h35 != null) {
                        str4 = h35.getOrganisasiKode();
                    } else {
                        str4 = null;
                    }
                    String valueOf = String.valueOf(str4);
                    a04.getClass();
                    C0966w.q(Q.g(a04), (L7.i) null, (C0965v) null, new i(a04, valueOf, (L7.d) null), 3);
                    C1868e eVar2 = U8.a.f5785a;
                    "ISTRIGGERSUCCESAPPROV ".concat(a.f6250c);
                    eVar2.getClass();
                    C1868e.j(new Object[0]);
                } else {
                    k.m("persetujuanCutiAdapter");
                    throw null;
                }
            } else {
                k.m("layoutManager");
                throw null;
            }
        }
        H h36 = this.f23684X;
        k.c(h36);
        h36.f16422u.setOnClickListener(new C1800a(this, 4));
        H h37 = this.f23684X;
        k.c(h37);
        h37.f16410j0.setOnClickListener(new C1800a(this, 7));
        H h38 = this.f23684X;
        k.c(h38);
        h38.f16408h0.setOnClickListener(new C1800a(this, 8));
        H h39 = this.f23684X;
        k.c(h39);
        h39.f16380C.setOnClickListener(new C1800a(this, 9));
        H h40 = this.f23684X;
        k.c(h40);
        h40.f16381D.setOnClickListener(new C1800a(this, 10));
        H h41 = this.f23684X;
        k.c(h41);
        h41.f16420t.setOnClickListener(new C1800a(this, 11));
        H h42 = this.f23684X;
        k.c(h42);
        h42.f16425w.setOnClickListener(new C1800a(this, 0));
        H h43 = this.f23684X;
        k.c(h43);
        h43.f16409i0.setOnClickListener(new C1800a(this, 1));
        H h44 = this.f23684X;
        k.c(h44);
        h44.f16378A.setOnClickListener(new C1800a(this, 2));
        H h45 = this.f23684X;
        k.c(h45);
        h45.f16379B.setOnClickListener(new C1800a(this, 3));
        H h46 = this.f23684X;
        k.c(h46);
        h46.f16411k0.setOnClickListener(new C1800a(this, 5));
        H h47 = this.f23684X;
        k.c(h47);
        h47.f16424v.setOnClickListener(new C1800a(this, 6));
    }

    @L8.j
    public final void onItemApprovDetailCuti(C1831a aVar) {
        k.f(aVar, "event");
        Intent intent = new Intent(P(), DetailCutiActivity.class);
        intent.putExtra("CutiID", String.valueOf(aVar.f23926a));
        intent.putExtra("Approv", "2");
        Y(intent);
    }

    @L8.j
    public final void onItemClickedDetailCuti(p pVar) {
        k.f(pVar, "event");
        Intent intent = new Intent(P(), DetailCutiActivity.class);
        intent.putExtra("CutiID", String.valueOf(pVar.f23785a));
        intent.putExtra("Approv", "1");
        Y(intent);
    }
}
