package c8;

import I7.c;
import java.util.Iterator;

public final class b implements f {

    /* renamed from: a  reason: collision with root package name */
    public final f f9182a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9183b;

    public b(f fVar, int i6) {
        this.f9182a = fVar;
        this.f9183b = i6;
        if (i6 < 0) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + '.').toString());
        }
    }

    public final Iterator iterator() {
        return new c(this);
    }
}
