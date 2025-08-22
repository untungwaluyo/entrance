package id.masook.masookpersonal.ui.presensi.presensiManual;

import H7.j;
import I7.s;
import L5.f;
import L5.i;
import M5.b;
import Q6.a;
import Q6.c;
import W6.d;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.Z;
import d0.C0829c;
import d0.g;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import e7.e;
import g6.C0998n;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import io.fotoapparat.view.CameraView;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1465r;
import org.joda.time.DateTime;
import org.joda.time.base.BaseDateTime;
import p6.C1596h;

public final class ManualAbsensiActivity extends DaggerAppCompatActivity {

    /* renamed from: U  reason: collision with root package name */
    public static final /* synthetic */ int f17898U = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17899B;

    /* renamed from: C  reason: collision with root package name */
    public C0998n f17900C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17901D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17902E = new j(new Q6.b(this, 1));

    /* renamed from: F  reason: collision with root package name */
    public final j f17903F = new j(new Q6.b(this, 2));

    /* renamed from: G  reason: collision with root package name */
    public final j f17904G = new j(new Q6.b(this, 0));

    /* renamed from: H  reason: collision with root package name */
    public d f17905H;

    /* renamed from: I  reason: collision with root package name */
    public Bitmap f17906I;

    /* renamed from: J  reason: collision with root package name */
    public e f17907J;

    /* renamed from: K  reason: collision with root package name */
    public File f17908K;

    /* renamed from: L  reason: collision with root package name */
    public DateTime f17909L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f17910M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f17911N = true;

    /* renamed from: O  reason: collision with root package name */
    public boolean f17912O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f17913P;
    public String Q;

    /* renamed from: R  reason: collision with root package name */
    public f f17914R;

    /* renamed from: S  reason: collision with root package name */
    public List f17915S = s.f2836a;

    /* renamed from: T  reason: collision with root package name */
    public i f17916T;

    public final void onCreate(Bundle bundle) {
        String stringExtra;
        j jVar = this.f17904G;
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0998n.f16659G;
        DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
        C0998n nVar = (C0998n) g.z(layoutInflater, R.layout.activity_manual_absensi, (ViewGroup) null, false, (Object) null);
        this.f17900C = nVar;
        if (nVar != null) {
            setContentView(nVar.f15545i);
            try {
                if (C1393f.v(this)) {
                    r().t(C1393f.m(this));
                    this.f17912O = getIntent().getBooleanExtra("internetAvailability", false);
                    if (getIntent().hasExtra("tipePresensiTerpilih") && (stringExtra = getIntent().getStringExtra("tipePresensiTerpilih")) != null) {
                        if (!l.N(stringExtra)) {
                            this.Q = getIntent().getStringExtra("tipePresensiTerpilih");
                        }
                    }
                    User i9 = r().i();
                    j jVar2 = this.f17903F;
                    if (i9 != null) {
                        Integer userId = i9.getUserId();
                        if (userId != null) {
                            ((C1465r) jVar2.getValue()).f(userId.intValue());
                        }
                    }
                    ((C1465r) jVar2.getValue()).f20934o.d(this, new A6.i(new a(this, 0), 13));
                    ((C1596h) jVar.getValue()).e();
                    ((C1596h) jVar.getValue()).f22231i.d(this, new A6.i(new a(this, 4), 13));
                    s();
                    C0998n nVar2 = this.f17900C;
                    if (nVar2 != null) {
                        nVar2.x.setOnClickListener(new c(this, 1));
                        C0998n nVar3 = this.f17900C;
                        if (nVar3 != null) {
                            nVar3.f16671z.setOnClickListener(new c(this, 2));
                            C0998n nVar4 = this.f17900C;
                            if (nVar4 != null) {
                                nVar4.f16670y.setOnClickListener(new c(this, 3));
                                C0998n nVar5 = this.f17900C;
                                if (nVar5 != null) {
                                    nVar5.f16660A.setOnClickListener(new c(this, 4));
                                    C0998n nVar6 = this.f17900C;
                                    if (nVar6 != null) {
                                        nVar6.f16665F.setOnClickListener(new c(this, 5));
                                        if (k.a(getIntent().getStringExtra("dariGagal3xScan"), "ScanAbsenUserActivity") || k.a(getIntent().getStringExtra("dariGagal3xScanSelect"), "SelectLocActivity")) {
                                            W6.a.s(this, new P6.d());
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
                                            cVar.c(string2, new a(this, 2));
                                            cVar.e();
                                        } else {
                                            d dVar = this.f17905H;
                                            if (dVar != null) {
                                                dVar.b(this);
                                            } else {
                                                k.m("checkGPS");
                                                throw null;
                                            }
                                        }
                                        ((Q6.e) this.f17902E.getValue()).f4879d.d(this, new A6.i(new a(this, 5), 13));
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
        try {
            e eVar = this.f17907J;
            if (eVar != null) {
                eVar.b();
            } else {
                k.m("fotoapparat");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onPause() {
        super.onPause();
        try {
            e eVar = this.f17907J;
            if (eVar != null) {
                eVar.b();
            } else {
                k.m("fotoapparat");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onResume() {
        super.onResume();
        try {
            e eVar = this.f17907J;
            if (eVar != null) {
                eVar.a();
            } else {
                k.m("fotoapparat");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final b r() {
        b bVar = this.f17899B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime, O8.a] */
    public final void s() {
        try {
            CameraView cameraView = (CameraView) findViewById(R.id.camera_view);
            k.c(cameraView);
            this.f17907J = new e(this, cameraView, K5.e.l());
            ? baseDateTime = new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta"));
            this.f17909L = baseDateTime;
            this.f17908K = File.createTempFile(baseDateTime.g("yyyyMMdd_HHmmss").toString(), ".jpg", getExternalFilesDir(Environment.DIRECTORY_PICTURES));
            v();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0125 A[Catch:{ Exception -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x013b A[Catch:{ Exception -> 0x003d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t() {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r0 = "getString(...)"
            boolean r2 = r1.f17913P     // Catch:{ Exception -> 0x003d }
            if (r2 != 0) goto L_0x0152
            r2 = 1
            r1.f17913P = r2     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x003d }
            java.lang.String r3 = android.os.Build.MODEL     // Catch:{ Exception -> 0x003d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d }
            r4.<init>()     // Catch:{ Exception -> 0x003d }
            r4.append(r2)     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = "-"
            r4.append(r2)     // Catch:{ Exception -> 0x003d }
            r4.append(r3)     // Catch:{ Exception -> 0x003d }
            java.lang.String r12 = r4.toString()     // Catch:{ Exception -> 0x003d }
            org.joda.time.DateTime r2 = r1.f17909L     // Catch:{ Exception -> 0x003d }
            r3 = 0
            if (r2 == 0) goto L_0x0149
            java.lang.String r4 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r14 = r2.g(r4)     // Catch:{ Exception -> 0x003d }
            M5.b r2 = r18.r()     // Catch:{ Exception -> 0x003d }
            id.masook.masookpersonal.data.remote.models.User r2 = r2.i()     // Catch:{ Exception -> 0x003d }
            if (r2 == 0) goto L_0x0040
            java.lang.Integer r2 = r2.getUserId()     // Catch:{ Exception -> 0x003d }
            goto L_0x0041
        L_0x003d:
            r0 = move-exception
            goto L_0x014f
        L_0x0040:
            r2 = r3
        L_0x0041:
            kotlin.jvm.internal.k.c(r2)     // Catch:{ Exception -> 0x003d }
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x003d }
            long r4 = (long) r2     // Catch:{ Exception -> 0x003d }
            M5.b r2 = r18.r()     // Catch:{ Exception -> 0x003d }
            id.masook.masookpersonal.data.remote.models.User r2 = r2.i()     // Catch:{ Exception -> 0x003d }
            if (r2 == 0) goto L_0x0058
            java.lang.String r2 = r2.getNama()     // Catch:{ Exception -> 0x003d }
            goto L_0x0059
        L_0x0058:
            r2 = r3
        L_0x0059:
            java.lang.String r13 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x003d }
            java.lang.String r15 = r18.u()     // Catch:{ Exception -> 0x003d }
            android.content.Intent r2 = r18.getIntent()     // Catch:{ Exception -> 0x003d }
            java.lang.String r6 = "lokasiId"
            java.lang.String r8 = r2.getStringExtra(r6)     // Catch:{ Exception -> 0x003d }
            W6.d r2 = r1.f17905H     // Catch:{ Exception -> 0x003d }
            java.lang.String r6 = "checkGPS"
            if (r2 == 0) goto L_0x0145
            double r9 = r2.f6268a     // Catch:{ Exception -> 0x003d }
            if (r2 == 0) goto L_0x0141
            double r6 = r2.f6269b     // Catch:{ Exception -> 0x003d }
            r16 = 0
            int r2 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r2 != 0) goto L_0x007e
            goto L_0x0082
        L_0x007e:
            int r2 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r2 != 0) goto L_0x00bd
        L_0x0082:
            r2 = 2131820916(0x7f110174, float:1.927456E38)
            java.lang.String r2 = r1.getString(r2)     // Catch:{ Exception -> 0x003d }
            kotlin.jvm.internal.k.e(r2, r0)     // Catch:{ Exception -> 0x003d }
            r3 = 2131820917(0x7f110175, float:1.9274562E38)
            java.lang.String r3 = r1.getString(r3)     // Catch:{ Exception -> 0x003d }
            B5.c r4 = new B5.c     // Catch:{ Exception -> 0x003d }
            r4.<init>(r1)     // Catch:{ Exception -> 0x003d }
            android.app.AlertDialog$Builder r5 = r4.f415a     // Catch:{ Exception -> 0x003d }
            if (r3 == 0) goto L_0x009f
            r5.setTitle(r3)     // Catch:{ Exception -> 0x003d }
        L_0x009f:
            r5.setMessage(r2)     // Catch:{ Exception -> 0x003d }
            r2 = 2131821309(0x7f1102fd, float:1.9275358E38)
            java.lang.String r2 = r1.getString(r2)     // Catch:{ Exception -> 0x003d }
            kotlin.jvm.internal.k.e(r2, r0)     // Catch:{ Exception -> 0x003d }
            Q6.a r0 = new Q6.a     // Catch:{ Exception -> 0x003d }
            r3 = 3
            r0.<init>(r1, r3)     // Catch:{ Exception -> 0x003d }
            r4.c(r2, r0)     // Catch:{ Exception -> 0x003d }
            r4.d()     // Catch:{ Exception -> 0x003d }
            r4.e()     // Catch:{ Exception -> 0x003d }
            goto L_0x0152
        L_0x00bd:
            android.content.Intent r0 = r18.getIntent()     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = "dariHomeFragment"
            java.lang.String r0 = r0.getStringExtra(r2)     // Catch:{ Exception -> 0x003d }
            java.lang.Class<n6.g> r2 = n6.C1454g.class
            java.lang.String r2 = r2.getSimpleName()     // Catch:{ Exception -> 0x003d }
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)     // Catch:{ Exception -> 0x003d }
            if (r0 != 0) goto L_0x00fe
            android.content.Intent r0 = r18.getIntent()     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = "dariGagal3xScan"
            java.lang.String r0 = r0.getStringExtra(r2)     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = "ScanAbsenUserActivity"
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)     // Catch:{ Exception -> 0x003d }
            if (r0 == 0) goto L_0x00e6
            goto L_0x00fe
        L_0x00e6:
            L5.i r0 = new L5.i     // Catch:{ Exception -> 0x003d }
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch:{ Exception -> 0x003d }
            java.lang.String r4 = r1.Q     // Catch:{ Exception -> 0x003d }
            java.lang.Double r10 = java.lang.Double.valueOf(r9)     // Catch:{ Exception -> 0x003d }
            java.lang.Double r11 = java.lang.Double.valueOf(r6)     // Catch:{ Exception -> 0x003d }
            r6 = 0
            r5 = r0
            r7 = r2
            r9 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003d }
            goto L_0x0117
        L_0x00fe:
            L5.i r0 = new L5.i     // Catch:{ Exception -> 0x003d }
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch:{ Exception -> 0x003d }
            java.lang.String r8 = ""
            java.lang.String r4 = r1.Q     // Catch:{ Exception -> 0x003d }
            java.lang.Double r10 = java.lang.Double.valueOf(r9)     // Catch:{ Exception -> 0x003d }
            java.lang.Double r11 = java.lang.Double.valueOf(r6)     // Catch:{ Exception -> 0x003d }
            r6 = 0
            r5 = r0
            r7 = r2
            r9 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003d }
        L_0x0117:
            r1.f17916T = r0     // Catch:{ Exception -> 0x003d }
            H7.j r0 = r1.f17902E     // Catch:{ Exception -> 0x003d }
            java.lang.Object r0 = r0.getValue()     // Catch:{ Exception -> 0x003d }
            Q6.e r0 = (Q6.e) r0     // Catch:{ Exception -> 0x003d }
            L5.i r2 = r1.f17916T     // Catch:{ Exception -> 0x003d }
            if (r2 == 0) goto L_0x013b
            r0.getClass()     // Catch:{ Exception -> 0x003d }
            x0.a r4 = androidx.lifecycle.Q.g(r0)     // Catch:{ Exception -> 0x0136 }
            Q6.d r5 = new Q6.d     // Catch:{ Exception -> 0x0136 }
            r5.<init>(r0, r2, r3)     // Catch:{ Exception -> 0x0136 }
            r0 = 3
            f8.C0966w.q(r4, r3, r3, r5, r0)     // Catch:{ Exception -> 0x0136 }
            goto L_0x0152
        L_0x0136:
            r0 = move-exception
            r0.printStackTrace()     // Catch:{ Exception -> 0x003d }
            goto L_0x0152
        L_0x013b:
            java.lang.String r0 = "absensi"
            kotlin.jvm.internal.k.m(r0)     // Catch:{ Exception -> 0x003d }
            throw r3     // Catch:{ Exception -> 0x003d }
        L_0x0141:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ Exception -> 0x003d }
            throw r3     // Catch:{ Exception -> 0x003d }
        L_0x0145:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ Exception -> 0x003d }
            throw r3     // Catch:{ Exception -> 0x003d }
        L_0x0149:
            java.lang.String r0 = "currTime"
            kotlin.jvm.internal.k.m(r0)     // Catch:{ Exception -> 0x003d }
            throw r3     // Catch:{ Exception -> 0x003d }
        L_0x014f:
            r0.printStackTrace()
        L_0x0152:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity.t():void");
    }

    public final String u() {
        DateTime dateTime = this.f17909L;
        if (dateTime != null) {
            File file = this.f17908K;
            if (file != null) {
                String absolutePath = file.getAbsolutePath();
                k.c(absolutePath);
                String str = File.separator;
                k.e(str, "separator");
                String substring = absolutePath.substring(0, l.P(6, absolutePath, str));
                k.e(substring, "substring(...)");
                String str2 = substring + "/masook__" + dateTime.g("yyyyMMdd_HHmmss") + ".jpg";
                File file2 = this.f17908K;
                if (file2 != null) {
                    String path = file2.getPath();
                    k.e(path, "getPath(...)");
                    W6.a.m(this, path, str2);
                    return str2;
                }
                k.m("dest");
                throw null;
            }
            k.m("dest");
            throw null;
        }
        k.m("currTime");
        throw null;
    }

    public final void v() {
        try {
            if (this.f17911N) {
                C0998n nVar = this.f17900C;
                if (nVar != null) {
                    nVar.f16670y.setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_flash_off));
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                C0998n nVar2 = this.f17900C;
                if (nVar2 != null) {
                    nVar2.f16670y.setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_flash_swafoto));
                } else {
                    k.m("binding");
                    throw null;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
