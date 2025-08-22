package id.masook.masookpersonal.ui.aktivasi;

import A6.i;
import H7.j;
import M5.b;
import android.content.Intent;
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
import g6.C0981a;
import k6.C1365a;
import k6.C1366b;
import k6.C1367c;
import k6.C1370f;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class AktivasiAkunActivity extends DaggerAppCompatActivity {

    /* renamed from: G  reason: collision with root package name */
    public static final /* synthetic */ int f17650G = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17651B;

    /* renamed from: C  reason: collision with root package name */
    public C0981a f17652C;

    /* renamed from: D  reason: collision with root package name */
    public Z f17653D;

    /* renamed from: E  reason: collision with root package name */
    public final j f17654E = new j(new C1367c(this, 0));

    /* renamed from: F  reason: collision with root package name */
    public String f17655F = "";

    public final void onCreate(Bundle bundle) {
        String str;
        Spanned spanned;
        Spanned spanned2;
        j jVar = this.f17654E;
        super.onCreate(bundle);
        try {
            if (C1393f.v(this)) {
                b bVar = this.f17651B;
                if (bVar != null) {
                    bVar.t(C1393f.m(this));
                    C0981a c9 = C0981a.c(getLayoutInflater());
                    this.f17652C = c9;
                    setContentView((View) (ScrollView) c9.f16517e);
                    Intent intent = getIntent();
                    if (intent != null) {
                        str = intent.getStringExtra("tokenAktivasi");
                    } else {
                        str = null;
                    }
                    this.f17655F = str;
                    C0981a aVar = this.f17652C;
                    if (aVar != null) {
                        TextView textView = (TextView) aVar.f16513a;
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 24) {
                            spanned = Html.fromHtml("Silahkan memasukkan <b>Username</b> dan <b>Kata Sandi</b> untuk selanjutnya dapat Anda gunakan login.", 63);
                        } else {
                            spanned = Html.fromHtml("Silahkan memasukkan <b>Username</b> dan <b>Kata Sandi</b> untuk selanjutnya dapat Anda gunakan login.");
                        }
                        textView.setText(spanned);
                        C0981a aVar2 = this.f17652C;
                        if (aVar2 != null) {
                            TextView textView2 = (TextView) aVar2.f16516d;
                            if (i6 >= 24) {
                                spanned2 = Html.fromHtml("Anda telah <b>berhasil</b> melakukan proses Aktivasi akun Anda. Silahkan <b>Kembali ke halaman login</b> untuk melakukan login dan menikmati fitur-fitur dari Kami.", 63);
                            } else {
                                spanned2 = Html.fromHtml("Anda telah <b>berhasil</b> melakukan proses Aktivasi akun Anda. Silahkan <b>Kembali ke halaman login</b> untuk melakukan login dan menikmati fitur-fitur dari Kami.");
                            }
                            textView2.setText(spanned2);
                            ((C1370f) jVar.getValue()).f20255g.d(this, new i(new C1365a(this, 0), 18));
                            ((C1370f) jVar.getValue()).f20256h.d(this, new i(new C1365a(this, 1), 18));
                            C0981a aVar3 = this.f17652C;
                            if (aVar3 != null) {
                                ((CircularProgressButton) aVar3.f16518f).setOnClickListener(new C1366b(this, 0));
                                C0981a aVar4 = this.f17652C;
                                if (aVar4 != null) {
                                    ((TextView) aVar4.f16515c).setOnClickListener(new C1366b(this, 1));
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
                    k.m("sessionManager");
                    throw null;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
