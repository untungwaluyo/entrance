package id.masook.masookpersonal.ui.cuti.detailCuti;

import A1.c;
import A6.f;
import H7.j;
import L7.d;
import L7.i;
import M5.b;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import dagger.android.support.DaggerAppCompatActivity;
import de.hdodenhof.circleimageview.CircleImageView;
import f8.C0965v;
import f8.C0966w;
import g6.C0989e;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity;
import id.masook.masookpersonal.ui.cuti.formPengajuan.FormPengajuanCutiActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.C1803d;
import v6.g;
import v6.o;
import x6.C1844a;

public final class DetailCutiActivity extends DaggerAppCompatActivity {

    /* renamed from: R  reason: collision with root package name */
    public static final /* synthetic */ int f17704R = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17705B;

    /* renamed from: C  reason: collision with root package name */
    public Z f17706C;

    /* renamed from: D  reason: collision with root package name */
    public final j f17707D = new j(new f(this, 26));

    /* renamed from: E  reason: collision with root package name */
    public C0989e f17708E;

    /* renamed from: F  reason: collision with root package name */
    public String f17709F = "";

    /* renamed from: G  reason: collision with root package name */
    public String f17710G = "";

    /* renamed from: H  reason: collision with root package name */
    public int f17711H;

    /* renamed from: I  reason: collision with root package name */
    public String f17712I = "";

    /* renamed from: J  reason: collision with root package name */
    public String f17713J = "";

    /* renamed from: K  reason: collision with root package name */
    public boolean f17714K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f17715L;

    /* renamed from: M  reason: collision with root package name */
    public Dialog f17716M;

    /* renamed from: N  reason: collision with root package name */
    public Dialog f17717N;

    /* renamed from: O  reason: collision with root package name */
    public Dialog f17718O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f17719P;
    public G6.b Q;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_detail_cuti, (ViewGroup) null, false);
        int i6 = R.id.clBottomApprovCuti;
        ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.clBottomApprovCuti);
        if (constraintLayout != null) {
            i6 = R.id.clHeaderDetailCuti;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderDetailCuti)) != null) {
                i6 = R.id.etCatatanApprov;
                AppCompatEditText appCompatEditText = (AppCompatEditText) C0540e2.n(inflate, R.id.etCatatanApprov);
                if (appCompatEditText != null) {
                    i6 = R.id.extraHeight;
                    View n5 = C0540e2.n(inflate, R.id.extraHeight);
                    if (n5 != null) {
                        i6 = R.id.imgApprov;
                        ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgApprov);
                        if (imageView != null) {
                            i6 = R.id.imgBackDetailCuti;
                            ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgBackDetailCuti);
                            if (imageView2 != null) {
                                i6 = R.id.imgCircleTanggal;
                                if (((CircleImageView) C0540e2.n(inflate, R.id.imgCircleTanggal)) != null) {
                                    i6 = R.id.imgCirclerProfile;
                                    CircleImageView circleImageView = (CircleImageView) C0540e2.n(inflate, R.id.imgCirclerProfile);
                                    if (circleImageView != null) {
                                        i6 = R.id.imgMenu;
                                        ImageView imageView3 = (ImageView) C0540e2.n(inflate, R.id.imgMenu);
                                        if (imageView3 != null) {
                                            i6 = R.id.imgRejected;
                                            ImageView imageView4 = (ImageView) C0540e2.n(inflate, R.id.imgRejected);
                                            if (imageView4 != null) {
                                                i6 = R.id.imgStatusCutitahunan;
                                                ImageView imageView5 = (ImageView) C0540e2.n(inflate, R.id.imgStatusCutitahunan);
                                                if (imageView5 != null) {
                                                    i6 = R.id.linearLayout;
                                                    if (((LinearLayout) C0540e2.n(inflate, R.id.linearLayout)) != null) {
                                                        i6 = R.id.llCBodyDetailCuti;
                                                        if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llCBodyDetailCuti)) != null) {
                                                            i6 = R.id.llcLabelCuti;
                                                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcLabelCuti);
                                                            if (linearLayoutCompat != null) {
                                                                i6 = R.id.llcNotLampiran;
                                                                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcNotLampiran);
                                                                if (linearLayoutCompat2 != null) {
                                                                    i6 = R.id.llcPersetujuanCuti;
                                                                    if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcPersetujuanCuti)) != null) {
                                                                        i6 = R.id.llcReadyLampiran;
                                                                        LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcReadyLampiran);
                                                                        if (linearLayoutCompat3 != null) {
                                                                            i6 = R.id.rvDaftarPetugas;
                                                                            RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvDaftarPetugas);
                                                                            if (recyclerView != null) {
                                                                                i6 = R.id.shadowBottom;
                                                                                if (C0540e2.n(inflate, R.id.shadowBottom) != null) {
                                                                                    i6 = R.id.shadowTop;
                                                                                    if (C0540e2.n(inflate, R.id.shadowTop) != null) {
                                                                                        i6 = R.id.svContent;
                                                                                        ScrollView scrollView = (ScrollView) C0540e2.n(inflate, R.id.svContent);
                                                                                        if (scrollView != null) {
                                                                                            i6 = R.id.tvDescKeterangan;
                                                                                            TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDescKeterangan);
                                                                                            if (textView != null) {
                                                                                                i6 = R.id.tvJumlahSaldo;
                                                                                                TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvJumlahSaldo);
                                                                                                if (textView2 != null) {
                                                                                                    i6 = R.id.tvKetWaktuCuti;
                                                                                                    TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvKetWaktuCuti);
                                                                                                    if (textView3 != null) {
                                                                                                        i6 = R.id.tvLabelCuti;
                                                                                                        TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvLabelCuti);
                                                                                                        if (textView4 != null) {
                                                                                                            i6 = R.id.tvLabelKeterangan;
                                                                                                            if (((TextView) C0540e2.n(inflate, R.id.tvLabelKeterangan)) != null) {
                                                                                                                i6 = R.id.tvLabelNamaKaryawan;
                                                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvLabelNamaKaryawan)) != null) {
                                                                                                                    i6 = R.id.tvLabelTanggalCuti;
                                                                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvLabelTanggalCuti)) != null) {
                                                                                                                        i6 = R.id.tvNamaKaryawan;
                                                                                                                        TextView textView5 = (TextView) C0540e2.n(inflate, R.id.tvNamaKaryawan);
                                                                                                                        if (textView5 != null) {
                                                                                                                            i6 = R.id.tvRangeTanggalCuti;
                                                                                                                            TextView textView6 = (TextView) C0540e2.n(inflate, R.id.tvRangeTanggalCuti);
                                                                                                                            if (textView6 != null) {
                                                                                                                                i6 = R.id.tvtitleDetailCuti;
                                                                                                                                TextView textView7 = (TextView) C0540e2.n(inflate, R.id.tvtitleDetailCuti);
                                                                                                                                if (textView7 != null) {
                                                                                                                                    i6 = R.id.tvtitleLampiran;
                                                                                                                                    TextView textView8 = (TextView) C0540e2.n(inflate, R.id.tvtitleLampiran);
                                                                                                                                    if (textView8 != null) {
                                                                                                                                        i6 = R.id.tvtitlePersetujuanCuti;
                                                                                                                                        if (((TextView) C0540e2.n(inflate, R.id.tvtitlePersetujuanCuti)) != null) {
                                                                                                                                            i6 = R.id.tvtitleaDetailCuti;
                                                                                                                                            if (((TextView) C0540e2.n(inflate, R.id.tvtitleaDetailCuti)) != null) {
                                                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate;
                                                                                                                                                this.f17708E = new C0989e(constraintLayout2, constraintLayout, appCompatEditText, n5, imageView, imageView2, circleImageView, imageView3, imageView4, imageView5, linearLayoutCompat, linearLayoutCompat2, linearLayoutCompat3, recyclerView, scrollView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
                                                                                                                                                setContentView((View) constraintLayout2);
                                                                                                                                                try {
                                                                                                                                                    if (C1393f.v(this)) {
                                                                                                                                                        t().t(C1393f.m(this));
                                                                                                                                                        v();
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void r(int i6) {
        Dialog dialog = this.f17718O;
        if (dialog != null) {
            dialog.show();
            Dialog dialog2 = this.f17718O;
            if (dialog2 != null) {
                Button button = (Button) dialog2.findViewById(R.id.btnAskAjukanCuti);
                Dialog dialog3 = this.f17718O;
                if (dialog3 != null) {
                    Button button2 = (Button) dialog3.findViewById(R.id.btnAskBatalAjukan);
                    Dialog dialog4 = this.f17718O;
                    if (dialog4 != null) {
                        TextView textView = (TextView) dialog4.findViewById(R.id.tvtitleAskAJukan);
                        Dialog dialog5 = this.f17718O;
                        if (dialog5 != null) {
                            TextView textView2 = (TextView) dialog5.findViewById(R.id.tvAskDescKirimCuti);
                            if (i6 == 5) {
                                this.f17714K = false;
                                textView.setText(getString(R.string.ask_approv));
                                String k2 = c.k("Anda yakin <b>Menyetujui</b> Ajuan Cuti dari<font color='#7f79d9'> ", this.f17712I, "</font>");
                                if (Build.VERSION.SDK_INT >= 24) {
                                    textView2.setText(Html.fromHtml(k2, 0));
                                } else {
                                    String str = this.f17712I;
                                    textView2.setText("Anda yakin Ajuan Cuti dari " + str);
                                }
                                button.setText(getString(R.string.quest_setujui));
                                button.setOnClickListener(new C1844a(this, 2));
                            } else if (i6 == 6) {
                                this.f17714K = true;
                                textView.setText(getString(R.string.ask_rejected));
                                String k5 = c.k("Anda yakin <b>Menolak</b> Ajuan Cuti dari<font color='#7f79d9'> ", this.f17712I, "</font>");
                                if (Build.VERSION.SDK_INT >= 24) {
                                    textView2.setText(Html.fromHtml(k5, 0));
                                } else {
                                    String str2 = this.f17712I;
                                    textView2.setText("Anda yakin Menolak Ajuan Cuti dari " + str2);
                                }
                                button.setText(getString(R.string.quest_tolak));
                                button.setOnClickListener(new C1844a(this, 4));
                            } else if (i6 == 7) {
                                this.f17714K = false;
                                textView.setText(getString(R.string.ask_batalkan));
                                String k9 = c.k("Anda yakin <b>Membatalkan</b> Approval Cuti dari<font color='#7f79d9'> ", this.f17712I, "</font>");
                                if (Build.VERSION.SDK_INT >= 24) {
                                    textView2.setText(Html.fromHtml(k9, 0));
                                } else {
                                    String str3 = this.f17712I;
                                    textView2.setText("Anda yakin Membatalkan Approval Cuti dari " + str3);
                                }
                                button.setText(getString(R.string.quest_batalkan));
                                button.setOnClickListener(new C1844a(this, 3));
                            }
                            button2.setOnClickListener(new C1844a(this, 5));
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
            k.m("dialogQuestion");
            throw null;
        }
        k.m("dialogQuestion");
        throw null;
    }

    public final o s() {
        return (o) this.f17707D.getValue();
    }

    public final b t() {
        b bVar = this.f17705B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void u(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_edit_cuti) {
            Intent intent = new Intent(this, FormPengajuanCutiActivity.class);
            intent.putExtra("IsEdit", "1");
            startActivity(intent);
        } else if (itemId == R.id.menu_batalkan_cuti) {
            startActivity(new Intent(this, PembatalanCutiActivity.class));
        }
    }

    public final void v() {
        boolean z9;
        String str;
        Dialog dialog = new Dialog(this);
        this.f17716M = dialog;
        dialog.requestWindowFeature(1);
        Dialog dialog2 = this.f17716M;
        if (dialog2 != null) {
            dialog2.setCancelable(false);
            Dialog dialog3 = this.f17716M;
            if (dialog3 != null) {
                dialog3.setContentView(R.layout.layout_loading_post);
                Dialog dialog4 = this.f17716M;
                if (dialog4 != null) {
                    Window window = dialog4.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                    }
                    Dialog dialog5 = new Dialog(this);
                    this.f17717N = dialog5;
                    dialog5.requestWindowFeature(1);
                    Dialog dialog6 = this.f17717N;
                    if (dialog6 != null) {
                        dialog6.setCancelable(false);
                        Dialog dialog7 = this.f17717N;
                        if (dialog7 != null) {
                            dialog7.setContentView(R.layout.layout_loading_get);
                            Dialog dialog8 = this.f17717N;
                            if (dialog8 != null) {
                                Window window2 = dialog8.getWindow();
                                if (window2 != null) {
                                    window2.setBackgroundDrawable(new ColorDrawable(0));
                                }
                                Dialog dialog9 = new Dialog(this);
                                this.f17718O = dialog9;
                                dialog9.requestWindowFeature(1);
                                Dialog dialog10 = this.f17718O;
                                if (dialog10 != null) {
                                    dialog10.setCancelable(true);
                                    Dialog dialog11 = this.f17718O;
                                    if (dialog11 != null) {
                                        dialog11.setContentView(R.layout.dialog_kirim_ajukan_cuti);
                                        Dialog dialog12 = this.f17718O;
                                        if (dialog12 != null) {
                                            Window window3 = dialog12.getWindow();
                                            if (window3 != null) {
                                                window3.setBackgroundDrawable(new ColorDrawable(0));
                                            }
                                            Dialog dialog13 = this.f17717N;
                                            if (dialog13 != null) {
                                                dialog13.show();
                                                if (getIntent() != null) {
                                                    this.f17709F = String.valueOf(getIntent().getStringExtra("CutiID"));
                                                    this.f17710G = String.valueOf(getIntent().getStringExtra("Approv"));
                                                    this.f17711H = getIntent().getIntExtra("sisaPengajuan", 0);
                                                }
                                                User i6 = t().i();
                                                if (i6 != null) {
                                                    z9 = k.a(i6.isPetugasApproval(), Boolean.TRUE);
                                                } else {
                                                    z9 = false;
                                                }
                                                if (z9 && k.a(this.f17710G, "1")) {
                                                    C0989e eVar = this.f17708E;
                                                    if (eVar != null) {
                                                        eVar.f16561a.setVisibility(0);
                                                        C0989e eVar2 = this.f17708E;
                                                        if (eVar2 != null) {
                                                            eVar2.f16563c.setVisibility(0);
                                                        } else {
                                                            k.m("binding");
                                                            throw null;
                                                        }
                                                    } else {
                                                        k.m("binding");
                                                        throw null;
                                                    }
                                                }
                                                o s3 = s();
                                                Organisasi h5 = t().h();
                                                if (h5 != null) {
                                                    str = h5.getOrganisasiKode();
                                                } else {
                                                    str = null;
                                                }
                                                String valueOf = String.valueOf(str);
                                                String str2 = this.f17709F;
                                                s3.getClass();
                                                k.f(str2, "cutiId");
                                                C0966w.q(Q.g(s3), (i) null, (C0965v) null, new g(s3, valueOf, str2, (d) null), 3);
                                                this.Q = new G6.b(new A6.b(16), 3);
                                                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
                                                C0989e eVar3 = this.f17708E;
                                                if (eVar3 != null) {
                                                    eVar3.f16572m.setLayoutManager(linearLayoutManager);
                                                    C0989e eVar4 = this.f17708E;
                                                    if (eVar4 != null) {
                                                        G6.b bVar = this.Q;
                                                        if (bVar != null) {
                                                            eVar4.f16572m.setAdapter(bVar);
                                                            C0989e eVar5 = this.f17708E;
                                                            if (eVar5 != null) {
                                                                eVar5.f16565e.setOnClickListener(new C1844a(this, 6));
                                                                C0989e eVar6 = this.f17708E;
                                                                if (eVar6 != null) {
                                                                    eVar6.f16567g.setOnClickListener(new C1844a(this, 7));
                                                                    C0989e eVar7 = this.f17708E;
                                                                    if (eVar7 != null) {
                                                                        eVar7.f16568h.setOnClickListener(new C1844a(this, 8));
                                                                        C0989e eVar8 = this.f17708E;
                                                                        if (eVar8 != null) {
                                                                            eVar8.f16564d.setOnClickListener(new C1844a(this, 0));
                                                                            C0989e eVar9 = this.f17708E;
                                                                            if (eVar9 != null) {
                                                                                eVar9.f16581v.setOnClickListener(new C1844a(this, 1));
                                                                                s().f23776q.d(this, new A6.i(new x6.c(this, 0), 29));
                                                                                s().f23777r.d(this, new A6.i(new C1803d(11), 29));
                                                                                s().f23778s.d(this, new A6.i(new x6.c(this, 1), 29));
                                                                                s().x.d(this, new A6.i(new x6.c(this, 2), 29));
                                                                                s().f23783y.d(this, new A6.i(new x6.c(this, 3), 29));
                                                                                s().f23784z.d(this, new A6.i(new x6.c(this, 4), 29));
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
                                                        k.m("petugasAdapter");
                                                        throw null;
                                                    }
                                                    k.m("binding");
                                                    throw null;
                                                }
                                                k.m("binding");
                                                throw null;
                                            }
                                            k.m("dialogLoadingGet");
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
                            k.m("dialogLoadingGet");
                            throw null;
                        }
                        k.m("dialogLoadingGet");
                        throw null;
                    }
                    k.m("dialogLoadingGet");
                    throw null;
                }
                k.m("dialogLoadingPost");
                throw null;
            }
            k.m("dialogLoadingPost");
            throw null;
        }
        k.m("dialogLoadingPost");
        throw null;
    }
}
