package I6;

import G6.c;
import K.e;
import M5.b;
import W6.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.datepicker.C;
import com.google.android.material.datepicker.p;
import com.google.android.material.datepicker.q;
import com.google.android.material.datepicker.z;
import g6.C0983b;
import h6.C1058m;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.joda.time.DateTime;
import s0.C1690F;

public final class f extends C1058m {

    /* renamed from: B0  reason: collision with root package name */
    public b f2714B0;

    /* renamed from: C0  reason: collision with root package name */
    public C0983b f2715C0;

    /* renamed from: D0  reason: collision with root package name */
    public String f2716D0 = "";

    /* renamed from: E0  reason: collision with root package name */
    public String f2717E0 = "";

    /* renamed from: F0  reason: collision with root package name */
    public boolean f2718F0;

    /* renamed from: G0  reason: collision with root package name */
    public boolean f2719G0;

    /* renamed from: H0  reason: collision with root package name */
    public final ArrayList f2720H0 = V3.b.b(null, null, null, null);

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedBottomSheetDialogTheme);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        LayoutInflater layoutInflater2 = layoutInflater;
        k.f(layoutInflater2, "inflater");
        View inflate = layoutInflater2.inflate(R.layout.bottom_sheet_riwayat, viewGroup, false);
        int i6 = R.id.btnTerapkan;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnTerapkan);
        if (appCompatButton != null) {
            i6 = R.id.cbWFA;
            CheckBox checkBox = (CheckBox) C0540e2.n(inflate, R.id.cbWFA);
            if (checkBox != null) {
                i6 = R.id.cbWFH;
                CheckBox checkBox2 = (CheckBox) C0540e2.n(inflate, R.id.cbWFH);
                if (checkBox2 != null) {
                    i6 = R.id.cbWfo;
                    CheckBox checkBox3 = (CheckBox) C0540e2.n(inflate, R.id.cbWfo);
                    if (checkBox3 != null) {
                        i6 = R.id.clPickerDateAkhir;
                        ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.clPickerDateAkhir);
                        if (constraintLayout != null) {
                            i6 = R.id.clPickerDateAwal;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate, R.id.clPickerDateAwal);
                            if (constraintLayout2 != null) {
                                i6 = R.id.idCbDinas;
                                CheckBox checkBox4 = (CheckBox) C0540e2.n(inflate, R.id.idCbDinas);
                                if (checkBox4 != null) {
                                    i6 = R.id.llcContainerMetodeKerja;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcContainerMetodeKerja);
                                    if (linearLayoutCompat != null) {
                                        i6 = R.id.rb30HariTerakhir;
                                        RadioButton radioButton = (RadioButton) C0540e2.n(inflate, R.id.rb30HariTerakhir);
                                        if (radioButton != null) {
                                            i6 = R.id.rb7HariTerakhir;
                                            RadioButton radioButton2 = (RadioButton) C0540e2.n(inflate, R.id.rb7HariTerakhir);
                                            if (radioButton2 != null) {
                                                i6 = R.id.rbAturTanggal;
                                                RadioButton radioButton3 = (RadioButton) C0540e2.n(inflate, R.id.rbAturTanggal);
                                                if (radioButton3 != null) {
                                                    i6 = R.id.rgOptionTanggal;
                                                    if (((RadioGroup) C0540e2.n(inflate, R.id.rgOptionTanggal)) != null) {
                                                        i6 = R.id.tvDariEnd;
                                                        if (((TextView) C0540e2.n(inflate, R.id.tvDariEnd)) != null) {
                                                            i6 = R.id.tvDariStart;
                                                            if (((TextView) C0540e2.n(inflate, R.id.tvDariStart)) != null) {
                                                                i6 = R.id.tvDateAKhir;
                                                                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDateAKhir);
                                                                if (textView != null) {
                                                                    i6 = R.id.tvDateAwal;
                                                                    TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvDateAwal);
                                                                    if (textView2 != null) {
                                                                        i6 = R.id.tvMetodeKerja;
                                                                        if (((TextView) C0540e2.n(inflate, R.id.tvMetodeKerja)) != null) {
                                                                            i6 = R.id.tvReset;
                                                                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvReset);
                                                                            if (textView3 != null) {
                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) inflate;
                                                                                this.f2715C0 = new C0983b(constraintLayout3, appCompatButton, checkBox, checkBox2, checkBox3, constraintLayout, constraintLayout2, checkBox4, linearLayoutCompat, radioButton, radioButton2, radioButton3, textView, textView2, textView3);
                                                                                k.e(constraintLayout3, "getRoot(...)");
                                                                                return constraintLayout3;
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void E() {
        super.E();
        this.f2715C0 = null;
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                b bVar = this.f2714B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    h0();
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void g0() {
        C1690F n5;
        p pVar = new p(new z());
        pVar.f13991d = "Pilih Tanggal";
        pVar.f13990c = 0;
        Calendar f9 = C.f();
        f9.set(5, 1);
        Calendar d9 = C.d(f9);
        d9.get(2);
        d9.get(1);
        d9.getMaximum(7);
        d9.getActualMaximum(5);
        pVar.f13992e = new U.b(Long.valueOf(d9.getTimeInMillis()), Long.valueOf(C.f().getTimeInMillis()));
        q a3 = pVar.a();
        a3.f13993A0.add(new e(new c(this, 6), 0));
        FragmentActivity l5 = l();
        if (l5 != null && (n5 = l5.n()) != null) {
            a3.f0(n5, "date_range");
        }
    }

    public final void h0() {
        Integer k_pelanggan;
        b bVar = this.f2714B0;
        if (bVar != null) {
            Organisasi h5 = bVar.h();
            if (!(h5 == null || (k_pelanggan = h5.getK_pelanggan()) == null || k_pelanggan.intValue() != 4)) {
                C0983b bVar2 = this.f2715C0;
                k.c(bVar2);
                bVar2.f16526a.setVisibility(8);
            }
            if (a.f6257k.length() > 0) {
                this.f2716D0 = a.j;
                this.f2717E0 = a.f6257k;
                C0983b bVar3 = this.f2715C0;
                k.c(bVar3);
                bVar3.f16528c.setText(this.f2716D0);
                C0983b bVar4 = this.f2715C0;
                k.c(bVar4);
                bVar4.f16527b.setText(this.f2717E0);
                C0983b bVar5 = this.f2715C0;
                k.c(bVar5);
                ((RadioButton) bVar5.f16538n).setChecked(true);
                C0983b bVar6 = this.f2715C0;
                k.c(bVar6);
                ((RadioButton) bVar6.f16536l).setChecked(false);
                C0983b bVar7 = this.f2715C0;
                k.c(bVar7);
                ((RadioButton) bVar7.f16537m).setChecked(false);
                C0983b bVar8 = this.f2715C0;
                k.c(bVar8);
                C0983b bVar9 = this.f2715C0;
                k.c(bVar9);
                ((ConstraintLayout) bVar8.j).setBackground(e.e(((ConstraintLayout) bVar9.j).getContext(), R.drawable.bg_grey_light_rounded_outline));
                C0983b bVar10 = this.f2715C0;
                k.c(bVar10);
                C0983b bVar11 = this.f2715C0;
                k.c(bVar11);
                ((ConstraintLayout) bVar10.f16534i).setBackground(e.e(((ConstraintLayout) bVar11.j).getContext(), R.drawable.bg_grey_light_rounded_outline));
            } else if (a.f6255h) {
                C0983b bVar12 = this.f2715C0;
                k.c(bVar12);
                ((RadioButton) bVar12.f16538n).setChecked(false);
                C0983b bVar13 = this.f2715C0;
                k.c(bVar13);
                ((RadioButton) bVar13.f16537m).setChecked(a.f6255h);
                C0983b bVar14 = this.f2715C0;
                k.c(bVar14);
                ((RadioButton) bVar14.f16536l).setChecked(false);
                j0();
            } else if (a.f6256i) {
                C0983b bVar15 = this.f2715C0;
                k.c(bVar15);
                ((RadioButton) bVar15.f16538n).setChecked(false);
                C0983b bVar16 = this.f2715C0;
                k.c(bVar16);
                ((RadioButton) bVar16.f16537m).setChecked(false);
                C0983b bVar17 = this.f2715C0;
                k.c(bVar17);
                ((RadioButton) bVar17.f16536l).setChecked(a.f6256i);
                i0();
            } else {
                C0983b bVar18 = this.f2715C0;
                k.c(bVar18);
                ((RadioButton) bVar18.f16538n).setChecked(false);
                C0983b bVar19 = this.f2715C0;
                k.c(bVar19);
                ((RadioButton) bVar19.f16537m).setChecked(false);
                C0983b bVar20 = this.f2715C0;
                k.c(bVar20);
                ((RadioButton) bVar20.f16536l).setChecked(false);
                DateTime dateTime = new DateTime();
                String c9 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime);
                System.out.println(A1.c.j("Tanggal Hari Ini: ", c9));
                this.f2716D0 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime.k(7));
                this.f2717E0 = c9;
            }
            C0983b bVar21 = this.f2715C0;
            k.c(bVar21);
            bVar21.f16531f.setChecked(a.f6254g);
            C0983b bVar22 = this.f2715C0;
            k.c(bVar22);
            ((CheckBox) bVar22.f16533h).setChecked(a.f6251d);
            C0983b bVar23 = this.f2715C0;
            k.c(bVar23);
            bVar23.f16532g.setChecked(a.f6252e);
            C0983b bVar24 = this.f2715C0;
            k.c(bVar24);
            ((CheckBox) bVar24.f16535k).setChecked(a.f6253f);
            C0983b bVar25 = this.f2715C0;
            k.c(bVar25);
            bVar25.f16529d.setOnClickListener(new d(this, 0));
            C0983b bVar26 = this.f2715C0;
            k.c(bVar26);
            ((RadioButton) bVar26.f16536l).setOnClickListener(new d(this, 1));
            C0983b bVar27 = this.f2715C0;
            k.c(bVar27);
            ((RadioButton) bVar27.f16537m).setOnClickListener(new d(this, 2));
            C0983b bVar28 = this.f2715C0;
            k.c(bVar28);
            ((RadioButton) bVar28.f16538n).setOnClickListener(new d(this, 3));
            C0983b bVar29 = this.f2715C0;
            k.c(bVar29);
            ((ConstraintLayout) bVar29.j).setOnClickListener(new d(this, 4));
            C0983b bVar30 = this.f2715C0;
            k.c(bVar30);
            ((ConstraintLayout) bVar30.f16534i).setOnClickListener(new d(this, 5));
            C0983b bVar31 = this.f2715C0;
            k.c(bVar31);
            ((AppCompatButton) bVar31.f16530e).setOnClickListener(new d(this, 6));
            return;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void i0() {
        DateTime dateTime = new DateTime();
        String c9 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime);
        System.out.println(A1.c.j("Tanggal Hari Ini: ", c9));
        this.f2716D0 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime.k(30));
        this.f2717E0 = c9;
        C0983b bVar = this.f2715C0;
        k.c(bVar);
        C0983b bVar2 = this.f2715C0;
        k.c(bVar2);
        C0983b bVar3 = this.f2715C0;
        k.c(bVar3);
        ((RadioButton) bVar.f16536l).setChecked(true);
        ((RadioButton) bVar3.f16538n).setChecked(false);
        ((RadioButton) bVar2.f16537m).setChecked(false);
        C0983b bVar4 = this.f2715C0;
        k.c(bVar4);
        C0983b bVar5 = this.f2715C0;
        k.c(bVar5);
        ((ConstraintLayout) bVar4.j).setBackground(e.e(((ConstraintLayout) bVar5.j).getContext(), R.drawable.bg_rectangle_outline_grey_fill));
        C0983b bVar6 = this.f2715C0;
        k.c(bVar6);
        C0983b bVar7 = this.f2715C0;
        k.c(bVar7);
        ((ConstraintLayout) bVar6.f16534i).setBackground(e.e(((ConstraintLayout) bVar7.j).getContext(), R.drawable.bg_rectangle_outline_grey_fill));
        C0983b bVar8 = this.f2715C0;
        k.c(bVar8);
        bVar8.f16528c.setText(r(R.string.tanggal_awal));
        C0983b bVar9 = this.f2715C0;
        k.c(bVar9);
        bVar9.f16527b.setText(r(R.string.tanggal_akhir));
    }

    public final void j0() {
        DateTime dateTime = new DateTime();
        String c9 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime);
        System.out.println(A1.c.j("Tanggal Hari Ini: ", c9));
        this.f2716D0 = org.joda.time.format.a.a("yyyy-MM-dd").c(dateTime.k(7));
        this.f2717E0 = c9;
        C0983b bVar = this.f2715C0;
        k.c(bVar);
        C0983b bVar2 = this.f2715C0;
        k.c(bVar2);
        C0983b bVar3 = this.f2715C0;
        k.c(bVar3);
        ((RadioButton) bVar.f16537m).setChecked(true);
        ((RadioButton) bVar3.f16538n).setChecked(false);
        ((RadioButton) bVar2.f16536l).setChecked(false);
        C0983b bVar4 = this.f2715C0;
        k.c(bVar4);
        C0983b bVar5 = this.f2715C0;
        k.c(bVar5);
        ((ConstraintLayout) bVar4.j).setBackground(e.e(((ConstraintLayout) bVar5.j).getContext(), R.drawable.bg_rectangle_outline_grey_fill));
        C0983b bVar6 = this.f2715C0;
        k.c(bVar6);
        C0983b bVar7 = this.f2715C0;
        k.c(bVar7);
        ((ConstraintLayout) bVar6.f16534i).setBackground(e.e(((ConstraintLayout) bVar7.j).getContext(), R.drawable.bg_rectangle_outline_grey_fill));
        C0983b bVar8 = this.f2715C0;
        k.c(bVar8);
        bVar8.f16528c.setText(r(R.string.tanggal_awal));
        C0983b bVar9 = this.f2715C0;
        k.c(bVar9);
        bVar9.f16527b.setText(r(R.string.tanggal_akhir));
    }
}
