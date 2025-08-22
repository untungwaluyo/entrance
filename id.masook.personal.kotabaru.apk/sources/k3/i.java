package K3;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class i implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f3432a;

    public /* synthetic */ i(k kVar) {
        this.f3432a = kVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z9;
        k kVar = this.f3432a;
        kVar.getClass();
        if (motionEvent.getAction() == 1) {
            long currentTimeMillis = System.currentTimeMillis() - kVar.f3443o;
            if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                kVar.f3441m = false;
            }
            kVar.u();
            kVar.f3441m = true;
            kVar.f3443o = System.currentTimeMillis();
        }
        return false;
    }
}
