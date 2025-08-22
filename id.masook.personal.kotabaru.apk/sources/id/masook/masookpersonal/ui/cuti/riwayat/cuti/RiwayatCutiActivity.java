package id.masook.masookpersonal.ui.cuti.riwayat.cuti;

import A6.d;
import A6.h;
import A6.i;
import B6.c;
import F6.f;
import H7.j;
import M5.b;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C0997m;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.o;
import v6.p;
import y1.C1868e;

public final class RiwayatCutiActivity extends DaggerAppCompatActivity {

    /* renamed from: M  reason: collision with root package name */
    public static final /* synthetic */ int f17763M = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17764B;

    /* renamed from: C  reason: collision with root package name */
    public C0997m f17765C;

    /* renamed from: D  reason: collision with root package name */
    public d f17766D;

    /* renamed from: E  reason: collision with root package name */
    public final ArrayList f17767E = new ArrayList();

    /* renamed from: F  reason: collision with root package name */
    public int f17768F;

    /* renamed from: G  reason: collision with root package name */
    public String f17769G = "";

    /* renamed from: H  reason: collision with root package name */
    public f f17770H;

    /* renamed from: I  reason: collision with root package name */
    public int f17771I = 1;

    /* renamed from: J  reason: collision with root package name */
    public String f17772J = "";

    /* renamed from: K  reason: collision with root package name */
    public Z f17773K;

    /* renamed from: L  reason: collision with root package name */
    public final j f17774L = new j(new A6.f(this, 1));

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_riwayat_cuti, (ViewGroup) null, false);
        int i6 = R.id.clHeaderRiwayatCuti;
        if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderRiwayatCuti)) != null) {
            i6 = R.id.hsChip;
            if (((HorizontalScrollView) C0540e2.n(inflate, R.id.hsChip)) != null) {
                i6 = R.id.imgBackRiwayatCuti;
                AppCompatImageView appCompatImageView = (AppCompatImageView) C0540e2.n(inflate, R.id.imgBackRiwayatCuti);
                if (appCompatImageView != null) {
                    i6 = R.id.ivClearFilter;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) C0540e2.n(inflate, R.id.ivClearFilter);
                    if (appCompatImageView2 != null) {
                        i6 = R.id.llcNoDataRiwayat;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcNoDataRiwayat);
                        if (linearLayoutCompat != null) {
                            i6 = R.id.llcRiwayatTitleContainer;
                            if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcRiwayatTitleContainer)) != null) {
                                i6 = R.id.llcToolbarContainer;
                                if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcToolbarContainer)) != null) {
                                    i6 = R.id.pbRiwayatApprov;
                                    ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pbRiwayatApprov);
                                    if (progressBar != null) {
                                        i6 = R.id.rvItemCuti;
                                        RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvItemCuti);
                                        if (recyclerView != null) {
                                            i6 = R.id.searchAjuan;
                                            SearchView searchView = (SearchView) C0540e2.n(inflate, R.id.searchAjuan);
                                            if (searchView != null) {
                                                i6 = R.id.svItemRiwayat;
                                                LinearLayout linearLayout = (LinearLayout) C0540e2.n(inflate, R.id.svItemRiwayat);
                                                if (linearLayout != null) {
                                                    i6 = R.id.tvDesNoData;
                                                    TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDesNoData);
                                                    if (textView != null) {
                                                        i6 = R.id.tvJenisCutiFilter;
                                                        AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvJenisCutiFilter);
                                                        if (appCompatTextView != null) {
                                                            i6 = R.id.tvRiwayatTitle;
                                                            if (((AppCompatTextView) C0540e2.n(inflate, R.id.tvRiwayatTitle)) != null) {
                                                                i6 = R.id.tvRiwayatTitleCount;
                                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvRiwayatTitleCount);
                                                                if (appCompatTextView2 != null) {
                                                                    i6 = R.id.tvStatusCutiFilter;
                                                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvStatusCutiFilter);
                                                                    if (appCompatTextView3 != null) {
                                                                        i6 = R.id.tvTanggalCutiFilter;
                                                                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvTanggalCutiFilter);
                                                                        if (appCompatTextView4 != null) {
                                                                            i6 = R.id.tvtitleNodata;
                                                                            TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvtitleNodata);
                                                                            if (textView2 != null) {
                                                                                i6 = R.id.tvtitleRiwayatCuti;
                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvtitleRiwayatCuti)) != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                    this.f17765C = new C0997m(constraintLayout, appCompatImageView, appCompatImageView2, linearLayoutCompat, progressBar, recyclerView, searchView, linearLayout, textView, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, textView2);
                                                                                    setContentView((View) constraintLayout);
                                                                                    try {
                                                                                        if (C1393f.v(this)) {
                                                                                            t().t(C1393f.m(this));
                                                                                            t().s(new HashMap());
                                                                                            u();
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void onDestroy() {
        super.onDestroy();
        t().s(new HashMap());
    }

    @L8.j
    public final void onItemDetailCuti(p pVar) {
        k.f(pVar, "event");
        Intent intent = new Intent(this, DetailCutiActivity.class);
        intent.putExtra("CutiID", String.valueOf(pVar.f23785a));
        startActivity(intent);
    }

    public final void onStart() {
        super.onStart();
        L8.d.b().i(this);
    }

    public final void onStop() {
        super.onStop();
        L8.d.b().k(this);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @L8.j
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onTerapkanFiltersHandler(C6.a r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = "event"
            r2 = r17
            kotlin.jvm.internal.k.f(r2, r1)
            y1.e r1 = U8.a.f5785a
            S4.n r2 = new S4.n
            r2.<init>()
            M5.b r3 = r16.t()
            java.util.HashMap r3 = r3.f()
            r2.f(r3)
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r1.getClass()
            y1.C1868e.j(r3)
            java.util.ArrayList r1 = r0.f17767E
            r1.clear()
            A6.d r1 = r16.r()
            I7.s r3 = I7.s.f2836a
            r1.k(r3)
            java.lang.Object r1 = r1.f137f
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.clear()
            r0.f17768F = r2
            M5.b r1 = r16.t()
            java.util.HashMap r1 = r1.f()
            boolean r1 = r1.isEmpty()
            r3 = 0
            r4 = 2131821224(0x7f1102a8, float:1.9275185E38)
            r5 = 2131821222(0x7f1102a6, float:1.9275181E38)
            r6 = 2131821220(0x7f1102a4, float:1.9275177E38)
            java.lang.String r7 = ""
            r8 = 1
            r9 = 2131034167(0x7f050037, float:1.7678844E38)
            r10 = 2131165357(0x7f0700ad, float:1.7944929E38)
            java.lang.String r11 = "binding"
            if (r1 == 0) goto L_0x016f
            M5.b r1 = r16.t()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.s(r2)
            r0.f17769G = r7
            r0.f17770H = r3
            r0.f17771I = r8
            v6.o r1 = r16.s()
            M5.b r2 = r16.t()
            id.masook.masookpersonal.data.remote.models.Organisasi r2 = r2.h()
            if (r2 == 0) goto L_0x0083
            java.lang.String r2 = r2.getOrganisasiKode()
            goto L_0x0084
        L_0x0083:
            r2 = r3
        L_0x0084:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            M5.b r7 = r16.t()
            java.util.HashMap r7 = r7.f()
            int r8 = r0.f17771I
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r1.g(r2, r7, r8)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x016b
            android.view.View r1 = r1.f16645c
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            r2 = 8
            r1.setVisibility(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x0167
            android.content.Context r2 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r2 = K.e.e(r2, r10)
            android.view.View r1 = r1.f16651i
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r1.setBackgroundDrawable(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x0163
            android.content.Context r2 = r16.getApplicationContext()
            int r2 = K.e.c(r2, r9)
            android.view.View r1 = r1.f16651i
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r1.setTextColor(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x015f
            android.view.View r1 = r1.f16651i
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            java.lang.String r2 = r0.getString(r6)
            r1.setText(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x015b
            android.content.Context r2 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r2 = K.e.e(r2, r10)
            android.view.View r1 = r1.f16652k
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r1.setBackgroundDrawable(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x0157
            android.content.Context r2 = r16.getApplicationContext()
            int r2 = K.e.c(r2, r9)
            android.view.View r1 = r1.f16652k
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r1.setTextColor(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x0153
            android.view.View r1 = r1.f16652k
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            java.lang.String r2 = r0.getString(r5)
            r1.setText(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x014f
            android.content.Context r2 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r2 = K.e.e(r2, r10)
            java.lang.Object r1 = r1.f16653l
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r1.setBackgroundDrawable(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x014b
            android.content.Context r2 = r16.getApplicationContext()
            int r2 = K.e.c(r2, r9)
            java.lang.Object r1 = r1.f16653l
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r1.setTextColor(r2)
            g6.m r1 = r0.f17765C
            if (r1 == 0) goto L_0x0147
            java.lang.Object r1 = r1.f16653l
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            java.lang.String r2 = r0.getString(r4)
            r1.setText(r2)
            goto L_0x048a
        L_0x0147:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x014b:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x014f:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0153:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0157:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x015b:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x015f:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0163:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0167:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x016b:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x016f:
            M5.b r1 = r16.t()
            java.util.HashMap r1 = r1.f()
            java.lang.String r12 = "tgl_awal"
            boolean r1 = r1.containsKey(r12)
            java.lang.String r13 = "tgl_akhir"
            if (r1 != 0) goto L_0x0192
            M5.b r1 = r16.t()
            java.util.HashMap r1 = r1.f()
            boolean r1 = r1.containsKey(r13)
            if (r1 == 0) goto L_0x0190
            goto L_0x0192
        L_0x0190:
            r1 = r3
            goto L_0x01b7
        L_0x0192:
            F6.f r1 = new F6.f
            M5.b r14 = r16.t()
            java.util.HashMap r14 = r14.f()
            java.lang.Object r14 = r14.get(r12)
            java.lang.String r14 = java.lang.String.valueOf(r14)
            M5.b r15 = r16.t()
            java.util.HashMap r15 = r15.f()
            java.lang.Object r15 = r15.get(r13)
            java.lang.String r15 = java.lang.String.valueOf(r15)
            r1.<init>(r14, r15)
        L_0x01b7:
            r0.f17770H = r1
            M5.b r1 = r16.t()
            java.util.HashMap r1 = r1.f()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x01c9:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L_0x0460
            java.lang.Object r14 = r1.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r15 = r14.getKey()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r14 = r14.getValue()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r4 = "cuti_kategori_id"
            boolean r4 = d8.l.D(r15, r4, r2)
            if (r4 == 0) goto L_0x01ee
            int r4 = r0.f17768F
            int r4 = r4 + r8
            r0.f17768F = r4
        L_0x01ee:
            java.lang.String r4 = "k_status"
            boolean r4 = d8.l.D(r15, r4, r2)
            if (r4 == 0) goto L_0x024b
            int r4 = r14.hashCode()
            switch(r4) {
                case 52: goto L_0x0237;
                case 53: goto L_0x0224;
                case 54: goto L_0x0211;
                case 55: goto L_0x01fd;
                case 56: goto L_0x01fe;
                default: goto L_0x01fd;
            }
        L_0x01fd:
            goto L_0x023f
        L_0x01fe:
            java.lang.String r4 = "8"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x0207
            goto L_0x023f
        L_0x0207:
            r4 = 2131821215(0x7f11029f, float:1.9275167E38)
            java.lang.String r4 = r0.getString(r4)
            r0.f17769G = r4
            goto L_0x024b
        L_0x0211:
            java.lang.String r4 = "6"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x021a
            goto L_0x023f
        L_0x021a:
            r4 = 2131821217(0x7f1102a1, float:1.927517E38)
            java.lang.String r4 = r0.getString(r4)
            r0.f17769G = r4
            goto L_0x024b
        L_0x0224:
            java.lang.String r4 = "5"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x022d
            goto L_0x023f
        L_0x022d:
            r4 = 2131821216(0x7f1102a0, float:1.9275169E38)
            java.lang.String r4 = r0.getString(r4)
            r0.f17769G = r4
            goto L_0x024b
        L_0x0237:
            java.lang.String r4 = "4"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L_0x0242
        L_0x023f:
            r0.f17769G = r7
            goto L_0x024b
        L_0x0242:
            r4 = 2131821214(0x7f11029e, float:1.9275165E38)
            java.lang.String r4 = r0.getString(r4)
            r0.f17769G = r4
        L_0x024b:
            int r4 = r0.f17768F
            if (r4 > 0) goto L_0x0261
            java.lang.String r4 = r0.f17769G
            boolean r4 = d8.l.N(r4)
            if (r4 == 0) goto L_0x0261
            F6.f r4 = r0.f17770H
            if (r4 == 0) goto L_0x025c
            goto L_0x0261
        L_0x025c:
            r4 = 2131821224(0x7f1102a8, float:1.9275185E38)
            goto L_0x0434
        L_0x0261:
            g6.m r4 = r0.f17765C
            if (r4 == 0) goto L_0x045c
            android.view.View r4 = r4.f16645c
            androidx.appcompat.widget.AppCompatImageView r4 = (androidx.appcompat.widget.AppCompatImageView) r4
            r4.setVisibility(r2)
            int r4 = r0.f17768F
            r14 = 2131034185(0x7f050049, float:1.767888E38)
            r15 = 2131165405(0x7f0700dd, float:1.7945026E38)
            if (r4 <= 0) goto L_0x02c7
            g6.m r4 = r0.f17765C
            if (r4 == 0) goto L_0x02c3
            android.content.Context r2 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r2 = K.e.e(r2, r15)
            android.view.View r4 = r4.f16651i
            androidx.appcompat.widget.AppCompatTextView r4 = (androidx.appcompat.widget.AppCompatTextView) r4
            r4.setBackgroundDrawable(r2)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x02bf
            android.content.Context r4 = r16.getApplicationContext()
            int r4 = K.e.c(r4, r14)
            android.view.View r2 = r2.f16651i
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setTextColor(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x02bb
            int r4 = r0.f17768F
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r4)
            java.lang.String r4 = " Jenis Cuti"
            r8.append(r4)
            java.lang.String r4 = r8.toString()
            android.view.View r2 = r2.f16651i
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setText(r4)
            goto L_0x02fc
        L_0x02bb:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x02bf:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x02c3:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x02c7:
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0458
            android.content.Context r4 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r4 = K.e.e(r4, r10)
            android.view.View r2 = r2.f16651i
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setBackgroundDrawable(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0454
            android.content.Context r4 = r16.getApplicationContext()
            int r4 = K.e.c(r4, r9)
            android.view.View r2 = r2.f16651i
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setTextColor(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0450
            android.view.View r2 = r2.f16651i
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            java.lang.String r4 = r0.getString(r6)
            r2.setText(r4)
        L_0x02fc:
            java.lang.String r2 = r0.f17769G
            boolean r2 = d8.l.N(r2)
            if (r2 != 0) goto L_0x0344
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0340
            android.content.Context r4 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r4 = K.e.e(r4, r15)
            android.view.View r2 = r2.f16652k
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setBackgroundDrawable(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x033c
            android.content.Context r4 = r16.getApplicationContext()
            int r4 = K.e.c(r4, r14)
            android.view.View r2 = r2.f16652k
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setTextColor(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0338
            android.view.View r2 = r2.f16652k
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            java.lang.String r4 = r0.f17769G
            r2.setText(r4)
            goto L_0x0379
        L_0x0338:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x033c:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0340:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0344:
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x044c
            android.content.Context r4 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r4 = K.e.e(r4, r10)
            android.view.View r2 = r2.f16652k
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setBackgroundDrawable(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0448
            android.content.Context r4 = r16.getApplicationContext()
            int r4 = K.e.c(r4, r9)
            android.view.View r2 = r2.f16652k
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setTextColor(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0444
            android.view.View r2 = r2.f16652k
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            java.lang.String r4 = r0.getString(r5)
            r2.setText(r4)
        L_0x0379:
            F6.f r2 = r0.f17770H
            if (r2 == 0) goto L_0x03fc
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x03f8
            android.content.Context r4 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r4 = K.e.e(r4, r15)
            java.lang.Object r2 = r2.f16653l
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setBackgroundDrawable(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x03f4
            android.content.Context r4 = r16.getApplicationContext()
            int r4 = K.e.c(r4, r14)
            java.lang.Object r2 = r2.f16653l
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setTextColor(r4)
            M5.b r2 = r16.t()
            java.util.HashMap r2 = r2.f()
            java.lang.Object r2 = r2.get(r12)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L_0x03b8
            org.joda.time.DateTime r2 = f2.C0923a.a(r2)
            goto L_0x03b9
        L_0x03b8:
            r2 = r3
        L_0x03b9:
            kotlin.jvm.internal.k.c(r2)
            java.lang.String r2 = W6.e.r(r2)
            M5.b r4 = r16.t()
            java.util.HashMap r4 = r4.f()
            java.lang.Object r4 = r4.get(r13)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x03d5
            org.joda.time.DateTime r4 = f2.C0923a.a(r4)
            goto L_0x03d6
        L_0x03d5:
            r4 = r3
        L_0x03d6:
            kotlin.jvm.internal.k.c(r4)
            java.lang.String r4 = W6.e.r(r4)
            g6.m r8 = r0.f17765C
            if (r8 == 0) goto L_0x03f0
            java.lang.String r14 = " - "
            java.lang.String r2 = kotlin.jvm.internal.j.g(r2, r14, r4)
            java.lang.Object r4 = r8.f16653l
            androidx.appcompat.widget.AppCompatTextView r4 = (androidx.appcompat.widget.AppCompatTextView) r4
            r4.setText(r2)
            goto L_0x025c
        L_0x03f0:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x03f4:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x03f8:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x03fc:
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0440
            android.content.Context r4 = r16.getApplicationContext()
            android.graphics.drawable.Drawable r4 = K.e.e(r4, r10)
            java.lang.Object r2 = r2.f16653l
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setBackgroundDrawable(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x043c
            android.content.Context r4 = r16.getApplicationContext()
            int r4 = K.e.c(r4, r9)
            java.lang.Object r2 = r2.f16653l
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r2.setTextColor(r4)
            g6.m r2 = r0.f17765C
            if (r2 == 0) goto L_0x0438
            java.lang.Object r2 = r2.f16653l
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
            r4 = 2131821224(0x7f1102a8, float:1.9275185E38)
            java.lang.String r8 = r0.getString(r4)
            r2.setText(r8)
        L_0x0434:
            r2 = 0
            r8 = 1
            goto L_0x01c9
        L_0x0438:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x043c:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0440:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0444:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0448:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x044c:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0450:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0454:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0458:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x045c:
            kotlin.jvm.internal.k.m(r11)
            throw r3
        L_0x0460:
            r1 = 1
            r0.f17771I = r1
            v6.o r1 = r16.s()
            M5.b r2 = r16.t()
            id.masook.masookpersonal.data.remote.models.Organisasi r2 = r2.h()
            if (r2 == 0) goto L_0x0475
            java.lang.String r3 = r2.getOrganisasiKode()
        L_0x0475:
            java.lang.String r2 = java.lang.String.valueOf(r3)
            M5.b r3 = r16.t()
            java.util.HashMap r3 = r3.f()
            int r4 = r0.f17771I
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r1.g(r2, r3, r4)
        L_0x048a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity.onTerapkanFiltersHandler(C6.a):void");
    }

    public final d r() {
        d dVar = this.f17766D;
        if (dVar != null) {
            return dVar;
        }
        k.m("cutiAdapter");
        throw null;
    }

    public final o s() {
        return (o) this.f17774L.getValue();
    }

    public final b t() {
        b bVar = this.f17764B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void u() {
        String str;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        C0997m mVar = this.f17765C;
        if (mVar != null) {
            ((RecyclerView) mVar.f16648f).setLayoutManager(linearLayoutManager);
            C0997m mVar2 = this.f17765C;
            if (mVar2 != null) {
                ((RecyclerView) mVar2.f16648f).setAdapter(r());
                s().f23764d.d(this, new i(new c(this, 0), 1));
                s().f23765e.d(this, new i(new c(this, 1), 1));
                C0997m mVar3 = this.f17765C;
                if (mVar3 != null) {
                    ((SearchView) mVar3.f16649g).setOnQueryTextListener(new C1868e(this, 1));
                    C0997m mVar4 = this.f17765C;
                    if (mVar4 != null) {
                        ((AppCompatImageView) mVar4.f16643a).setOnClickListener(new B6.d(this, 0));
                        C0997m mVar5 = this.f17765C;
                        if (mVar5 != null) {
                            ((RecyclerView) mVar5.f16648f).j(new h(this, 1));
                            C0997m mVar6 = this.f17765C;
                            if (mVar6 != null) {
                                ((AppCompatTextView) mVar6.f16651i).setOnClickListener(new B6.d(this, 1));
                                C0997m mVar7 = this.f17765C;
                                if (mVar7 != null) {
                                    ((AppCompatTextView) mVar7.f16652k).setOnClickListener(new B6.d(this, 2));
                                    C0997m mVar8 = this.f17765C;
                                    if (mVar8 != null) {
                                        ((AppCompatTextView) mVar8.f16653l).setOnClickListener(new B6.d(this, 3));
                                        C0997m mVar9 = this.f17765C;
                                        if (mVar9 != null) {
                                            ((AppCompatImageView) mVar9.f16645c).setOnClickListener(new B6.d(this, 4));
                                            o s3 = s();
                                            Organisasi h5 = t().h();
                                            if (h5 != null) {
                                                str = h5.getOrganisasiKode();
                                            } else {
                                                str = null;
                                            }
                                            s3.g(String.valueOf(str), new HashMap(), (String) null);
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
        k.m("binding");
        throw null;
    }
}
