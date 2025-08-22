package com.google.android.material.transformation;

import G.b;
import N3.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import w3.C1826a;

@Deprecated
public abstract class ExpandableBehavior extends b {

    /* renamed from: a  reason: collision with root package name */
    public int f14297a = 0;

    public ExpandableBehavior() {
    }

    public abstract boolean f(View view, View view2);

    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        C1826a aVar = (C1826a) view2;
        boolean z9 = ((FloatingActionButton) aVar).f14076o.f21756a;
        int i6 = 2;
        if (z9) {
            int i9 = this.f14297a;
            if (!(i9 == 0 || i9 == 2)) {
                return false;
            }
        } else if (this.f14297a != 1) {
            return false;
        }
        if (z9) {
            i6 = 1;
        }
        this.f14297a = i6;
        v((View) aVar, view, z9, true);
        return true;
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
        C1826a aVar;
        int i9;
        if (!ViewCompat.I(view)) {
            ArrayList j = coordinatorLayout.j(view);
            int size = j.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) j.get(i10);
                if (f(view, view2)) {
                    aVar = (C1826a) view2;
                    break;
                }
                i10++;
            }
            if (aVar != null) {
                boolean z9 = ((FloatingActionButton) aVar).f14076o.f21756a;
                int i11 = 2;
                if (!z9 ? this.f14297a == 1 : (i9 = this.f14297a) == 0 || i9 == 2) {
                    if (z9) {
                        i11 = 1;
                    }
                    this.f14297a = i11;
                    view.getViewTreeObserver().addOnPreDrawListener(new a(this, view, i11, aVar));
                }
            }
        }
        return false;
    }

    public abstract void v(View view, View view2, boolean z9, boolean z10);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
