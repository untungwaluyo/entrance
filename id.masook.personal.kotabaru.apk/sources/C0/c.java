package c0;

import android.graphics.Rect;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import b3.C0334A;
import java.util.Comparator;

public final class c implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f8924a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final Rect f8925b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final boolean f8926c;

    /* renamed from: d  reason: collision with root package name */
    public final C0334A f8927d;

    public c(boolean z9, C0334A a3) {
        this.f8926c = z9;
        this.f8927d = a3;
    }

    public final int compare(Object obj, Object obj2) {
        this.f8927d.getClass();
        Rect rect = this.f8924a;
        ((AccessibilityNodeInfoCompat) obj).k(rect);
        Rect rect2 = this.f8925b;
        ((AccessibilityNodeInfoCompat) obj2).k(rect2);
        int i6 = rect.top;
        int i9 = rect2.top;
        if (i6 < i9) {
            return -1;
        }
        if (i6 > i9) {
            return 1;
        }
        int i10 = rect.left;
        int i11 = rect2.left;
        boolean z9 = this.f8926c;
        if (i10 < i11) {
            if (z9) {
                return 1;
            }
            return -1;
        } else if (i10 <= i11) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            if (i12 < i13) {
                return -1;
            }
            if (i12 > i13) {
                return 1;
            }
            int i14 = rect.right;
            int i15 = rect2.right;
            if (i14 < i15) {
                if (z9) {
                    return 1;
                }
                return -1;
            } else if (i14 <= i15) {
                return 0;
            } else {
                if (z9) {
                    return -1;
                }
                return 1;
            }
        } else if (z9) {
            return -1;
        } else {
            return 1;
        }
    }
}
