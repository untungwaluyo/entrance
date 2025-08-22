package id.masook.masookpersonal.ui.presensi.presensi3D;

import A6.i;
import B5.c;
import H6.e;
import H6.o;
import H7.j;
import L5.h;
import M5.b;
import N6.n;
import P6.f;
import P6.g;
import P6.l;
import W6.d;
import a.C0252a;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.Z;
import com.facetec.sdk.FaceTecSDK;
import com.google.android.gms.internal.measurement.A1;
import d0.C0829c;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C1003t;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import id.masook.masookpersonal.util.connection.ConnectionService;
import id.masook.masookpersonal.util.security.Security;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDateTime;
import org.joda.time.Minutes;
import org.joda.time.format.a;
import p6.C1596h;
import y1.C1868e;

public final class ScanAbsenUserActivity extends DaggerAppCompatActivity {

    /* renamed from: Y  reason: collision with root package name */
    public static final /* synthetic */ int f17875Y = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17876B;

    /* renamed from: C  reason: collision with root package name */
    public Z f17877C;

    /* renamed from: D  reason: collision with root package name */
    public final j f17878D = new j(new f(this, 0));

    /* renamed from: E  reason: collision with root package name */
    public final j f17879E = new j(new f(this, 1));

    /* renamed from: F  reason: collision with root package name */
    public d f17880F;

    /* renamed from: G  reason: collision with root package name */
    public final String f17881G = Security.f17954a.getFacetecLicenseKeyIdNative();

    /* renamed from: H  reason: collision with root package name */
    public boolean f17882H;

    /* renamed from: I  reason: collision with root package name */
    public Integer f17883I;

    /* renamed from: J  reason: collision with root package name */
    public String f17884J = "";

    /* renamed from: K  reason: collision with root package name */
    public String f17885K = "";

    /* renamed from: L  reason: collision with root package name */
    public String f17886L = "";

    /* renamed from: M  reason: collision with root package name */
    public TextView f17887M;

    /* renamed from: N  reason: collision with root package name */
    public h f17888N;

    /* renamed from: O  reason: collision with root package name */
    public L5.f f17889O;

    /* renamed from: P  reason: collision with root package name */
    public String f17890P;
    public String Q;

    /* renamed from: R  reason: collision with root package name */
    public String f17891R;

    /* renamed from: S  reason: collision with root package name */
    public String f17892S;

    /* renamed from: T  reason: collision with root package name */
    public String f17893T;

    /* renamed from: U  reason: collision with root package name */
    public List f17894U;

    /* renamed from: V  reason: collision with root package name */
    public d7.d f17895V;

    /* renamed from: W  reason: collision with root package name */
    public final String f17896W = "https://api.masook.id/";

    /* renamed from: X  reason: collision with root package name */
    public final o f17897X = new o(this, 1);

    public static final void r(ScanAbsenUserActivity scanAbsenUserActivity, String str) {
        Integer num;
        Long l5;
        Konfigurasi konfigurasi;
        String str2;
        double d9;
        String str3;
        String str4;
        String str5;
        ScanAbsenUserActivity scanAbsenUserActivity2 = scanAbsenUserActivity;
        try {
            if (C1393f.v(scanAbsenUserActivity)) {
                scanAbsenUserActivity.u().t(C1393f.m(scanAbsenUserActivity));
                String str6 = str;
                scanAbsenUserActivity2.f17885K = str6;
                HashMap hashMap = new HashMap();
                String str7 = scanAbsenUserActivity2.f17885K;
                if (str7 != null) {
                    str6 = str7;
                }
                hashMap.put("waktu_scan", str6);
                hashMap.put("tipe", String.valueOf(scanAbsenUserActivity2.f17891R));
                hashMap.put("label", String.valueOf(scanAbsenUserActivity2.f17890P));
                String str8 = scanAbsenUserActivity2.f17893T;
                if (str8 != null) {
                    if (str8.length() != 0) {
                        hashMap.put("kode", String.valueOf(scanAbsenUserActivity2.f17893T));
                    }
                }
                hashMap.put("latitude", String.valueOf(scanAbsenUserActivity.s().f6268a));
                hashMap.put("longitude", String.valueOf(scanAbsenUserActivity.s().f6269b));
                User i6 = scanAbsenUserActivity.u().i();
                String str9 = null;
                if (i6 != null) {
                    num = i6.getUserId();
                } else {
                    num = null;
                }
                hashMap.put("user_id", String.valueOf(num));
                L5.f fVar = scanAbsenUserActivity2.f17889O;
                if (fVar != null) {
                    l5 = fVar.f3743b;
                } else {
                    l5 = null;
                }
                hashMap.put("jadwal_detail_id", String.valueOf(l5));
                String str10 = "";
                if (scanAbsenUserActivity.s().f6268a != 0.0d) {
                    if (scanAbsenUserActivity.s().f6269b != 0.0d) {
                        String stringExtra = scanAbsenUserActivity.getIntent().getStringExtra("lokasiPresensiId");
                        if (stringExtra != null) {
                            str10 = stringExtra;
                        }
                    }
                }
                hashMap.put("lokasi_presensi_id", str10);
                hashMap.put("nama_perangkat", Build.MANUFACTURER + "-" + Build.MODEL);
                hashMap.put("percobaan_ke", String.valueOf(scanAbsenUserActivity.u().p()));
                User i9 = scanAbsenUserActivity.u().i();
                if (i9 == null || (konfigurasi = i9.getKonfigurasi()) == null || !konfigurasi.isRadius() || !String.valueOf(scanAbsenUserActivity2.f17893T).equals("wfo")) {
                    l t2 = scanAbsenUserActivity.t();
                    Organisasi h5 = scanAbsenUserActivity.u().h();
                    if (h5 != null) {
                        str9 = h5.getOrganisasiKode();
                    }
                    t2.h(String.valueOf(str9), hashMap);
                    return;
                }
                String str11 = scanAbsenUserActivity2.f17886L;
                if (str11 != null) {
                    if (!d8.l.N(str11)) {
                        if (Minutes.e(a.a("yyyy-MM-dd HH:mm:ss").a(scanAbsenUserActivity2.f17886L), new LocalDateTime()).c() <= 2) {
                            h hVar = scanAbsenUserActivity2.f17888N;
                            if (hVar != null) {
                                str2 = hVar.f3780f;
                            } else {
                                str2 = null;
                            }
                            if (str2 != null) {
                                if (hVar != null) {
                                    str5 = hVar.f3780f;
                                } else {
                                    str5 = null;
                                }
                                k.c(str5);
                                d9 = Double.parseDouble(str5);
                            } else {
                                d9 = 50.0d;
                            }
                            double d10 = d9;
                            h hVar2 = scanAbsenUserActivity2.f17888N;
                            if (hVar2 != null) {
                                str3 = hVar2.f3781g;
                            } else {
                                str3 = null;
                            }
                            k.c(str3);
                            double parseDouble = Double.parseDouble(str3);
                            h hVar3 = scanAbsenUserActivity2.f17888N;
                            if (hVar3 != null) {
                                str4 = hVar3.f3782h;
                            } else {
                                str4 = null;
                            }
                            k.c(str4);
                            if (C0252a.B(parseDouble, Double.parseDouble(str4), scanAbsenUserActivity.s().f6268a, scanAbsenUserActivity.s().f6269b, d10, scanAbsenUserActivity.u())) {
                                l t4 = scanAbsenUserActivity.t();
                                Organisasi h9 = scanAbsenUserActivity.u().h();
                                if (h9 != null) {
                                    str9 = h9.getOrganisasiKode();
                                }
                                t4.h(String.valueOf(str9), hashMap);
                                return;
                            }
                            String string = scanAbsenUserActivity2.getString(R.string.tidak_di_lokasi_presensi_lagi);
                            k.e(string, "getString(...)");
                            c cVar = new c(scanAbsenUserActivity2);
                            cVar.f415a.setMessage(string);
                            cVar.b(new g(scanAbsenUserActivity2, 0));
                            cVar.d();
                            cVar.e();
                            return;
                        }
                        String string2 = scanAbsenUserActivity2.getString(R.string.sesi_presensi_habis);
                        k.e(string2, "getString(...)");
                        c cVar2 = new c(scanAbsenUserActivity2);
                        cVar2.f415a.setMessage(string2);
                        cVar2.b(new g(scanAbsenUserActivity2, 2));
                        cVar2.d();
                        cVar2.e();
                        return;
                    }
                }
                String string3 = scanAbsenUserActivity2.getString(R.string.sesi_presensi_habis);
                k.e(string3, "getString(...)");
                c cVar3 = new c(scanAbsenUserActivity2);
                cVar3.f415a.setMessage(string3);
                cVar3.b(new g(scanAbsenUserActivity2, 1));
                cVar3.d();
                cVar3.e();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onActivityResult(int i6, int i9, Intent intent) {
        super.onActivityResult(i6, i9, intent);
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                if (i9 != -1) {
                    W6.a.g(this, "Ada kesalahan system, harap coba lagi");
                    C1868e eVar = U8.a.f5785a;
                    eVar.getClass();
                    C1868e.j("Result not OK: " + i9);
                    finish();
                }
                d7.d dVar = this.f17895V;
                if (dVar != null) {
                    dVar.a(intent, i9);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onCreate(Bundle bundle) {
        Integer num;
        String stringExtra;
        String stringExtra2;
        j jVar = this.f17879E;
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                u().o();
                DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
                setContentView((int) R.layout.activity_scan_absen_user);
                C1003t tVar = (C1003t) C0829c.a((ViewGroup) getWindow().getDecorView().findViewById(16908290), 0, R.layout.activity_scan_absen_user);
                TextView textView = (TextView) findViewById(R.id.infoText);
                k.f(textView, "<set-?>");
                this.f17887M = textView;
                this.f17888N = (h) getIntent().getParcelableExtra("lokasiPresensi");
                this.f17882H = getIntent().getBooleanExtra("internetAvailability", false);
                this.f17884J = getIntent().getStringExtra("lokasiPresensiId");
                if (getIntent().hasExtra("tipePresensiTerpilih") && (stringExtra2 = getIntent().getStringExtra("tipePresensiTerpilih")) != null) {
                    if (!d8.l.N(stringExtra2)) {
                        this.f17893T = getIntent().getStringExtra("tipePresensiTerpilih");
                    }
                }
                if (getIntent().hasExtra("waktuValidasiLokasi") && (stringExtra = getIntent().getStringExtra("waktuValidasiLokasi")) != null) {
                    if (!d8.l.N(stringExtra)) {
                        this.f17886L = getIntent().getStringExtra("waktuValidasiLokasi");
                    }
                }
                Object systemService = getSystemService("location");
                k.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                if (!((LocationManager) systemService).isProviderEnabled("gps")) {
                    String string = getString(R.string.gotoGPSSetting);
                    k.e(string, "getString(...)");
                    c cVar = new c(this);
                    cVar.f415a.setMessage(string);
                    String string2 = getString(R.string.oke);
                    k.e(string2, "getString(...)");
                    cVar.c(string2, new g(this, 8));
                    cVar.e();
                } else {
                    s().b(this);
                    String faceTecSDKStatus = FaceTecSDK.getStatus(this).toString();
                    k.e(faceTecSDKStatus, "toString(...)");
                    try {
                        if (C1393f.v(this)) {
                            u().t(C1393f.m(this));
                            U8.a.f5785a.getClass();
                            C1868e.g(new Object[0]);
                            runOnUiThread(new B5.d((Object) this, (Object) faceTecSDKStatus, 7));
                        }
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                    t().g();
                }
                startService(new Intent(this, ConnectionService.class));
                l t2 = t();
                User i6 = u().i();
                if (i6 != null) {
                    num = i6.getUserId();
                } else {
                    num = null;
                }
                k.c(num);
                t2.e(num.intValue());
                t().f4628g.d(this, new i(new g(this, 3), 11));
                t().f4629h.d(this, new i(new g(this, 4), 11));
                t().j.d(this, new i(new g(this, 5), 11));
                t().f4626e.d(this, new i(new g(this, 6), 11));
                t().f4627f.d(this, new e(this, 1));
                ((C1596h) jVar.getValue()).e();
                ((C1596h) jVar.getValue()).f22231i.d(this, new i(new g(this, 7), 11));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                stopService(new Intent(getApplicationContext(), ConnectionService.class));
                L8.d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void onFailedToAccessApiEventHandler(P6.c cVar) {
        Long l5;
        k.f(cVar, "event");
        h hVar = this.f17888N;
        if (hVar != null) {
            l5 = hVar.f3776b;
        } else {
            l5 = null;
        }
        V3.b.D(this, ManualAbsensiActivity.class, new H7.g[]{new H7.g("lokasiId", String.valueOf(l5)), new H7.g("latitude", Double.valueOf(s().f6268a)), new H7.g("longitude", Double.valueOf(s().f6269b)), new H7.g("internetAvailability", Boolean.valueOf(this.f17882H)), new H7.g("tipePresensiTerpilih", this.f17893T), new H7.g("waktuValidasiLokasi", this.f17886L)});
        finish();
    }

    @L8.j(sticky = true)
    public final void onInternetEvent(Y6.a aVar) {
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                if (aVar != null) {
                    this.f17882H = aVar.f6559a;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j(threadMode = ThreadMode.MAIN)
    public final void onRetryScanConfirmed(P6.e eVar) {
        if (eVar != null) {
            t().g();
        }
    }

    public final void onStart() {
        super.onStart();
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                L8.d.b().i(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onStop() {
        super.onStop();
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                L8.d.b().k(this);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final d s() {
        d dVar = this.f17880F;
        if (dVar != null) {
            return dVar;
        }
        k.m("checkGPS");
        throw null;
    }

    @L8.j(threadMode = ThreadMode.MAIN)
    public final void successScanBtnClicked(n nVar) {
        k.f(nVar, "event");
        if (nVar.f4350a) {
            try {
                if (C1393f.v(this)) {
                    u().t(C1393f.m(this));
                    W6.a.s(this, A1.s(this.f17884J, String.valueOf(this.f17883I), "0", "0", this.f17885K));
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public final l t() {
        return (l) this.f17878D.getValue();
    }

    public final b u() {
        b bVar = this.f17876B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }
}
