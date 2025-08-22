package me.relex.circleindicator;

import G.b;
import U.d;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import java.util.ArrayList;

public class SnackbarBehavior extends b {
    public SnackbarBehavior() {
    }

    public final boolean f(View view, View view2) {
        CircleIndicator2 circleIndicator2 = (CircleIndicator2) view;
        return view2 instanceof Snackbar$SnackbarLayout;
    }

    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        boolean z9;
        boolean z10;
        CircleIndicator2 circleIndicator2 = (CircleIndicator2) view;
        ArrayList j = coordinatorLayout.j(circleIndicator2);
        int size = j.size();
        float f9 = 0.0f;
        int i6 = 0;
        while (true) {
            boolean z11 = true;
            if (i6 < size) {
                View view3 = (View) j.get(i6);
                if (view3 instanceof Snackbar$SnackbarLayout) {
                    if (circleIndicator2.getVisibility() == 0 && view3.getVisibility() == 0) {
                        Rect g5 = CoordinatorLayout.g();
                        if (circleIndicator2.getParent() != coordinatorLayout) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        coordinatorLayout.i(circleIndicator2, g5, z9);
                        Rect g9 = CoordinatorLayout.g();
                        if (view3.getParent() != coordinatorLayout) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        coordinatorLayout.i(view3, g9, z10);
                        try {
                            if (g5.left > g9.right || g5.top > g9.bottom || g5.right < g9.left || g5.bottom < g9.top) {
                                z11 = false;
                            }
                        } finally {
                            g5.setEmpty();
                            d dVar = CoordinatorLayout.x;
                            dVar.c(g5);
                            g9.setEmpty();
                            dVar.c(g9);
                        }
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        f9 = Math.min(f9, view3.getTranslationY() - ((float) view3.getHeight()));
                    }
                }
                i6++;
            } else {
                circleIndicator2.setTranslationY(f9);
                return true;
            }
        }
    }

    public SnackbarBehavior(Context context, AttributeSet attributeSet) {
    }
}
