package p;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: p.j0  reason: case insensitive filesystem */
public final class C1532j0 extends Drawable implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f21821a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f21822b;

    public final void a(Canvas canvas) {
        this.f21821a.draw(canvas);
    }

    public final void b(float f9, float f10) {
        this.f21821a.setHotspot(f9, f10);
    }

    public final void c(int i6, int i9, int i10, int i11) {
        this.f21821a.setHotspotBounds(i6, i9, i10, i11);
    }

    public final boolean d(boolean z9, boolean z10) {
        if (super.setVisible(z9, z10) || this.f21821a.setVisible(z9, z10)) {
            return true;
        }
        return false;
    }

    public final void draw(Canvas canvas) {
        if (this.f21822b) {
            a(canvas);
        }
    }

    public final int getChangingConfigurations() {
        return this.f21821a.getChangingConfigurations();
    }

    public final Drawable getCurrent() {
        return this.f21821a.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.f21821a.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.f21821a.getIntrinsicWidth();
    }

    public final int getMinimumHeight() {
        return this.f21821a.getMinimumHeight();
    }

    public final int getMinimumWidth() {
        return this.f21821a.getMinimumWidth();
    }

    public final int getOpacity() {
        return this.f21821a.getOpacity();
    }

    public final boolean getPadding(Rect rect) {
        return this.f21821a.getPadding(rect);
    }

    public final int[] getState() {
        return this.f21821a.getState();
    }

    public final Region getTransparentRegion() {
        return this.f21821a.getTransparentRegion();
    }

    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public final boolean isAutoMirrored() {
        return this.f21821a.isAutoMirrored();
    }

    public final boolean isStateful() {
        return this.f21821a.isStateful();
    }

    public final void jumpToCurrentState() {
        this.f21821a.jumpToCurrentState();
    }

    public final void onBoundsChange(Rect rect) {
        this.f21821a.setBounds(rect);
    }

    public final boolean onLevelChange(int i6) {
        return this.f21821a.setLevel(i6);
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    public final void setAlpha(int i6) {
        this.f21821a.setAlpha(i6);
    }

    public final void setAutoMirrored(boolean z9) {
        this.f21821a.setAutoMirrored(z9);
    }

    public final void setChangingConfigurations(int i6) {
        this.f21821a.setChangingConfigurations(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f21821a.setColorFilter(colorFilter);
    }

    public final void setDither(boolean z9) {
        this.f21821a.setDither(z9);
    }

    public final void setFilterBitmap(boolean z9) {
        this.f21821a.setFilterBitmap(z9);
    }

    public final void setHotspot(float f9, float f10) {
        if (this.f21822b) {
            b(f9, f10);
        }
    }

    public final void setHotspotBounds(int i6, int i9, int i10, int i11) {
        if (this.f21822b) {
            c(i6, i9, i10, i11);
        }
    }

    public final boolean setState(int[] iArr) {
        if (this.f21822b) {
            return this.f21821a.setState(iArr);
        }
        return false;
    }

    public final void setTint(int i6) {
        this.f21821a.setTint(i6);
    }

    public final void setTintList(ColorStateList colorStateList) {
        this.f21821a.setTintList(colorStateList);
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        this.f21821a.setTintMode(mode);
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        if (this.f21822b) {
            return d(z9, z10);
        }
        return false;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
