package p;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: p.u0  reason: case insensitive filesystem */
public final class C1553u0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1555v0 f21903a;

    public C1553u0(C1555v0 v0Var) {
        this.f21903a = v0Var;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1552u uVar;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        C1555v0 v0Var = this.f21903a;
        if (action == 0 && (uVar = v0Var.f21934z) != null && uVar.isShowing() && x >= 0 && x < v0Var.f21934z.getWidth() && y8 >= 0 && y8 < v0Var.f21934z.getHeight()) {
            v0Var.f21931v.postDelayed(v0Var.f21927r, 250);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            v0Var.f21931v.removeCallbacks(v0Var.f21927r);
            return false;
        }
    }
}
