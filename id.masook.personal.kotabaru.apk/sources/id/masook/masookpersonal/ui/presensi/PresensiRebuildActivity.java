package id.masook.masookpersonal.ui.presensi;

import A6.i;
import H7.g;
import H7.j;
import I6.t;
import I6.y;
import I7.s;
import L5.h;
import M5.b;
import M6.c;
import M6.e;
import R6.d;
import R6.f;
import a.C0252a;
import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stetho.websocket.CloseCodes;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import f8.C0965v;
import f8.C0966w;
import g6.C1002s;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.TipePresensi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1463p;
import n6.C1465r;
import n6.z;
import org.joda.time.DateTime;
import org.joda.time.LocalDateTime;
import org.joda.time.base.BaseDateTime;
import org.joda.time.format.a;

public final class PresensiRebuildActivity extends DaggerAppCompatActivity implements d {

    /* renamed from: Z  reason: collision with root package name */
    public static final /* synthetic */ int f17826Z = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17827B;

    /* renamed from: C  reason: collision with root package name */
    public C1002s f17828C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17829D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17830E = new j(new e(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public final j f17831F = new j(new e(this, 1));

    /* renamed from: G  reason: collision with root package name */
    public final j f17832G = new j(new e(this, 2));

    /* renamed from: H  reason: collision with root package name */
    public W6.d f17833H;

    /* renamed from: I  reason: collision with root package name */
    public Dialog f17834I;

    /* renamed from: J  reason: collision with root package name */
    public Dialog f17835J;

    /* renamed from: K  reason: collision with root package name */
    public List f17836K = s.f2836a;

    /* renamed from: L  reason: collision with root package name */
    public boolean f17837L;

    /* renamed from: M  reason: collision with root package name */
    public long f17838M;

    /* renamed from: N  reason: collision with root package name */
    public double f17839N;

    /* renamed from: O  reason: collision with root package name */
    public h f17840O;

    /* renamed from: P  reason: collision with root package name */
    public int f17841P = 3;
    public String Q = "";

    /* renamed from: R  reason: collision with root package name */
    public String f17842R;

    /* renamed from: S  reason: collision with root package name */
    public String f17843S = "metodePresensiBiometrik";

    /* renamed from: T  reason: collision with root package name */
    public ArrayList f17844T = new ArrayList();

    /* renamed from: U  reason: collision with root package name */
    public final Timer f17845U = new Timer();

    /* renamed from: V  reason: collision with root package name */
    public final Handler f17846V = new Handler(Looper.getMainLooper());

    /* renamed from: W  reason: collision with root package name */
    public final c f17847W = new c();

    /* renamed from: X  reason: collision with root package name */
    public Timer f17848X;

    /* renamed from: Y  reason: collision with root package name */
    public int f17849Y = 2;

    public final void A(String str) {
        String str2;
        Integer num;
        String str3;
        Konfigurasi konfigurasi;
        w().f20942w.d(this, new i(new M6.d(this, 7), 7));
        w().x.d(this, new i(new M6.d(this, 8), 7));
        w().f20943y.d(this, new i(new M6.d(this, 9), 7));
        w().f20944z.d(this, new i(new M6.d(this, 10), 7));
        String g5 = new DateTime().g("yyyy-MM-dd HH:mm:ss");
        User i6 = x().i();
        if (i6 == null || (konfigurasi = i6.getKonfigurasi()) == null || (str2 = konfigurasi.getTimezone()) == null) {
            str2 = "Asia/Jakarta";
        }
        String g9 = new BaseDateTime((Object) W6.e.d(g5, str2)).g("yyyy-MM-dd HH:mm:ss");
        HashMap hashMap = new HashMap();
        User i9 = x().i();
        if (i9 != null) {
            num = i9.getUserId();
        } else {
            num = null;
        }
        hashMap.put("user_id", String.valueOf(num));
        hashMap.put("waktu_scan", g9);
        hashMap.put("latitude", String.valueOf(t().f6268a));
        hashMap.put("longitude", String.valueOf(t().f6269b));
        hashMap.put("nama_perangkat", Build.MANUFACTURER + "-" + Build.MODEL);
        hashMap.put("percobaan_ke", String.valueOf(x().p()));
        hashMap.put("kode", str);
        C1465r w7 = w();
        Organisasi h5 = x().h();
        if (h5 != null) {
            str3 = h5.getOrganisasiKode();
        } else {
            str3 = null;
        }
        String valueOf = String.valueOf(str3);
        w7.getClass();
        C0966w.q(Q.g(w7), (L7.i) null, (C0965v) null, new C1463p(w7, valueOf, hashMap, (L7.d) null), 3);
        try {
            M6.h hVar = new M6.h(this, 0);
            Timer timer = new Timer(false);
            this.f17848X = timer;
            timer.schedule(hVar, 0, 1000);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void B() {
        if (t().f6268a == 0.0d && t().f6269b == 0.0d) {
            if (this.f17841P % 3 == 0) {
                t().b(this);
            }
            this.f17841P++;
            return;
        }
        f fVar = new f(this.f17836K, this, x(), s(), u());
        C1002s sVar = this.f17828C;
        if (sVar != null) {
            sVar.j.setAdapter(fVar);
            C1002s sVar2 = this.f17828C;
            if (sVar2 != null) {
                sVar2.f16731i.setVisibility(4);
            } else {
                k.m("binding");
                throw null;
            }
        } else {
            k.m("binding");
            throw null;
        }
    }

    public final void c(h hVar) {
        Boolean bool;
        double d9;
        Konfigurasi konfigurasi;
        h hVar2 = hVar;
        k.f(hVar2, "lokasi");
        try {
            String d10 = a.a("yyyy-MM-dd HH:mm:ss").d(new LocalDateTime());
            boolean z9 = this.f17837L;
            Long l5 = hVar2.f3776b;
            if (z9) {
                User i6 = x().i();
                if (i6 == null || (konfigurasi = i6.getKonfigurasi()) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(konfigurasi.isRadius());
                }
                if (bool != null) {
                    User i9 = x().i();
                    Class<ScanAbsenUserActivity> cls = ScanAbsenUserActivity.class;
                    Class<Presensi2DActivity> cls2 = Presensi2DActivity.class;
                    if (i9 != null) {
                        Konfigurasi konfigurasi2 = i9.getKonfigurasi();
                        if (konfigurasi2 != null && konfigurasi2.isRadius()) {
                            String str = hVar2.f3780f;
                            if (str != null) {
                                d9 = Double.parseDouble(str);
                            } else {
                                d9 = 50.0d;
                            }
                            this.f17839N = d9;
                            String str2 = hVar2.f3781g;
                            k.c(str2);
                            double parseDouble = Double.parseDouble(str2);
                            String str3 = hVar2.f3782h;
                            k.c(str3);
                            double parseDouble2 = Double.parseDouble(str3);
                            double d11 = t().f6268a;
                            String str4 = "0";
                            double d12 = t().f6269b;
                            Class<ScanAbsenUserActivity> cls3 = cls;
                            Class<Presensi2DActivity> cls4 = cls2;
                            if (!C0252a.B(parseDouble, parseDouble2, d11, d12, this.f17839N, x())) {
                                W6.a.s(this, new R6.j());
                                return;
                            } else if (getIntent().hasExtra("fromHistoryAktivitas")) {
                                String str5 = str4;
                                W6.a.s(this, A1.s(String.valueOf(l5), str5, str5, str5, (String) null));
                                return;
                            } else {
                                b x = x();
                                String str6 = hVar2.f3777c;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                x.q(new N5.b("wfo", str6, true));
                                x().k();
                                this.Q = String.valueOf(l5);
                                User i10 = x().i();
                                if (i10 != null) {
                                    if (i10.is2dVerified()) {
                                        V3.b.D(this, cls4, new g[]{new g("dariGagal3xScanSelect", "PresensiRebuildActivity"), new g("internetAvailability", Boolean.valueOf(this.f17837L)), new g("lokasiPresensiId", this.Q), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17842R), new g("waktuValidasiLokasi", d10)});
                                        return;
                                    }
                                }
                                V3.b.D(this, cls3, new g[]{new g("dariGagal3xScanSelect", "PresensiRebuildActivity"), new g("internetAvailability", Boolean.valueOf(this.f17837L)), new g("lokasiPresensiId", this.Q), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17842R), new g("waktuValidasiLokasi", d10)});
                                return;
                            }
                        }
                    }
                    Class<ScanAbsenUserActivity> cls5 = cls;
                    Class<Presensi2DActivity> cls6 = cls2;
                    this.Q = String.valueOf(l5);
                    User i11 = x().i();
                    if (i11 == null || !i11.is2dVerified()) {
                        V3.b.D(this, cls5, new g[]{new g("internetAvailability", Boolean.valueOf(this.f17837L)), new g("lokasiPresensiId", this.Q), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17842R), new g("waktuValidasiLokasi", d10)});
                        return;
                    }
                    V3.b.D(this, cls6, new g[]{new g("internetAvailability", Boolean.valueOf(this.f17837L)), new g("lokasiPresensiId", this.Q), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17842R), new g("waktuValidasiLokasi", d10)});
                    return;
                }
                return;
            }
            V3.b.D(this, ManualAbsensiActivity.class, new g[]{new g("lokasiId", String.valueOf(l5)), new g("latitude", Double.valueOf(t().f6268a)), new g("longitude", Double.valueOf(t().f6269b)), new g("internetAvailability", Boolean.valueOf(this.f17837L)), new g("tipePresensiTerpilih", this.f17842R), new g("waktuValidasiLokasi", d10)});
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_presensi_rebuild, (ViewGroup) null, false);
        int i6 = R.id.btnLanjutPresensi;
        CircularProgressButton circularProgressButton = (CircularProgressButton) C0540e2.n(inflate, R.id.btnLanjutPresensi);
        if (circularProgressButton != null) {
            i6 = R.id.clContainerAbsenWfh;
            ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerAbsenWfh);
            if (constraintLayout != null) {
                i6 = R.id.clContainerAbsenWfo;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerAbsenWfo);
                if (constraintLayout2 != null) {
                    i6 = R.id.clContainerBody;
                    if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainerBody)) != null) {
                        i6 = R.id.clContainerBodyPresensi;
                        if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainerBodyPresensi)) != null) {
                            i6 = R.id.clContainerHeader;
                            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainerHeader)) != null) {
                                i6 = R.id.clContainerHeaderPresensi;
                                if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainerHeaderPresensi)) != null) {
                                    i6 = R.id.clContainerItemPresensi;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerItemPresensi);
                                    if (constraintLayout3 != null) {
                                        i6 = R.id.clContainerLabel;
                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) C0540e2.n(inflate, R.id.clContainerLabel);
                                        if (constraintLayout4 != null) {
                                            i6 = R.id.clContainerSearch;
                                            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainerSearch)) != null) {
                                                i6 = R.id.imageView;
                                                if (((ImageView) C0540e2.n(inflate, R.id.imageView)) != null) {
                                                    i6 = R.id.imgBack;
                                                    ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgBack);
                                                    if (imageView != null) {
                                                        i6 = R.id.imgSearch;
                                                        if (((ImageView) C0540e2.n(inflate, R.id.imgSearch)) != null) {
                                                            i6 = R.id.imgTipePresensi;
                                                            ImageView imageView2 = (ImageView) C0540e2.n(inflate, R.id.imgTipePresensi);
                                                            if (imageView2 != null) {
                                                                i6 = R.id.imgWfh;
                                                                if (((ImageView) C0540e2.n(inflate, R.id.imgWfh)) != null) {
                                                                    i6 = R.id.ivIconAlertPilihLokasi;
                                                                    if (((ImageView) C0540e2.n(inflate, R.id.ivIconAlertPilihLokasi)) != null) {
                                                                        i6 = R.id.linearLayoutCompat;
                                                                        if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.linearLayoutCompat)) != null) {
                                                                            i6 = R.id.llContainerBodyPresensi;
                                                                            if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llContainerBodyPresensi)) != null) {
                                                                                i6 = R.id.llcContainerAkurasi;
                                                                                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) C0540e2.n(inflate, R.id.llcContainerAkurasi);
                                                                                if (linearLayoutCompat != null) {
                                                                                    i6 = R.id.pgGetLocationLoading;
                                                                                    ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pgGetLocationLoading);
                                                                                    if (progressBar != null) {
                                                                                        i6 = R.id.rvSelectLocation;
                                                                                        RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvSelectLocation);
                                                                                        if (recyclerView != null) {
                                                                                            i6 = R.id.svLocKantor;
                                                                                            EditText editText = (EditText) C0540e2.n(inflate, R.id.svLocKantor);
                                                                                            if (editText != null) {
                                                                                                i6 = R.id.tvDescNonWFo;
                                                                                                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDescNonWFo);
                                                                                                if (textView != null) {
                                                                                                    i6 = R.id.tvDescPresensi;
                                                                                                    AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvDescPresensi);
                                                                                                    if (appCompatTextView != null) {
                                                                                                        i6 = R.id.tvLabel;
                                                                                                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvLabel);
                                                                                                        if (textView2 != null) {
                                                                                                            i6 = R.id.tvNodataDescLokasi;
                                                                                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvNodataDescLokasi);
                                                                                                            if (appCompatTextView2 != null) {
                                                                                                                i6 = R.id.tvPilihKantor;
                                                                                                                if (((TextView) C0540e2.n(inflate, R.id.tvPilihKantor)) != null) {
                                                                                                                    i6 = R.id.tvPresensiTitle;
                                                                                                                    if (((TextView) C0540e2.n(inflate, R.id.tvPresensiTitle)) != null) {
                                                                                                                        i6 = R.id.tvTipePresensi;
                                                                                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvTipePresensi);
                                                                                                                        if (appCompatTextView3 != null) {
                                                                                                                            i6 = R.id.tvtitleWfh;
                                                                                                                            TextView textView3 = (TextView) C0540e2.n(inflate, R.id.tvtitleWfh);
                                                                                                                            if (textView3 != null) {
                                                                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) inflate;
                                                                                                                                this.f17828C = new C1002s(constraintLayout5, circularProgressButton, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, imageView, imageView2, linearLayoutCompat, progressBar, recyclerView, editText, textView, appCompatTextView, textView2, appCompatTextView2, appCompatTextView3, textView3);
                                                                                                                                setContentView((View) constraintLayout5);
                                                                                                                                try {
                                                                                                                                    if (C1393f.v(this)) {
                                                                                                                                        x().t(C1393f.m(this));
                                                                                                                                        this.f17837L = getIntent().getBooleanExtra("internetAvailability", false);
                                                                                                                                        y();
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void onDestroy() {
        super.onDestroy();
        Timer timer = this.f17848X;
        if (timer != null) {
            timer.cancel();
        }
        C1002s sVar = this.f17828C;
        if (sVar != null) {
            sVar.f16723a.dispose();
        } else {
            k.m("binding");
            throw null;
        }
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        if (aVar != null) {
            try {
                this.f17837L = aVar.f6559a;
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    @L8.j
    public final void onLocationEvent(M6.a aVar) {
        k.f(aVar, "event");
        this.f17840O = aVar.f4135a;
    }

    @L8.j
    public final void onLocationUpdatedEvent(M6.b bVar) {
        k.f(bVar, "event");
        B();
    }

    public final void onResume() {
        super.onResume();
        int a3 = K.e.a(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION");
        int a7 = K.e.a(getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION");
        if (a3 == 0 || a7 == 0) {
            B();
        }
    }

    public final void onStart() {
        super.onStart();
        L8.d.b().i(this);
    }

    public final void onStop() {
        super.onStop();
        L8.d.b().k(this);
    }

    @L8.j
    public final void onTipePresensiTerpilih(z zVar) {
        Konfigurasi konfigurasi;
        k.f(zVar, "event");
        TipePresensi tipePresensi = zVar.f20957a;
        String key = tipePresensi.getKey();
        this.f17842R = key;
        this.f17843S = zVar.f20958b;
        boolean z9 = false;
        if (!k.a(key, "wfo")) {
            C1002s sVar = this.f17828C;
            if (sVar != null) {
                sVar.f16725c.setVisibility(8);
                C1002s sVar2 = this.f17828C;
                if (sVar2 != null) {
                    sVar2.f16724b.setVisibility(0);
                    C1002s sVar3 = this.f17828C;
                    if (sVar3 != null) {
                        sVar3.f16730h.setVisibility(8);
                        if (k.a(this.f17842R, "wfh")) {
                            C1002s sVar4 = this.f17828C;
                            if (sVar4 != null) {
                                sVar4.f16738q.setText(getString(R.string.presensi_opsi_wfh));
                                C1002s sVar5 = this.f17828C;
                                if (sVar5 != null) {
                                    sVar5.f16733l.setText(getString(R.string.presensi_desc_opsi_wfh));
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        }
                        if (k.a(this.f17842R, "wfa")) {
                            C1002s sVar6 = this.f17828C;
                            if (sVar6 != null) {
                                sVar6.f16738q.setText(getString(R.string.presensi_opsi_wfa));
                                C1002s sVar7 = this.f17828C;
                                if (sVar7 != null) {
                                    sVar7.f16733l.setText(getString(R.string.presensi_desc_opsi_wfa));
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        }
                        if (k.a(this.f17842R, "dinas-luar")) {
                            C1002s sVar8 = this.f17828C;
                            if (sVar8 != null) {
                                sVar8.f16738q.setText(getString(R.string.presensi_opsi_dinas));
                                C1002s sVar9 = this.f17828C;
                                if (sVar9 != null) {
                                    sVar9.f16733l.setText(getString(R.string.presensi_desc_opsi_dinas));
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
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
            C1002s sVar10 = this.f17828C;
            if (sVar10 != null) {
                sVar10.f16724b.setVisibility(8);
                User i6 = x().i();
                if (!(i6 == null || (konfigurasi = i6.getKonfigurasi()) == null || !konfigurasi.isRadius())) {
                    C1002s sVar11 = this.f17828C;
                    if (sVar11 != null) {
                        sVar11.f16725c.setVisibility(0);
                        C1002s sVar12 = this.f17828C;
                        if (sVar12 != null) {
                            sVar12.f16730h.setVisibility(0);
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                z9 = true;
            } else {
                k.m("binding");
                throw null;
            }
        }
        C1002s sVar13 = this.f17828C;
        if (sVar13 != null) {
            sVar13.f16737p.setText(tipePresensi.getLabel());
            C1002s sVar14 = this.f17828C;
            if (sVar14 != null) {
                sVar14.f16734m.setText(tipePresensi.getDeskripsi());
                C1002s sVar15 = this.f17828C;
                if (sVar15 != null) {
                    ImageView imageView = sVar15.f16729g;
                    k.e(imageView, "imgTipePresensi");
                    W6.e.o(imageView, tipePresensi.getIcon());
                    b x = x();
                    String str = this.f17842R;
                    if (str == null) {
                        str = "";
                    }
                    x.q(new N5.b(str, "", z9));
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

    public final void r() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 23) {
            int a3 = K.e.a(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION");
            int a7 = K.e.a(getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION");
            if (a3 == 0 && a7 == 0) {
                B();
            } else if (a3 == -1 || a7 == -1) {
                Dialog dialog = this.f17835J;
                if (dialog != null) {
                    dialog.show();
                    Dialog dialog2 = this.f17835J;
                    if (dialog2 != null) {
                        Button button = (Button) dialog2.findViewById(R.id.btnOnGps);
                        Dialog dialog3 = this.f17835J;
                        if (dialog3 != null) {
                            button.setOnClickListener(new M6.f(this, 5));
                            ((ImageView) dialog3.findViewById(R.id.ivCloseGps)).setOnClickListener(new M6.f(this, 6));
                            return;
                        }
                        k.m("dialogGps");
                        throw null;
                    }
                    k.m("dialogGps");
                    throw null;
                }
                k.m("dialogGps");
                throw null;
            } else if (i6 >= 33) {
                ActivityCompat.s(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, CloseCodes.NORMAL_CLOSURE);
            } else {
                ActivityCompat.s(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, CloseCodes.NORMAL_CLOSURE);
            }
        }
    }

    public final long s() {
        double d9;
        try {
            for (h hVar : this.f17836K) {
                User i6 = x().i();
                k.c(i6);
                Konfigurasi konfigurasi = i6.getKonfigurasi();
                k.c(konfigurasi);
                if (konfigurasi.isRadius()) {
                    String str = hVar.f3780f;
                    if (str != null) {
                        k.c(str);
                        d9 = Double.parseDouble(str);
                    } else {
                        d9 = 50.0d;
                    }
                    this.f17839N = d9;
                    String str2 = hVar.f3781g;
                    k.c(str2);
                    double parseDouble = Double.parseDouble(str2);
                    String str3 = hVar.f3782h;
                    k.c(str3);
                    if (C0252a.B(parseDouble, Double.parseDouble(str3), t().f6268a, t().f6269b, this.f17839N, x())) {
                        Long l5 = hVar.f3776b;
                        k.c(l5);
                        this.f17838M = l5.longValue();
                    }
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        return this.f17838M;
    }

    public final W6.d t() {
        W6.d dVar = this.f17833H;
        if (dVar != null) {
            return dVar;
        }
        k.m("checkGPS");
        throw null;
    }

    public final ArrayList u() {
        ArrayList arrayList = new ArrayList();
        try {
            for (h hVar : this.f17836K) {
                Location location = new Location("Lokasi Organisasi");
                String str = hVar.f3781g;
                k.c(str);
                location.setLatitude(Double.parseDouble(str));
                String str2 = hVar.f3782h;
                k.c(str2);
                location.setLongitude(Double.parseDouble(str2));
                Location location2 = new Location("Koordinat Perangkat");
                location2.setLatitude(t().f6268a);
                location2.setLongitude(t().f6269b);
                arrayList.add(Integer.valueOf(android.support.v4.media.session.i.z((double) location.distanceTo(location2))));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        C1002s sVar = this.f17828C;
        if (sVar != null) {
            sVar.f16731i.setVisibility(4);
            return arrayList;
        }
        k.m("binding");
        throw null;
    }

    public final y v() {
        return (y) this.f17831F.getValue();
    }

    public final C1465r w() {
        return (C1465r) this.f17832G.getValue();
    }

    public final b x() {
        b bVar = this.f17827B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void y() {
        Konfigurasi konfigurasi;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer isAktif;
        String stringExtra;
        v().f();
        if (getIntent().hasExtra("tipePresensiTerpilih") && (stringExtra = getIntent().getStringExtra("tipePresensiTerpilih")) != null && !l.N(stringExtra)) {
            this.f17842R = getIntent().getStringExtra("tipePresensiTerpilih");
        }
        if (!W6.a.f(this)) {
            this.f17837L = false;
            String string = getString(R.string.noInternetServices);
            k.e(string, "getString(...)");
            W6.a.k(this, string);
            C1002s sVar = this.f17828C;
            if (sVar != null) {
                sVar.f16731i.setVisibility(4);
                C1002s sVar2 = this.f17828C;
                if (sVar2 != null) {
                    sVar2.j.setVisibility(0);
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                k.m("binding");
                throw null;
            }
        } else {
            this.f17837L = true;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        C1002s sVar3 = this.f17828C;
        if (sVar3 != null) {
            sVar3.j.setLayoutManager(linearLayoutManager);
            User i6 = x().i();
            if (i6 == null || !i6.getOpsiTipePresensi()) {
                x().q((N5.b) null);
                C1002s sVar4 = this.f17828C;
                if (sVar4 != null) {
                    sVar4.f16726d.setVisibility(4);
                } else {
                    k.m("binding");
                    throw null;
                }
            }
            if (!this.f17837L) {
                User i9 = x().i();
                if (i9 == null || (isAktif = i9.isAktif()) == null || isAktif.intValue() != 1) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setTitle("Peringatan!");
                    builder.setMessage("Akun Anda telah dinonaktifkan Admin. Silakan konfirmasi kepada Admin, jika Anda ingin presensi");
                    builder.setPositiveButton(17039370, new B5.a(new M6.d(this, 6), 0));
                    builder.setCancelable(false);
                    k.e(builder.show(), "show(...)");
                } else {
                    User i10 = x().i();
                    if (i10 == null || !i10.getPresensiBiometrik()) {
                        User i11 = x().i();
                        if (i11 != null && !i11.getPresensiBiometrik()) {
                            this.f17843S = "metodePresensiNonBiometrik";
                        }
                    } else {
                        this.f17843S = "metodePresensiSwafoto";
                    }
                }
            } else {
                User i12 = x().i();
                if (i12 == null || !i12.getPresensiBiometrik()) {
                    User i13 = x().i();
                    if (i13 != null && !i13.getPresensiBiometrik()) {
                        this.f17843S = "metodePresensiNonBiometrik";
                    }
                } else {
                    this.f17843S = "metodePresensiBiometrik";
                }
            }
            if (getIntent().hasExtra("fromHistoryAktivitas")) {
                C1002s sVar5 = this.f17828C;
                if (sVar5 != null) {
                    sVar5.f16737p.setText(getString(R.string.presensi_title_wfo));
                    C1002s sVar6 = this.f17828C;
                    if (sVar6 != null) {
                        sVar6.f16734m.setText(getString(R.string.presensi_desc_wfo));
                        C1002s sVar7 = this.f17828C;
                        if (sVar7 != null) {
                            sVar7.f16725c.setVisibility(0);
                            C1002s sVar8 = this.f17828C;
                            if (sVar8 != null) {
                                sVar8.f16724b.setVisibility(8);
                                C1002s sVar9 = this.f17828C;
                                if (sVar9 != null) {
                                    sVar9.f16730h.setVisibility(0);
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
            } else {
                N5.b c9 = x().c();
                if (c9 != null) {
                    str = c9.b();
                } else {
                    str = null;
                }
                if (str != null) {
                    N5.b c10 = x().c();
                    if (c10 != null) {
                        str2 = c10.b();
                    } else {
                        str2 = null;
                    }
                    if (!k.a(str2, "wfo")) {
                        C1002s sVar10 = this.f17828C;
                        if (sVar10 != null) {
                            sVar10.f16725c.setVisibility(8);
                            C1002s sVar11 = this.f17828C;
                            if (sVar11 != null) {
                                sVar11.f16724b.setVisibility(0);
                                C1002s sVar12 = this.f17828C;
                                if (sVar12 != null) {
                                    sVar12.f16730h.setVisibility(8);
                                    N5.b c11 = x().c();
                                    if (c11 != null) {
                                        str4 = c11.b();
                                    } else {
                                        str4 = null;
                                    }
                                    if (k.a(str4, "wfh")) {
                                        C1002s sVar13 = this.f17828C;
                                        if (sVar13 != null) {
                                            sVar13.f16737p.setText(getString(R.string.presensi_title_wfh));
                                            C1002s sVar14 = this.f17828C;
                                            if (sVar14 != null) {
                                                sVar14.f16734m.setText(getString(R.string.presensi_desc_wfh));
                                                C1002s sVar15 = this.f17828C;
                                                if (sVar15 != null) {
                                                    sVar15.f16738q.setText(getString(R.string.presensi_opsi_wfh));
                                                    C1002s sVar16 = this.f17828C;
                                                    if (sVar16 != null) {
                                                        sVar16.f16733l.setText(getString(R.string.presensi_desc_opsi_wfh));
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
                                    N5.b c12 = x().c();
                                    if (c12 != null) {
                                        str5 = c12.b();
                                    } else {
                                        str5 = null;
                                    }
                                    if (k.a(str5, "wfa")) {
                                        C1002s sVar17 = this.f17828C;
                                        if (sVar17 != null) {
                                            sVar17.f16737p.setText(getString(R.string.presensi_title_wfa));
                                            C1002s sVar18 = this.f17828C;
                                            if (sVar18 != null) {
                                                sVar18.f16734m.setText(getString(R.string.presensi_desc_wfa));
                                                C1002s sVar19 = this.f17828C;
                                                if (sVar19 != null) {
                                                    sVar19.f16738q.setText(getString(R.string.presensi_opsi_wfa));
                                                    C1002s sVar20 = this.f17828C;
                                                    if (sVar20 != null) {
                                                        sVar20.f16733l.setText(getString(R.string.presensi_desc_opsi_wfa));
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
                                    N5.b c13 = x().c();
                                    if (c13 != null) {
                                        str6 = c13.b();
                                    } else {
                                        str6 = null;
                                    }
                                    if (k.a(str6, "dinas-luar")) {
                                        C1002s sVar21 = this.f17828C;
                                        if (sVar21 != null) {
                                            sVar21.f16737p.setText(getString(R.string.presensi_title_dinas));
                                            C1002s sVar22 = this.f17828C;
                                            if (sVar22 != null) {
                                                sVar22.f16734m.setText(getString(R.string.presensi_desc_dinas));
                                                C1002s sVar23 = this.f17828C;
                                                if (sVar23 != null) {
                                                    sVar23.f16738q.setText(getString(R.string.presensi_opsi_dinas));
                                                    C1002s sVar24 = this.f17828C;
                                                    if (sVar24 != null) {
                                                        sVar24.f16733l.setText(getString(R.string.presensi_desc_opsi_dinas));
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
                        C1002s sVar25 = this.f17828C;
                        if (sVar25 != null) {
                            sVar25.f16737p.setText(getString(R.string.presensi_title_wfo));
                            C1002s sVar26 = this.f17828C;
                            if (sVar26 != null) {
                                sVar26.f16734m.setText(getString(R.string.presensi_desc_wfo));
                                C1002s sVar27 = this.f17828C;
                                if (sVar27 != null) {
                                    sVar27.f16725c.setVisibility(0);
                                    C1002s sVar28 = this.f17828C;
                                    if (sVar28 != null) {
                                        sVar28.f16724b.setVisibility(8);
                                        C1002s sVar29 = this.f17828C;
                                        if (sVar29 != null) {
                                            sVar29.f16730h.setVisibility(0);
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
                    N5.b c14 = x().c();
                    if (c14 != null) {
                        str3 = c14.b();
                    } else {
                        str3 = null;
                    }
                    this.f17842R = str3;
                } else {
                    C1002s sVar30 = this.f17828C;
                    if (sVar30 != null) {
                        sVar30.f16737p.setText(getString(R.string.presensi_title_wfo));
                        C1002s sVar31 = this.f17828C;
                        if (sVar31 != null) {
                            sVar31.f16734m.setText(getString(R.string.presensi_desc_wfo));
                            C1002s sVar32 = this.f17828C;
                            if (sVar32 != null) {
                                sVar32.f16725c.setVisibility(0);
                                C1002s sVar33 = this.f17828C;
                                if (sVar33 != null) {
                                    sVar33.f16724b.setVisibility(8);
                                    C1002s sVar34 = this.f17828C;
                                    if (sVar34 != null) {
                                        sVar34.f16730h.setVisibility(0);
                                        User i14 = x().i();
                                        if (i14 != null && i14.getOpsiTipePresensi()) {
                                            this.f17842R = "wfo";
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
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
            }
            v().f2788d.d(this, new i(new M6.d(this, 13), 7));
            v().f2796m.d(this, new i(new M6.d(this, 1), 7));
            v().f2795l.d(this, new i(new M6.d(this, 2), 7));
            v().f2797n.d(this, new i(new M6.d(this, 3), 7));
            j jVar = this.f17830E;
            ((R6.i) jVar.getValue()).f5085e.d(this, new i(new M6.d(this, 4), 7));
            v().j.d(this, new i(new M6.d(this, 5), 7));
            C1002s sVar35 = this.f17828C;
            if (sVar35 != null) {
                sVar35.f16723a.setOnClickListener(new N6.l(new Object(), new M6.d(this, 0), 2));
                C1002s sVar36 = this.f17828C;
                if (sVar36 != null) {
                    sVar36.f16726d.setOnClickListener(new M6.f(this, 0));
                    C1002s sVar37 = this.f17828C;
                    if (sVar37 != null) {
                        sVar37.f16728f.setOnClickListener(new M6.f(this, 1));
                        C1002s sVar38 = this.f17828C;
                        if (sVar38 != null) {
                            sVar38.f16730h.setOnClickListener(new M6.f(this, 2));
                            C1002s sVar39 = this.f17828C;
                            if (sVar39 != null) {
                                sVar39.f16732k.addTextChangedListener(new R6.b(new M6.d(this, 12), 1));
                                Dialog dialog = new Dialog(this);
                                this.f17834I = dialog;
                                dialog.requestWindowFeature(1);
                                Dialog dialog2 = this.f17834I;
                                if (dialog2 != null) {
                                    dialog2.setCancelable(false);
                                    Dialog dialog3 = this.f17834I;
                                    if (dialog3 != null) {
                                        dialog3.setContentView(R.layout.layout_loading_post);
                                        Dialog dialog4 = this.f17834I;
                                        if (dialog4 != null) {
                                            Window window = dialog4.getWindow();
                                            if (window != null) {
                                                window.setBackgroundDrawable(new ColorDrawable(0));
                                            }
                                            Dialog dialog5 = new Dialog(this);
                                            this.f17835J = dialog5;
                                            dialog5.requestWindowFeature(1);
                                            Dialog dialog6 = this.f17835J;
                                            if (dialog6 != null) {
                                                dialog6.setCancelable(true);
                                                Dialog dialog7 = this.f17835J;
                                                if (dialog7 != null) {
                                                    dialog7.setContentView(R.layout.dialog_gps_off);
                                                    Dialog dialog8 = this.f17835J;
                                                    if (dialog8 != null) {
                                                        Window window2 = dialog8.getWindow();
                                                        if (window2 != null) {
                                                            window2.setBackgroundDrawable(new ColorDrawable(0));
                                                        }
                                                        User i15 = x().i();
                                                        if (i15 == null || (konfigurasi = i15.getKonfigurasi()) == null || !konfigurasi.isRadius()) {
                                                            C1002s sVar40 = this.f17828C;
                                                            if (sVar40 != null) {
                                                                sVar40.f16725c.setVisibility(8);
                                                                C1002s sVar41 = this.f17828C;
                                                                if (sVar41 != null) {
                                                                    sVar41.f16730h.setVisibility(8);
                                                                } else {
                                                                    k.m("binding");
                                                                    throw null;
                                                                }
                                                            } else {
                                                                k.m("binding");
                                                                throw null;
                                                            }
                                                        } else {
                                                            r();
                                                            Object systemService = getSystemService("location");
                                                            k.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                                                            if (!((LocationManager) systemService).isProviderEnabled("gps")) {
                                                                Dialog dialog9 = this.f17835J;
                                                                if (dialog9 != null) {
                                                                    dialog9.show();
                                                                    Dialog dialog10 = this.f17835J;
                                                                    if (dialog10 != null) {
                                                                        Button button = (Button) dialog10.findViewById(R.id.btnOnGps);
                                                                        Dialog dialog11 = this.f17835J;
                                                                        if (dialog11 != null) {
                                                                            button.setOnClickListener(new M6.f(this, 3));
                                                                            ((ImageView) dialog11.findViewById(R.id.ivCloseGps)).setOnClickListener(new M6.f(this, 4));
                                                                        } else {
                                                                            k.m("dialogGps");
                                                                            throw null;
                                                                        }
                                                                    } else {
                                                                        k.m("dialogGps");
                                                                        throw null;
                                                                    }
                                                                } else {
                                                                    k.m("dialogGps");
                                                                    throw null;
                                                                }
                                                            }
                                                            R6.i iVar = (R6.i) jVar.getValue();
                                                            iVar.getClass();
                                                            C0966w.q(Q.g(iVar), (L7.i) null, (C0965v) null, new R6.g(iVar, (L7.d) null), 3);
                                                        }
                                                        y v9 = v();
                                                        v9.getClass();
                                                        C0966w.q(Q.g(v9), (L7.i) null, (C0965v) null, new t(v9, (L7.d) null), 3);
                                                        return;
                                                    }
                                                    k.m("dialogGps");
                                                    throw null;
                                                }
                                                k.m("dialogGps");
                                                throw null;
                                            }
                                            k.m("dialogGps");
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

    /* JADX WARNING: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z() {
        /*
            r30 = this;
            r0 = r30
            M5.b r7 = r30.x()
            L5.h r8 = r0.f17840O
            r9 = 1
            r10 = 0
            if (r8 == 0) goto L_0x001c
            java.lang.String r8 = r8.f3777c
            if (r8 == 0) goto L_0x001c
            N5.b r11 = new N5.b
            java.lang.String r12 = r0.f17842R
            if (r12 != 0) goto L_0x0018
            java.lang.String r12 = ""
        L_0x0018:
            r11.<init>(r12, r8, r9)
            goto L_0x001d
        L_0x001c:
            r11 = r10
        L_0x001d:
            r7.q(r11)
            org.joda.time.LocalDateTime r7 = new org.joda.time.LocalDateTime
            r7.<init>()
            java.lang.String r8 = "yyyy-MM-dd HH:mm:ss"
            Q8.a r8 = org.joda.time.format.a.a(r8)
            java.lang.String r7 = r8.d(r7)
            boolean r8 = r0.f17837L
            java.lang.String r11 = "waktuValidasiLokasi"
            java.lang.String r12 = "tipePresensiTerpilih"
            java.lang.String r13 = "internetAvailability"
            if (r8 == 0) goto L_0x0249
            M5.b r8 = r30.x()
            id.masook.masookpersonal.data.remote.models.User r8 = r8.i()
            if (r8 == 0) goto L_0x0052
            id.masook.masookpersonal.data.remote.models.Konfigurasi r8 = r8.getKonfigurasi()
            if (r8 == 0) goto L_0x0052
            boolean r8 = r8.isRadius()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L_0x0053
        L_0x0052:
            r8 = r10
        L_0x0053:
            if (r8 == 0) goto L_0x02ad
            M5.b r8 = r30.x()
            id.masook.masookpersonal.data.remote.models.User r8 = r8.i()
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity> r14 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.class
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity> r15 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.class
            java.lang.String r2 = "lokasiPresensi"
            java.lang.String r3 = "lokasiPresensiId"
            if (r8 == 0) goto L_0x01b4
            id.masook.masookpersonal.data.remote.models.Konfigurasi r8 = r8.getKonfigurasi()
            if (r8 == 0) goto L_0x01b4
            boolean r8 = r8.isRadius()
            if (r8 != r9) goto L_0x01b4
            L5.h r8 = r0.f17840O
            if (r8 == 0) goto L_0x007a
            java.lang.String r4 = r8.f3780f
            goto L_0x007b
        L_0x007a:
            r4 = r10
        L_0x007b:
            r16 = 0
            if (r4 == 0) goto L_0x008f
            if (r8 == 0) goto L_0x008c
            java.lang.String r4 = r8.f3780f
            if (r4 == 0) goto L_0x008c
            double r18 = java.lang.Double.parseDouble(r4)
        L_0x0089:
            r5 = r18
            goto L_0x0092
        L_0x008c:
            r5 = r16
            goto L_0x0092
        L_0x008f:
            r18 = 4632233691727265792(0x4049000000000000, double:50.0)
            goto L_0x0089
        L_0x0092:
            r0.f17839N = r5
            L5.h r5 = r0.f17840O
            if (r5 == 0) goto L_0x00a3
            java.lang.String r5 = r5.f3781g
            if (r5 == 0) goto L_0x00a3
            double r5 = java.lang.Double.parseDouble(r5)
            r18 = r5
            goto L_0x00a5
        L_0x00a3:
            r18 = r16
        L_0x00a5:
            L5.h r5 = r0.f17840O
            if (r5 == 0) goto L_0x00b1
            java.lang.String r5 = r5.f3782h
            if (r5 == 0) goto L_0x00b1
            double r16 = java.lang.Double.parseDouble(r5)
        L_0x00b1:
            r20 = r16
            W6.d r5 = r30.t()
            double r5 = r5.f6268a
            W6.d r4 = r30.t()
            r29 = r2
            double r1 = r4.f6269b
            double r8 = r0.f17839N
            M5.b r28 = r30.x()
            r22 = r5
            r24 = r1
            r26 = r8
            boolean r1 = a.C0252a.B(r18, r20, r22, r24, r26, r28)
            if (r1 == 0) goto L_0x01aa
            android.content.Intent r1 = r30.getIntent()
            java.lang.String r2 = "fromHistoryAktivitas"
            boolean r1 = r1.hasExtra(r2)
            if (r1 == 0) goto L_0x00f6
            L5.h r1 = r0.f17840O
            if (r1 == 0) goto L_0x00e6
            java.lang.Long r1 = r1.f3776b
            goto L_0x00e7
        L_0x00e6:
            r1 = r10
        L_0x00e7:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "0"
            N6.s r1 = com.google.android.gms.internal.measurement.A1.s(r1, r2, r2, r2, r10)
            W6.a.s(r0, r1)
            goto L_0x02ad
        L_0x00f6:
            M5.b r1 = r30.x()
            r1.k()
            L5.h r1 = r0.f17840O
            if (r1 == 0) goto L_0x0103
            java.lang.Long r10 = r1.f3776b
        L_0x0103:
            java.lang.String r1 = java.lang.String.valueOf(r10)
            r0.Q = r1
            M5.b r1 = r30.x()
            id.masook.masookpersonal.data.remote.models.User r1 = r1.i()
            java.lang.String r2 = "SelectLocActivity"
            java.lang.String r5 = "dariGagal3xScanSelect"
            if (r1 == 0) goto L_0x0164
            boolean r1 = r1.is2dVerified()
            r6 = 1
            if (r1 != r6) goto L_0x0164
            H7.g r1 = new H7.g
            r1.<init>(r5, r2)
            boolean r2 = r0.f17837L
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            H7.g r5 = new H7.g
            r5.<init>(r13, r2)
            java.lang.String r2 = r0.Q
            H7.g r6 = new H7.g
            r6.<init>(r3, r2)
            L5.h r2 = r0.f17840O
            H7.g r3 = new H7.g
            r9 = r29
            r3.<init>(r9, r2)
            java.lang.String r2 = r0.f17842R
            H7.g r8 = new H7.g
            r8.<init>(r12, r2)
            H7.g r2 = new H7.g
            r2.<init>(r11, r7)
            r7 = 6
            H7.g[] r7 = new H7.g[r7]
            r4 = 0
            r7[r4] = r1
            r1 = 1
            r7[r1] = r5
            r1 = 2
            r7[r1] = r6
            r1 = 3
            r7[r1] = r3
            r1 = 4
            r7[r1] = r8
            r1 = 5
            r7[r1] = r2
            V3.b.D(r0, r15, r7)
            goto L_0x02ad
        L_0x0164:
            r9 = r29
            H7.g r1 = new H7.g
            r1.<init>(r5, r2)
            boolean r2 = r0.f17837L
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            H7.g r5 = new H7.g
            r5.<init>(r13, r2)
            java.lang.String r2 = r0.Q
            H7.g r6 = new H7.g
            r6.<init>(r3, r2)
            L5.h r2 = r0.f17840O
            H7.g r3 = new H7.g
            r3.<init>(r9, r2)
            java.lang.String r2 = r0.f17842R
            H7.g r9 = new H7.g
            r9.<init>(r12, r2)
            H7.g r2 = new H7.g
            r2.<init>(r11, r7)
            r7 = 6
            H7.g[] r7 = new H7.g[r7]
            r8 = 0
            r7[r8] = r1
            r1 = 1
            r7[r1] = r5
            r1 = 2
            r7[r1] = r6
            r1 = 3
            r7[r1] = r3
            r1 = 4
            r7[r1] = r9
            r1 = 5
            r7[r1] = r2
            V3.b.D(r0, r14, r7)
            goto L_0x02ad
        L_0x01aa:
            R6.j r1 = new R6.j
            r1.<init>()
            W6.a.s(r0, r1)
            goto L_0x02ad
        L_0x01b4:
            r9 = r2
            L5.h r1 = r0.f17840O
            if (r1 == 0) goto L_0x01bb
            java.lang.Long r10 = r1.f3776b
        L_0x01bb:
            java.lang.String r1 = java.lang.String.valueOf(r10)
            r0.Q = r1
            M5.b r1 = r30.x()
            id.masook.masookpersonal.data.remote.models.User r1 = r1.i()
            if (r1 == 0) goto L_0x020e
            boolean r1 = r1.is2dVerified()
            r2 = 1
            if (r1 != r2) goto L_0x020e
            boolean r1 = r0.f17837L
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            H7.g r2 = new H7.g
            r2.<init>(r13, r1)
            java.lang.String r1 = r0.Q
            H7.g r5 = new H7.g
            r5.<init>(r3, r1)
            L5.h r1 = r0.f17840O
            H7.g r3 = new H7.g
            r3.<init>(r9, r1)
            java.lang.String r1 = r0.f17842R
            H7.g r6 = new H7.g
            r6.<init>(r12, r1)
            H7.g r1 = new H7.g
            r1.<init>(r11, r7)
            r7 = 5
            H7.g[] r7 = new H7.g[r7]
            r8 = 0
            r7[r8] = r2
            r2 = 1
            r7[r2] = r5
            r2 = 2
            r7[r2] = r3
            r2 = 3
            r7[r2] = r6
            r2 = 4
            r7[r2] = r1
            V3.b.D(r0, r15, r7)
            goto L_0x02ad
        L_0x020e:
            boolean r1 = r0.f17837L
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            H7.g r2 = new H7.g
            r2.<init>(r13, r1)
            java.lang.String r1 = r0.Q
            H7.g r5 = new H7.g
            r5.<init>(r3, r1)
            L5.h r1 = r0.f17840O
            H7.g r3 = new H7.g
            r3.<init>(r9, r1)
            java.lang.String r1 = r0.f17842R
            H7.g r6 = new H7.g
            r6.<init>(r12, r1)
            H7.g r1 = new H7.g
            r1.<init>(r11, r7)
            r7 = 5
            H7.g[] r7 = new H7.g[r7]
            r8 = 0
            r7[r8] = r2
            r2 = 1
            r7[r2] = r5
            r2 = 2
            r7[r2] = r3
            r2 = 3
            r7[r2] = r6
            r2 = 4
            r7[r2] = r1
            V3.b.D(r0, r14, r7)
            goto L_0x02ad
        L_0x0249:
            L5.h r1 = r0.f17840O
            if (r1 == 0) goto L_0x024f
            java.lang.Long r10 = r1.f3776b
        L_0x024f:
            java.lang.String r1 = java.lang.String.valueOf(r10)
            H7.g r2 = new H7.g
            java.lang.String r3 = "lokasiId"
            r2.<init>(r3, r1)
            W6.d r1 = r30.t()
            double r5 = r1.f6268a
            java.lang.Double r1 = java.lang.Double.valueOf(r5)
            H7.g r3 = new H7.g
            java.lang.String r5 = "latitude"
            r3.<init>(r5, r1)
            W6.d r1 = r30.t()
            double r5 = r1.f6269b
            java.lang.Double r1 = java.lang.Double.valueOf(r5)
            H7.g r5 = new H7.g
            java.lang.String r6 = "longitude"
            r5.<init>(r6, r1)
            boolean r1 = r0.f17837L
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            H7.g r6 = new H7.g
            r6.<init>(r13, r1)
            java.lang.String r1 = r0.f17842R
            H7.g r9 = new H7.g
            r9.<init>(r12, r1)
            H7.g r1 = new H7.g
            r1.<init>(r11, r7)
            r7 = 6
            H7.g[] r7 = new H7.g[r7]
            r8 = 0
            r7[r8] = r2
            r2 = 1
            r7[r2] = r3
            r2 = 2
            r7[r2] = r5
            r2 = 3
            r7[r2] = r6
            r2 = 4
            r7[r2] = r9
            r2 = 5
            r7[r2] = r1
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity> r1 = id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity.class
            V3.b.D(r0, r1, r7)
        L_0x02ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.z():void");
    }
}
