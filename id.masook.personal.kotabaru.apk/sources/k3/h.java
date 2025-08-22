package K3;

import F3.g;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

public final class h extends g {

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ int f3431y = 0;
    public f x;

    public final void f(Canvas canvas) {
        if (this.x.f3430s.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.x.f3430s);
        } else {
            canvas.clipRect(this.x.f3430s, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }

    public final Drawable mutate() {
        this.x = new f(this.x);
        return this;
    }

    public final void s(float f9, float f10, float f11, float f12) {
        RectF rectF = this.x.f3430s;
        if (f9 != rectF.left || f10 != rectF.top || f11 != rectF.right || f12 != rectF.bottom) {
            rectF.set(f9, f10, f11, f12);
            invalidateSelf();
        }
    }
}
