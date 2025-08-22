package T3;

import K5.e;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class b extends p implements ListIterator {

    /* renamed from: b  reason: collision with root package name */
    public final int f5451b;

    /* renamed from: c  reason: collision with root package name */
    public int f5452c;

    /* renamed from: d  reason: collision with root package name */
    public final d f5453d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i6) {
        super(0);
        int size = dVar.size();
        e.g(i6, size);
        this.f5451b = size;
        this.f5452c = i6;
        this.f5453d = dVar;
    }

    public final Object a(int i6) {
        return this.f5453d.get(i6);
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean hasNext() {
        if (this.f5452c < this.f5451b) {
            return true;
        }
        return false;
    }

    public final boolean hasPrevious() {
        if (this.f5452c > 0) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            int i6 = this.f5452c;
            this.f5452c = i6 + 1;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.f5452c;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f5452c - 1;
            this.f5452c = i6;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.f5452c - 1;
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
