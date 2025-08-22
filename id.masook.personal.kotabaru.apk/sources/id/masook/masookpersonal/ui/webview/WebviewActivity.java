package id.masook.masookpersonal.ui.webview;

import I4.w;
import L5.g;
import M5.b;
import M5.c;
import V6.a;
import V6.e;
import V6.f;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;
import id.masook.personal.kotabaru.R;
import java.util.Timer;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class WebviewActivity extends DaggerAppCompatActivity {

    /* renamed from: J  reason: collision with root package name */
    public static final /* synthetic */ int f17939J = 0;

    /* renamed from: B  reason: collision with root package name */
    public b f17940B;

    /* renamed from: C  reason: collision with root package name */
    public c f17941C;

    /* renamed from: D  reason: collision with root package name */
    public w f17942D;

    /* renamed from: E  reason: collision with root package name */
    public int f17943E = 5;

    /* renamed from: F  reason: collision with root package name */
    public final Handler f17944F = new Handler(Looper.getMainLooper());

    /* renamed from: G  reason: collision with root package name */
    public Timer f17945G;

    /* renamed from: H  reason: collision with root package name */
    public String f17946H = "";

    /* renamed from: I  reason: collision with root package name */
    public int f17947I = 1;

    public final void onBackPressed() {
        g g5;
        Integer num;
        String string = r().f4130c.getString("kuesionerReffSource", "");
        if ((string != null && !l.N(string)) || (g5 = r().g()) == null || (num = g5.f3774i) == null || num.intValue() != 1) {
            if (this.f17947I == 2) {
                s();
                super.onBackPressed();
                return;
            }
            v();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_webview, (ViewGroup) null, false);
        int i6 = R.id.btnTutup;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnTutup);
        if (appCompatButton != null) {
            i6 = R.id.clHeaderWebview;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clHeaderWebview)) != null) {
                i6 = R.id.ivCloseKuesioner;
                ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.ivCloseKuesioner);
                if (imageView != null) {
                    i6 = R.id.pbLoading;
                    ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pbLoading);
                    if (progressBar != null) {
                        i6 = R.id.webView;
                        WebView webView = (WebView) C0540e2.n(inflate, R.id.webView);
                        if (webView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                            this.f17942D = new w(constraintLayout, appCompatButton, imageView, progressBar, webView, 19);
                            setContentView((View) constraintLayout);
                            try {
                                if (C1393f.v(this)) {
                                    r().t(C1393f.m(this));
                                    t();
                                    return;
                                }
                                return;
                            } catch (Exception e9) {
                                e9.printStackTrace();
                                return;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void onDestroy() {
        super.onDestroy();
        r().v("");
        r().u((g) null);
    }

    public final b r() {
        b bVar = this.f17940B;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void s() {
        Intent f9 = V3.b.f(this, MainActivity.class, new H7.g[0]);
        f9.addFlags(32768);
        f9.addFlags(268435456);
        startActivity(f9);
        overridePendingTransition(R.anim.slide_up_exit, R.anim.slide_up_enter);
    }

    public final void t() {
        String str;
        Integer num;
        g g5 = r().g();
        if (!(g5 == null || (num = g5.f3774i) == null || num.intValue() != 1)) {
            w wVar = this.f17942D;
            if (wVar != null) {
                ((ImageView) wVar.f2684c).setVisibility(8);
            } else {
                k.m("binding");
                throw null;
            }
        }
        w wVar2 = this.f17942D;
        if (wVar2 != null) {
            WebView webView = (WebView) wVar2.f2686e;
            webView.getSettings().setJavaScriptEnabled(true);
            g g9 = r().g();
            if (g9 != null) {
                str = g9.f3772g;
            } else {
                str = null;
            }
            c cVar = this.f17941C;
            if (cVar != null) {
                webView.loadUrl(str + "&token=" + cVar.a());
                webView.addJavascriptInterface(new e(this), "Subsciribe");
                webView.setWebViewClient(new f(this));
                w wVar3 = this.f17942D;
                if (wVar3 != null) {
                    ((ImageView) wVar3.f2684c).setOnClickListener(new V6.b(this, 0));
                    w wVar4 = this.f17942D;
                    if (wVar4 != null) {
                        ((AppCompatButton) wVar4.f2683b).setOnClickListener(new V6.b(this, 1));
                        return;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            }
            k.m("tokenHolder");
            throw null;
        }
        k.m("binding");
        throw null;
    }

    public final void u() {
        Integer num;
        Timer timer = this.f17945G;
        if (timer != null) {
            timer.cancel();
        }
        String string = r().f4130c.getString("kuesionerReffSource", "");
        if (string == null || l.N(string)) {
            g g5 = r().g();
            if (g5 == null || (num = g5.j) == null || num.intValue() != 1) {
                s();
                return;
            }
            r().u((g) null);
            V3.b.D(this, PresensiRebuildActivity.class, new H7.g[]{new H7.g("internetAvailability", Boolean.TRUE)});
            overridePendingTransition(R.anim.slide_up_enter, R.anim.slide_up_exit);
            finish();
            return;
        }
        s();
    }

    public final void v() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.layout_close_kuesioner);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View findViewById = dialog.findViewById(R.id.btnSetujuClose);
        k.e(findViewById, "findViewById(...)");
        View findViewById2 = dialog.findViewById(R.id.btnBatalClose);
        k.e(findViewById2, "findViewById(...)");
        View findViewById3 = dialog.findViewById(R.id.imgCloseKuesioner);
        k.e(findViewById3, "findViewById(...)");
        dialog.show();
        ((Button) findViewById).setOnClickListener(new N6.l(dialog, this, 1));
        ((Button) findViewById2).setOnClickListener(new a(dialog, 0));
        ((ImageView) findViewById3).setOnClickListener(new a(dialog, 1));
    }
}
