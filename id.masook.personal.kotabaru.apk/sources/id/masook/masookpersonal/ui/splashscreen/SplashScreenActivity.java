package id.masook.masookpersonal.ui.splashscreen;

import A6.f;
import A6.i;
import H7.g;
import H7.j;
import L7.d;
import M5.b;
import V2.n;
import W6.a;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Z;
import dagger.android.support.DaggerAppCompatActivity;
import f8.C0966w;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.onboarding.OnBoardingActivity;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class SplashScreenActivity extends DaggerAppCompatActivity {

    /* renamed from: H  reason: collision with root package name */
    public static final /* synthetic */ int f17929H = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17930B;

    /* renamed from: C  reason: collision with root package name */
    public n f17931C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17932D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17933E = new j(new f(this, 15));

    /* renamed from: F  reason: collision with root package name */
    public boolean f17934F;

    /* renamed from: G  reason: collision with root package name */
    public final long f17935G = 1000;

    public final void onCreate(Bundle bundle) {
        j jVar = this.f17933E;
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                b bVar = this.f17930B;
                if (bVar != null) {
                    bVar.t(C1393f.m(this));
                    n n5 = n.n(getLayoutInflater());
                    this.f17931C = n5;
                    setContentView((View) (ConstraintLayout) n5.f5930b);
                    Context applicationContext = getApplicationContext();
                    k.e(applicationContext, "getApplicationContext(...)");
                    this.f17934F = a.f(applicationContext);
                    b bVar2 = this.f17930B;
                    if (bVar2 != null) {
                        bVar2.n("0");
                        Object unused = C0966w.u(L7.j.f3822a, new T6.b(this, (d) null));
                        ((T6.d) jVar.getValue()).f5510d.d(this, new i(new T6.a(this, 0), 14));
                        ((T6.d) jVar.getValue()).f5511e.d(this, new i(new T6.a(this, 1), 14));
                        try {
                            n nVar = this.f17931C;
                            if (nVar != null) {
                                ((TextView) nVar.f5931c).setVisibility(0);
                                n nVar2 = this.f17931C;
                                if (nVar2 != null) {
                                    ((TextView) nVar2.f5931c).setText("Versi 1.36");
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } catch (Exception e9) {
                            e9.printStackTrace();
                        }
                    } else {
                        k.m("sessionManager");
                        throw null;
                    }
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void r() {
        b bVar = this.f17930B;
        if (bVar != null) {
            if (bVar.f4130c.getBoolean("finishGuide", false)) {
                startActivity(V3.b.f(this, MainActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(this.f17934F))}));
            } else {
                startActivity(V3.b.f(this, OnBoardingActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(this.f17934F))}));
            }
            finish();
            return;
        }
        k.m("sessionManager");
        throw null;
    }
}
