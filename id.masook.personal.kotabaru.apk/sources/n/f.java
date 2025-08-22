package N;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import com.bumptech.glide.d;
import java.lang.reflect.Method;

public final class f extends Drawable implements Drawable.Callback, e, d {

    /* renamed from: g  reason: collision with root package name */
    public static final PorterDuff.Mode f4151g = PorterDuff.Mode.SRC_IN;

    /* renamed from: h  reason: collision with root package name */
    public static Method f4152h;

    /* renamed from: a  reason: collision with root package name */
    public int f4153a;

    /* renamed from: b  reason: collision with root package name */
    public PorterDuff.Mode f4154b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4155c;

    /* renamed from: d  reason: collision with root package name */
    public g f4156d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4157e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f4158f;

    public final boolean a() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f4158f;
        if ((drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.graphics.drawable.Drawable$ConstantState, N.g] */
    public final g b() {
        g gVar = this.f4156d;
        ? constantState = new Drawable.ConstantState();
        constantState.f4161c = null;
        constantState.f4162d = f4151g;
        if (gVar != null) {
            constantState.f4159a = gVar.f4159a;
            constantState.f4160b = gVar.f4160b;
            constantState.f4161c = gVar.f4161c;
            constantState.f4162d = gVar.f4162d;
        }
        return constantState;
    }

    public final boolean c(int[] iArr) {
        boolean state = this.f4158f.setState(iArr);
        if (h(iArr) || state) {
            return true;
        }
        return false;
    }

    public final void d(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    public final void draw(Canvas canvas) {
        this.f4158f.draw(canvas);
    }

    public final void e(ColorStateList colorStateList) {
        this.f4156d.f4161c = colorStateList;
        h(this.f4158f.getState());
    }

    public final void f(PorterDuff.Mode mode) {
        this.f4156d.f4162d = mode;
        h(this.f4158f.getState());
    }

    public final void g(Drawable drawable) {
        Drawable drawable2 = this.f4158f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f4158f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            g gVar = this.f4156d;
            if (gVar != null) {
                gVar.f4160b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    public final int getChangingConfigurations() {
        int i6;
        int changingConfigurations = super.getChangingConfigurations();
        g gVar = this.f4156d;
        if (gVar != null) {
            i6 = gVar.getChangingConfigurations();
        } else {
            i6 = 0;
        }
        return changingConfigurations | i6 | this.f4158f.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        g gVar = this.f4156d;
        if (gVar == null || gVar.f4160b == null) {
            return null;
        }
        gVar.f4159a = getChangingConfigurations();
        return this.f4156d;
    }

    public final Drawable getCurrent() {
        return this.f4158f.getCurrent();
    }

    public final Rect getDirtyBounds() {
        return this.f4158f.getDirtyBounds();
    }

    public final int getIntrinsicHeight() {
        return this.f4158f.getIntrinsicHeight();
    }

    public final int getIntrinsicWidth() {
        return this.f4158f.getIntrinsicWidth();
    }

    public final int getLayoutDirection() {
        return d.p(this.f4158f);
    }

    public final int getMinimumHeight() {
        return this.f4158f.getMinimumHeight();
    }

    public final int getMinimumWidth() {
        return this.f4158f.getMinimumWidth();
    }

    public final int getOpacity() {
        return this.f4158f.getOpacity();
    }

    public final void getOutline(Outline outline) {
        this.f4158f.getOutline(outline);
    }

    public final boolean getPadding(Rect rect) {
        return this.f4158f.getPadding(rect);
    }

    public final int[] getState() {
        return this.f4158f.getState();
    }

    public final Region getTransparentRegion() {
        return this.f4158f.getTransparentRegion();
    }

    public final boolean h(int[] iArr) {
        if (!a()) {
            return false;
        }
        g gVar = this.f4156d;
        ColorStateList colorStateList = gVar.f4161c;
        PorterDuff.Mode mode = gVar.f4162d;
        if (colorStateList == null || mode == null) {
            this.f4155c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f4155c && colorForState == this.f4153a && mode == this.f4154b)) {
                setColorFilter(colorForState, mode);
                this.f4153a = colorForState;
                this.f4154b = mode;
                this.f4155c = true;
                return true;
            }
        }
        return false;
    }

    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public final boolean isAutoMirrored() {
        return this.f4158f.isAutoMirrored();
    }

    public final boolean isProjected() {
        Method method;
        Drawable drawable = this.f4158f;
        if (!(drawable == null || (method = f4152h) == null)) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        g gVar;
        if (!a() || (gVar = this.f4156d) == null) {
            colorStateList = null;
        } else {
            colorStateList = gVar.f4161c;
        }
        if ((colorStateList == null || !colorStateList.isStateful()) && !this.f4158f.isStateful()) {
            return false;
        }
        return true;
    }

    public final void jumpToCurrentState() {
        this.f4158f.jumpToCurrentState();
    }

    public final Drawable mutate() {
        Drawable.ConstantState constantState;
        if (!this.f4157e && super.mutate() == this) {
            this.f4156d = b();
            Drawable drawable = this.f4158f;
            if (drawable != null) {
                drawable.mutate();
            }
            g gVar = this.f4156d;
            if (gVar != null) {
                Drawable drawable2 = this.f4158f;
                if (drawable2 != null) {
                    constantState = drawable2.getConstantState();
                } else {
                    constantState = null;
                }
                gVar.f4160b = constantState;
            }
            this.f4157e = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4158f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public final boolean onLayoutDirectionChanged(int i6) {
        return d.A(this.f4158f, i6);
    }

    public final boolean onLevelChange(int i6) {
        return this.f4158f.setLevel(i6);
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    public final void setAlpha(int i6) {
        this.f4158f.setAlpha(i6);
    }

    public final void setAutoMirrored(boolean z9) {
        this.f4158f.setAutoMirrored(z9);
    }

    public final void setChangingConfigurations(int i6) {
        this.f4158f.setChangingConfigurations(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4158f.setColorFilter(colorFilter);
    }

    public final void setDither(boolean z9) {
        this.f4158f.setDither(z9);
    }

    public final void setFilterBitmap(boolean z9) {
        this.f4158f.setFilterBitmap(z9);
    }

    public final void setHotspot(float f9, float f10) {
        this.f4158f.setHotspot(f9, f10);
    }

    public final void setHotspotBounds(int i6, int i9, int i10, int i11) {
        this.f4158f.setHotspotBounds(i6, i9, i10, i11);
    }

    public final boolean setState(int[] iArr) {
        if (!c(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    public final void setTint(int i6) {
        if (a()) {
            d(i6);
        } else {
            this.f4158f.setTint(i6);
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        if (a()) {
            e(colorStateList);
        } else {
            this.f4158f.setTintList(colorStateList);
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        if (a()) {
            f(mode);
        } else {
            this.f4158f.setTintMode(mode);
        }
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        if (super.setVisible(z9, z10) || this.f4158f.setVisible(z9, z10)) {
            return true;
        }
        return false;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
