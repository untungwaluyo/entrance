package V6;

import L7.d;
import L7.j;
import android.webkit.JavascriptInterface;
import d8.l;
import f8.C0966w;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebviewActivity f6150a;

    public e(WebviewActivity webviewActivity) {
        this.f6150a = webviewActivity;
    }

    @JavascriptInterface
    public final void onSuccessMessage(String str) {
        k.f(str, "html");
        WebviewActivity webviewActivity = this.f6150a;
        if (l.D(webviewActivity.f17946H, "kuesioner-sukses", false) || l.D(webviewActivity.f17946H, "kuesioner-gagal", false)) {
            webviewActivity.f17947I++;
            Object unused = C0966w.u(j.f3822a, new d(webviewActivity, (d) null));
        }
    }
}
