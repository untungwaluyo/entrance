package com.google.android.material.snackbar;

import F3.e;
import K4.c;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;

public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: h  reason: collision with root package name */
    public final e f14134h;

    public BaseTransientBottomBar$Behavior() {
        e eVar = new e(4);
        this.f13786e = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f13787f = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f13785d = 0;
        this.f14134h = eVar;
    }

    public final boolean j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f14134h.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (c.f3543d == null) {
                    c.f3543d = new c(6);
                }
                synchronized (c.f3543d.f3545b) {
                }
            }
        } else if (coordinatorLayout.n(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (c.f3543d == null) {
                c.f3543d = new c(6);
            }
            c.f3543d.K();
        }
        return super.j(coordinatorLayout, view, motionEvent);
    }

    public final boolean v(View view) {
        this.f14134h.getClass();
        return view instanceof H3.c;
    }
}
