package p;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import id.masook.personal.kotabaru.R;

/* renamed from: p.z  reason: case insensitive filesystem */
public final class C1562z extends SeekBar {

    /* renamed from: a  reason: collision with root package name */
    public final C1512A f21940a;

    public C1562z(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        S0.a(this, getContext());
        C1512A a3 = new C1512A(this);
        this.f21940a = a3;
        a3.b(attributeSet, R.attr.seekBarStyle);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1512A a3 = this.f21940a;
        Drawable drawable = a3.f21645f;
        if (drawable != null && drawable.isStateful()) {
            C1562z zVar = a3.f21644e;
            if (drawable.setState(zVar.getDrawableState())) {
                zVar.invalidateDrawable(drawable);
            }
        }
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f21940a.f21645f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f21940a.g(canvas);
    }
}
