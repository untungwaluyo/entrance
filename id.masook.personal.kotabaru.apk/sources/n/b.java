package N;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;

public abstract class b {
    public static Icon a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    public static AccessibilityWindowInfo c() {
        return new AccessibilityWindowInfo();
    }

    public static void d(Window window, boolean z9) {
        int i6;
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z9) {
            i6 = systemUiVisibility & -257;
        } else {
            i6 = systemUiVisibility | 256;
        }
        decorView.setSystemUiVisibility(i6);
        window.setDecorFitsSystemWindows(z9);
    }

    public static void e(Window window, boolean z9) {
        window.setDecorFitsSystemWindows(z9);
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
