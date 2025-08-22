package i;

import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import n.C1426c;
import w.C1807a;

/* renamed from: i.u  reason: case insensitive filesystem */
public final class C1094u extends ContentFrameLayout {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C1097x f17342i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1094u(C1097x xVar, C1426c cVar) {
        super(cVar, (AttributeSet) null);
        this.f17342i = xVar;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.f17342i.s(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            if (x < -5 || y8 < -5 || x > getWidth() + 5 || y8 > getHeight() + 5) {
                C1097x xVar = this.f17342i;
                xVar.q(xVar.A(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setBackgroundResource(int i6) {
        setBackgroundDrawable(C1807a.n(getContext(), i6));
    }
}
