package M;

import android.graphics.Insets;
import android.support.v4.media.session.h;

public final class c {

    /* renamed from: e  reason: collision with root package name */
    public static final c f3876e = new c(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f3877a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3878b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3879c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3880d;

    public c(int i6, int i9, int i10, int i11) {
        this.f3877a = i6;
        this.f3878b = i9;
        this.f3879c = i10;
        this.f3880d = i11;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f3877a, cVar2.f3877a), Math.max(cVar.f3878b, cVar2.f3878b), Math.max(cVar.f3879c, cVar2.f3879c), Math.max(cVar.f3880d, cVar2.f3880d));
    }

    public static c b(int i6, int i9, int i10, int i11) {
        if (i6 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            return f3876e;
        }
        return new c(i6, i9, i10, i11);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return a.b(this.f3877a, this.f3878b, this.f3879c, this.f3880d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f3880d == cVar.f3880d && this.f3877a == cVar.f3877a && this.f3879c == cVar.f3879c && this.f3878b == cVar.f3878b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f3877a * 31) + this.f3878b) * 31) + this.f3879c) * 31) + this.f3880d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f3877a);
        sb.append(", top=");
        sb.append(this.f3878b);
        sb.append(", right=");
        sb.append(this.f3879c);
        sb.append(", bottom=");
        return h.o(sb, this.f3880d, '}');
    }
}
