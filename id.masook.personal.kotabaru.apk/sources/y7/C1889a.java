package y7;

import A1.c;
import android.graphics.Bitmap;

/* renamed from: y7.a  reason: case insensitive filesystem */
public final class C1889a {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f24542a;

    /* renamed from: b  reason: collision with root package name */
    public final int f24543b;

    public C1889a(Bitmap bitmap, int i6) {
        this.f24542a = bitmap;
        this.f24543b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1889a)) {
            return false;
        }
        C1889a aVar = (C1889a) obj;
        if (!this.f24542a.equals(aVar.f24542a) || this.f24543b != aVar.f24543b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.f24542a.hashCode() * 31) + this.f24543b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPhoto(bitmap=");
        sb.append(this.f24542a);
        sb.append(", rotationDegrees=");
        return c.l(sb, this.f24543b, ")");
    }
}
