package K1;

import android.graphics.Bitmap;
import d2.m;

public final class j implements h {

    /* renamed from: a  reason: collision with root package name */
    public final e f3399a;

    /* renamed from: b  reason: collision with root package name */
    public int f3400b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap.Config f3401c;

    public j(e eVar) {
        this.f3399a = eVar;
    }

    public final void a() {
        this.f3399a.l(this);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f3400b != jVar.f3400b || !m.b(this.f3401c, jVar.f3401c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i9 = this.f3400b * 31;
        Bitmap.Config config = this.f3401c;
        if (config != null) {
            i6 = config.hashCode();
        } else {
            i6 = 0;
        }
        return i9 + i6;
    }

    public final String toString() {
        return k.c(this.f3400b, this.f3401c);
    }
}
