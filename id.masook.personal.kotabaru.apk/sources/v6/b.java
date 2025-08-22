package V6;

import L5.g;
import android.view.View;
import d8.l;
import id.masook.masookpersonal.ui.webview.WebviewActivity;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6144a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebviewActivity f6145b;

    public /* synthetic */ b(WebviewActivity webviewActivity, int i6) {
        this.f6144a = i6;
        this.f6145b = webviewActivity;
    }

    public final void onClick(View view) {
        g g5;
        Integer num;
        WebviewActivity webviewActivity = this.f6145b;
        switch (this.f6144a) {
            case 0:
                int i6 = WebviewActivity.f17939J;
                String string = webviewActivity.r().f4130c.getString("kuesionerReffSource", "");
                if ((string != null && !l.N(string)) || (g5 = webviewActivity.r().g()) == null || (num = g5.f3774i) == null || num.intValue() != 1) {
                    if (webviewActivity.f17947I == 2) {
                        webviewActivity.s();
                        return;
                    } else {
                        webviewActivity.v();
                        return;
                    }
                } else {
                    return;
                }
            default:
                int i9 = WebviewActivity.f17939J;
                webviewActivity.u();
                return;
        }
    }
}
