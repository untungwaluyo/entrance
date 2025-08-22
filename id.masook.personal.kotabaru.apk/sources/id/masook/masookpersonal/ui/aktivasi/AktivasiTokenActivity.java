package id.masook.masookpersonal.ui.aktivasi;

import A6.i;
import D8.a;
import H7.j;
import M5.b;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.Z;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import dagger.android.support.DaggerAppCompatActivity;
import k6.C1370f;
import k6.C1371g;
import k6.C1372h;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class AktivasiTokenActivity extends DaggerAppCompatActivity {

    /* renamed from: F  reason: collision with root package name */
    public static final /* synthetic */ int f17656F = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17657B;

    /* renamed from: C  reason: collision with root package name */
    public a f17658C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17659D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17660E = new j(new C1371g(this, 0));

    public final void onCreate(Bundle bundle) {
        Spanned spanned;
        j jVar = this.f17660E;
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                b bVar = this.f17657B;
                if (bVar != null) {
                    bVar.t(C1393f.m(this));
                    b bVar2 = this.f17657B;
                    if (bVar2 != null) {
                        bVar2.t(C1393f.m(this));
                        a m4 = a.m(getLayoutInflater());
                        this.f17658C = m4;
                        setContentView((View) (ScrollView) m4.f671c);
                        a aVar = this.f17658C;
                        if (aVar != null) {
                            TextView textView = (TextView) aVar.f674f;
                            if (Build.VERSION.SDK_INT >= 24) {
                                spanned = Html.fromHtml("Silahkan melakukan aktivasi <b>akun pengguna</b> dengan memasukkan <b>kode token</b> yang telah Anda dapat dari instansi Anda. Atau hubungi Admin / Operator instansi Anda untuk informasi lebih lanjut.", 63);
                            } else {
                                spanned = Html.fromHtml("Silahkan melakukan aktivasi <b>akun pengguna</b> dengan memasukkan <b>kode token</b> yang telah Anda dapat dari instansi Anda. Atau hubungi Admin / Operator instansi Anda untuk informasi lebih lanjut.");
                            }
                            textView.setText(spanned);
                            ((C1370f) jVar.getValue()).f20252d.d(this, new i(new C1372h(this, 0), 19));
                            ((C1370f) jVar.getValue()).f20253e.d(this, new i(new C1372h(this, 1), 19));
                            a aVar2 = this.f17658C;
                            if (aVar2 != null) {
                                ((CircularProgressButton) aVar2.f672d).setOnClickListener(new k6.i(this, 0));
                                a aVar3 = this.f17658C;
                                if (aVar3 != null) {
                                    ((TextView) aVar3.f670b).setOnClickListener(new k6.i(this, 1));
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
                    k.m("sessionManager");
                    throw null;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.f17658C;
        if (aVar != null) {
            ((CircularProgressButton) aVar.f672d).dispose();
        } else {
            k.m("binding");
            throw null;
        }
    }
}
