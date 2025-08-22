package I7;

import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: I7.b  reason: case insensitive filesystem */
public abstract class C0100b implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public int f2815a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2816b;

    public abstract void a();

    public final boolean hasNext() {
        int i6 = this.f2815a;
        if (i6 == 0) {
            this.f2815a = 3;
            a();
            if (this.f2815a == 1) {
                return true;
            }
            return false;
        } else if (i6 != 1) {
            if (i6 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    public final Object next() {
        int i6 = this.f2815a;
        if (i6 == 1) {
            this.f2815a = 0;
            return this.f2816b;
        }
        if (i6 != 2) {
            this.f2815a = 3;
            a();
            if (this.f2815a == 1) {
                this.f2815a = 0;
                return this.f2816b;
            }
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
