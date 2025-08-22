package O7;

import I7.f;
import I7.m;
import android.support.v4.media.session.h;
import java.io.Serializable;
import kotlin.jvm.internal.k;

public final class b extends f implements a, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Enum[] f4528a;

    public b(Enum[] enumArr) {
        this.f4528a = enumArr;
    }

    public final int a() {
        return this.f4528a.length;
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum enumR = (Enum) obj;
        k.f(enumR, "element");
        if (((Enum) m.h0(enumR.ordinal(), this.f4528a)) == enumR) {
            return true;
        }
        return false;
    }

    public final Object get(int i6) {
        Enum[] enumArr = this.f4528a;
        int length = enumArr.length;
        if (i6 >= 0 && i6 < length) {
            return enumArr[i6];
        }
        throw new IndexOutOfBoundsException(h.m(i6, length, "index: ", ", size: "));
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum enumR = (Enum) obj;
        k.f(enumR, "element");
        int ordinal = enumR.ordinal();
        if (((Enum) m.h0(ordinal, this.f4528a)) == enumR) {
            return ordinal;
        }
        return -1;
    }

    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum enumR = (Enum) obj;
        k.f(enumR, "element");
        int ordinal = enumR.ordinal();
        if (((Enum) m.h0(ordinal, this.f4528a)) == enumR) {
            return ordinal;
        }
        return -1;
    }
}
