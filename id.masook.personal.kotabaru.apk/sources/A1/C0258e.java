package a1;

import I6.B;
import V.C0192b;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.datepicker.l;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import id.masook.personal.kotabaru.R;
import n3.e;

/* renamed from: a1.e  reason: case insensitive filesystem */
public final class C0258e extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6685a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6686b;

    public /* synthetic */ C0258e(Object obj, int i6) {
        this.f6685a = i6;
        this.f6686b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if (((I6.B) r0).f2703g.size() > 1) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
        /*
            r2 = this;
            int r0 = r2.f6685a
            switch(r0) {
                case 0: goto L_0x0016;
                case 3: goto L_0x0009;
                default: goto L_0x0005;
            }
        L_0x0005:
            super.onInitializeAccessibilityEvent(r3, r4)
            return
        L_0x0009:
            super.onInitializeAccessibilityEvent(r3, r4)
            java.lang.Object r3 = r2.f6686b
            com.google.android.material.internal.CheckableImageButton r3 = (com.google.android.material.internal.CheckableImageButton) r3
            boolean r3 = r3.f14081d
            r4.setChecked(r3)
            return
        L_0x0016:
            super.onInitializeAccessibilityEvent(r3, r4)
            java.lang.Class<androidx.viewpager.widget.ViewPager> r3 = androidx.viewpager.widget.ViewPager.class
            java.lang.String r3 = r3.getName()
            r4.setClassName(r3)
            java.lang.Object r3 = r2.f6686b
            androidx.viewpager.widget.ViewPager r3 = (androidx.viewpager.widget.ViewPager) r3
            a1.a r0 = r3.f7928e
            if (r0 == 0) goto L_0x0036
            I6.B r0 = (I6.B) r0
            java.util.ArrayList r0 = r0.f2703g
            int r0 = r0.size()
            r1 = 1
            if (r0 <= r1) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r1 = 0
        L_0x0037:
            r4.setScrollable(r1)
            int r0 = r4.getEventType()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 != r1) goto L_0x005b
            a1.a r0 = r3.f7928e
            if (r0 == 0) goto L_0x005b
            I6.B r0 = (I6.B) r0
            java.util.ArrayList r0 = r0.f2703g
            int r0 = r0.size()
            r4.setItemCount(r0)
            int r0 = r3.f7929f
            r4.setFromIndex(r0)
            int r3 = r3.f7929f
            r4.setToIndex(r3)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.C0258e.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean z9;
        String str;
        switch (this.f6685a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.b0(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) this.f6686b;
                C0254a aVar = viewPager.f7928e;
                if (aVar == null || ((B) aVar).f2703g.size() <= 1) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                accessibilityNodeInfoCompat.v0(z9);
                if (viewPager.canScrollHorizontally(1)) {
                    accessibilityNodeInfoCompat.a(4096);
                }
                if (viewPager.canScrollHorizontally(-1)) {
                    accessibilityNodeInfoCompat.a(8192);
                    return;
                }
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                l lVar = (l) this.f6686b;
                if (lVar.f13980w0.getVisibility() == 0) {
                    str = lVar.r(R.string.mtrl_picker_toggle_to_year_selection);
                } else {
                    str = lVar.r(R.string.mtrl_picker_toggle_to_day_selection);
                }
                accessibilityNodeInfoCompat.m0(str);
                return;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (((e) this.f6686b).j) {
                    accessibilityNodeInfoCompat.a(1048576);
                    accessibilityNodeInfoCompat.g0(true);
                    return;
                }
                accessibilityNodeInfoCompat.g0(false);
                return;
            case 3:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                CheckableImageButton checkableImageButton = (CheckableImageButton) this.f6686b;
                accessibilityNodeInfoCompat.Z(checkableImageButton.f14082e);
                accessibilityNodeInfoCompat.a0(checkableImageButton.f14081d);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.Z(((NavigationMenuItemView) this.f6686b).x);
                return;
        }
    }

    public boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
        switch (this.f6685a) {
            case 0:
                if (super.performAccessibilityAction(view, i6, bundle)) {
                    return true;
                }
                ViewPager viewPager = (ViewPager) this.f6686b;
                if (i6 != 4096) {
                    if (i6 == 8192 && viewPager.canScrollHorizontally(-1)) {
                        viewPager.setCurrentItem(viewPager.f7929f - 1);
                        return true;
                    }
                } else if (viewPager.canScrollHorizontally(1)) {
                    viewPager.setCurrentItem(viewPager.f7929f + 1);
                    return true;
                }
                return false;
            case 2:
                if (i6 == 1048576) {
                    e eVar = (e) this.f6686b;
                    if (eVar.j) {
                        eVar.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view, i6, bundle);
            default:
                return super.performAccessibilityAction(view, i6, bundle);
        }
    }
}
