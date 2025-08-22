package W;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

public final class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final int f6152a;

    /* renamed from: b  reason: collision with root package name */
    public final AccessibilityNodeInfoCompat f6153b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6154c;

    public a(int i6, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i9) {
        this.f6152a = i6;
        this.f6153b = accessibilityNodeInfoCompat;
        this.f6154c = i9;
    }

    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f6152a);
        this.f6153b.S(this.f6154c, bundle);
    }
}
