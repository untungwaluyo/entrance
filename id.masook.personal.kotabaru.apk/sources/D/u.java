package d;

import android.window.OnBackInvokedCallback;
import i.C1097x;
import z3.b;

public final /* synthetic */ class u implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15515a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15516b;

    public /* synthetic */ u(Object obj, int i6) {
        this.f15515a = i6;
        this.f15516b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f15515a) {
            case 0:
                ((t) this.f15516b).invoke();
                return;
            case 1:
                ((C1097x) this.f15516b).D();
                return;
            case 2:
                ((Runnable) this.f15516b).run();
                return;
            default:
                ((b) this.f15516b).b();
                return;
        }
    }
}
