package x7;

import android.support.v4.media.session.h;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import s7.C1731i;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final C1731i f24192a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f24193b;

    /* renamed from: c  reason: collision with root package name */
    public final int f24194c;

    public a(C1731i iVar, byte[] bArr, int i6) {
        k.g(iVar, "size");
        this.f24192a = iVar;
        this.f24193b = bArr;
        this.f24194c = i6;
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
        if (!a.class.equals(cls)) {
            return false;
        }
        if (obj != null) {
            a aVar = (a) obj;
            if (k.a(this.f24192a, aVar.f24192a) && Arrays.equals(this.f24193b, aVar.f24193b) && this.f24194c == aVar.f24194c) {
                return true;
            }
            return false;
        }
        throw new ClassCastException("null cannot be cast to non-null type io.fotoapparat.preview.Frame");
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f24193b) + (this.f24192a.hashCode() * 31)) * 31) + this.f24194c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame{size=");
        sb.append(this.f24192a);
        sb.append(", image= array(");
        sb.append(this.f24193b.length);
        sb.append("), rotation=");
        return h.o(sb, this.f24194c, '}');
    }
}
