package p;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: p.n0  reason: case insensitive filesystem */
public final class C1540n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1542o0 f21868b;

    public /* synthetic */ C1540n0(C1542o0 o0Var, int i6) {
        this.f21867a = i6;
        this.f21868b = o0Var;
    }

    public final void run() {
        switch (this.f21867a) {
            case 0:
                ViewParent parent = this.f21868b.f21876d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                C1542o0 o0Var = this.f21868b;
                o0Var.a();
                View view = o0Var.f21876d;
                if (view.isEnabled() && !view.isLongClickable() && o0Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    o0Var.f21879g = true;
                    return;
                }
                return;
        }
    }
}
