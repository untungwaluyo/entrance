package V;

import android.graphics.Rect;
import android.os.LocaleList;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.widget.TextView;
import android.window.BackEvent;
import kotlin.jvm.internal.k;

/* renamed from: V.w  reason: case insensitive filesystem */
public abstract class C0212w {
    public static AccessibilityNodeInfo.AccessibilityAction a() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float b(VelocityTracker velocityTracker, int i6) {
        return velocityTracker.getAxisVelocity(i6);
    }

    public static void c(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static LocaleList e(AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getLocales();
    }

    public static int f(ViewConfiguration viewConfiguration, int i6, int i9, int i10) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i6, i9, i10);
    }

    public static int g(ViewConfiguration viewConfiguration, int i6, int i9, int i10) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i6, i9, i10);
    }

    public static long h(AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getTransitionTimeMillis();
    }

    public static boolean i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static float j(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public static void k(TextView textView, int i6, float f9) {
        textView.setLineHeight(i6, f9);
    }

    public static int l(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public static float m(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public static float n(BackEvent backEvent) {
        k.f(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
