package V2;

import T3.p;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import l1.C1393f;

public final class t extends p implements ListIterator {

    /* renamed from: b  reason: collision with root package name */
    public final int f5948b;

    /* renamed from: c  reason: collision with root package name */
    public int f5949c;

    /* renamed from: d  reason: collision with root package name */
    public final v f5950d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(v vVar, int i6) {
        super(1);
        int size = vVar.size();
        if (i6 < 0 || i6 > size) {
            throw new IndexOutOfBoundsException(C1393f.A("index", i6, size));
        }
        this.f5948b = size;
        this.f5949c = i6;
        this.f5950d = vVar;
    }

    public final Object a(int i6) {
        return this.f5950d.get(i6);
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean hasNext() {
        if (this.f5949c < this.f5948b) {
            return true;
        }
        return false;
    }

    public final boolean hasPrevious() {
        if (this.f5949c > 0) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            int i6 = this.f5949c;
            this.f5949c = i6 + 1;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.f5949c;
    }

    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f5949c - 1;
            this.f5949c = i6;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.f5949c - 1;
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
