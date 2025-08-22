package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

public final class o extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable.ConstantState f7889a;

    public o(Drawable.ConstantState constantState) {
        this.f7889a = constantState;
    }

    public final boolean canApplyTheme() {
        return this.f7889a.canApplyTheme();
    }

    public int getChangingConfigurations() {
        return this.f7889a.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        p pVar = new p();
        pVar.f7839a = (VectorDrawable) this.f7889a.newDrawable();
        return pVar;
    }

    public final Drawable newDrawable(Resources resources) {
        p pVar = new p();
        pVar.f7839a = (VectorDrawable) this.f7889a.newDrawable(resources);
        return pVar;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        p pVar = new p();
        pVar.f7839a = (VectorDrawable) this.f7889a.newDrawable(resources, theme);
        return pVar;
    }
}
