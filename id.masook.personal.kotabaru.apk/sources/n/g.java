package N;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

public final class g extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public int f4159a;

    /* renamed from: b  reason: collision with root package name */
    public Drawable.ConstantState f4160b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f4161c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuff.Mode f4162d;

    public final int getChangingConfigurations() {
        int i6;
        int i9 = this.f4159a;
        Drawable.ConstantState constantState = this.f4160b;
        if (constantState != null) {
            i6 = constantState.getChangingConfigurations();
        } else {
            i6 = 0;
        }
        return i9 | i6;
    }

    public final Drawable newDrawable() {
        return newDrawable((Resources) null);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [N.f, android.graphics.drawable.Drawable] */
    public final Drawable newDrawable(Resources resources) {
        ? drawable = new Drawable();
        drawable.f4156d = this;
        Drawable.ConstantState constantState = this.f4160b;
        if (constantState != null) {
            drawable.g(constantState.newDrawable(resources));
        }
        if (f.f4152h == null) {
            try {
                f.f4152h = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception unused) {
            }
        }
        return drawable;
    }
}
