package m5;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.microsoft.clarity.k.L;
import com.microsoft.clarity.k.z;

/* renamed from: m5.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1413b implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebView f20562a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L f20563b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z f20564c;

    public /* synthetic */ C1413b(WebView webView, L l5, z zVar) {
        this.f20562a = webView;
        this.f20563b = l5;
        this.f20564c = zVar;
    }

    public final void onReceiveValue(Object obj) {
        L.a(this.f20562a, this.f20563b, this.f20564c, (String) obj);
    }
}
