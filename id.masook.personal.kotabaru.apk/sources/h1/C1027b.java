package h1;

import android.support.v4.media.session.h;

/* renamed from: h1.b  reason: case insensitive filesystem */
public final class C1027b extends C1028c {

    /* renamed from: a  reason: collision with root package name */
    public final int f16872a;

    public C1027b(int i6) {
        this.f16872a = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1027b) && this.f16872a == ((C1027b) obj).f16872a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f16872a;
    }

    public final String toString() {
        return h.o(new StringBuilder("ConstraintsNotMet(reason="), this.f16872a, ')');
    }
}
