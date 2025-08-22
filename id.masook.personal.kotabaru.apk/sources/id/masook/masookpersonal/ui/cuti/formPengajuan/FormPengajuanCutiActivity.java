package id.masook.masookpersonal.ui.cuti.formPengajuan;

import A6.f;
import H7.j;
import L7.i;
import M5.b;
import Q8.C0157a;
import W6.e;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import f.g;
import f8.C0965v;
import f8.C0966w;
import g.C0970a;
import g6.C0994j;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.personal.kotabaru.R;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import l1.C1393f;
import l6.d;
import org.joda.time.DateTime;
import org.joda.time.format.a;
import q8.C1660z;
import v6.h;
import v6.o;
import y1.C1868e;
import z6.C1911a;

public final class FormPengajuanCutiActivity extends DaggerAppCompatActivity {

    /* renamed from: T  reason: collision with root package name */
    public static final /* synthetic */ int f17727T = 0;

    /* renamed from: B  reason: collision with root package name */
    public C0994j f17728B;

    /* renamed from: C  reason: collision with root package name */
    public Z f17729C;

    /* renamed from: D  reason: collision with root package name */
    public final j f17730D = new j(new f(this, 29));

    /* renamed from: E  reason: collision with root package name */
    public String f17731E = "";

    /* renamed from: F  reason: collision with root package name */
    public C1660z f17732F;

    /* renamed from: G  reason: collision with root package name */
    public File f17733G;

    /* renamed from: H  reason: collision with root package name */
    public b f17734H;

    /* renamed from: I  reason: collision with root package name */
    public String f17735I = "";

    /* renamed from: J  reason: collision with root package name */
    public String f17736J = "";

    /* renamed from: K  reason: collision with root package name */
    public int f17737K;

    /* renamed from: L  reason: collision with root package name */
    public String f17738L = "";

    /* renamed from: M  reason: collision with root package name */
    public final ArrayList f17739M = new ArrayList();

    /* renamed from: N  reason: collision with root package name */
    public Dialog f17740N;

    /* renamed from: O  reason: collision with root package name */
    public Dialog f17741O;

    /* renamed from: P  reason: collision with root package name */
    public String f17742P = "0";
    public int Q;

    /* renamed from: R  reason: collision with root package name */
    public int f17743R;

    /* renamed from: S  reason: collision with root package name */
    public final g f17744S = m(new C0970a(1), new d(this, 6));

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_form_pengajuan_cuti, (ViewGroup) null, false);
        int i6 = R.id.btnAjukanCuti;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnAjukanCuti);
        if (appCompatButton != null) {
            i6 = R.id.clCardJenisCuti;
            ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.clCardJenisCuti);
            if (constraintLayout != null) {
                i6 = R.id.clHeaderFormCuti;
                if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderFormCuti)) != null) {
                    i6 = R.id.clSelectCalender;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate, R.id.clSelectCalender);
                    if (constraintLayout2 != null) {
                        i6 = R.id.clUnggahFile;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) C0540e2.n(inflate, R.id.clUnggahFile);
                        if (constraintLayout3 != null) {
                            i6 = R.id.divideHz;
                            if (C0540e2.n(inflate, R.id.divideHz) != null) {
                                i6 = R.id.etKeteranganAjukanCuti;
                                AppCompatEditText appCompatEditText = (AppCompatEditText) C0540e2.n(inflate, R.id.etKeteranganAjukanCuti);
                                if (appCompatEditText != null) {
                                    i6 = R.id.imgBackFormCuti;
                                    ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgBackFormCuti);
                                    if (imageView != null) {
                                        i6 = R.id.imgCalender;
                                        if (((ImageView) C0540e2.n(inflate, R.id.imgCalender)) != null) {
                                            i6 = R.id.imgLabelAlert;
                                            if (((ImageView) C0540e2.n(inflate, R.id.imgLabelAlert)) != null) {
                                                i6 = R.id.imgLampiranClear;
                                                ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgLampiranClear);
                                                if (imageView2 != null) {
                                                    i6 = R.id.imgtitleCardJenisCuti;
                                                    if (((ImageView) C0540e2.n(inflate, R.id.imgtitleCardJenisCuti)) != null) {
                                                        i6 = R.id.llcContentLampiran;
                                                        if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcContentLampiran)) != null) {
                                                            i6 = R.id.llcFormCuti;
                                                            if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcFormCuti)) != null) {
                                                                i6 = R.id.llcLabelValidation;
                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) C0540e2.n(inflate, R.id.llcLabelValidation);
                                                                if (constraintLayout4 != null) {
                                                                    i6 = R.id.scBodyAjukan;
                                                                    if (((ScrollView) C0540e2.n(inflate, R.id.scBodyAjukan)) != null) {
                                                                        i6 = R.id.spinKategoriCuti;
                                                                        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) C0540e2.n(inflate, R.id.spinKategoriCuti);
                                                                        if (appCompatSpinner != null) {
                                                                            i6 = R.id.tvCalenderStart;
                                                                            AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvCalenderStart);
                                                                            if (appCompatTextView != null) {
                                                                                i6 = R.id.tvDateKadaluarsa;
                                                                                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDateKadaluarsa);
                                                                                if (textView != null) {
                                                                                    i6 = R.id.tvJumlahSaldo;
                                                                                    TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvJumlahSaldo);
                                                                                    if (textView2 != null) {
                                                                                        i6 = R.id.tvKadaluarsa;
                                                                                        if (((TextView) C0540e2.n(inflate, R.id.tvKadaluarsa)) != null) {
                                                                                            i6 = R.id.tvLabelAlert;
                                                                                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvLabelAlert);
                                                                                            if (textView3 != null) {
                                                                                                i6 = R.id.tvNameFile;
                                                                                                TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvNameFile);
                                                                                                if (textView4 != null) {
                                                                                                    i6 = R.id.tvRangeDateFormCuti;
                                                                                                    TextView textView5 = (TextView) C0540e2.n(inflate, R.id.tvRangeDateFormCuti);
                                                                                                    if (textView5 != null) {
                                                                                                        i6 = R.id.tvTitleSaldo;
                                                                                                        TextView textView6 = (TextView) C0540e2.n(inflate, R.id.tvTitleSaldo);
                                                                                                        if (textView6 != null) {
                                                                                                            i6 = R.id.tvtitleCuti;
                                                                                                            TextView textView7 = (TextView) C0540e2.n(inflate, R.id.tvtitleCuti);
                                                                                                            if (textView7 != null) {
                                                                                                                i6 = R.id.tvtitleFormCuti;
                                                                                                                TextView textView8 = (TextView) C0540e2.n(inflate, R.id.tvtitleFormCuti);
                                                                                                                if (textView8 != null) {
                                                                                                                    i6 = R.id.viewDivide;
                                                                                                                    if (C0540e2.n(inflate, R.id.viewDivide) != null) {
                                                                                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) inflate;
                                                                                                                        this.f17728B = new C0994j(constraintLayout5, appCompatButton, constraintLayout, constraintLayout2, constraintLayout3, appCompatEditText, imageView, imageView2, constraintLayout4, appCompatSpinner, appCompatTextView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
                                                                                                                        setContentView((View) constraintLayout5);
                                                                                                                        try {
                                                                                                                            if (C1393f.v(this)) {
                                                                                                                                s().t(C1393f.m(this));
                                                                                                                                t();
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            return;
                                                                                                                        } catch (Exception e9) {
                                                                                                                            e9.printStackTrace();
                                                                                                                            return;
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

    public final void onDestroy() {
        File[] fileArr;
        super.onDestroy();
        File externalFilesDir = getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir != null) {
            fileArr = externalFilesDir.listFiles();
        } else {
            fileArr = null;
        }
        if (fileArr != null) {
            File[] listFiles = externalFilesDir.listFiles();
            k.c(listFiles);
            for (File file : listFiles) {
                String name = file.getName();
                k.e(name, "getName(...)");
                if (!l.D(name, "_user_avatar", false)) {
                    file.delete();
                }
            }
        }
    }

    public final o r() {
        return (o) this.f17730D.getValue();
    }

    public final b s() {
        b bVar = this.f17734H;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void t() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (getIntent() != null) {
            this.f17742P = String.valueOf(getIntent().getStringExtra("IsEdit"));
        }
        if (k.a(this.f17742P, "1")) {
            a.a("yyyy-MM-dd HH:mm:ss");
            C0157a a3 = a.a("yyyy-MM-dd");
            DataDetailCuti b9 = s().b();
            if (b9 != null) {
                str2 = b9.getTglAwal();
            } else {
                str2 = null;
            }
            DateTime m4 = DateTime.m(str2, a3);
            DataDetailCuti b10 = s().b();
            if (b10 != null) {
                str3 = b10.getTglAkhir();
            } else {
                str3 = null;
            }
            DateTime m9 = DateTime.m(str3, a3);
            this.f17735I = a3.c(m4);
            this.f17736J = a3.c(m9);
            U8.a.f5785a.getClass();
            C1868e.j(new Object[0]);
            C0994j jVar = this.f17728B;
            if (jVar != null) {
                ((TextView) jVar.f16623r).setText(getString(R.string.edit_ajuan));
                C0994j jVar2 = this.f17728B;
                if (jVar2 != null) {
                    ((AppCompatButton) jVar2.f16607a).setText(getString(R.string.edit_ajuan));
                    C0994j jVar3 = this.f17728B;
                    if (jVar3 != null) {
                        StringBuilder sb = new StringBuilder();
                        DataDetailCuti b11 = s().b();
                        if (b11 != null) {
                            str4 = b11.getTglAwal();
                        } else {
                            str4 = null;
                        }
                        sb.append(e.b(8, str4, "yyyy-MM-dd"));
                        DataDetailCuti b12 = s().b();
                        if (b12 != null) {
                            str5 = b12.getTglAkhir();
                        } else {
                            str5 = null;
                        }
                        sb.append(" - " + e.b(8, str5, "yyyy-MM-dd"));
                        ((AppCompatTextView) jVar3.j).setText(sb.toString());
                        C0994j jVar4 = this.f17728B;
                        if (jVar4 != null) {
                            ((TextView) jVar4.f16620o).setText(W6.a.l(this.f17735I, this.f17736J) + " Hari");
                            C0994j jVar5 = this.f17728B;
                            if (jVar5 != null) {
                                DataDetailCuti b13 = s().b();
                                if (b13 == null || (str6 = b13.getKeterangan()) == null) {
                                    str6 = "";
                                }
                                ((AppCompatEditText) jVar5.f16612f).setText(str6);
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        k.m("binding");
                        throw null;
                    }
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                k.m("binding");
                throw null;
            }
        }
        o r7 = r();
        Organisasi h5 = s().h();
        if (h5 != null) {
            str = h5.getOrganisasiKode();
        } else {
            str = null;
        }
        String valueOf = String.valueOf(str);
        r7.getClass();
        C0966w.q(Q.g(r7), (i) null, (C0965v) null, new h(r7, valueOf, (L7.d) null), 3);
        Dialog dialog = new Dialog(this);
        this.f17740N = dialog;
        dialog.requestWindowFeature(1);
        Dialog dialog2 = this.f17740N;
        if (dialog2 != null) {
            dialog2.setCancelable(false);
            Dialog dialog3 = this.f17740N;
            if (dialog3 != null) {
                dialog3.setContentView(R.layout.layout_loading_post);
                Dialog dialog4 = this.f17740N;
                if (dialog4 != null) {
                    Window window = dialog4.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                    }
                    Dialog dialog5 = new Dialog(this);
                    this.f17741O = dialog5;
                    dialog5.requestWindowFeature(1);
                    Dialog dialog6 = this.f17741O;
                    if (dialog6 != null) {
                        dialog6.setCancelable(true);
                        Dialog dialog7 = this.f17741O;
                        if (dialog7 != null) {
                            dialog7.setContentView(R.layout.dialog_kirim_ajukan_cuti);
                            Dialog dialog8 = this.f17741O;
                            if (dialog8 != null) {
                                Window window2 = dialog8.getWindow();
                                if (window2 != null) {
                                    window2.setBackgroundDrawable(new ColorDrawable(0));
                                }
                                C0994j jVar6 = this.f17728B;
                                if (jVar6 != null) {
                                    ((ImageView) jVar6.f16614h).setOnClickListener(new z6.b(this, 5));
                                    C0994j jVar7 = this.f17728B;
                                    if (jVar7 != null) {
                                        ((ConstraintLayout) jVar7.f16610d).setOnClickListener(new z6.b(this, 6));
                                        C0994j jVar8 = this.f17728B;
                                        if (jVar8 != null) {
                                            ((AppCompatButton) jVar8.f16607a).setOnClickListener(new z6.b(this, 0));
                                            C0994j jVar9 = this.f17728B;
                                            if (jVar9 != null) {
                                                ((ImageView) jVar9.f16613g).setOnClickListener(new z6.b(this, 1));
                                                C0994j jVar10 = this.f17728B;
                                                if (jVar10 != null) {
                                                    ((AppCompatTextView) jVar10.j).setOnClickListener(new z6.b(this, 2));
                                                    r().f23769i.d(this, new y6.e(new C1911a(this, 0), 1));
                                                    r().f23770k.d(this, new y6.e(new C1911a(this, 2), 1));
                                                    r().f23773n.d(this, new y6.e(new C1911a(this, 3), 1));
                                                    r().f23772m.d(this, new y6.e(new C1911a(this, 4), 1));
                                                    r().f23774o.d(this, new y6.e(new C1911a(this, 5), 1));
                                                    r().f23757G.d(this, new y6.e(new C1911a(this, 6), 1));
                                                    r().f23756F.d(this, new y6.e(new C1911a(this, 7), 1));
                                                    r().f23758H.d(this, new y6.e(new C1911a(this, 8), 1));
                                                    return;
                                                }
                                                k.m("binding");
                                                throw null;
                                            }
                                            k.m("binding");
                                            throw null;
                                        }
                                        k.m("binding");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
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
                k.m("dialogLoading");
                throw null;
            }
            k.m("dialogLoading");
            throw null;
        }
        k.m("dialogLoading");
        throw null;
    }
}
