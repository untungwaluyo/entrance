package I7;

import android.support.v4.media.session.h;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class d extends c implements ListIterator {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f f2820d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(f fVar, int i6) {
        super(fVar, 0);
        this.f2820d = fVar;
        int a3 = fVar.a();
        if (i6 < 0 || i6 > a3) {
            throw new IndexOutOfBoundsException(h.m(i6, a3, "index: ", ", size: "));
        }
        this.f2818b = i6;
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean hasPrevious() {
        if (this.f2818b > 0) {
            return true;
        }
        return false;
    }

    public final int nextIndex() {
        return this.f2818b;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f2818b - 1;
            this.f2818b = i6;
            return this.f2820d.get(i6);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.f2818b - 1;
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
