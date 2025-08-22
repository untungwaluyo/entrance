package androidx.vectordrawable.graphics.drawable;

import N.d;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

public abstract class g extends Drawable implements d {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f7839a;

    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    public void clearColorFilter() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.clearColorFilter();
        } else {
            super.clearColorFilter();
        }
    }

    public Drawable getCurrent() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getCurrent();
        }
        return super.getCurrent();
    }

    public int getMinimumHeight() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return super.getMinimumHeight();
    }

    public int getMinimumWidth() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return super.getMinimumWidth();
    }

    public boolean getPadding(Rect rect) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getPadding(rect);
        }
        return super.getPadding(rect);
    }

    public int[] getState() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getState();
        }
        return super.getState();
    }

    public Region getTransparentRegion() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getTransparentRegion();
        }
        return super.getTransparentRegion();
    }

    public void jumpToCurrentState() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public boolean onLevelChange(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        return super.onLevelChange(i6);
    }

    public void setChangingConfigurations(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setChangingConfigurations(i6);
        } else {
            super.setChangingConfigurations(i6);
        }
    }

    public void setColorFilter(int i6, PorterDuff.Mode mode) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setColorFilter(i6, mode);
        } else {
            super.setColorFilter(i6, mode);
        }
    }

    public void setFilterBitmap(boolean z9) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setFilterBitmap(z9);
        }
    }

    public void setHotspot(float f9, float f10) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
    }

    public void setHotspotBounds(int i6, int i9, int i10, int i11) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setHotspotBounds(i6, i9, i10, i11);
        }
    }

    public boolean setState(int[] iArr) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return super.setState(iArr);
    }
}
