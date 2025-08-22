package com.google.android.material.timepicker;

import V.C0192b;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import id.masook.personal.kotabaru.R;

public final class c extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f14290a;

    public c(ClockFaceView clockFaceView) {
        this.f14290a = clockFaceView;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            accessibilityNodeInfoCompat.C0((View) this.f14290a.x.get(intValue - 1));
        }
        accessibilityNodeInfoCompat.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(0, 1, intValue, 1, false, view.isSelected()));
        accessibilityNodeInfoCompat.c0(true);
        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7286i);
    }

    public final boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        if (i6 != 16) {
            return super.performAccessibilityAction(view, i6, bundle);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f14290a;
        view.getHitRect(clockFaceView.f14269u);
        float centerX = (float) clockFaceView.f14269u.centerX();
        float centerY = (float) clockFaceView.f14269u.centerY();
        clockFaceView.f14268t.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
        clockFaceView.f14268t.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
        return true;
    }
}
