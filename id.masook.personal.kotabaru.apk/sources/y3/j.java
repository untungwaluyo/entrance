package y3;

import V.C0192b;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

public final class j extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24467a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f24468b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f24469c;

    public j(k kVar, int i6, boolean z9) {
        this.f24469c = kVar;
        this.f24467a = i6;
        this.f24468b = z9;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        int i6 = this.f24467a;
        int i9 = 0;
        int i10 = i6;
        while (true) {
            k kVar = this.f24469c;
            if (i9 < i6) {
                s sVar = kVar.f24473g;
                if (sVar.f24486e.c(i9) == 2 || sVar.f24486e.c(i9) == 3) {
                    i10--;
                }
                i9++;
            } else {
                kVar.getClass();
                accessibilityNodeInfoCompat.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(i10, 1, 1, 1, this.f24468b, view.isSelected()));
                return;
            }
        }
    }
}
