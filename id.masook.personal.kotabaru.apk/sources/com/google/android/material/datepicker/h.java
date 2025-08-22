package com.google.android.material.datepicker;

import V.C0192b;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public final class h extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13961a;

    public /* synthetic */ h(int i6) {
        this.f13961a = i6;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        switch (this.f13961a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.d0((Object) null);
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.v0(false);
                return;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.d0((Object) null);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (!DrawerLayout.l(view)) {
                    accessibilityNodeInfoCompat.r0((View) null);
                    return;
                }
                return;
        }
    }
}
