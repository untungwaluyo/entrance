package id.masook.masookpersonal.ui.auth.lupaKataSandi;

import B6.a;
import M5.b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.C1006w;
import id.masook.personal.kotabaru.R;
import l1.C1393f;
import m6.k;

public final class SuccessBuatSandiBaruActivity extends AppCompatActivity {

    /* renamed from: C  reason: collision with root package name */
    public static final /* synthetic */ int f17681C = 0;

    /* renamed from: A  reason: collision with root package name */
    public b f17682A;

    /* renamed from: B  reason: collision with root package name */
    public C1006w f17683B;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                b bVar = this.f17682A;
                if (bVar != null) {
                    bVar.t(C1393f.m(this));
                    View inflate = getLayoutInflater().inflate(R.layout.activity_success_buat_sandi_baru, (ViewGroup) null, false);
                    AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnLogin);
                    if (appCompatButton != null) {
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) inflate;
                        this.f17683B = new C1006w(linearLayoutCompat, appCompatButton);
                        setContentView((View) linearLayoutCompat);
                        C1006w wVar = this.f17683B;
                        if (wVar != null) {
                            ((AppCompatButton) wVar.f16763a).setOnClickListener(new a(this, 18));
                            k().a(this, new k(this));
                            return;
                        }
                        kotlin.jvm.internal.k.m("binding");
                        throw null;
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(R.id.btnLogin)));
                }
                kotlin.jvm.internal.k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
