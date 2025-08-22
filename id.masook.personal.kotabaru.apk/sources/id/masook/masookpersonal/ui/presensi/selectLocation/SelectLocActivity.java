package id.masook.masookpersonal.ui.presensi.selectLocation;

import A6.f;
import G6.c;
import H7.g;
import H7.j;
import I2.C0075g;
import I7.s;
import L5.h;
import M5.b;
import R6.d;
import a.C0252a;
import android.location.Location;
import android.os.Bundle;
import android.support.v4.media.session.i;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.A1;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.joda.time.LocalDateTime;
import org.joda.time.format.a;

public final class SelectLocActivity extends DaggerAppCompatActivity implements d {

    /* renamed from: M  reason: collision with root package name */
    public static final /* synthetic */ int f17917M = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17918B;

    /* renamed from: C  reason: collision with root package name */
    public C0075g f17919C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17920D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17921E = new j(new f(this, 13));

    /* renamed from: F  reason: collision with root package name */
    public W6.d f17922F;

    /* renamed from: G  reason: collision with root package name */
    public List f17923G = s.f2836a;

    /* renamed from: H  reason: collision with root package name */
    public boolean f17924H;

    /* renamed from: I  reason: collision with root package name */
    public long f17925I;

    /* renamed from: J  reason: collision with root package name */
    public double f17926J;

    /* renamed from: K  reason: collision with root package name */
    public String f17927K = "";

    /* renamed from: L  reason: collision with root package name */
    public String f17928L = "wfo";

    public final void c(h hVar) {
        Boolean bool;
        double d9;
        Konfigurasi konfigurasi;
        h hVar2 = hVar;
        k.f(hVar2, "lokasi");
        try {
            String d10 = a.a("yyyy-MM-dd HH:mm:ss").d(new LocalDateTime());
            boolean z9 = this.f17924H;
            Long l5 = hVar2.f3776b;
            if (z9) {
                User i6 = u().i();
                if (i6 == null || (konfigurasi = i6.getKonfigurasi()) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(konfigurasi.isRadius());
                }
                if (bool != null) {
                    User i9 = u().i();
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
                            this.f17926J = d9;
                            String str2 = hVar2.f3781g;
                            k.c(str2);
                            double parseDouble = Double.parseDouble(str2);
                            String str3 = hVar2.f3782h;
                            k.c(str3);
                            double parseDouble2 = Double.parseDouble(str3);
                            double d11 = s().f6268a;
                            String str4 = "0";
                            double d12 = s().f6269b;
                            Class<ScanAbsenUserActivity> cls3 = cls;
                            Class<Presensi2DActivity> cls4 = cls2;
                            if (!C0252a.B(parseDouble, parseDouble2, d11, d12, this.f17926J, u())) {
                                W6.a.s(this, new R6.j());
                                return;
                            } else if (getIntent().hasExtra("fromHistoryAktivitas")) {
                                String str5 = str4;
                                W6.a.s(this, A1.s(String.valueOf(l5), str5, str5, str5, (String) null));
                                return;
                            } else {
                                u().k();
                                this.f17927K = String.valueOf(l5);
                                User i10 = u().i();
                                if (i10 != null) {
                                    if (i10.is2dVerified()) {
                                        V3.b.D(this, cls4, new g[]{new g("dariGagal3xScanSelect", "SelectLocActivity"), new g("internetAvailability", Boolean.valueOf(this.f17924H)), new g("lokasiPresensiId", this.f17927K), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17928L), new g("waktuValidasiLokasi", d10)});
                                        return;
                                    }
                                }
                                V3.b.D(this, cls3, new g[]{new g("dariGagal3xScanSelect", "SelectLocActivity"), new g("internetAvailability", Boolean.valueOf(this.f17924H)), new g("lokasiPresensiId", this.f17927K), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17928L), new g("waktuValidasiLokasi", d10)});
                                return;
                            }
                        }
                    }
                    Class<ScanAbsenUserActivity> cls5 = cls;
                    Class<Presensi2DActivity> cls6 = cls2;
                    this.f17927K = String.valueOf(l5);
                    User i11 = u().i();
                    if (i11 == null || !i11.is2dVerified()) {
                        V3.b.D(this, cls5, new g[]{new g("internetAvailability", Boolean.valueOf(this.f17924H)), new g("lokasiPresensiId", this.f17927K), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17928L), new g("waktuValidasiLokasi", d10)});
                        return;
                    }
                    V3.b.D(this, cls6, new g[]{new g("internetAvailability", Boolean.valueOf(this.f17924H)), new g("lokasiPresensiId", this.f17927K), new g("lokasiPresensi", hVar2), new g("tipePresensiTerpilih", this.f17928L), new g("waktuValidasiLokasi", d10)});
                    return;
                }
                return;
            }
            V3.b.D(this, ManualAbsensiActivity.class, new g[]{new g("lokasiId", String.valueOf(l5)), new g("latitude", Double.valueOf(s().f6268a)), new g("longitude", Double.valueOf(s().f6269b)), new g("internetAvailability", Boolean.valueOf(this.f17924H)), new g("tipePresensiTerpilih", this.f17928L), new g("waktuValidasiLokasi", d10)});
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                u().t(C1393f.m(this));
                this.f17924H = getIntent().getBooleanExtra("internetAvailability", false);
                C0075g n5 = C0075g.n(getLayoutInflater());
                this.f17919C = n5;
                setContentView((View) (ConstraintLayout) n5.f2499a);
                v();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onResume() {
        super.onResume();
        w();
    }

    public final long r() {
        double d9;
        try {
            for (h hVar : this.f17923G) {
                User i6 = u().i();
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
                    this.f17926J = d9;
                    String str2 = hVar.f3781g;
                    k.c(str2);
                    double parseDouble = Double.parseDouble(str2);
                    String str3 = hVar.f3782h;
                    k.c(str3);
                    if (C0252a.B(parseDouble, Double.parseDouble(str3), s().f6268a, s().f6269b, this.f17926J, u())) {
                        Long l5 = hVar.f3776b;
                        k.c(l5);
                        this.f17925I = l5.longValue();
                    }
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        return this.f17925I;
    }

    public final W6.d s() {
        W6.d dVar = this.f17922F;
        if (dVar != null) {
            return dVar;
        }
        k.m("checkGPS");
        throw null;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        try {
            for (h hVar : this.f17923G) {
                Location location = new Location("Lokasi Organisasi");
                String str = hVar.f3781g;
                k.c(str);
                location.setLatitude(Double.parseDouble(str));
                String str2 = hVar.f3782h;
                k.c(str2);
                location.setLongitude(Double.parseDouble(str2));
                Location location2 = new Location("Koordinat Perangkat");
                location2.setLatitude(s().f6268a);
                location2.setLongitude(s().f6269b);
                arrayList.add(Integer.valueOf(i.z((double) location.distanceTo(location2))));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        C0075g gVar = this.f17919C;
        if (gVar != null) {
            ((ProgressBar) gVar.f2502d).setVisibility(4);
            return arrayList;
        }
        k.m("binding");
        throw null;
    }

    public final b u() {
        b bVar = this.f17918B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void v() {
        String stringExtra;
        if (getIntent().hasExtra("tipePresensiTerpilih") && (stringExtra = getIntent().getStringExtra("tipePresensiTerpilih")) != null && !l.N(stringExtra)) {
            this.f17928L = getIntent().getStringExtra("tipePresensiTerpilih");
        }
        if (!this.f17924H) {
            String string = getString(R.string.noInternetServices);
            k.e(string, "getString(...)");
            W6.a.k(this, string);
            C0075g gVar = this.f17919C;
            if (gVar != null) {
                ((ProgressBar) gVar.f2502d).setVisibility(4);
                C0075g gVar2 = this.f17919C;
                if (gVar2 != null) {
                    ((RecyclerView) gVar2.f2503e).setVisibility(0);
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                k.m("binding");
                throw null;
            }
        }
        C0075g gVar3 = this.f17919C;
        if (gVar3 != null) {
            ((RecyclerView) gVar3.f2503e).setHasFixedSize(true);
            getApplicationContext();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
            C0075g gVar4 = this.f17919C;
            if (gVar4 != null) {
                ((RecyclerView) gVar4.f2503e).setLayoutManager(linearLayoutManager);
                j jVar = this.f17921E;
                ((R6.i) jVar.getValue()).f5085e.d(this, new G6.d(new c(this, 9), 3));
                C0075g gVar5 = this.f17919C;
                if (gVar5 != null) {
                    ((AppCompatButton) gVar5.f2500b).setOnClickListener(new R6.a(this, 0));
                    C0075g gVar6 = this.f17919C;
                    if (gVar6 != null) {
                        ((AppCompatButton) gVar6.f2501c).setOnClickListener(new R6.a(this, 1));
                        C0075g gVar7 = this.f17919C;
                        if (gVar7 != null) {
                            ((EditText) gVar7.f2504f).addTextChangedListener(new R6.b(this, 0));
                            R6.i iVar = (R6.i) jVar.getValue();
                            iVar.getClass();
                            C0966w.q(Q.g(iVar), (L7.i) null, (C0965v) null, new R6.g(iVar, (L7.d) null), 3);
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

    public final void w() {
        if (s().f6268a == 0.0d && s().f6269b == 0.0d) {
            C0075g gVar = this.f17919C;
            if (gVar != null) {
                ((ProgressBar) gVar.f2502d).setVisibility(0);
                s().b(this);
                return;
            }
            k.m("binding");
            throw null;
        }
        R6.f fVar = new R6.f(this.f17923G, this, u(), r(), t());
        C0075g gVar2 = this.f17919C;
        if (gVar2 != null) {
            ((RecyclerView) gVar2.f2503e).setAdapter(fVar);
        } else {
            k.m("binding");
            throw null;
        }
    }
}
