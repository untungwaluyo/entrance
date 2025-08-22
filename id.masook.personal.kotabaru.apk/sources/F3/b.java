package F3;

import android.graphics.RectF;
import java.util.Arrays;

public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final c f1180a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1181b;

    public b(float f9, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f1180a;
            f9 += ((b) cVar).f1181b;
        }
        this.f1180a = cVar;
        this.f1181b = f9;
    }

    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f1180a.a(rectF) + this.f1181b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f1180a.equals(bVar.f1180a) || this.f1181b != bVar.f1181b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1180a, Float.valueOf(this.f1181b)});
    }
}
