package p;

import A3.w;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

public final class F implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f21668a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ G f21669b;

    public F(G g5, w wVar) {
        this.f21669b = g5;
        this.f21668a = wVar;
    }

    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f21669b.f21682H.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f21668a);
        }
    }
}
