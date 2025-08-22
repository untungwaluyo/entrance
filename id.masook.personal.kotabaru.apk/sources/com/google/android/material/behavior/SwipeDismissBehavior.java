package com.google.android.material.behavior;

import G.b;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import c0.d;
import io.sentry.C1261v1;
import k3.C1321a;

public class SwipeDismissBehavior<V extends View> extends b {

    /* renamed from: a  reason: collision with root package name */
    public d f13782a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13783b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13784c;

    /* renamed from: d  reason: collision with root package name */
    public int f13785d = 2;

    /* renamed from: e  reason: collision with root package name */
    public float f13786e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    public float f13787f = 0.5f;

    /* renamed from: g  reason: collision with root package name */
    public final C1321a f13788g = new C1321a(this);

    public boolean j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z9 = this.f13783b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z9 = coordinatorLayout.n(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f13783b = z9;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f13783b = false;
        }
        if (!z9) {
            return false;
        }
        if (this.f13782a == null) {
            this.f13782a = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f13788g);
        }
        if (this.f13784c || !this.f13782a.q(motionEvent)) {
            return false;
        }
        return true;
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
        if (ViewCompat.q(view) != 0) {
            return false;
        }
        ViewCompat.j0(view, 1);
        ViewCompat.W(view, 1048576);
        if (!v(view)) {
            return false;
        }
        ViewCompat.Y(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7300y, (CharSequence) null, new C1261v1((Object) this));
        return false;
    }

    public final boolean u(View view, MotionEvent motionEvent) {
        if (this.f13782a == null) {
            return false;
        }
        if (this.f13784c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f13782a.j(motionEvent);
        return true;
    }

    public boolean v(View view) {
        return true;
    }
}
