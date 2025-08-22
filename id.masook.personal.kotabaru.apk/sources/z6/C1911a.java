package z6;

import B5.c;
import H7.r;
import L7.d;
import L7.i;
import S4.n;
import U.b;
import V7.l;
import W6.a;
import W6.e;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import f8.C0965v;
import f8.C0966w;
import f8.S;
import g6.C0994j;
import id.masook.masookpersonal.data.remote.models.cuti.CutiKategori;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.masookpersonal.data.remote.models.cuti.DataPostAjukanCuti;
import id.masook.masookpersonal.data.remote.responses.GetKategoriCutiResponse;
import id.masook.masookpersonal.data.remote.responses.PostAjukanCutiResponse;
import id.masook.masookpersonal.data.remote.responses.PostEditAjuanCutiResponse;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.k;
import v6.C1803d;
import y1.C1868e;

/* renamed from: z6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1911a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24699a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FormPengajuanCutiActivity f24700b;

    public /* synthetic */ C1911a(FormPengajuanCutiActivity formPengajuanCutiActivity, int i6) {
        this.f24699a = i6;
        this.f24700b = formPengajuanCutiActivity;
    }

    public final Object invoke(Object obj) {
        String str;
        CutiKategori cutiKategori;
        S s3 = S.f16216a;
        r rVar = r.f2055a;
        FormPengajuanCutiActivity formPengajuanCutiActivity = this.f24700b;
        switch (this.f24699a) {
            case 0:
                String str2 = (String) obj;
                int i6 = FormPengajuanCutiActivity.f17727T;
                k.c(str2);
                a.g(formPengajuanCutiActivity, str2);
                return rVar;
            case 1:
                b bVar = (b) obj;
                int i9 = FormPengajuanCutiActivity.f17727T;
                Object obj2 = bVar.f5512a;
                k.e(obj2, "first");
                String c9 = a.c(((Number) obj2).longValue());
                Object obj3 = bVar.f5513b;
                k.e(obj3, "second");
                Number number = (Number) obj3;
                String c10 = a.c(number.longValue());
                Object obj4 = bVar.f5512a;
                k.e(obj4, "first");
                formPengajuanCutiActivity.f17735I = a.d(((Number) obj4).longValue());
                formPengajuanCutiActivity.f17736J = a.d(number.longValue());
                U8.a.f5785a.getClass();
                C1868e.j(new Object[0]);
                try {
                    formPengajuanCutiActivity.Q = Integer.parseInt(a.l(formPengajuanCutiActivity.f17735I, formPengajuanCutiActivity.f17736J));
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
                C0994j jVar = formPengajuanCutiActivity.f17728B;
                if (jVar != null) {
                    ((TextView) jVar.f16620o).setText(a.l(formPengajuanCutiActivity.f17735I, formPengajuanCutiActivity.f17736J) + " Hari");
                    C0994j jVar2 = formPengajuanCutiActivity.f17728B;
                    if (jVar2 != null) {
                        StringBuilder sb = new StringBuilder();
                        String b9 = e.b(12, c9, "yyyy-MM-dd'T'HH:mm:ssZ");
                        Locale locale = Locale.ROOT;
                        String upperCase = b9.toUpperCase(locale);
                        k.e(upperCase, "toUpperCase(...)");
                        sb.append(upperCase);
                        String upperCase2 = e.b(12, c10, "yyyy-MM-dd'T'HH:mm:ssZ").toUpperCase(locale);
                        k.e(upperCase2, "toUpperCase(...)");
                        sb.append(" - ".concat(upperCase2));
                        ((AppCompatTextView) jVar2.j).setText(sb.toString());
                        if (k.a(formPengajuanCutiActivity.f17738L, "Pilih Kategori Cuti")) {
                            c cVar = new c(formPengajuanCutiActivity);
                            cVar.f415a.setMessage("Silahkan memilih kategori cuti terlebih dahulu");
                            int i10 = FormPengajuanCutiActivity.f17727T;
                            cVar.b(new C1803d(14));
                            cVar.e();
                            C0994j jVar3 = formPengajuanCutiActivity.f17728B;
                            if (jVar3 != null) {
                                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) jVar3.f16615i;
                                appCompatSpinner.setBackground(K.e.e(appCompatSpinner.getContext(), R.drawable.bg_spinner_red_accent_border_rounded));
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else if (formPengajuanCutiActivity.Q > formPengajuanCutiActivity.f17743R) {
                            c cVar2 = new c(formPengajuanCutiActivity);
                            cVar2.f415a.setMessage("Ajuan cuti melebihi batas saldo");
                            int i11 = FormPengajuanCutiActivity.f17727T;
                            cVar2.b(new C1803d(13));
                            cVar2.e();
                            C0994j jVar4 = formPengajuanCutiActivity.f17728B;
                            if (jVar4 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) jVar4.f16609c;
                                constraintLayout.setBackground(K.e.e(constraintLayout.getContext(), R.drawable.bg_form_red_accent_border_rounded));
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            C0994j jVar5 = formPengajuanCutiActivity.f17728B;
                            if (jVar5 != null) {
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) jVar5.f16609c;
                                constraintLayout2.setBackground(K.e.e(constraintLayout2.getContext(), R.drawable.bg_form_white_accent_border_rounded));
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        }
                        return rVar;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 2:
                GetKategoriCutiResponse getKategoriCutiResponse = (GetKategoriCutiResponse) obj;
                int i12 = FormPengajuanCutiActivity.f17727T;
                ArrayList<DataKategori> data = getKategoriCutiResponse.getData();
                if (data != null) {
                    formPengajuanCutiActivity.f17739M.addAll(data);
                }
                C1868e eVar = U8.a.f5785a;
                String.valueOf(getKategoriCutiResponse);
                eVar.getClass();
                C1868e.j(new Object[0]);
                formPengajuanCutiActivity.getClass();
                ArrayList b10 = V3.b.b("Pilih Kategori Cuti");
                ArrayList<DataKategori> data2 = getKategoriCutiResponse.getData();
                if (data2 != null) {
                    for (DataKategori nama : data2) {
                        String nama2 = nama.getNama();
                        if (nama2 == null) {
                            nama2 = "";
                        }
                        b10.add(nama2);
                    }
                }
                ArrayAdapter arrayAdapter = new ArrayAdapter(formPengajuanCutiActivity, 17367049, b10);
                C0994j jVar6 = formPengajuanCutiActivity.f17728B;
                if (jVar6 != null) {
                    ((AppCompatSpinner) jVar6.f16615i).setAdapter((SpinnerAdapter) arrayAdapter);
                    if (k.a(formPengajuanCutiActivity.f17742P, "1")) {
                        DataDetailCuti b11 = formPengajuanCutiActivity.s().b();
                        if (b11 == null || (cutiKategori = b11.getCutiKategori()) == null) {
                            str = null;
                        } else {
                            str = cutiKategori.getNama();
                        }
                        int indexOf = b10.indexOf(str);
                        C0994j jVar7 = formPengajuanCutiActivity.f17728B;
                        if (jVar7 != null) {
                            ((AppCompatSpinner) jVar7.f16615i).setSelection(indexOf);
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                    C0994j jVar8 = formPengajuanCutiActivity.f17728B;
                    if (jVar8 != null) {
                        ((AppCompatSpinner) jVar8.f16615i).setOnItemSelectedListener(new K6.e(formPengajuanCutiActivity, 3));
                        return rVar;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 3:
                Boolean bool = (Boolean) obj;
                Dialog dialog = formPengajuanCutiActivity.f17740N;
                if (dialog != null) {
                    k.c(bool);
                    a.u(formPengajuanCutiActivity, dialog, bool.booleanValue());
                    return rVar;
                }
                k.m("dialogLoading");
                throw null;
            case 4:
                String str3 = (String) obj;
                int i13 = FormPengajuanCutiActivity.f17727T;
                k.c(str3);
                a.g(formPengajuanCutiActivity, str3);
                return rVar;
            case 5:
                int i14 = FormPengajuanCutiActivity.f17727T;
                M5.b s9 = formPengajuanCutiActivity.s();
                DataPostAjukanCuti data3 = ((PostAjukanCutiResponse) obj).getData();
                SharedPreferences.Editor edit = s9.f4130c.edit();
                edit.putString("SuccesAjukan", new n().f(data3));
                edit.apply();
                C0966w.q(s3, (i) null, (C0965v) null, new d(formPengajuanCutiActivity, (d) null), 3);
                return rVar;
            case 6:
                Boolean bool2 = (Boolean) obj;
                Dialog dialog2 = formPengajuanCutiActivity.f17740N;
                if (dialog2 != null) {
                    k.c(bool2);
                    a.u(formPengajuanCutiActivity, dialog2, bool2.booleanValue());
                    return rVar;
                }
                k.m("dialogLoading");
                throw null;
            case 7:
                String str4 = (String) obj;
                int i15 = FormPengajuanCutiActivity.f17727T;
                k.c(str4);
                a.g(formPengajuanCutiActivity, str4);
                return rVar;
            default:
                PostEditAjuanCutiResponse postEditAjuanCutiResponse = (PostEditAjuanCutiResponse) obj;
                int i16 = FormPengajuanCutiActivity.f17727T;
                Intent intent = new Intent(formPengajuanCutiActivity, MainActivity.class);
                a.j(formPengajuanCutiActivity, "Edit Ajuan Berhasil");
                C0966w.q(s3, (i) null, (C0965v) null, new f(formPengajuanCutiActivity, intent, (d) null), 3);
                return rVar;
        }
    }
}
