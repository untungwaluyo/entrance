package id.masook.masookpersonal.ui.presensi.presensi2D;

import A6.i;
import H7.j;
import L5.h;
import M5.b;
import N6.n;
import O6.a;
import P6.c;
import P6.l;
import W6.d;
import W6.f;
import android.content.Intent;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.A1;
import d0.C0829c;
import d0.g;
import dagger.android.support.DaggerAppCompatActivity;
import e7.e;
import g6.C0978B;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import id.masook.masookpersonal.util.connection.ConnectionService;
import id.masook.personal.kotabaru.R;
import io.fotoapparat.view.CameraView;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.base.BaseDateTime;
import p6.C1596h;

public final class Presensi2DActivity extends DaggerAppCompatActivity {

    /* renamed from: p0  reason: collision with root package name */
    public static final /* synthetic */ int f17850p0 = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17851B;

    /* renamed from: C  reason: collision with root package name */
    public C0978B f17852C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17853D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17854E = new j(new a(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public final j f17855F = new j(new a(this, 1));

    /* renamed from: G  reason: collision with root package name */
    public final j f17856G = new j(new a(this, 2));

    /* renamed from: H  reason: collision with root package name */
    public d f17857H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f17858I;

    /* renamed from: J  reason: collision with root package name */
    public f f17859J;

    /* renamed from: K  reason: collision with root package name */
    public Bitmap f17860K;

    /* renamed from: L  reason: collision with root package name */
    public e f17861L;

    /* renamed from: M  reason: collision with root package name */
    public File f17862M;

    /* renamed from: N  reason: collision with root package name */
    public H5.b f17863N;

    /* renamed from: O  reason: collision with root package name */
    public Integer f17864O;

    /* renamed from: P  reason: collision with root package name */
    public String f17865P = "";
    public String Q = "";

    /* renamed from: R  reason: collision with root package name */
    public String f17866R = "";

    /* renamed from: S  reason: collision with root package name */
    public h f17867S;

    /* renamed from: T  reason: collision with root package name */
    public L5.f f17868T;

    /* renamed from: U  reason: collision with root package name */
    public String f17869U;

    /* renamed from: V  reason: collision with root package name */
    public String f17870V;

    /* renamed from: W  reason: collision with root package name */
    public String f17871W;

    /* renamed from: X  reason: collision with root package name */
    public String f17872X;

    /* renamed from: Y  reason: collision with root package name */
    public String f17873Y;

    /* renamed from: Z  reason: collision with root package name */
    public List f17874Z;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0978B.f16353A;
        DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
        C0978B b9 = (C0978B) g.z(layoutInflater, R.layout.capture_2d_layout, (ViewGroup) null, false, (Object) null);
        this.f17852C = b9;
        if (b9 != null) {
            setContentView(b9.f15545i);
            try {
                if (C1393f.v(this)) {
                    t().t(C1393f.m(this));
                    u();
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        } else {
            k.m("binding");
            throw null;
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        e eVar = this.f17861L;
        if (eVar != null) {
            eVar.b();
            L8.d.b().k(this);
            return;
        }
        k.m("fotoapparat");
        throw null;
    }

    @L8.j
    public final void onFailedToAccessApiEventHandler(c cVar) {
        Long l5;
        k.f(cVar, "event");
        h hVar = this.f17867S;
        if (hVar != null) {
            l5 = hVar.f3776b;
        } else {
            l5 = null;
        }
        V3.b.D(this, ManualAbsensiActivity.class, new H7.g[]{new H7.g("lokasiId", String.valueOf(l5)), new H7.g("latitude", Double.valueOf(r().f6268a)), new H7.g("longitude", Double.valueOf(r().f6269b)), new H7.g("internetAvailability", Boolean.valueOf(this.f17858I)), new H7.g("tipePresensiTerpilih", this.f17873Y), new H7.g("waktuValidasiLokasi", this.f17866R)});
        finish();
    }

    public final void onPause() {
        super.onPause();
        e eVar = this.f17861L;
        if (eVar != null) {
            eVar.b();
        } else {
            k.m("fotoapparat");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        e eVar = this.f17861L;
        if (eVar != null) {
            eVar.a();
        } else {
            k.m("fotoapparat");
            throw null;
        }
    }

    @L8.j(threadMode = ThreadMode.MAIN)
    public final void onRetryScanConfirmed(P6.e eVar) {
        if (eVar != null) {
            v();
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

    public final d r() {
        d dVar = this.f17857H;
        if (dVar != null) {
            return dVar;
        }
        k.m("checkGPS");
        throw null;
    }

    public final l s() {
        return (l) this.f17855F.getValue();
    }

    @L8.j(threadMode = ThreadMode.MAIN)
    public final void successScanBtnClicked(n nVar) {
        k.f(nVar, "event");
        if (nVar.f4350a) {
            try {
                W6.a.s(this, A1.s(this.f17865P, String.valueOf(this.f17864O), "0", "0", this.Q));
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public final b t() {
        b bVar = this.f17851B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void u() {
        Integer userId;
        Konfigurasi konfigurasi;
        String stringExtra;
        String stringExtra2;
        t().o();
        this.f17863N = new H5.b(this, "Mengirimkan Data Wajah");
        this.f17867S = (h) getIntent().getParcelableExtra("lokasiPresensi");
        this.f17858I = getIntent().getBooleanExtra("internetAvailability", false);
        this.f17865P = getIntent().getStringExtra("lokasiPresensiId");
        if (getIntent().hasExtra("tipePresensiTerpilih") && (stringExtra2 = getIntent().getStringExtra("tipePresensiTerpilih")) != null && !d8.l.N(stringExtra2)) {
            this.f17873Y = getIntent().getStringExtra("tipePresensiTerpilih");
        }
        if (getIntent().hasExtra("waktuValidasiLokasi") && (stringExtra = getIntent().getStringExtra("waktuValidasiLokasi")) != null && !d8.l.N(stringExtra)) {
            this.f17866R = getIntent().getStringExtra("waktuValidasiLokasi");
        }
        Object systemService = getSystemService("location");
        k.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        if (!((LocationManager) systemService).isProviderEnabled("gps")) {
            String string = getString(R.string.gotoGPSSetting);
            k.e(string, "getString(...)");
            B5.c cVar = new B5.c(this);
            cVar.f415a.setMessage(string);
            String string2 = getString(R.string.oke);
            k.e(string2, "getString(...)");
            cVar.c(string2, new O6.b(this, 4));
            cVar.e();
        } else {
            User i6 = t().i();
            if (!(i6 == null || (konfigurasi = i6.getKonfigurasi()) == null || !konfigurasi.isRadius())) {
                r().b(this);
            }
        }
        startService(new Intent(this, ConnectionService.class));
        C0978B b9 = this.f17852C;
        if (b9 != null) {
            CameraView cameraView = b9.f16355u;
            k.e(cameraView, "cameraView");
            this.f17861L = new e(this, cameraView, K5.e.l());
            this.f17862M = File.createTempFile(new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta")).g("yyyyMMdd_HHmmss").toString(), ".jpg", getExternalFilesDir(Environment.DIRECTORY_PICTURES));
            C0978B b10 = this.f17852C;
            if (b10 != null) {
                b10.f16357w.setOnClickListener(new O6.c(this, 0));
                C0978B b11 = this.f17852C;
                if (b11 != null) {
                    b11.f16356v.setOnClickListener(new O6.c(this, 1));
                    j jVar = this.f17854E;
                    ((O6.e) jVar.getValue()).f4525d.d(this, new i(new O6.b(this, 11), 10));
                    ((O6.e) jVar.getValue()).f4526e.d(this, new i(new O6.b(this, 12), 10));
                    ((O6.e) jVar.getValue()).f4527f.d(this, new i(new O6.b(this, 13), 10));
                    s().f4626e.d(this, new i(new O6.b(this, 14), 10));
                    s().f4627f.d(this, new i(new O6.b(this, 0), 10));
                    s().f4628g.d(this, new i(new O6.b(this, 1), 10));
                    s().f4629h.d(this, new i(new O6.b(this, 2), 10));
                    j jVar2 = this.f17856G;
                    ((C1596h) jVar2.getValue()).f22231i.d(this, new i(new O6.b(this, 3), 10));
                    User i9 = t().i();
                    if (!(i9 == null || (userId = i9.getUserId()) == null)) {
                        s().e(userId.intValue());
                    }
                    ((C1596h) jVar2.getValue()).e();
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

    public final void v() {
        C0978B b9 = this.f17852C;
        if (b9 != null) {
            b9.f16358y.setVisibility(4);
            C0978B b10 = this.f17852C;
            if (b10 != null) {
                b10.f16355u.setVisibility(0);
                C0978B b11 = this.f17852C;
                if (b11 != null) {
                    b11.f16357w.setVisibility(0);
                    C0978B b12 = this.f17852C;
                    if (b12 != null) {
                        b12.f16356v.setVisibility(4);
                        C0978B b13 = this.f17852C;
                        if (b13 != null) {
                            b13.f16354t.setVisibility(4);
                            File file = this.f17862M;
                            if (file != null) {
                                file.delete();
                            } else {
                                k.m("dest");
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
            k.m("binding");
            throw null;
        }
    }
}
