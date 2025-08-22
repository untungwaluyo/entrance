package id.masook.masookpersonal.ui.auth.lupaKataSandi;

import A6.i;
import H7.j;
import M5.b;
import W6.a;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Z;
import com.google.android.material.textfield.TextInputEditText;
import d0.C0829c;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C0985c;
import id.masook.masookpersonal.data.remote.responses.VerifikasiOtpData;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import m6.C1415a;
import m6.C1416b;
import m6.C1417c;

public final class BuatKataSandiBaruActivity extends DaggerAppCompatActivity {

    /* renamed from: G  reason: collision with root package name */
    public static final /* synthetic */ int f17670G = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17671B;

    /* renamed from: C  reason: collision with root package name */
    public C0985c f17672C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17673D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17674E = new j(new C1415a(this, 1));

    /* renamed from: F  reason: collision with root package name */
    public VerifikasiOtpData f17675F;

    public final void onCreate(Bundle bundle) {
        VerifikasiOtpData verifikasiOtpData;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            verifikasiOtpData = (VerifikasiOtpData) getIntent().getParcelableExtra("dataVerifikasiOtpExtra", VerifikasiOtpData.class);
        } else {
            verifikasiOtpData = (VerifikasiOtpData) getIntent().getParcelableExtra("dataVerifikasiOtpExtra");
        }
        this.f17675F = verifikasiOtpData;
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0985c.f16541z;
        C0985c cVar = (C0985c) C0829c.b(layoutInflater, R.layout.activity_buat_kata_sandi_baru, (ViewGroup) null, false);
        this.f17672C = cVar;
        if (cVar != null) {
            setContentView(cVar.f15545i);
            try {
                if (C1393f.v(this)) {
                    b bVar = this.f17671B;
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

    public final void r() {
        if (this.f17675F == null) {
            Context applicationContext = getApplicationContext();
            k.e(applicationContext, "getApplicationContext(...)");
            a.h(applicationContext, "Data verifikasi OTP tidak ditemukan, silakan ulangi proses dari awal");
            finish();
        }
        j jVar = this.f17674E;
        ((m6.j) jVar.getValue()).f20601l.d(this, new i(new C1417c(this, 1), 21));
        ((m6.j) jVar.getValue()).f20602m.d(this, new i(new C1417c(this, 2), 21));
        ((m6.j) jVar.getValue()).f20603n.d(this, new i(new C1417c(this, 3), 21));
        C0985c cVar = this.f17672C;
        if (cVar != null) {
            cVar.f16542t.setOnClickListener(new C1416b(this, 0));
            C0985c cVar2 = this.f17672C;
            if (cVar2 != null) {
                TextInputEditText textInputEditText = cVar2.f16543u;
                k.e(textInputEditText, "etConfirmPassword");
                textInputEditText.addTextChangedListener(new R6.b(new C1417c(this, 0), 1));
                C0985c cVar3 = this.f17672C;
                if (cVar3 != null) {
                    cVar3.f16545w.setOnClickListener(new C1416b(this, 1));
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
}
