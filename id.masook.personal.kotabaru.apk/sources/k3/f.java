package K3;

import F3.g;
import F3.k;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

public final class f extends F3.f {

    /* renamed from: s  reason: collision with root package name */
    public final RectF f3430s;

    public f(k kVar, RectF rectF) {
        super(kVar);
        this.f3430s = rectF;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [K3.h, F3.g, android.graphics.drawable.Drawable] */
    public final Drawable newDrawable() {
        ? gVar = new g((F3.f) this);
        gVar.x = this;
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super((F3.f) fVar);
        this.f3430s = fVar.f3430s;
    }
}
