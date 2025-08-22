package z3;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import d.u;
import java.util.Objects;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public OnBackInvokedCallback f24661a;

    public OnBackInvokedCallback a(b bVar) {
        Objects.requireNonNull(bVar);
        return new u(bVar, 3);
    }

    public void b(b bVar, View view, boolean z9) {
        OnBackInvokedDispatcher i6;
        int i9;
        if (this.f24661a == null && (i6 = view.findOnBackInvokedDispatcher()) != null) {
            OnBackInvokedCallback a3 = a(bVar);
            this.f24661a = a3;
            if (z9) {
                i9 = 1000000;
            } else {
                i9 = 0;
            }
            i6.registerOnBackInvokedCallback(i9, a3);
        }
    }

    public void c(View view) {
        OnBackInvokedDispatcher i6 = view.findOnBackInvokedDispatcher();
        if (i6 != null) {
            i6.unregisterOnBackInvokedCallback(this.f24661a);
            this.f24661a = null;
        }
    }
}
