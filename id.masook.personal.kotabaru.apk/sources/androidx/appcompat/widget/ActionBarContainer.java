package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import h.C1014a;
import id.masook.personal.kotabaru.R;
import p.C1515b;
import p.G0;

public class ActionBarContainer extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6873a;

    /* renamed from: b  reason: collision with root package name */
    public View f6874b;

    /* renamed from: c  reason: collision with root package name */
    public View f6875c;

    /* renamed from: d  reason: collision with root package name */
    public Drawable f6876d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f6877e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f6878f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f6879g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6880h;

    /* renamed from: i  reason: collision with root package name */
    public final int f6881i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1515b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16805a);
        boolean z9 = false;
        this.f6876d = obtainStyledAttributes.getDrawable(0);
        this.f6877e = obtainStyledAttributes.getDrawable(2);
        this.f6881i = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f6879g = true;
            this.f6878f = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f6879g ? this.f6876d == null && this.f6877e == null : this.f6878f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6876d;
        if (drawable != null && drawable.isStateful()) {
            this.f6876d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f6877e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f6877e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f6878f;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f6878f.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return null;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f6876d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f6877e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f6878f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f6874b = findViewById(R.id.action_bar);
        this.f6875c = findViewById(R.id.action_context_bar);
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f6873a || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        boolean z10 = true;
        if (this.f6879g) {
            Drawable drawable = this.f6878f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z10 = false;
            }
        } else {
            if (this.f6876d == null) {
                z10 = false;
            } else if (this.f6874b.getVisibility() == 0) {
                this.f6876d.setBounds(this.f6874b.getLeft(), this.f6874b.getTop(), this.f6874b.getRight(), this.f6874b.getBottom());
            } else {
                View view = this.f6875c;
                if (view == null || view.getVisibility() != 0) {
                    this.f6876d.setBounds(0, 0, 0, 0);
                } else {
                    this.f6876d.setBounds(this.f6875c.getLeft(), this.f6875c.getTop(), this.f6875c.getRight(), this.f6875c.getBottom());
                }
            }
            this.f6880h = false;
        }
        if (z10) {
            invalidate();
        }
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        if (this.f6874b == null && View.MeasureSpec.getMode(i9) == Integer.MIN_VALUE && (i10 = this.f6881i) >= 0) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i10, View.MeasureSpec.getSize(i9)), Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i9);
        if (this.f6874b != null) {
            View.MeasureSpec.getMode(i9);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f6876d;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f6876d);
        }
        this.f6876d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f6874b;
            if (view != null) {
                this.f6876d.setBounds(view.getLeft(), this.f6874b.getTop(), this.f6874b.getRight(), this.f6874b.getBottom());
            }
        }
        boolean z9 = false;
        if (!this.f6879g ? this.f6876d == null && this.f6877e == null : this.f6878f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f6878f;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f6878f);
        }
        this.f6878f = drawable;
        boolean z9 = this.f6879g;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z9 && (drawable2 = this.f6878f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z9 ? this.f6876d == null && this.f6877e == null : this.f6878f == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f6877e;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f6877e);
        }
        this.f6877e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f6880h && this.f6877e != null) {
                throw null;
            }
        }
        boolean z9 = false;
        if (!this.f6879g ? this.f6876d == null && this.f6877e == null : this.f6878f == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z9) {
        int i6;
        this.f6873a = z9;
        if (z9) {
            i6 = 393216;
        } else {
            i6 = 262144;
        }
        setDescendantFocusability(i6);
    }

    public void setVisibility(int i6) {
        boolean z9;
        super.setVisibility(i6);
        if (i6 == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        Drawable drawable = this.f6876d;
        if (drawable != null) {
            drawable.setVisible(z9, false);
        }
        Drawable drawable2 = this.f6877e;
        if (drawable2 != null) {
            drawable2.setVisible(z9, false);
        }
        Drawable drawable3 = this.f6878f;
        if (drawable3 != null) {
            drawable3.setVisible(z9, false);
        }
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f6876d;
        boolean z9 = this.f6879g;
        if ((drawable != drawable2 || z9) && ((drawable != this.f6877e || !this.f6880h) && ((drawable != this.f6878f || !z9) && !super.verifyDrawable(drawable)))) {
            return false;
        }
        return true;
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }

    public void setTabContainer(G0 g0) {
    }
}
