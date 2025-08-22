package q3;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

public final class a extends Animatable2Compat$AnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f22337a;

    public a(c cVar) {
        this.f22337a = cVar;
    }

    public final void onAnimationEnd(Drawable drawable) {
        super.onAnimationEnd(drawable);
        ColorStateList colorStateList = this.f22337a.f22352o;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    public final void onAnimationStart(Drawable drawable) {
        super.onAnimationStart(drawable);
        c cVar = this.f22337a;
        ColorStateList colorStateList = cVar.f22352o;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(cVar.f22356s, colorStateList.getDefaultColor()));
        }
    }
}
