package D3;

import F3.g;
import android.graphics.drawable.Drawable;

public final class a extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public g f616a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f617b;

    public a(a aVar) {
        this.f616a = (g) aVar.f616a.f1209a.newDrawable();
        this.f617b = aVar.f617b;
    }

    public final int getChangingConfigurations() {
        return 0;
    }

    public final Drawable newDrawable() {
        return new b(new a(this));
    }
}
