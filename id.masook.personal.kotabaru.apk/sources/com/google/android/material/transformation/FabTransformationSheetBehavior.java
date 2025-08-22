package com.google.android.material.transformation;

import G.e;
import K5.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import b3.C0334A;
import h3.C1044d;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;

@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i  reason: collision with root package name */
    public HashMap f14307i;

    public FabTransformationSheetBehavior() {
    }

    public final h C(Context context, boolean z9) {
        int i6;
        if (z9) {
            i6 = R.animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i6 = R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        }
        h hVar = new h(12, false);
        hVar.f3555b = C1044d.b(context, i6);
        hVar.f3556c = new C0334A(22);
        return hVar;
    }

    public final void v(View view, View view2, boolean z9, boolean z10) {
        boolean z11;
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z9) {
                this.f14307i = new HashMap(childCount);
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if (!(childAt.getLayoutParams() instanceof e) || !(((e) childAt.getLayoutParams()).f1360a instanceof FabTransformationScrimBehavior)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (childAt != view2 && !z11) {
                    if (!z9) {
                        HashMap hashMap = this.f14307i;
                        if (hashMap != null && hashMap.containsKey(childAt)) {
                            ViewCompat.j0(childAt, ((Integer) this.f14307i.get(childAt)).intValue());
                        }
                    } else {
                        this.f14307i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        ViewCompat.j0(childAt, 4);
                    }
                }
            }
            if (!z9) {
                this.f14307i = null;
            }
        }
        super.v(view, view2, z9, z10);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
