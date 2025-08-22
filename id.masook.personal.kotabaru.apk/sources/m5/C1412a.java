package m5;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.microsoft.clarity.k.A;

/* renamed from: m5.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1412a implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebView f20560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f20561b;

    public /* synthetic */ C1412a(WebView webView, String str) {
        this.f20560a = webView;
        this.f20561b = str;
    }

    public final void onReceiveValue(Object obj) {
        A.a(this.f20560a, this.f20561b, (String) obj);
    }
}
