package id.masook.masookpersonal.ui.auth;

import H7.j;
import K.e;
import L8.d;
import M5.b;
import M5.c;
import M6.h;
import Y6.a;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Z;
import com.google.android.material.textfield.TextInputEditText;
import d0.C0829c;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C0995k;
import id.masook.masookpersonal.util.connection.ConnectionService;
import id.masook.personal.kotabaru.R;
import java.util.Timer;
import kotlin.jvm.internal.k;
import l1.C1393f;
import l6.C1399a;
import l6.i;
import y1.C1868e;

public final class LoginActivity extends DaggerAppCompatActivity {

    /* renamed from: J  reason: collision with root package name */
    public static final /* synthetic */ int f17661J = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17662B;

    /* renamed from: C  reason: collision with root package name */
    public c f17663C;

    /* renamed from: D  reason: collision with root package name */
    public C0995k f17664D;

    /* renamed from: E  reason: collision with root package name */
    public Z f17665E;

    /* renamed from: F  reason: collision with root package name */
    public final j f17666F = new j(new C1399a(this, 0));

    /* renamed from: G  reason: collision with root package name */
    public boolean f17667G = true;

    /* renamed from: H  reason: collision with root package name */
    public final Handler f17668H = new Handler(Looper.getMainLooper());

    /* renamed from: I  reason: collision with root package name */
    public Timer f17669I;

    public final void onCreate(Bundle bundle) {
        Spanned spanned;
        j jVar = this.f17666F;
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0995k.f16625A;
        C0995k kVar = (C0995k) C0829c.b(layoutInflater, R.layout.activity_login, (ViewGroup) null, false);
        this.f17664D = kVar;
        if (kVar != null) {
            setContentView(kVar.f15545i);
            try {
                if (C1393f.v(this)) {
                    b bVar = this.f17662B;
                    if (bVar != null) {
                        bVar.t(C1393f.m(this));
                        if (this.f17664D != null) {
                            i iVar = (i) jVar.getValue();
                            C0995k kVar2 = this.f17664D;
                            if (kVar2 != null) {
                                kVar2.E(this);
                                b bVar2 = this.f17662B;
                                if (bVar2 != null) {
                                    SharedPreferences.Editor edit = bVar2.f4130c.edit();
                                    edit.putBoolean("popupInfoLayananStatus", false);
                                    edit.apply();
                                    this.f17667G = getIntent().getBooleanExtra("internetAvailability", true);
                                    startService(new Intent(this, ConnectionService.class));
                                    C0995k kVar3 = this.f17664D;
                                    if (kVar3 != null) {
                                        kVar3.f16626t.setOnClickListener(new l6.b(this, 0));
                                        if (getIntent().hasExtra("extra_ptk_id")) {
                                            C0995k kVar4 = this.f17664D;
                                            if (kVar4 != null) {
                                                TextInputEditText textInputEditText = kVar4.f16628v;
                                                String stringExtra = getIntent().getStringExtra("extra_ptk_id");
                                                textInputEditText.setText(stringExtra + "@siap.id");
                                                C0995k kVar5 = this.f17664D;
                                                if (kVar5 != null) {
                                                    kVar5.f16628v.setEnabled(false);
                                                } else {
                                                    k.m("binding");
                                                    throw null;
                                                }
                                            } else {
                                                k.m("binding");
                                                throw null;
                                            }
                                        }
                                        ((i) jVar.getValue()).f20465d.d(this, new A6.i(new l6.c(this, 0), 20));
                                        ((i) jVar.getValue()).f20466e.d(this, new A6.i(new l6.c(this, 1), 20));
                                        C0995k kVar6 = this.f17664D;
                                        if (kVar6 != null) {
                                            kVar6.x.setOnClickListener(new l6.b(this, 1));
                                            if (l.D("kotabaru", "simpatika", false)) {
                                                C0995k kVar7 = this.f17664D;
                                                if (kVar7 != null) {
                                                    kVar7.f16629w.setVisibility(8);
                                                } else {
                                                    k.m("binding");
                                                    throw null;
                                                }
                                            } else {
                                                String hexString = Integer.toHexString(e.c(getApplicationContext(), R.color.colorPrimary));
                                                k.e(hexString, "toHexString(...)");
                                                String substring = hexString.substring(2);
                                                k.e(substring, "substring(...)");
                                                C0995k kVar8 = this.f17664D;
                                                if (kVar8 != null) {
                                                    TextView textView = kVar8.f16629w;
                                                    if (Build.VERSION.SDK_INT >= 24) {
                                                        spanned = Html.fromHtml("<font color=\"#000000\">Belum aktivasi ?</font> <font color=\"#" + substring + "\">Aktivasi Sekarang</font>", 63);
                                                    } else {
                                                        spanned = Html.fromHtml("<font color=\"#000000\">Belum aktivasi ?</font> <font color=\"#" + substring + "\">Aktivasi Sekarang</font>");
                                                    }
                                                    textView.setText(spanned);
                                                    C0995k kVar9 = this.f17664D;
                                                    if (kVar9 != null) {
                                                        kVar9.f16629w.setVisibility(0);
                                                    } else {
                                                        k.m("binding");
                                                        throw null;
                                                    }
                                                } else {
                                                    k.m("binding");
                                                    throw null;
                                                }
                                            }
                                            C0995k kVar10 = this.f17664D;
                                            if (kVar10 != null) {
                                                kVar10.f16629w.setOnClickListener(new l6.b(this, 2));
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
                                    k.m("sessionManager");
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
                        k.m("sessionManager");
                        throw null;
                    }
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
        Timer timer = this.f17669I;
        if (timer != null) {
            timer.cancel();
        }
        C0995k kVar = this.f17664D;
        if (kVar != null) {
            kVar.f16626t.dispose();
        } else {
            k.m("binding");
            throw null;
        }
    }

    @L8.j
    public final void onInternetEvent(a aVar) {
        if (aVar != null) {
            this.f17667G = aVar.f6559a;
            U8.a.f5785a.getClass();
            C1868e.g(new Object[0]);
        }
    }

    public final void onPause() {
        super.onPause();
        Timer timer = this.f17669I;
        if (timer != null) {
            timer.cancel();
        }
    }

    public final void onResume() {
        super.onResume();
        h hVar = new h(this, 8);
        Timer timer = new Timer(false);
        this.f17669I = timer;
        timer.schedule(hVar, 5000, 5000);
    }

    public final void onStart() {
        super.onStart();
        d.b().i(this);
    }

    public final void onStop() {
        super.onStop();
        d.b().k(this);
    }
}
