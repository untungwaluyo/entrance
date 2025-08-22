package H0;

import V.C0192b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

public final class p0 extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final q0 f1758a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakHashMap f1759b = new WeakHashMap();

    public p0(q0 q0Var) {
        this.f1758a = q0Var;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0192b bVar = (C0192b) this.f1759b.get(view);
        if (bVar != null) {
            return bVar.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        C0192b bVar = (C0192b) this.f1759b.get(view);
        if (bVar != null) {
            return bVar.getAccessibilityNodeProvider(view);
        }
        return super.getAccessibilityNodeProvider(view);
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0192b bVar = (C0192b) this.f1759b.get(view);
        if (bVar != null) {
            bVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        q0 q0Var = this.f1758a;
        if (!q0Var.f1767a.N()) {
            RecyclerView recyclerView = q0Var.f1767a;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().W(view, accessibilityNodeInfoCompat);
                C0192b bVar = (C0192b) this.f1759b.get(view);
                if (bVar != null) {
                    bVar.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                    return;
                } else {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                    return;
                }
            }
        }
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C0192b bVar = (C0192b) this.f1759b.get(view);
        if (bVar != null) {
            bVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0192b bVar = (C0192b) this.f1759b.get(viewGroup);
        if (bVar != null) {
            return bVar.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        q0 q0Var = this.f1758a;
        if (!q0Var.f1767a.N()) {
            RecyclerView recyclerView = q0Var.f1767a;
            if (recyclerView.getLayoutManager() != null) {
                C0192b bVar = (C0192b) this.f1759b.get(view);
                if (bVar != null) {
                    if (bVar.performAccessibilityAction(view, i6, bundle)) {
                        return true;
                    }
                } else if (super.performAccessibilityAction(view, i6, bundle)) {
                    return true;
                }
                e0 e0Var = recyclerView.getLayoutManager().f1598b.f7758c;
                return false;
            }
        }
        return super.performAccessibilityAction(view, i6, bundle);
    }

    public final void sendAccessibilityEvent(View view, int i6) {
        C0192b bVar = (C0192b) this.f1759b.get(view);
        if (bVar != null) {
            bVar.sendAccessibilityEvent(view, i6);
        } else {
            super.sendAccessibilityEvent(view, i6);
        }
    }

    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        C0192b bVar = (C0192b) this.f1759b.get(view);
        if (bVar != null) {
            bVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
