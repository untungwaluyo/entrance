package D3;

import F3.k;
import F3.u;
import N.d;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

public final class b extends Drawable implements u, d {

    /* renamed from: a  reason: collision with root package name */
    public a f618a;

    public b(a aVar) {
        this.f618a = aVar;
    }

    public final void draw(Canvas canvas) {
        a aVar = this.f618a;
        if (aVar.f617b) {
            aVar.f616a.draw(canvas);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f618a;
    }

    public final int getOpacity() {
        this.f618a.f616a.getClass();
        return -3;
    }

    public final boolean isStateful() {
        return true;
    }

    public final Drawable mutate() {
        this.f618a = new a(this.f618a);
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f618a.f616a.setBounds(rect);
    }

    public final boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f618a.f616a.setState(iArr)) {
            onStateChange = true;
        }
        boolean d9 = d.d(iArr);
        a aVar = this.f618a;
        if (aVar.f617b == d9) {
            return onStateChange;
        }
        aVar.f617b = d9;
        return true;
    }

    public final void setAlpha(int i6) {
        this.f618a.f616a.setAlpha(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f618a.f616a.setColorFilter(colorFilter);
    }

    public final void setShapeAppearanceModel(k kVar) {
        this.f618a.f616a.setShapeAppearanceModel(kVar);
    }

    public final void setTint(int i6) {
        this.f618a.f616a.setTint(i6);
    }

    public final void setTintList(ColorStateList colorStateList) {
        this.f618a.f616a.setTintList(colorStateList);
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        this.f618a.f616a.setTintMode(mode);
    }
}
