package com.google.android.material.appbar;

import G.b;
import G.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import g3.C0975a;
import i3.C1116a;
import java.util.ArrayList;

public class AppBarLayout$ScrollingViewBehavior extends C1116a {

    /* renamed from: b  reason: collision with root package name */
    public final int f13766b;

    public AppBarLayout$ScrollingViewBehavior() {
        new Rect();
        new Rect();
    }

    public static void w(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
        }
    }

    public final boolean f(View view, View view2) {
        return false;
    }

    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i6;
        b bVar = ((e) view2.getLayoutParams()).f1360a;
        if (bVar instanceof AppBarLayout$BaseBehavior) {
            int bottom = view2.getBottom() - view.getTop();
            ((AppBarLayout$BaseBehavior) bVar).getClass();
            int i9 = this.f13766b;
            if (i9 == 0) {
                i6 = 0;
            } else {
                i6 = i.g((int) (0.0f * ((float) i9)), 0, i9);
            }
            ViewCompat.O(view, bottom - i6);
        }
        return false;
    }

    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i6, int i9, int i10) {
        int i11 = view.getLayoutParams().height;
        if (i11 != -1 && i11 != -2) {
            return false;
        }
        w(coordinatorLayout.j(view));
        return false;
    }

    public final void p(CoordinatorLayout coordinatorLayout, View view) {
        w(coordinatorLayout.j(view));
    }

    public final void v(CoordinatorLayout coordinatorLayout, View view, int i6) {
        w(coordinatorLayout.j(view));
        coordinatorLayout.p(view, i6);
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        new Rect();
        new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16310F);
        this.f13766b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }
}
