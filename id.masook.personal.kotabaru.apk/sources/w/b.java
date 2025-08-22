package W;

import C0.a;
import K3.k;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import androidx.core.view.ViewCompat;
import w.C1807a;

public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final a f6155a;

    public b(a aVar) {
        this.f6155a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f6155a.equals(((b) obj).f6155a);
    }

    public final int hashCode() {
        return this.f6155a.hashCode();
    }

    public final void onTouchExplorationStateChanged(boolean z9) {
        int i6;
        k kVar = (k) this.f6155a.f511b;
        AutoCompleteTextView autoCompleteTextView = kVar.f3437h;
        if (autoCompleteTextView != null && !C1807a.p(autoCompleteTextView)) {
            if (z9) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            ViewCompat.j0(kVar.f3479d, i6);
        }
    }
}
