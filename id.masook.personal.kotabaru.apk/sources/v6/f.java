package V6;

import I4.w;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import kotlin.jvm.internal.k;

public final class f extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebviewActivity f6151a;

    public f(WebviewActivity webviewActivity) {
        this.f6151a = webviewActivity;
    }

    public final void onPageFinished(WebView webView, String str) {
        WebviewActivity webviewActivity = this.f6151a;
        w wVar = webviewActivity.f17942D;
        if (wVar != null) {
            ((ProgressBar) wVar.f2685d).setVisibility(8);
            webviewActivity.f17946H = String.valueOf(str);
            k.c(webView);
            webView.loadUrl("javascript:window.Subsciribe.onSuccessMessage('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');");
            super.onPageFinished(webView, str);
            return;
        }
        k.m("binding");
        throw null;
    }
}
