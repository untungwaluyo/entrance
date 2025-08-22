package id.masook.masookpersonal.ui.auth.lupaKataSandi;

import A6.i;
import H7.j;
import M5.b;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Z;
import d0.C0829c;
import dagger.android.support.DaggerAppCompatActivity;
import g6.C0992h;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import m6.C1418d;
import m6.C1419e;
import m6.C1420f;

public final class FormEmailResetPasswordActivity extends DaggerAppCompatActivity {

    /* renamed from: F  reason: collision with root package name */
    public static final /* synthetic */ int f17676F = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17677B;

    /* renamed from: C  reason: collision with root package name */
    public C0992h f17678C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17679D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17680E = new j(new C1418d(this, 0));

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i6 = C0992h.f16595y;
        C0992h hVar = (C0992h) C0829c.b(layoutInflater, R.layout.activity_form_email_reset_password, (ViewGroup) null, false);
        this.f17678C = hVar;
        if (hVar != null) {
            setContentView(hVar.f15545i);
            try {
                if (C1393f.v(this)) {
                    b bVar = this.f17677B;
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
        C0992h hVar = this.f17678C;
        if (hVar != null) {
            hVar.f16596t.dispose();
        } else {
            k.m("binding");
            throw null;
        }
    }

    public final void r() {
        j jVar = this.f17680E;
        ((m6.j) jVar.getValue()).f20594d.d(this, new i(new C1419e(this, 0), 22));
        ((m6.j) jVar.getValue()).f20595e.d(this, new i(new C1419e(this, 1), 22));
        ((m6.j) jVar.getValue()).f20596f.d(this, new i(new C1419e(this, 2), 22));
        C0992h hVar = this.f17678C;
        if (hVar != null) {
            hVar.f16596t.setOnClickListener(new C1420f(this, 0));
            C0992h hVar2 = this.f17678C;
            if (hVar2 != null) {
                hVar2.x.setOnClickListener(new C1420f(this, 1));
                C0992h hVar3 = this.f17678C;
                if (hVar3 != null) {
                    hVar3.f16598v.setOnClickListener(new C1420f(this, 2));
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
