package id.masook.masookpersonal.ui.enrollUser;

import H6.h;
import H6.i;
import H6.m;
import H7.j;
import L8.d;
import M5.b;
import W6.f;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.Z;
import d0.C0829c;
import d0.g;
import dagger.android.support.DaggerAppCompatActivity;
import e7.e;
import g6.C0978B;
import id.masook.personal.kotabaru.R;
import io.fotoapparat.view.CameraView;
import java.io.File;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1465r;
import org.joda.time.base.BaseDateTime;

public final class Enroll2DActivity extends DaggerAppCompatActivity {

    /* renamed from: L  reason: collision with root package name */
    public static final /* synthetic */ int f17796L = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17797B;

    /* renamed from: C  reason: collision with root package name */
    public C0978B f17798C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17799D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17800E = new j(new h(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public final j f17801F = new j(new h(this, 1));

    /* renamed from: G  reason: collision with root package name */
    public f f17802G;

    /* renamed from: H  reason: collision with root package name */
    public Bitmap f17803H;

    /* renamed from: I  reason: collision with root package name */
    public e f17804I;

    /* renamed from: J  reason: collision with root package name */
    public File f17805J;

    /* renamed from: K  reason: collision with root package name */
    public H5.b f17806K;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0978B.f16353A;
        DataBinderMapperImpl dataBinderMapperImpl = C0829c.f15534a;
        C0978B b9 = (C0978B) g.z(layoutInflater, R.layout.capture_2d_layout, (ViewGroup) null, false, (Object) null);
        this.f17798C = b9;
        if (b9 != null) {
            setContentView(b9.f15545i);
            try {
                if (C1393f.v(this)) {
                    b bVar = this.f17797B;
                    if (bVar != null) {
                        bVar.t(C1393f.m(this));
                        r();
                        return;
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
        e eVar = this.f17804I;
        if (eVar != null) {
            eVar.b();
            d.b().k(this);
            return;
        }
        k.m("fotoapparat");
        throw null;
    }

    public final void onPause() {
        super.onPause();
        e eVar = this.f17804I;
        if (eVar != null) {
            eVar.b();
        } else {
            k.m("fotoapparat");
            throw null;
        }
    }

    public final void onResume() {
        super.onResume();
        e eVar = this.f17804I;
        if (eVar != null) {
            eVar.a();
        } else {
            k.m("fotoapparat");
            throw null;
        }
    }

    public final void r() {
        this.f17806K = new H5.b(this, "Mengirimkan Data Wajah");
        C0978B b9 = this.f17798C;
        if (b9 != null) {
            b9.f16359z.setText(getString(R.string.capture_2d_title_enroll));
            C0978B b10 = this.f17798C;
            if (b10 != null) {
                CameraView cameraView = b10.f16355u;
                k.e(cameraView, "cameraView");
                this.f17804I = new e(this, cameraView, K5.e.l());
                this.f17805J = File.createTempFile(new BaseDateTime((Object) W6.e.d((String) null, "Asia/Jakarta")).g("yyyyMMdd_HHmmss").toString(), ".jpg", getExternalFilesDir(Environment.DIRECTORY_PICTURES));
                C0978B b11 = this.f17798C;
                if (b11 != null) {
                    b11.f16357w.setOnClickListener(new i(this, 0));
                    C0978B b12 = this.f17798C;
                    if (b12 != null) {
                        b12.f16356v.setOnClickListener(new i(this, 1));
                        j jVar = this.f17800E;
                        ((m) jVar.getValue()).f2034e.d(this, new A6.i(new H6.j(this, 0), 4));
                        ((m) jVar.getValue()).f2033d.d(this, new A6.i(new H6.j(this, 1), 4));
                        ((m) jVar.getValue()).f2035f.d(this, new A6.i(new H6.j(this, 2), 4));
                        ((C1465r) this.f17801F.getValue()).f20928h.d(this, new A6.i(new H6.j(this, 3), 4));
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

    public final void s() {
        C0978B b9 = this.f17798C;
        if (b9 != null) {
            b9.x.setVisibility(0);
            C0978B b10 = this.f17798C;
            if (b10 != null) {
                b10.f16358y.setVisibility(4);
                C0978B b11 = this.f17798C;
                if (b11 != null) {
                    b11.f16355u.setVisibility(0);
                    C0978B b12 = this.f17798C;
                    if (b12 != null) {
                        b12.f16357w.setVisibility(0);
                        C0978B b13 = this.f17798C;
                        if (b13 != null) {
                            b13.f16356v.setVisibility(4);
                            C0978B b14 = this.f17798C;
                            if (b14 != null) {
                                b14.f16354t.setVisibility(4);
                                File file = this.f17805J;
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
        } else {
            k.m("binding");
            throw null;
        }
    }
}
