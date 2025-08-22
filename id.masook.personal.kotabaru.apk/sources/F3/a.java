package F3;

import android.graphics.RectF;
import java.util.Arrays;

public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public final float f1179a;

    public a(float f9) {
        this.f1179a = f9;
    }

    public final float a(RectF rectF) {
        return this.f1179a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.f1179a == ((a) obj).f1179a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1179a)});
    }
}
