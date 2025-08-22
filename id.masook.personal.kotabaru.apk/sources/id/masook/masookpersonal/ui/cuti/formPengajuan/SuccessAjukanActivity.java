package id.masook.masookpersonal.ui.cuti.formPengajuan;

import K.e;
import M5.b;
import U8.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import dagger.android.support.DaggerAppCompatActivity;
import de.hdodenhof.circleimageview.CircleImageView;
import g6.C1005v;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.data.remote.models.cuti.DataPostAjukanCuti;
import id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.cuti.daftarAjuan.ListDaftarAjuanActivity;
import id.masook.personal.kotabaru.R;
import java.util.Objects;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import l1.C1393f;
import y1.C1868e;
import z6.g;

public final class SuccessAjukanActivity extends DaggerAppCompatActivity {

    /* renamed from: H  reason: collision with root package name */
    public static final /* synthetic */ int f17745H = 0;

    /* renamed from: B  reason: collision with root package name */
    public C1005v f17746B;

    /* renamed from: C  reason: collision with root package name */
    public b f17747C;

    /* renamed from: D  reason: collision with root package name */
    public String f17748D = "0";

    /* renamed from: E  reason: collision with root package name */
    public String f17749E = "0";

    /* renamed from: F  reason: collision with root package name */
    public int f17750F;

    /* renamed from: G  reason: collision with root package name */
    public final boolean f17751G = true;

    public final void onBackPressed() {
        t();
        super.onBackPressed();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_succes_ajukan, (ViewGroup) null, false);
        int i6 = R.id.cardProfileAjuan;
        if (((CardView) C0540e2.n(inflate, R.id.cardProfileAjuan)) != null) {
            i6 = R.id.imgCloseSuccesAjukan;
            ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgCloseSuccesAjukan);
            if (imageView != null) {
                i6 = R.id.imgProfileAjuan;
                CircleImageView circleImageView = (CircleImageView) C0540e2.n(inflate, R.id.imgProfileAjuan);
                if (circleImageView != null) {
                    i6 = R.id.imgSucces;
                    ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgSucces);
                    if (imageView2 != null) {
                        i6 = R.id.llcTampilkanAjuan;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcTampilkanAjuan);
                        if (linearLayoutCompat != null) {
                            i6 = R.id.tvDateAjuanCuti;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvDateAjuanCuti);
                            if (appCompatTextView != null) {
                                i6 = R.id.tvDescAjuan;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvDescAjuan);
                                if (appCompatTextView2 != null) {
                                    i6 = R.id.tvInfoHariKerja;
                                    TextView textView = (TextView) C0540e2.n(inflate, R.id.tvInfoHariKerja);
                                    if (textView != null) {
                                        i6 = R.id.tvInfoRangeDate;
                                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvInfoRangeDate);
                                        if (textView2 != null) {
                                            i6 = R.id.tvNameUser;
                                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvNameUser);
                                            if (textView3 != null) {
                                                i6 = R.id.tvTampilAjuan;
                                                if (((TextView) C0540e2.n(inflate, R.id.tvTampilAjuan)) != null) {
                                                    i6 = R.id.tvemailUser;
                                                    TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvemailUser);
                                                    if (textView4 != null) {
                                                        i6 = R.id.tvtitleAjuanTerkirim;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvtitleAjuanTerkirim);
                                                        if (appCompatTextView3 != null) {
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                            this.f17746B = new C1005v(constraintLayout, imageView, circleImageView, imageView2, linearLayoutCompat, appCompatTextView, appCompatTextView2, textView, textView2, textView3, textView4, appCompatTextView3);
                                                            setContentView((View) constraintLayout);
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final b r() {
        b bVar = this.f17747C;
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
        String str4;
        String str5;
        UserDataCuti users;
        UserDataCuti users2;
        UserDataCuti users3;
        String tglAwal;
        DataDetailCuti b9;
        String tglAkhir;
        String tglAwal2;
        DataDetailCuti b10;
        String tglAkhir2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String tglAwal3;
        DataPostAjukanCuti e9;
        String tglAkhir3;
        String tglAwal4;
        DataPostAjukanCuti e10;
        String tglAkhir4;
        if (getIntent() != null) {
            this.f17748D = String.valueOf(getIntent().getStringExtra("isApporvSucces"));
            this.f17749E = String.valueOf(getIntent().getStringExtra("isTolakState"));
            this.f17750F = getIntent().getIntExtra("sisaPengajuan", 0);
        }
        C1868e eVar = a.f5785a;
        Objects.toString(r().b());
        eVar.getClass();
        C1868e.j(new Object[0]);
        C1005v vVar = this.f17746B;
        String str11 = null;
        if (vVar != null) {
            vVar.f16752a.setOnClickListener(new g(this, 0));
            C1005v vVar2 = this.f17746B;
            if (vVar2 != null) {
                vVar2.f16755d.setOnClickListener(new g(this, 1));
                if (k.a(this.f17748D, "1") || k.a(this.f17748D, "2")) {
                    if (k.a(this.f17749E, "1")) {
                        C1005v vVar3 = this.f17746B;
                        if (vVar3 != null) {
                            ImageView imageView = vVar3.f16754c;
                            imageView.setBackground(e.e(imageView.getContext(), R.drawable.ic_approval_ditolak));
                            C1005v vVar4 = this.f17746B;
                            if (vVar4 != null) {
                                vVar4.f16761k.setText("Ajuan di Tolak");
                                C1005v vVar5 = this.f17746B;
                                if (vVar5 != null) {
                                    vVar5.f16757f.setText("Cuti yang diajukan telah Anda tolak");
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
                        Objects.toString(r().b());
                        C1868e.j(new Object[0]);
                        C1005v vVar6 = this.f17746B;
                        if (vVar6 != null) {
                            vVar6.f16761k.setText("Ajuan di Setujui");
                            C1005v vVar7 = this.f17746B;
                            if (vVar7 != null) {
                                vVar7.f16757f.setText("Cuti yang diajukan telah Anda setujui");
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                    C1005v vVar8 = this.f17746B;
                    if (vVar8 != null) {
                        DataDetailCuti b11 = r().b();
                        if (b11 != null) {
                            str = b11.getUpdatedAt();
                        } else {
                            str = null;
                        }
                        vVar8.f16756e.setText(W6.a.b(String.valueOf(str)));
                        DataDetailCuti b12 = r().b();
                        if (b12 == null || (tglAwal2 = b12.getTglAwal()) == null || (b10 = r().b()) == null || (tglAkhir2 = b10.getTglAkhir()) == null) {
                            str2 = null;
                        } else {
                            str2 = W6.a.l(tglAwal2, tglAkhir2);
                        }
                        String f9 = j.f(str2, " Hari Kerja");
                        C1005v vVar9 = this.f17746B;
                        if (vVar9 != null) {
                            vVar9.f16758g.setText(f9);
                            C1005v vVar10 = this.f17746B;
                            if (vVar10 != null) {
                                DataDetailCuti b13 = r().b();
                                if (b13 == null || (tglAwal = b13.getTglAwal()) == null || (b9 = r().b()) == null || (tglAkhir = b9.getTglAkhir()) == null) {
                                    str3 = null;
                                } else {
                                    str3 = W6.a.a(tglAwal, tglAkhir);
                                }
                                vVar10.f16759h.setText(str3);
                                C1005v vVar11 = this.f17746B;
                                if (vVar11 != null) {
                                    CircleImageView circleImageView = vVar11.f16753b;
                                    DataDetailCuti b14 = r().b();
                                    if (b14 == null || (users3 = b14.getUsers()) == null) {
                                        str4 = null;
                                    } else {
                                        str4 = users3.getFileFoto();
                                    }
                                    W6.e.o(circleImageView, str4);
                                    C1005v vVar12 = this.f17746B;
                                    if (vVar12 != null) {
                                        DataDetailCuti b15 = r().b();
                                        if (b15 == null || (users2 = b15.getUsers()) == null) {
                                            str5 = null;
                                        } else {
                                            str5 = users2.getNama();
                                        }
                                        vVar12.f16760i.setText(str5);
                                        C1005v vVar13 = this.f17746B;
                                        if (vVar13 != null) {
                                            DataDetailCuti b16 = r().b();
                                            if (!(b16 == null || (users = b16.getUsers()) == null)) {
                                                str11 = users.getEmail();
                                            }
                                            vVar13.j.setText(str11);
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
                    k.m("binding");
                    throw null;
                }
                C1005v vVar14 = this.f17746B;
                if (vVar14 != null) {
                    DataPostAjukanCuti e11 = r().e();
                    if (e11 != null) {
                        str6 = e11.getUpdatedAt();
                    } else {
                        str6 = null;
                    }
                    vVar14.f16756e.setText(W6.a.b(String.valueOf(str6)));
                    DataPostAjukanCuti e12 = r().e();
                    if (e12 == null || (tglAwal4 = e12.getTglAwal()) == null || (e10 = r().e()) == null || (tglAkhir4 = e10.getTglAkhir()) == null) {
                        str7 = null;
                    } else {
                        str7 = W6.a.l(tglAwal4, tglAkhir4);
                    }
                    String f10 = j.f(str7, " Hari Kerja");
                    C1005v vVar15 = this.f17746B;
                    if (vVar15 != null) {
                        vVar15.f16758g.setText(f10);
                        C1005v vVar16 = this.f17746B;
                        if (vVar16 != null) {
                            DataPostAjukanCuti e13 = r().e();
                            if (e13 == null || (tglAwal3 = e13.getTglAwal()) == null || (e9 = r().e()) == null || (tglAkhir3 = e9.getTglAkhir()) == null) {
                                str8 = null;
                            } else {
                                str8 = W6.a.a(tglAwal3, tglAkhir3);
                            }
                            vVar16.f16759h.setText(str8);
                            C1005v vVar17 = this.f17746B;
                            if (vVar17 != null) {
                                CircleImageView circleImageView2 = vVar17.f16753b;
                                User i6 = r().i();
                                if (i6 != null) {
                                    str9 = i6.getFileFoto();
                                } else {
                                    str9 = null;
                                }
                                W6.e.o(circleImageView2, str9);
                                C1005v vVar18 = this.f17746B;
                                if (vVar18 != null) {
                                    User i9 = r().i();
                                    if (i9 != null) {
                                        str10 = i9.getNama();
                                    } else {
                                        str10 = null;
                                    }
                                    vVar18.f16760i.setText(str10);
                                    C1005v vVar19 = this.f17746B;
                                    if (vVar19 != null) {
                                        User i10 = r().i();
                                        if (i10 != null) {
                                            str11 = i10.getEmail();
                                        }
                                        vVar19.j.setText(str11);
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
                k.m("binding");
                throw null;
            }
            k.m("binding");
            throw null;
        }
        k.m("binding");
        throw null;
    }

    public final void t() {
        boolean z9;
        User i6 = r().i();
        if (i6 != null) {
            z9 = k.a(i6.isAjuanExist(), Boolean.TRUE);
        } else {
            z9 = false;
        }
        boolean z10 = this.f17751G;
        if (!z9 || this.f17750F <= 1) {
            Intent f9 = V3.b.f(this, MainActivity.class, new H7.g[]{new H7.g("internetAvailability", Boolean.valueOf(z10)), new H7.g("openPage", "CutiPage")});
            f9.addFlags(32768);
            f9.addFlags(268435456);
            startActivity(f9);
            return;
        }
        startActivity(V3.b.f(this, ListDaftarAjuanActivity.class, new H7.g[]{new H7.g("internetAvailability", Boolean.valueOf(z10))}));
        finish();
    }
}
