package k3;

import android.view.View;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import c1.K;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* renamed from: k3.a  reason: case insensitive filesystem */
public final class C1321a extends K {

    /* renamed from: c  reason: collision with root package name */
    public int f19875c;

    /* renamed from: d  reason: collision with root package name */
    public int f19876d = -1;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f19877e;

    public C1321a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f19877e = swipeDismissBehavior;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004f, code lost:
        if (java.lang.Math.abs(r4) >= java.lang.Math.round(((float) r9.getWidth()) * 0.5f)) goto L_0x0051;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f19876d = r11
            int r11 = r9.getWidth()
            com.google.android.material.behavior.SwipeDismissBehavior r0 = r8.f19877e
            r1 = 0
            r2 = 1
            r3 = 0
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0037
            int r5 = androidx.core.view.ViewCompat.s(r9)
            if (r5 != r2) goto L_0x0018
            r5 = 1
            goto L_0x0019
        L_0x0018:
            r5 = 0
        L_0x0019:
            int r6 = r0.f13785d
            r7 = 2
            if (r6 != r7) goto L_0x001f
            goto L_0x0051
        L_0x001f:
            if (r6 != 0) goto L_0x002b
            if (r5 == 0) goto L_0x0028
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x0065
            goto L_0x0051
        L_0x0028:
            if (r4 <= 0) goto L_0x0065
            goto L_0x0051
        L_0x002b:
            if (r6 != r2) goto L_0x0065
            if (r5 == 0) goto L_0x0032
            if (r4 <= 0) goto L_0x0065
            goto L_0x0051
        L_0x0032:
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x0065
            goto L_0x0051
        L_0x0037:
            int r4 = r9.getLeft()
            int r5 = r8.f19875c
            int r4 = r4 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r4 = java.lang.Math.abs(r4)
            if (r4 < r5) goto L_0x0065
        L_0x0051:
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 < 0) goto L_0x0060
            int r10 = r9.getLeft()
            int r1 = r8.f19875c
            if (r10 >= r1) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            int r1 = r1 + r11
            goto L_0x0068
        L_0x0060:
            int r10 = r8.f19875c
            int r1 = r10 - r11
            goto L_0x0068
        L_0x0065:
            int r1 = r8.f19875c
            r2 = 0
        L_0x0068:
            c0.d r10 = r0.f13782a
            int r11 = r9.getTop()
            boolean r10 = r10.p(r1, r11)
            if (r10 == 0) goto L_0x007c
            b3.k1 r10 = new b3.k1
            r10.<init>((com.google.android.material.behavior.SwipeDismissBehavior) r0, (android.view.View) r9, (boolean) r2)
            androidx.core.view.ViewCompat.U(r9, r10)
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.C1321a.A(android.view.View, float, float):void");
    }

    public final boolean B(View view, int i6) {
        int i9 = this.f19876d;
        if ((i9 == -1 || i9 == i6) && this.f19877e.v(view)) {
            return true;
        }
        return false;
    }

    public final int f(View view, int i6) {
        boolean z9;
        int i9;
        int i10;
        int width;
        if (ViewCompat.s(view) == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        int i11 = this.f19877e.f13785d;
        if (i11 != 0) {
            if (i11 != 1) {
                i10 = this.f19875c - view.getWidth();
                i9 = view.getWidth() + this.f19875c;
            } else if (z9) {
                i10 = this.f19875c;
                width = view.getWidth();
            } else {
                i10 = this.f19875c - view.getWidth();
                i9 = this.f19875c;
            }
            return Math.min(Math.max(i10, i6), i9);
        } else if (z9) {
            i10 = this.f19875c - view.getWidth();
            i9 = this.f19875c;
            return Math.min(Math.max(i10, i6), i9);
        } else {
            i10 = this.f19875c;
            width = view.getWidth();
        }
        i9 = width + i10;
        return Math.min(Math.max(i10, i6), i9);
    }

    public final int g(View view, int i6) {
        return view.getTop();
    }

    public final int n(View view) {
        return view.getWidth();
    }

    public final void x(View view, int i6) {
        this.f19876d = i6;
        this.f19875c = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f19877e;
            swipeDismissBehavior.f13784c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f13784c = false;
        }
    }

    public final void z(View view, int i6, int i9) {
        SwipeDismissBehavior swipeDismissBehavior = this.f19877e;
        float width = ((float) view.getWidth()) * swipeDismissBehavior.f13786e;
        float width2 = ((float) view.getWidth()) * swipeDismissBehavior.f13787f;
        float abs = (float) Math.abs(i6 - this.f19875c);
        if (abs <= width) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - width) / (width2 - width))), 1.0f));
        }
    }

    public final void y(int i6) {
    }
}
