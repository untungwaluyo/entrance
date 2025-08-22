package F6;

import A6.f;
import A6.i;
import D6.d;
import H7.j;
import M5.b;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Z;
import com.google.android.material.textfield.TextInputEditText;
import d0.C0829c;
import d8.l;
import g6.O;
import id.masook.personal.kotabaru.R;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class e extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f1341B0;

    /* renamed from: C0  reason: collision with root package name */
    public O f1342C0;

    /* renamed from: D0  reason: collision with root package name */
    public Z f1343D0;

    /* renamed from: E0  reason: collision with root package name */
    public final j f1344E0 = new j(new f(this, 3));

    /* renamed from: F0  reason: collision with root package name */
    public f f1345F0;

    /* renamed from: G0  reason: collision with root package name */
    public int f1346G0;

    /* renamed from: H0  reason: collision with root package name */
    public String f1347H0 = "";

    /* renamed from: I0  reason: collision with root package name */
    public String f1348I0 = "";

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedAlertDialog);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = O.f16450D;
        this.f1342C0 = (O) C0829c.b(layoutInflater, R.layout.fragment_dialog_filter_tanggal_cuti, viewGroup, false);
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                Dialog dialog = this.v0;
                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                    window.requestFeature(1);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        O o5 = this.f1342C0;
        k.c(o5);
        View view = o5.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        super.E();
        g0().f1352e.j(s());
        g0().f1353f.j(s());
        g0().f1354g.j(s());
        this.f1342C0 = null;
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                i0();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final g g0() {
        return (g) this.f1344E0.getValue();
    }

    public final b h0() {
        b bVar = this.f1341B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void i0() {
        CharSequence charSequence;
        int i6;
        g0().f1352e.d(s(), new i(new d(this, 0), 3));
        g0().f1353f.d(s(), new i(new d(this, 1), 3));
        g0().f1354g.d(s(), new i(new d(this, 2), 3));
        CharSequence charSequence2 = (CharSequence) h0().f().get("tgl_awal");
        if (charSequence2 != null && !l.N(charSequence2) && (charSequence = (CharSequence) h0().f().get("tgl_akhir")) != null && !l.N(charSequence)) {
            g g0 = g0();
            String str = (String) h0().f().get("tipeFilterTanggal");
            if (str != null) {
                i6 = Integer.parseInt(str);
            } else {
                i6 = 0;
            }
            g0.f1349b.k(Integer.valueOf(i6));
            g g02 = g0();
            g02.f1350c.k(String.valueOf(h0().f().get("tgl_awal")));
            g g03 = g0();
            g03.f1351d.k(String.valueOf(h0().f().get("tgl_akhir")));
        }
        O o5 = this.f1342C0;
        k.c(o5);
        o5.f16459z.setOnCheckedChangeListener(new d(this, 1));
        O o9 = this.f1342C0;
        k.c(o9);
        o9.f16456v.setOnFocusChangeListener(new b(this, 0));
        O o10 = this.f1342C0;
        k.c(o10);
        o10.f16455u.setOnFocusChangeListener(new b(this, 1));
        O o11 = this.f1342C0;
        k.c(o11);
        o11.f16453C.setOnClickListener(new c(this, 0));
        O o12 = this.f1342C0;
        k.c(o12);
        o12.f16454t.setOnClickListener(new c(this, 1));
        O o13 = this.f1342C0;
        k.c(o13);
        o13.f16457w.setOnClickListener(new c(this, 2));
    }

    public final void j0(TextInputEditText textInputEditText) {
        Calendar instance = Calendar.getInstance(new Locale("id", "ID"));
        DatePickerDialog datePickerDialog = new DatePickerDialog(R(), R.style.MySpinnerDatePickerStyle, new a(instance, textInputEditText, this, 0), instance.get(1), instance.get(2), instance.get(5));
        datePickerDialog.setTitle(textInputEditText.getHint());
        datePickerDialog.getDatePicker().setMaxDate(new Date().getTime());
        datePickerDialog.show();
    }
}
