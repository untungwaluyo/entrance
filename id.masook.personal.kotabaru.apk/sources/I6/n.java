package I6;

import B6.a;
import H0.H;
import H0.o0;
import M5.b;
import W6.e;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.q0;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final class n extends H {

    /* renamed from: e  reason: collision with root package name */
    public final b f2738e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2739f;

    public n(b bVar) {
        super(new A6.b(6));
        this.f2738e = bVar;
    }

    public final void e(o0 o0Var, int i6) {
        int i9;
        Integer k_pelanggan;
        m mVar = (m) o0Var;
        View view = mVar.f1737a;
        q0 q0Var = mVar.f2737u;
        DataItemRiwayatPresensiByDate dataItemRiwayatPresensiByDate = (DataItemRiwayatPresensiByDate) j(i6);
        try {
            Animation loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.fade_in);
            Animation loadAnimation2 = AnimationUtils.loadAnimation(view.getContext(), R.anim.fade_out);
            String f9 = e.f(String.valueOf(dataItemRiwayatPresensiByDate.getTanggal()), "yyyy-MM-dd");
            TextView textView = q0Var.f16716t;
            ConstraintLayout constraintLayout = q0Var.f16701d;
            textView.setText(f9);
            Organisasi h5 = this.f2738e.h();
            if (h5 == null || (k_pelanggan = h5.getK_pelanggan()) == null) {
                i9 = 4;
            } else {
                i9 = k_pelanggan.intValue();
            }
            m(q0Var, dataItemRiwayatPresensiByDate, i9);
            ImageView imageView = q0Var.f16710n;
            ImageView imageView2 = q0Var.f16711o;
            ConstraintLayout constraintLayout2 = q0Var.f16700c;
            if (i6 == 0) {
                constraintLayout2.setVisibility(0);
                imageView2.setVisibility(0);
                imageView.setVisibility(8);
            } else {
                constraintLayout2.setVisibility(8);
                imageView2.setVisibility(8);
                imageView.setVisibility(0);
            }
            q0Var.f16699b.setOnClickListener(new l(mVar, loadAnimation2, loadAnimation, 0));
            if (this.f2739f) {
                constraintLayout.setVisibility(0);
                constraintLayout.setOnClickListener(new a(dataItemRiwayatPresensiByDate, 6));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final o0 g(ViewGroup viewGroup, int i6) {
        ViewGroup viewGroup2 = viewGroup;
        k.f(viewGroup2, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_history_presensi, viewGroup2, false);
        int i9 = R.id.cardRiwayatPresensi;
        ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.cardRiwayatPresensi);
        if (constraintLayout != null) {
            i9 = R.id.clBodyCardRiwayatCuti;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate, R.id.clBodyCardRiwayatCuti);
            if (constraintLayout2 != null) {
                i9 = R.id.clContainerAktivitasView;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerAktivitasView);
                if (constraintLayout3 != null) {
                    i9 = R.id.clContainerIstirahat;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerIstirahat);
                    if (constraintLayout4 != null) {
                        i9 = R.id.clContainerLuarJadwal;
                        ConstraintLayout constraintLayout5 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerLuarJadwal);
                        if (constraintLayout5 != null) {
                            i9 = R.id.clContainerMasuk;
                            ConstraintLayout constraintLayout6 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerMasuk);
                            if (constraintLayout6 != null) {
                                i9 = R.id.clContainerPulang;
                                ConstraintLayout constraintLayout7 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerPulang);
                                if (constraintLayout7 != null) {
                                    i9 = R.id.clNoDataPresensiIstirahat;
                                    ConstraintLayout constraintLayout8 = (ConstraintLayout) C0540e2.n(inflate, R.id.clNoDataPresensiIstirahat);
                                    if (constraintLayout8 != null) {
                                        i9 = R.id.clNoDataPresensiMasuk;
                                        ConstraintLayout constraintLayout9 = (ConstraintLayout) C0540e2.n(inflate, R.id.clNoDataPresensiMasuk);
                                        if (constraintLayout9 != null) {
                                            i9 = R.id.clNoDataPresensiPulang;
                                            ConstraintLayout constraintLayout10 = (ConstraintLayout) C0540e2.n(inflate, R.id.clNoDataPresensiPulang);
                                            if (constraintLayout10 != null) {
                                                i9 = R.id.clPresensiDiluarJadwal;
                                                ConstraintLayout constraintLayout11 = (ConstraintLayout) C0540e2.n(inflate, R.id.clPresensiDiluarJadwal);
                                                if (constraintLayout11 != null) {
                                                    i9 = R.id.clPresensiIstirahat;
                                                    if (((ConstraintLayout) C0540e2.n(inflate, R.id.clPresensiIstirahat)) != null) {
                                                        i9 = R.id.clPresensiMasuk;
                                                        if (((ConstraintLayout) C0540e2.n(inflate, R.id.clPresensiMasuk)) != null) {
                                                            i9 = R.id.clPresensiPulang;
                                                            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clPresensiPulang)) != null) {
                                                                i9 = R.id.divideDiluarJadwal;
                                                                View n5 = C0540e2.n(inflate, R.id.divideDiluarJadwal);
                                                                if (n5 != null) {
                                                                    i9 = R.id.divideIstirahat;
                                                                    if (C0540e2.n(inflate, R.id.divideIstirahat) != null) {
                                                                        i9 = R.id.divideMasuk;
                                                                        if (C0540e2.n(inflate, R.id.divideMasuk) != null) {
                                                                            i9 = R.id.dividePulang;
                                                                            if (C0540e2.n(inflate, R.id.dividePulang) != null) {
                                                                                i9 = R.id.imgAlertRiwyatPresensi;
                                                                                if (((ImageView) C0540e2.n(inflate, R.id.imgAlertRiwyatPresensi)) != null) {
                                                                                    i9 = R.id.imgViewCatatan;
                                                                                    if (((ImageView) C0540e2.n(inflate, R.id.imgViewCatatan)) != null) {
                                                                                        i9 = R.id.imgdown;
                                                                                        ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgdown);
                                                                                        if (imageView != null) {
                                                                                            i9 = R.id.imgup;
                                                                                            ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgup);
                                                                                            if (imageView2 != null) {
                                                                                                i9 = R.id.llcDateRiwayat;
                                                                                                if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcDateRiwayat)) != null) {
                                                                                                    i9 = R.id.namaPenggunaWrapper;
                                                                                                    if (((ConstraintLayout) C0540e2.n(inflate, R.id.namaPenggunaWrapper)) != null) {
                                                                                                        i9 = R.id.rvPresensiDiLuarJadwal;
                                                                                                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.rvPresensiDiLuarJadwal);
                                                                                                        if (linearLayoutCompat != null) {
                                                                                                            i9 = R.id.rvPresensiIstirahat;
                                                                                                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) C0540e2.n(inflate, R.id.rvPresensiIstirahat);
                                                                                                            if (linearLayoutCompat2 != null) {
                                                                                                                i9 = R.id.rvPresensiMasuk;
                                                                                                                LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) C0540e2.n(inflate, R.id.rvPresensiMasuk);
                                                                                                                if (linearLayoutCompat3 != null) {
                                                                                                                    i9 = R.id.rvPresensiPulang;
                                                                                                                    LinearLayoutCompat linearLayoutCompat4 = (LinearLayoutCompat) C0540e2.n(inflate, R.id.rvPresensiPulang);
                                                                                                                    if (linearLayoutCompat4 != null) {
                                                                                                                        i9 = R.id.tglPresensi;
                                                                                                                        TextView textView = (TextView) C0540e2.n(inflate, R.id.tglPresensi);
                                                                                                                        if (textView != null) {
                                                                                                                            i9 = R.id.tvDateDiluarJadwal;
                                                                                                                            TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvDateDiluarJadwal);
                                                                                                                            if (textView2 != null) {
                                                                                                                                i9 = R.id.tvDateIstirahatPresensiHistory;
                                                                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvDateIstirahatPresensiHistory)) != null) {
                                                                                                                                    i9 = R.id.tvDateMasukPresensiHistory;
                                                                                                                                    TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvDateMasukPresensiHistory);
                                                                                                                                    if (textView3 != null) {
                                                                                                                                        i9 = R.id.tvDatePulangPresensiHistory;
                                                                                                                                        if (((TextView) C0540e2.n(inflate, R.id.tvDatePulangPresensiHistory)) != null) {
                                                                                                                                            i9 = R.id.tvJamPresensiHistory;
                                                                                                                                            if (((TextView) C0540e2.n(inflate, R.id.tvJamPresensiHistory)) != null) {
                                                                                                                                                i9 = R.id.tvJamPresensiHistoryIstrahat;
                                                                                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvJamPresensiHistoryIstrahat)) != null) {
                                                                                                                                                    i9 = R.id.tvJamPresensiHistoryPulang;
                                                                                                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvJamPresensiHistoryPulang)) != null) {
                                                                                                                                                        i9 = R.id.tvLabelHistory;
                                                                                                                                                        AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvLabelHistory);
                                                                                                                                                        if (appCompatTextView != null) {
                                                                                                                                                            i9 = R.id.tvLabelHistoryIstirahat;
                                                                                                                                                            if (((AppCompatTextView) C0540e2.n(inflate, R.id.tvLabelHistoryIstirahat)) != null) {
                                                                                                                                                                i9 = R.id.tvLabelHistoryPulang;
                                                                                                                                                                if (((AppCompatTextView) C0540e2.n(inflate, R.id.tvLabelHistoryPulang)) != null) {
                                                                                                                                                                    i9 = R.id.tvLokasiPresensiHistory;
                                                                                                                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvLokasiPresensiHistory)) != null) {
                                                                                                                                                                        i9 = R.id.tvLokasiPresensiHistoryIstrahat;
                                                                                                                                                                        if (((TextView) C0540e2.n(inflate, R.id.tvLokasiPresensiHistoryIstrahat)) != null) {
                                                                                                                                                                            i9 = R.id.tvLokasiPresensiHistoryPulang;
                                                                                                                                                                            if (((TextView) C0540e2.n(inflate, R.id.tvLokasiPresensiHistoryPulang)) != null) {
                                                                                                                                                                                return new m(new q0((LinearLayout) inflate, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, constraintLayout8, constraintLayout9, constraintLayout10, constraintLayout11, n5, imageView, imageView2, linearLayoutCompat, linearLayoutCompat2, linearLayoutCompat3, linearLayoutCompat4, textView, textView2, textView3, appCompatTextView));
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i9)));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.constraintlayout.widget.ConstraintLayout l(android.content.Context r7, id.masook.masookpersonal.data.remote.responses.PresensisItem r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "layout_inflater"
            java.lang.Object r7 = r7.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.LayoutInflater"
            kotlin.jvm.internal.k.d(r7, r0)
            android.view.LayoutInflater r7 = (android.view.LayoutInflater) r7
            r0 = 2131427465(0x7f0b0089, float:1.8476547E38)
            r1 = 0
            android.view.View r7 = r7.inflate(r0, r1)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout"
            kotlin.jvm.internal.k.d(r7, r0)
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            org.joda.time.DateTime r0 = new org.joda.time.DateTime
            java.lang.String r2 = r8.getWaktuScan()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            M5.b r3 = r6.f2738e
            id.masook.masookpersonal.data.remote.models.User r3 = r3.i()
            if (r3 == 0) goto L_0x0038
            id.masook.masookpersonal.data.remote.models.Konfigurasi r3 = r3.getKonfigurasi()
            if (r3 == 0) goto L_0x0038
            java.lang.String r1 = r3.getTimezone()
        L_0x0038:
            java.util.Date r1 = W6.e.d(r2, r1)
            r0.<init>((java.lang.Object) r1)
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r0 = r0.g(r1)
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.k.e(r0, r1)
            java.lang.String r0 = W6.e.i(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Presensi: <b>"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "</b>"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0, 0)
            r1 = 2131232144(0x7f080590, float:1.8080389E38)
            android.view.View r1 = r7.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Lokasi: "
            r2.<init>(r3)
            java.lang.String r3 = r8.getNamaLokasi()
            if (r3 == 0) goto L_0x0087
            boolean r3 = d8.l.N(r3)
            if (r3 == 0) goto L_0x0082
            goto L_0x0087
        L_0x0082:
            java.lang.String r3 = r8.getNamaLokasi()
            goto L_0x0095
        L_0x0087:
            java.lang.String r3 = r8.getLatitude()
            java.lang.String r4 = r8.getLongitude()
            java.lang.String r5 = " - "
            java.lang.String r3 = kotlin.jvm.internal.j.g(r3, r5, r4)
        L_0x0095:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.setText(r2)
            r1 = 2131232109(0x7f08056d, float:1.8080318E38)
            android.view.View r1 = r7.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1.setText(r0)
            r0 = 2131232130(0x7f080582, float:1.808036E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r8.getKode()
            if (r1 == 0) goto L_0x0136
            int r2 = r1.hashCode()
            switch(r2) {
                case -1314275444: goto L_0x0119;
                case 117618: goto L_0x00fc;
                case 117625: goto L_0x00e0;
                case 117632: goto L_0x00c3;
                default: goto L_0x00c1;
            }
        L_0x00c1:
            goto L_0x0136
        L_0x00c3:
            java.lang.String r2 = "wfo"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x00cc
            goto L_0x0136
        L_0x00cc:
            java.lang.String r1 = "WFO"
            r0.setText(r1)
            android.content.Context r1 = r0.getContext()
            r2 = 2131165417(0x7f0700e9, float:1.794505E38)
            android.graphics.drawable.Drawable r1 = K.e.e(r1, r2)
            r0.setBackground(r1)
            goto L_0x013b
        L_0x00e0:
            java.lang.String r2 = "wfh"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0136
            java.lang.String r1 = "WFH"
            r0.setText(r1)
            android.content.Context r1 = r0.getContext()
            r2 = 2131165416(0x7f0700e8, float:1.7945048E38)
            android.graphics.drawable.Drawable r1 = K.e.e(r1, r2)
            r0.setBackground(r1)
            goto L_0x013b
        L_0x00fc:
            java.lang.String r2 = "wfa"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0105
            goto L_0x0136
        L_0x0105:
            java.lang.String r1 = "WFA"
            r0.setText(r1)
            android.content.Context r1 = r0.getContext()
            r2 = 2131165415(0x7f0700e7, float:1.7945046E38)
            android.graphics.drawable.Drawable r1 = K.e.e(r1, r2)
            r0.setBackground(r1)
            goto L_0x013b
        L_0x0119:
            java.lang.String r2 = "dinas-luar"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0122
            goto L_0x0136
        L_0x0122:
            java.lang.String r1 = "DINAS LUAR"
            r0.setText(r1)
            android.content.Context r1 = r0.getContext()
            r2 = 2131165345(0x7f0700a1, float:1.7944904E38)
            android.graphics.drawable.Drawable r1 = K.e.e(r1, r2)
            r0.setBackground(r1)
            goto L_0x013b
        L_0x0136:
            java.lang.String r1 = ""
            r0.setText(r1)
        L_0x013b:
            r1 = 2131232127(0x7f08057f, float:1.8080354E38)
            android.view.View r1 = r7.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r2 = r8.getLabel()
            r1.setText(r2)
            java.lang.String r8 = r8.getLabel()
            if (r8 == 0) goto L_0x022e
            int r2 = r8.hashCode()
            r3 = 2131034188(0x7f05004c, float:1.7678886E38)
            r4 = 2131165397(0x7f0700d5, float:1.794501E38)
            switch(r2) {
                case -1549884371: goto L_0x0204;
                case -1439925292: goto L_0x01d9;
                case -690938860: goto L_0x01b4;
                case -291055938: goto L_0x018d;
                case 857334304: goto L_0x0160;
                default: goto L_0x015e;
            }
        L_0x015e:
            goto L_0x022e
        L_0x0160:
            java.lang.String r2 = "Di Luar Jadwal"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L_0x016a
            goto L_0x022e
        L_0x016a:
            android.content.Context r8 = r1.getContext()
            r2 = 2131165370(0x7f0700ba, float:1.7944955E38)
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r2)
            r1.setBackground(r8)
            android.content.Context r8 = r1.getContext()
            r2 = 2131034195(0x7f050053, float:1.76789E38)
            int r8 = K.e.c(r8, r2)
            r1.setTextColor(r8)
            java.lang.String r8 = "DILUAR JADWAL"
            r1.setText(r8)
            goto L_0x022e
        L_0x018d:
            java.lang.String r2 = "Terlambat"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L_0x0197
            goto L_0x022e
        L_0x0197:
            android.content.Context r8 = r1.getContext()
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r4)
            r1.setBackground(r8)
            android.content.Context r8 = r1.getContext()
            int r8 = K.e.c(r8, r3)
            r1.setTextColor(r8)
            java.lang.String r8 = "TERLAMBAT"
            r1.setText(r8)
            goto L_0x022e
        L_0x01b4:
            java.lang.String r2 = "Pulang Cepat"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L_0x01bd
            goto L_0x022e
        L_0x01bd:
            android.content.Context r8 = r1.getContext()
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r4)
            r1.setBackground(r8)
            android.content.Context r8 = r1.getContext()
            int r8 = K.e.c(r8, r3)
            r1.setTextColor(r8)
            java.lang.String r8 = "PULANG CEPAT"
            r1.setText(r8)
            goto L_0x022e
        L_0x01d9:
            java.lang.String r2 = "Tepat Waktu"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L_0x01e2
            goto L_0x022e
        L_0x01e2:
            android.content.Context r8 = r1.getContext()
            r2 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r2)
            r1.setBackground(r8)
            android.content.Context r8 = r1.getContext()
            r2 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r8 = K.e.c(r8, r2)
            r1.setTextColor(r8)
            java.lang.String r8 = "TEPAT WAKTU"
            r1.setText(r8)
            goto L_0x022e
        L_0x0204:
            java.lang.String r2 = "Istirahat"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L_0x020d
            goto L_0x022e
        L_0x020d:
            android.content.Context r8 = r1.getContext()
            r2 = 2131165334(0x7f070096, float:1.7944882E38)
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r2)
            r1.setBackground(r8)
            android.content.Context r8 = r1.getContext()
            r2 = 2131034168(0x7f050038, float:1.7678846E38)
            int r8 = K.e.c(r8, r2)
            r1.setTextColor(r8)
            java.lang.String r8 = "ISTIRAHAT"
            r1.setText(r8)
        L_0x022e:
            r8 = 4
            if (r9 != r8) goto L_0x0239
            r8 = 8
            r1.setVisibility(r8)
            r0.setVisibility(r8)
        L_0x0239:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I6.n.l(android.content.Context, id.masook.masookpersonal.data.remote.responses.PresensisItem, int):androidx.constraintlayout.widget.ConstraintLayout");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: I7.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: I7.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: I7.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: I7.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: I7.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: I7.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: I7.s} */
    /* JADX WARNING: type inference failed for: r10v0, types: [java.util.List, java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: type inference failed for: r6v1, types: [java.util.List, java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: type inference failed for: r11v0, types: [java.util.List, java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(g6.q0 r20, id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate r21, int r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r22
            I7.s r3 = I7.s.f2836a
            r4 = 0
            r5 = 4
            java.lang.String r6 = "1"
            java.lang.String r7 = "getContext(...)"
            r9 = 8
            if (r2 != r5) goto L_0x00b5
            android.widget.TextView r5 = r1.f16718v
            java.lang.String r10 = "PRESENSI ANDA"
            r5.setText(r10)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f16702e
            r5.setVisibility(r9)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f16705h
            r5.setVisibility(r9)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f16703f
            r5.setVisibility(r9)
            androidx.appcompat.widget.AppCompatTextView r5 = r1.f16719w
            r5.setVisibility(r9)
            java.util.ArrayList r5 = r21.getPresensis()
            if (r5 == 0) goto L_0x0057
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x003c:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto L_0x0057
            java.lang.Object r10 = r5.next()
            r11 = r10
            id.masook.masookpersonal.data.remote.responses.PresensisItem r11 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r11
            java.lang.String r11 = r11.getTipe()
            boolean r11 = kotlin.jvm.internal.k.a(r11, r6)
            if (r11 == 0) goto L_0x003c
            r3.add(r10)
            goto L_0x003c
        L_0x0057:
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x005f
            r5 = 0
            goto L_0x0061
        L_0x005f:
            r5 = 8
        L_0x0061:
            androidx.appcompat.widget.LinearLayoutCompat r6 = r1.f16714r
            r6.setVisibility(r5)
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L_0x006e
            r5 = 0
            goto L_0x0070
        L_0x006e:
            r5 = 8
        L_0x0070:
            androidx.constraintlayout.widget.ConstraintLayout r10 = r1.j
            r10.setVisibility(r5)
            r6.removeAllViews()
            java.util.Iterator r5 = r3.iterator()
            r8 = 0
        L_0x007d:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto L_0x00a4
            java.lang.Object r10 = r5.next()
            int r11 = r8 + 1
            if (r8 < 0) goto L_0x00a0
            id.masook.masookpersonal.data.remote.responses.PresensisItem r10 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r10
            android.content.Context r8 = r6.getContext()
            kotlin.jvm.internal.k.e(r8, r7)
            r3.size()
            androidx.constraintlayout.widget.ConstraintLayout r8 = r0.l(r8, r10, r2)
            r6.addView(r8)
            r8 = r11
            goto L_0x007d
        L_0x00a0:
            V3.b.K()
            throw r4
        L_0x00a4:
            boolean r2 = W6.a.f6258l
            if (r2 == 0) goto L_0x02ff
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L_0x02ff
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f16704g
            r1.setVisibility(r9)
            goto L_0x02ff
        L_0x00b5:
            java.util.ArrayList r5 = r21.getPresensis()
            if (r5 == 0) goto L_0x00df
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x00c4:
            boolean r11 = r5.hasNext()
            if (r11 == 0) goto L_0x00e0
            java.lang.Object r11 = r5.next()
            r12 = r11
            id.masook.masookpersonal.data.remote.responses.PresensisItem r12 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r12
            java.lang.String r12 = r12.getTipe()
            boolean r12 = kotlin.jvm.internal.k.a(r12, r6)
            if (r12 == 0) goto L_0x00c4
            r10.add(r11)
            goto L_0x00c4
        L_0x00df:
            r10 = r3
        L_0x00e0:
            java.util.ArrayList r5 = r21.getPresensis()
            if (r5 == 0) goto L_0x0118
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x00ef:
            boolean r11 = r5.hasNext()
            if (r11 == 0) goto L_0x0119
            java.lang.Object r11 = r5.next()
            r12 = r11
            id.masook.masookpersonal.data.remote.responses.PresensisItem r12 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r12
            java.lang.String r13 = r12.getTipe()
            java.lang.String r14 = "3"
            boolean r13 = kotlin.jvm.internal.k.a(r13, r14)
            if (r13 != 0) goto L_0x0114
            java.lang.String r12 = r12.getTipe()
            java.lang.String r13 = "4"
            boolean r12 = kotlin.jvm.internal.k.a(r12, r13)
            if (r12 == 0) goto L_0x00ef
        L_0x0114:
            r6.add(r11)
            goto L_0x00ef
        L_0x0118:
            r6 = r3
        L_0x0119:
            java.util.ArrayList r5 = r21.getPresensis()
            if (r5 == 0) goto L_0x0145
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0128:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L_0x0146
            java.lang.Object r12 = r5.next()
            r13 = r12
            id.masook.masookpersonal.data.remote.responses.PresensisItem r13 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r13
            java.lang.String r13 = r13.getTipe()
            java.lang.String r14 = "2"
            boolean r13 = kotlin.jvm.internal.k.a(r13, r14)
            if (r13 == 0) goto L_0x0128
            r11.add(r12)
            goto L_0x0128
        L_0x0145:
            r11 = r3
        L_0x0146:
            java.util.ArrayList r5 = r21.getPresensis()
            if (r5 == 0) goto L_0x0172
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0155:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L_0x0172
            java.lang.Object r12 = r5.next()
            r13 = r12
            id.masook.masookpersonal.data.remote.responses.PresensisItem r13 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r13
            java.lang.String r13 = r13.getTipe()
            java.lang.String r14 = "0"
            boolean r13 = kotlin.jvm.internal.k.a(r13, r14)
            if (r13 == 0) goto L_0x0155
            r3.add(r12)
            goto L_0x0155
        L_0x0172:
            androidx.appcompat.widget.LinearLayoutCompat r5 = r1.f16714r
            boolean r12 = r10.isEmpty()
            if (r12 != 0) goto L_0x017c
            r12 = 0
            goto L_0x017e
        L_0x017c:
            r12 = 8
        L_0x017e:
            r5.setVisibility(r12)
            boolean r5 = r6.isEmpty()
            if (r5 != 0) goto L_0x0189
            r5 = 0
            goto L_0x018b
        L_0x0189:
            r5 = 8
        L_0x018b:
            androidx.appcompat.widget.LinearLayoutCompat r12 = r1.f16713q
            r12.setVisibility(r5)
            boolean r5 = r11.isEmpty()
            if (r5 != 0) goto L_0x0198
            r5 = 0
            goto L_0x019a
        L_0x0198:
            r5 = 8
        L_0x019a:
            androidx.appcompat.widget.LinearLayoutCompat r13 = r1.f16715s
            r13.setVisibility(r5)
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x01a7
            r5 = 0
            goto L_0x01a9
        L_0x01a7:
            r5 = 8
        L_0x01a9:
            androidx.appcompat.widget.LinearLayoutCompat r14 = r1.f16712p
            r14.setVisibility(r5)
            boolean r5 = r10.isEmpty()
            if (r5 == 0) goto L_0x01b6
            r5 = 0
            goto L_0x01b8
        L_0x01b6:
            r5 = 8
        L_0x01b8:
            androidx.constraintlayout.widget.ConstraintLayout r15 = r1.j
            r15.setVisibility(r5)
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L_0x01c5
            r5 = 0
            goto L_0x01c7
        L_0x01c5:
            r5 = 8
        L_0x01c7:
            androidx.constraintlayout.widget.ConstraintLayout r15 = r1.f16706i
            r15.setVisibility(r5)
            boolean r5 = r11.isEmpty()
            if (r5 == 0) goto L_0x01d4
            r5 = 0
            goto L_0x01d6
        L_0x01d4:
            r5 = 8
        L_0x01d6:
            androidx.constraintlayout.widget.ConstraintLayout r15 = r1.f16707k
            r15.setVisibility(r5)
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x01e3
            r5 = 0
            goto L_0x01e5
        L_0x01e3:
            r5 = 8
        L_0x01e5:
            android.widget.TextView r15 = r1.f16717u
            r15.setVisibility(r5)
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L_0x01f2
            r5 = 0
            goto L_0x01f4
        L_0x01f2:
            r5 = 8
        L_0x01f4:
            android.view.View r15 = r1.f16709m
            r15.setVisibility(r5)
            androidx.appcompat.widget.LinearLayoutCompat r5 = r1.f16714r
            r5.removeAllViews()
            r12.removeAllViews()
            r13.removeAllViews()
            r14.removeAllViews()
            java.util.Iterator r15 = r10.iterator()
            r16 = 0
        L_0x020d:
            boolean r17 = r15.hasNext()
            if (r17 == 0) goto L_0x0239
            java.lang.Object r17 = r15.next()
            int r18 = r16 + 1
            if (r16 < 0) goto L_0x0235
            r8 = r17
            id.masook.masookpersonal.data.remote.responses.PresensisItem r8 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r8
            android.content.Context r9 = r5.getContext()
            kotlin.jvm.internal.k.e(r9, r7)
            r10.size()
            androidx.constraintlayout.widget.ConstraintLayout r8 = r0.l(r9, r8, r2)
            r5.addView(r8)
            r16 = r18
            r9 = 8
            goto L_0x020d
        L_0x0235:
            V3.b.K()
            throw r4
        L_0x0239:
            java.util.Iterator r5 = r6.iterator()
            r8 = 0
        L_0x023e:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x0265
            java.lang.Object r9 = r5.next()
            int r15 = r8 + 1
            if (r8 < 0) goto L_0x0261
            id.masook.masookpersonal.data.remote.responses.PresensisItem r9 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r9
            android.content.Context r8 = r12.getContext()
            kotlin.jvm.internal.k.e(r8, r7)
            r6.size()
            androidx.constraintlayout.widget.ConstraintLayout r8 = r0.l(r8, r9, r2)
            r12.addView(r8)
            r8 = r15
            goto L_0x023e
        L_0x0261:
            V3.b.K()
            throw r4
        L_0x0265:
            java.util.Iterator r5 = r11.iterator()
            r8 = 0
        L_0x026a:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x0291
            java.lang.Object r9 = r5.next()
            int r12 = r8 + 1
            if (r8 < 0) goto L_0x028d
            id.masook.masookpersonal.data.remote.responses.PresensisItem r9 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r9
            android.content.Context r8 = r13.getContext()
            kotlin.jvm.internal.k.e(r8, r7)
            r11.size()
            androidx.constraintlayout.widget.ConstraintLayout r8 = r0.l(r8, r9, r2)
            r13.addView(r8)
            r8 = r12
            goto L_0x026a
        L_0x028d:
            V3.b.K()
            throw r4
        L_0x0291:
            java.util.Iterator r5 = r3.iterator()
            r8 = 0
        L_0x0296:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x02bd
            java.lang.Object r9 = r5.next()
            int r12 = r8 + 1
            if (r8 < 0) goto L_0x02b9
            id.masook.masookpersonal.data.remote.responses.PresensisItem r9 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r9
            android.content.Context r8 = r14.getContext()
            kotlin.jvm.internal.k.e(r8, r7)
            r3.size()
            androidx.constraintlayout.widget.ConstraintLayout r8 = r0.l(r8, r9, r2)
            r14.addView(r8)
            r8 = r12
            goto L_0x0296
        L_0x02b9:
            V3.b.K()
            throw r4
        L_0x02bd:
            boolean r2 = r10.isEmpty()
            androidx.constraintlayout.widget.ConstraintLayout r4 = r1.f16704g
            if (r2 == 0) goto L_0x02cc
            r2 = 8
            r4.setVisibility(r2)
            r5 = 0
            goto L_0x02d2
        L_0x02cc:
            r2 = 8
            r5 = 0
            r4.setVisibility(r5)
        L_0x02d2:
            boolean r4 = r6.isEmpty()
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f16702e
            if (r4 == 0) goto L_0x02de
            r6.setVisibility(r2)
            goto L_0x02e1
        L_0x02de:
            r6.setVisibility(r5)
        L_0x02e1:
            boolean r4 = r11.isEmpty()
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f16705h
            if (r4 == 0) goto L_0x02ed
            r6.setVisibility(r2)
            goto L_0x02f0
        L_0x02ed:
            r6.setVisibility(r5)
        L_0x02f0:
            boolean r3 = r3.isEmpty()
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f16708l
            if (r3 == 0) goto L_0x02fc
            r1.setVisibility(r2)
            goto L_0x02ff
        L_0x02fc:
            r1.setVisibility(r5)
        L_0x02ff:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I6.n.m(g6.q0, id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate, int):void");
    }
}
