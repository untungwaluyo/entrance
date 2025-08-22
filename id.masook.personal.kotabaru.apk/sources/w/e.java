package W;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.ArrayList;
import java.util.List;

public class e extends AccessibilityNodeProvider {

    /* renamed from: a  reason: collision with root package name */
    public final AccessibilityNodeProviderCompat f6156a;

    public e(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
        this.f6156a = accessibilityNodeProviderCompat;
    }

    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
        AccessibilityNodeInfoCompat b9 = this.f6156a.b(i6);
        if (b9 == null) {
            return null;
        }
        return b9.E0();
    }

    public final List findAccessibilityNodeInfosByText(String str, int i6) {
        List<AccessibilityNodeInfoCompat> c9 = this.f6156a.c(str, i6);
        if (c9 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = c9.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(c9.get(i9).E0());
        }
        return arrayList;
    }

    public final AccessibilityNodeInfo findFocus(int i6) {
        AccessibilityNodeInfoCompat d9 = this.f6156a.d(i6);
        if (d9 == null) {
            return null;
        }
        return d9.E0();
    }

    public final boolean performAction(int i6, int i9, Bundle bundle) {
        return this.f6156a.f(i6, i9, bundle);
    }
}
