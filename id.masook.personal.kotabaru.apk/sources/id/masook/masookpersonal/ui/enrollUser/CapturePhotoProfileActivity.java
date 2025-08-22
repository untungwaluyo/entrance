package id.masook.masookpersonal.ui.enrollUser;

import H6.d;
import H6.g;
import H7.j;
import M5.b;
import W6.a;
import W6.f;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.Z;
import d0.C0829c;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import e7.e;
import g6.C0998n;
import id.masook.masookpersonal.util.connection.ConnectionService;
import id.masook.personal.kotabaru.R;
import io.fotoapparat.view.CameraView;
import java.io.File;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1465r;
import o6.C1505b;
import org.joda.time.DateTime;
import org.joda.time.base.BaseDateTime;
import y1.C1868e;

public final class CapturePhotoProfileActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int Q = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17781B;

    /* renamed from: C  reason: collision with root package name */
    public C0998n f17782C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17783D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17784E = new j(new g(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public final j f17785F = new j(new g(this, 1));

    /* renamed from: G  reason: collision with root package name */
    public f f17786G;

    /* renamed from: H  reason: collision with root package name */
    public Bitmap f17787H;

    /* renamed from: I  reason: collision with root package name */
    public e f17788I;

    /* renamed from: J  reason: collision with root package name */
    public File f17789J;

    /* renamed from: K  reason: collision with root package name */
    public DateTime f17790K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f17791L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f17792M = true;

    /* renamed from: N  reason: collision with root package name */
    public int f17793N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f17794O;

    /* renamed from: P  reason: collision with root package name */
    public H5.b f17795P;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0998n.f16659G;
        DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
        C0998n nVar = (C0998n) d0.g.z(layoutInflater, R.layout.activity_manual_absensi, (ViewGroup) null, false, (Object) null);
        this.f17782C = nVar;
        if (nVar != null) {
            setContentView(nVar.f15545i);
            try {
                if (C1393f.v(this)) {
                    b bVar = this.f17781B;
                    if (bVar != null) {
                        bVar.t(C1393f.m(this));
                        startService(new Intent(this, ConnectionService.class));
                        this.f17795P = new H5.b(this, "Mengupload foto");
                        a.s(this, new C1505b());
                        C0998n nVar2 = this.f17782C;
                        if (nVar2 != null) {
                            nVar2.f16665F.setText(getString(R.string.presensi_foto_ulang));
                            C0998n nVar3 = this.f17782C;
                            if (nVar3 != null) {
                                nVar3.f16664E.setText(getString(R.string.presensi_simpan_foto));
                                r();
                                C0998n nVar4 = this.f17782C;
                                if (nVar4 != null) {
                                    nVar4.x.setOnClickListener(new d(this, 0));
                                    C0998n nVar5 = this.f17782C;
                                    if (nVar5 != null) {
                                        nVar5.f16671z.setOnClickListener(new d(this, 1));
                                        C0998n nVar6 = this.f17782C;
                                        if (nVar6 != null) {
                                            nVar6.f16670y.setOnClickListener(new d(this, 2));
                                            C0998n nVar7 = this.f17782C;
                                            if (nVar7 != null) {
                                                nVar7.f16665F.setOnClickListener(new d(this, 3));
                                                this.f17793N = getIntent().getIntExtra("userId", 0);
                                                U8.a.f5785a.getClass();
                                                C1868e.g(new Object[0]);
                                                ((H6.b) this.f17784E.getValue()).f2008d.d(this, new H6.e(this, 0));
                                                ((C1465r) this.f17785F.getValue()).f20928h.d(this, new G6.d(new H6.f(this, 0), 1));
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
                    k.m("sessionManager");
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
            e eVar = this.f17788I;
            if (eVar != null) {
                eVar.b();
                stopService(new Intent(getApplicationContext(), ConnectionService.class));
                L8.d.b().k(this);
                return;
            }
            k.m("fotoapparat");
            throw null;
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @L8.j
    public final void onInternetEvent(Y6.a aVar) {
        Boolean bool;
        if (aVar != null) {
            try {
                this.f17794O = aVar.f6559a;
            } catch (Exception e9) {
                e9.printStackTrace();
                return;
            }
        }
        C1868e eVar = U8.a.f5785a;
        if (aVar != null) {
            bool = Boolean.valueOf(aVar.f6559a);
        } else {
            bool = null;
        }
        k.c(bool);
        Object[] objArr = {String.valueOf(bool.booleanValue())};
        eVar.getClass();
        C1868e.g(objArr);
    }

    public final void onPause() {
        super.onPause();
        try {
            e eVar = this.f17788I;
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
            e eVar = this.f17788I;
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

    public final void onStart() {
        super.onStart();
        try {
            L8.d.b().i(this);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onStop() {
        super.onStop();
        try {
            L8.d.b().k(this);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime, O8.a] */
    public final void r() {
        try {
            CameraView cameraView = (CameraView) findViewById(R.id.camera_view);
            k.c(cameraView);
            this.f17788I = new e(this, cameraView, K5.e.l());
            ? baseDateTime = new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta"));
            this.f17790K = baseDateTime;
            this.f17789J = File.createTempFile(baseDateTime.g("yyyyMMdd_HHmmss").toString(), ".jpg", getExternalFilesDir(Environment.DIRECTORY_PICTURES));
            t();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final String s() {
        DateTime dateTime = this.f17790K;
        if (dateTime != null) {
            File file = this.f17789J;
            if (file != null) {
                String absolutePath = file.getAbsolutePath();
                k.c(absolutePath);
                String str = File.separator;
                k.e(str, "separator");
                String substring = absolutePath.substring(0, l.P(6, absolutePath, str));
                k.e(substring, "substring(...)");
                String str2 = substring + "/masook__" + dateTime.g("yyyyMMdd_HHmmss") + ".jpg";
                File file2 = this.f17789J;
                if (file2 != null) {
                    String path = file2.getPath();
                    k.e(path, "getPath(...)");
                    a.m(this, path, str2);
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

    public final void t() {
        try {
            if (this.f17792M) {
                C0998n nVar = this.f17782C;
                if (nVar != null) {
                    nVar.f16670y.setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_camera_flash_off));
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                C0998n nVar2 = this.f17782C;
                if (nVar2 != null) {
                    nVar2.f16670y.setImageDrawable(K.e.e(getApplicationContext(), R.drawable.ic_camera_flash_new));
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
