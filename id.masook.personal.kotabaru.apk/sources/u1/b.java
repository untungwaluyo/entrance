package U1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import x3.C1837a;

public final class b extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5529a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5530b;

    public /* synthetic */ b(Object obj, int i6) {
        this.f5529a = i6;
        this.f5530b = obj;
    }

    public boolean canApplyTheme() {
        switch (this.f5529a) {
            case 1:
                return ((Drawable.ConstantState) this.f5530b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    public final int getChangingConfigurations() {
        switch (this.f5529a) {
            case 0:
                return 0;
            case 1:
                return ((Drawable.ConstantState) this.f5530b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    public final Drawable newDrawable() {
        switch (this.f5529a) {
            case 0:
                return new c(this);
            case 1:
                AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
                Drawable newDrawable = ((Drawable.ConstantState) this.f5530b).newDrawable();
                animatedVectorDrawableCompat.f7839a = newDrawable;
                newDrawable.setCallback(animatedVectorDrawableCompat.f7818f);
                return animatedVectorDrawableCompat;
            default:
                return (C1837a) this.f5530b;
        }
    }

    public b(C1837a aVar) {
        this.f5529a = 2;
        this.f5530b = aVar;
    }

    public Drawable newDrawable(Resources resources) {
        switch (this.f5529a) {
            case 0:
                return new c(this);
            case 1:
                AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
                Drawable newDrawable = ((Drawable.ConstantState) this.f5530b).newDrawable(resources);
                animatedVectorDrawableCompat.f7839a = newDrawable;
                newDrawable.setCallback(animatedVectorDrawableCompat.f7818f);
                return animatedVectorDrawableCompat;
            default:
                return super.newDrawable(resources);
        }
    }

    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f5529a) {
            case 1:
                AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
                Drawable newDrawable = ((Drawable.ConstantState) this.f5530b).newDrawable(resources, theme);
                animatedVectorDrawableCompat.f7839a = newDrawable;
                newDrawable.setCallback(animatedVectorDrawableCompat.f7818f);
                return animatedVectorDrawableCompat;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
