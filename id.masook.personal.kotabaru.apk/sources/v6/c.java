package V6;

import I4.w;
import M6.h;
import androidx.appcompat.widget.AppCompatButton;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import java.util.Timer;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6146a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebviewActivity f6147b;

    public /* synthetic */ c(WebviewActivity webviewActivity, int i6) {
        this.f6146a = i6;
        this.f6147b = webviewActivity;
    }

    public final void run() {
        switch (this.f6146a) {
            case 0:
                WebviewActivity webviewActivity = this.f6147b;
                w wVar = webviewActivity.f17942D;
                if (wVar != null) {
                    ((AppCompatButton) wVar.f2683b).setVisibility(0);
                    h hVar = new h(webviewActivity, 4);
                    Timer timer = new Timer(false);
                    webviewActivity.f17945G = timer;
                    timer.schedule(hVar, 1000, 1000);
                    return;
                }
                k.m("binding");
                throw null;
            default:
                WebviewActivity webviewActivity2 = this.f6147b;
                int i6 = webviewActivity2.f17943E;
                if (i6 > 0) {
                    int i9 = i6 - 1;
                    webviewActivity2.f17943E = i9;
                    w wVar2 = webviewActivity2.f17942D;
                    if (wVar2 != null) {
                        ((AppCompatButton) wVar2.f2683b).setText(A1.c.g(i9, "(", ") Tutup"));
                        return;
                    }
                    k.m("binding");
                    throw null;
                }
                webviewActivity2.u();
                return;
        }
    }
}
