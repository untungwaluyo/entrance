package y7;

import android.support.v4.media.session.h;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;

/* renamed from: y7.c  reason: case insensitive filesystem */
public final class C1891c {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f24546a;

    /* renamed from: b  reason: collision with root package name */
    public final int f24547b;

    static {
        new o(u.a(C1891c.class), "decodedBounds", "getDecodedBounds()Landroid/graphics/BitmapFactory$Options;");
        u.f20331a.getClass();
    }

    public C1891c(byte[] bArr, int i6) {
        this.f24546a = bArr;
        this.f24547b = i6;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!C1891c.class.equals(cls)) {
            return false;
        }
        if (obj != null) {
            C1891c cVar = (C1891c) obj;
            if (Arrays.equals(this.f24546a, cVar.f24546a) && this.f24547b == cVar.f24547b) {
                return true;
            }
            return false;
        }
        throw new ClassCastException("null cannot be cast to non-null type io.fotoapparat.result.Photo");
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f24546a) * 31) + this.f24547b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Photo(encodedImage=ByteArray(");
        sb.append(this.f24546a.length);
        sb.append(") rotationDegrees=");
        return h.o(sb, this.f24547b, ')');
    }
}
