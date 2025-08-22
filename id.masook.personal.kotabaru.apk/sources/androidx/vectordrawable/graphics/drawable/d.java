package androidx.vectordrawable.graphics.drawable;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import u.e;

public final class d extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public p f7832a;

    /* renamed from: b  reason: collision with root package name */
    public AnimatorSet f7833b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f7834c;

    /* renamed from: d  reason: collision with root package name */
    public e f7835d;

    public final int getChangingConfigurations() {
        return 0;
    }

    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
