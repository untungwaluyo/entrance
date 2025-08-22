package y3;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

public abstract class v extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f24506a;

    /* renamed from: b  reason: collision with root package name */
    public Rect f24507b;

    /* renamed from: c  reason: collision with root package name */
    public Rect f24508c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f24509d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f24510e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f24511f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f24512g;

    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f24507b != null && this.f24506a != null) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            boolean z9 = this.f24509d;
            Rect rect = this.f24508c;
            if (z9) {
                rect.set(0, 0, width, this.f24507b.top);
                this.f24506a.setBounds(rect);
                this.f24506a.draw(canvas);
            }
            if (this.f24510e) {
                rect.set(0, height - this.f24507b.bottom, width, height);
                this.f24506a.setBounds(rect);
                this.f24506a.draw(canvas);
            }
            if (this.f24511f) {
                Rect rect2 = this.f24507b;
                rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
                this.f24506a.setBounds(rect);
                this.f24506a.draw(canvas);
            }
            if (this.f24512g) {
                Rect rect3 = this.f24507b;
                rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
                this.f24506a.setBounds(rect);
                this.f24506a.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f24506a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f24506a;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z9) {
        this.f24510e = z9;
    }

    public void setDrawLeftInsetForeground(boolean z9) {
        this.f24511f = z9;
    }

    public void setDrawRightInsetForeground(boolean z9) {
        this.f24512g = z9;
    }

    public void setDrawTopInsetForeground(boolean z9) {
        this.f24509d = z9;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f24506a = drawable;
    }
}
