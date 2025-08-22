package id.masook.masookpersonal.ui.auth.lupaKataSandi;

import A1.c;
import A6.i;
import H7.j;
import M5.b;
import M6.h;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Z;
import d0.C0829c;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C1007x;
import id.masook.personal.kotabaru.R;
import java.util.Timer;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import l1.C1393f;
import m6.l;
import m6.m;
import m6.n;

public final class VerifikasiOtpActivity extends DaggerAppCompatActivity {

    /* renamed from: K  reason: collision with root package name */
    public static final /* synthetic */ int f17684K = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17685B;

    /* renamed from: C  reason: collision with root package name */
    public C1007x f17686C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17687D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17688E = new j(new l(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public H5.b f17689F;

    /* renamed from: G  reason: collision with root package name */
    public final Handler f17690G = new Handler(Looper.getMainLooper());

    /* renamed from: H  reason: collision with root package name */
    public Timer f17691H;

    /* renamed from: I  reason: collision with root package name */
    public int f17692I = 120;

    /* renamed from: J  reason: collision with root package name */
    public String f17693J = "";

    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!(intent == null || (stringExtra = intent.getStringExtra("emailOtpExtra")) == null)) {
            this.f17693J = stringExtra;
        }
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C1007x.f16770B;
        C1007x xVar = (C1007x) C0829c.b(layoutInflater, R.layout.activity_verifikasi_otp, (ViewGroup) null, false);
        this.f17686C = xVar;
        if (xVar != null) {
            setContentView(xVar.f15545i);
            try {
                if (C1393f.v(this)) {
                    b bVar = this.f17685B;
                    if (bVar != null) {
                        bVar.t(C1393f.m(this));
                        s();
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
        Timer timer = this.f17691H;
        if (timer != null) {
            timer.cancel();
        }
    }

    public final void onPause() {
        super.onPause();
        Timer timer = this.f17691H;
        if (timer != null) {
            timer.cancel();
        }
    }

    public final void onResume() {
        super.onResume();
        if (!d8.l.N(this.f17693J) && !k.a(this.f17693J, "null")) {
            t();
        }
    }

    public final m6.j r() {
        return (m6.j) this.f17688E.getValue();
    }

    public final void s() {
        String str;
        Spanned spanned;
        if (d8.l.N(this.f17693J) || k.a(this.f17693J, "null")) {
            C1007x xVar = this.f17686C;
            if (xVar != null) {
                xVar.f16771A.setVisibility(8);
                C1007x xVar2 = this.f17686C;
                if (xVar2 != null) {
                    xVar2.x.setVisibility(8);
                } else {
                    k.m("binding");
                    throw null;
                }
            } else {
                k.m("binding");
                throw null;
            }
        } else {
            C1007x xVar3 = this.f17686C;
            if (xVar3 != null) {
                xVar3.f16771A.setVisibility(0);
                C1007x xVar4 = this.f17686C;
                if (xVar4 != null) {
                    String str2 = this.f17693J;
                    if (str2 == null || !(!d8.l.N(str2))) {
                        str = String.valueOf(str2);
                    } else {
                        Pattern compile = Pattern.compile("(\\G(?!^)|^[^@]{2})[^@](?=[^@]{2,}@)");
                        k.e(compile, "compile(...)");
                        str = compile.matcher(str2).replaceAll("$1*");
                        k.e(str, "replaceAll(...)");
                    }
                    String k2 = c.k("Masukkan kode OTP yang sudah kami kirim ke email <b>", str, "</b>");
                    if (Build.VERSION.SDK_INT >= 24) {
                        spanned = Html.fromHtml(String.valueOf(k2), 63);
                    } else {
                        spanned = Html.fromHtml(String.valueOf(k2));
                    }
                    xVar4.f16771A.setText(spanned);
                    C1007x xVar5 = this.f17686C;
                    if (xVar5 != null) {
                        xVar5.x.setVisibility(0);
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
        this.f17689F = new H5.b(this, "Mengirim ulang OTP");
        r().f20594d.d(this, new i(new n(this, 0), 23));
        r().f20595e.d(this, new i(new n(this, 1), 23));
        r().f20596f.d(this, new i(new n(this, 2), 23));
        r().f20598h.d(this, new i(new n(this, 3), 23));
        r().f20599i.d(this, new i(new n(this, 4), 23));
        r().j.d(this, new i(new n(this, 5), 23));
        C1007x xVar6 = this.f17686C;
        if (xVar6 != null) {
            xVar6.f16776y.setOnClickListener(new m(this, 0));
            C1007x xVar7 = this.f17686C;
            if (xVar7 != null) {
                xVar7.f16772t.setOnClickListener(new m(this, 1));
                C1007x xVar8 = this.f17686C;
                if (xVar8 != null) {
                    xVar8.f16774v.setOnClickListener(new m(this, 2));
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

    public final void t() {
        try {
            h hVar = new h(this, 9);
            Timer timer = new Timer(false);
            this.f17691H = timer;
            timer.schedule(hVar, 0, 1000);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
