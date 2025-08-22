package K6;

import I0.C;
import K5.d;
import K5.h;
import U8.a;
import V3.b;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import g6.C0994j;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import p.C1536l0;
import p.C1555v0;
import y1.C1868e;

public final class e implements AdapterView.OnItemSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3588a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3589b;

    public /* synthetic */ e(Object obj, int i6) {
        this.f3588a = i6;
        this.f3589b = obj;
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i6, long j) {
        C1536l0 l0Var;
        Object obj;
        Object obj2;
        switch (this.f3588a) {
            case 0:
                f fVar = (f) this.f3589b;
                fVar.f3597I0 = (Organisasi) fVar.f3596H0.get(i6);
                return;
            case 1:
                if (i6 != -1 && (l0Var = ((C1555v0) this.f3589b).f21913c) != null) {
                    l0Var.setListSelectionHidden(false);
                    return;
                }
                return;
            case 2:
                ((SearchView) this.f3589b).q(i6);
                return;
            default:
                FormPengajuanCutiActivity formPengajuanCutiActivity = (FormPengajuanCutiActivity) this.f3589b;
                Object obj3 = null;
                if (k.a(formPengajuanCutiActivity.f17738L, "Pilih Kategori Cuti")) {
                    C0994j jVar = formPengajuanCutiActivity.f17728B;
                    if (jVar != null) {
                        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) jVar.f16615i;
                        appCompatSpinner.setBackground(K.e.e(appCompatSpinner.getContext(), R.drawable.bg_spinner_white_accent_border_rounded));
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                Iterator it = formPengajuanCutiActivity.f17739M.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i10 = i9 + 1;
                    if (i9 >= 0) {
                        DataKategori dataKategori = (DataKategori) next;
                        String nama = dataKategori.getNama();
                        if (adapterView != null) {
                            obj2 = adapterView.getSelectedItem();
                        } else {
                            obj2 = null;
                        }
                        if (k.a(nama, String.valueOf(obj2))) {
                            C1868e eVar = a.f5785a;
                            dataKategori.getCutiKategoriId();
                            eVar.getClass();
                            C1868e.j(new Object[0]);
                            Integer cutiKategoriId = dataKategori.getCutiKategoriId();
                            k.c(cutiKategoriId);
                            formPengajuanCutiActivity.f17737K = cutiKategoriId.intValue();
                        }
                        i9 = i10;
                    } else {
                        b.K();
                        throw null;
                    }
                }
                if (i6 != 0) {
                    C0994j jVar2 = formPengajuanCutiActivity.f17728B;
                    if (jVar2 != null) {
                        int c9 = K.e.c(((AppCompatSpinner) jVar2.f16615i).getContext(), R.color.colorBlack);
                        k.d(view, "null cannot be cast to non-null type android.widget.TextView");
                        ((TextView) view).setTextColor(c9);
                        C0994j jVar3 = formPengajuanCutiActivity.f17728B;
                        if (jVar3 != null) {
                            ((ConstraintLayout) jVar3.f16608b).setVisibility(0);
                            ((C) ((h) formPengajuanCutiActivity.r().f23762b.f5675b.f3171h).getAllSaldoCuti()).d(formPengajuanCutiActivity, new y6.e(new d(Integer.valueOf(formPengajuanCutiActivity.f17737K), formPengajuanCutiActivity, 14), 1));
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    C0994j jVar4 = formPengajuanCutiActivity.f17728B;
                    if (jVar4 != null) {
                        ((ConstraintLayout) jVar4.f16608b).setVisibility(8);
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                if (adapterView != null) {
                    obj = adapterView.getSelectedItem();
                } else {
                    obj = null;
                }
                formPengajuanCutiActivity.f17738L = String.valueOf(obj);
                C1868e eVar2 = a.f5785a;
                if (adapterView != null) {
                    obj3 = adapterView.getSelectedItem();
                }
                String.valueOf(obj3);
                eVar2.getClass();
                C1868e.j(new Object[0]);
                return;
        }
    }

    public final void onNothingSelected(AdapterView adapterView) {
        int i6 = this.f3588a;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    private final void c(AdapterView adapterView) {
    }

    private final void d(AdapterView adapterView) {
    }
}
