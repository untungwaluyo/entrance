package H0;

import V.C0192b;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;

public class q0 extends C0192b {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f1767a;

    /* renamed from: b  reason: collision with root package name */
    public final p0 f1768b;

    public q0(RecyclerView recyclerView) {
        this.f1767a = recyclerView;
        p0 p0Var = this.f1768b;
        if (p0Var != null) {
            this.f1768b = p0Var;
        } else {
            this.f1768b = new p0(this);
        }
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !this.f1767a.N()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().T(accessibilityEvent);
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        RecyclerView recyclerView = this.f1767a;
        if (!recyclerView.N() && recyclerView.getLayoutManager() != null) {
            Y layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f1598b;
            layoutManager.U(recyclerView2.f7758c, recyclerView2.v0, accessibilityNodeInfoCompat);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a3 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean performAccessibilityAction(android.view.View r6, int r7, android.os.Bundle r8) {
        /*
            r5 = this;
            boolean r6 = super.performAccessibilityAction(r6, r7, r8)
            r8 = 1
            if (r6 == 0) goto L_0x0008
            return r8
        L_0x0008:
            androidx.recyclerview.widget.RecyclerView r6 = r5.f1767a
            boolean r0 = r6.N()
            r1 = 0
            if (r0 != 0) goto L_0x00ad
            H0.Y r0 = r6.getLayoutManager()
            if (r0 == 0) goto L_0x00ad
            H0.Y r6 = r6.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r0 = r6.f1598b
            H0.e0 r0 = r0.f7758c
            int r0 = r6.f1610o
            int r2 = r6.f1609n
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            androidx.recyclerview.widget.RecyclerView r4 = r6.f1598b
            android.graphics.Matrix r4 = r4.getMatrix()
            boolean r4 = r4.isIdentity()
            if (r4 == 0) goto L_0x0044
            androidx.recyclerview.widget.RecyclerView r4 = r6.f1598b
            boolean r4 = r4.getGlobalVisibleRect(r3)
            if (r4 == 0) goto L_0x0044
            int r0 = r3.height()
            int r2 = r3.width()
        L_0x0044:
            r3 = 4096(0x1000, float:5.74E-42)
            if (r7 == r3) goto L_0x0079
            r3 = 8192(0x2000, float:1.14794E-41)
            if (r7 == r3) goto L_0x004f
            r7 = 0
        L_0x004d:
            r0 = 0
            goto L_0x00a1
        L_0x004f:
            androidx.recyclerview.widget.RecyclerView r7 = r6.f1598b
            r3 = -1
            boolean r7 = r7.canScrollVertically(r3)
            if (r7 == 0) goto L_0x0064
            int r7 = r6.F()
            int r0 = r0 - r7
            int r7 = r6.C()
            int r0 = r0 - r7
            int r7 = -r0
            goto L_0x0065
        L_0x0064:
            r7 = 0
        L_0x0065:
            androidx.recyclerview.widget.RecyclerView r0 = r6.f1598b
            boolean r0 = r0.canScrollHorizontally(r3)
            if (r0 == 0) goto L_0x004d
            int r0 = r6.D()
            int r2 = r2 - r0
            int r0 = r6.E()
            int r2 = r2 - r0
            int r0 = -r2
            goto L_0x00a1
        L_0x0079:
            androidx.recyclerview.widget.RecyclerView r7 = r6.f1598b
            boolean r7 = r7.canScrollVertically(r8)
            if (r7 == 0) goto L_0x008d
            int r7 = r6.F()
            int r0 = r0 - r7
            int r7 = r6.C()
            int r0 = r0 - r7
            r7 = r0
            goto L_0x008e
        L_0x008d:
            r7 = 0
        L_0x008e:
            androidx.recyclerview.widget.RecyclerView r0 = r6.f1598b
            boolean r0 = r0.canScrollHorizontally(r8)
            if (r0 == 0) goto L_0x004d
            int r0 = r6.D()
            int r2 = r2 - r0
            int r0 = r6.E()
            int r0 = r2 - r0
        L_0x00a1:
            if (r7 != 0) goto L_0x00a7
            if (r0 != 0) goto L_0x00a7
            r8 = 0
            goto L_0x00ac
        L_0x00a7:
            androidx.recyclerview.widget.RecyclerView r6 = r6.f1598b
            r6.h0(r0, r7, r8)
        L_0x00ac:
            return r8
        L_0x00ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.q0.performAccessibilityAction(android.view.View, int, android.os.Bundle):boolean");
    }
}
