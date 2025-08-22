package com.facebook.stetho.common.android;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.Spinner;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;

public final class AccessibilityUtil {
    private AccessibilityUtil() {
    }

    public static boolean hasFocusableAncestor(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, View view) {
        if (accessibilityNodeInfoCompat == null || view == null) {
            return false;
        }
        ViewParent y8 = ViewCompat.y(view);
        if (!(y8 instanceof View)) {
            return false;
        }
        AccessibilityNodeInfoCompat P9 = AccessibilityNodeInfoCompat.P();
        try {
            ViewCompat.Q((View) y8, P9);
            if (P9 == null) {
                return false;
            }
            if (isAccessibilityFocusable(P9, (View) y8)) {
                P9.T();
                return true;
            } else if (hasFocusableAncestor(P9, (View) y8)) {
                P9.T();
                return true;
            } else {
                P9.T();
                return false;
            }
        } finally {
            P9.T();
        }
    }

    public static boolean hasNonActionableSpeakingDescendants(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, View view) {
        if (!(accessibilityNodeInfoCompat == null || view == null || !(view instanceof ViewGroup))) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt != null) {
                    AccessibilityNodeInfoCompat P9 = AccessibilityNodeInfoCompat.P();
                    try {
                        ViewCompat.Q(childAt, P9);
                        if (!isAccessibilityFocusable(P9, childAt)) {
                            if (isSpeakingNode(P9, childAt)) {
                                P9.T();
                                return true;
                            }
                        }
                    } finally {
                        P9.T();
                    }
                }
            }
        }
        return false;
    }

    public static boolean hasText(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (accessibilityNodeInfoCompat == null) {
            return false;
        }
        if (!TextUtils.isEmpty(accessibilityNodeInfoCompat.v()) || !TextUtils.isEmpty(accessibilityNodeInfoCompat.p())) {
            return true;
        }
        return false;
    }

    public static boolean isAccessibilityFocusable(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, View view) {
        if (accessibilityNodeInfoCompat == null || view == null || !accessibilityNodeInfoCompat.O()) {
            return false;
        }
        if (isActionableForAccessibility(accessibilityNodeInfoCompat)) {
            return true;
        }
        if (!isTopLevelScrollItem(accessibilityNodeInfoCompat, view) || !isSpeakingNode(accessibilityNodeInfoCompat, view)) {
            return false;
        }
        return true;
    }

    public static boolean isActionableForAccessibility(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (accessibilityNodeInfoCompat == null) {
            return false;
        }
        if (accessibilityNodeInfoCompat.C() || accessibilityNodeInfoCompat.I() || accessibilityNodeInfoCompat.F()) {
            return true;
        }
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> g5 = accessibilityNodeInfoCompat.g();
        if (g5.contains(16) || g5.contains(32) || g5.contains(1)) {
            return true;
        }
        return false;
    }

    public static boolean isSpeakingNode(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, View view) {
        int q5;
        if (accessibilityNodeInfoCompat == null || view == null || !accessibilityNodeInfoCompat.O() || (q5 = ViewCompat.q(view)) == 4) {
            return false;
        }
        if (q5 == 2 && accessibilityNodeInfoCompat.m() <= 0) {
            return false;
        }
        if (accessibilityNodeInfoCompat.A() || hasText(accessibilityNodeInfoCompat) || hasNonActionableSpeakingDescendants(accessibilityNodeInfoCompat, view)) {
            return true;
        }
        return false;
    }

    public static boolean isTopLevelScrollItem(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, View view) {
        View view2;
        if (accessibilityNodeInfoCompat == null || view == null || (view2 = (View) ViewCompat.y(view)) == null) {
            return false;
        }
        if (accessibilityNodeInfoCompat.K()) {
            return true;
        }
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> g5 = accessibilityNodeInfoCompat.g();
        if (g5.contains(4096) || g5.contains(8192)) {
            return true;
        }
        if (view2 instanceof Spinner) {
            return false;
        }
        if ((view2 instanceof AdapterView) || (view2 instanceof ScrollView) || (view2 instanceof HorizontalScrollView)) {
            return true;
        }
        return false;
    }
}
