package com.google.android.material.bottomappbar;

import G.e;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import id.masook.personal.kotabaru.R;
import y3.D;

public final class a implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar.Behavior f13814a;

    public a(BottomAppBar.Behavior behavior) {
        this.f13814a = behavior;
    }

    public final void onLayoutChange(View view, int i6, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        BottomAppBar.Behavior behavior = this.f13814a;
        BottomAppBar bottomAppBar = (BottomAppBar) behavior.f13811k.get();
        if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
            view.removeOnLayoutChangeListener(this);
            return;
        }
        int height = view.getHeight();
        if (view instanceof FloatingActionButton) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int measuredWidth = floatingActionButton.getMeasuredWidth();
            int measuredHeight = floatingActionButton.getMeasuredHeight();
            Rect rect = behavior.j;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i16 = rect.left;
            Rect rect2 = floatingActionButton.f14073l;
            rect.left = i16 + rect2.left;
            rect.top += rect2.top;
            rect.right -= rect2.right;
            rect.bottom -= rect2.bottom;
            int height2 = rect.height();
            bottomAppBar.K(height2);
            bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f1247e.a(new RectF(rect)));
            height = height2;
        }
        e eVar = (e) view.getLayoutParams();
        if (behavior.f13812l == 0) {
            if (bottomAppBar.f13805s0 == 1) {
                eVar.bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
            }
            eVar.leftMargin = bottomAppBar.getLeftInset();
            eVar.rightMargin = bottomAppBar.getRightInset();
            boolean g5 = D.g(view);
            int i17 = bottomAppBar.f13806t0;
            if (g5) {
                eVar.leftMargin += i17;
            } else {
                eVar.rightMargin += i17;
            }
        }
        int i18 = BottomAppBar.f13789J0;
        bottomAppBar.J();
    }
}
