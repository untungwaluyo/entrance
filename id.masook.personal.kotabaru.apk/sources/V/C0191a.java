package V;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.List;

/* renamed from: V.a  reason: case insensitive filesystem */
public final class C0191a extends View.AccessibilityDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final C0192b f5821a;

    public C0191a(C0192b bVar) {
        this.f5821a = bVar;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.f5821a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProviderCompat accessibilityNodeProvider = this.f5821a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return (AccessibilityNodeProvider) accessibilityNodeProvider.e();
        }
        return null;
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f5821a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfoCompat F02 = AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo);
        F02.u0(ViewCompat.L(view));
        F02.l0(ViewCompat.G(view));
        F02.q0(ViewCompat.i(view));
        F02.A0(ViewCompat.A(view));
        this.f5821a.onInitializeAccessibilityNodeInfo(view, F02);
        F02.e(accessibilityNodeInfo.getText(), view);
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> actionList = C0192b.getActionList(view);
        for (int i6 = 0; i6 < actionList.size(); i6++) {
            F02.b(actionList.get(i6));
        }
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f5821a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f5821a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        return this.f5821a.performAccessibilityAction(view, i6, bundle);
    }

    public final void sendAccessibilityEvent(View view, int i6) {
        this.f5821a.sendAccessibilityEvent(view, i6);
    }

    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.f5821a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
