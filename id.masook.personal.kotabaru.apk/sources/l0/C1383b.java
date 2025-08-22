package l0;

import V.C0192b;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.drawerlayout.widget.DrawerLayout;

/* renamed from: l0.b  reason: case insensitive filesystem */
public final class C1383b extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f20335a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrawerLayout f20336b;

    public C1383b(DrawerLayout drawerLayout) {
        this.f20336b = drawerLayout;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        accessibilityEvent.getText();
        DrawerLayout drawerLayout = this.f20336b;
        View g5 = drawerLayout.g();
        if (g5 == null) {
            return true;
        }
        int j = drawerLayout.j(g5);
        drawerLayout.getClass();
        Gravity.getAbsoluteGravity(j, ViewCompat.s(drawerLayout));
        return true;
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (DrawerLayout.f7510F) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        } else {
            AccessibilityNodeInfoCompat R4 = AccessibilityNodeInfoCompat.R(accessibilityNodeInfoCompat);
            super.onInitializeAccessibilityNodeInfo(view, R4);
            accessibilityNodeInfoCompat.y0(view);
            ViewParent y8 = ViewCompat.y(view);
            if (y8 instanceof View) {
                accessibilityNodeInfoCompat.r0((View) y8);
            }
            Rect rect = this.f20335a;
            R4.l(rect);
            accessibilityNodeInfoCompat.Y(rect);
            accessibilityNodeInfoCompat.D0(R4.O());
            accessibilityNodeInfoCompat.p0(R4.t());
            accessibilityNodeInfoCompat.b0(R4.n());
            accessibilityNodeInfoCompat.f0(R4.p());
            accessibilityNodeInfoCompat.h0(R4.E());
            accessibilityNodeInfoCompat.k0(R4.G());
            accessibilityNodeInfoCompat.V(R4.z());
            accessibilityNodeInfoCompat.w0(R4.L());
            accessibilityNodeInfoCompat.a(R4.i());
            R4.T();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (DrawerLayout.l(childAt)) {
                    accessibilityNodeInfoCompat.c(childAt);
                }
            }
        }
        accessibilityNodeInfoCompat.b0("androidx.drawerlayout.widget.DrawerLayout");
        accessibilityNodeInfoCompat.j0(false);
        accessibilityNodeInfoCompat.k0(false);
        accessibilityNodeInfoCompat.U(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7282e);
        accessibilityNodeInfoCompat.U(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7283f);
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (DrawerLayout.f7510F || DrawerLayout.l(view)) {
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return false;
    }
}
