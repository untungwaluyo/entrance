package t3;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: t3.a  reason: case insensitive filesystem */
public final class C1740a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final Dialog f23345a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23346b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23347c;

    /* renamed from: d  reason: collision with root package name */
    public final int f23348d;

    public C1740a(Dialog dialog, Rect rect) {
        this.f23345a = dialog;
        this.f23346b = rect.left;
        this.f23347c = rect.top;
        this.f23348d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = findViewById.getLeft() + this.f23346b;
        int width = findViewById.getWidth() + left;
        int top = findViewById.getTop() + this.f23347c;
        if (new RectF((float) left, (float) top, (float) width, (float) (findViewById.getHeight() + top)).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i6 = this.f23348d;
            obtain.setLocation((float) ((-i6) - 1), (float) ((-i6) - 1));
        }
        view.performClick();
        return this.f23345a.onTouchEvent(obtain);
    }
}
