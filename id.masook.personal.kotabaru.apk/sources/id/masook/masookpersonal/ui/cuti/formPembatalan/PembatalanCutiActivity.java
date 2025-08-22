package id.masook.masookpersonal.ui.cuti.formPembatalan;

import A6.f;
import H7.j;
import M5.b;
import W6.a;
import W6.e;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.C0540e2;
import dagger.android.support.DaggerAppCompatActivity;
import de.hdodenhof.circleimageview.CircleImageView;
import g6.C1000p;
import id.masook.masookpersonal.data.remote.models.cuti.CutiKategori;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.o;
import y6.C1888a;

public final class PembatalanCutiActivity extends DaggerAppCompatActivity {

    /* renamed from: H  reason: collision with root package name */
    public static final /* synthetic */ int f17720H = 0;

    /* renamed from: B  reason: collision with root package name */
    public C1000p f17721B;

    /* renamed from: C  reason: collision with root package name */
    public Z f17722C;

    /* renamed from: D  reason: collision with root package name */
    public final j f17723D = new j(new f(this, 28));

    /* renamed from: E  reason: collision with root package name */
    public b f17724E;

    /* renamed from: F  reason: collision with root package name */
    public Dialog f17725F;

    /* renamed from: G  reason: collision with root package name */
    public Dialog f17726G;

    /* JADX WARNING: type inference failed for: r0v18, types: [java.lang.Object, g6.p] */
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_pembatalan_cuti, (ViewGroup) null, false);
        int i6 = R.id.btnAjukanCuti;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnAjukanCuti);
        if (appCompatButton != null) {
            i6 = R.id.clCardPembatalan;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clCardPembatalan)) != null) {
                i6 = R.id.clHeaderPembatalanlCuti;
                if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderPembatalanlCuti)) != null) {
                    i6 = R.id.divideBodyPembatalan;
                    if (C0540e2.n(inflate, R.id.divideBodyPembatalan) != null) {
                        i6 = R.id.divideCardPembatalan;
                        if (C0540e2.n(inflate, R.id.divideCardPembatalan) != null) {
                            i6 = R.id.etKeteranganPembatalan;
                            AppCompatEditText appCompatEditText = (AppCompatEditText) C0540e2.n(inflate, R.id.etKeteranganPembatalan);
                            if (appCompatEditText != null) {
                                i6 = R.id.imgBackPembatalanCuti;
                                ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgBackPembatalanCuti);
                                if (imageView != null) {
                                    i6 = R.id.imgCirclerProfile;
                                    CircleImageView circleImageView = (CircleImageView) C0540e2.n(inflate, R.id.imgCirclerProfile);
                                    if (circleImageView != null) {
                                        i6 = R.id.llcFormPembatalanCuti;
                                        if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcFormPembatalanCuti)) != null) {
                                            i6 = R.id.tvDatePembatalanCuti;
                                            TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDatePembatalanCuti);
                                            if (textView != null) {
                                                i6 = R.id.tvInfoTanggalMengajukan;
                                                TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvInfoTanggalMengajukan);
                                                if (textView2 != null) {
                                                    i6 = R.id.tvLabelDiajukan;
                                                    TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvLabelDiajukan);
                                                    if (textView3 != null) {
                                                        i6 = R.id.tvNamePembatalanCuti;
                                                        TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvNamePembatalanCuti);
                                                        if (textView4 != null) {
                                                            i6 = R.id.tvtitleCutiPembatalan;
                                                            TextView textView5 = (TextView) C0540e2.n(inflate, R.id.tvtitleCutiPembatalan);
                                                            if (textView5 != null) {
                                                                i6 = R.id.tvtitleaPembatalanCuti;
                                                                if (((TextView) C0540e2.n(inflate, R.id.tvtitleaPembatalanCuti)) != null) {
                                                                    ? obj = new Object();
                                                                    obj.f16680a = appCompatButton;
                                                                    obj.f16681b = appCompatEditText;
                                                                    obj.f16682c = imageView;
                                                                    obj.f16683d = circleImageView;
                                                                    obj.f16684e = textView;
                                                                    obj.f16685f = textView2;
                                                                    obj.f16686g = textView3;
                                                                    obj.f16687h = textView4;
                                                                    obj.f16688i = textView5;
                                                                    this.f17721B = obj;
                                                                    setContentView((View) (ConstraintLayout) inflate);
                                                                    try {
                                                                        if (C1393f.v(this)) {
                                                                            r().t(C1393f.m(this));
                                                                            s();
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final b r() {
        b bVar = this.f17724E;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void s() {
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        String str5;
        String str6;
        UserDataCuti users;
        UserDataCuti users2;
        String tglAwal;
        DataDetailCuti b9;
        String tglAkhir;
        String tglAwal2;
        DataDetailCuti b10;
        String tglAkhir2;
        CutiKategori cutiKategori;
        C1000p pVar = this.f17721B;
        if (pVar != null) {
            DataDetailCuti b11 = r().b();
            if (b11 == null || (cutiKategori = b11.getCutiKategori()) == null) {
                str = null;
            } else {
                str = cutiKategori.getNama();
            }
            ((TextView) pVar.f16688i).setText(String.valueOf(str));
            C1000p pVar2 = this.f17721B;
            if (pVar2 != null) {
                StringBuilder sb = new StringBuilder();
                DataDetailCuti b12 = r().b();
                if (b12 == null || (tglAwal2 = b12.getTglAwal()) == null || (b10 = r().b()) == null || (tglAkhir2 = b10.getTglAkhir()) == null) {
                    str2 = null;
                } else {
                    str2 = a.a(tglAwal2, tglAkhir2);
                }
                sb.append(str2);
                DataDetailCuti b13 = r().b();
                if (b13 == null || (tglAwal = b13.getTglAwal()) == null || (b9 = r().b()) == null || (tglAkhir = b9.getTglAkhir()) == null) {
                    str3 = null;
                } else {
                    str3 = a.l(tglAwal, tglAkhir);
                }
                sb.append(". " + str3 + " Hari");
                ((TextView) pVar2.f16684e).setText(sb.toString());
                DataDetailCuti b14 = r().b();
                if (b14 != null) {
                    num = b14.getKStatus();
                } else {
                    num = null;
                }
                MStatusDaftarCuti mStatusDaftarCuti = new MStatusDaftarCuti(num, "");
                C1000p pVar3 = this.f17721B;
                if (pVar3 != null) {
                    DataDetailCuti b15 = r().b();
                    if (b15 == null || (users2 = b15.getUsers()) == null) {
                        str4 = null;
                    } else {
                        str4 = users2.getNama();
                    }
                    ((TextView) pVar3.f16687h).setText(str4);
                    C1000p pVar4 = this.f17721B;
                    if (pVar4 != null) {
                        StringBuilder sb2 = new StringBuilder("Mengajukan pada ");
                        DataDetailCuti b16 = r().b();
                        if (b16 != null) {
                            str5 = b16.getTglAwal();
                        } else {
                            str5 = null;
                        }
                        sb2.append(e.b(12, str5, "yyyy-MM-dd"));
                        ((TextView) pVar4.f16685f).setText(sb2.toString());
                        C1000p pVar5 = this.f17721B;
                        if (pVar5 != null) {
                            a.r((TextView) pVar5.f16686g, mStatusDaftarCuti);
                            C1000p pVar6 = this.f17721B;
                            if (pVar6 != null) {
                                CircleImageView circleImageView = (CircleImageView) pVar6.f16683d;
                                DataDetailCuti b17 = r().b();
                                if (b17 == null || (users = b17.getUsers()) == null) {
                                    str6 = null;
                                } else {
                                    str6 = users.getFileFoto();
                                }
                                e.o(circleImageView, str6);
                                Dialog dialog = new Dialog(this);
                                this.f17725F = dialog;
                                dialog.requestWindowFeature(1);
                                Dialog dialog2 = this.f17725F;
                                if (dialog2 != null) {
                                    dialog2.setCancelable(false);
                                    Dialog dialog3 = this.f17725F;
                                    if (dialog3 != null) {
                                        dialog3.setContentView(R.layout.layout_loading_post);
                                        Dialog dialog4 = this.f17725F;
                                        if (dialog4 != null) {
                                            Window window = dialog4.getWindow();
                                            if (window != null) {
                                                window.setBackgroundDrawable(new ColorDrawable(0));
                                            }
                                            Dialog dialog5 = new Dialog(this);
                                            this.f17726G = dialog5;
                                            dialog5.requestWindowFeature(1);
                                            Dialog dialog6 = this.f17726G;
                                            if (dialog6 != null) {
                                                dialog6.setCancelable(true);
                                                Dialog dialog7 = this.f17726G;
                                                if (dialog7 != null) {
                                                    dialog7.setContentView(R.layout.dialog_kirim_ajukan_cuti);
                                                    Dialog dialog8 = this.f17726G;
                                                    if (dialog8 != null) {
                                                        Window window2 = dialog8.getWindow();
                                                        if (window2 != null) {
                                                            window2.setBackgroundDrawable(new ColorDrawable(0));
                                                        }
                                                        C1000p pVar7 = this.f17721B;
                                                        if (pVar7 != null) {
                                                            ((ImageView) pVar7.f16682c).setOnClickListener(new y6.b(this, 0));
                                                            C1000p pVar8 = this.f17721B;
                                                            if (pVar8 != null) {
                                                                ((AppCompatButton) pVar8.f16680a).setOnClickListener(new y6.b(this, 1));
                                                                j jVar = this.f17723D;
                                                                ((o) jVar.getValue()).f23753C.d(this, new y6.e(new C1888a(this, 0), 0));
                                                                ((o) jVar.getValue()).f23752B.d(this, new y6.e(new C1888a(this, 1), 0));
                                                                ((o) jVar.getValue()).f23754D.d(this, new y6.e(new C1888a(this, 2), 0));
                                                                return;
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
        k.m("binding");
        throw null;
    }
}
