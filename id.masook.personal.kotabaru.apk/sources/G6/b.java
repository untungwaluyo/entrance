package G6;

import H0.C0005c;
import H0.H;
import H0.o0;
import I2.C0075g;
import L5.k;
import W6.a;
import W6.e;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.datepicker.C0648c;
import de.hdodenhof.circleimageview.CircleImageView;
import id.masook.masookpersonal.data.remote.models.cuti.DataDaftarAjuan;
import id.masook.masookpersonal.data.remote.models.cuti.GroupsDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti;
import id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem;
import id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti;
import id.masook.personal.kotabaru.R;
import p.h1;
import v6.q;
import w6.C1834d;
import x6.l;

public final class b extends H {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1504e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(C0005c cVar, int i6) {
        super(cVar);
        this.f1504e = i6;
    }

    public final void e(o0 o0Var, int i6) {
        int i9;
        int i10;
        String str;
        Integer num;
        String str2;
        Integer num2;
        Integer num3;
        String str3;
        String str4;
        String str5;
        Integer num4;
        Integer num5;
        String str6;
        String str7;
        String str8;
        String str9;
        String tglAkhir;
        String tglAkhir2;
        String str10;
        String str11;
        String str12;
        String str13;
        String tglAkhir3;
        String tglAkhir4;
        String str14;
        String str15;
        switch (this.f1504e) {
            case 0:
                a aVar = (a) o0Var;
                k kVar = (k) j(i6);
                Context context = aVar.f1737a.getContext();
                kotlin.jvm.internal.k.e(context, "getContext(...)");
                C0075g gVar = aVar.f1503u;
                kotlin.jvm.internal.k.f(gVar, "binding");
                if (kVar == null || (num5 = kVar.f3803c) == null) {
                    i9 = 0;
                } else {
                    i9 = num5.intValue();
                }
                if (kVar == null || (num4 = kVar.f3802b) == null) {
                    i10 = 0;
                } else {
                    i10 = num4.intValue();
                }
                if (i9 < 10) {
                    i9 *= 10;
                    i10 *= 10;
                }
                String str16 = null;
                if (kVar != null) {
                    str = kVar.f3804d;
                } else {
                    str = null;
                }
                ((TextView) gVar.f2504f).setText(str);
                if (kVar != null) {
                    num = kVar.j;
                } else {
                    num = null;
                }
                if (num != null) {
                    Integer num6 = kVar.j;
                    ProgressBar progressBar = (ProgressBar) gVar.f2500b;
                    TextView textView = (TextView) gVar.f2503e;
                    TextView textView2 = (TextView) gVar.f2502d;
                    Integer num7 = kVar.f3803c;
                    if (num6 != null && num6.intValue() == 1) {
                        textView2.setText(num7 + " hari");
                        textView.setText("Sisa " + kVar.f3802b + " hari");
                        progressBar.setProgress(i10);
                        progressBar.setMax(i9);
                    } else {
                        Integer num8 = kVar.j;
                        if (num8 != null && num8.intValue() == 0) {
                            Integer num9 = kVar.f3809i;
                            if (num9 != null) {
                                str5 = "Maks " + num9 + " hari";
                            } else {
                                str5 = num7 + " hari";
                            }
                            textView2.setText(str5);
                            textView.setText("");
                            progressBar.setProgress(0);
                            progressBar.setMax(i9);
                        }
                    }
                }
                if (kVar != null) {
                    str2 = kVar.f3806f;
                } else {
                    str2 = null;
                }
                boolean a3 = kotlin.jvm.internal.k.a(str2, "null");
                TextView textView3 = (TextView) gVar.f2501c;
                if (!a3) {
                    if (kVar != null) {
                        str3 = kVar.f3806f;
                    } else {
                        str3 = null;
                    }
                    String b9 = e.b(8, str3, "yyyy-MM-dd");
                    if (kVar != null) {
                        str4 = kVar.f3807g;
                    } else {
                        str4 = null;
                    }
                    textView3.setText(b9 + " - " + e.b(8, str4, "yyyy-MM-dd"));
                } else {
                    textView3.setText("");
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) gVar.f2499a;
                if (!(kVar == null || (num3 = kVar.f3801a) == null || num3.intValue() != 20)) {
                    appCompatImageView.setImageDrawable(K.e.e(context, R.drawable.ic_cuti_sakit));
                }
                if (!(kVar == null || (num2 = kVar.f3801a) == null || num2.intValue() != 1)) {
                    appCompatImageView.setImageDrawable(K.e.e(context, R.drawable.ic_cuti_tahunan));
                }
                if (kVar != null) {
                    str16 = kVar.f3804d;
                }
                if (kotlin.jvm.internal.k.a(str16, "Cuti Melahirkan")) {
                    appCompatImageView.setImageDrawable(K.e.e(context, R.drawable.ic_cuti_melahirkan));
                    return;
                }
                return;
            case 1:
                DataDaftarAjuan dataDaftarAjuan = (DataDaftarAjuan) j(i6);
                kotlin.jvm.internal.k.c(dataDaftarAjuan);
                h1 h1Var = ((q) o0Var).f23786u;
                kotlin.jvm.internal.k.f(h1Var, "binding");
                ((TextView) h1Var.f21817g).setText(dataDaftarAjuan.getNama());
                String tglAwal = dataDaftarAjuan.getTglAwal();
                String str17 = null;
                if (tglAwal == null || (tglAkhir2 = dataDaftarAjuan.getTglAkhir()) == null) {
                    str6 = null;
                } else {
                    str6 = a.a(tglAwal, tglAkhir2);
                }
                ((TextView) h1Var.f21813c).setText(str6);
                String tglAwal2 = dataDaftarAjuan.getTglAwal();
                if (tglAwal2 == null || (tglAkhir = dataDaftarAjuan.getTglAkhir()) == null) {
                    str7 = null;
                } else {
                    str7 = a.l(tglAwal2, tglAkhir);
                }
                ((TextView) h1Var.f21815e).setText(str7);
                UserDataCuti users = dataDaftarAjuan.getUsers();
                if (users != null) {
                    str8 = users.getNama();
                } else {
                    str8 = null;
                }
                TextView textView4 = (TextView) h1Var.f21816f;
                textView4.setText(str8);
                ((TextView) h1Var.f21814d).setText("Mengajukan pada " + e.b(12, dataDaftarAjuan.getCreated_at(), "yyyy-MM-dd HH:mm:ss"));
                UserDataCuti users2 = dataDaftarAjuan.getUsers();
                if (users2 != null) {
                    str9 = users2.getNama();
                } else {
                    str9 = null;
                }
                textView4.setText(str9);
                CircleImageView circleImageView = (CircleImageView) h1Var.f21812b;
                UserDataCuti users3 = dataDaftarAjuan.getUsers();
                if (users3 != null) {
                    str17 = users3.getFileFoto();
                }
                e.o(circleImageView, str17);
                ((ConstraintLayout) h1Var.f21811a).setOnClickListener(new A6.a(dataDaftarAjuan, 1));
                return;
            case 2:
                DataDaftarAjuan dataDaftarAjuan2 = (DataDaftarAjuan) j(i6);
                kotlin.jvm.internal.k.c(dataDaftarAjuan2);
                C0648c cVar = ((C1834d) o0Var).f23930u;
                kotlin.jvm.internal.k.f(cVar, "binding");
                ((TextView) cVar.f13950h).setText(dataDaftarAjuan2.getNama());
                String tglAwal3 = dataDaftarAjuan2.getTglAwal();
                String str18 = null;
                if (tglAwal3 == null || (tglAkhir4 = dataDaftarAjuan2.getTglAkhir()) == null) {
                    str10 = null;
                } else {
                    str10 = a.a(tglAwal3, tglAkhir4);
                }
                ((TextView) cVar.f13946d).setText(str10);
                String tglAwal4 = dataDaftarAjuan2.getTglAwal();
                if (tglAwal4 == null || (tglAkhir3 = dataDaftarAjuan2.getTglAkhir()) == null) {
                    str11 = null;
                } else {
                    str11 = a.l(tglAwal4, tglAkhir3);
                }
                ((TextView) cVar.f13948f).setText(str11);
                UserDataCuti users4 = dataDaftarAjuan2.getUsers();
                if (users4 != null) {
                    str12 = users4.getNama();
                } else {
                    str12 = null;
                }
                TextView textView5 = (TextView) cVar.f13949g;
                textView5.setText(str12);
                ((TextView) cVar.f13947e).setText("Mengajukan pada " + e.b(12, dataDaftarAjuan2.getCreated_at(), "yyyy-MM-dd HH:mm:ss"));
                UserDataCuti users5 = dataDaftarAjuan2.getUsers();
                if (users5 != null) {
                    str13 = users5.getNama();
                } else {
                    str13 = null;
                }
                textView5.setText(str13);
                CircleImageView circleImageView2 = (CircleImageView) cVar.f13945c;
                UserDataCuti users6 = dataDaftarAjuan2.getUsers();
                if (users6 != null) {
                    str18 = users6.getFileFoto();
                }
                e.o(circleImageView2, str18);
                ((ConstraintLayout) cVar.f13944b).setOnClickListener(new A6.a(dataDaftarAjuan2, 2));
                return;
            default:
                D8.a aVar2 = ((l) o0Var).f24191u;
                PetugasSetujuCutiItem petugasSetujuCutiItem = (PetugasSetujuCutiItem) j(i6);
                try {
                    CircleImageView circleImageView3 = (CircleImageView) aVar2.f671c;
                    UserDataCuti users7 = petugasSetujuCutiItem.getUsers();
                    String str19 = null;
                    if (users7 != null) {
                        str14 = users7.getFileFoto();
                    } else {
                        str14 = null;
                    }
                    e.o(circleImageView3, str14);
                    TextView textView6 = (TextView) aVar2.f670b;
                    UserDataCuti users8 = petugasSetujuCutiItem.getUsers();
                    if (users8 != null) {
                        str15 = users8.getNama();
                    } else {
                        str15 = null;
                    }
                    textView6.setText(str15);
                    TextView textView7 = (TextView) aVar2.f673e;
                    GroupsDaftarCuti groups = petugasSetujuCutiItem.getGroups();
                    if (groups != null) {
                        str19 = groups.getNama();
                    }
                    textView7.setText(str19);
                    MStatusDaftarCuti mStatus = petugasSetujuCutiItem.getMStatus();
                    if (mStatus != null) {
                        a.r((TextView) aVar2.f674f, mStatus);
                    }
                    TextView textView8 = (TextView) aVar2.f672d;
                    String alasan = petugasSetujuCutiItem.getAlasan();
                    if (alasan == null) {
                        alasan = "";
                    }
                    textView8.setText(alasan);
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
        }
    }

    /* JADX WARNING: type inference failed for: r13v3, types: [G6.a, H0.o0] */
    /* JADX WARNING: type inference failed for: r13v6, types: [v6.q, H0.o0] */
    /* JADX WARNING: type inference failed for: r13v23, types: [H0.o0, x6.l] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        switch (this.f1504e) {
            case 0:
                kotlin.jvm.internal.k.f(viewGroup, "parent");
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_saldo_cuti, viewGroup, false);
                int i9 = R.id.iconImgSaldoCuti;
                AppCompatImageView appCompatImageView = (AppCompatImageView) C0540e2.n(inflate, R.id.iconImgSaldoCuti);
                if (appCompatImageView != null) {
                    i9 = R.id.llcContentContainer;
                    if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcContentContainer)) != null) {
                        i9 = R.id.progressBarSaldoCuti;
                        ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.progressBarSaldoCuti);
                        if (progressBar != null) {
                            i9 = R.id.tvExpCuti;
                            TextView textView = (TextView) C0540e2.n(inflate, R.id.tvExpCuti);
                            if (textView != null) {
                                i9 = R.id.tvKuotaHari;
                                TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvKuotaHari);
                                if (textView2 != null) {
                                    i9 = R.id.tvSisaHari;
                                    TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvSisaHari);
                                    if (textView3 != null) {
                                        i9 = R.id.tvTitleCuti;
                                        TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tvTitleCuti);
                                        if (textView4 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                            C0075g gVar = new C0075g(constraintLayout, (View) appCompatImageView, (View) progressBar, textView, textView2, textView3, textView4);
                                            ? o0Var = new o0(constraintLayout);
                                            o0Var.f1503u = gVar;
                                            return o0Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i9)));
            case 1:
                kotlin.jvm.internal.k.f(viewGroup, "parent");
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_daftar_ajuan, viewGroup, false);
                int i10 = R.id.clCardDataDaftarAjuan;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate2, R.id.clCardDataDaftarAjuan);
                if (constraintLayout2 != null) {
                    i10 = R.id.divideDaftarAjuan;
                    if (C0540e2.n(inflate2, R.id.divideDaftarAjuan) != null) {
                        i10 = R.id.imgProfileDaftarAjuan;
                        CircleImageView circleImageView = (CircleImageView) C0540e2.n(inflate2, R.id.imgProfileDaftarAjuan);
                        if (circleImageView != null) {
                            i10 = R.id.tvDateDaftarAjuan;
                            TextView textView5 = (TextView) C0540e2.n(inflate2, R.id.tvDateDaftarAjuan);
                            if (textView5 != null) {
                                i10 = R.id.tvInfoDaftarAjuan;
                                TextView textView6 = (TextView) C0540e2.n(inflate2, R.id.tvInfoDaftarAjuan);
                                if (textView6 != null) {
                                    i10 = R.id.tvJumlahHariDiajukan;
                                    TextView textView7 = (TextView) C0540e2.n(inflate2, R.id.tvJumlahHariDiajukan);
                                    if (textView7 != null) {
                                        i10 = R.id.tvNameDaftarAjuan;
                                        TextView textView8 = (TextView) C0540e2.n(inflate2, R.id.tvNameDaftarAjuan);
                                        if (textView8 != null) {
                                            i10 = R.id.tvtitleCutiDaftarAjuan;
                                            TextView textView9 = (TextView) C0540e2.n(inflate2, R.id.tvtitleCutiDaftarAjuan);
                                            if (textView9 != null) {
                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) inflate2;
                                                h1 h1Var = new h1(constraintLayout3, constraintLayout2, circleImageView, textView5, textView6, textView7, textView8, textView9);
                                                ? o0Var2 = new o0(constraintLayout3);
                                                o0Var2.f23786u = h1Var;
                                                return o0Var2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate2.getResources().getResourceName(i10)));
            case 2:
                kotlin.jvm.internal.k.f(viewGroup, "parent");
                View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_daftar_ajuan_outline, viewGroup, false);
                int i11 = R.id.clCardDataDaftarAjuan;
                ConstraintLayout constraintLayout4 = (ConstraintLayout) C0540e2.n(inflate3, R.id.clCardDataDaftarAjuan);
                if (constraintLayout4 != null) {
                    i11 = R.id.divideDaftarAjuan;
                    if (C0540e2.n(inflate3, R.id.divideDaftarAjuan) != null) {
                        i11 = R.id.imgProfileDaftarAjuan;
                        CircleImageView circleImageView2 = (CircleImageView) C0540e2.n(inflate3, R.id.imgProfileDaftarAjuan);
                        if (circleImageView2 != null) {
                            i11 = R.id.tvDateDaftarAjuan;
                            TextView textView10 = (TextView) C0540e2.n(inflate3, R.id.tvDateDaftarAjuan);
                            if (textView10 != null) {
                                i11 = R.id.tvInfoDaftarAjuan;
                                TextView textView11 = (TextView) C0540e2.n(inflate3, R.id.tvInfoDaftarAjuan);
                                if (textView11 != null) {
                                    i11 = R.id.tvJumlahHariDiajukan;
                                    TextView textView12 = (TextView) C0540e2.n(inflate3, R.id.tvJumlahHariDiajukan);
                                    if (textView12 != null) {
                                        i11 = R.id.tvNameDaftarAjuan;
                                        TextView textView13 = (TextView) C0540e2.n(inflate3, R.id.tvNameDaftarAjuan);
                                        if (textView13 != null) {
                                            i11 = R.id.tvtitleCutiDaftarAjuan;
                                            TextView textView14 = (TextView) C0540e2.n(inflate3, R.id.tvtitleCutiDaftarAjuan);
                                            if (textView14 != null) {
                                                return new C1834d(new C0648c((ConstraintLayout) inflate3, constraintLayout4, circleImageView2, textView10, textView11, textView12, textView13, textView14));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate3.getResources().getResourceName(i11)));
            default:
                kotlin.jvm.internal.k.f(viewGroup, "parent");
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_daftar_petugas, viewGroup, false);
                int i12 = R.id.clBodyItemPetugas;
                if (((ConstraintLayout) C0540e2.n(inflate4, R.id.clBodyItemPetugas)) != null) {
                    i12 = R.id.imgCirclerProfilPetugas1;
                    CircleImageView circleImageView3 = (CircleImageView) C0540e2.n(inflate4, R.id.imgCirclerProfilPetugas1);
                    if (circleImageView3 != null) {
                        i12 = R.id.linearLayout2;
                        if (((LinearLayout) C0540e2.n(inflate4, R.id.linearLayout2)) != null) {
                            i12 = R.id.tvCatatanPetugas;
                            TextView textView15 = (TextView) C0540e2.n(inflate4, R.id.tvCatatanPetugas);
                            if (textView15 != null) {
                                i12 = R.id.tvJabatanPetugas1;
                                TextView textView16 = (TextView) C0540e2.n(inflate4, R.id.tvJabatanPetugas1);
                                if (textView16 != null) {
                                    i12 = R.id.tvLabelCutiPetugas1;
                                    TextView textView17 = (TextView) C0540e2.n(inflate4, R.id.tvLabelCutiPetugas1);
                                    if (textView17 != null) {
                                        i12 = R.id.tvNamaPetugas1;
                                        TextView textView18 = (TextView) C0540e2.n(inflate4, R.id.tvNamaPetugas1);
                                        if (textView18 != null) {
                                            ConstraintLayout constraintLayout5 = (ConstraintLayout) inflate4;
                                            D8.a aVar = new D8.a(constraintLayout5, circleImageView3, textView15, textView16, textView17, textView18, 9);
                                            ? o0Var3 = new o0(constraintLayout5);
                                            o0Var3.f24191u = aVar;
                                            return o0Var3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate4.getResources().getResourceName(i12)));
        }
    }
}
