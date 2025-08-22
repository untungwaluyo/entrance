package K3;

import C0.a;
import W.b;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import io.sentry.android.core.internal.util.h;
import o.B;
import o.e;

public final class n implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3450b;

    public /* synthetic */ n(Object obj, int i6) {
        this.f3449a = i6;
        this.f3450b = obj;
    }

    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f3449a) {
            case 0:
                p pVar = (p) this.f3450b;
                if (pVar.f3474u != null && (accessibilityManager = pVar.f3473t) != null && ViewCompat.H(pVar)) {
                    accessibilityManager.addTouchExplorationStateChangeListener(new b(pVar.f3474u));
                    return;
                }
                return;
            case 1:
                view.getViewTreeObserver().addOnDrawListener((h) this.f3450b);
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
            case 3:
                return;
            default:
                View view2 = (View) this.f3450b;
                view2.removeOnAttachStateChangeListener(this);
                ViewCompat.Z(view2);
                return;
        }
    }

    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f3449a) {
            case 0:
                p pVar = (p) this.f3450b;
                a aVar = pVar.f3474u;
                if (aVar != null && (accessibilityManager = pVar.f3473t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new b(aVar));
                    return;
                }
                return;
            case 1:
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
                e eVar = (e) this.f3450b;
                ViewTreeObserver viewTreeObserver = eVar.x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        eVar.x = view.getViewTreeObserver();
                    }
                    eVar.x.removeGlobalOnLayoutListener(eVar.f21027i);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 3:
                B b9 = (B) this.f3450b;
                ViewTreeObserver viewTreeObserver2 = b9.f20993o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        b9.f20993o = view.getViewTreeObserver();
                    }
                    b9.f20993o.removeGlobalOnLayoutListener(b9.f20988i);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            default:
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
