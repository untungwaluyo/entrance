package z6;

import B5.c;
import K.e;
import W6.a;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.datepicker.C;
import com.google.android.material.datepicker.p;
import com.google.android.material.datepicker.q;
import com.google.android.material.datepicker.z;
import d8.l;
import g6.C0994j;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import q8.C1660z;
import v6.C1803d;
import v6.o;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FormPengajuanCutiActivity f24702b;

    public /* synthetic */ b(FormPengajuanCutiActivity formPengajuanCutiActivity, int i6) {
        this.f24701a = i6;
        this.f24702b = formPengajuanCutiActivity;
    }

    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        Integer num2;
        FormPengajuanCutiActivity formPengajuanCutiActivity = this.f24702b;
        switch (this.f24701a) {
            case 0:
                if (formPengajuanCutiActivity.Q > formPengajuanCutiActivity.f17743R) {
                    c cVar = new c(formPengajuanCutiActivity);
                    cVar.f415a.setMessage("Ajuan cuti melebihi batas saldo");
                    int i6 = FormPengajuanCutiActivity.f17727T;
                    cVar.b(new C1803d(12));
                    cVar.e();
                    C0994j jVar = formPengajuanCutiActivity.f17728B;
                    if (jVar != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) jVar.f16609c;
                        constraintLayout.setBackground(e.e(constraintLayout.getContext(), R.drawable.bg_form_red_accent_border_rounded));
                        return;
                    }
                    k.m("binding");
                    throw null;
                } else if (k.a(formPengajuanCutiActivity.f17738L, "Pilih Kategori Cuti")) {
                    a.g(formPengajuanCutiActivity, "Silahkan memilih kategori cuti terlebih dahulu");
                    C0994j jVar2 = formPengajuanCutiActivity.f17728B;
                    if (jVar2 != null) {
                        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) jVar2.f16615i;
                        appCompatSpinner.setBackground(e.e(appCompatSpinner.getContext(), R.drawable.bg_spinner_red_accent_border_rounded));
                        return;
                    }
                    k.m("binding");
                    throw null;
                } else {
                    Dialog dialog = formPengajuanCutiActivity.f17741O;
                    if (dialog != null) {
                        dialog.show();
                        Dialog dialog2 = formPengajuanCutiActivity.f17741O;
                        if (dialog2 != null) {
                            Button button = (Button) dialog2.findViewById(R.id.btnAskAjukanCuti);
                            Dialog dialog3 = formPengajuanCutiActivity.f17741O;
                            if (dialog3 != null) {
                                button.setOnClickListener(new b(formPengajuanCutiActivity, 3));
                                ((Button) dialog3.findViewById(R.id.btnAskBatalAjukan)).setOnClickListener(new b(formPengajuanCutiActivity, 4));
                                return;
                            }
                            k.m("dialogQuestion");
                            throw null;
                        }
                        k.m("dialogQuestion");
                        throw null;
                    }
                    k.m("dialogQuestion");
                    throw null;
                }
            case 1:
                int i9 = FormPengajuanCutiActivity.f17727T;
                formPengajuanCutiActivity.onBackPressed();
                return;
            case 2:
                int i10 = FormPengajuanCutiActivity.f17727T;
                formPengajuanCutiActivity.getClass();
                p pVar = new p(new z());
                pVar.f13991d = "Pilih Tanggal";
                pVar.f13990c = 0;
                pVar.f13992e = new U.b(Long.valueOf(C.f().getTimeInMillis()), Long.valueOf(C.f().getTimeInMillis()));
                q a3 = pVar.a();
                a3.f0(formPengajuanCutiActivity.n(), "date_range");
                a3.f13993A0.add(new I6.e(new C1911a(formPengajuanCutiActivity, 1), 1));
                return;
            case 3:
                Dialog dialog4 = formPengajuanCutiActivity.f17741O;
                if (dialog4 != null) {
                    dialog4.dismiss();
                    if (k.a(formPengajuanCutiActivity.f17742P, "1")) {
                        if (formPengajuanCutiActivity.f17732F != null) {
                            o r7 = formPengajuanCutiActivity.r();
                            Organisasi h5 = formPengajuanCutiActivity.s().h();
                            if (h5 != null) {
                                str4 = h5.getOrganisasiKode();
                            } else {
                                str4 = null;
                            }
                            String valueOf = String.valueOf(str4);
                            DataDetailCuti b9 = formPengajuanCutiActivity.s().b();
                            if (b9 != null) {
                                num2 = b9.getCutiId();
                            } else {
                                num2 = null;
                            }
                            String valueOf2 = String.valueOf(num2);
                            String valueOf3 = String.valueOf(formPengajuanCutiActivity.f17737K);
                            String str5 = formPengajuanCutiActivity.f17735I;
                            String str6 = formPengajuanCutiActivity.f17736J;
                            C0994j jVar3 = formPengajuanCutiActivity.f17728B;
                            if (jVar3 != null) {
                                r7.j(valueOf, valueOf2, valueOf3, str5, str6, l.e0(String.valueOf(((AppCompatEditText) jVar3.f16612f).getText())).toString(), formPengajuanCutiActivity.f17732F);
                                return;
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            o r9 = formPengajuanCutiActivity.r();
                            Organisasi h9 = formPengajuanCutiActivity.s().h();
                            if (h9 != null) {
                                str3 = h9.getOrganisasiKode();
                            } else {
                                str3 = null;
                            }
                            String valueOf4 = String.valueOf(str3);
                            DataDetailCuti b10 = formPengajuanCutiActivity.s().b();
                            if (b10 != null) {
                                num = b10.getCutiId();
                            } else {
                                num = null;
                            }
                            String valueOf5 = String.valueOf(num);
                            String valueOf6 = String.valueOf(formPengajuanCutiActivity.f17737K);
                            String str7 = formPengajuanCutiActivity.f17735I;
                            String str8 = formPengajuanCutiActivity.f17736J;
                            C0994j jVar4 = formPengajuanCutiActivity.f17728B;
                            if (jVar4 != null) {
                                r9.j(valueOf4, valueOf5, valueOf6, str7, str8, l.e0(String.valueOf(((AppCompatEditText) jVar4.f16612f).getText())).toString(), (C1660z) null);
                                return;
                            }
                            k.m("binding");
                            throw null;
                        }
                    } else if (formPengajuanCutiActivity.f17732F != null) {
                        o r10 = formPengajuanCutiActivity.r();
                        Organisasi h10 = formPengajuanCutiActivity.s().h();
                        if (h10 != null) {
                            str2 = h10.getOrganisasiKode();
                        } else {
                            str2 = null;
                        }
                        String valueOf7 = String.valueOf(str2);
                        String valueOf8 = String.valueOf(formPengajuanCutiActivity.f17737K);
                        String str9 = formPengajuanCutiActivity.f17735I;
                        String str10 = formPengajuanCutiActivity.f17736J;
                        C0994j jVar5 = formPengajuanCutiActivity.f17728B;
                        if (jVar5 != null) {
                            r10.h(valueOf7, valueOf8, str9, str10, l.e0(String.valueOf(((AppCompatEditText) jVar5.f16612f).getText())).toString(), formPengajuanCutiActivity.f17732F);
                            return;
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        o r11 = formPengajuanCutiActivity.r();
                        Organisasi h11 = formPengajuanCutiActivity.s().h();
                        if (h11 != null) {
                            str = h11.getOrganisasiKode();
                        } else {
                            str = null;
                        }
                        String valueOf9 = String.valueOf(str);
                        String valueOf10 = String.valueOf(formPengajuanCutiActivity.f17737K);
                        String str11 = formPengajuanCutiActivity.f17735I;
                        String str12 = formPengajuanCutiActivity.f17736J;
                        C0994j jVar6 = formPengajuanCutiActivity.f17728B;
                        if (jVar6 != null) {
                            r11.h(valueOf9, valueOf10, str11, str12, l.e0(String.valueOf(((AppCompatEditText) jVar6.f16612f).getText())).toString(), (C1660z) null);
                            return;
                        }
                        k.m("binding");
                        throw null;
                    }
                } else {
                    k.m("dialogQuestion");
                    throw null;
                }
            case 4:
                Dialog dialog5 = formPengajuanCutiActivity.f17741O;
                if (dialog5 != null) {
                    dialog5.dismiss();
                    return;
                } else {
                    k.m("dialogQuestion");
                    throw null;
                }
            case 5:
                formPengajuanCutiActivity.f17732F = null;
                C0994j jVar7 = formPengajuanCutiActivity.f17728B;
                if (jVar7 != null) {
                    ((TextView) jVar7.f16619n).setText(formPengajuanCutiActivity.getString(R.string.unggah_file));
                    C0994j jVar8 = formPengajuanCutiActivity.f17728B;
                    if (jVar8 != null) {
                        ((ImageView) jVar8.f16614h).setVisibility(8);
                        return;
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    k.m("binding");
                    throw null;
                }
            default:
                int i11 = FormPengajuanCutiActivity.f17727T;
                formPengajuanCutiActivity.getClass();
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "application/pdf"});
                Intent createChooser = Intent.createChooser(intent, "Pilih file");
                k.c(createChooser);
                formPengajuanCutiActivity.f17744S.V(createChooser);
                return;
        }
    }
}
