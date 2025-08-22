package o3;

import V.C0192b;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

/* renamed from: o3.e  reason: case insensitive filesystem */
public final class C1501e extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialButtonToggleGroup f21284a;

    public C1501e(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.f21284a = materialButtonToggleGroup;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        int i6;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        int i9 = MaterialButtonToggleGroup.f13884k;
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f21284a;
        if (view instanceof MaterialButton) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i10 >= materialButtonToggleGroup.getChildCount()) {
                    break;
                } else if (materialButtonToggleGroup.getChildAt(i10) == view) {
                    i6 = i11;
                    break;
                } else {
                    if ((materialButtonToggleGroup.getChildAt(i10) instanceof MaterialButton) && materialButtonToggleGroup.c(i10)) {
                        i11++;
                    }
                    i10++;
                }
            }
            accessibilityNodeInfoCompat.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(0, 1, i6, 1, false, ((MaterialButton) view).f13873C));
        }
        i6 = -1;
        accessibilityNodeInfoCompat.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(0, 1, i6, 1, false, ((MaterialButton) view).f13873C));
    }
}
