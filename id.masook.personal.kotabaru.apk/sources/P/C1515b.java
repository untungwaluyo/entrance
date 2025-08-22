package p;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: p.b  reason: case insensitive filesystem */
public final class C1515b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final ActionBarContainer f21759a;

    public C1515b(ActionBarContainer actionBarContainer) {
        this.f21759a = actionBarContainer;
    }

    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f21759a;
        if (actionBarContainer.f6879g) {
            Drawable drawable = actionBarContainer.f6878f;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f6876d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f6877e;
        if (drawable3 != null && actionBarContainer.f6880h) {
            drawable3.draw(canvas);
        }
    }

    public final int getOpacity() {
        return 0;
    }

    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f21759a;
        if (!actionBarContainer.f6879g) {
            Drawable drawable = actionBarContainer.f6876d;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        } else if (actionBarContainer.f6878f != null) {
            actionBarContainer.f6876d.getOutline(outline);
        }
    }

    public final void setAlpha(int i6) {
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
