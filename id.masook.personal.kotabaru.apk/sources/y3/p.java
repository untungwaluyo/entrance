package y3;

import H0.q0;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.NavigationMenuView;

public final class p extends q0 {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s f24478c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(s sVar, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.f24478c = sVar;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        k kVar = this.f24478c.f24486e;
        int i6 = 0;
        int i9 = 0;
        while (true) {
            s sVar = kVar.f24473g;
            if (i6 < sVar.f24486e.f24470d.size()) {
                int c9 = sVar.f24486e.c(i6);
                if (c9 == 0 || c9 == 1) {
                    i9++;
                }
                i6++;
            } else {
                accessibilityNodeInfoCompat.d0(AccessibilityNodeInfoCompat.CollectionInfoCompat.a(i9, 1, false));
                return;
            }
        }
    }
}
