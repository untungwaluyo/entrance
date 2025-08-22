package i2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.C0321u;

/* renamed from: i2.d  reason: case insensitive filesystem */
public interface C1114d extends Drawable.Callback, C0321u {
    Context getContext();

    Drawable getDrawableBackground();

    int getFinalHeight();

    int getFinalWidth();

    float getPaddingProgress();

    int getSpinningBarColor();

    float getSpinningBarWidth();

    void invalidate();

    void setBackground(Drawable drawable);

    void setClickable(boolean z9);

    void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4);

    void setDrawableBackground(Drawable drawable);

    void setFinalCorner(float f9);

    void setInitialCorner(float f9);

    void setPaddingProgress(float f9);

    void setSpinningBarColor(int i6);

    void setSpinningBarWidth(float f9);
}
