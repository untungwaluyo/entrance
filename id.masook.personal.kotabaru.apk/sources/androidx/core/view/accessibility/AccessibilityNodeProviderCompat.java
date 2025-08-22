package androidx.core.view.accessibility;

import W.e;
import android.os.Build;
import android.os.Bundle;
import java.util.List;

public class AccessibilityNodeProviderCompat {

    /* renamed from: a  reason: collision with root package name */
    public final Object f7308a;

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f7308a = new e(this);
        } else {
            this.f7308a = new e(this);
        }
    }

    public void a(int i6, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
    }

    public AccessibilityNodeInfoCompat b(int i6) {
        return null;
    }

    public List<AccessibilityNodeInfoCompat> c(String str, int i6) {
        return null;
    }

    public AccessibilityNodeInfoCompat d(int i6) {
        return null;
    }

    public Object e() {
        return this.f7308a;
    }

    public boolean f(int i6, int i9, Bundle bundle) {
        return false;
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.f7308a = obj;
    }
}
